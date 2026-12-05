package in.swiggy.android.track.v4.data.mapwidget.transformer;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.type.LatLng;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.MapMarker;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f66508a;

    public a(c cVar) {
        cVar.getClass();
        this.f66508a = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final in.swiggy.android.track.v4.data.mapwidget.model.a transform(MapMarker mapMarker) {
        mapMarker.getClass();
        if (mapMarker.equals(new MapMarker(null, null, null, null, null, 31, null)) || Intrinsics.e(mapMarker.getLocation(), new LatLng(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 7, null)) || mapMarker.getLocation() == null) {
            return null;
        }
        String marker_image_id = mapMarker.getMarker_image_id();
        String marker_annotation = mapMarker.getMarker_annotation();
        LatLng location = mapMarker.getLocation();
        com.google.android.gms.maps.model.LatLng latLng = location != null ? new com.google.android.gms.maps.model.LatLng(location.getLatitude(), location.getLongitude()) : null;
        Cta cta = mapMarker.getCta();
        if (cta == null) {
            cta = new Cta(null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, 32767, null);
        }
        return new in.swiggy.android.track.v4.data.mapwidget.model.a(marker_image_id, marker_annotation, latLng, (CTA) this.f66508a.transform(cta));
    }
}
