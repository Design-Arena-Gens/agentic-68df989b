"use client";

import { Card, CardContent, CardHeader } from "@mui/material";
import {
  Bar,
  BarChart,
  ResponsiveContainer,
  Tooltip,
  XAxis,
  YAxis
} from "recharts";

interface Props {
  data: { label: string; total: number }[];
}

export default function SalesOverview({ data }: Props) {
  return (
    <Card>
      <CardHeader title="Sales Overview" subheader="Daily totals" />
      <CardContent>
        <ResponsiveContainer width="100%" height={280}>
          <BarChart data={data}>
            <XAxis dataKey="label" stroke="#888" />
            <YAxis stroke="#888" />
            <Tooltip />
            <Bar dataKey="total" fill="#0066ff" radius={6} />
          </BarChart>
        </ResponsiveContainer>
      </CardContent>
    </Card>
  );
}
