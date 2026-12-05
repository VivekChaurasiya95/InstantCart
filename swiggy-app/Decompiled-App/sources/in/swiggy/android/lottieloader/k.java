package in.swiggy.android.lottieloader;

import androidx.transition.o;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.t;
import in.swiggy.android.commons.utils.w;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f55613a;
    public IFeatureFlags b;

    public k(in.swiggy.android.commons.utils.contextservice.c cVar) {
        cVar.getClass();
        this.f55613a = cVar;
    }

    public static in.swiggy.android.mvvm.base.a c(k kVar, ScreenName screenName, Function0 function0, int i2, List list, Function1 function1, LinkedHashMap linkedHashMap, boolean z, boolean z2, int i3) {
        List list2;
        h hVar;
        Object next;
        if ((i3 & 8) != 0) {
            list = null;
        }
        if ((i3 & 16) != 0) {
            function1 = null;
        }
        if ((i3 & 32) != 0) {
            linkedHashMap = null;
        }
        if ((i3 & 64) != 0) {
            z = false;
        }
        if ((i3 & 128) != 0) {
            z2 = false;
        }
        String lowerCase = "dineout_collection_poi_dark";
        File fileS = ((in.swiggy.android.commons.utils.contextservice.b) kVar.f55613a).s();
        String value = kVar.e().getValue("android_descriptive_shimmer_data_v2");
        boolean zO = com.facebook.appevents.j.O(kVar.e().getValue("android_enable_descriptive_shimmer"), false);
        if (value != null) {
            try {
                if (!StringsKt.T(value) && zO) {
                    r rVar = t.f32023a;
                    rVar.getClass();
                    e eVar = (e) rVar.b(value, e.Companion.serializer());
                    if (screenName != ScreenName.DINEOUT_COLLECTION_POI || !z2 || eVar == null || !o.D(eVar, "dineout_collection_poi_dark")) {
                        lowerCase = screenName.name().toLowerCase(Locale.ROOT);
                        lowerCase.getClass();
                    }
                    if (eVar != null && (list2 = eVar.f55604a) != null && !list2.isEmpty() && o.D(eVar, lowerCase)) {
                        in.swiggy.android.commons.liteListing.h hVar2 = in.swiggy.android.commons.liteListing.g.f31891a;
                        in.swiggy.android.commons.liteListing.h hVar3 = in.swiggy.android.commons.liteListing.g.f31891a;
                        if (hVar3.b && hVar3.f31892a.f31887a.f31894a) {
                            if (function1 != null) {
                                function1.invoke(Boolean.TRUE);
                            }
                            return (in.swiggy.android.mvvm.base.a) function0.invoke();
                        }
                        List list3 = eVar.f55604a;
                        if (list3 != null) {
                            Iterator it = list3.iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!Intrinsics.e(((h) next).f55607a, lowerCase));
                            hVar = (h) next;
                        } else {
                            hVar = null;
                        }
                        if (list != null) {
                            if ((!list.isEmpty() ? list : null) != null && hVar != null) {
                                hVar.f55608c = list;
                            }
                        }
                        if (!in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.k(fileS, hVar != null ? hVar.b : null)) {
                            return (in.swiggy.android.mvvm.base.a) function0.invoke();
                        }
                        if (hVar == null) {
                            return (in.swiggy.android.mvvm.base.a) function0.invoke();
                        }
                        l lVar = new l(hVar, i2, z);
                        if (linkedHashMap != null) {
                            lVar.r.f(linkedHashMap);
                        }
                        return lVar;
                    }
                    return (in.swiggy.android.mvvm.base.a) function0.invoke();
                }
            } catch (Exception e2) {
                w.l("LottieLoaderFactory", e2);
                return (in.swiggy.android.mvvm.base.a) function0.invoke();
            }
        }
        return (in.swiggy.android.mvvm.base.a) function0.invoke();
    }

    public static in.swiggy.android.mvvm.base.a d(k kVar, ScreenName screenName, List list, Function0 function0, Function1 function1) {
        kVar.getClass();
        screenName.getClass();
        return c(kVar, screenName, function0, -1, list, function1, null, false, false, 224);
    }

    public final in.swiggy.android.mvvm.base.a a(ScreenName screenName, int i2, Function0 function0) {
        screenName.getClass();
        return c(this, screenName, function0, i2, null, null, null, false, false, 248);
    }

    public final IFeatureFlags e() {
        IFeatureFlags iFeatureFlags = this.b;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }
}
