package com.swiggy.gandalf.widgets.v2;

import com.google.type.LatLng;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class ae extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0042. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        MapWidget.MapHeight mapHeight;
        TrackDisplayState trackDisplayState;
        MapMarker mapMarker;
        ArrayList arrayList = new ArrayList();
        MapWidget.Connector connectorDecode = MapWidget.Connector.CONNECTOR_INVALID.INSTANCE;
        MapWidget.MapHeight.MAP_HEIGHT_INVALID map_height_invalid = MapWidget.MapHeight.MAP_HEIGHT_INVALID.INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        TrackDisplayState.TRACK_DISPLAY_STATE_INVALID track_display_state_invalid = TrackDisplayState.TRACK_DISPLAY_STATE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        MapMarker mapMarkerDecode = null;
        LatLng latLngDecode = null;
        MapOverlay mapOverlayDecode = null;
        Analytics analyticsDecode = null;
        RefreshView refreshViewDecode = null;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        int iIntValue = 0;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        TrackDisplayState trackDisplayStateDecode = track_display_state_invalid;
        MapMarker mapMarkerDecode2 = null;
        MapMarker mapMarkerDecode3 = null;
        MapWidget.MapHeight mapHeightDecode = map_height_invalid;
        while (true) {
            MapWidget.Connector connector = connectorDecode;
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MapWidget(mapMarkerDecode2, mapMarkerDecode3, mapMarkerDecode, arrayList, connector, zBooleanValue, strDecode, zBooleanValue2, strDecode2, mapHeightDecode, latLngDecode, arrayList2, mapOverlayDecode, iIntValue, zBooleanValue3, strDecode3, analyticsDecode, trackDisplayStateDecode, refreshViewDecode, strDecode4, strDecode5, zBooleanValue4, strDecode6, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    mapMarkerDecode2 = MapMarker.ADAPTER.decode(protoReader);
                    connectorDecode = connector;
                    break;
                case 2:
                    mapMarkerDecode3 = MapMarker.ADAPTER.decode(protoReader);
                    connectorDecode = connector;
                    break;
                case 3:
                    mapMarkerDecode = MapMarker.ADAPTER.decode(protoReader);
                    connectorDecode = connector;
                    break;
                case 4:
                    mapHeight = mapHeightDecode;
                    trackDisplayState = trackDisplayStateDecode;
                    mapMarker = mapMarkerDecode2;
                    arrayList.add(MapMarker.ADAPTER.decode(protoReader));
                    connectorDecode = connector;
                    mapHeightDecode = mapHeight;
                    mapMarkerDecode2 = mapMarker;
                    trackDisplayStateDecode = trackDisplayState;
                    break;
                case 5:
                    mapHeight = mapHeightDecode;
                    trackDisplayState = trackDisplayStateDecode;
                    mapMarker = mapMarkerDecode2;
                    try {
                        connectorDecode = MapWidget.Connector.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        connectorDecode = connector;
                    }
                    mapHeightDecode = mapHeight;
                    mapMarkerDecode2 = mapMarker;
                    trackDisplayStateDecode = trackDisplayState;
                    break;
                case 6:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    connectorDecode = connector;
                    break;
                case 7:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    connectorDecode = connector;
                    break;
                case 8:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    connectorDecode = connector;
                    break;
                case 9:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    connectorDecode = connector;
                    break;
                case 10:
                    mapHeight = mapHeightDecode;
                    trackDisplayState = trackDisplayStateDecode;
                    mapMarker = mapMarkerDecode2;
                    try {
                        mapHeightDecode = MapWidget.MapHeight.ADAPTER.decode(protoReader);
                        mapMarkerDecode2 = mapMarker;
                        trackDisplayStateDecode = trackDisplayState;
                        connectorDecode = connector;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        connectorDecode = connector;
                        mapHeightDecode = mapHeight;
                        mapMarkerDecode2 = mapMarker;
                        trackDisplayStateDecode = trackDisplayState;
                    }
                    break;
                case 11:
                    latLngDecode = LatLng.ADAPTER.decode(protoReader);
                    connectorDecode = connector;
                    break;
                case 12:
                    mapHeight = mapHeightDecode;
                    trackDisplayState = trackDisplayStateDecode;
                    mapMarker = mapMarkerDecode2;
                    arrayList2.add(LatLng.ADAPTER.decode(protoReader));
                    connectorDecode = connector;
                    mapHeightDecode = mapHeight;
                    mapMarkerDecode2 = mapMarker;
                    trackDisplayStateDecode = trackDisplayState;
                    break;
                case 13:
                    mapOverlayDecode = MapOverlay.ADAPTER.decode(protoReader);
                    connectorDecode = connector;
                    break;
                case 14:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    connectorDecode = connector;
                    break;
                case 15:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    connectorDecode = connector;
                    break;
                case 16:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    connectorDecode = connector;
                    break;
                case 17:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    connectorDecode = connector;
                    break;
                case 18:
                    try {
                        trackDisplayStateDecode = TrackDisplayState.ADAPTER.decode(protoReader);
                        connectorDecode = connector;
                    } catch (ProtoAdapter.EnumConstantNotFoundException e4) {
                        mapHeight = mapHeightDecode;
                        trackDisplayState = trackDisplayStateDecode;
                        mapMarker = mapMarkerDecode2;
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e4.value));
                        connectorDecode = connector;
                        mapHeightDecode = mapHeight;
                        mapMarkerDecode2 = mapMarker;
                        trackDisplayStateDecode = trackDisplayState;
                    }
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    refreshViewDecode = RefreshView.ADAPTER.decode(protoReader);
                    connectorDecode = connector;
                    break;
                case 20:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    connectorDecode = connector;
                    break;
                case 21:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    connectorDecode = connector;
                    break;
                case 22:
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    connectorDecode = connector;
                    break;
                case 23:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    connectorDecode = connector;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    mapHeight = mapHeightDecode;
                    trackDisplayState = trackDisplayStateDecode;
                    mapMarker = mapMarkerDecode2;
                    connectorDecode = connector;
                    mapHeightDecode = mapHeight;
                    mapMarkerDecode2 = mapMarker;
                    trackDisplayStateDecode = trackDisplayState;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MapWidget mapWidget = (MapWidget) obj;
        if (mapWidget.getSource() != null) {
            MapMarker.ADAPTER.encodeWithTag(protoWriter, 1, mapWidget.getSource());
        }
        if (mapWidget.getDestination() != null) {
            MapMarker.ADAPTER.encodeWithTag(protoWriter, 2, mapWidget.getDestination());
        }
        if (mapWidget.getRider() != null) {
            MapMarker.ADAPTER.encodeWithTag(protoWriter, 3, mapWidget.getRider());
        }
        MapMarker.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, mapWidget.getWaypoints());
        if (!Intrinsics.e(mapWidget.getSource_destination(), MapWidget.Connector.CONNECTOR_INVALID.INSTANCE)) {
            MapWidget.Connector.ADAPTER.encodeWithTag(protoWriter, 5, mapWidget.getSource_destination());
        }
        if (mapWidget.getShow_map()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(mapWidget.getShow_map()));
        }
        if (!Intrinsics.e(mapWidget.getPlaceholder_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, mapWidget.getPlaceholder_image_id());
        }
        if (mapWidget.getShow_polyline()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(mapWidget.getShow_polyline()));
        }
        if (!Intrinsics.e(mapWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, mapWidget.getId());
        }
        if (!Intrinsics.e(mapWidget.getMap_height(), MapWidget.MapHeight.MAP_HEIGHT_INVALID.INSTANCE)) {
            MapWidget.MapHeight.ADAPTER.encodeWithTag(protoWriter, 10, mapWidget.getMap_height());
        }
        if (mapWidget.getDestination_geofence_breach_location() != null) {
            LatLng.ADAPTER.encodeWithTag(protoWriter, 11, mapWidget.getDestination_geofence_breach_location());
        }
        LatLng.ADAPTER.asRepeated().encodeWithTag(protoWriter, 12, mapWidget.getMap_bounds());
        if (mapWidget.getMap_overlay() != null) {
            MapOverlay.ADAPTER.encodeWithTag(protoWriter, 13, mapWidget.getMap_overlay());
        }
        if (mapWidget.getAuto_switch_timer() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 14, Integer.valueOf(mapWidget.getAuto_switch_timer()));
        }
        if (mapWidget.getPriority()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 15, Boolean.valueOf(mapWidget.getPriority()));
        }
        if (!Intrinsics.e(mapWidget.getMinimized_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, mapWidget.getMinimized_image());
        }
        if (mapWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 17, mapWidget.getAnalytics());
        }
        if (!Intrinsics.e(mapWidget.getDisplay_state(), TrackDisplayState.TRACK_DISPLAY_STATE_INVALID.INSTANCE)) {
            TrackDisplayState.ADAPTER.encodeWithTag(protoWriter, 18, mapWidget.getDisplay_state());
        }
        if (mapWidget.getRefresh_view() != null) {
            RefreshView.ADAPTER.encodeWithTag(protoWriter, 19, mapWidget.getRefresh_view());
        }
        if (!Intrinsics.e(mapWidget.getMap_display_state_switch_reason(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 20, mapWidget.getMap_display_state_switch_reason());
        }
        if (!Intrinsics.e(mapWidget.getTrack_page_state(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 21, mapWidget.getTrack_page_state());
        }
        if (mapWidget.getTrack_force_refresh()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 22, Boolean.valueOf(mapWidget.getTrack_force_refresh()));
        }
        if (!Intrinsics.e(mapWidget.getPlaceholder_lottie_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 23, mapWidget.getPlaceholder_lottie_id());
        }
        protoWriter.writeBytes(mapWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MapWidget mapWidget = (MapWidget) obj;
        int iE = mapWidget.unknownFields().e();
        if (mapWidget.getSource() != null) {
            iE += MapMarker.ADAPTER.encodedSizeWithTag(1, mapWidget.getSource());
        }
        if (mapWidget.getDestination() != null) {
            iE += MapMarker.ADAPTER.encodedSizeWithTag(2, mapWidget.getDestination());
        }
        if (mapWidget.getRider() != null) {
            iE += MapMarker.ADAPTER.encodedSizeWithTag(3, mapWidget.getRider());
        }
        int iEncodedSizeWithTag = MapMarker.ADAPTER.asRepeated().encodedSizeWithTag(4, mapWidget.getWaypoints()) + iE;
        if (!Intrinsics.e(mapWidget.getSource_destination(), MapWidget.Connector.CONNECTOR_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += MapWidget.Connector.ADAPTER.encodedSizeWithTag(5, mapWidget.getSource_destination());
        }
        if (mapWidget.getShow_map()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(mapWidget.getShow_map()));
        }
        if (!Intrinsics.e(mapWidget.getPlaceholder_image_id(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(7, mapWidget.getPlaceholder_image_id());
        }
        if (mapWidget.getShow_polyline()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(mapWidget.getShow_polyline()));
        }
        if (!Intrinsics.e(mapWidget.getId(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(9, mapWidget.getId());
        }
        if (!Intrinsics.e(mapWidget.getMap_height(), MapWidget.MapHeight.MAP_HEIGHT_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += MapWidget.MapHeight.ADAPTER.encodedSizeWithTag(10, mapWidget.getMap_height());
        }
        if (mapWidget.getDestination_geofence_breach_location() != null) {
            iEncodedSizeWithTag += LatLng.ADAPTER.encodedSizeWithTag(11, mapWidget.getDestination_geofence_breach_location());
        }
        int iEncodedSizeWithTag2 = LatLng.ADAPTER.asRepeated().encodedSizeWithTag(12, mapWidget.getMap_bounds()) + iEncodedSizeWithTag;
        if (mapWidget.getMap_overlay() != null) {
            iEncodedSizeWithTag2 += MapOverlay.ADAPTER.encodedSizeWithTag(13, mapWidget.getMap_overlay());
        }
        if (mapWidget.getAuto_switch_timer() != 0) {
            iEncodedSizeWithTag2 += ProtoAdapter.INT32.encodedSizeWithTag(14, Integer.valueOf(mapWidget.getAuto_switch_timer()));
        }
        if (mapWidget.getPriority()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(15, Boolean.valueOf(mapWidget.getPriority()));
        }
        if (!Intrinsics.e(mapWidget.getMinimized_image(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(16, mapWidget.getMinimized_image());
        }
        if (mapWidget.getAnalytics() != null) {
            iEncodedSizeWithTag2 += Analytics.ADAPTER.encodedSizeWithTag(17, mapWidget.getAnalytics());
        }
        if (!Intrinsics.e(mapWidget.getDisplay_state(), TrackDisplayState.TRACK_DISPLAY_STATE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag2 += TrackDisplayState.ADAPTER.encodedSizeWithTag(18, mapWidget.getDisplay_state());
        }
        if (mapWidget.getRefresh_view() != null) {
            iEncodedSizeWithTag2 += RefreshView.ADAPTER.encodedSizeWithTag(19, mapWidget.getRefresh_view());
        }
        if (!Intrinsics.e(mapWidget.getMap_display_state_switch_reason(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(20, mapWidget.getMap_display_state_switch_reason());
        }
        if (!Intrinsics.e(mapWidget.getTrack_page_state(), "")) {
            iEncodedSizeWithTag2 += ProtoAdapter.STRING.encodedSizeWithTag(21, mapWidget.getTrack_page_state());
        }
        if (mapWidget.getTrack_force_refresh()) {
            iEncodedSizeWithTag2 += ProtoAdapter.BOOL.encodedSizeWithTag(22, Boolean.valueOf(mapWidget.getTrack_force_refresh()));
        }
        return !Intrinsics.e(mapWidget.getPlaceholder_lottie_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(23, mapWidget.getPlaceholder_lottie_id()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MapWidget mapWidget = (MapWidget) obj;
        MapMarker source = mapWidget.getSource();
        MapMarker mapMarkerRedact = source != null ? MapMarker.ADAPTER.redact(source) : null;
        MapMarker destination = mapWidget.getDestination();
        MapMarker mapMarkerRedact2 = destination != null ? MapMarker.ADAPTER.redact(destination) : null;
        MapMarker rider = mapWidget.getRider();
        MapMarker mapMarkerRedact3 = rider != null ? MapMarker.ADAPTER.redact(rider) : null;
        List listM256redactElements = Internal.m256redactElements(mapWidget.getWaypoints(), MapMarker.ADAPTER);
        LatLng destination_geofence_breach_location = mapWidget.getDestination_geofence_breach_location();
        LatLng latLngRedact = destination_geofence_breach_location != null ? LatLng.ADAPTER.redact(destination_geofence_breach_location) : null;
        List listM256redactElements2 = Internal.m256redactElements(mapWidget.getMap_bounds(), LatLng.ADAPTER);
        MapOverlay map_overlay = mapWidget.getMap_overlay();
        MapOverlay mapOverlayRedact = map_overlay != null ? MapOverlay.ADAPTER.redact(map_overlay) : null;
        Analytics analytics = mapWidget.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        RefreshView refresh_view = mapWidget.getRefresh_view();
        return MapWidget.a(mapWidget, mapMarkerRedact, mapMarkerRedact2, mapMarkerRedact3, listM256redactElements, latLngRedact, listM256redactElements2, mapOverlayRedact, analyticsRedact, refresh_view != null ? RefreshView.ADAPTER.redact(refresh_view) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MapWidget mapWidget = (MapWidget) obj;
        reverseProtoWriter.writeBytes(mapWidget.unknownFields());
        if (!Intrinsics.e(mapWidget.getPlaceholder_lottie_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 23, mapWidget.getPlaceholder_lottie_id());
        }
        if (mapWidget.getTrack_force_refresh()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 22, Boolean.valueOf(mapWidget.getTrack_force_refresh()));
        }
        if (!Intrinsics.e(mapWidget.getTrack_page_state(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 21, mapWidget.getTrack_page_state());
        }
        if (!Intrinsics.e(mapWidget.getMap_display_state_switch_reason(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 20, mapWidget.getMap_display_state_switch_reason());
        }
        if (mapWidget.getRefresh_view() != null) {
            RefreshView.ADAPTER.encodeWithTag(reverseProtoWriter, 19, mapWidget.getRefresh_view());
        }
        if (!Intrinsics.e(mapWidget.getDisplay_state(), TrackDisplayState.TRACK_DISPLAY_STATE_INVALID.INSTANCE)) {
            TrackDisplayState.ADAPTER.encodeWithTag(reverseProtoWriter, 18, mapWidget.getDisplay_state());
        }
        if (mapWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 17, mapWidget.getAnalytics());
        }
        if (!Intrinsics.e(mapWidget.getMinimized_image(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, mapWidget.getMinimized_image());
        }
        if (mapWidget.getPriority()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 15, Boolean.valueOf(mapWidget.getPriority()));
        }
        if (mapWidget.getAuto_switch_timer() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 14, Integer.valueOf(mapWidget.getAuto_switch_timer()));
        }
        if (mapWidget.getMap_overlay() != null) {
            MapOverlay.ADAPTER.encodeWithTag(reverseProtoWriter, 13, mapWidget.getMap_overlay());
        }
        ProtoAdapter<LatLng> protoAdapter = LatLng.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 12, mapWidget.getMap_bounds());
        if (mapWidget.getDestination_geofence_breach_location() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 11, mapWidget.getDestination_geofence_breach_location());
        }
        if (!Intrinsics.e(mapWidget.getMap_height(), MapWidget.MapHeight.MAP_HEIGHT_INVALID.INSTANCE)) {
            MapWidget.MapHeight.ADAPTER.encodeWithTag(reverseProtoWriter, 10, mapWidget.getMap_height());
        }
        if (!Intrinsics.e(mapWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, mapWidget.getId());
        }
        if (mapWidget.getShow_polyline()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(mapWidget.getShow_polyline()));
        }
        if (!Intrinsics.e(mapWidget.getPlaceholder_image_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, mapWidget.getPlaceholder_image_id());
        }
        if (mapWidget.getShow_map()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 6, Boolean.valueOf(mapWidget.getShow_map()));
        }
        if (!Intrinsics.e(mapWidget.getSource_destination(), MapWidget.Connector.CONNECTOR_INVALID.INSTANCE)) {
            MapWidget.Connector.ADAPTER.encodeWithTag(reverseProtoWriter, 5, mapWidget.getSource_destination());
        }
        ProtoAdapter<MapMarker> protoAdapter2 = MapMarker.ADAPTER;
        protoAdapter2.asRepeated().encodeWithTag(reverseProtoWriter, 4, mapWidget.getWaypoints());
        if (mapWidget.getRider() != null) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 3, mapWidget.getRider());
        }
        if (mapWidget.getDestination() != null) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 2, mapWidget.getDestination());
        }
        if (mapWidget.getSource() != null) {
            protoAdapter2.encodeWithTag(reverseProtoWriter, 1, mapWidget.getSource());
        }
    }
}
