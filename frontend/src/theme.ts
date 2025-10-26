import { createTheme } from "@mui/material/styles";

const theme = createTheme({
  palette: {
    mode: "light",
    primary: {
      main: "#0066ff",
      contrastText: "#ffffff"
    },
    secondary: {
      main: "#ff7043"
    },
    success: {
      main: "#2e7d32"
    },
    background: {
      default: "#f6f7fb",
      paper: "#ffffff"
    }
  },
  typography: {
    fontFamily: "Inter, sans-serif",
    h1: {
      fontSize: "2.5rem",
      fontWeight: 700
    },
    h2: {
      fontSize: "2rem",
      fontWeight: 600
    },
    h3: {
      fontSize: "1.5rem",
      fontWeight: 600
    },
    button: {
      textTransform: "none",
      fontWeight: 600
    }
  },
  shape: {
    borderRadius: 12
  },
  components: {
    MuiButton: {
      styleOverrides: {
        root: {
          borderRadius: 12,
          padding: "0.75rem 1.5rem"
        }
      }
    }
  }
});

export default theme;
