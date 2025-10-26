"use client";

import {
  Box,
  Button,
  Card,
  CardActions,
  CardContent,
  CardMedia,
  Chip,
  Stack,
  Typography
} from "@mui/material";

interface Props {
  item: {
    id: number;
    name: string;
    description: string;
    price: number;
    available: boolean;
    dietaryTags?: string[];
    imageUrl?: string;
    preparationTimeMinutes?: number;
  };
  onAdd?: (id: number) => void;
}

export default function MenuItemCard({ item, onAdd }: Props) {
  return (
    <Card sx={{ height: "100%", display: "flex", flexDirection: "column" }}>
      {item.imageUrl && <CardMedia component="img" height="180" image={item.imageUrl} alt={item.name} />}
      <CardContent sx={{ flexGrow: 1 }}>
        <Typography variant="h6" gutterBottom>
          {item.name}
        </Typography>
        <Typography variant="body2" color="text.secondary" mb={2}>
          {item.description}
        </Typography>
        <Stack direction="row" spacing={1} flexWrap="wrap" rowGap={1}>
          {item.dietaryTags?.map((tag) => (
            <Chip key={tag} label={tag.replace("_", " ")} size="small" color="success" variant="outlined" />
          ))}
        </Stack>
      </CardContent>
      <CardActions sx={{ justifyContent: "space-between", px: 3, pb: 3 }}>
        <Box>
          <Typography variant="subtitle1" fontWeight={700}>
            ${item.price.toFixed(2)}
          </Typography>
          {item.preparationTimeMinutes && (
            <Typography variant="caption" color="text.secondary">
              ~{item.preparationTimeMinutes} min
            </Typography>
          )}
        </Box>
        <Button
          variant="contained"
          disabled={!item.available}
          onClick={() => onAdd?.(item.id)}
          aria-label={`Add ${item.name} to cart`}
        >
          {item.available ? "Add" : "Unavailable"}
        </Button>
      </CardActions>
    </Card>
  );
}
