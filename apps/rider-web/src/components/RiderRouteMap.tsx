import React, { useEffect, useRef } from "react";
import L from "leaflet";
import "leaflet/dist/leaflet.css";
import { dlsTheme } from "@instantcart/dls-tokens";

export interface RiderStopPoint {
  readonly id: string;
  readonly label: string;
  readonly stopType: "PICKUP" | "DROP";
  readonly merchantOrderId?: string;
  readonly lat: number;
  readonly lng: number;
  readonly status: "PENDING" | "ARRIVED" | "COMPLETED";
}

interface RiderRouteMapProps {
  riderLat: number;
  riderLng: number;
  stops: readonly RiderStopPoint[];
}

const HOME_SVG = `<svg xmlns="http://www.w3.org/2000/svg" width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="white" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round"><path d="m3 9 9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z"/><polyline points="9 22 9 12 15 12 15 22"/></svg>`;
const RIDER_SVG = `<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="white" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><circle cx="18.5" cy="17.5" r="3.5"/><circle cx="5.5" cy="17.5" r="3.5"/><circle cx="15" cy="5" r="1"/><path d="M12 17.5V14l-3-3 4-3 2 3h2"/></svg>`;

export function RiderRouteMap({ riderLat, riderLng, stops }: RiderRouteMapProps) {
  const containerRef = useRef<HTMLDivElement | null>(null);
  const mapRef = useRef<L.Map | null>(null);

  useEffect(() => {
    if (!containerRef.current) return;

    if (!mapRef.current) {
      mapRef.current = L.map(containerRef.current, {
        zoomControl: false,
        attributionControl: false
      });

      L.tileLayer("https://tile.openstreetmap.org/{z}/{x}/{y}.png", {
        maxZoom: 19
      }).addTo(mapRef.current);
    }

    const map = mapRef.current;

    map.eachLayer((layer) => {
      if (!(layer instanceof L.TileLayer)) {
        map.removeLayer(layer);
      }
    });

    const bounds = L.latLngBounds([[riderLat, riderLng]]);

    const riderMarker = L.marker([riderLat, riderLng], {
      icon: L.divIcon({
        html: `<div style="background:#02060c;color:#fff;width:34px;height:34px;border-radius:50%;display:flex;align-items:center;justify-content:center;border:2.5px solid #fff;box-shadow:0 4px 12px rgba(0,0,0,0.35);">${RIDER_SVG}</div>`,
        className: "",
        iconSize: [34, 34],
        iconAnchor: [17, 17]
      })
    }).addTo(map);
    riderMarker.bindTooltip("You (Rider)", { direction: "top" });

    stops.forEach((stop, idx) => {
      const isDrop = stop.stopType === "DROP";
      const isDone = stop.status === "COMPLETED";
      const bg = isDone ? "#9ca3af" : isDrop ? dlsTheme.colors.positive : dlsTheme.colors.primary;
      const iconHtml = isDrop
        ? `<div style="background:${bg};color:#fff;width:30px;height:30px;border-radius:50%;display:flex;align-items:center;justify-content:center;border:2px solid #fff;box-shadow:0 3px 10px rgba(0,0,0,0.28);">${HOME_SVG}</div>`
        : `<div style="background:${bg};color:#fff;padding:3px 8px;border-radius:999px;font-size:11px;font-weight:800;border:2px solid #fff;box-shadow:0 3px 10px rgba(0,0,0,0.28);white-space:nowrap;">S${idx + 1}</div>`;

      const marker = L.marker([stop.lat, stop.lng], {
        icon: L.divIcon({
          html: iconHtml,
          className: "",
          iconSize: isDrop ? [30, 30] : [34, 24],
          iconAnchor: isDrop ? [15, 15] : [17, 12]
        })
      }).addTo(map);
      marker.bindTooltip(stop.label, { direction: "top" });
      bounds.extend([stop.lat, stop.lng]);
    });

    map.fitBounds(bounds.pad(0.28));
    requestAnimationFrame(() => map.invalidateSize());

    const remainingStops = stops.filter((s) => s.status !== "COMPLETED");
    const routePts = [{ lat: riderLat, lng: riderLng }, ...remainingStops];
    if (routePts.length >= 2) {
      const coordStr = routePts.map((p) => `${p.lng},${p.lat}`).join(";");
      fetch(`https://router.project-osrm.org/route/v1/driving/${coordStr}?overview=full&geometries=geojson`)
        .then((r) => r.json())
        .then((data) => {
          const coords: Array<[number, number]> =
            data?.routes?.[0]?.geometry?.coordinates?.map(([lng, lat]: [number, number]) => [lat, lng]) ??
            routePts.map((p) => [p.lat, p.lng]);
          L.polyline(coords, {
            color: dlsTheme.colors.primary,
            weight: 4,
            opacity: 0.88
          }).addTo(map);
        })
        .catch(() => {
          L.polyline(
            routePts.map((p) => [p.lat, p.lng] as [number, number]),
            { color: dlsTheme.colors.primary, weight: 4, opacity: 0.88 }
          ).addTo(map);
        });
    }
  }, [riderLat, riderLng, stops]);

  return (
    <div
      style={{
        position: "relative",
        borderRadius: 16,
        overflow: "hidden",
        marginBottom: 14,
        border: `1px solid ${dlsTheme.colors.borderTertiary}`
      }}
    >
      <div ref={containerRef} style={{ width: "100%", height: 220, background: "#e9ecef" }} />
      <div
        style={{
          position: "absolute",
          bottom: 8,
          left: 8,
          background: "rgba(255,255,255,0.94)",
          padding: "4px 10px",
          borderRadius: 999,
          fontSize: 10,
          fontWeight: 700,
          color: dlsTheme.colors.textMed,
          zIndex: 500
        }}
      >
        OpenStreetMap · Live Rider Route
      </div>
    </div>
  );
}
