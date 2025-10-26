"use client";

import {
  Box,
  Button,
  Divider,
  Drawer,
  IconButton,
  List,
  ListItem,
  ListItemText,
  Stack,
  Typography
} from "@mui/material";
import CloseIcon from "@mui/icons-material/Close";

interface CartItem {
  menuItemId: number;
  name: string;
  quantity: number;
  price: number;
}

interface Props {
  open: boolean;
  onClose: () => void;
  items: CartItem[];
  onCheckout: () => void;
}

export default function CartDrawer({ open, onClose, items, onCheckout }: Props) {
  const total = items.reduce((sum, item) => sum + item.quantity * item.price, 0);

  return (
    <Drawer anchor="right" open={open} onClose={onClose} PaperProps={{ sx: { width: { xs: 320, sm: 400 } } }}>
      <Stack direction="row" alignItems="center" justifyContent="space-between" px={3} py={2}>
        <Typography variant="h6">Your Cart</Typography>
        <IconButton onClick={onClose} aria-label="Close cart">
          <CloseIcon />
        </IconButton>
      </Stack>
      <Divider />
      <List sx={{ flexGrow: 1 }}>
        {items.length === 0 && <Typography px={3} py={4}>Your cart is empty</Typography>}
        {items.map((item) => (
          <ListItem key={item.menuItemId} secondaryAction={<Typography>${(item.quantity * item.price).toFixed(2)}</Typography>}>
            <ListItemText primary={item.name} secondary={`Qty: ${item.quantity}`} />
          </ListItem>
        ))}
      </List>
      <Box px={3} py={2}>
        <Stack direction="row" justifyContent="space-between" mb={2}>
          <Typography fontWeight={700}>Total</Typography>
          <Typography fontWeight={700}>${total.toFixed(2)}</Typography>
        </Stack>
        <Button fullWidth variant="contained" disabled={items.length === 0} onClick={onCheckout}>
          Proceed to Checkout
        </Button>
      </Box>
    </Drawer>
  );
}
