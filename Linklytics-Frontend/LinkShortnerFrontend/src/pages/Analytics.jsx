import { useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import { useDispatch, useSelector } from 'react-redux';
import { fetchAnalytics, clearAnalytics } from '../store/analyticsSlice';
import ClickChart from '../components/ClickChart';
import DeviceChart from '../components/DeviceChart';
import StatsCard from '../components/StatsCard';
import { HiOutlineCursorClick, HiOutlineGlobe, HiOutlineDeviceMobile, HiOutlineArrowLeft } from 'react-icons/hi';

export default function Analytics() {
  const { shortCode } = useParams();
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const { analytics, loading, error } = useSelector((state) => state.analytics);

  useEffect(() => {
    dispatch(fetchAnalytics(shortCode));
    return () => dispatch(clearAnalytics());
  }, [dispatch, shortCode]);

  const totalClicks = analytics
    ? Object.values(analytics.referrerStats || {}).reduce((a, b) => a + b, 0)
    : 0;

  const uniqueReferrers = analytics ? Object.keys(analytics.referrerStats || {}).length : 0;
  const uniqueDevices = analytics ? Object.keys(analytics.deviceStats || {}).length : 0;

  if (loading) {
    return (
      <div className="analytics-loading">
        <span className="spinner spinner-lg" />
        <p>Loading analytics...</p>
      </div>
    );
  }

  if (error) {
    return (
      <div className="analytics-error">
        <h2>Error loading analytics</h2>
        <p>{error}</p>
        <button className="btn btn-primary" onClick={() => navigate('/dashboard')}>
          Back to Dashboard
        </button>
      </div>
    );
  }

  return (
    <div className="analytics-page">
      <button className="btn btn-ghost analytics-back" onClick={() => navigate('/dashboard')}>
        <HiOutlineArrowLeft size={18} />
        Back to Dashboard
      </button>

      <div className="analytics-header">
        <h1 className="analytics-title">
          Analytics for <span className="text-gradient">/{shortCode}</span>
        </h1>
        <p className="analytics-subtitle">Track how your link is performing</p>
      </div>

      {/* Stats Cards */}
      <div className="analytics-stats">
        <StatsCard
          icon={<HiOutlineCursorClick size={22} />}
          label="Total Clicks"
          value={totalClicks}
          color="indigo"
        />
        <StatsCard
          icon={<HiOutlineGlobe size={22} />}
          label="Referral Sources"
          value={uniqueReferrers}
          color="cyan"
        />
        <StatsCard
          icon={<HiOutlineDeviceMobile size={22} />}
          label="Device Types"
          value={uniqueDevices}
          color="purple"
        />
      </div>

      {/* Charts */}
      <div className="analytics-charts">
        <div className="analytics-chart-wide">
          <ClickChart data={analytics?.referrerStats} title="Referrer Sources" />
        </div>
        <div className="analytics-chart-half">
          <DeviceChart data={analytics?.deviceStats} title="Devices" />
        </div>
        <div className="analytics-chart-half">
          <DeviceChart data={analytics?.browserStats} title="Browsers" />
        </div>
      </div>
    </div>
  );
}
