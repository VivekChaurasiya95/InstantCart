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
  riderLocation?: { lat: number; lng: number; name?: string } | null;
}

const HOME_SVG = `<svg xmlns="http://www.w3.org/2000/svg" width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="white" stroke-width="2.5" stroke-linecap="round" stroke-linejoin="round"><path d="m3 9 9-7 9 7v11a2 2 0 0 1-2 2H5a2 2 0 0 1-2-2z"/><polyline points="9 22 9 12 15 12 15 22"/></svg>`;
const RIDER_SVG = `<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="white" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round"><circle cx="18.5" cy="17.5" r="3.5"/><circle cx="5.5" cy="17.5" r="3.5"/><circle cx="15" cy="5" r="1"/><path d="M12 17.5V14l-3-3 4-3 2 3h2"/></svg>`;

export function LiveTrackingMap({ orderStatus, stops, riderLocation }: LiveTrackingMapProps) {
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

    const bounds = L.latLngBounds([]);
    const placedPoints: Array<{ lat: number; lng: number }> = [];

    const resolveVisualCoords = (lat: number, lng: number): [number, number] => {
      const overlaps = placedPoints.filter(
        (p) => Math.abs(p.lat - lat) < 0.0005 && Math.abs(p.lng - lng) < 0.0005
      ).length;
      if (overlaps === 0) {
        placedPoints.push({ lat, lng });
        return [lat, lng];
      }
      const angle = (overlaps * 2 * Math.PI) / 6;
      const radius = 0.0008 * Math.ceil(overlaps / 6);
      const offsetLat = lat + Math.sin(angle) * radius;
      const offsetLng = lng + Math.cos(angle) * radius;
      placedPoints.push({ lat: offsetLat, lng: offsetLng });
      return [offsetLat, offsetLng];
    };

    stops.forEach((stop, idx) => {
      const isDrop = stop.stopType === "DROP";
      const bg = isDrop ? dlsTheme.colors.positive : dlsTheme.colors.primary;
      const iconHtml = isDrop
        ? `<div style="background:${bg};color:#fff;width:30px;height:30px;border-radius:50%;display:flex;align-items:center;justify-content:center;border:2px solid #fff;box-shadow:0 3px 10px rgba(0,0,0,0.3);">${HOME_SVG}</div>`
        : `<div style="background:${bg};color:#fff;padding:3px 8px;border-radius:999px;font-size:11px;font-weight:800;border:2px solid #fff;box-shadow:0 3px 10px rgba(0,0,0,0.3);white-space:nowrap;">S${idx + 1}</div>`;

      const [visLat, visLng] = resolveVisualCoords(stop.lat, stop.lng);
      const marker = L.marker([visLat, visLng], {
        zIndexOffset: isDrop ? 500 : 600 + idx,
        icon: L.divIcon({
          html: iconHtml,
          className: "",
          iconSize: isDrop ? [30, 30] : [34, 24],
          iconAnchor: isDrop ? [15, 15] : [17, 12]
        })
      }).addTo(map);
      marker.bindTooltip(stop.label, { direction: "top" });
      bounds.extend([visLat, visLng]);
    });

    map.fitBounds(bounds.pad(0.28));
    requestAnimationFrame(() => map.invalidateSize());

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

      const progress =
        status === "DELIVERED"
          ? 1
          : status === "OUT_FOR_DELIVERY"
            ? 0.72
            : status === "IN_FULFILLMENT"
              ? 0.35
              : 0.08;
      const targetIdx = Math.min(coords.length - 1, Math.max(0, Math.floor((coords.length - 1) * progress)));
      const pt: [number, number] = riderLocation
        ? [riderLocation.lat, riderLocation.lng]
        : (coords[targetIdx] ?? coords[0]!);

      const riderIcon = L.divIcon({
        html: `<div class="anim-pulse-dot" style="background:#02060c;color:#fff;width:32px;height:32px;border-radius:50%;display:flex;align-items:center;justify-content:center;border:2px solid #fff;box-shadow:0 4px 12px rgba(0,0,0,0.35);">${RIDER_SVG}</div>`,
        className: "",
        iconSize: [32, 32],
        iconAnchor: [16, 16]
      });

      riderMarkerRef.current = L.marker(pt, { icon: riderIcon }).addTo(m);
      if (riderLocation?.name) {
        riderMarkerRef.current.bindTooltip(`Rider: ${riderLocation.name}`, { direction: "top" });
      }
    }
  }, [stops, orderStatus, riderLocation]);

  return (
    <div style={{ position: "relative", borderRadius: 16, overflow: "hidden", marginBottom: 14, border: `1px solid ${dlsTheme.colors.borderTertiary}` }}>
      <div ref={containerRef} style={{ width: "100%", height: 210, background: "#e9ecef" }} />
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
        OpenStreetMap · OSRM Live Route
      </div>
    </div>
  );
}
