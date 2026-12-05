package com.swiggy.gandalf.widgets.v2;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.google.type.LatLng;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b5\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002YZB\u0091\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\r\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u0007\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001b\u001a\u00020\r\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\b\b\u0002\u0010\"\u001a\u00020\r\u0012\b\b\u0002\u0010#\u001a\u00020\r\u0012\b\b\u0002\u0010$\u001a\u00020\u000b\u0012\b\b\u0002\u0010%\u001a\u00020\r\u0012\b\b\u0002\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010*\u001a\u0004\b-\u0010,R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010*\u001a\u0004\b.\u0010,R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u00105\u001a\u0004\b6\u00107R\u001a\u0010\u000f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b8\u00104R\u001a\u0010\u0010\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00105\u001a\u0004\b9\u00107R\u001a\u0010\u0012\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010:\u001a\u0004\b;\u0010<R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010=\u001a\u0004\b>\u0010?R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010C\u001a\u0004\bD\u0010ER\u001a\u0010\u001a\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u00102\u001a\u0004\bF\u00104R\u001a\u0010\u001b\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u00105\u001a\u0004\bG\u00107R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010H\u001a\u0004\bI\u0010JR\u001a\u0010\u001f\u001a\u00020\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010K\u001a\u0004\bL\u0010MR\u001c\u0010!\u001a\u0004\u0018\u00010 8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b!\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010\"\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\"\u00105\u001a\u0004\bQ\u00107R\u001a\u0010#\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u00105\u001a\u0004\bR\u00107R\u001a\u0010$\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b$\u00102\u001a\u0004\bS\u00104R\u001a\u0010%\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b%\u00105\u001a\u0004\bT\u00107R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010U\u001a\u0004\bV\u0010WR \u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010U\u001a\u0004\bX\u0010W¨\u0006["}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/MapMarker;", "source", FirebaseAnalytics.Param.DESTINATION, "rider", "", "waypoints", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector;", "source_destination", "", "show_map", "", "placeholder_image_id", "show_polyline", "id", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight;", "map_height", "Lcom/google/type/LatLng;", "destination_geofence_breach_location", "map_bounds", "Lcom/swiggy/gandalf/widgets/v2/MapOverlay;", "map_overlay", "", "auto_switch_timer", HexAttribute.HEX_ATTR_THREAD_PRI, "minimized_image", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState;", "display_state", "Lcom/swiggy/gandalf/widgets/v2/RefreshView;", "refresh_view", "map_display_state_switch_reason", "track_page_state", "track_force_refresh", "placeholder_lottie_id", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/MapMarker;Lcom/swiggy/gandalf/widgets/v2/MapMarker;Lcom/swiggy/gandalf/widgets/v2/MapMarker;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector;ZLjava/lang/String;ZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight;Lcom/google/type/LatLng;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/MapOverlay;IZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState;Lcom/swiggy/gandalf/widgets/v2/RefreshView;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/MapMarker;", "getSource", "()Lcom/swiggy/gandalf/widgets/v2/MapMarker;", "getDestination", "getRider", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector;", "getSource_destination", "()Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector;", "Z", "getShow_map", "()Z", "Ljava/lang/String;", "getPlaceholder_image_id", "()Ljava/lang/String;", "getShow_polyline", "getId", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight;", "getMap_height", "()Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight;", "Lcom/google/type/LatLng;", "getDestination_geofence_breach_location", "()Lcom/google/type/LatLng;", "Lcom/swiggy/gandalf/widgets/v2/MapOverlay;", "getMap_overlay", "()Lcom/swiggy/gandalf/widgets/v2/MapOverlay;", "I", "getAuto_switch_timer", "()I", "getPriority", "getMinimized_image", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState;", "getDisplay_state", "()Lcom/swiggy/gandalf/widgets/v2/TrackDisplayState;", "Lcom/swiggy/gandalf/widgets/v2/RefreshView;", "getRefresh_view", "()Lcom/swiggy/gandalf/widgets/v2/RefreshView;", "getMap_display_state_switch_reason", "getTrack_page_state", "getTrack_force_refresh", "getPlaceholder_lottie_id", "Ljava/util/List;", "getWaypoints", "()Ljava/util/List;", "getMap_bounds", "Connector", "MapHeight", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MapWidget extends Message {

    @NotNull
    public static final ProtoAdapter<MapWidget> ADAPTER = new ae(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MapWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MapWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/map_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "autoSwitchTimer", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final int auto_switch_timer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MapMarker#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final MapMarker destination;

    @WireField(adapter = "com.google.type.LatLng#ADAPTER", jsonName = "destinationGeofenceBreachLocation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final LatLng destination_geofence_breach_location;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TrackDisplayState#ADAPTER", jsonName = "displayState", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final TrackDisplayState display_state;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    @NotNull
    private final String id;

    @WireField(adapter = "com.google.type.LatLng#ADAPTER", jsonName = "mapBounds", label = WireField.Label.REPEATED, schemaIndex = 11, tag = 12)
    @NotNull
    private final List<LatLng> map_bounds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "mapDisplayStateSwitchReason", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    @NotNull
    private final String map_display_state_switch_reason;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MapWidget$MapHeight#ADAPTER", jsonName = "mapHeight", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final MapHeight map_height;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MapOverlay#ADAPTER", jsonName = "mapOverlay", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final MapOverlay map_overlay;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "minimizedImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String minimized_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "placeholderImageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String placeholder_image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "placeholderLottieId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 22, tag = 23)
    @NotNull
    private final String placeholder_lottie_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final boolean priority;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RefreshView#ADAPTER", jsonName = "refreshView", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final RefreshView refresh_view;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MapMarker#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final MapMarker rider;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showMap", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final boolean show_map;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showPolyline", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final boolean show_polyline;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MapMarker#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final MapMarker source;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MapWidget$Connector#ADAPTER", jsonName = "sourceDestination", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final Connector source_destination;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "trackForceRefresh", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    private final boolean track_force_refresh;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "trackPageState", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    @NotNull
    private final String track_page_state;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MapMarker#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 3, tag = 4)
    @NotNull
    private final List<MapMarker> waypoints;

    public MapWidget(MapMarker mapMarker, MapMarker mapMarker2, MapMarker mapMarker3, List list, Connector connector, boolean z, String str, boolean z2, String str2, MapHeight mapHeight, LatLng latLng, List list2, MapOverlay mapOverlay, int i2, boolean z3, String str3, Analytics analytics, TrackDisplayState trackDisplayState, RefreshView refreshView, String str4, String str5, boolean z4, String str6, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : mapMarker, (i3 & 2) != 0 ? null : mapMarker2, (i3 & 4) != 0 ? null : mapMarker3, (i3 & 8) != 0 ? EmptyList.f87280a : list, (i3 & 16) != 0 ? Connector.CONNECTOR_INVALID.INSTANCE : connector, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? "" : str, (i3 & 128) != 0 ? false : z2, (i3 & 256) != 0 ? "" : str2, (i3 & 512) != 0 ? MapHeight.MAP_HEIGHT_INVALID.INSTANCE : mapHeight, (i3 & 1024) != 0 ? null : latLng, (i3 & Barcode.FORMAT_PDF417) != 0 ? EmptyList.f87280a : list2, (i3 & 4096) != 0 ? null : mapOverlay, (i3 & 8192) != 0 ? 0 : i2, (i3 & 16384) != 0 ? false : z3, (i3 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? "" : str3, (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : analytics, (i3 & 131072) != 0 ? TrackDisplayState.TRACK_DISPLAY_STATE_INVALID.INSTANCE : trackDisplayState, (i3 & 262144) != 0 ? null : refreshView, (i3 & 524288) != 0 ? "" : str4, (i3 & 1048576) != 0 ? "" : str5, (i3 & 2097152) != 0 ? false : z4, (i3 & 4194304) == 0 ? str6 : "", (i3 & 8388608) != 0 ? ByteString.f88811d : byteString);
    }

    public static MapWidget a(MapWidget mapWidget, MapMarker mapMarker, MapMarker mapMarker2, MapMarker mapMarker3, List list, LatLng latLng, List list2, MapOverlay mapOverlay, Analytics analytics, RefreshView refreshView, ByteString byteString) {
        Connector connector = mapWidget.source_destination;
        boolean z = mapWidget.show_map;
        String str = mapWidget.placeholder_image_id;
        boolean z2 = mapWidget.show_polyline;
        String str2 = mapWidget.id;
        MapHeight mapHeight = mapWidget.map_height;
        int i2 = mapWidget.auto_switch_timer;
        boolean z3 = mapWidget.priority;
        String str3 = mapWidget.minimized_image;
        TrackDisplayState trackDisplayState = mapWidget.display_state;
        String str4 = mapWidget.map_display_state_switch_reason;
        String str5 = mapWidget.track_page_state;
        boolean z4 = mapWidget.track_force_refresh;
        String str6 = mapWidget.placeholder_lottie_id;
        mapWidget.getClass();
        return new MapWidget(mapMarker, mapMarker2, mapMarker3, list, connector, z, str, z2, str2, mapHeight, latLng, list2, mapOverlay, i2, z3, str3, analytics, trackDisplayState, refreshView, str4, str5, z4, str6, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MapWidget)) {
            return false;
        }
        MapWidget mapWidget = (MapWidget) obj;
        return Intrinsics.e(unknownFields(), mapWidget.unknownFields()) && Intrinsics.e(this.source, mapWidget.source) && Intrinsics.e(this.destination, mapWidget.destination) && Intrinsics.e(this.rider, mapWidget.rider) && Intrinsics.e(this.waypoints, mapWidget.waypoints) && Intrinsics.e(this.source_destination, mapWidget.source_destination) && this.show_map == mapWidget.show_map && Intrinsics.e(this.placeholder_image_id, mapWidget.placeholder_image_id) && this.show_polyline == mapWidget.show_polyline && Intrinsics.e(this.id, mapWidget.id) && Intrinsics.e(this.map_height, mapWidget.map_height) && Intrinsics.e(this.destination_geofence_breach_location, mapWidget.destination_geofence_breach_location) && Intrinsics.e(this.map_bounds, mapWidget.map_bounds) && Intrinsics.e(this.map_overlay, mapWidget.map_overlay) && this.auto_switch_timer == mapWidget.auto_switch_timer && this.priority == mapWidget.priority && Intrinsics.e(this.minimized_image, mapWidget.minimized_image) && Intrinsics.e(this.analytics, mapWidget.analytics) && Intrinsics.e(this.display_state, mapWidget.display_state) && Intrinsics.e(this.refresh_view, mapWidget.refresh_view) && Intrinsics.e(this.map_display_state_switch_reason, mapWidget.map_display_state_switch_reason) && Intrinsics.e(this.track_page_state, mapWidget.track_page_state) && this.track_force_refresh == mapWidget.track_force_refresh && Intrinsics.e(this.placeholder_lottie_id, mapWidget.placeholder_lottie_id);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final int getAuto_switch_timer() {
        return this.auto_switch_timer;
    }

    public final MapMarker getDestination() {
        return this.destination;
    }

    public final LatLng getDestination_geofence_breach_location() {
        return this.destination_geofence_breach_location;
    }

    @NotNull
    public final TrackDisplayState getDisplay_state() {
        return this.display_state;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<LatLng> getMap_bounds() {
        return this.map_bounds;
    }

    @NotNull
    public final String getMap_display_state_switch_reason() {
        return this.map_display_state_switch_reason;
    }

    @NotNull
    public final MapHeight getMap_height() {
        return this.map_height;
    }

    public final MapOverlay getMap_overlay() {
        return this.map_overlay;
    }

    @NotNull
    public final String getMinimized_image() {
        return this.minimized_image;
    }

    @NotNull
    public final String getPlaceholder_image_id() {
        return this.placeholder_image_id;
    }

    @NotNull
    public final String getPlaceholder_lottie_id() {
        return this.placeholder_lottie_id;
    }

    public final boolean getPriority() {
        return this.priority;
    }

    public final RefreshView getRefresh_view() {
        return this.refresh_view;
    }

    public final MapMarker getRider() {
        return this.rider;
    }

    public final boolean getShow_map() {
        return this.show_map;
    }

    public final boolean getShow_polyline() {
        return this.show_polyline;
    }

    public final MapMarker getSource() {
        return this.source;
    }

    @NotNull
    public final Connector getSource_destination() {
        return this.source_destination;
    }

    public final boolean getTrack_force_refresh() {
        return this.track_force_refresh;
    }

    @NotNull
    public final String getTrack_page_state() {
        return this.track_page_state;
    }

    @NotNull
    public final List<MapMarker> getWaypoints() {
        return this.waypoints;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        MapMarker mapMarker = this.source;
        int iHashCode2 = (iHashCode + (mapMarker != null ? mapMarker.hashCode() : 0)) * 37;
        MapMarker mapMarker2 = this.destination;
        int iHashCode3 = (iHashCode2 + (mapMarker2 != null ? mapMarker2.hashCode() : 0)) * 37;
        MapMarker mapMarker3 = this.rider;
        int iHashCode4 = (this.map_height.hashCode() + defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.c((this.source_destination.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode3 + (mapMarker3 != null ? mapMarker3.hashCode() : 0)) * 37, 37, this.waypoints)) * 37, 37, this.show_map), 37, this.placeholder_image_id), 37, this.show_polyline), 37, this.id)) * 37;
        LatLng latLng = this.destination_geofence_breach_location;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode4 + (latLng != null ? latLng.hashCode() : 0)) * 37, 37, this.map_bounds);
        MapOverlay mapOverlay = this.map_overlay;
        int iB = defpackage.w.b(defpackage.w.c(androidx.camera.camera2.internal.l.b(this.auto_switch_timer, (iD + (mapOverlay != null ? mapOverlay.hashCode() : 0)) * 37, 37), 37, this.priority), 37, this.minimized_image);
        Analytics analytics = this.analytics;
        int iHashCode5 = (this.display_state.hashCode() + ((iB + (analytics != null ? analytics.hashCode() : 0)) * 37)) * 37;
        RefreshView refreshView = this.refresh_view;
        int iHashCode6 = this.placeholder_lottie_id.hashCode() + defpackage.w.c(defpackage.w.b(defpackage.w.b((iHashCode5 + (refreshView != null ? refreshView.hashCode() : 0)) * 37, 37, this.map_display_state_switch_reason), 37, this.track_page_state), 37, this.track_force_refresh);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        MapMarker mapMarker = this.source;
        if (mapMarker != null) {
            arrayList.add("source=" + mapMarker);
        }
        MapMarker mapMarker2 = this.destination;
        if (mapMarker2 != null) {
            arrayList.add("destination=" + mapMarker2);
        }
        MapMarker mapMarker3 = this.rider;
        if (mapMarker3 != null) {
            arrayList.add("rider=" + mapMarker3);
        }
        if (!this.waypoints.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("waypoints=", arrayList, this.waypoints);
        }
        arrayList.add("source_destination=" + this.source_destination);
        com.appsflyer.internal.k.y("show_map=", arrayList, this.show_map);
        com.google.android.gms.internal.ads.a.v("placeholder_image_id=", Internal.sanitize(this.placeholder_image_id), arrayList);
        com.appsflyer.internal.k.y("show_polyline=", arrayList, this.show_polyline);
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        arrayList.add("map_height=" + this.map_height);
        LatLng latLng = this.destination_geofence_breach_location;
        if (latLng != null) {
            arrayList.add("destination_geofence_breach_location=" + latLng);
        }
        if (!this.map_bounds.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("map_bounds=", arrayList, this.map_bounds);
        }
        MapOverlay mapOverlay = this.map_overlay;
        if (mapOverlay != null) {
            arrayList.add("map_overlay=" + mapOverlay);
        }
        com.appsflyer.internal.k.q(this.auto_switch_timer, "auto_switch_timer=", arrayList);
        com.appsflyer.internal.k.y("priority=", arrayList, this.priority);
        com.google.android.gms.internal.ads.a.v("minimized_image=", Internal.sanitize(this.minimized_image), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        arrayList.add("display_state=" + this.display_state);
        RefreshView refreshView = this.refresh_view;
        if (refreshView != null) {
            arrayList.add("refresh_view=" + refreshView);
        }
        com.google.android.gms.internal.ads.a.v("map_display_state_switch_reason=", Internal.sanitize(this.map_display_state_switch_reason), arrayList);
        com.google.android.gms.internal.ads.a.v("track_page_state=", Internal.sanitize(this.track_page_state), arrayList);
        com.appsflyer.internal.k.y("track_force_refresh=", arrayList, this.track_force_refresh);
        com.google.android.gms.internal.ads.a.v("placeholder_lottie_id=", Internal.sanitize(this.placeholder_lottie_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "MapWidget{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CONNECTOR_INVALID", "CONNECTOR_NONE", "CONNECTOR_DOTTED", "CONNECTOR_TRICOLOUR", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector$CONNECTOR_DOTTED;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector$CONNECTOR_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector$CONNECTOR_NONE;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector$CONNECTOR_TRICOLOUR;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Connector implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Connector> ADAPTER = new be(kotlin.jvm.internal.q.a(Connector.class), Syntax.PROTO_3, CONNECTOR_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26763a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector$CONNECTOR_DOTTED;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CONNECTOR_DOTTED extends Connector {

            @NotNull
            public static final CONNECTOR_DOTTED INSTANCE = new CONNECTOR_DOTTED();

            private CONNECTOR_DOTTED() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CONNECTOR_DOTTED);
            }

            public final int hashCode() {
                return -932455730;
            }

            public final String toString() {
                return "CONNECTOR_DOTTED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector$CONNECTOR_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CONNECTOR_INVALID extends Connector {

            @NotNull
            public static final CONNECTOR_INVALID INSTANCE = new CONNECTOR_INVALID();

            private CONNECTOR_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CONNECTOR_INVALID);
            }

            public final int hashCode() {
                return 1273853363;
            }

            public final String toString() {
                return "CONNECTOR_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector$CONNECTOR_NONE;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CONNECTOR_NONE extends Connector {

            @NotNull
            public static final CONNECTOR_NONE INSTANCE = new CONNECTOR_NONE();

            private CONNECTOR_NONE() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CONNECTOR_NONE);
            }

            public final int hashCode() {
                return -1202905892;
            }

            public final String toString() {
                return "CONNECTOR_NONE";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector$CONNECTOR_TRICOLOUR;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CONNECTOR_TRICOLOUR extends Connector {

            @NotNull
            public static final CONNECTOR_TRICOLOUR INSTANCE = new CONNECTOR_TRICOLOUR();

            private CONNECTOR_TRICOLOUR() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CONNECTOR_TRICOLOUR);
            }

            public final int hashCode() {
                return 1489032179;
            }

            public final String toString() {
                return "CONNECTOR_TRICOLOUR";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static Connector a(int i2) {
                if (i2 == 0) {
                    return CONNECTOR_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return CONNECTOR_NONE.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : CONNECTOR_TRICOLOUR.INSTANCE;
                }
                return CONNECTOR_DOTTED.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$Connector;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Connector {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.gandalf.widgets.v2.MapWidget.Connector, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26678a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Connector(int i2) {
            this.f26763a = i2;
        }

        @NotNull
        public static final Connector fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26678a() {
            return this.f26763a;
        }

        public /* synthetic */ Connector(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "MAP_HEIGHT_INVALID", "MAP_HEIGHT_COLLAPSED", "MAP_HEIGHT_DEFAULT", "MAP_HEIGHT_EXPANDED", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight$MAP_HEIGHT_COLLAPSED;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight$MAP_HEIGHT_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight$MAP_HEIGHT_EXPANDED;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight$MAP_HEIGHT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class MapHeight implements WireEnum {

        @NotNull
        public static final ProtoAdapter<MapHeight> ADAPTER = new ce(kotlin.jvm.internal.q.a(MapHeight.class), Syntax.PROTO_3, MAP_HEIGHT_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26764a;

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static MapHeight a(int i2) {
                if (i2 == 0) {
                    return MAP_HEIGHT_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return MAP_HEIGHT_COLLAPSED.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : MAP_HEIGHT_EXPANDED.INSTANCE;
                }
                return MAP_HEIGHT_DEFAULT.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight$MAP_HEIGHT_COLLAPSED;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MAP_HEIGHT_COLLAPSED extends MapHeight {

            @NotNull
            public static final MAP_HEIGHT_COLLAPSED INSTANCE = new MAP_HEIGHT_COLLAPSED();

            private MAP_HEIGHT_COLLAPSED() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MAP_HEIGHT_COLLAPSED);
            }

            public final int hashCode() {
                return 2035389822;
            }

            public final String toString() {
                return "MAP_HEIGHT_COLLAPSED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight$MAP_HEIGHT_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MAP_HEIGHT_DEFAULT extends MapHeight {

            @NotNull
            public static final MAP_HEIGHT_DEFAULT INSTANCE = new MAP_HEIGHT_DEFAULT();

            private MAP_HEIGHT_DEFAULT() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MAP_HEIGHT_DEFAULT);
            }

            public final int hashCode() {
                return -1757824216;
            }

            public final String toString() {
                return "MAP_HEIGHT_DEFAULT";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight$MAP_HEIGHT_EXPANDED;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MAP_HEIGHT_EXPANDED extends MapHeight {

            @NotNull
            public static final MAP_HEIGHT_EXPANDED INSTANCE = new MAP_HEIGHT_EXPANDED();

            private MAP_HEIGHT_EXPANDED() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MAP_HEIGHT_EXPANDED);
            }

            public final int hashCode() {
                return -1241357166;
            }

            public final String toString() {
                return "MAP_HEIGHT_EXPANDED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight$MAP_HEIGHT_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class MAP_HEIGHT_INVALID extends MapHeight {

            @NotNull
            public static final MAP_HEIGHT_INVALID INSTANCE = new MAP_HEIGHT_INVALID();

            private MAP_HEIGHT_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof MAP_HEIGHT_INVALID);
            }

            public final int hashCode() {
                return -1342843170;
            }

            public final String toString() {
                return "MAP_HEIGHT_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/MapWidget$MapHeight;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends MapHeight {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.gandalf.widgets.v2.MapWidget.MapHeight, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26678a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private MapHeight(int i2) {
            this.f26764a = i2;
        }

        @NotNull
        public static final MapHeight fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26678a() {
            return this.f26764a;
        }

        public /* synthetic */ MapHeight(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public MapWidget() {
        this(null, null, null, null, null, false, null, false, null, null, null, null, null, 0, false, null, null, null, null, null, null, false, null, null, 16777215, null);
    }

    public MapWidget(MapMarker mapMarker, MapMarker mapMarker2, MapMarker mapMarker3, @NotNull List<MapMarker> list, @NotNull Connector connector, boolean z, @NotNull String str, boolean z2, @NotNull String str2, @NotNull MapHeight mapHeight, LatLng latLng, @NotNull List<LatLng> list2, MapOverlay mapOverlay, int i2, boolean z3, @NotNull String str3, Analytics analytics, @NotNull TrackDisplayState trackDisplayState, RefreshView refreshView, @NotNull String str4, @NotNull String str5, boolean z4, @NotNull String str6, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.source = mapMarker;
        this.destination = mapMarker2;
        this.rider = mapMarker3;
        this.source_destination = connector;
        this.show_map = z;
        this.placeholder_image_id = str;
        this.show_polyline = z2;
        this.id = str2;
        this.map_height = mapHeight;
        this.destination_geofence_breach_location = latLng;
        this.map_overlay = mapOverlay;
        this.auto_switch_timer = i2;
        this.priority = z3;
        this.minimized_image = str3;
        this.analytics = analytics;
        this.display_state = trackDisplayState;
        this.refresh_view = refreshView;
        this.map_display_state_switch_reason = str4;
        this.track_page_state = str5;
        this.track_force_refresh = z4;
        this.placeholder_lottie_id = str6;
        this.waypoints = Internal.immutableCopyOf("waypoints", list);
        this.map_bounds = Internal.immutableCopyOf("map_bounds", list2);
    }
}
