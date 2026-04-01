import React, { useState, useEffect } from 'react';
import {
  Dialog,
  DialogTitle,
  DialogContent,
  DialogActions,
  Button,
  Box,
  Typography,
  Grid,
  Paper,
  Chip,
  CircularProgress,
  Alert,
  IconButton
} from '@mui/material';
import { Close, CheckCircle, Schedule } from '@mui/icons-material';
import axios from 'axios';

const DailyCheckinDialog = ({ open, onClose, username }) => {
  const [checkinInfo, setCheckinInfo] = useState(null);
  const [loading, setLoading] = useState(false);
  const [checkingIn, setCheckingIn] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');
  const [countdown, setCountdown] = useState(null);

  useEffect(() => {
    if (open && username) {
      fetchCheckinInfo();
    }
  }, [open, username]);

  // Countdown effect
  useEffect(() => {
    if (checkinInfo && !checkinInfo.canCheckinToday && checkinInfo.nextCheckinTime) {
      const next = new Date(checkinInfo.nextCheckinTime);
      const updateCountdown = () => {
        const now = new Date();
        const diff = Math.max(0, Math.floor((next - now) / 1000));
        setCountdown(diff);
        if (diff <= 0) {
          fetchCheckinInfo();
        }
      };
      updateCountdown();
      const timer = setInterval(updateCountdown, 1000);
      return () => clearInterval(timer);
    } else {
      setCountdown(null);
    }
  }, [checkinInfo]);

  const fetchCheckinInfo = async () => {
    try {
      setLoading(true);
      if (!username) {
        setError('Không tìm thấy thông tin người dùng');
        return;
      }
      console.log('Fetching checkin info for username:', username);
      const response = await axios.get(`http://localhost:8080/api/user/daily-checkin/info?username=${username}`);
      console.log('Checkin info response:', response.data);
      setCheckinInfo(response.data);
    } catch (error) {
      console.error('Error fetching checkin info:', error);
      console.error('Error response:', error.response);
      if (error.response?.status === 400) {
        setError('User không tồn tại hoặc có lỗi trong hệ thống');
      } else if (error.code === 'ERR_NETWORK') {
        setError('Không thể kết nối đến server. Vui lòng kiểm tra kết nối mạng.');
      } else {
        setError('Không thể tải thông tin điểm danh: ' + (error.response?.data || error.message));
      }
    } finally {
      setLoading(false);
    }
  };

  const handleCheckin = async () => {
    try {
      setCheckingIn(true);
      setError('');
      setSuccess('');
      
      if (!username) {
        setError('Không tìm thấy thông tin người dùng');
        return;
      }
      
      const response = await axios.post(`http://localhost:8080/api/user/daily-checkin/checkin?username=${username}`);
      
      setSuccess(`Điểm danh thành công! Nhận được ${response.data.coinReward} coin`);
      setCheckinInfo(response.data);
      
      // Refresh data
      fetchCheckinInfo();
      
      // Trigger refresh coin display
      if (window.refreshUserCoins) {
        window.refreshUserCoins();
      }
    } catch (error) {
      console.error('Error checking in:', error);
      setError(error.response?.data || 'Có lỗi xảy ra khi điểm danh');
    } finally {
      setCheckingIn(false);
    }
  };

  const getDayLabel = (dayNumber) => `Ngày ${dayNumber}`;

  const getRewardForDay = (dayNumber) => {
    return dayNumber <= 7 ? dayNumber * 1000 : 7000;
  };

  const renderWeekGrid = () => {
    const days = [];
    const currentStreak = checkinInfo?.currentStreak || 0;
    const canCheckinToday = checkinInfo?.canCheckinToday || false;
    
    console.log('Debug - currentStreak:', currentStreak);
    console.log('Debug - canCheckinToday:', canCheckinToday);
    
    for (let i = 1; i <= 7; i++) {
      // Kiểm tra ngày đã hoàn thành (streak >= i)
      const isCompleted = currentStreak >= i;
      
      // Kiểm tra ngày hiện tại/tiếp theo (chỉ khi có thể điểm danh hôm nay)
      // Chỉ hiển thị icon đồng hồ khi có thể điểm danh hôm nay và đây là ngày tiếp theo
      const isToday = !isCompleted && i === currentStreak + 1 && canCheckinToday;
      
      console.log(`Debug - Day ${i}: isCompleted=${isCompleted}, isToday=${isToday}, currentStreak=${currentStreak}, i=${i}, currentStreak+1=${currentStreak+1}, canCheckinToday=${canCheckinToday}`);
      
      const reward = getRewardForDay(i);
      
      days.push(
        <Grid item xs={12} sm={6} md={3} key={i}>
          <Paper
            sx={{
              p: 2,
              textAlign: 'center',
              border: isToday ? '2px solid #1976d2' : '1px solid #e0e0e0',
              backgroundColor: isCompleted ? '#e8f5e8' : isToday ? '#f3f8ff' : '#fff',
              position: 'relative'
            }}
          >
            <Typography variant="h6" color="primary" gutterBottom>
              {getDayLabel(i)}
            </Typography>
            <Typography variant="h4" color="text.secondary" gutterBottom>
              {reward.toLocaleString()}
            </Typography>
            <Typography variant="body2" color="text.secondary">
              coin
            </Typography>
            {isCompleted ? (
              <CheckCircle sx={{ color: 'success.main', fontSize: 24, mt: 1 }} />
            ) : isToday ? (
              <Schedule sx={{ color: 'primary.main', fontSize: 24, mt: 1 }} />
            ) : null}
          </Paper>
        </Grid>
      );
    }
    return days;
  };

  return (
    <Dialog open={open} onClose={onClose} maxWidth="md" fullWidth>
      <DialogTitle sx={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center' }}>
        <Typography variant="h6" component="div">Điểm danh hàng ngày</Typography>
        <IconButton onClick={onClose}>
          <Close />
        </IconButton>
      </DialogTitle>
      
      <DialogContent>
        {loading ? (
          <Box sx={{ display: 'flex', justifyContent: 'center', py: 4 }}>
            <CircularProgress />
          </Box>
        ) : (
          <Box>
            {error && (
              <Alert severity="error" sx={{ mb: 2 }}>
                {error}
              </Alert>
            )}
            
            {success && (
              <Alert severity="success" sx={{ mb: 2 }}>
                {success}
              </Alert>
            )}

            {/* Thông tin hiện tại */}
            {checkinInfo && (
              <Paper sx={{ p: 3, mb: 3 }}>
                <Typography variant="h6" gutterBottom>
                  Thông tin điểm danh
                </Typography>
                <Box sx={{ display: 'flex', gap: 2, flexWrap: 'wrap', alignItems: 'center' }}>
                  <Chip
                    label={`Ngày liên tiếp: ${checkinInfo.currentStreak}`}
                    color="primary"
                    variant="outlined"
                  />
                  <Chip
                    label={`Coin nhận được: ${checkinInfo.coinReward?.toLocaleString() || 0}`}
                    color="secondary"
                    variant="outlined"
                  />
                  <Chip
                    label={checkinInfo.canCheckinToday ? "Có thể điểm danh" : "Đã điểm danh hôm nay"}
                    color={checkinInfo.canCheckinToday ? "success" : "default"}
                  />
                  {/* Countdown timer */}
                  {!checkinInfo.canCheckinToday && countdown !== null && (
                    <Chip
                      label={`Đếm ngược: ${Math.floor(countdown/3600).toString().padStart(2,'0')}:${Math.floor((countdown%3600)/60).toString().padStart(2,'0')}:${(countdown%60).toString().padStart(2,'0')}`}
                      color="warning"
                      variant="outlined"
                    />
                  )}
                </Box>
              </Paper>
            )}

            {/* Bảng điểm danh 7 ngày */}
            <Typography variant="h6" gutterBottom>
              Bảng điểm danh 7 ngày
            </Typography>
            <Grid container spacing={2} sx={{ mb: 3 }}>
              {renderWeekGrid()}
            </Grid>
          </Box>
        )}
      </DialogContent>
      
      <DialogActions>
        <Button onClick={onClose}>Đóng</Button>
        {checkinInfo?.canCheckinToday && (
          <Button
            onClick={handleCheckin}
            variant="contained"
            disabled={checkingIn}
            startIcon={checkingIn ? <CircularProgress size={20} /> : null}
          >
            {checkingIn ? 'Đang điểm danh...' : 'Điểm danh ngay'}
          </Button>
        )}
      </DialogActions>
    </Dialog>
  );
};

export default DailyCheckinDialog; 