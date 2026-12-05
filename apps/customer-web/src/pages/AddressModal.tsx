import React, { useEffect, useRef, useState } from "react";
import L from "leaflet";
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

export function AddressModal({
  addresses,
  selectedAddress,
  onSelect,
  onAddAddress,
  onClose
}: AddressModalProps) {
  const [label, setLabel] = useState<"Home" | "Work" | "Other">("Home");
  const [pinLat, setPinLat] = useState(selectedAddress.lat);
  const [pinLng, setPinLng] = useState(selectedAddress.lng);
  const [formattedAddress, setFormattedAddress] = useState("4th Block, Koramangala, Bengaluru");
  const [instructions, setInstructions] = useState("Ring bell on arrival");
  const [saving, setSaving] = useState(false);
  const mapElRef = useRef<HTMLDivElement | null>(null);
  const mapRef = useRef<L.Map | null>(null);
  const pinRef = useRef<L.Marker | null>(null);

  useEffect(() => {
    if (!mapElRef.current || mapRef.current) return;
    const map = L.map(mapElRef.current, { zoomControl: false, attributionControl: false }).setView(
      [pinLat, pinLng],
      15
    );
    L.tileLayer("https://tile.openstreetmap.org/{z}/{x}/{y}.png", {
      maxZoom: 19
    }).addTo(map);

    const pin = L.marker([pinLat, pinLng], {
      icon: L.divIcon({
        html: `<div style="font-size:24px;line-height:1;">📍</div>`,
        className: "",
        iconSize: [24, 24],
        iconAnchor: [12, 24]
      })
    }).addTo(map);

    map.on("click", (e: L.LeafletMouseEvent) => {
      const { lat, lng } = e.latlng;
      setPinLat(Number(lat.toFixed(5)));
      setPinLng(Number(lng.toFixed(5)));
      pin.setLatLng([lat, lng]);

      // Free Nominatim OpenStreetMap reverse geocoding
      fetch(`https://nominatim.openstreetmap.org/reverse?format=json&lat=${lat}&lon=${lng}`)
        .then((r) => r.json())
        .then((d) => {
          if (d?.display_name) {
            setFormattedAddress(String(d.display_name).split(",").slice(0, 3).join(", "));
          }
        })
        .catch(() => {});
    });

    mapRef.current = map;
    pinRef.current = pin;

    return () => {
      map.remove();
      mapRef.current = null;
    };
  }, []);

  async function handleSave(e: React.FormEvent) {
    e.preventDefault();
    setSaving(true);
    try {
      await onAddAddress({
        label,
        formattedAddress,
        lat: pinLat,
        lng: pinLng,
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
          maxHeight: "88vh",
          overflowY: "auto",
          background: "#fff",
          borderTopLeftRadius: 24,
          borderTopRightRadius: 24,
          padding: 20
        }}
      >
        <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center" }}>
          <div style={{ fontSize: 18, fontWeight: 800 }}>Select Delivery Location</div>
          <button onClick={onClose} style={{ border: "none", background: "none", fontSize: 18, fontWeight: 700 }}>
            ✕
          </button>
        </div>

        <div style={{ marginTop: 12 }}>
          {addresses.map((addr) => {
            const active = addr.id === selectedAddress.id;
            return (
              <div
                key={addr.id}
                onClick={() => {
                  onSelect(addr);
                  onClose();
                }}
                style={{
                  padding: 12,
                  borderRadius: 12,
                  border: `1.5px solid ${active ? dlsTheme.colors.primary : dlsTheme.colors.borderTertiary}`,
                  background: active ? dlsTheme.colors.primarySub : "#fff",
                  marginBottom: 8,
                  cursor: "pointer"
                }}
              >
                <div style={{ fontWeight: 800, fontSize: 14 }}>{addr.label}</div>
                <div style={{ fontSize: 12, color: dlsTheme.colors.textMed, marginTop: 2 }}>
                  {addr.formattedAddress}
                </div>
              </div>
            );
          })}
        </div>

        <form onSubmit={handleSave} style={{ marginTop: 14, borderTop: `1px solid ${dlsTheme.colors.borderTertiary}`, paddingTop: 14 }}>
          <div style={{ fontWeight: 800, fontSize: 14, marginBottom: 8 }}>
            Tap map to drop pin ({pinLat}, {pinLng})
          </div>
          <div
            ref={mapElRef}
            style={{ width: "100%", height: 150, borderRadius: 12, overflow: "hidden", marginBottom: 10, border: `1px solid ${dlsTheme.colors.borderSecondary}` }}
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
