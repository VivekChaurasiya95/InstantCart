package in.swiggy.android.mxn.grid.viewmodels;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.android.gms.ads.nativead.NativeAd;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.widget.commons.d implements in.swiggy.swiggy.mxn_kit.interfaces.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f59493a;
    public final GridImageItem b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f59494c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f59495d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59496e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f59497f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f59498g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f59499h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59500i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f59501j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f59502k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f59503l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function0 f59504m;
    public final IFeatureFlags n;
    public final ObservableBoolean o;
    public final ObservableBoolean p;
    public final ObservableField q;
    public final ObservableField r;
    public dagger.a s;
    public final androidx.concurrent.futures.q t;
    public final String u;

    public a(in.swiggy.android.mvvm.e eVar, GridImageItem gridImageItem, String str, String str2, int i2, int i3, int i4, int i5, int i6, int i7, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, kotlin.jvm.functions.d dVar, String str3, String str4, String str5, BusinessLine businessLine, Map map, GridItemOrdering gridItemOrdering, Function0 function0, IFeatureFlags iFeatureFlags, ThemeInfo themeInfo) {
        eVar.getClass();
        str2.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        dVar.getClass();
        str3.getClass();
        str4.getClass();
        businessLine.getClass();
        iFeatureFlags.getClass();
        this.f59493a = eVar;
        this.b = gridImageItem;
        this.f59494c = str;
        this.f59495d = str2;
        this.f59496e = i2;
        this.f59497f = i3;
        this.f59498g = i4;
        this.f59499h = i5;
        this.f59500i = aVar;
        this.f59501j = str3;
        this.f59502k = str4;
        this.f59503l = str5;
        this.f59504m = function0;
        this.n = iFeatureFlags;
        this.o = new ObservableBoolean(true);
        this.p = new ObservableBoolean(false);
        ObservableField observableField = new ObservableField();
        this.q = observableField;
        this.r = new ObservableField();
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        androidx.concurrent.futures.q qVarA = kotlinx.coroutines.n.a(kotlinx.coroutines.internal.m.f88127a.plus(kotlinx.coroutines.n.b()));
        this.t = qVarA;
        this.u = "AdPlaceholderWrapperVie";
        k kVar2 = new k(gridImageItem, str2, i2, i3, i4, i5, i6, i7, cVar, kVar, 0, aVar, dVar, str3, coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(gridImageItem.getEntityType(), gridImageItem.getFrequencyCappingEnabled(), gridImageItem.getId(), str3, str2)), businessLine, null, false, false, str4, str5, map, gridItemOrdering, null, null, null, function0, iFeatureFlags, themeInfo, null, null, null, null, -477691904, 1);
        eVar.d(kVar2);
        observableField.f(kVar2);
        kotlinx.coroutines.n.w(qVarA, null, null, new AdPlaceholderWrapperViewModel$startAdLoading$1(this, null), 3);
        kotlinx.coroutines.n.w(qVarA, null, null, new AdPlaceholderWrapperViewModel$startListeningForAdClicks$1(this, null), 3);
    }

    public final ObservableField F0() {
        return this.r;
    }

    public final ObservableField I0() {
        return this.q;
    }

    public final ObservableBoolean K0() {
        return this.p;
    }

    public final void M0(NativeAd nativeAd) {
        in.swiggy.android.commons.utils.w.e(this.u, "handleAdLoaded: for position " + this.f59497f);
        ObservableField observableField = this.r;
        Object obj = observableField.b;
        if (obj != null) {
            ObservableField observableField2 = ((d) obj).u;
            if (observableField2 != null) {
                observableField2.f(new in.swiggy.dls.componentkit.ads.ui.a(nativeAd));
            }
        } else {
            GridImageItem gridImageItem = this.b;
            d dVar = new d(this.f59498g, this.f59499h, this.f59500i, gridImageItem, coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(gridImageItem.getEntityType(), gridImageItem.getFrequencyCappingEnabled(), gridImageItem.getId(), this.f59501j, this.f59495d)), this.f59495d, this.f59501j, this.f59497f, this.f59502k, this.f59496e, this.f59503l);
            dVar.u.f(new in.swiggy.dls.componentkit.ads.ui.a(nativeAd));
            w1 w1Var = (w1) this.f59493a.f57536a;
            dVar.v = (in.swiggy.android.mxn_common.helpers.d) w1Var.W7.get();
            dVar.w = (in.swiggy.android.cappingsdk.b) w1Var.U7.get();
            observableField.f(dVar);
        }
        this.o.f(false);
        this.p.f(true);
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        dagger.a aVar = this.s;
        if (aVar == null) {
            Intrinsics.l("googleAdsManager");
            throw null;
        }
        in.swiggy.android.mxn.ads.c cVar = (in.swiggy.android.mxn.ads.c) aVar.get();
        cVar.getClass();
        String str = this.f59494c;
        str.getClass();
        WeakReference weakReference = (WeakReference) cVar.f58269f.get(str);
        NativeAd nativeAd = weakReference != null ? (NativeAd) weakReference.get() : null;
        if (nativeAd != null) {
            M0(nativeAd);
        } else {
            this.o.f(true);
            this.p.f(false);
        }
    }

    @Override // in.swiggy.swiggy.mxn_kit.interfaces.b
    public final void onDestroy() {
        in.swiggy.dls.componentkit.ads.ui.a aVar;
        NativeAd nativeAd;
        in.swiggy.android.commons.utils.w.e(this.u, "onDestroy: ..... pos " + this.f59497f);
        d dVar = (d) this.r.b;
        if (dVar != null && (aVar = (in.swiggy.dls.componentkit.ads.ui.a) dVar.u.b) != null && (nativeAd = aVar.f79980a) != null) {
            nativeAd.destroy();
        }
        kotlinx.coroutines.n.h(this.t, null);
    }
}
