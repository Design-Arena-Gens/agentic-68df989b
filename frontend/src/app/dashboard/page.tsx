"use client";

import { Alert, Box, Button, Card, CardContent, Container, Grid, Stack, TextField, Typography } from "@mui/material";
import ProtectedRoute from "@/components/layout/ProtectedRoute";
import { useAuth } from "@/context/AuthContext";
import { useState } from "react";
import { updateProfile } from "@/lib/api";
import AppShell from "@/components/layout/AppShell";

export default function DashboardPage() {
  const { user, token, login } = useAuth();
  const [status, setStatus] = useState<{ type: "success" | "error"; message: string } | null>(null);
  const [form, setForm] = useState({
    firstName: user?.firstName ?? "",
    lastName: user?.lastName ?? "",
    phone: user?.phone ?? "",
    avatarUrl: user?.avatarUrl ?? "",
    dietaryPreferences: user?.dietaryPreferences ?? []
  });

  const handleSubmit = async (event: React.FormEvent<HTMLFormElement>) => {
    event.preventDefault();
    if (!token) return;
    try {
      const profile = await updateProfile(token, form);
      setStatus({ type: "success", message: "Profile updated" });
      await login(token);
    } catch (err: any) {
      setStatus({ type: "error", message: err?.message ?? "Unable to update profile" });
    }
  };

  return (
    <ProtectedRoute>
      <AppShell>
        <Container maxWidth="lg">
          <Stack spacing={4}>
          <Box>
            <Typography variant="h3" gutterBottom>
              Hello, {user?.firstName}
            </Typography>
            <Typography variant="body1" color="text.secondary">
              Manage your profile, dietary preferences, and recent orders.
            </Typography>
          </Box>
          <Grid container spacing={3}>
            <Grid item xs={12} md={6}>
              <Card>
                <CardContent>
                  <Typography variant="h6" gutterBottom>
                    Profile details
                  </Typography>
                  <Stack spacing={2} component="form" onSubmit={handleSubmit}>
                    {status && <Alert severity={status.type}>{status.message}</Alert>}
                    <Stack direction={{ xs: "column", sm: "row" }} spacing={2}>
                      <TextField
                        label="First name"
                        value={form.firstName}
                        onChange={(event) => setForm((prev) => ({ ...prev, firstName: event.target.value }))}
                        fullWidth
                        required
                      />
                      <TextField
                        label="Last name"
                        value={form.lastName}
                        onChange={(event) => setForm((prev) => ({ ...prev, lastName: event.target.value }))}
                        fullWidth
                        required
                      />
                    </Stack>
                    <TextField
                      label="Phone"
                      value={form.phone}
                      onChange={(event) => setForm((prev) => ({ ...prev, phone: event.target.value }))}
                      fullWidth
                    />
                    <TextField
                      label="Avatar URL"
                      value={form.avatarUrl}
                      onChange={(event) => setForm((prev) => ({ ...prev, avatarUrl: event.target.value }))}
                      fullWidth
                    />
                    <TextField
                      label="Dietary preferences (comma separated)"
                      value={form.dietaryPreferences?.join(", ") ?? ""}
                      onChange={(event) => setForm((prev) => ({ ...prev, dietaryPreferences: event.target.value.split(",").map((value) => value.trim()) }))}
                      fullWidth
                    />
                    <Button type="submit" variant="contained">
                      Save changes
                    </Button>
                  </Stack>
                </CardContent>
              </Card>
            </Grid>
            <Grid item xs={12} md={6}>
              <Card>
                <CardContent>
                  <Typography variant="h6">Account overview</Typography>
                  <Stack spacing={1} mt={2}>
                    <Typography>Email: {user?.email}</Typography>
                    <Typography>Role: {user?.role}</Typography>
                    <Typography>Member since: {new Date(user?.createdAt ?? new Date()).toLocaleDateString()}</Typography>
                  </Stack>
                </CardContent>
              </Card>
            </Grid>
          </Grid>
          </Stack>
        </Container>
      </AppShell>
    </ProtectedRoute>
  );
}
