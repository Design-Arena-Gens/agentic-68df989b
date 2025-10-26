"use client";

import { Container, Stack, Typography } from "@mui/material";
import ProtectedRoute from "@/components/layout/ProtectedRoute";
import { useAuth } from "@/context/AuthContext";
import { useQuery } from "@tanstack/react-query";
import { fetchOrders } from "@/lib/api";
import OrderTimeline from "@/components/orders/OrderTimeline";
import AppShell from "@/components/layout/AppShell";

export default function OrdersPage() {
  const { token } = useAuth();
  const { data: orders = [], isLoading } = useQuery({
    queryKey: ["orders"],
    queryFn: () => fetchOrders(token ?? ""),
    enabled: Boolean(token)
  });

  return (
    <ProtectedRoute>
      <AppShell>
        <Container maxWidth="md">
          <Stack spacing={4}>
            <Typography variant="h3">My Orders</Typography>
            {isLoading ? <Typography>Loading orders...</Typography> : <OrderTimeline orders={orders} />}
          </Stack>
        </Container>
      </AppShell>
    </ProtectedRoute>
  );
}
