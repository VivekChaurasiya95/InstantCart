package in.swiggy.android.instamart_widgets.instamartfeedback;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.span.e;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.feedback.data.IMFeedbackEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.searchresultskit.interfaces.c, in.swiggy.android.listingkit.interfaces.a {
    public final ObservableField A;
    public final ObservableField B;
    public final ObservableField C;
    public final ObservableField D;
    public final a E;
    public String F;
    public String G;
    public final String H;
    public final a I;
    public String J;
    public final a K;
    public final a L;
    public final Lazy M;
    public in.swiggy.android.commonsui.utils.dls.a N;
    public in.swiggy.android.commonsui.utils.dls.a O;
    public in.swiggy.android.commonsui.utils.dls.a P;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IMFeedbackEntity f54675d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f54676e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f54677f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public k f54678g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f54679h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.instamart.repository.k f54680i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f54681j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.listingkit.interfaces.k f54682k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f54683l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f54684m;
    public final ObservableField n;
    public final ObservableField o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableField r;
    public final ObservableField s;
    public final ObservableField t;
    public final ObservableField u;
    public final ObservableField v;
    public final ObservableBoolean w;
    public final ObservableInt x;
    public final ObservableBoolean y;
    public final a z;

    /* JADX WARN: Type inference failed for: r2v16, types: [in.swiggy.android.instamart_widgets.instamartfeedback.a] */
    /* JADX WARN: Type inference failed for: r2v21, types: [in.swiggy.android.instamart_widgets.instamartfeedback.a] */
    /* JADX WARN: Type inference failed for: r2v22, types: [in.swiggy.android.instamart_widgets.instamartfeedback.a] */
    /* JADX WARN: Type inference failed for: r2v23, types: [in.swiggy.android.instamart_widgets.instamartfeedback.a] */
    /* JADX WARN: Type inference failed for: r2v24, types: [in.swiggy.android.instamart_widgets.instamartfeedback.a] */
    public b(IMFeedbackEntity iMFeedbackEntity, Function0 function0, HashMap map) {
        iMFeedbackEntity.getClass();
        this.f54675d = iMFeedbackEntity;
        this.f54676e = function0;
        this.f54677f = map;
        final int i2 = 0;
        this.f54683l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.instamartfeedback.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                b bVar = this.b;
                switch (i3) {
                    case 0:
                        String str = bVar.G;
                        String str2 = str == null ? "" : str;
                        in.swiggy.android.instamart.repository.k kVar = bVar.f54680i;
                        if (kVar != null) {
                            return new AnalyticsData("store-menu-search-instamart", str2, null, "impression-null-search-widget", "click-null-search-widget", null, null, p0.g(new Pair("storeId", String.valueOf(kVar.f(StoreType.PRIMARY))), new Pair("bl", "IM")), 100, null);
                        }
                        Intrinsics.l("storeIdRepository");
                        throw null;
                    case 1:
                        bVar.A.f(Boolean.TRUE);
                        bVar.w.f(true);
                        bVar.y.f(true);
                        return Unit.f87273a;
                    case 2:
                        bVar.w.f(true);
                        bVar.y.f(true);
                        return Unit.f87273a;
                    case 3:
                        in.swiggy.android.listingkit.interfaces.k kVar2 = bVar.f54682k;
                        if (kVar2 != null) {
                            in.swiggy.android.listingkit.interfaces.k.v(kVar2, "static", "back", null, 4);
                            return Unit.f87273a;
                        }
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    case 4:
                        bVar.D.f("");
                        bVar.w.f(false);
                        bVar.y.f(false);
                        bVar.A.f(Boolean.FALSE);
                        bVar.J = "Cancel";
                        bVar.onClick();
                        return Unit.f87273a;
                    default:
                        bVar.C.f(Boolean.FALSE);
                        bVar.J = "Submit";
                        bVar.onClick();
                        return Unit.f87273a;
                }
            }
        });
        this.f54684m = new ObservableField(new e(""));
        this.n = new ObservableField("");
        this.o = new ObservableField("");
        this.p = new ObservableField("");
        this.q = new ObservableField("");
        this.r = new ObservableField("");
        this.s = new ObservableField("");
        this.t = new ObservableField("");
        this.u = new ObservableField("");
        this.v = new ObservableField("");
        this.w = new ObservableBoolean();
        this.x = new ObservableInt(200);
        this.y = new ObservableBoolean(false);
        final int i3 = 1;
        this.z = new Function0(this) { // from class: in.swiggy.android.instamart_widgets.instamartfeedback.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        String str = bVar.G;
                        String str2 = str == null ? "" : str;
                        in.swiggy.android.instamart.repository.k kVar = bVar.f54680i;
                        if (kVar != null) {
                            return new AnalyticsData("store-menu-search-instamart", str2, null, "impression-null-search-widget", "click-null-search-widget", null, null, p0.g(new Pair("storeId", String.valueOf(kVar.f(StoreType.PRIMARY))), new Pair("bl", "IM")), 100, null);
                        }
                        Intrinsics.l("storeIdRepository");
                        throw null;
                    case 1:
                        bVar.A.f(Boolean.TRUE);
                        bVar.w.f(true);
                        bVar.y.f(true);
                        return Unit.f87273a;
                    case 2:
                        bVar.w.f(true);
                        bVar.y.f(true);
                        return Unit.f87273a;
                    case 3:
                        in.swiggy.android.listingkit.interfaces.k kVar2 = bVar.f54682k;
                        if (kVar2 != null) {
                            in.swiggy.android.listingkit.interfaces.k.v(kVar2, "static", "back", null, 4);
                            return Unit.f87273a;
                        }
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    case 4:
                        bVar.D.f("");
                        bVar.w.f(false);
                        bVar.y.f(false);
                        bVar.A.f(Boolean.FALSE);
                        bVar.J = "Cancel";
                        bVar.onClick();
                        return Unit.f87273a;
                    default:
                        bVar.C.f(Boolean.FALSE);
                        bVar.J = "Submit";
                        bVar.onClick();
                        return Unit.f87273a;
                }
            }
        };
        Boolean bool = Boolean.FALSE;
        this.A = new ObservableField(bool);
        this.B = new ObservableField(bool);
        this.C = new ObservableField(Boolean.TRUE);
        this.D = new ObservableField("");
        final int i4 = 2;
        this.E = new Function0(this) { // from class: in.swiggy.android.instamart_widgets.instamartfeedback.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                b bVar = this.b;
                switch (i5) {
                    case 0:
                        String str = bVar.G;
                        String str2 = str == null ? "" : str;
                        in.swiggy.android.instamart.repository.k kVar = bVar.f54680i;
                        if (kVar != null) {
                            return new AnalyticsData("store-menu-search-instamart", str2, null, "impression-null-search-widget", "click-null-search-widget", null, null, p0.g(new Pair("storeId", String.valueOf(kVar.f(StoreType.PRIMARY))), new Pair("bl", "IM")), 100, null);
                        }
                        Intrinsics.l("storeIdRepository");
                        throw null;
                    case 1:
                        bVar.A.f(Boolean.TRUE);
                        bVar.w.f(true);
                        bVar.y.f(true);
                        return Unit.f87273a;
                    case 2:
                        bVar.w.f(true);
                        bVar.y.f(true);
                        return Unit.f87273a;
                    case 3:
                        in.swiggy.android.listingkit.interfaces.k kVar2 = bVar.f54682k;
                        if (kVar2 != null) {
                            in.swiggy.android.listingkit.interfaces.k.v(kVar2, "static", "back", null, 4);
                            return Unit.f87273a;
                        }
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    case 4:
                        bVar.D.f("");
                        bVar.w.f(false);
                        bVar.y.f(false);
                        bVar.A.f(Boolean.FALSE);
                        bVar.J = "Cancel";
                        bVar.onClick();
                        return Unit.f87273a;
                    default:
                        bVar.C.f(Boolean.FALSE);
                        bVar.J = "Submit";
                        bVar.onClick();
                        return Unit.f87273a;
                }
            }
        };
        this.F = "";
        this.G = "";
        this.H = "";
        final int i5 = 3;
        this.I = new Function0(this) { // from class: in.swiggy.android.instamart_widgets.instamartfeedback.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                b bVar = this.b;
                switch (i6) {
                    case 0:
                        String str = bVar.G;
                        String str2 = str == null ? "" : str;
                        in.swiggy.android.instamart.repository.k kVar = bVar.f54680i;
                        if (kVar != null) {
                            return new AnalyticsData("store-menu-search-instamart", str2, null, "impression-null-search-widget", "click-null-search-widget", null, null, p0.g(new Pair("storeId", String.valueOf(kVar.f(StoreType.PRIMARY))), new Pair("bl", "IM")), 100, null);
                        }
                        Intrinsics.l("storeIdRepository");
                        throw null;
                    case 1:
                        bVar.A.f(Boolean.TRUE);
                        bVar.w.f(true);
                        bVar.y.f(true);
                        return Unit.f87273a;
                    case 2:
                        bVar.w.f(true);
                        bVar.y.f(true);
                        return Unit.f87273a;
                    case 3:
                        in.swiggy.android.listingkit.interfaces.k kVar2 = bVar.f54682k;
                        if (kVar2 != null) {
                            in.swiggy.android.listingkit.interfaces.k.v(kVar2, "static", "back", null, 4);
                            return Unit.f87273a;
                        }
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    case 4:
                        bVar.D.f("");
                        bVar.w.f(false);
                        bVar.y.f(false);
                        bVar.A.f(Boolean.FALSE);
                        bVar.J = "Cancel";
                        bVar.onClick();
                        return Unit.f87273a;
                    default:
                        bVar.C.f(Boolean.FALSE);
                        bVar.J = "Submit";
                        bVar.onClick();
                        return Unit.f87273a;
                }
            }
        };
        final int i6 = 4;
        this.K = new Function0(this) { // from class: in.swiggy.android.instamart_widgets.instamartfeedback.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                b bVar = this.b;
                switch (i7) {
                    case 0:
                        String str = bVar.G;
                        String str2 = str == null ? "" : str;
                        in.swiggy.android.instamart.repository.k kVar = bVar.f54680i;
                        if (kVar != null) {
                            return new AnalyticsData("store-menu-search-instamart", str2, null, "impression-null-search-widget", "click-null-search-widget", null, null, p0.g(new Pair("storeId", String.valueOf(kVar.f(StoreType.PRIMARY))), new Pair("bl", "IM")), 100, null);
                        }
                        Intrinsics.l("storeIdRepository");
                        throw null;
                    case 1:
                        bVar.A.f(Boolean.TRUE);
                        bVar.w.f(true);
                        bVar.y.f(true);
                        return Unit.f87273a;
                    case 2:
                        bVar.w.f(true);
                        bVar.y.f(true);
                        return Unit.f87273a;
                    case 3:
                        in.swiggy.android.listingkit.interfaces.k kVar2 = bVar.f54682k;
                        if (kVar2 != null) {
                            in.swiggy.android.listingkit.interfaces.k.v(kVar2, "static", "back", null, 4);
                            return Unit.f87273a;
                        }
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    case 4:
                        bVar.D.f("");
                        bVar.w.f(false);
                        bVar.y.f(false);
                        bVar.A.f(Boolean.FALSE);
                        bVar.J = "Cancel";
                        bVar.onClick();
                        return Unit.f87273a;
                    default:
                        bVar.C.f(Boolean.FALSE);
                        bVar.J = "Submit";
                        bVar.onClick();
                        return Unit.f87273a;
                }
            }
        };
        final int i7 = 5;
        this.L = new Function0(this) { // from class: in.swiggy.android.instamart_widgets.instamartfeedback.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                b bVar = this.b;
                switch (i8) {
                    case 0:
                        String str = bVar.G;
                        String str2 = str == null ? "" : str;
                        in.swiggy.android.instamart.repository.k kVar = bVar.f54680i;
                        if (kVar != null) {
                            return new AnalyticsData("store-menu-search-instamart", str2, null, "impression-null-search-widget", "click-null-search-widget", null, null, p0.g(new Pair("storeId", String.valueOf(kVar.f(StoreType.PRIMARY))), new Pair("bl", "IM")), 100, null);
                        }
                        Intrinsics.l("storeIdRepository");
                        throw null;
                    case 1:
                        bVar.A.f(Boolean.TRUE);
                        bVar.w.f(true);
                        bVar.y.f(true);
                        return Unit.f87273a;
                    case 2:
                        bVar.w.f(true);
                        bVar.y.f(true);
                        return Unit.f87273a;
                    case 3:
                        in.swiggy.android.listingkit.interfaces.k kVar2 = bVar.f54682k;
                        if (kVar2 != null) {
                            in.swiggy.android.listingkit.interfaces.k.v(kVar2, "static", "back", null, 4);
                            return Unit.f87273a;
                        }
                        Intrinsics.l("clickActionDelegate");
                        throw null;
                    case 4:
                        bVar.D.f("");
                        bVar.w.f(false);
                        bVar.y.f(false);
                        bVar.A.f(Boolean.FALSE);
                        bVar.J = "Cancel";
                        bVar.onClick();
                        return Unit.f87273a;
                    default:
                        bVar.C.f(Boolean.FALSE);
                        bVar.J = "Submit";
                        bVar.onClick();
                        return Unit.f87273a;
                }
            }
        };
        this.M = LazyKt.lazy(new in.swiggy.android.instamart_base.product.a(22));
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final void C(String str) {
        this.F = str;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        Map map;
        cVar.getClass();
        if (Intrinsics.e(cVar.f30021g, "click-null-search-widget") && (map = cVar.o) != null) {
            String str = this.J;
            if (str == null) {
                str = "";
            }
            map.put("cta", str);
            String str2 = (String) this.D.b;
            map.put("suggestedItem", str2 != null ? str2 : "");
            HashMap map2 = this.f54677f;
            if (map2 != null) {
                map.putAll(map2);
            }
            Function0 function0 = this.f54676e;
            ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
            if (arrayList != null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList));
            }
        }
        return cVar;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String H1() {
        return this.H;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String L0() {
        return null;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String Q() {
        return this.G;
    }

    public final k R3() {
        k kVar = this.f54678g;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final String i2() {
        return this.F;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.f54681j;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return (AnalyticsData) this.f54683l.getF87262a();
    }

    @Override // in.swiggy.android.searchresultskit.interfaces.c
    public final void o1(String str) {
        this.G = str;
    }
}
