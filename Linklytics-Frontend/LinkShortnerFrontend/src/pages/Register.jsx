import { useState, useEffect } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useDispatch, useSelector } from 'react-redux';
import { registerUser, clearError } from '../store/authSlice';
import { sendOtp, verifyOtp } from '../api/otpApi';
import { OAUTH2_GOOGLE_URL, OAUTH2_GITHUB_URL } from '../utils/constants';
import { HiOutlineMail, HiOutlineLockClosed, HiOutlineUser, HiOutlineArrowRight, HiOutlineShieldCheck } from 'react-icons/hi';
import { FaGoogle, FaGithub } from 'react-icons/fa';
import toast from 'react-hot-toast';

export default function Register() {
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const { loading, error, token } = useSelector((state) => state.auth);

  const [step, setStep] = useState(1); // 1=form, 2=otp, 3=verified→register
  const [name, setName] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [otp, setOtp] = useState('');
  const [otpLoading, setOtpLoading] = useState(false);
  const [otpSent, setOtpSent] = useState(false);
  const [timer, setTimer] = useState(0);

  useEffect(() => {
    if (token) navigate('/dashboard');
  }, [token, navigate]);

  useEffect(() => {
    if (error) {
      toast.error(error);
      dispatch(clearError());
    }
  }, [error, dispatch]);

  // Resend timer countdown
  useEffect(() => {
    if (timer > 0) {
      const interval = setInterval(() => setTimer((t) => t - 1), 1000);
      return () => clearInterval(interval);
    }
  }, [timer]);

  const handleSendOtp = async () => {
    if (!name.trim() || !email.trim() || !password.trim()) {
      toast.error('Please fill all fields first');
      return;
    }
    setOtpLoading(true);
    try {
      await sendOtp(email, 'REGISTRATION');
      setOtpSent(true);
      setStep(2);
      setTimer(60);
      toast.success('OTP sent to your email!');
    } catch (err) {
      toast.error(err.response?.data?.error || 'Failed to send OTP');
    } finally {
      setOtpLoading(false);
    }
  };

  const handleVerifyAndRegister = async (e) => {
    e.preventDefault();
    if (otp.length !== 6) {
      toast.error('Enter 6-digit OTP');
      return;
    }
    setOtpLoading(true);
    try {
      await verifyOtp(email, otp, 'REGISTRATION');
      toast.success('Email verified!');
      // Now register
      dispatch(registerUser({ name, email, password }));
    } catch (err) {
      toast.error(err.response?.data?.error || 'Invalid OTP');
    } finally {
      setOtpLoading(false);
    }
  };

  const handleResendOtp = async () => {
    if (timer > 0) return;
    setOtpLoading(true);
    try {
      await sendOtp(email, 'REGISTRATION');
      setTimer(60);
      toast.success('OTP resent!');
    } catch (err) {
      toast.error('Failed to resend OTP');
    } finally {
      setOtpLoading(false);
    }
  };

  return (
    <div className="auth-page">
      <div className="auth-bg-orb auth-bg-orb-1" />
      <div className="auth-bg-orb auth-bg-orb-2" />

      <div className="auth-card">
        <div className="auth-header">
          <h1 className="auth-title">
            {step === 1 ? 'Create account' : 'Verify Email'}
          </h1>
          <p className="auth-subtitle">
            {step === 1
              ? 'Sign up for Linklytics'
              : `Enter the 6-digit OTP sent to ${email}`}
          </p>
        </div>

        {/* Step 1: Registration Form */}
        {step === 1 && (
          <>
            {/* OAuth Buttons */}
            <div className="auth-oauth">
              <a href={OAUTH2_GOOGLE_URL} className="btn btn-oauth">
                <FaGoogle size={18} />
                Google
              </a>
              <a href={OAUTH2_GITHUB_URL} className="btn btn-oauth">
                <FaGithub size={18} />
                GitHub
              </a>
            </div>

            <div className="auth-divider">
              <span>or continue with email</span>
            </div>

            <form className="auth-form" onSubmit={(e) => { e.preventDefault(); handleSendOtp(); }}>
              <div className="form-group">
                <label className="form-label">
                  <HiOutlineUser size={16} />
                  Full Name
                </label>
                <input
                  type="text"
                  className="form-input"
                  placeholder="John Doe"
                  value={name}
                  onChange={(e) => setName(e.target.value)}
                  required
                />
              </div>

              <div className="form-group">
                <label className="form-label">
                  <HiOutlineMail size={16} />
                  Email
                </label>
                <input
                  type="email"
                  className="form-input"
                  placeholder="you@example.com"
                  value={email}
                  onChange={(e) => setEmail(e.target.value)}
                  required
                />
              </div>

              <div className="form-group">
                <label className="form-label">
                  <HiOutlineLockClosed size={16} />
                  Password
                </label>
                <input
                  type="password"
                  className="form-input"
                  placeholder="••••••••"
                  value={password}
                  onChange={(e) => setPassword(e.target.value)}
                  required
                  minLength={6}
                />
              </div>

              <button type="submit" className="btn btn-primary btn-lg btn-full" disabled={otpLoading}>
                {otpLoading ? (
                  <span className="btn-loading">
                    <span className="spinner" />
                    Sending OTP...
                  </span>
                ) : (
                  <>
                    Send OTP & Verify
                    <HiOutlineShieldCheck size={18} />
                  </>
                )}
              </button>
            </form>
          </>
        )}

        {/* Step 2: OTP Verification */}
        {step === 2 && (
          <form className="auth-form" onSubmit={handleVerifyAndRegister}>
            <div className="otp-icon-container">
              <HiOutlineShieldCheck size={48} className="otp-icon" />
            </div>

            <div className="form-group">
              <label className="form-label">
                <HiOutlineShieldCheck size={16} />
                Enter OTP
              </label>
              <input
                type="text"
                className="form-input otp-input"
                placeholder="000000"
                value={otp}
                onChange={(e) => {
                  const val = e.target.value.replace(/\D/g, '').slice(0, 6);
                  setOtp(val);
                }}
                maxLength={6}
                autoFocus
                style={{ textAlign: 'center', fontSize: '24px', letterSpacing: '8px' }}
              />
            </div>

            <button
              type="submit"
              className="btn btn-primary btn-lg btn-full"
              disabled={otpLoading || loading || otp.length !== 6}
            >
              {otpLoading || loading ? (
                <span className="btn-loading">
                  <span className="spinner" />
                  Verifying...
                </span>
              ) : (
                <>
                  Verify & Create Account
                  <HiOutlineArrowRight size={18} />
                </>
              )}
            </button>

            <div className="otp-resend">
              {timer > 0 ? (
                <p className="otp-timer">Resend OTP in <strong>{timer}s</strong></p>
              ) : (
                <button type="button" className="btn btn-ghost" onClick={handleResendOtp}>
                  Resend OTP
                </button>
              )}
            </div>

            <button type="button" className="btn btn-ghost btn-full" onClick={() => setStep(1)} style={{ marginTop: '8px' }}>
              ← Back to form
            </button>
          </form>
        )}

        <p className="auth-footer-text">
          Already have an account?{' '}
          <Link to="/login" className="auth-link">Sign in</Link>
        </p>
      </div>
    </div>
  );
}
