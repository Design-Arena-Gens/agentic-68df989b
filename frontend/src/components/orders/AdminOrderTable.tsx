"use client";

import {
  Card,
  CardContent,
  FormControl,
  InputLabel,
  MenuItem,
  Select,
  Stack,
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableRow,
  Typography
} from "@mui/material";
import dayjs from "dayjs";

const statuses = ["RECEIVED", "PREPARING", "READY", "COMPLETED", "CANCELLED"];

interface Props {
  orders: any[];
  onStatusChange: (orderId: number, status: string) => void;
}

export default function AdminOrderTable({ orders, onStatusChange }: Props) {
  return (
    <Card>
      <CardContent>
        <Typography variant="h6" gutterBottom>
          Live Orders
        </Typography>
        <Table aria-label="Orders table">
          <TableHead>
            <TableRow>
              <TableCell>ID</TableCell>
              <TableCell>Placed</TableCell>
              <TableCell>Customer</TableCell>
              <TableCell>Total</TableCell>
              <TableCell>Status</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {orders.map((order) => (
              <TableRow key={order.id} hover>
                <TableCell>{order.id}</TableCell>
                <TableCell>{dayjs(order.createdAt).format("MMM D • h:mm A")}</TableCell>
                <TableCell>
                  {order.user?.firstName} {order.user?.lastName}
                  <Typography variant="caption" display="block">
                    {order.user?.email}
                  </Typography>
                </TableCell>
                <TableCell>${order.totalAmount?.toFixed(2)}</TableCell>
                <TableCell>
                  <FormControl size="small" fullWidth>
                    <InputLabel id={`status-${order.id}`}>Status</InputLabel>
                    <Select
                      labelId={`status-${order.id}`}
                      label="Status"
                      value={order.status}
                      onChange={(event) => onStatusChange(order.id, event.target.value)}
                    >
                      {statuses.map((status) => (
                        <MenuItem key={status} value={status}>
                          {status}
                        </MenuItem>
                      ))}
                    </Select>
                  </FormControl>
                </TableCell>
              </TableRow>
            ))}
          </TableBody>
        </Table>
        {orders.length === 0 && (
          <Stack alignItems="center" py={4}>
            <Typography>No orders yet.</Typography>
          </Stack>
        )}
      </CardContent>
    </Card>
  );
}
