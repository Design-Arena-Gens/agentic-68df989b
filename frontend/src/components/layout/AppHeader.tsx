"use client";

import {
  AppBar,
  Avatar,
  Box,
  Button,
  Container,
  IconButton,
  Menu,
  MenuItem,
  Toolbar,
  Typography
} from "@mui/material";
import MenuIcon from "@mui/icons-material/Menu";
import Link from "next/link";
import { useState } from "react";
import { useAuth } from "@/context/AuthContext";

const navLinks = [
  { label: "Home", href: "/" },
  { label: "Menu", href: "/menu" },
  { label: "Orders", href: "/orders" }
];

export default function AppHeader() {
  const { user, logout } = useAuth();
  const [anchorEl, setAnchorEl] = useState<null | HTMLElement>(null);
  const [menuAnchor, setMenuAnchor] = useState<null | HTMLElement>(null);

  const open = Boolean(anchorEl);
  const menuOpen = Boolean(menuAnchor);

  return (
    <AppBar position="sticky" color="transparent" elevation={0} sx={{ backdropFilter: "blur(6px)" }}>
      <Container maxWidth="lg">
        <Toolbar disableGutters sx={{ display: "flex", justifyContent: "space-between" }}>
          <Box display="flex" alignItems="center" gap={2}>
            <Typography variant="h6" component={Link} href="/" sx={{ textDecoration: "none", fontWeight: 700, color: "primary.main" }}>
              Canteen+
            </Typography>
            <Box sx={{ display: { xs: "none", md: "flex" }, gap: 2 }}>
              {navLinks.map((link) => (
                <Button key={link.href} component={Link} href={link.href} color="inherit">
                  {link.label}
                </Button>
              ))}
              {user?.role === "ADMIN" && (
                <Button component={Link} href="/admin" color="inherit">
                  Admin
                </Button>
              )}
            </Box>
          </Box>
          <Box sx={{ display: "flex", alignItems: "center", gap: 2 }}>
            <IconButton sx={{ display: { xs: "flex", md: "none" } }} onClick={(event) => setMenuAnchor(event.currentTarget)}>
              <MenuIcon />
            </IconButton>
            <Menu anchorEl={menuAnchor} open={menuOpen} onClose={() => setMenuAnchor(null)}>
              {navLinks.map((link) => (
                <MenuItem key={link.href} component={Link} href={link.href} onClick={() => setMenuAnchor(null)}>
                  {link.label}
                </MenuItem>
              ))}
              {user?.role === "ADMIN" && (
                <MenuItem component={Link} href="/admin" onClick={() => setMenuAnchor(null)}>
                  Admin
                </MenuItem>
              )}
            </Menu>
            {user ? (
              <>
                <IconButton onClick={(event) => setAnchorEl(event.currentTarget)} sx={{ p: 0 }}>
                  <Avatar alt={user.firstName} src={user.avatarUrl}>
                    {user.firstName?.[0]}
                  </Avatar>
                </IconButton>
                <Menu anchorEl={anchorEl} open={open} onClose={() => setAnchorEl(null)}>
                  <MenuItem component={Link} href="/dashboard">
                    Profile
                  </MenuItem>
                  <MenuItem
                    onClick={() => {
                      logout();
                      setAnchorEl(null);
                    }}
                  >
                    Logout
                  </MenuItem>
                </Menu>
              </>
            ) : (
              <Button variant="contained" component={Link} href="/login">
                Login
              </Button>
            )}
          </Box>
        </Toolbar>
      </Container>
    </AppBar>
  );
}
