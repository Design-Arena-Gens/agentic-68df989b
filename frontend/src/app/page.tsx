"use client";

import { Box, Button, Card, CardContent, Container, Grid, Stack, Typography } from "@mui/material";
import AppShell from "@/components/layout/AppShell";
import Link from "next/link";

const features = [
  {
    title: "Real-time Ordering",
    description: "Students browse menus, build carts, and track order progress in real-time from any device.",
    cta: "Explore Menu",
    href: "/menu"
  },
  {
    title: "Smart Analytics",
    description: "Staff access sales dashboards, top items, and customer trends to optimize canteen operations.",
    cta: "View Admin",
    href: "/admin"
  },
  {
    title: "Secure Payments",
    description: "Built-in Stripe integration ensures safe, fast, and traceable transactions for every purchase.",
    cta: "Start Ordering",
    href: "/login"
  }
];

export default function HomePage() {
  return (
    <AppShell>
      <Container maxWidth="lg">
        <Stack spacing={8}>
          <Box textAlign="center" py={6}>
            <Typography variant="h1" gutterBottom>
              Modern Canteen Management
            </Typography>
            <Typography variant="h6" color="text.secondary" mb={4}>
              Streamline menu planning, orders, payments, and analytics with a responsive, accessible platform.
            </Typography>
            <Stack direction={{ xs: "column", sm: "row" }} spacing={2} justifyContent="center">
              <Button component={Link} href="/menu" variant="contained" size="large">
                Browse Menu
              </Button>
              <Button component={Link} href="/register" variant="outlined" size="large">
                Create Account
              </Button>
            </Stack>
          </Box>
          <Grid container spacing={4}>
            {features.map((feature) => (
              <Grid key={feature.title} item xs={12} md={4}>
                <Card sx={{ height: "100%" }}>
                  <CardContent>
                    <Typography variant="h5" gutterBottom>
                      {feature.title}
                    </Typography>
                    <Typography variant="body2" color="text.secondary" mb={3}>
                      {feature.description}
                    </Typography>
                    <Button component={Link} href={feature.href} variant="text">
                      {feature.cta}
                    </Button>
                  </CardContent>
                </Card>
              </Grid>
            ))}
          </Grid>
        </Stack>
      </Container>
    </AppShell>
  );
}
