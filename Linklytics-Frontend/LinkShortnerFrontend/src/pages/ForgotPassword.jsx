import { useState, useEffect } from 'react';
import { Link } from 'react-router-dom';
import { sendOtp, verifyOtp } from '../api/otpApi';
import api from '../api/axios';
import { HiOutlineMail, HiOutlineShieldCheck, HiOutlineLockClosed, HiOutlineArrowRight, HiOutlineCheckCircle } from 'react-icons/hi';
import toast from 'react-hot-toast';

export default function ForgotPassword() {
  const [step, setStep] = useState(1); // 1=email, 2=otp, 3=new password, 4=done
  const [email, setEmail] = useState('');
  const [otp, setOtp] = useState('');
  const [newPassword, setNewPassword] = useState('');
  const [confirmPassword, setConfirmPassword] = useState('');
  const [loading, setLoading] = useState(false);
  const [timer, setTimer] = useState(0);

  useEffect(() => {
    if (timer > 0) {
      const interval = setInterval(() => setTimer((t) => t - 1), 1000);
      return () => clearInterval(interval);
    }
  }, [timer]);

  const handleSendOtp = async (e) => {
    e.preventDefault();
    setLoading(true);
    try {
      await sendOtp(email, 'PASSWORD_RESET');
      setStep(2);
      setTimer(60);
      toast.success('OTP sent to your email!');
    } catch (err) {
      toast.error(err.response?.data?.error || 'Failed to send OTP');
    } finally {
      setLoading(false);
    }
  };

  const handleVerifyOtp = async (e) => {
    e.preventDefault();
    if (otp.length !== 6) {
      toast.error('Enter 6-digit OTP');
      return;
    }
    setLoading(true);
    try {
      await verifyOtp(email, otp, 'PASSWORD_RESET');
      setStep(3);
      toast.success('OTP verified!');
    } catch (err) {
      toast.error(err.response?.data?.error || 'Invalid OTP');
    } finally {
      setLoading(false);
    }
  };

  const handleResetPassword = async (e) => {
    e.preventDefault();
    if (newPassword !== confirmPassword) {
      toast.error('Passwords do not match');
      return;
    }
    if (newPassword.length < 6) {
      toast.error('Password must be at least 6 characters');
      return;
    }
    setLoading(true);
    try {
      await api.post('/api/auth/reset-password', { email, newPassword });
      setStep(4);
      toast.success('Password reset successful!');
    } catch (err) {
      toast.error(err.response?.data?.error || 'Failed to reset password');
    } finally {
      setLoading(false);
    }
  };

  const handleResendOtp = async () => {
    if (timer > 0) return;
    setLoading(true);
    try {
      await sendOtp(email, 'PASSWORD_RESET');
      setTimer(60);
      toast.success('OTP resent!');
    } catch (err) {
      toast.error('Failed to resend');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="auth-page">
      <div className="auth-bg-orb auth-bg-orb-1" />
      <div className="auth-bg-orb auth-bg-orb-2" />

      <div className="auth-card">
        {/* Step 1: Enter Email */}
        {step === 1 && (
          <>
            <div className="auth-header">
              <h1 className="auth-title">Forgot Password</h1>
              <p className="auth-subtitle">Enter your email to receive a reset OTP</p>
            </div>
            <form className="auth-form" onSubmit={handleSendOtp}>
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
                  autoFocus
                />
              </div>
              <button type="submit" className="btn btn-primary btn-lg btn-full" disabled={loading}>
                {loading ? (
                  <span className="btn-loading"><span className="spinner" /> Sending...</span>
                ) : (
                  <>Send OTP <HiOutlineArrowRight size={18} /></>
                )}
              </button>
            </form>
          </>
        )}

        {/* Step 2: Enter OTP */}
        {step === 2 && (
          <>
            <div className="auth-header">
              <h1 className="auth-title">Verify OTP</h1>
              <p className="auth-subtitle">Enter the 6-digit code sent to {email}</p>
            </div>
            <form className="auth-form" onSubmit={handleVerifyOtp}>
              <div className="otp-icon-container">
                <HiOutlineShieldCheck size={48} className="otp-icon" />
              </div>
              <div className="form-group">
                <input
                  type="text"
                  className="form-input otp-input"
                  placeholder="000000"
                  value={otp}
                  onChange={(e) => setOtp(e.target.value.replace(/\D/g, '').slice(0, 6))}
                  maxLength={6}
                  autoFocus
                  style={{ textAlign: 'center', fontSize: '24px', letterSpacing: '8px' }}
                />
              </div>
              <button type="submit" className="btn btn-primary btn-lg btn-full" disabled={loading || otp.length !== 6}>
                {loading ? (
                  <span className="btn-loading"><span className="spinner" /> Verifying...</span>
                ) : (
                  <>Verify OTP <HiOutlineArrowRight size={18} /></>
                )}
              </button>
              <div className="otp-resend">
                {timer > 0 ? (
                  <p className="otp-timer">Resend in <strong>{timer}s</strong></p>
                ) : (
                  <button type="button" className="btn btn-ghost" onClick={handleResendOtp}>Resend OTP</button>
                )}
              </div>
            </form>
          </>
        )}

        {/* Step 3: New Password */}
        {step === 3 && (
          <>
            <div className="auth-header">
              <h1 className="auth-title">New Password</h1>
              <p className="auth-subtitle">Set your new password</p>
            </div>
            <form className="auth-form" onSubmit={handleResetPassword}>
              <div className="form-group">
                <label className="form-label">
                  <HiOutlineLockClosed size={16} />
                  New Password
                </label>
                <input
                  type="password"
                  className="form-input"
                  placeholder="••••••••"
                  value={newPassword}
                  onChange={(e) => setNewPassword(e.target.value)}
                  required
                  minLength={6}
                  autoFocus
                />
              </div>
              <div className="form-group">
                <label className="form-label">
                  <HiOutlineLockClosed size={16} />
                  Confirm Password
                </label>
                <input
                  type="password"
                  className="form-input"
                  placeholder="••••••••"
                  value={confirmPassword}
                  onChange={(e) => setConfirmPassword(e.target.value)}
                  required
                  minLength={6}
                />
              </div>
              <button type="submit" className="btn btn-primary btn-lg btn-full" disabled={loading}>
                {loading ? (
                  <span className="btn-loading"><span className="spinner" /> Resetting...</span>
                ) : (
                  <>Reset Password <HiOutlineArrowRight size={18} /></>
                )}
              </button>
            </form>
          </>
        )}

        {/* Step 4: Success */}
        {step === 4 && (
          <div className="auth-header" style={{ textAlign: 'center' }}>
            <HiOutlineCheckCircle size={64} style={{ color: '#22c55e', margin: '0 auto 16px' }} />
            <h1 className="auth-title">Password Reset!</h1>
            <p className="auth-subtitle">Your password has been changed successfully</p>
            <Link to="/login" className="btn btn-primary btn-lg" style={{ marginTop: '24px' }}>
              Sign In <HiOutlineArrowRight size={18} />
            </Link>
          </div>
        )}

        {step !== 4 && (
          <p className="auth-footer-text">
            Remember your password?{' '}
            <Link to="/login" className="auth-link">Sign in</Link>
          </p>
        )}
      </div>
    </div>
  );
}
