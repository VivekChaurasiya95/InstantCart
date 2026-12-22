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
  const [formattedAddress, setFormattedAddress] = useState(
    selectedAddress.id === "default-krm" ? "" : selectedAddress.formattedAddress
  );
  const [instructions, setInstructions] = useState("Ring bell on arrival");
  const [saving, setSaving] = useState(false);
  const [searching, setSearching] = useState(false);
  const [locatingGps, setLocatingGps] = useState(false);
  const [locationNotice, setLocationNotice] = useState<string | null>(null);
  const [manualAddressDirty, setManualAddressDirty] = useState(false);

  const mapElRef = useRef<HTMLDivElement | null>(null);
  const mapRef = useRef<L.Map | null>(null);
  const pinRef = useRef<L.Marker | null>(null);
  const searchInputRef = useRef<HTMLInputElement | null>(null);
  const latestViewRef = useRef<{ lat: number; lng: number; zoom: number }>({
    lat: selectedAddress.lat,
    lng: selectedAddress.lng,
    zoom: 16
  });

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

  function moveMapPin(lat: number, lng: number, addressText?: string, zoom = 16) {
    setPinLat(Number(lat.toFixed(6)));
    setPinLng(Number(lng.toFixed(6)));
    setManualAddressDirty(false);
    latestViewRef.current = { lat, lng, zoom };
    if (addressText) {
      setFormattedAddress(addressText);
    } else {
      reverseGeocode(lat, lng);
    }
    pinRef.current?.setLatLng([lat, lng]);
    if (mapRef.current) {
      mapRef.current.invalidateSize();
      mapRef.current.setView([lat, lng], zoom, { animate: false });
    }
  }

  const gpsWatchRef = useRef<number | null>(null);

  function useCurrentGps() {
    if (!navigator.geolocation) {
      setLocationNotice("Geolocation is not supported by your browser. Please search or enter your address.");
      return;
    }
    setLocationNotice(null);
    setLocatingGps(true);

    if (gpsWatchRef.current !== null) {
      navigator.geolocation.clearWatch(gpsWatchRef.current);
      gpsWatchRef.current = null;
    }

    let bestAcc = Infinity;
    const stopLoadingTimer = setTimeout(() => setLocatingGps(false), 6000);

    gpsWatchRef.current = navigator.geolocation.watchPosition(
      (pos) => {
        const acc = pos.coords.accuracy ?? Infinity;
        // Always accept the first fix or any strictly more accurate fix
        if (acc <= bestAcc || bestAcc === Infinity) {
          bestAcc = acc;
          setLocatingGps(false);
          clearTimeout(stopLoadingTimer);

          const zoom = acc <= 500 ? 16 : acc <= 2000 ? 14 : 12;
          if (acc > 2000) {
            const approxKm = Math.max(1, Math.round(acc / 1000));
            setLocationNotice(
              `Approximate network location (±${approxKm} km). Still watching for GPS, or search your exact area above.`
            );
          } else if (acc > 500) {
            setLocationNotice(`Approximate location (±${Math.round(acc)} m). Drag the pin if needed.`);
          } else {
            setLocationNotice(null);
          }
          moveMapPin(pos.coords.latitude, pos.coords.longitude, undefined, zoom);
        }
      },
      (err) => {
        clearTimeout(stopLoadingTimer);
        setLocatingGps(false);
        if (err.code === err.PERMISSION_DENIED) {
          setLocationNotice("Location permission was denied. Allow location in app/browser settings or search your address above.");
        } else {
          setLocationNotice("Waiting for GPS signal... Turn on device location or search your area above.");
        }
      },
      { enableHighAccuracy: true, timeout: 15000, maximumAge: 0 }
    );
  }

  useEffect(() => {
    if (!mapElRef.current || mapRef.current) return;
    const map = L.map(mapElRef.current, { zoomControl: true, attributionControl: false }).setView(
      [pinLat, pinLng],
      16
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
      setPinLat(Number(lat.toFixed(6)));
      setPinLng(Number(lng.toFixed(6)));
      setManualAddressDirty(false);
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

    // Ensure Leaflet recalculates container dimensions after modal slide-up animation
    const rafId = requestAnimationFrame(() => {
      map.invalidateSize();
      map.setView([latestViewRef.current.lat, latestViewRef.current.lng], latestViewRef.current.zoom, {
        animate: false
      });
    });
    const timerId = setTimeout(() => {
      map.invalidateSize();
      map.setView([latestViewRef.current.lat, latestViewRef.current.lng], latestViewRef.current.zoom, {
        animate: false
      });
    }, 350);

    // Prompt for live GPS automatically when user has no saved address yet
    if (selectedAddress.id === "default-krm" || selectedAddress.id === "live-gps") {
      useCurrentGps();
    }

    return () => {
      cancelAnimationFrame(rafId);
      clearTimeout(timerId);
      if (gpsWatchRef.current !== null && navigator.geolocation) {
        navigator.geolocation.clearWatch(gpsWatchRef.current);
        gpsWatchRef.current = null;
      }
      map.remove();
      mapRef.current = null;
      pinRef.current = null;
    };
  }, []);

  async function geocodePlaces(
    query: string,
    limit = 5
  ): Promise<Array<{ display_name: string; lat: string; lon: string }>> {
    const q = query.trim();
    if (!q) return [];
    // 1. Try Photon (OpenStreetMap-based, fast & tolerant of fuzzy Indian locality names)
    try {
      const pRes = await fetch(`https://photon.komoot.io/api/?q=${encodeURIComponent(q)}&limit=${limit}`);
      if (pRes.ok) {
        const pJson = (await pRes.json()) as {
          features?: Array<{
            geometry?: { coordinates?: [number, number] };
            properties?: { name?: string; street?: string; locality?: string; district?: string; city?: string; state?: string; country?: string };
          }>;
        };
        const mapped = (pJson.features ?? [])
          .map((f) => {
            const coords = f.geometry?.coordinates;
            const props = f.properties;
            if (!coords || coords.length < 2) return null;
            const parts = [props?.name, props?.street, props?.locality, props?.city || props?.district, props?.state]
              .filter((v, idx, arr) => Boolean(v) && arr.indexOf(v) === idx);
            return {
              display_name: parts.join(", ") || q,
              lat: String(coords[1]),
              lon: String(coords[0])
            };
          })
          .filter((x): x is { display_name: string; lat: string; lon: string } => x !== null);
        if (mapped.length > 0) return mapped;
      }
    } catch {
      // Fall through to Nominatim
    }

    // 2. Fallback to Nominatim
    try {
      const nRes = await fetch(
        `https://nominatim.openstreetmap.org/search?format=json&q=${encodeURIComponent(q)}&limit=${limit}`
      );
      if (nRes.ok) {
        const nJson = (await nRes.json()) as Array<{ display_name: string; lat: string; lon: string }>;
        if (Array.isArray(nJson)) return nJson;
      }
    } catch {
      // Ignore
    }
    return [];
  }

  // Debounced geocoding when user edits the manual address input directly
  useEffect(() => {
    if (!manualAddressDirty) return;
    const q = formattedAddress.trim();
    if (q.length < 4) return;
    const timer = setTimeout(() => {
      void geocodePlaces(q, 1).then((data) => {
        if (data[0]) {
          const lat = Number(data[0].lat);
          const lng = Number(data[0].lon);
          if (Number.isFinite(lat) && Number.isFinite(lng)) {
            latestViewRef.current = { lat, lng, zoom: 16 };
            setPinLat(Number(lat.toFixed(6)));
            setPinLng(Number(lng.toFixed(6)));
            pinRef.current?.setLatLng([lat, lng]);
            mapRef.current?.invalidateSize();
            mapRef.current?.setView([lat, lng], 16, { animate: false });
          }
        }
      });
    }, 700);
    return () => clearTimeout(timer);
  }, [formattedAddress, manualAddressDirty]);

  useEffect(() => {
    const q = placeQuery.trim();
    if (q.length < 3) {
      setSearchResults([]);
      return;
    }
    const timer = setTimeout(() => {
      void geocodePlaces(q, 5).then((data) => {
        setSearchResults(data);
      });
    }, 350);
    return () => clearTimeout(timer);
  }, [placeQuery]);

  async function searchPlace(e: React.FormEvent) {
    e.preventDefault();
    const q = placeQuery.trim();
    if (!q) return;
    setSearching(true);
    setLocationNotice(null);
    try {
      const data = await geocodePlaces(q, 5);
      setSearchResults(data);
      if (data[0]) {
        const shortName = data[0].display_name.split(",").slice(0, 3).join(", ");
        moveMapPin(Number(data[0].lat), Number(data[0].lon), shortName, 16);
      } else {
        setLocationNotice(`Could not find "${q}". Try adding the city name or drag the map pin manually.`);
      }
    } finally {
      setSearching(false);
    }
  }

  async function handleSave(e: React.FormEvent) {
    e.preventDefault();
    setSaving(true);
    try {
      let saveLat = pinLat;
      let saveLng = pinLng;
      if (manualAddressDirty && formattedAddress.trim()) {
        const geoData = await geocodePlaces(formattedAddress.trim(), 1);
        if (geoData[0]) {
          saveLat = Number(Number(geoData[0].lat).toFixed(6));
          saveLng = Number(Number(geoData[0].lon).toFixed(6));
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
          width: "100%",
          maxWidth: 430,
          maxHeight: "90vh",
          overflowY: "auto",
          background: "#fff",
          borderTopLeftRadius: 24,
          borderTopRightRadius: 24,
          padding: 20,
          paddingBottom: "calc(20px + env(safe-area-inset-bottom, 0px))"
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
              ref={searchInputRef}
              value={placeQuery}
              onChange={(e) => setPlaceQuery(e.target.value)}
              placeholder="Search area, street, landmark (e.g. Indiranagar)"
              style={{ flex: 1, border: "none", background: "transparent", outline: "none", fontSize: 12.5 }}
            />
          </div>
          <button
            type="submit"
            disabled={searching}
            style={{
              padding: "0 12px",
              borderRadius: 10,
              border: "none",
              background: dlsTheme.colors.primary,
              color: "#fff",
              fontWeight: 800,
              fontSize: 12,
              cursor: "pointer"
            }}
          >
            {searching ? "..." : "Find"}
          </button>
        </form>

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
          {addresses.length === 0 ? (
            <div
              style={{
                padding: "10px 12px",
                borderRadius: 12,
                background: dlsTheme.colors.bgSecondary,
                color: dlsTheme.colors.textMed,
                fontSize: 12,
                fontWeight: 600
              }}
            >
              No saved addresses yet. Use GPS, search, or type your address below to save your Home address.
            </div>
          ) : (
            addresses.map((addr) => {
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
            })
          )}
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
          {locationNotice && (
            <div
              style={{
                marginBottom: 8,
                padding: "8px 10px",
                borderRadius: 10,
                background: dlsTheme.colors.highlightSub,
                color: dlsTheme.colors.highlight,
                fontSize: 11.5,
                fontWeight: 700
              }}
            >
              {locationNotice}
            </div>
          )}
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
            onChange={(e) => {
              setFormattedAddress(e.target.value);
              setManualAddressDirty(true);
            }}
            placeholder="House / Flat / Street / Area (auto-locates on map)"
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
