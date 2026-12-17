import React, { useEffect, useRef, useState } from "react";
import L from "leaflet";
import { Briefcase, Home, MapPin, Navigation, Search, X } from "lucide-react";
import { dlsTheme } from "@instantcart/dls-tokens";

export interface SavedAddress {
  id: string;
  label: "Home" | "Work" | "Other";
  formattedAddress: string;
  lat: number;
  lng: number;
  instructions?: string;
}

interface AddressModalProps {
  addresses: readonly SavedAddress[];
  selectedAddress: SavedAddress;
  onSelect: (addr: SavedAddress) => void;
  onAddAddress: (input: {
    label: "Home" | "Work" | "Other";
    formattedAddress: string;
    lat: number;
    lng: number;
    instructions?: string;
  }) => Promise<void>;
  onClose: () => void;
}

const PIN_SVG = `<svg xmlns="http://www.w3.org/2000/svg" width="26" height="26" viewBox="0 0 24 24" fill="#FF5200" stroke="#ffffff" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"><path d="M20 10c0 6-8 12-8 12s-8-6-8-12a8 8 0 0 1 16 0Z"/><circle cx="12" cy="10" r="3" fill="#ffffff"/></svg>`;

const QUICK_PLACES = [
  { name: "Koramangala", formatted: "4th Block, Koramangala, Bengaluru", lat: 12.933, lng: 77.625 },
  { name: "Indiranagar", formatted: "100 Feet Road, Indiranagar, Bengaluru", lat: 12.9784, lng: 77.6408 },
  { name: "HSR Layout", formatted: "27th Main, HSR Layout, Bengaluru", lat: 12.9142, lng: 77.6387 },
  { name: "MG Road", formatted: "MG Road, Ashok Nagar, Bengaluru", lat: 12.9756, lng: 77.6066 }
];

export function AddressModal({
  addresses,
  selectedAddress,
  onSelect,
  onAddAddress,
  onClose
}: AddressModalProps) {
  const [label, setLabel] = useState<"Home" | "Work" | "Other">("Home");
  const [placeQuery, setPlaceQuery] = useState("");
  const [searchResults, setSearchResults] = useState<Array<{ display_name: string; lat: string; lon: string }>>([]);
  const [pinLat, setPinLat] = useState(selectedAddress.lat);
  const [pinLng, setPinLng] = useState(selectedAddress.lng);
  const [formattedAddress, setFormattedAddress] = useState(selectedAddress.formattedAddress);
  const [instructions, setInstructions] = useState("Ring bell on arrival");
  const [saving, setSaving] = useState(false);
  const [locatingGps, setLocatingGps] = useState(false);

  const mapElRef = useRef<HTMLDivElement | null>(null);
  const mapRef = useRef<L.Map | null>(null);
  const pinRef = useRef<L.Marker | null>(null);

  function reverseGeocode(lat: number, lng: number) {
    fetch(`https://nominatim.openstreetmap.org/reverse?format=json&lat=${lat}&lon=${lng}`)
      .then((r) => r.json())
      .then((d) => {
        if (d?.display_name) {
          setFormattedAddress(String(d.display_name).split(",").slice(0, 3).join(", "));
        }
      })
      .catch(() => {});
  }

  function moveMapPin(lat: number, lng: number, addressText?: string) {
    setPinLat(Number(lat.toFixed(5)));
    setPinLng(Number(lng.toFixed(5)));
    if (addressText) {
      setFormattedAddress(addressText);
    } else {
      reverseGeocode(lat, lng);
    }
    pinRef.current?.setLatLng([lat, lng]);
    mapRef.current?.flyTo([lat, lng], 15, { duration: 0.6 });
  }

  function useCurrentGps() {
    if (!navigator.geolocation) return;
    setLocatingGps(true);
    navigator.geolocation.getCurrentPosition(
      (pos) => {
        setLocatingGps(false);
        moveMapPin(pos.coords.latitude, pos.coords.longitude);
      },
      () => {
        setLocatingGps(false);
      },
      { enableHighAccuracy: true, timeout: 8000 }
    );
  }

  useEffect(() => {
    if (!mapElRef.current || mapRef.current) return;
    const map = L.map(mapElRef.current, { zoomControl: true, attributionControl: false }).setView(
      [pinLat, pinLng],
      15
    );
    L.tileLayer("https://tile.openstreetmap.org/{z}/{x}/{y}.png", {
      maxZoom: 19
    }).addTo(map);

    const pin = L.marker([pinLat, pinLng], {
      draggable: true,
      icon: L.divIcon({
        html: PIN_SVG,
        className: "",
        iconSize: [26, 26],
        iconAnchor: [13, 26]
      })
    }).addTo(map);

    const updateFromLatLng = (lat: number, lng: number) => {
      setPinLat(Number(lat.toFixed(5)));
      setPinLng(Number(lng.toFixed(5)));
      pin.setLatLng([lat, lng]);
      reverseGeocode(lat, lng);
    };

    map.on("click", (e: L.LeafletMouseEvent) => {
      updateFromLatLng(e.latlng.lat, e.latlng.lng);
    });

    pin.on("dragend", () => {
      const pos = pin.getLatLng();
      updateFromLatLng(pos.lat, pos.lng);
    });

    mapRef.current = map;
    pinRef.current = pin;

    return () => {
      map.remove();
      mapRef.current = null;
      pinRef.current = null;
    };
  }, []);

  useEffect(() => {
    const q = placeQuery.trim();
    if (q.length < 3) {
      setSearchResults([]);
      return;
    }
    const timer = setTimeout(() => {
      fetch(`https://nominatim.openstreetmap.org/search?format=json&q=${encodeURIComponent(q)}&limit=5`)
        .then((r) => r.json())
        .then((data: Array<{ display_name: string; lat: string; lon: string }>) => {
          if (Array.isArray(data)) setSearchResults(data);
        })
        .catch(() => {});
    }, 450);
    return () => clearTimeout(timer);
  }, [placeQuery]);

  async function searchPlace(e: React.FormEvent) {
    e.preventDefault();
    if (!placeQuery.trim()) return;
    try {
      const res = await fetch(
        `https://nominatim.openstreetmap.org/search?format=json&q=${encodeURIComponent(placeQuery)}&limit=4`
      );
      const data = (await res.json()) as Array<{ display_name: string; lat: string; lon: string }>;
      setSearchResults(data);
      if (data[0]) {
        const shortName = data[0].display_name.split(",").slice(0, 3).join(", ");
        moveMapPin(Number(data[0].lat), Number(data[0].lon), shortName);
      }
    } catch {
      setSearchResults([]);
    }
  }

  async function handleSave(e: React.FormEvent) {
    e.preventDefault();
    setSaving(true);
    try {
      let saveLat = pinLat;
      let saveLng = pinLng;
      const pinUnmoved =
        Math.abs(pinLat - selectedAddress.lat) < 0.00001 &&
        Math.abs(pinLng - selectedAddress.lng) < 0.00001;
      if (pinUnmoved && formattedAddress.trim() && formattedAddress.trim() !== selectedAddress.formattedAddress) {
        try {
          const geoRes = await fetch(
            `https://nominatim.openstreetmap.org/search?format=json&q=${encodeURIComponent(formattedAddress.trim())}&limit=1`
          );
          const geoData = (await geoRes.json()) as Array<{ lat: string; lon: string }>;
          if (geoData[0]) {
            saveLat = Number(Number(geoData[0].lat).toFixed(5));
            saveLng = Number(Number(geoData[0].lon).toFixed(5));
          }
        } catch {
          // Keep existing pin coordinates if geocoding fails
        }
      }
      await onAddAddress({
        label,
        formattedAddress,
        lat: saveLat,
        lng: saveLng,
        instructions
      });
    } finally {
      setSaving(false);
    }
  }

  return (
    <div
      style={{
        position: "fixed",
        inset: 0,
        background: "rgba(2,6,12,0.55)",
        display: "flex",
        justifyContent: "center",
        alignItems: "flex-end",
        zIndex: 45
      }}
      onClick={onClose}
    >
      <div
        className="anim-sheet"
        onClick={(e) => e.stopPropagation()}
        style={{
          width: 412,
          maxHeight: "90vh",
          overflowY: "auto",
          background: "#fff",
          borderTopLeftRadius: 24,
          borderTopRightRadius: 24,
          padding: 20
        }}
      >
        <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center" }}>
          <div style={{ fontSize: 18, fontWeight: 800 }}>Select Delivery Location</div>
          <button onClick={onClose} style={{ border: "none", background: "none", padding: 4 }}>
            <X size={20} color={dlsTheme.colors.textMed} />
          </button>
        </div>

        {/* Search Place by Name */}
        <form onSubmit={searchPlace} style={{ display: "flex", gap: 6, marginTop: 12 }}>
          <div
            style={{
              flex: 1,
              display: "flex",
              alignItems: "center",
              gap: 6,
              background: dlsTheme.colors.bgSecondary,
              borderRadius: 10,
              padding: "0 10px",
              height: 40
            }}
          >
            <Search size={14} color={dlsTheme.colors.textMed} />
            <input
              value={placeQuery}
              onChange={(e) => setPlaceQuery(e.target.value)}
              placeholder="Search area, street, landmark (e.g. Indiranagar)"
              style={{ flex: 1, border: "none", background: "transparent", outline: "none", fontSize: 12.5 }}
            />
          </div>
          <button
            type="submit"
            style={{
              padding: "0 12px",
              borderRadius: 10,
              border: "none",
              background: dlsTheme.colors.primary,
              color: "#fff",
              fontWeight: 800,
              fontSize: 12
            }}
          >
            Find
          </button>
        </form>

        {/* Quick Area Chips */}
        <div style={{ display: "flex", gap: 6, flexWrap: "wrap", marginTop: 8 }}>
          {QUICK_PLACES.map((p) => (
            <button
              type="button"
              key={p.name}
              onClick={() => moveMapPin(p.lat, p.lng, p.formatted)}
              style={{
                padding: "4px 10px",
                borderRadius: 999,
                border: `1px solid ${dlsTheme.colors.borderSecondary}`,
                background: "#fff",
                fontSize: 11,
                fontWeight: 700,
                color: dlsTheme.colors.textHigh
              }}
            >
              {p.name}
            </button>
          ))}
        </div>

        {searchResults.length > 0 && (
          <div style={{ marginTop: 8, background: dlsTheme.colors.bgTertiary, borderRadius: 10, padding: 6 }}>
            {searchResults.map((r, i) => (
              <div
                key={i}
                onClick={() => {
                  moveMapPin(Number(r.lat), Number(r.lon), r.display_name.split(",").slice(0, 3).join(", "));
                  setSearchResults([]);
                }}
                style={{ fontSize: 11.5, padding: "6px 8px", cursor: "pointer", borderBottom: i < searchResults.length - 1 ? "1px solid #e5e5ea" : "none" }}
              >
                {r.display_name}
              </div>
            ))}
          </div>
        )}

        <div style={{ marginTop: 12 }}>
          {addresses.map((addr) => {
            const active = addr.id === selectedAddress.id;
            const Icon = addr.label === "Home" ? Home : addr.label === "Work" ? Briefcase : MapPin;
            return (
              <div
                key={addr.id}
                onClick={() => {
                  onSelect(addr);
                  onClose();
                }}
                style={{
                  padding: 10,
                  borderRadius: 12,
                  border: `1.5px solid ${active ? dlsTheme.colors.primary : dlsTheme.colors.borderTertiary}`,
                  background: active ? dlsTheme.colors.primarySub : "#fff",
                  marginBottom: 6,
                  cursor: "pointer",
                  display: "flex",
                  alignItems: "center",
                  gap: 10
                }}
              >
                <Icon size={16} color={active ? dlsTheme.colors.primary : dlsTheme.colors.textMed} />
                <div>
                  <div style={{ fontWeight: 800, fontSize: 13 }}>{addr.label}</div>
                  <div style={{ fontSize: 11.5, color: dlsTheme.colors.textMed }}>{addr.formattedAddress}</div>
                </div>
              </div>
            );
          })}
        </div>

        <form onSubmit={handleSave} style={{ marginTop: 12, borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`, paddingTop: 12 }}>
          <div style={{ fontWeight: 800, fontSize: 12.5, marginBottom: 4, display: "flex", alignItems: "center", justifyContent: "space-between", gap: 6 }}>
            <div style={{ display: "flex", alignItems: "center", gap: 6 }}>
              <MapPin size={14} color={dlsTheme.colors.primary} />
              <span>Map Pin ({pinLat}, {pinLng})</span>
            </div>
            <button
              type="button"
              onClick={useCurrentGps}
              disabled={locatingGps}
              style={{
                display: "inline-flex",
                alignItems: "center",
                gap: 4,
                padding: "4px 9px",
                borderRadius: 999,
                border: `1px solid ${dlsTheme.colors.primary}`,
                background: dlsTheme.colors.primarySub,
                color: dlsTheme.colors.primary,
                fontSize: 11,
                fontWeight: 700,
                cursor: "pointer"
              }}
            >
              <Navigation size={11} />
              <span>{locatingGps ? "Locating..." : "Use GPS"}</span>
            </button>
          </div>
          <div style={{ fontSize: 11, color: dlsTheme.colors.textMed, marginBottom: 8 }}>
            Tap anywhere on the map or drag the orange pin to pick your exact location.
          </div>
          <div
            ref={mapElRef}
            style={{ width: "100%", height: 230, borderRadius: 12, overflow: "hidden", marginBottom: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}`, cursor: "crosshair" }}
          />
          <div style={{ display: "flex", gap: 8, marginBottom: 10 }}>
            {(["Home", "Work", "Other"] as const).map((l) => (
              <button
                type="button"
                key={l}
                onClick={() => setLabel(l)}
                style={{
                  flex: 1,
                  padding: "6px 0",
                  borderRadius: 8,
                  border: `1px solid ${label === l ? dlsTheme.colors.primary : dlsTheme.colors.borderSecondary}`,
                  background: label === l ? dlsTheme.colors.primarySub : "#fff",
                  fontWeight: 700,
                  fontSize: 12
                }}
              >
                {l}
              </button>
            ))}
          </div>
          <input
            value={formattedAddress}
            onChange={(e) => setFormattedAddress(e.target.value)}
            placeholder="House / Flat / Street / Area"
            required
            style={{
              width: "100%",
              padding: "10px 12px",
              borderRadius: 10,
              border: `1px solid ${dlsTheme.colors.borderSecondary}`,
              marginBottom: 8,
              fontSize: 13
            }}
          />
          <input
            value={instructions}
            onChange={(e) => setInstructions(e.target.value)}
            placeholder="Delivery instructions (optional)"
            style={{
              width: "100%",
              padding: "10px 12px",
              borderRadius: 10,
              border: `1px solid ${dlsTheme.colors.borderSecondary}`,
              marginBottom: 10,
              fontSize: 13
            }}
          />
          <button
            type="submit"
            disabled={saving}
            style={{
              width: "100%",
              padding: 12,
              borderRadius: 10,
              border: "none",
              background: dlsTheme.colors.primary,
              color: "#fff",
              fontWeight: 800
            }}
          >
            {saving ? "Saving..." : "Save & Use Address"}
          </button>
        </form>
      </div>
    </div>
  );
}
