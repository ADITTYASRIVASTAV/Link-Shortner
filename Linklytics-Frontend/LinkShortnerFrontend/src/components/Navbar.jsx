import { useState, useRef, useEffect } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { useSelector, useDispatch } from 'react-redux';
import { logout } from '../store/authSlice';
import { HiOutlineLink, HiOutlineChartBar, HiOutlinePlus, HiOutlineLogout, HiOutlineUser, HiOutlineMenu, HiOutlineX } from 'react-icons/hi';

export default function Navbar() {
  const { user, token } = useSelector((state) => state.auth);
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const [menuOpen, setMenuOpen] = useState(false);
  const [profileOpen, setProfileOpen] = useState(false);
  const profileRef = useRef(null);

  useEffect(() => {
    function handleClickOutside(e) {
      if (profileRef.current && !profileRef.current.contains(e.target)) {
        setProfileOpen(false);
      }
    }
    document.addEventListener('mousedown', handleClickOutside);
    return () => document.removeEventListener('mousedown', handleClickOutside);
  }, []);

  const handleLogout = () => {
    dispatch(logout());
    navigate('/login');
  };

  return (
    <nav className="navbar">
      <div className="navbar-container">
        {/* Logo */}
        <Link to={token ? '/dashboard' : '/'} className="navbar-logo">
          <div className="navbar-logo-icon">
            <HiOutlineLink size={20} />
          </div>
          <span className="navbar-logo-text">Linklytics</span>
        </Link>

        {/* Desktop Nav */}
        {token && (
          <div className="navbar-links">
            <Link to="/dashboard" className="navbar-link">
              <HiOutlineChartBar size={18} />
              Dashboard
            </Link>
          </div>
        )}

        {/* Right side */}
        <div className="navbar-right">
          {token ? (
            <div className="navbar-profile" ref={profileRef}>
              <button
                className="navbar-avatar"
                onClick={() => setProfileOpen(!profileOpen)}
              >
                {user?.name?.charAt(0)?.toUpperCase() || 'U'}
              </button>
              {profileOpen && (
                <div className="navbar-dropdown">
                  <div className="navbar-dropdown-header">
                    <p className="navbar-dropdown-name">{user?.name}</p>
                    <p className="navbar-dropdown-email">{user?.email}</p>
                  </div>
                  <div className="navbar-dropdown-divider" />
                  <button className="navbar-dropdown-item" onClick={handleLogout}>
                    <HiOutlineLogout size={16} />
                    Sign Out
                  </button>
                </div>
              )}
            </div>
          ) : (
            <div className="navbar-auth-buttons">
              <Link to="/login" className="btn btn-ghost">Log In</Link>
              <Link to="/register" className="btn btn-primary btn-sm">Sign Up</Link>
            </div>
          )}

          {/* Mobile Toggle */}
          {token && (
            <button className="navbar-mobile-toggle" onClick={() => setMenuOpen(!menuOpen)}>
              {menuOpen ? <HiOutlineX size={24} /> : <HiOutlineMenu size={24} />}
            </button>
          )}
        </div>
      </div>

      {/* Mobile Menu */}
      {menuOpen && token && (
        <div className="navbar-mobile-menu">
          <Link to="/dashboard" className="navbar-mobile-link" onClick={() => setMenuOpen(false)}>
            <HiOutlineChartBar size={18} /> Dashboard
          </Link>
          <button className="navbar-mobile-link" onClick={handleLogout}>
            <HiOutlineLogout size={18} /> Sign Out
          </button>
        </div>
      )}
    </nav>
  );
}
