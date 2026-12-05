package in.swiggy.android.track.v4.data.mapwidget.transformer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.type.LatLng;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.MapMarker;
import com.swiggy.gandalf.widgets.v2.MapOverlay;
import com.swiggy.gandalf.widgets.v2.MapWidget;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import com.swiggy.gandalf.widgets.v2.TextBlock;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.track.v4.data.mapwidget.model.MapSourceDestinationPolylineType;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackDisplayState;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackMapHeight;
import in.swiggy.android.track.v4.data.mapwidget.model.d;
import in.swiggy.android.track.v4.data.mapwidget.model.e;
import in.swiggy.android.track.v4.data.mapwidget.model.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f66509a;
    public final in.swiggy.android.accounts.order.b b;

    public b(a aVar, in.swiggy.android.accounts.order.b bVar) {
        this.f66509a = aVar;
        this.b = bVar;
    }

    public static e a(StylizedText stylizedText) {
        if (stylizedText.equals(new StylizedText(null, null, null, null, null, null, null, null, null, null, null, 2047, null))) {
            return null;
        }
        return new e(stylizedText.getBody(), stylizedText.getHighlight_pre_string(), stylizedText.getHighlight_post_string(), stylizedText.getHighlighted_text_colour(), stylizedText.getNormal_text_colour(), stylizedText.getStart_image_id(), stylizedText.getEnd_image_id());
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        MapSourceDestinationPolylineType mapSourceDestinationPolylineType;
        TrackMapHeight trackMapHeight;
        in.swiggy.android.track.v4.data.mapwidget.model.b bVar;
        TrackDisplayState trackDisplayState;
        MapWidget mapWidget = (MapWidget) obj;
        mapWidget.getClass();
        String id = mapWidget.getId();
        MapMarker source = mapWidget.getSource();
        if (source == null) {
            source = new MapMarker(null, null, null, null, null, 31, null);
        }
        a aVar = this.f66509a;
        in.swiggy.android.track.v4.data.mapwidget.model.a aVarTransform = aVar.transform(source);
        MapMarker destination = mapWidget.getDestination();
        if (destination == null) {
            destination = new MapMarker(null, null, null, null, null, 31, null);
        }
        in.swiggy.android.track.v4.data.mapwidget.model.a aVarTransform2 = aVar.transform(destination);
        MapMarker rider = mapWidget.getRider();
        if (rider == null) {
            rider = new MapMarker(null, null, null, null, null, 31, null);
        }
        in.swiggy.android.track.v4.data.mapwidget.model.a aVarTransform3 = aVar.transform(rider);
        List<MapMarker> waypoints = mapWidget.getWaypoints();
        List listA = waypoints != null ? this.b.a(waypoints) : EmptyList.f87280a;
        MapWidget.Connector source_destination = mapWidget.getSource_destination();
        source_destination.getClass();
        if (source_destination.equals(MapWidget.Connector.CONNECTOR_DOTTED.INSTANCE)) {
            mapSourceDestinationPolylineType = MapSourceDestinationPolylineType.DOTTED;
        } else {
            mapSourceDestinationPolylineType = source_destination.equals(MapWidget.Connector.CONNECTOR_TRICOLOUR.INSTANCE) ? MapSourceDestinationPolylineType.TRICOLOR : MapSourceDestinationPolylineType.NONE;
        }
        MapSourceDestinationPolylineType mapSourceDestinationPolylineType2 = mapSourceDestinationPolylineType;
        boolean show_map = mapWidget.getShow_map();
        String placeholder_image_id = mapWidget.getPlaceholder_image_id();
        boolean show_polyline = mapWidget.getShow_polyline();
        LatLng destination_geofence_breach_location = mapWidget.getDestination_geofence_breach_location();
        com.google.android.gms.maps.model.LatLng latLng = (Intrinsics.e(destination_geofence_breach_location, new LatLng(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 7, null)) || destination_geofence_breach_location == null) ? null : new com.google.android.gms.maps.model.LatLng(destination_geofence_breach_location.getLatitude(), destination_geofence_breach_location.getLongitude());
        MapWidget.MapHeight map_height = mapWidget.getMap_height();
        map_height.getClass();
        if (map_height.equals(MapWidget.MapHeight.MAP_HEIGHT_COLLAPSED.INSTANCE)) {
            trackMapHeight = TrackMapHeight.COLLAPSED;
        } else if (map_height.equals(MapWidget.MapHeight.MAP_HEIGHT_DEFAULT.INSTANCE)) {
            trackMapHeight = TrackMapHeight.DEFAULT;
        } else {
            trackMapHeight = map_height.equals(MapWidget.MapHeight.MAP_HEIGHT_EXPANDED.INSTANCE) ? TrackMapHeight.EXPANDED : TrackMapHeight.INVALID;
        }
        TrackMapHeight trackMapHeight2 = trackMapHeight;
        List<LatLng> map_bounds = mapWidget.getMap_bounds();
        ArrayList arrayListS = androidx.activity.a.s(map_bounds);
        Iterator it = map_bounds.iterator();
        while (it.hasNext()) {
            LatLng latLng2 = (LatLng) it.next();
            if (Intrinsics.e(latLng2, new LatLng(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 7, null))) {
                it = it;
                trackMapHeight2 = trackMapHeight2;
            } else {
                com.google.android.gms.maps.model.LatLng latLng3 = latLng2 == null ? null : new com.google.android.gms.maps.model.LatLng(latLng2.getLatitude(), latLng2.getLongitude());
                if (latLng3 != null) {
                    arrayListS.add(latLng3);
                }
            }
            trackMapHeight2 = trackMapHeight2;
            it = it;
        }
        TrackMapHeight trackMapHeight3 = trackMapHeight2;
        MapOverlay map_overlay = mapWidget.getMap_overlay();
        if (map_overlay == null) {
            map_overlay = new MapOverlay(null, null, null, 7, null);
        }
        if (map_overlay.equals(new MapOverlay(null, null, null, 7, null))) {
            bVar = null;
        } else {
            StylizedText title = map_overlay.getTitle();
            if (title == null) {
                title = new StylizedText(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
            }
            e eVarA = a(title);
            List<TextBlock> callouts = map_overlay.getCallouts();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = callouts.iterator();
            while (it2.hasNext()) {
                TextBlock textBlock = (TextBlock) it2.next();
                StylizedText title2 = textBlock.getTitle();
                if (title2 == null) {
                    title2 = new StylizedText(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
                }
                Iterator it3 = it2;
                e eVarA2 = a(title2);
                StylizedText subtitle = textBlock.getSubtitle();
                if (subtitle == null) {
                    subtitle = new StylizedText(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
                }
                arrayList.add(new f(eVarA2, a(subtitle)));
                it2 = it3;
            }
            bVar = new in.swiggy.android.track.v4.data.mapwidget.model.b(eVarA, CollectionsKt.E0(arrayList));
        }
        Integer numValueOf = Integer.valueOf(mapWidget.getAuto_switch_timer());
        String minimized_image = mapWidget.getMinimized_image();
        Boolean boolValueOf = Boolean.valueOf(mapWidget.getPriority());
        Analytics analytics = mapWidget.getAnalytics();
        com.swiggy.gandalf.widgets.v2.TrackDisplayState display_state = mapWidget.getDisplay_state();
        display_state.getClass();
        if (display_state.equals(com.swiggy.gandalf.widgets.v2.TrackDisplayState.TRACK_DISPLAY_STATE_MAPS.INSTANCE)) {
            trackDisplayState = TrackDisplayState.TRACK_DISPLAY_STATE_MAPS;
        } else if (display_state.equals(com.swiggy.gandalf.widgets.v2.TrackDisplayState.TRACK_DISPLAY_STATE_IMMERSIVE_ADS.INSTANCE)) {
            trackDisplayState = TrackDisplayState.TRACK_DISPLAY_STATE_IMMERSIVE_ADS;
        } else {
            trackDisplayState = display_state.equals(com.swiggy.gandalf.widgets.v2.TrackDisplayState.TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH.INSTANCE) ? TrackDisplayState.TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH : TrackDisplayState.TRACK_DISPLAY_STATE_MAPS;
        }
        return new d(new in.swiggy.android.track.v4.data.mapwidget.model.c(id, aVarTransform, aVarTransform2, aVarTransform3, listA, mapSourceDestinationPolylineType2, show_map, placeholder_image_id, show_polyline, latLng, trackMapHeight3, arrayListS, bVar, numValueOf, minimized_image, boolValueOf, analytics, trackDisplayState, mapWidget.getRefresh_view(), mapWidget.getMap_display_state_switch_reason(), mapWidget.getTrack_page_state(), mapWidget.getTrack_force_refresh()));
    }
}
