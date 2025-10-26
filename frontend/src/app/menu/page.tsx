"use client";

import { useEffect, useMemo, useState } from "react";
import { useQuery } from "@tanstack/react-query";
import { fetchCategories, fetchMenu } from "@/lib/api";
import AppShell from "@/components/layout/AppShell";
import {
  Box,
  Button,
  Chip,
  Container,
  Grid,
  IconButton,
  InputAdornment,
  Stack,
  TextField,
  Typography
} from "@mui/material";
import GridIcon from "@mui/icons-material/GridView";
import TuneIcon from "@mui/icons-material/Tune";
import MenuItemCard from "@/components/menu/MenuItemCard";
import CartDrawer from "@/components/menu/CartDrawer";
import SearchIcon from "@mui/icons-material/Search";
import { useAuth } from "@/context/AuthContext";
import { createOrder } from "@/lib/api";

interface CartItem {
  menuItemId: number;
  name: string;
  quantity: number;
  price: number;
}

export default function MenuPage() {
  const { token } = useAuth();
  const [search, setSearch] = useState("");
  const [selectedCategory, setSelectedCategory] = useState<number | null>(null);
  const [cart, setCart] = useState<CartItem[]>([]);
  const [drawerOpen, setDrawerOpen] = useState(false);
  const { data: items = [] } = useQuery({ queryKey: ["menu"], queryFn: fetchMenu });
  const { data: categories = [] } = useQuery({ queryKey: ["categories"], queryFn: fetchCategories });
  const [status, setStatus] = useState<string | null>(null);

  const filteredItems = useMemo(() => {
    return items.filter((item: any) => {
      const matchesCategory = selectedCategory ? item.category?.id === selectedCategory : true;
      const matchesSearch = search
        ? item.name.toLowerCase().includes(search.toLowerCase()) || item.description?.toLowerCase().includes(search.toLowerCase())
        : true;
      return matchesCategory && matchesSearch;
    });
  }, [items, selectedCategory, search]);

  const handleAddToCart = (id: number) => {
    const item = items.find((menu: any) => menu.id === id);
    if (!item) return;
    setCart((prev) => {
      const existing = prev.find((cartItem) => cartItem.menuItemId === id);
      if (existing) {
        return prev.map((cartItem) =>
          cartItem.menuItemId === id ? { ...cartItem, quantity: cartItem.quantity + 1 } : cartItem
        );
      }
      return [...prev, { menuItemId: id, name: item.name, quantity: 1, price: item.price }];
    });
  };

  const handleCheckout = async () => {
    if (!token) {
      setStatus("Please login to complete your order.");
      return;
    }
    try {
      await createOrder(token, {
        items: cart.map((item) => ({ menuItemId: item.menuItemId, quantity: item.quantity }))
      });
      setStatus("Order placed successfully!");
      setCart([]);
      setDrawerOpen(false);
    } catch (error: any) {
      setStatus(error?.message ?? "Unable to place order");
    }
  };

  useEffect(() => {
    if (cart.length > 0) {
      setDrawerOpen(true);
    }
  }, [cart.length]);

  return (
    <AppShell>
      <Container maxWidth="lg">
        <Stack spacing={4}>
          <Stack direction={{ xs: "column", md: "row" }} justifyContent="space-between" alignItems={{ xs: "flex-start", md: "center" }}>
            <Box>
              <Typography variant="h3" gutterBottom>
                Discover the menu
              </Typography>
              <Typography variant="body1" color="text.secondary">
                Filter by categories, search dishes, and view dietary information instantly.
              </Typography>
            </Box>
            <Stack direction="row" spacing={1}>
              <IconButton>
                <GridIcon />
              </IconButton>
              <IconButton>
                <TuneIcon />
              </IconButton>
            </Stack>
          </Stack>
          {status && (
            <Typography role="alert" color="primary.main">
              {status}
            </Typography>
          )}
          <Stack direction={{ xs: "column", md: "row" }} spacing={2} alignItems={{ xs: "stretch", md: "center" }}>
            <TextField
              placeholder="Search dishes, ingredients, or dietary tags"
              fullWidth
              value={search}
              onChange={(event) => setSearch(event.target.value)}
              InputProps={{
                startAdornment: (
                  <InputAdornment position="start">
                    <SearchIcon />
                  </InputAdornment>
                )
              }}
              inputProps={{ "aria-label": "Search menu" }}
            />
            <Button variant="contained" onClick={() => setDrawerOpen(true)} disabled={cart.length === 0}>
              View Cart ({cart.reduce((sum, item) => sum + item.quantity, 0)})
            </Button>
          </Stack>
          <Stack direction="row" spacing={1} flexWrap="wrap">
            <Chip
              label="All"
              clickable
              color={selectedCategory === null ? "primary" : "default"}
              onClick={() => setSelectedCategory(null)}
            />
            {categories.map((category: any) => (
              <Chip
                key={category.id}
                label={category.name}
                clickable
                color={selectedCategory === category.id ? "primary" : "default"}
                onClick={() => setSelectedCategory(category.id)}
              />
            ))}
          </Stack>
          <Grid container spacing={3}>
            {filteredItems.map((item: any) => (
              <Grid item xs={12} sm={6} md={4} key={item.id}>
                <MenuItemCard item={item} onAdd={handleAddToCart} />
              </Grid>
            ))}
          </Grid>
        </Stack>
      </Container>
      <CartDrawer open={drawerOpen} onClose={() => setDrawerOpen(false)} items={cart} onCheckout={handleCheckout} />
    </AppShell>
  );
}
