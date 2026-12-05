package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public class p0 extends in.swiggy.android.widget.commons.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.analytics.b f74255a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.d f74256c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74257d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74258e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.b f74259f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f74260g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f74261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f74262i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f74263j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f74264k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f74265l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f74266m;
    public final String n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;

    public p0(in.swiggy.android.tejas.im.analytics.b bVar, Map map, kotlin.jvm.functions.d dVar, in.swiggy.android.analytics.interfaces.a aVar, String str, in.swiggy.android.widget.instamart.item.kit.b bVar2, Function0 function0, int i2, int i3, String str2, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.mvvm.services.k kVar, String str3) {
        bVar.getClass();
        aVar.getClass();
        str.getClass();
        str2.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        this.f74255a = bVar;
        this.b = map;
        this.f74256c = dVar;
        this.f74257d = aVar;
        this.f74258e = str;
        this.f74259f = bVar2;
        this.f74260g = function0;
        this.f74261h = i2;
        this.f74262i = i3;
        this.f74263j = str2;
        this.f74264k = jVar;
        this.f74265l = iVar;
        this.f74266m = kVar;
        this.n = str3;
        final int i4 = 0;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.n0
            public final /* synthetic */ p0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                p0 p0Var = this.b;
                switch (i5) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(p0Var.f74265l, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 28);
                    case 1:
                        return Float.valueOf(p0Var.f74266m.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_100dp));
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = p0Var.f74264k;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        Lazy lazy = p0Var.p;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine, Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), false, false, 882);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.j.a(p0Var.f74264k, BusinessLine.Instamart, Integer.valueOf(p0Var.f74261h), Integer.valueOf(p0Var.f74262i), false, false, 1010);
                }
            }
        });
        final int i5 = 1;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.n0
            public final /* synthetic */ p0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                p0 p0Var = this.b;
                switch (i6) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(p0Var.f74265l, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 28);
                    case 1:
                        return Float.valueOf(p0Var.f74266m.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_100dp));
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = p0Var.f74264k;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        Lazy lazy = p0Var.p;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine, Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), false, false, 882);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.j.a(p0Var.f74264k, BusinessLine.Instamart, Integer.valueOf(p0Var.f74261h), Integer.valueOf(p0Var.f74262i), false, false, 1010);
                }
            }
        });
        final int i6 = 2;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.n0
            public final /* synthetic */ p0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                p0 p0Var = this.b;
                switch (i7) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(p0Var.f74265l, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 28);
                    case 1:
                        return Float.valueOf(p0Var.f74266m.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_100dp));
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = p0Var.f74264k;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        Lazy lazy = p0Var.p;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine, Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), false, false, 882);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.j.a(p0Var.f74264k, BusinessLine.Instamart, Integer.valueOf(p0Var.f74261h), Integer.valueOf(p0Var.f74262i), false, false, 1010);
                }
            }
        });
        final int i7 = 3;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.n0
            public final /* synthetic */ p0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                p0 p0Var = this.b;
                switch (i8) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(p0Var.f74265l, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 28);
                    case 1:
                        return Float.valueOf(p0Var.f74266m.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_100dp));
                    case 2:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = p0Var.f74264k;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        Lazy lazy = p0Var.p;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine, Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), false, false, 882);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.j.a(p0Var.f74264k, BusinessLine.Instamart, Integer.valueOf(p0Var.f74261h), Integer.valueOf(p0Var.f74262i), false, false, 1010);
                }
            }
        });
    }

    public final in.swiggy.android.widget.instamart.item.component.q F0() {
        String str;
        in.swiggy.android.tejas.commons.gradient.b bVarA;
        String strB;
        in.swiggy.android.tejas.im.analytics.b bVar = this.f74255a;
        List listD = bVar.c().d();
        in.swiggy.android.tejas.im.multicategory.models.a aVar = listD != null ? (in.swiggy.android.tejas.im.multicategory.models.a) CollectionsKt.firstOrNull(listD) : null;
        Lazy lazy = this.o;
        in.swiggy.android.dls.imageloading.e eVar = aVar != null ? new in.swiggy.android.dls.imageloading.e(String.valueOf(aVar.a()), (in.swiggy.android.dls.imageloading.h) this.q.getF87262a(), (in.swiggy.android.dls.imageloading.g) lazy.getF87262a()) : null;
        in.swiggy.android.tejas.im.multicategory.models.c cVarB = bVar.c().b();
        in.swiggy.android.dls.imageloading.e eVar2 = (cVarB == null || (strB = cVarB.b()) == null) ? null : new in.swiggy.android.dls.imageloading.e(strB, (in.swiggy.android.dls.imageloading.h) this.r.getF87262a(), (in.swiggy.android.dls.imageloading.g) lazy.getF87262a());
        String strH = bVar.c().h();
        MultiCategoryRecentlyBrowsedViewModel$asDataModel$1$1 multiCategoryRecentlyBrowsedViewModel$asDataModel$1$1 = new MultiCategoryRecentlyBrowsedViewModel$asDataModel$1$1(0, this, p0.class, "ctaHandler", "ctaHandler()V", 0);
        in.swiggy.android.tejas.im.multicategory.models.c cVarB2 = bVar.c().b();
        in.swiggy.android.widget.instamart.item.component.p pVarU = (cVarB2 == null || (bVarA = cVarB2.a()) == null) ? null : androidx.camera.core.impl.utils.p.U(bVarA);
        in.swiggy.android.tejas.commons.gradient.b bVarC = bVar.c().c();
        return new in.swiggy.android.widget.instamart.item.component.q(eVar, strH, multiCategoryRecentlyBrowsedViewModel$asDataModel$1$1, bVarC != null ? androidx.camera.core.impl.utils.p.U(bVarC) : null, pVarU, this.f74261h, this.f74262i, this.n, (eVar2 == null || (str = eVar2.f45173a) == null || str.length() <= 0) ? null : eVar2);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0069 A[PHI: r5
  0x0069: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v8 java.lang.String) binds: [B:18:0x006f, B:14:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    public final LinkedHashMap I0(EventType eventType) {
        String impressionObjectName;
        in.swiggy.android.tejas.im.analytics.b bVar = this.f74255a;
        AnalyticsData analyticsDataB = bVar.b();
        if (analyticsDataB == null) {
            analyticsDataB = new AnalyticsData(this.f74258e, null, null, "impression-notifyme-sale-banner", "click-notifyme-sale-banner", null, null, androidx.compose.ui.unit.a.q("widgetId", this.f74263j), 102, null);
        }
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
        Map<String, String> extraData = analyticsDataB.getExtraData();
        if (extraData != null) {
            linkedHashMapT.putAll(extraData);
        }
        BusinessLine businessLine = BusinessLine.Instamart;
        in.swiggy.android.widget.instamart.item.kit.b bVar2 = this.f74259f;
        int i2 = bVar2.f74366c;
        int i3 = bVar2.f74365a;
        int i4 = bVar2.b;
        GridItemOrdering gridItemOrdering = bVar2.f74368e;
        businessLine.getClass();
        gridItemOrdering.getClass();
        in.swiggy.android.dovoucher.di.a.C(linkedHashMapT, this.b, businessLine, i2, i3, i4, gridItemOrdering, this.f74260g);
        int[] iArr = o0.f74252a;
        int i5 = iArr[eventType.ordinal()];
        String objName = "-";
        if (i5 == 1) {
            impressionObjectName = analyticsDataB.getImpressionObjectName();
            if (impressionObjectName != null) {
                objName = impressionObjectName;
            }
        } else if (i5 != 2) {
            objName = eventType.getObjName();
        } else {
            impressionObjectName = analyticsDataB.getClickObjectName();
            if (impressionObjectName != null) {
                objName = impressionObjectName;
            }
        }
        String strValueOf = linkedHashMapT.containsKey("vposw") ? (String) linkedHashMapT.get("vposw") : String.valueOf(bVar2.f74366c);
        String value = analyticsDataB.getValue();
        if (value == null || value.length() == 0) {
            value = bVar.c().h();
        }
        in.swiggy.android.analytics.gtm.c cVarI = this.f74257d.i(this.f74258e, objName, value, strValueOf, analyticsDataB.getContext(), linkedHashMapT);
        int i6 = iArr[eventType.ordinal()];
        in.swiggy.android.analytics.interfaces.a aVar = this.f74257d;
        if (i6 == 1) {
            aVar.a(cVarI);
            return linkedHashMapT;
        }
        aVar.d(cVarI);
        return linkedHashMapT;
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        I0(EventType.IMPRESSION);
    }
}
