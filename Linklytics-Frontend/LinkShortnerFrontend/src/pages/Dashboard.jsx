import { useEffect, useState } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { fetchMyUrls } from '../store/urlSlice';
import LinkCard from '../components/LinkCard';
import CreateUrlForm from '../components/CreateUrlForm';
import { HiOutlinePlus, HiOutlineLink, HiOutlineCursorClick, HiOutlineX } from 'react-icons/hi';

export default function Dashboard() {
  const dispatch = useDispatch();
  const { urls, loading } = useSelector((state) => state.urls);
  const { user } = useSelector((state) => state.auth);
  const [showCreateForm, setShowCreateForm] = useState(false);

  useEffect(() => {
    dispatch(fetchMyUrls());
  }, [dispatch]);

  const totalClicks = urls.reduce((sum, url) => sum + (url.clickCount || 0), 0);

  return (
    <div className="dashboard">
      <div className="dashboard-header">
        <div>
          <h1 className="dashboard-title">
            Welcome back, <span className="text-gradient">{user?.name || 'User'}</span>
          </h1>
          <p className="dashboard-subtitle">Manage and track all your shortened URLs</p>
        </div>
        <button className="btn btn-primary" onClick={() => setShowCreateForm(true)}>
          <HiOutlinePlus size={18} />
          Create URL
        </button>
      </div>

      {/* Create URL Modal */}
      {showCreateForm && (
        <div className="modal-overlay" onClick={() => setShowCreateForm(false)}>
          <div className="modal-content" onClick={(e) => e.stopPropagation()}>
            <div className="modal-header">
              <h2 className="modal-title">Create Short URL</h2>
              <button className="modal-close" onClick={() => setShowCreateForm(false)}>
                <HiOutlineX size={20} />
              </button>
            </div>
            <CreateUrlForm onSuccess={() => setShowCreateForm(false)} />
          </div>
        </div>
      )}

      {/* Quick Stats */}
      <div className="dashboard-stats">
        <div className="dashboard-stat-card">
          <div className="dashboard-stat-icon dashboard-stat-icon-indigo">
            <HiOutlineLink size={20} />
          </div>
          <div>
            <p className="dashboard-stat-value">{urls.length}</p>
            <p className="dashboard-stat-label">Total Links</p>
          </div>
        </div>
        <div className="dashboard-stat-card">
          <div className="dashboard-stat-icon dashboard-stat-icon-cyan">
            <HiOutlineCursorClick size={20} />
          </div>
          <div>
            <p className="dashboard-stat-value">{totalClicks}</p>
            <p className="dashboard-stat-label">Total Clicks</p>
          </div>
        </div>
      </div>

      {/* URL List */}
      {loading ? (
        <div className="dashboard-loading">
          <span className="spinner spinner-lg" />
          <p>Loading your links...</p>
        </div>
      ) : urls.length === 0 ? (
        <div className="dashboard-empty">
          <div className="dashboard-empty-icon">
            <HiOutlineLink size={48} />
          </div>
          <h2>No links yet</h2>
          <p>Create your first short URL and start tracking clicks!</p>
          <button className="btn btn-primary" onClick={() => setShowCreateForm(true)}>
            <HiOutlinePlus size={18} />
            Create Your First Link
          </button>
        </div>
      ) : (
        <div className="dashboard-grid">
          {urls.map((url) => (
            <LinkCard key={url.id} url={url} />
          ))}
        </div>
      )}
    </div>
  );
}
