"use client";

import { CssBaseline, ThemeProvider } from "@mui/material";
import { Inter } from "next/font/google";
import "@/styles/globals.css";
import theme from "@/theme";
import Providers from "@/app/providers";

const inter = Inter({ subsets: ["latin"] });

export default function RootLayout({ children }: { children: React.ReactNode }) {
  return (
    <html lang="en" className={inter.className}>
      <body>
        <ThemeProvider theme={theme}>
          <CssBaseline />
          <Providers>{children}</Providers>
        </ThemeProvider>
      </body>
    </html>
  );
}
