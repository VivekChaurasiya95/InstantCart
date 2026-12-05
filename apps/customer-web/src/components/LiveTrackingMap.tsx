import React, { useEffect, useRef } from "react";
import L from "leaflet";
import "leaflet/dist/leaflet.css";
import { dlsTheme } from "@instantcart/dls-tokens";

export interface MapStopPoint {
  readonly label: string;
  readonly stopType: "PICKUP" | "DROP";
  readonly lat: number;
  readonly lng: number;
  readonly status?: string;
}

interface LiveTrackingMapProps {
  orderStatus: string;
  stops: readonly MapStopPoint[];
}

export function LiveTrackingMap({ orderStatus, stops }: LiveTrackingMapProps) {
  const containerRef = useRef<HTMLDivElement | null>(null);
  const mapRef = useRef<L.Map | null>(null);
  const riderMarkerRef = useRef<L.Marker | null>(null);
  const routeCoordsRef = useRef<Array<[number, number]>>([]);

  useEffect(() => {
    if (!containerRef.current || stops.length === 0) return;

    if (!mapRef.current) {
      mapRef.current = L.map(containerRef.current, {
        zoomControl: false,
        attributionControl: false
      });

      // Free OpenStreetMap standard tiles (no API key required)
      L.tileLayer("https://tile.openstreetmap.org/{z}/{x}/{y}.png", {
        maxZoom: 19
      }).addTo(mapRef.current);
    }

    const map = mapRef.current;

    // Clear previous layers except tileLayer
    map.eachLayer((layer) => {
      if (!(layer instanceof L.TileLayer)) {
        map.removeLayer(layer);
      }
    });

    const bounds = L.latLngBounds([]);

    // Plot Stop Pins (Stores & Customer Drop)
    stops.forEach((stop, idx) => {
      const isDrop = stop.stopType === "DROP";
      const bg = isDrop ? dlsTheme.colors.positive : dlsTheme.colors.primary;
      const iconHtml = isDrop
        ? `<div style="background:${bg};color:#fff;width:28px;height:28px;border-radius:50%;display:flex;align-items:center;justify-content:center;font-size:13px;font-weight:800;border:2px solid #fff;box-shadow:0 3px 10px rgba(0,0,0,0.3);">🏠</div>`
        : `<div style="background:${bg};color:#fff;padding:3px 8px;border-radius:999px;font-size:11px;font-weight:800;border:2px solid #fff;box-shadow:0 3px 10px rgba(0,0,0,0.3);white-space:nowrap;">S${idx + 1}</div>`;

      const marker = L.marker([stop.lat, stop.lng], {
        icon: L.divIcon({
          html: iconHtml,
          className: "",
          iconSize: isDrop ? [28, 28] : [34, 24],
          iconAnchor: isDrop ? [14, 14] : [17, 12]
        })
      }).addTo(map);
      marker.bindTooltip(stop.label, { direction: "top" });
      bounds.extend([stop.lat, stop.lng]);
    });

    map.fitBounds(bounds.pad(0.28));

    // Fetch real road geometry from free OSRM API (with straight-line fallback)
    const coordStr = stops.map((s) => `${s.lng},${s.lat}`).join(";");
    fetch(`https://router.project-osrm.org/route/v1/driving/${coordStr}?overview=full&geometries=geojson`)
      .then((r) => r.json())
      .then((data) => {
        const coords: Array<[number, number]> =
          data?.routes?.[0]?.geometry?.coordinates?.map(([lng, lat]: [number, number]) => [lat, lng]) ??
          stops.map((s) => [s.lat, s.lng]);
        drawRouteAndRider(map, coords, orderStatus);
      })
      .catch(() => {
        const fallback = stops.map((s) => [s.lat, s.lng] as [number, number]);
        drawRouteAndRider(map, fallback, orderStatus);
      });

    function drawRouteAndRider(m: L.Map, coords: Array<[number, number]>, status: string) {
      routeCoordsRef.current = coords;
      L.polyline(coords, {
        color: dlsTheme.colors.primary,
        weight: 4,
        opacity: 0.85,
        dashArray: status === "CONFIRMED" || status === "PAYMENT_PENDING" ? "6, 8" : undefined
      }).addTo(m);

      // Position rider along route based on order status
      const progress =
        status === "DELIVERED"
          ? 1
          : status === "OUT_FOR_DELIVERY"
            ? 0.72
            : status === "IN_FULFILLMENT"
              ? 0.35
              : 0.08;
      const targetIdx = Math.min(coords.length - 1, Math.max(0, Math.floor((coords.length - 1) * progress)));
      const pt = coords[targetIdx] ?? coords[0]!;

      const riderIcon = L.divIcon({
        html: `<div class="anim-pulse-dot" style="background:#02060c;color:#fff;width:32px;height:32px;border-radius:50%;display:flex;align-items:center;justify-content:center;font-size:16px;border:2px solid #fff;box-shadow:0 4px 12px rgba(0,0,0,0.35);">🛵</div>`,
        className: "",
        iconSize: [32, 32],
        iconAnchor: [16, 16]
      });

      riderMarkerRef.current = L.marker(pt, { icon: riderIcon }).addTo(m);
    }
  }, [stops, orderStatus]);

  return (
    <div style={{ position: "relative", borderRadius: 16, overflow: "hidden", marginBottom: 14, border: `1px solid ${dlsTheme.colors.borderTertiary}` }}>
      <div ref={containerRef} style={{ width: "100%", height: 210, background: "#e9ecef" }} />
      <div
        style={{
          position: "absolute",
          bottom: 8,
          left: 8,
          background: "rgba(255,255,255,0.92)",
          padding: "4px 10px",
          borderRadius: 999,
          fontSize: 10,
          fontWeight: 700,
          color: dlsTheme.colors.textMed,
          zIndex: 500
        }}
      >
        OpenStreetMap + OSRM Route
      </div>
    </div>
  );
}

