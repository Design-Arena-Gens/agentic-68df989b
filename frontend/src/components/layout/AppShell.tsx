"use client";

import { Box } from "@mui/material";
import AppHeader from "@/components/layout/AppHeader";

export default function AppShell({ children }: { children: React.ReactNode }) {
  return (
    <Box minHeight="100vh" display="flex" flexDirection="column">
      <AppHeader />
      <Box component="main" flex={1} py={{ xs: 4, md: 6 }}>
        {children}
      </Box>
    </Box>
  );
}
