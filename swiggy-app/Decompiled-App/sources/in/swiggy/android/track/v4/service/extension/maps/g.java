package in.swiggy.android.track.v4.service.extension.maps;

import android.content.Context;
import android.graphics.Color;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.appevents.j;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.SquareCap;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.swiggylocation.animator.MarkerPositionAnimator;
import in.swiggy.android.track.m;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.track.v4.service.s;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes7.dex */
public abstract class g {
    public static final void a(s sVar, com.google.android.gms.maps.model.e eVar, com.google.android.gms.maps.model.g gVar, LatLng latLng, LatLngBounds latLngBounds) {
        if (Intrinsics.e(eVar.a(), latLng) || gVar == null) {
            return;
        }
        in.swiggy.android.track.utils.b bVar = in.swiggy.android.track.utils.b.f66413a;
        latLng.getClass();
        MarkerPositionAnimator markerPositionAnimator = new MarkerPositionAnimator(sVar.o, gVar, in.swiggy.android.track.utils.b.a(latLng, gVar.a()));
        d dVar = new d(sVar, latLngBounds, 1);
        d dVar2 = new d(sVar, gVar, 2);
        long j2 = sVar.M;
        markerPositionAnimator.b(dVar, dVar2, j2 > 0 ? 15000 - j2 : 0L);
    }

    public static void b(s sVar, LatLngBounds latLngBounds, boolean z, int i2, int i3) {
        if ((i3 & 4) != 0) {
            i2 = MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE;
        }
        int iN = sVar.f67291f.n(sVar.f() ? in.swiggy.android.commonsui.ui.g.dimen_72dp : in.swiggy.android.commonsui.ui.g.dimen_40dp);
        sVar.getClass();
        latLngBounds.getClass();
        com.google.android.gms.maps.g gVar = sVar.f67297l;
        try {
            if (z) {
                if (gVar != null) {
                    gVar.e(in.swiggy.android.utils.toolargetool.d.w(latLngBounds, iN), i2, new in.swiggy.android.mxn_common.helpers.b(8));
                }
            } else if (gVar != null) {
                gVar.i(in.swiggy.android.utils.toolargetool.d.w(latLngBounds, iN));
            }
        } catch (Throwable th) {
            w.l("TrackServiceUtils", th);
        }
    }

    public static final void c(s sVar, LatLng latLng, LatLngBounds latLngBounds) {
        latLng.getClass();
        com.google.android.gms.maps.model.e eVar = sVar.o;
        if (eVar != null) {
            b0.q(eVar, latLng, 800L, null);
        }
        b(sVar, latLngBounds, true, 800, 8);
    }

    public static final void d(final s sVar, final in.swiggy.koordinates.compass.directions.data.a aVar, boolean z, final LatLngBounds latLngBounds) {
        final com.google.android.gms.maps.model.g gVarD;
        String str;
        in.swiggy.koordinates.core.e eVar = aVar.b;
        final ArrayList arrayListG0 = CollectionsKt.G0(sVar.K);
        if (!z) {
            com.google.android.gms.maps.model.e eVar2 = sVar.o;
            com.google.android.gms.maps.model.g gVar = sVar.J;
            in.swiggy.android.track.utils.b bVar = in.swiggy.android.track.utils.b.f66413a;
            LatLng latLngG = in.swiggy.android.track.utils.b.g(eVar);
            TrackMapServicePathPolylineExtensionKt$processUnDeviatedResponse$2 trackMapServicePathPolylineExtensionKt$processUnDeviatedResponse$2 = new TrackMapServicePathPolylineExtensionKt$processUnDeviatedResponse$2(4, sVar, g.class, "animateRiderMarker", "animateRiderMarker(Lin/swiggy/android/track/v4/service/TrackMapHandlerService;Lcom/google/android/gms/maps/model/Marker;Lcom/google/android/gms/maps/model/Polyline;Lcom/google/android/gms/maps/model/LatLng;Lcom/google/android/gms/maps/model/LatLngBounds;)V", 1);
            if (eVar2 == null || gVar == null) {
                return;
            }
            trackMapServicePathPolylineExtensionKt$processUnDeviatedResponse$2.invoke(eVar2, gVar, latLngG, latLngBounds);
            return;
        }
        com.google.android.gms.maps.model.g gVar2 = sVar.J;
        if (gVar2 != null) {
            gVar2.b();
        }
        PolylineOptions polylineOptions = new PolylineOptions();
        polylineOptions.b = 10.0f;
        polylineOptions.f21272h = new SquareCap();
        polylineOptions.f21273i = new SquareCap();
        polylineOptions.f21274j = 2;
        com.google.android.gms.maps.g gVar3 = sVar.f67297l;
        if (gVar3 != null) {
            PolylineOptions polylineOptions2 = new PolylineOptions();
            AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) sVar.f67296k).a();
            TrackOrderType trackOrderType = sVar.f67287a.b;
            appTypeA.getClass();
            if (com.bumptech.glide.d.h0(appTypeA)) {
                str = "#000000";
            } else {
                str = trackOrderType == TrackOrderType.INSTAMART ? "#FF0050FF" : "#e46d47";
            }
            polylineOptions2.f21267c = Color.parseColor(str);
            gVarD = gVar3.d(polylineOptions2);
        } else {
            gVarD = null;
        }
        if (arrayListG0.isEmpty()) {
            return;
        }
        in.swiggy.android.track.utils.b bVar2 = in.swiggy.android.track.utils.b.f66413a;
        int iA = in.swiggy.android.track.utils.b.a(in.swiggy.android.track.utils.b.g(eVar), (List) arrayListG0.get(0));
        if (iA > 0) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((Collection) arrayListG0.get(0));
            arrayList.subList(0, iA).clear();
            if (arrayListG0.size() > 0) {
                arrayListG0.remove((ArrayList) arrayListG0.get(0));
                arrayListG0.add(0, arrayList);
            }
        }
        ArrayList arrayList2 = (ArrayList) j.K(0, arrayListG0);
        LatLng latLng = arrayList2 != null ? (LatLng) j.K(0, arrayList2) : null;
        final com.google.android.gms.maps.model.e eVar3 = sVar.o;
        if (eVar3 != null) {
            b0.q(eVar3, latLng, 600L, new Function0() { // from class: in.swiggy.android.track.v4.service.extension.maps.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    ArrayList arrayList3 = arrayListG0;
                    ArrayList arrayList4 = (ArrayList) j.K(0, arrayList3);
                    LatLng latLng2 = arrayList4 != null ? (LatLng) j.K(1, arrayList4) : null;
                    com.google.android.gms.maps.model.e eVar4 = eVar3;
                    b0.p(eVar4, latLng2, 4);
                    LatLng latLngA = eVar4.a();
                    latLngA.getClass();
                    in.swiggy.android.track.utils.b bVar3 = in.swiggy.android.track.utils.b.f66413a;
                    in.swiggy.koordinates.compass.directions.data.a aVar2 = aVar;
                    ArrayList arrayListL = a0.l(latLngA, in.swiggy.android.track.utils.b.g(aVar2.f84917c));
                    List<in.swiggy.koordinates.core.e> list = aVar2.f84918d;
                    ArrayList arrayList5 = new ArrayList(kotlin.collections.b0.q(list, 10));
                    for (in.swiggy.koordinates.core.e eVar5 : list) {
                        in.swiggy.android.track.utils.b bVar4 = in.swiggy.android.track.utils.b.f66413a;
                        arrayList5.add(in.swiggy.android.track.utils.b.g(eVar5));
                    }
                    arrayListL.addAll(arrayList5);
                    LatLng[] latLngArr = (LatLng[]) arrayListL.toArray(new LatLng[0]);
                    LatLngBounds latLngBoundsA = b0.A((LatLng[]) Arrays.copyOf(latLngArr, latLngArr.length));
                    s sVar2 = sVar;
                    g.b(sVar2, latLngBoundsA, true, 600, 8);
                    n.w(LifecycleOwnerKt.getLifecycleScope(sVar2.f67289d), null, null, new TrackMapServicePathPolylineExtensionKt$processUnDeviatedResponse$1$2$1$2(gVarD, arrayList3, sVar2, aVar2, latLngBounds, null), 3);
                    return Unit.f87273a;
                }
            });
        }
    }

    public static final void e(s sVar, Context context, com.google.android.gms.maps.g gVar, boolean z) {
        context.getClass();
        if (!z) {
            gVar.j(MapStyleOptions.a(context, m.google_maps_style_track_v4));
            return;
        }
        LifecycleOwner viewLifecycleOwner = sVar.f67289d.getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new TrackMapServiceGoogleMapExtensionKt$setThemeForGoogleMap$1(gVar, context, null), 3);
    }
}
