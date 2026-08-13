import { createSlice, createAsyncThunk } from '@reduxjs/toolkit';
import api from '../api/axios';

const initialState = {
  urls: [],
  currentUrl: null,
  loading: false,
  error: null,
};

export const fetchMyUrls = createAsyncThunk(
  'urls/fetchMyUrls',
  async (_, { rejectWithValue }) => {
    try {
      const response = await api.get('/api/urls/GetMyUrl');
      return response.data;
    } catch (err) {
      return rejectWithValue(err.response?.data?.error || 'Failed to fetch URLs');
    }
  }
);

export const createUrl = createAsyncThunk(
  'urls/createUrl',
  async ({ originalUrl, customAlias }, { rejectWithValue }) => {
    try {
      const response = await api.post('/api/urls/CreateUrl', { originalUrl, customAlias });
      return response.data;
    } catch (err) {
      return rejectWithValue(err.response?.data?.error || 'Failed to create URL');
    }
  }
);

export const deleteUrl = createAsyncThunk(
  'urls/deleteUrl',
  async (id, { rejectWithValue }) => {
    try {
      await api.delete(`/api/urls/${id}`);
      return id;
    } catch (err) {
      return rejectWithValue(err.response?.data?.error || 'Failed to delete URL');
    }
  }
);

const urlSlice = createSlice({
  name: 'urls',
  initialState,
  reducers: {
    clearUrlError(state) {
      state.error = null;
    },
  },
  extraReducers: (builder) => {
    // Fetch My URLs
    builder
      .addCase(fetchMyUrls.pending, (state) => {
        state.loading = true;
        state.error = null;
      })
      .addCase(fetchMyUrls.fulfilled, (state, action) => {
        state.loading = false;
        state.urls = action.payload;
      })
      .addCase(fetchMyUrls.rejected, (state, action) => {
        state.loading = false;
        state.error = action.payload;
      });

    // Create URL
    builder
      .addCase(createUrl.pending, (state) => {
        state.loading = true;
        state.error = null;
      })
      .addCase(createUrl.fulfilled, (state, action) => {
        state.loading = false;
        state.urls.unshift(action.payload);
      })
      .addCase(createUrl.rejected, (state, action) => {
        state.loading = false;
        state.error = action.payload;
      });

    // Delete URL
    builder
      .addCase(deleteUrl.pending, (state) => {
        state.loading = true;
      })
      .addCase(deleteUrl.fulfilled, (state, action) => {
        state.loading = false;
        state.urls = state.urls.filter((url) => String(url.id) !== String(action.payload));
      })
      .addCase(deleteUrl.rejected, (state, action) => {
        state.loading = false;
        state.error = action.payload;
      });
  },
});

export const { clearUrlError } = urlSlice.actions;
export default urlSlice.reducer;
