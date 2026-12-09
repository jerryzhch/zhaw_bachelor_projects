import { useState } from "react";

export const useImages = () => {
  const [images, setImages] = useState(null);
  return { images, setImages };
};
export const useQuotes = () => {
  const [quotes, setQuotes] = useState(null);
  return { quotes, setQuotes };
};
