"use client";

import { Container, Grid, Stack, Typography } from "@mui/material";
import { useAuth } from "@/context/AuthContext";
import ProtectedRoute from "@/components/layout/ProtectedRoute";
import StatsGrid from "@/components/analytics/StatsGrid";
import SalesOverview from "@/components/analytics/SalesOverview";
import TopItems from "@/components/analytics/TopItems";
import { useMemo } from "react";
import { useQuery } from "@tanstack/react-query";
import { fetchAdminOrders, fetchAnalytics, updateOrderStatus } from "@/lib/api";
import AdminOrderTable from "@/components/orders/AdminOrderTable";
import dayjs from "dayjs";
import AppShell from "@/components/layout/AppShell";

export default function AdminDashboardPage() {
  const { token } = useAuth();
  const period = useMemo(() => {
    const end = dayjs();
    const start = end.subtract(7, "day");
    return { start: start.toISOString(), end: end.toISOString() };
  }, []);

  const { data: analytics } = useQuery({
    queryKey: ["analytics", period],
    queryFn: () => fetchAnalytics(token ?? "", period.start, period.end),
    enabled: Boolean(token)
  });

  const { data: orders = [], refetch } = useQuery({
    queryKey: ["admin-orders"],
    queryFn: () => fetchAdminOrders(token ?? ""),
    enabled: Boolean(token)
  });

  const handleStatusUpdate = async (orderId: number, status: string) => {
    if (!token) return;
    await updateOrderStatus(token, orderId, status);
    await refetch();
  };

  return (
    <ProtectedRoute roles={["ADMIN", "STAFF"]}>
      <AppShell>
        <Container maxWidth="lg">
          <Stack spacing={4}>
          <Typography variant="h3">Operations Dashboard</Typography>
          {analytics && (
            <StatsGrid
              totalSales={Number(analytics.totalSales ?? 0)}
              totalOrders={Number(analytics.totalOrders ?? 0)}
              activeUsers={Number(analytics.activeUsers ?? 0)}
            />
          )}
          <Grid container spacing={3}>
            <Grid item xs={12} md={8}>
              <SalesOverview data={(analytics?.salesByDay ?? []).map((entry: any) => ({ ...entry, total: Number(entry.total ?? 0) }))} />
            </Grid>
            <Grid item xs={12} md={4}>
              <TopItems items={analytics?.topItems ?? []} />
            </Grid>
          </Grid>
          <AdminOrderTable orders={orders} onStatusChange={handleStatusUpdate} />
        </Stack>
      </Container>
      </AppShell>
    </ProtectedRoute>
  );
}
