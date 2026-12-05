package in.swiggy.android.widget.multisizemxn.item;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.AssetType;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;
import in.swiggy.android.tejas.feature.listing.v;
import java.util.HashMap;
import kotlin.Result;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.android.commonsui.utils.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f75910a;
    public final IFeatureFlags b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.f f75911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.menupage.fragment.g f75912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.menupage.fragment.g f75913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f75914f;

    public b(in.swiggy.android.analytics.newrelic.b bVar, IFeatureFlags iFeatureFlags, in.swiggy.android.analytics.newrelic.c cVar) {
        bVar.getClass();
        iFeatureFlags.getClass();
        this.f75910a = bVar;
        this.b = iFeatureFlags;
        this.f75911c = cVar;
        in.swiggy.android.commonsui.utils.d dVar = in.swiggy.android.commonsui.utils.d.f32564d;
        this.f75912d = dVar;
        this.f75913e = dVar;
        this.f75914f = new HashMap();
    }

    @Override // in.swiggy.android.commonsui.utils.f
    public final void a(AssetType assetType, String str, in.swiggy.android.menupage.fragment.g gVar) {
        String str2;
        String string;
        String message;
        assetType.getClass();
        str.getClass();
        if (assetType == AssetType.LOTTIE && (gVar instanceof in.swiggy.android.commonsui.utils.c)) {
            try {
                kotlin.k kVar = Result.b;
                in.swiggy.android.commonsui.utils.f fVar = this.f75911c;
                if (fVar != null) {
                    fVar.a(assetType, str, gVar);
                }
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
        w.e("AssetStateListenerImpl", "AssetStateListener emit: " + assetType + ", " + str + ", " + gVar);
        int i2 = a.f75894a[assetType.ordinal()];
        boolean z = true;
        if (i2 == 1) {
            str2 = CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE;
        } else {
            if (i2 != 2) {
                androidx.work.impl.model.p.j();
                return;
            }
            str2 = "lottie";
        }
        boolean z2 = gVar instanceof in.swiggy.android.commonsui.utils.d;
        HashMap map = this.f75914f;
        if (z2) {
            map.put(str2.concat("_url"), str);
            map.put(str2.concat("_loading"), String.valueOf(System.currentTimeMillis()));
        } else if (!(gVar instanceof in.swiggy.android.commonsui.utils.e)) {
            if (gVar instanceof in.swiggy.android.commonsui.utils.c) {
                map.put(str2.concat("_url"), str);
                map.put(str2.concat("_failure"), String.valueOf(System.currentTimeMillis()));
                String strConcat = str2.concat("_failure_exception");
                Throwable th2 = ((in.swiggy.android.commonsui.utils.c) gVar).f32553d;
                if (th2 == null || (message = th2.getMessage()) == null || (string = StringsKt.u0(message).toString()) == null) {
                    string = "";
                }
                map.put(strConcat, string);
            } else if (!(gVar instanceof in.swiggy.android.commonsui.utils.b)) {
                androidx.work.impl.model.p.j();
                return;
            } else {
                map.put(str2.concat("_url"), str);
                map.put(str2.concat("_canceled"), String.valueOf(System.currentTimeMillis()));
            }
        }
        if (assetType == AssetType.IMAGE) {
            this.f75912d = gVar;
        } else if (assetType == AssetType.LOTTIE) {
            this.f75913e = gVar;
        }
        in.swiggy.android.menupage.fragment.g gVar2 = this.f75912d;
        boolean z3 = gVar2 instanceof in.swiggy.android.commonsui.utils.d;
        in.swiggy.android.menupage.fragment.g gVar3 = this.f75913e;
        boolean z4 = gVar3 instanceof in.swiggy.android.commonsui.utils.d;
        boolean z5 = ((gVar2 instanceof in.swiggy.android.commonsui.utils.e) && (gVar3 instanceof in.swiggy.android.commonsui.utils.e)) ? false : true;
        if ((gVar2 instanceof in.swiggy.android.commonsui.utils.b) && (gVar3 instanceof in.swiggy.android.commonsui.utils.e)) {
            z = false;
        }
        if (z3 || z4 || !z5 || !z) {
            return;
        }
        String value = this.b.getValue("enable_nav_lottie_metric");
        if (value == null) {
            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (com.facebook.appevents.j.O(value, false)) {
            this.f75910a.a("asset_loading_metric", map);
        }
        w.l("AssetStateListenerImpl", new AssetFailureException("attrs: " + map));
    }
}
