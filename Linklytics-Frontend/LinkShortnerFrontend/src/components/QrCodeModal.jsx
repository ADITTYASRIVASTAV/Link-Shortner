import { useState, useEffect } from 'react';
import { getQrCodeBase64, getQrCodeUrl } from '../api/qrApi';
import { HiOutlineX, HiOutlineDownload, HiOutlineQrcode } from 'react-icons/hi';

export default function QrCodeModal({ shortCode, shortUrl, onClose }) {
  const [qrBase64, setQrBase64] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    const fetchQr = async () => {
      try {
        const base64 = await getQrCodeBase64(shortCode);
        setQrBase64(base64);
      } catch (err) {
        console.error('Failed to load QR code:', err);
      } finally {
        setLoading(false);
      }
    };
    fetchQr();
  }, [shortCode]);

  const downloadQr = () => {
    const link = document.createElement('a');
    link.href = getQrCodeUrl(shortCode);
    link.download = `qr-${shortCode}.png`;
    link.click();
  };

  return (
    <div className="modal-overlay" onClick={onClose}>
      <div className="modal-content qr-modal" onClick={(e) => e.stopPropagation()}>
        <div className="modal-header">
          <h2 className="modal-title">
            <HiOutlineQrcode size={20} />
            QR Code
          </h2>
          <button className="modal-close" onClick={onClose}>
            <HiOutlineX size={20} />
          </button>
        </div>

        <div className="qr-modal-body">
          {loading ? (
            <div className="qr-loading">
              <span className="spinner spinner-lg" />
              <p>Generating QR Code...</p>
            </div>
          ) : qrBase64 ? (
            <>
              <div className="qr-image-container">
                <img src={qrBase64} alt="QR Code" className="qr-image" />
              </div>
              <p className="qr-short-url">{shortUrl}</p>
              <p className="qr-hint">Scan this QR code to open the link</p>
              <button className="btn btn-primary btn-lg btn-full" onClick={downloadQr}>
                <HiOutlineDownload size={18} />
                Download QR Code
              </button>
            </>
          ) : (
            <p className="qr-error">Failed to generate QR code</p>
          )}
        </div>
      </div>
    </div>
  );
}
