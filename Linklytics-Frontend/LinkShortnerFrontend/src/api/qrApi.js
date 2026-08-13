import { API_BASE_URL } from '../utils/constants';

export const getQrCodeUrl = (shortCode) =>
  `${API_BASE_URL}/api/qrcode/${shortCode}`;

export const getQrCodeBase64 = async (shortCode) => {
  const response = await fetch(`${API_BASE_URL}/api/qrcode/${shortCode}/base64`);
  const data = await response.json();
  return data.qrCodeBase64;
};
