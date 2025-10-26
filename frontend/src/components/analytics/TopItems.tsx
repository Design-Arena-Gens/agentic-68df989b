"use client";

import { Card, CardContent, CardHeader, LinearProgress, Stack, Typography } from "@mui/material";

interface Props {
  items: { itemName: string; quantitySold: number }[];
}

export default function TopItems({ items }: Props) {
  const maxValue = items.reduce((acc, item) => Math.max(acc, item.quantitySold), 0) || 1;
  return (
    <Card>
      <CardHeader title="Top Menu Items" subheader="Most ordered dishes" />
      <CardContent>
        <Stack spacing={2}>
          {items.map((item) => (
            <Stack key={item.itemName} spacing={1} aria-label={`${item.itemName} ordered ${item.quantitySold} times`}>
              <Stack direction="row" justifyContent="space-between">
                <Typography fontWeight={600}>{item.itemName}</Typography>
                <Typography variant="body2" color="text.secondary">
                  {item.quantitySold} orders
                </Typography>
              </Stack>
              <LinearProgress variant="determinate" value={(item.quantitySold / maxValue) * 100} sx={{ height: 8, borderRadius: 999 }} />
            </Stack>
          ))}
        </Stack>
      </CardContent>
    </Card>
  );
}
