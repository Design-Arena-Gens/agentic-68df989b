"use client";

import {
  Box,
  Card,
  CardContent,
  Chip,
  Divider,
  Stack,
  Typography
} from "@mui/material";
import dayjs from "dayjs";

const statusColors: Record<string, "default" | "primary" | "success" | "warning" | "error"> = {
  RECEIVED: "warning",
  PREPARING: "primary",
  READY: "success",
  COMPLETED: "default",
  CANCELLED: "error"
};

interface OrderItem {
  menuItem: { name: string };
  quantity: number;
  subTotal: number;
}

interface Props {
  orders: {
    id: number;
    status: string;
    totalAmount: number;
    createdAt: string;
    items: OrderItem[];
    estimatedReadyAt?: string;
  }[];
}

export default function OrderTimeline({ orders }: Props) {
  return (
    <Stack spacing={3}>
      {orders.map((order) => (
        <Card key={order.id} aria-label={`Order ${order.id} summary`}>
          <CardContent>
            <Stack direction={{ xs: "column", md: "row" }} justifyContent="space-between" alignItems={{ xs: "flex-start", md: "center" }} spacing={2}>
              <Box>
                <Typography variant="h6">Order #{order.id}</Typography>
                <Typography variant="body2" color="text.secondary">
                  Placed {dayjs(order.createdAt).format("MMM D, YYYY h:mm A")}
                </Typography>
              </Box>
              <Chip label={order.status} color={statusColors[order.status] ?? "default"} />
            </Stack>
            <Divider sx={{ my: 2 }} />
            <Stack spacing={1}>
              {order.items.map((item, index) => (
                <Stack key={`${order.id}-${index}`} direction="row" justifyContent="space-between" alignItems="center">
                  <Typography>{item.menuItem.name}</Typography>
                  <Typography color="text.secondary">
                    x{item.quantity} • ${item.subTotal.toFixed(2)}
                  </Typography>
                </Stack>
              ))}
            </Stack>
            <Divider sx={{ my: 2 }} />
            <Stack direction={{ xs: "column", md: "row" }} justifyContent="space-between" alignItems={{ xs: "flex-start", md: "center" }}>
              <Typography fontWeight={700}>Total: ${order.totalAmount.toFixed(2)}</Typography>
              {order.estimatedReadyAt && (
                <Typography variant="body2" color="text.secondary">
                  Est. ready: {dayjs(order.estimatedReadyAt).format("h:mm A")}
                </Typography>
              )}
            </Stack>
          </CardContent>
        </Card>
      ))}
    </Stack>
  );
}
