import { useState } from 'react';
import { useDispatch, useSelector } from 'react-redux';
import { createUrl } from '../store/urlSlice';
import { HiOutlineLink, HiOutlineTag, HiOutlineArrowRight } from 'react-icons/hi';
import toast from 'react-hot-toast';

export default function CreateUrlForm({ onSuccess }) {
  const dispatch = useDispatch();
  const { loading } = useSelector((state) => state.urls);
  const [originalUrl, setOriginalUrl] = useState('');
  const [customAlias, setCustomAlias] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!originalUrl.trim()) {
      toast.error('Please enter a URL');
      return;
    }

    try {
      const result = await dispatch(createUrl({ originalUrl, customAlias: customAlias || null })).unwrap();
      toast.success('Short URL created!');
      setOriginalUrl('');
      setCustomAlias('');
      if (onSuccess) onSuccess(result);
    } catch (err) {
      toast.error(err || 'Failed to create URL');
    }
  };

  return (
    <form className="create-url-form" onSubmit={handleSubmit}>
      <div className="form-group">
        <label className="form-label">
          <HiOutlineLink size={16} />
          Original URL
        </label>
        <input
          type="url"
          className="form-input"
          placeholder="https://example.com/very-long-url-that-needs-shortening"
          value={originalUrl}
          onChange={(e) => setOriginalUrl(e.target.value)}
          required
        />
      </div>

      <div className="form-group">
        <label className="form-label">
          <HiOutlineTag size={16} />
          Custom Alias <span className="form-label-optional">(optional)</span>
        </label>
        <input
          type="text"
          className="form-input"
          placeholder="my-custom-link"
          value={customAlias}
          onChange={(e) => setCustomAlias(e.target.value)}
        />
      </div>

      <button type="submit" className="btn btn-primary btn-lg btn-full" disabled={loading}>
        {loading ? (
          <span className="btn-loading">
            <span className="spinner" />
            Creating...
          </span>
        ) : (
          <>
            Shorten URL
            <HiOutlineArrowRight size={18} />
          </>
        )}
      </button>
    </form>
  );
}
