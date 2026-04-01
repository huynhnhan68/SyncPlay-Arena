import React, { useEffect, useState } from "react";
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
  Button, 
  IconButton, 
  Dialog, 
  DialogTitle, 
  DialogContent, 
  DialogActions, 
  TextField, 
  MenuItem, 
  Select, 
  InputLabel, 
  FormControl,
  Snackbar, 
  Alert, 
  TablePagination,
  Chip,
  Avatar,
  styled
} from "@mui/material";
import EditIcon from "@mui/icons-material/Edit";
import DeleteIcon from "@mui/icons-material/Delete";
import AddIcon from "@mui/icons-material/Add";
import PeopleIcon from "@mui/icons-material/People";
import AdminPanelSettingsIcon from "@mui/icons-material/AdminPanelSettings";
import axios from "axios";

// Styled Components
const UserContainer = styled(Box)(({ theme }) => ({
  minHeight: "100vh",
  background: "linear-gradient(135deg, #f5f7fa 0%, #c3cfe2 100%)",
  padding: "24px",
  paddingTop: "100px",
}));

const UserHeader = styled(Box)(({ theme }) => ({
  textAlign: "center",
  marginBottom: "40px",
  "& .main-title": {
    fontSize: "2.5rem",
    fontWeight: 700,
    background: "linear-gradient(135deg, #1e3c72 0%, #667eea 100%)",
    WebkitBackgroundClip: "text",
    WebkitTextFillColor: "transparent",
    backgroundClip: "text",
    marginBottom: "10px",
    display: "flex",
    alignItems: "center",
    justifyContent: "center",
    gap: "15px",
  },
  "& .subtitle": {
    fontSize: "1.1rem",
    color: "#666",
    fontWeight: 500,
  }
}));

const ActionButton = styled(Button)(({ theme }) => ({
  background: "linear-gradient(135deg, #667eea 0%, #764ba2 100%)",
  borderRadius: "25px",
  padding: "12px 32px",
  fontSize: "1.1rem",
  fontWeight: 600,
  textTransform: "none",
  boxShadow: "0 4px 15px rgba(102, 126, 234, 0.4)",
  transition: "all 0.3s ease",
  "&:hover": {
    background: "linear-gradient(135deg, #5a6fd8 0%, #6a4190 100%)",
    transform: "translateY(-2px)",
    boxShadow: "0 6px 20px rgba(102, 126, 234, 0.6)",
  }
}));

const StyledTableContainer = styled(TableContainer)(({ theme }) => ({
  background: "rgba(255,255,255,0.9)",
  backdropFilter: "blur(10px)",
  borderRadius: "20px",
  border: "1px solid rgba(255,255,255,0.2)",
  boxShadow: "0 8px 32px rgba(0,0,0,0.1)",
  overflow: "hidden",
}));

const StyledTable = styled(Table)(({ theme }) => ({
  "& .MuiTableHead-root": {
    background: "linear-gradient(135deg, #1e3c72 0%, #667eea 100%)",
    "& .MuiTableCell-head": {
      color: "white",
      fontWeight: 600,
      fontSize: "1rem",
    }
  },
  "& .MuiTableBody-root": {
    "& .MuiTableRow-root": {
      transition: "all 0.3s ease",
      "&:hover": {
        background: "rgba(102, 126, 234, 0.05)",
        transform: "scale(1.01)",
      },
      "&:nth-of-type(even)": {
        background: "rgba(0,0,0,0.02)",
      }
    },
    "& .MuiTableCell-body": {
      borderBottom: "1px solid rgba(0,0,0,0.1)",
      fontSize: "0.95rem",
    }
  }
}));

const UserAvatar = styled(Avatar)(({ theme, role }) => ({
  width: "40px",
  height: "40px",
  background: role === 'admin' 
    ? "linear-gradient(135deg, #f44336 0%, #d32f2f 100%)"
    : role === 'dev'
    ? "linear-gradient(135deg, #ff9800 0%, #f57c00 100%)"
    : "linear-gradient(135deg, #4caf50 0%, #388e3c 100%)",
  marginRight: "12px",
  border: "2px solid rgba(255,255,255,0.8)",
}));

const RoleChip = styled(Chip)(({ theme, role }) => ({
  background: role === 'admin' 
    ? "linear-gradient(135deg, #f44336 0%, #d32f2f 100%)"
    : role === 'dev'
    ? "linear-gradient(135deg, #ff9800 0%, #f57c00 100%)"
    : "linear-gradient(135deg, #4caf50 0%, #388e3c 100%)",
  color: "white",
  fontWeight: 600,
  borderRadius: "15px",
  "& .MuiChip-label": {
    fontSize: "0.85rem",
  }
}));

const CoinChip = styled(Chip)(({ theme }) => ({
  background: "linear-gradient(135deg, #ffd700 0%, #ffb300 100%)",
  color: "#333",
  fontWeight: 600,
  borderRadius: "15px",
  "& .MuiChip-label": {
    fontSize: "0.85rem",
  }
}));

const StyledDialog = styled(Dialog)(({ theme }) => ({
  "& .MuiDialog-paper": {
    borderRadius: "20px",
    background: "rgba(255,255,255,0.95)",
    backdropFilter: "blur(10px)",
  }
}));

const StyledTextField = styled(TextField)(({ theme }) => ({
  "& .MuiOutlinedInput-root": {
    borderRadius: "15px",
    "&:hover .MuiOutlinedInput-notchedOutline": {
      borderColor: "#667eea",
    },
    "&.Mui-focused .MuiOutlinedInput-notchedOutline": {
      borderColor: "#667eea",
    },
  }
}));

const StyledFormControl = styled(FormControl)(({ theme }) => ({
  "& .MuiOutlinedInput-root": {
    borderRadius: "15px",
    "&:hover .MuiOutlinedInput-notchedOutline": {
      borderColor: "#667eea",
    },
    "&.Mui-focused .MuiOutlinedInput-notchedOutline": {
      borderColor: "#667eea",
    },
  }
}));

const ActionIconButton = styled(IconButton)(({ theme }) => ({
  background: "rgba(102, 126, 234, 0.1)",
  border: "1px solid rgba(102, 126, 234, 0.2)",
  marginLeft: "8px",
  transition: "all 0.3s ease",
  "&:hover": {
    background: "rgba(102, 126, 234, 0.2)",
    transform: "scale(1.1)",
  }
}));

function UserPage() {
  const [users, setUsers] = useState([]);
  const [openDialog, setOpenDialog] = useState(false);
  const [editUser, setEditUser] = useState(null);
  const [roles, setRoles] = useState(["user", "dev", "admin"]);
  const [form, setForm] = useState({ username: "", email: "", role: "user", password: "" });
  const [formError, setFormError] = useState({});
  const [snackbar, setSnackbar] = useState({ open: false, message: "", severity: "success" });

  // Pagination
  const [page, setPage] = useState(0);
  const [rowsPerPage, setRowsPerPage] = useState(10);

  useEffect(() => {
    fetchUsers();
  }, []);

  const fetchUsers = () => {
    axios.get("http://localhost:8080/api/admin/users")
      .then(res => {
        console.log("Users data:", res.data);
        setUsers(res.data);
      })
      .catch(err => {
        console.error("Error fetching users:", err);
        setSnackbar({ open: true, message: "Lỗi tải danh sách user!", severity: "error" });
      });
  };

  const handleOpenDialog = (user = null) => {
    setEditUser(user);
    setFormError({});
    if (user) {
      setForm({
        username: user.username,
        email: user.email,
        role: user.roleName || "user",
        password: ""
      });
    } else {
      setForm({ username: "", email: "", role: "user", password: "" });
    }
    setOpenDialog(true);
  };

  const handleCloseDialog = () => {
    setOpenDialog(false);
    setEditUser(null);
    setFormError({});
  };

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const validateForm = () => {
    let err = {};
    if (!form.username.trim()) err.username = "Tên đăng nhập không được để trống";
    if (!form.email.trim()) err.email = "Email không được để trống";
    else if (!/\S+@\S+\.\S+/.test(form.email)) err.email = "Email không hợp lệ";
    if (!form.role) err.role = "Role không được để trống";
    if (!editUser && !form.password) err.password = "Mật khẩu không được để trống";
    return err;
  };

  const handleSave = async () => {
    const err = validateForm();
    setFormError(err);
    if (Object.keys(err).length > 0) return;

    try {
      if (editUser) {
        await axios.put(`http://localhost:8080/api/admin/users/${editUser.userID}`, form);
        setSnackbar({ open: true, message: "Cập nhật user thành công!", severity: "success" });
      } else {
        await axios.post("http://localhost:8080/api/admin/users", form);
        setSnackbar({ open: true, message: "Thêm user thành công!", severity: "success" });
      }
      handleCloseDialog();
      fetchUsers();
    } catch (err) {
      setSnackbar({ open: true, message: err.response?.data || "Lỗi thao tác!", severity: "error" });
    }
  };

  const handleDelete = async (userID) => {
    if (window.confirm("Bạn có chắc chắn muốn xóa user này?")) {
      try {
        await axios.delete(`http://localhost:8080/api/admin/users/${userID}`);
        setSnackbar({ open: true, message: "Xóa user thành công!", severity: "success" });
        fetchUsers();
      } catch (err) {
        setSnackbar({ open: true, message: err.response?.data || "Lỗi thao tác!", severity: "error" });
      }
    }
  };

  const handleChangePage = (event, newPage) => setPage(newPage);
  const handleChangeRowsPerPage = (event) => {
    setRowsPerPage(parseInt(event.target.value, 10));
    setPage(0);
  };

  const getRoleColor = (role) => {
    switch (role) {
      case 'admin': return '#f44336';
      case 'dev': return '#ff9800';
      default: return '#4caf50';
    }
  };

  return (
    <UserContainer>
      <UserHeader>
        <Typography className="main-title">
          <PeopleIcon sx={{ fontSize: "2.5rem" }} />
          Quản lý Người Dùng
        </Typography>
        <Typography className="subtitle">
          Quản lý tài khoản và phân quyền người dùng hệ thống
        </Typography>
      </UserHeader>

      <Box sx={{ textAlign: "center", marginBottom: "30px" }}>
        <ActionButton
          variant="contained"
          startIcon={<AddIcon />}
          onClick={() => handleOpenDialog()}
        >
          Thêm Người Dùng Mới
        </ActionButton>
      </Box>

      <StyledTableContainer>
        <StyledTable>
          <TableHead>
            <TableRow>
              <TableCell>Người Dùng</TableCell>
              <TableCell>Email</TableCell>
              <TableCell>Vai Trò</TableCell>
              <TableCell>Coin</TableCell>
              <TableCell>Ngày Tạo</TableCell>
              <TableCell align="center">Hành Động</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {users.slice(page * rowsPerPage, page * rowsPerPage + rowsPerPage).map((user) => (
              <TableRow key={user.userID}>
                <TableCell>
                  <Box sx={{ display: "flex", alignItems: "center" }}>
                    <UserAvatar role={user.roleName}>
                      {user.username[0]?.toUpperCase()}
                    </UserAvatar>
                    <Typography variant="subtitle1" sx={{ fontWeight: 600 }}>
                      {user.username}
                    </Typography>
                  </Box>
                </TableCell>
                <TableCell>
                  <Typography variant="body2" color="text.secondary">
                    {user.email}
                  </Typography>
                </TableCell>
                <TableCell>
                  <RoleChip 
                    label={user.roleName} 
                    role={user.roleName}
                    size="small"
                  />
                </TableCell>
                <TableCell>
                  <CoinChip 
                    label={`${user.coinAmount || 0} coin`}
                    size="small"
                  />
                </TableCell>
                <TableCell>
                  <Typography variant="body2" color="text.secondary">
                    {user.createdAt ? user.createdAt.replace("T", " ").slice(0, 19) : ""}
                  </Typography>
                </TableCell>
                <TableCell align="center">
                  <ActionIconButton 
                    color="primary" 
                    onClick={() => handleOpenDialog(user)}
                    title="Chỉnh sửa"
                  >
                    <EditIcon />
                  </ActionIconButton>
                  <ActionIconButton 
                    color="error" 
                    onClick={() => handleDelete(user.userID)}
                    title="Xóa"
                  >
                    <DeleteIcon />
                  </ActionIconButton>
                </TableCell>
              </TableRow>
            ))}
            {users.length === 0 && (
              <TableRow>
                <TableCell colSpan={6} align="center" sx={{ padding: "40px" }}>
                  <Box sx={{ textAlign: "center" }}>
                    <PeopleIcon sx={{ fontSize: "4rem", color: "#ccc", mb: 2 }} />
                    <Typography variant="h6" color="text.secondary" sx={{ mb: 1 }}>
                      Chưa có người dùng nào
                    </Typography>
                    <Typography variant="body2" color="text.secondary">
                      Hãy thêm người dùng đầu tiên!
                    </Typography>
                  </Box>
                </TableCell>
              </TableRow>
            )}
          </TableBody>
        </StyledTable>
        <TablePagination
          component="div"
          count={users.length}
          page={page}
          onPageChange={handleChangePage}
          rowsPerPage={rowsPerPage}
          onRowsPerPageChange={handleChangeRowsPerPage}
          rowsPerPageOptions={[5, 10, 25]}
          labelRowsPerPage="Số hàng mỗi trang:"
          labelDisplayedRows={({ from, to, count }) => `${from}-${to} của ${count}`}
        />
      </StyledTableContainer>

      <StyledDialog open={openDialog} onClose={handleCloseDialog} maxWidth="sm" fullWidth>
        <DialogTitle sx={{ 
          background: "linear-gradient(135deg, #1e3c72 0%, #667eea 100%)",
          color: "white",
          borderRadius: "20px 20px 0 0"
        }}>
          {editUser ? "Chỉnh sửa người dùng" : "Thêm người dùng mới"}
        </DialogTitle>
        <DialogContent sx={{ padding: "24px" }}>
          <StyledTextField
            label="Tên đăng nhập"
            name="username"
            value={form.username}
            onChange={handleChange}
            fullWidth
            margin="normal"
            error={!!formError.username}
            helperText={formError.username}
          />
          <StyledTextField
            label="Email"
            name="email"
            value={form.email}
            onChange={handleChange}
            fullWidth
            margin="normal"
            error={!!formError.email}
            helperText={formError.email}
          />
          <StyledFormControl fullWidth margin="normal" error={!!formError.role}>
            <InputLabel>Vai trò</InputLabel>
            <Select
              name="role"
              value={form.role}
              label="Vai trò"
              onChange={handleChange}
            >
              {roles.map((role) => (
                <MenuItem key={role} value={role}>
                  <Box sx={{ display: "flex", alignItems: "center", gap: 1 }}>
                    <RoleChip label={role} role={role} size="small" />
                  </Box>
                </MenuItem>
              ))}
            </Select>
            {formError.role && <Typography color="error" variant="caption">{formError.role}</Typography>}
          </StyledFormControl>
          <StyledTextField
            label="Mật khẩu"
            name="password"
            type="password"
            value={form.password}
            onChange={handleChange}
            fullWidth
            margin="normal"
            error={!!formError.password}
            helperText={formError.password || (editUser ? "Để trống nếu không đổi mật khẩu" : "")}
          />
        </DialogContent>
        <DialogActions sx={{ padding: "16px 24px 24px" }}>
          <Button 
            onClick={handleCloseDialog}
            sx={{ 
              borderRadius: "15px",
              textTransform: "none",
              fontWeight: 600
            }}
          >
            Hủy
          </Button>
          <Button 
            onClick={handleSave} 
            variant="contained"
            sx={{ 
              borderRadius: "15px",
              background: "linear-gradient(135deg, #667eea 0%, #764ba2 100%)",
              textTransform: "none",
              fontWeight: 600,
              "&:hover": {
                background: "linear-gradient(135deg, #5a6fd8 0%, #6a4190 100%)",
              }
            }}
          >
            {editUser ? "Cập nhật" : "Thêm mới"}
          </Button>
        </DialogActions>
      </StyledDialog>

      <Snackbar
        open={snackbar.open}
        autoHideDuration={3000}
        onClose={() => setSnackbar({ ...snackbar, open: false })}
        anchorOrigin={{ vertical: "top", horizontal: "center" }}
      >
        <Alert 
          severity={snackbar.severity} 
          onClose={() => setSnackbar({ ...snackbar, open: false })}
          sx={{ 
            borderRadius: "15px",
            background: snackbar.severity === "success" 
              ? "linear-gradient(135deg, #4caf50 0%, #388e3c 100%)"
              : "linear-gradient(135deg, #f44336 0%, #d32f2f 100%)",
            color: "white"
          }}
        >
          {snackbar.message}
        </Alert>
      </Snackbar>
    </UserContainer>
  );
}

export default UserPage; 