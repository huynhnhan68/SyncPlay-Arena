import React, { useState, useEffect } from 'react';
import {
  Box,
  Typography,
  Paper,
  Table,
  TableBody,
  TableCell,
  TableContainer,
  TableHead,
  TableRow,
  Tabs,
  Tab,
  TextField,
  Button,
  FormControl,
  InputLabel,
  Select,
  MenuItem,
  Alert,
  CircularProgress,
  Chip
} from '@mui/material';
import { CardGiftcard, People, Send, History } from '@mui/icons-material';
import axios from 'axios';

function TabPanel({ children, value, index, ...other }) {
  return (
    <div
      role="tabpanel"
      hidden={value !== index}
      id={`reward-tabpanel-${index}`}
      aria-labelledby={`reward-tab-${index}`}
      {...other}
    >
      {value === index && (
        <Box sx={{ p: 3 }}>
          {children}
        </Box>
      )}
    </div>
  );
}

function RewardDistributionPage() {
  const [tabValue, setTabValue] = useState(0);
  const [topUsers, setTopUsers] = useState([]);
  const [cardTypes, setCardTypes] = useState([]);
  const [rewardHistory, setRewardHistory] = useState([]);
  const [loading, setLoading] = useState(false);
  const [sending, setSending] = useState(false);
  const [error, setError] = useState('');
  const [success, setSuccess] = useState('');

  // Form state
  const [selectedUser, setSelectedUser] = useState('');
  const [cardCode, setCardCode] = useState('');
  const [serialCode, setSerialCode] = useState('');
  const [denomination, setDenomination] = useState('');
  const [cardTypeID, setCardTypeID] = useState('');
  const [expiryDate, setExpiryDate] = useState('');
  const [topRank, setTopRank] = useState('');

  useEffect(() => {
    fetchTopUsers();
    fetchCardTypes();
    fetchRewardHistory();
  }, []);

  const fetchTopUsers = async () => {
    try {
      setLoading(true);
      const response = await axios.get('http://localhost:8080/api/admin/rewards/top-users');
      setTopUsers(response.data);
    } catch (error) {
      console.error('Error fetching top users:', error);
      setError('Không thể tải danh sách users');
    } finally {
      setLoading(false);
    }
  };

  const fetchCardTypes = async () => {
    try {
      const response = await axios.get('http://localhost:8080/api/admin/rewards/card-types');
      setCardTypes(response.data);
    } catch (error) {
      console.error('Error fetching card types:', error);
      setError('Không thể tải danh sách loại thẻ');
    }
  };

  const fetchRewardHistory = async () => {
    try {
      const response = await axios.get('http://localhost:8080/api/admin/rewards/history');
      setRewardHistory(response.data);
    } catch (error) {
      console.error('Error fetching reward history:', error);
      setError('Không thể tải lịch sử phát thưởng');
    }
  };

  const handleSendCard = async () => {
    if (!selectedUser || !cardCode || !serialCode || !denomination || !cardTypeID) {
      setError('Vui lòng điền đầy đủ thông tin');
      return;
    }

    try {
      setSending(true);
      setError('');
      setSuccess('');

      const response = await axios.post('http://localhost:8080/api/admin/rewards/send-card', null, {
        params: {
          userID: selectedUser,
          cardTypeID: cardTypeID,
          cardCode: cardCode,
          serialCode: serialCode,
          denomination: denomination,
          expiryDate: expiryDate,
          topRank: topRank || null
        }
      });

      setSuccess('Phát thẻ cào thành công! Email đã được gửi đến user.');
      
      // Reset form
      setSelectedUser('');
      setCardCode('');
      setSerialCode('');
      setDenomination('');
      setCardTypeID('');
      setExpiryDate('');
      setTopRank('');
      
      // Refresh history
      fetchRewardHistory();
      
    } catch (error) {
      console.error('Error sending card:', error);
      setError('Có lỗi xảy ra khi phát thẻ cào');
    } finally {
      setSending(false);
    }
  };

  const handleTabChange = (event, newValue) => {
    setTabValue(newValue);
  };

  const getTopRankLabel = (rank) => {
    if (!rank) return 'Không có';
    return `Top ${rank}`;
  };

  const formatDate = (dateString) => {
    if (!dateString) return '';
    return new Date(dateString).toLocaleString('vi-VN');
  };

  return (
    <Box>
      <Typography variant="h4" gutterBottom sx={{ display: 'flex', alignItems: 'center', gap: 2 }}>
        <CardGiftcard color="primary" />
        Phát thưởng
      </Typography>

      <Paper sx={{ width: '100%', mb: 2 }}>
        <Tabs value={tabValue} onChange={handleTabChange} aria-label="reward tabs">
          <Tab 
            icon={<People />} 
            label="Top 10 Users" 
            iconPosition="start"
          />
          <Tab 
            icon={<CardGiftcard />} 
            label="Phát thưởng" 
            iconPosition="start"
          />
          <Tab 
            icon={<History />} 
            label="Lịch sử phát thưởng" 
            iconPosition="start"
          />
        </Tabs>
      </Paper>

      {/* Tab 1: Top 10 Users */}
      <TabPanel value={tabValue} index={0}>
        <Typography variant="h6" gutterBottom>
          Danh sách 10 user có số coin cao nhất
        </Typography>
        
        {loading ? (
          <Box sx={{ display: 'flex', justifyContent: 'center', py: 4 }}>
            <CircularProgress />
          </Box>
        ) : (
          <TableContainer component={Paper}>
            <Table>
              <TableHead>
                <TableRow>
                  <TableCell>STT</TableCell>
                  <TableCell>Username</TableCell>
                  <TableCell>Email</TableCell>
                  <TableCell align="right">Số coin</TableCell>
                </TableRow>
              </TableHead>
              <TableBody>
                {topUsers.map((user, index) => (
                  <TableRow key={user.userID}>
                    <TableCell>{index + 1}</TableCell>
                    <TableCell>
                      <Chip label={user.username} color="primary" variant="outlined" />
                    </TableCell>
                    <TableCell>{user.userEmail}</TableCell>
                    <TableCell align="right">
                      <Chip 
                        label={`${user.denomination?.toLocaleString() || 0} coin`} 
                        color="secondary" 
                        variant="outlined" 
                      />
                    </TableCell>
                  </TableRow>
                ))}
              </TableBody>
            </Table>
          </TableContainer>
        )}
      </TabPanel>

      {/* Tab 2: Phát thưởng */}
      <TabPanel value={tabValue} index={1}>
        <Typography variant="h6" gutterBottom>
          Phát thẻ cào cho user
        </Typography>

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

        <Paper sx={{ p: 3 }}>
          <Box sx={{ display: 'flex', flexDirection: 'column', gap: 2 }}>
            {/* Chọn user */}
            <FormControl fullWidth>
              <InputLabel>Chọn user</InputLabel>
              <Select
                value={selectedUser}
                onChange={(e) => setSelectedUser(e.target.value)}
                label="Chọn user"
              >
                {topUsers.map((user) => (
                  <MenuItem key={user.userID} value={user.userID}>
                    {user.username} - {user.userEmail}
                  </MenuItem>
                ))}
              </Select>
            </FormControl>

            {/* Chọn Top Rank */}
            <FormControl fullWidth>
              <InputLabel>Top Rank (tùy chọn)</InputLabel>
              <Select
                value={topRank}
                onChange={(e) => setTopRank(e.target.value)}
                label="Top Rank (tùy chọn)"
              >
                <MenuItem value="">
                  <em>Không có</em>
                </MenuItem>
                <MenuItem value={1}>Top 1</MenuItem>
                <MenuItem value={2}>Top 2</MenuItem>
                <MenuItem value={3}>Top 3</MenuItem>
              </Select>
            </FormControl>

            {/* Loại thẻ cào */}
            <FormControl fullWidth>
              <InputLabel>Loại thẻ cào</InputLabel>
              <Select
                value={cardTypeID}
                onChange={(e) => setCardTypeID(e.target.value)}
                label="Loại thẻ cào"
              >
                {cardTypes.map((cardType) => (
                  <MenuItem key={cardType.cardTypeID} value={cardType.cardTypeID}>
                    {cardType.cardTypeName}
                  </MenuItem>
                ))}
              </Select>
            </FormControl>

            {/* Mã thẻ */}
            <TextField
              fullWidth
              label="Mã thẻ"
              value={cardCode}
              onChange={(e) => setCardCode(e.target.value)}
              placeholder="Nhập mã thẻ"
            />

            {/* Mã seri */}
            <TextField
              fullWidth
              label="Mã seri"
              value={serialCode}
              onChange={(e) => setSerialCode(e.target.value)}
              placeholder="Nhập mã seri"
            />

            {/* Mệnh giá */}
            <TextField
              fullWidth
              label="Mệnh giá"
              type="number"
              value={denomination}
              onChange={(e) => setDenomination(e.target.value)}
              placeholder="Nhập mệnh giá thẻ"
            />

            {/* Hạn sử dụng */}
            <TextField
              fullWidth
              label="Hạn sử dụng (tùy chọn)"
              type="date"
              value={expiryDate}
              onChange={(e) => setExpiryDate(e.target.value)}
              InputLabelProps={{
                shrink: true,
              }}
            />

            {/* Nút gửi */}
            <Button
              variant="contained"
              startIcon={sending ? <CircularProgress size={20} /> : <Send />}
              onClick={handleSendCard}
              disabled={sending || !selectedUser || !cardCode || !serialCode || !denomination || !cardTypeID}
              sx={{ mt: 2 }}
            >
              {sending ? 'Đang gửi...' : 'Gửi thẻ cào'}
            </Button>
          </Box>
        </Paper>
      </TabPanel>

      {/* Tab 3: Lịch sử phát thưởng */}
      <TabPanel value={tabValue} index={2}>
        <Typography variant="h6" gutterBottom>
          Lịch sử phát thưởng
        </Typography>
        
        <TableContainer component={Paper}>
          <Table>
            <TableHead>
              <TableRow>
                <TableCell>STT</TableCell>
                <TableCell>Username</TableCell>
                <TableCell>Email</TableCell>
                <TableCell>Loại thẻ</TableCell>
                <TableCell>Mã thẻ</TableCell>
                <TableCell>Mã seri</TableCell>
                <TableCell>Mệnh giá</TableCell>
                <TableCell>Top Rank</TableCell>
                <TableCell>Trạng thái</TableCell>
                <TableCell>Ngày gửi</TableCell>
              </TableRow>
            </TableHead>
            <TableBody>
              {rewardHistory.map((reward, index) => (
                <TableRow key={reward.rewardCardID}>
                  <TableCell>{index + 1}</TableCell>
                  <TableCell>
                    <Chip label={reward.username} color="primary" variant="outlined" />
                  </TableCell>
                  <TableCell>{reward.userEmail}</TableCell>
                  <TableCell>{reward.cardTypeName}</TableCell>
                  <TableCell>{reward.cardCode}</TableCell>
                  <TableCell>{reward.serialCode}</TableCell>
                  <TableCell>
                    <Chip 
                      label={`${reward.denomination?.toLocaleString() || 0}₫`} 
                      color="secondary" 
                      variant="outlined" 
                    />
                  </TableCell>
                  <TableCell>
                    {reward.topRank ? (
                      <Chip 
                        label={`Top ${reward.topRank}`} 
                        color="success" 
                        variant="outlined" 
                      />
                    ) : (
                      <Chip label="Không có" color="default" variant="outlined" />
                    )}
                  </TableCell>
                  <TableCell>
                    <Chip 
                      label={reward.status === 'sent' ? 'Đã gửi' : reward.status} 
                      color={reward.status === 'sent' ? 'success' : 'warning'} 
                      variant="outlined" 
                    />
                  </TableCell>
                  <TableCell>{formatDate(reward.sentAt)}</TableCell>
                </TableRow>
              ))}
            </TableBody>
          </Table>
        </TableContainer>
      </TabPanel>
    </Box>
  );
}

export default RewardDistributionPage;
