import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { useDispatch } from 'react-redux';
import { deleteUrl } from '../store/urlSlice';
import { timeAgo } from '../utils/formatDate';
import QrCodeModal from './QrCodeModal';
import { HiOutlineExternalLink, HiOutlineClipboardCopy, HiOutlineTrash, HiOutlineChartBar, HiOutlineCheck, HiOutlineClock, HiOutlineCursorClick, HiOutlineQrcode } from 'react-icons/hi';
import toast from 'react-hot-toast';

export default function LinkCard({ url }) {
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const [copied, setCopied] = useState(false);
  const [showQr, setShowQr] = useState(false);

  const copyToClipboard = () => {
    navigator.clipboard.writeText(url.shortUrl);
    setCopied(true);
    toast.success('Link copied!');
    setTimeout(() => setCopied(false), 2000);
  };

  const handleDelete = async () => {
    if (window.confirm('Delete this short URL?')) {
      try {
        await dispatch(deleteUrl(url.id)).unwrap();
        toast.success('URL deleted');
      } catch (err) {
        toast.error(err || 'Failed to delete URL');
      }
    }
  };

  const handleAnalytics = () => {
    navigate(`/analytics/${url.shortCode}`);
  };

  return (
    <>
      <div className="link-card">
        <div className="link-card-header">
          <div className="link-card-short">
            <a href={url.shortUrl} target="_blank" rel="noopener noreferrer" className="link-card-short-url">
              {url.shortUrl}
              <HiOutlineExternalLink size={14} />
            </a>
          </div>
          <div className="link-card-actions">
            <button className="link-card-btn" onClick={copyToClipboard} title="Copy">
              {copied ? <HiOutlineCheck size={16} /> : <HiOutlineClipboardCopy size={16} />}
            </button>
            <button className="link-card-btn link-card-btn-qr" onClick={() => setShowQr(true)} title="QR Code">
              <HiOutlineQrcode size={16} />
            </button>
            <button className="link-card-btn link-card-btn-analytics" onClick={handleAnalytics} title="Analytics">
              <HiOutlineChartBar size={16} />
            </button>
            <button className="link-card-btn link-card-btn-delete" onClick={handleDelete} title="Delete">
              <HiOutlineTrash size={16} />
            </button>
          </div>
        </div>

        <p className="link-card-original">{url.originalUrl}</p>

        <div className="link-card-footer">
          <span className="link-card-stat">
            <HiOutlineCursorClick size={14} />
            {url.clickCount} click{url.clickCount !== 1 ? 's' : ''}
          </span>
          <span className="link-card-stat">
            <HiOutlineClock size={14} />
            {timeAgo(url.createdAt)}
          </span>
        </div>
      </div>

      {/* QR Code Modal */}
      {showQr && (
        <QrCodeModal
          shortCode={url.shortCode}
          shortUrl={url.shortUrl}
          onClose={() => setShowQr(false)}
        />
      )}
    </>
  );
}
