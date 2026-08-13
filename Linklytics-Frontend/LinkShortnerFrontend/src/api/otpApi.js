import axios from 'axios';
import { API_BASE_URL } from '../utils/constants';

// OTP endpoints don't need JWT token (public)
const otpApi = axios.create({
  baseURL: API_BASE_URL,
  headers: { 'Content-Type': 'application/json' },
});

export const sendOtp = (email, purpose) =>
  otpApi.post('/api/otp/send', { email, purpose });

export const verifyOtp = (email, otp, purpose) =>
  otpApi.post('/api/otp/verify', { email, otp, purpose });
