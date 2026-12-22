export const STORE_VISUALS: Record<string, { photoUrl: string; gradient: string }> = {
  "11111111-1111-1111-1111-111111111111": {
    photoUrl: "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?auto=format&fit=crop&w=420&q=80",
    gradient: "linear-gradient(135deg, #b93c14 0%, #f57c20 100%)"
  },
  "22222222-2222-2222-2222-222222222222": {
    photoUrl: "https://images.unsplash.com/photo-1563805042-7684c019e1cb?auto=format&fit=crop&w=420&q=80",
    gradient: "linear-gradient(135deg, #4b2354 0%, #b84a62 100%)"
  },
  "33333333-3333-3333-3333-333333333333": {
    photoUrl: "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?auto=format&fit=crop&w=420&q=80",
    gradient: "linear-gradient(135deg, #2b2d42 0%, #8d99ae 100%)"
  },
  "44444444-4444-4444-4444-444444444444": {
    photoUrl: "https://images.unsplash.com/photo-1509042239860-f550ce710b93?auto=format&fit=crop&w=420&q=80",
    gradient: "linear-gradient(135deg, #3c2a21 0%, #85586f 100%)"
  },
  "55555555-5555-5555-5555-555555555555": {
    photoUrl: "https://images.unsplash.com/photo-1630383249896-424e482df921?auto=format&fit=crop&w=420&q=80",
    gradient: "linear-gradient(135deg, #1b4332 0%, #40916c 100%)"
  },
  "66666666-6666-6666-6666-666666666666": {
    photoUrl: "https://images.unsplash.com/photo-1527477396000-e27163b481c2?auto=format&fit=crop&w=420&q=80",
    gradient: "linear-gradient(135deg, #7f1d1d 0%, #ef4444 100%)"
  }
};

const STORE_FALLBACK_PHOTOS = [
  "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?auto=format&fit=crop&w=420&q=80",
  "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?auto=format&fit=crop&w=420&q=80",
  "https://images.unsplash.com/photo-1563805042-7684c019e1cb?auto=format&fit=crop&w=420&q=80",
  "https://images.unsplash.com/photo-1509042239860-f550ce710b93?auto=format&fit=crop&w=420&q=80",
  "https://images.unsplash.com/photo-1630383249896-424e482df921?auto=format&fit=crop&w=420&q=80",
  "https://images.unsplash.com/photo-1527477396000-e27163b481c2?auto=format&fit=crop&w=420&q=80"
];

const DISH_PHOTOS: Record<string, string> = {
  "item-biryani-1": "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?auto=format&fit=crop&w=320&q=80",
  "item-paneer-1": "https://images.unsplash.com/photo-1589302168068-964664d93dc0?auto=format&fit=crop&w=320&q=80",
  "item-dbc-1": "https://images.unsplash.com/photo-1563805042-7684c019e1cb?auto=format&fit=crop&w=320&q=80",
  "item-brownie-1": "https://images.unsplash.com/photo-1551024601-bec78aea704b?auto=format&fit=crop&w=320&q=80",
  "item-truffles-1": "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?auto=format&fit=crop&w=320&q=80",
  "item-truffles-2": "https://images.unsplash.com/photo-1572490122747-3968b75cc699?auto=format&fit=crop&w=320&q=80",
  "item-twc-1": "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?auto=format&fit=crop&w=320&q=80",
  "item-twc-2": "https://images.unsplash.com/photo-1555507036-ab1f4038808a?auto=format&fit=crop&w=320&q=80",
  "item-a2b-1": "https://images.unsplash.com/photo-1630383249896-424e482df921?auto=format&fit=crop&w=320&q=80",
  "item-a2b-2": "https://images.unsplash.com/photo-1601050690597-df0568f70950?auto=format&fit=crop&w=320&q=80",
  "item-leons-1": "https://images.unsplash.com/photo-1527477396000-e27163b481c2?auto=format&fit=crop&w=320&q=80"
};

const FOOD_IMAGE_BUFFER: Array<{ keywords: RegExp; url: string }> = [
  { keywords: /biryani|pulao|rice|paneer|curry|masala|tikka|thali/i, url: "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?auto=format&fit=crop&w=320&q=80" },
  { keywords: /burger|fries|wings|grill|peri|chicken/i, url: "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?auto=format&fit=crop&w=320&q=80" },
  { keywords: /coffee|latte|cappuccino|mocha|tea|chai|shake|juice/i, url: "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?auto=format&fit=crop&w=320&q=80" },
  { keywords: /croissant|bakery|bread|bun|puff|muffin|donut/i, url: "https://images.unsplash.com/photo-1555507036-ab1f4038808a?auto=format&fit=crop&w=320&q=80" },
  { keywords: /ice cream|gelato|fudge|sundae|brownie|cake|chocolate|dessert|sweet/i, url: "https://images.unsplash.com/photo-1563805042-7684c019e1cb?auto=format&fit=crop&w=320&q=80" },
  { keywords: /dosa|idli|vada|uttapam|sambar/i, url: "https://images.unsplash.com/photo-1630383249896-424e482df921?auto=format&fit=crop&w=320&q=80" }
];

export function getStoreVisual(store: { id: string; name: string; imageUrl?: string }): { photoUrl: string; gradient: string } {
  const mapped = STORE_VISUALS[store.id];
  if (store.imageUrl?.trim()) {
    return {
      photoUrl: store.imageUrl,
      gradient: mapped?.gradient ?? "linear-gradient(135deg, #282c3f 0%, #4a506b 100%)"
    };
  }
  if (mapped) return mapped;
  let hash = 0;
  for (let i = 0; i < store.name.length; i++) {
    hash = (hash * 31 + store.name.charCodeAt(i)) >>> 0;
  }
  return {
    photoUrl: STORE_FALLBACK_PHOTOS[hash % STORE_FALLBACK_PHOTOS.length]!,
    gradient: "linear-gradient(135deg, #282c3f 0%, #4a506b 100%)"
  };
}

export function getDishPhoto(item: { id: string; name: string; imageUrl?: string }): string {
  if (item.imageUrl?.trim()) return item.imageUrl;
  if (DISH_PHOTOS[item.id]) return DISH_PHOTOS[item.id]!;
  const matched = FOOD_IMAGE_BUFFER.find((e) => e.keywords.test(item.name));
  if (matched) return matched.url;
  let hash = 0;
  for (let i = 0; i < item.name.length; i++) {
    hash = (hash * 31 + item.name.charCodeAt(i)) >>> 0;
  }
  return FOOD_IMAGE_BUFFER[hash % FOOD_IMAGE_BUFFER.length]!.url;
}

