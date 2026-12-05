package in.swiggy.android.track.utils;

import android.graphics.Color;
import com.facebook.appevents.j;
import com.google.android.gms.maps.g;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.RoundCap;
import com.swiggy.gandalf.widgets.v2.StylizedText;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.commonsui.utils.k;
import in.swiggy.android.commonsui.utils.m;
import in.swiggy.android.commonsui.utils.n;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.dls.span.e;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.instamart.discovery.landing.compose.screen.g1;
import in.swiggy.android.swiggylocation.animator.PolyLineAnimator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f66413a;
    public static final String b;

    static {
        b bVar = new b();
        f66413a = bVar;
        b = bVar.getClass().getSimpleName();
    }

    public static int a(LatLng latLng, List list) {
        latLng.getClass();
        if (list == null) {
            return -1;
        }
        androidx.core.util.b bVarQ = l.q(latLng, list);
        int size = list.size();
        Object obj = bVarQ.b;
        obj.getClass();
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue < 0 || iIntValue >= size) {
            return -1;
        }
        Integer num = (Integer) bVarQ.b;
        int iIntValue2 = num != null ? num.intValue() : Integer.MAX_VALUE;
        int i2 = iIntValue2 + 1;
        return i2 < list.size() ? i2 : iIntValue2;
    }

    public static void b(final g gVar, final List list, final int i2, final ArrayList arrayList, final List list2, final float f2, final Function0 function0) {
        List list3;
        PolylineOptions polylineOptions = new PolylineOptions();
        polylineOptions.b = f2;
        polylineOptions.f21267c = ((Number) list.get(i2)).intValue();
        polylineOptions.f21273i = new RoundCap();
        com.google.android.gms.maps.model.g gVarD = gVar != null ? gVar.d(polylineOptions) : null;
        if (gVarD != null && list2 != null) {
            list2.add(gVarD);
        }
        if (i2 > 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll((Collection) arrayList.get(i2 - 1));
            arrayList2.addAll((Collection) arrayList.get(i2));
            list3 = arrayList2;
        } else {
            list3 = (List) arrayList.get(i2);
        }
        new PolyLineAnimator(gVarD, list3, 0).a(new Function0() { // from class: in.swiggy.android.track.utils.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List list4 = list;
                int size = list4.size() - 1;
                int i3 = i2;
                if (i3 < size) {
                    b bVar = b.f66413a;
                    b.b(gVar, list4, i3 + 1, arrayList, list2, f2, function0);
                } else {
                    Function0 function1 = function0;
                    if (function1 != null) {
                        function1.invoke();
                    }
                }
                return Unit.f87273a;
            }
        });
    }

    public static e c(StylizedText stylizedText) {
        e eVar = new e();
        if (stylizedText != null) {
            if (!com.google.android.play.core.appupdate.b.v0(stylizedText.getHighlight_pre_string()) || !com.google.android.play.core.appupdate.b.v0(stylizedText.getHighlight_post_string())) {
                eVar.i(stylizedText.getBody());
                String strF = p.f(stylizedText.getNormal_text_colour());
                if (strF == null) {
                    strF = "text_color_low_emphasis";
                }
                eVar.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
                return eVar;
            }
            char[] cArr = k.f32650a;
            for (n nVar : k.b(stylizedText.getBody(), stylizedText.getHighlight_pre_string(), stylizedText.getHighlight_post_string())) {
                if (nVar instanceof m) {
                    eVar.i(nVar.f32651a);
                    String strF2 = p.f(stylizedText.getNormal_text_colour());
                    if (strF2 == null) {
                        strF2 = "text_color_med_emphasis";
                    }
                    eVar.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF2, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
                } else if (nVar instanceof in.swiggy.android.commonsui.utils.l) {
                    eVar.i(nVar.f32651a);
                    String strF3 = p.f(stylizedText.getHighlighted_text_colour());
                    if (strF3 == null) {
                        strF3 = "text_color_high_emphasis";
                    }
                    eVar.b(in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF3, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS));
                }
            }
        }
        return eVar;
    }

    public static ArrayList d(int... iArr) {
        ArrayList arrayList = new ArrayList();
        int i2 = iArr[1];
        int i3 = iArr[0];
        for (int i4 = 0; i4 < 30; i4++) {
            float f2 = i4 / 30.0f;
            float f3 = 1.0f - f2;
            arrayList.add(Integer.valueOf(Color.rgb((int) ((((i3 >> 16) & 255) * f3) + (((i2 >> 16) & 255) * f2)), (int) ((((i3 >> 8) & 255) * f3) + (((i2 >> 8) & 255) * f2)), (int) (((i3 & 255) * f3) + ((i2 & 255) * f2)))));
        }
        return arrayList;
    }

    public static ArrayList e(int i2, List list) {
        int size = list.size() / i2;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = size;
        int i5 = 0;
        while (i3 < i2) {
            arrayList.add(list.subList(i5, i4));
            i3++;
            int i6 = i4;
            i4 += size;
            i5 = i6;
        }
        return arrayList;
    }

    public static LatLng g(in.swiggy.koordinates.core.e eVar) {
        eVar.getClass();
        return new LatLng(eVar.f85061a, eVar.b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(in.swiggy.koordinates.compass.directions.data.a aVar, long j2, ArrayList arrayList, com.google.android.gms.maps.model.e eVar, Function1 function1, ContinuationImpl continuationImpl) {
        TrackServiceUtils$processDirectionsSuccessResponseUtil$1 trackServiceUtils$processDirectionsSuccessResponseUtil$1;
        if (continuationImpl instanceof TrackServiceUtils$processDirectionsSuccessResponseUtil$1) {
            trackServiceUtils$processDirectionsSuccessResponseUtil$1 = (TrackServiceUtils$processDirectionsSuccessResponseUtil$1) continuationImpl;
            int i2 = trackServiceUtils$processDirectionsSuccessResponseUtil$1.f66405g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackServiceUtils$processDirectionsSuccessResponseUtil$1.f66405g = i2 - Integer.MIN_VALUE;
            } else {
                trackServiceUtils$processDirectionsSuccessResponseUtil$1 = new TrackServiceUtils$processDirectionsSuccessResponseUtil$1(this, continuationImpl);
            }
        } else {
            trackServiceUtils$processDirectionsSuccessResponseUtil$1 = new TrackServiceUtils$processDirectionsSuccessResponseUtil$1(this, continuationImpl);
        }
        Object obj = trackServiceUtils$processDirectionsSuccessResponseUtil$1.f66403e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackServiceUtils$processDirectionsSuccessResponseUtil$1.f66405g;
        if (i3 == 0) {
            kotlin.l.b(obj);
            trackServiceUtils$processDirectionsSuccessResponseUtil$1.f66400a = aVar;
            trackServiceUtils$processDirectionsSuccessResponseUtil$1.b = arrayList;
            trackServiceUtils$processDirectionsSuccessResponseUtil$1.f66401c = eVar;
            trackServiceUtils$processDirectionsSuccessResponseUtil$1.f66402d = function1;
            trackServiceUtils$processDirectionsSuccessResponseUtil$1.f66405g = 1;
            if (kotlinx.coroutines.n.l(j2, trackServiceUtils$processDirectionsSuccessResponseUtil$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function1 = (Function1) trackServiceUtils$processDirectionsSuccessResponseUtil$1.f66402d;
            eVar = trackServiceUtils$processDirectionsSuccessResponseUtil$1.f66401c;
            arrayList = trackServiceUtils$processDirectionsSuccessResponseUtil$1.b;
            aVar = trackServiceUtils$processDirectionsSuccessResponseUtil$1.f66400a;
            kotlin.l.b(obj);
        }
        ArrayList arrayList2 = arrayList;
        com.google.android.gms.maps.model.e eVar2 = eVar;
        Function1 function2 = function1;
        in.swiggy.koordinates.compass.directions.data.a aVar2 = aVar;
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList3 = (ArrayList) j.K(0, arrayList2);
            LatLng latLng = arrayList3 != null ? (LatLng) j.K(0, arrayList3) : null;
            if (eVar2 != null) {
                b0.q(eVar2, latLng, 300L, new g1(eVar2, arrayList2, aVar2, function2, 9));
            }
        }
        return Unit.f87273a;
    }
}
