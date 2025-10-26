"use client";

import { Card, CardContent, Grid, Stack, Typography } from "@mui/material";
import TrendingUpIcon from "@mui/icons-material/TrendingUp";
import ReceiptLongIcon from "@mui/icons-material/ReceiptLong";
import PeopleAltIcon from "@mui/icons-material/PeopleAlt";

interface Props {
  totalSales: number;
  totalOrders: number;
  activeUsers: number;
}

const cards = [
  {
    label: "Total Sales",
    icon: TrendingUpIcon,
    getValue: (props: Props) => `$${props.totalSales.toFixed(2)}`,
    color: "primary.main"
  },
  {
    label: "Orders",
    icon: ReceiptLongIcon,
    getValue: (props: Props) => props.totalOrders,
    color: "secondary.main"
  },
  {
    label: "Active Users",
    icon: PeopleAltIcon,
    getValue: (props: Props) => props.activeUsers,
    color: "success.main"
  }
];

export default function StatsGrid(props: Props) {
  return (
    <Grid container spacing={3}>
      {cards.map((card) => (
        <Grid key={card.label} item xs={12} md={4}>
          <Card>
            <CardContent>
              <Stack direction="row" spacing={2} alignItems="center">
                <card.icon sx={{ fontSize: 32, color: card.color }} />
                <Stack>
                  <Typography variant="overline" color="text.secondary">
                    {card.label}
                  </Typography>
                  <Typography variant="h5">{card.getValue(props)}</Typography>
                </Stack>
              </Stack>
            </CardContent>
          </Card>
        </Grid>
      ))}
    </Grid>
  );
}
