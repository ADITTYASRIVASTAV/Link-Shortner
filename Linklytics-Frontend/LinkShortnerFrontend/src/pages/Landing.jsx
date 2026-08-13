import { Link } from 'react-router-dom';
import { useSelector } from 'react-redux';
import { HiOutlineLink, HiOutlineChartBar, HiOutlineLightningBolt, HiOutlineShieldCheck, HiOutlineArrowRight } from 'react-icons/hi';

export default function Landing() {
  const { token } = useSelector((state) => state.auth);

  return (
    <div className="landing">
      {/* Hero Section */}
      <section className="hero">
        <div className="hero-bg-orb hero-bg-orb-1" />
        <div className="hero-bg-orb hero-bg-orb-2" />
        <div className="hero-bg-orb hero-bg-orb-3" />

        <div className="hero-content">
          <div className="hero-badge">
            <HiOutlineLightningBolt size={14} />
            Smart URL Management
          </div>

          <h1 className="hero-title">
            Shorten. Track.
            <span className="hero-title-gradient"> Analyze.</span>
          </h1>

          <p className="hero-subtitle">
            Transform long URLs into powerful short links. Track every click with
            detailed analytics on browsers, devices, and referrer sources.
          </p>

          <div className="hero-actions">
            {token ? (
              <Link to="/dashboard" className="btn btn-primary btn-lg">
                Go to Dashboard
                <HiOutlineArrowRight size={18} />
              </Link>
            ) : (
              <>
                <Link to="/register" className="btn btn-primary btn-lg">
                  Get Started Free
                  <HiOutlineArrowRight size={18} />
                </Link>
                <Link to="/login" className="btn btn-glass btn-lg">
                  Sign In
                </Link>
              </>
            )}
          </div>

          {/* Stats */}
          <div className="hero-stats">
            <div className="hero-stat">
              <span className="hero-stat-value">10K+</span>
              <span className="hero-stat-label">Links Created</span>
            </div>
            <div className="hero-stat-divider" />
            <div className="hero-stat">
              <span className="hero-stat-value">50K+</span>
              <span className="hero-stat-label">Clicks Tracked</span>
            </div>
            <div className="hero-stat-divider" />
            <div className="hero-stat">
              <span className="hero-stat-value">99.9%</span>
              <span className="hero-stat-label">Uptime</span>
            </div>
          </div>
        </div>
      </section>

      {/* Features Section */}
      <section className="features">
        <h2 className="features-title">Everything you need to manage your links</h2>
        <div className="features-grid">
          <div className="feature-card">
            <div className="feature-icon feature-icon-indigo">
              <HiOutlineLink size={24} />
            </div>
            <h3 className="feature-name">Custom Short URLs</h3>
            <p className="feature-desc">
              Create branded short links with custom aliases that are easy to remember and share.
            </p>
          </div>

          <div className="feature-card">
            <div className="feature-icon feature-icon-cyan">
              <HiOutlineChartBar size={24} />
            </div>
            <h3 className="feature-name">Detailed Analytics</h3>
            <p className="feature-desc">
              Track clicks, browsers, devices, and referrer sources with beautiful charts.
            </p>
          </div>

          <div className="feature-card">
            <div className="feature-icon feature-icon-purple">
              <HiOutlineLightningBolt size={24} />
            </div>
            <h3 className="feature-name">Blazing Fast</h3>
            <p className="feature-desc">
              Lightning-fast 302 redirects that won't slow down your audience's experience.
            </p>
          </div>

          <div className="feature-card">
            <div className="feature-icon feature-icon-pink">
              <HiOutlineShieldCheck size={24} />
            </div>
            <h3 className="feature-name">Secure & Reliable</h3>
            <p className="feature-desc">
              JWT authentication and OAuth2 login keep your links and data safe.
            </p>
          </div>
        </div>
      </section>

      {/* Footer */}
      <footer className="landing-footer">
        <p>&copy; {new Date().getFullYear()} Linklytics. Built with Ishan Pratap Singh</p>
      </footer>
    </div>
  );
}
