package in.swiggy.android.widget.instamart.item.grid.viewModel;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class v0 extends in.swiggy.android.widget.commons.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.analytics.b f74329a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.d f74330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BusinessLine f74333f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.b f74334g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f74335h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f74336i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f74337j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f74338k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f74339l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f74340m;
    public final in.swiggy.android.mvvm.services.k n;
    public final kotlin.jvm.functions.c o;
    public final String p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    public v0(in.swiggy.android.tejas.im.analytics.b bVar, Map map, kotlin.jvm.functions.d dVar, in.swiggy.android.analytics.interfaces.a aVar, String str, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar2, Function0 function0, int i2, int i3, String str2, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.mvvm.services.k kVar, kotlin.jvm.functions.c cVar, String str3) {
        bVar.getClass();
        aVar.getClass();
        str.getClass();
        businessLine.getClass();
        str2.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        this.f74329a = bVar;
        this.b = map;
        this.f74330c = dVar;
        this.f74331d = aVar;
        this.f74332e = str;
        this.f74333f = businessLine;
        this.f74334g = bVar2;
        this.f74335h = function0;
        this.f74336i = i2;
        this.f74337j = i3;
        this.f74338k = str2;
        this.f74339l = jVar;
        this.f74340m = iVar;
        this.n = kVar;
        this.o = cVar;
        this.p = str3;
        final int i4 = 0;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.t0
            public final /* synthetic */ v0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                v0 v0Var = this.b;
                switch (i5) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(v0Var.f74340m, in.swiggy.android.widget_instamart_item.d.im_ck_ygti_placeholder, false, null, false, 28);
                    case 1:
                        return Float.valueOf(v0Var.n.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_52dp));
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = v0Var.f74339l;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        Lazy lazy = v0Var.r;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine2, Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), false, false, 1010);
                }
            }
        });
        final int i5 = 1;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.t0
            public final /* synthetic */ v0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                v0 v0Var = this.b;
                switch (i6) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(v0Var.f74340m, in.swiggy.android.widget_instamart_item.d.im_ck_ygti_placeholder, false, null, false, 28);
                    case 1:
                        return Float.valueOf(v0Var.n.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_52dp));
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = v0Var.f74339l;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        Lazy lazy = v0Var.r;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine2, Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), false, false, 1010);
                }
            }
        });
        final int i6 = 2;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.t0
            public final /* synthetic */ v0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                v0 v0Var = this.b;
                switch (i7) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(v0Var.f74340m, in.swiggy.android.widget_instamart_item.d.im_ck_ygti_placeholder, false, null, false, 28);
                    case 1:
                        return Float.valueOf(v0Var.n.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_52dp));
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = v0Var.f74339l;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        Lazy lazy = v0Var.r;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine2, Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), false, false, 1010);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.ArrayList] */
    public final in.swiggy.android.widget.instamart.item.component.r F0() {
        ?? arrayList;
        String strB;
        in.swiggy.android.tejas.commons.gradient.b bVarA;
        List listW0;
        in.swiggy.android.tejas.im.analytics.b bVar = this.f74329a;
        List listD = bVar.c().d();
        if (listD == null || (listW0 = CollectionsKt.w0(listD, 4)) == null) {
            arrayList = EmptyList.f87280a;
        } else {
            List<in.swiggy.android.tejas.im.multicategory.models.a> list = listW0;
            arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (in.swiggy.android.tejas.im.multicategory.models.a aVar : list) {
                in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(String.valueOf(aVar.a()), (in.swiggy.android.dls.imageloading.h) this.s.getF87262a(), (in.swiggy.android.dls.imageloading.g) this.q.getF87262a());
                arrayList.add(new in.swiggy.android.widget.instamart.item.component.shoppingList.e(aVar.e(), eVar, eVar));
            }
        }
        ?? r17 = arrayList;
        in.swiggy.android.tejas.im.multicategory.models.c cVarB = bVar.c().b();
        if (cVarB == null || (strB = cVarB.b()) == null) {
            strB = "";
        }
        in.swiggy.android.dls.imageloading.e eVar2 = new in.swiggy.android.dls.imageloading.e(strB, in.swiggy.android.commonsui.utils.dls.j.a(this.f74339l, this.f74333f, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.c(this.f74340m, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24));
        String strH = bVar.c().h();
        String strG = bVar.c().g();
        MultiCategoryYGTIViewModel$asDataModel$1$1 multiCategoryYGTIViewModel$asDataModel$1$1 = new MultiCategoryYGTIViewModel$asDataModel$1$1(0, this, v0.class, "ctaHandler", "ctaHandler()V", 0);
        in.swiggy.android.tejas.commons.gradient.b bVarC = bVar.c().c();
        in.swiggy.android.widget.instamart.item.component.p pVarU = null;
        in.swiggy.android.widget.instamart.item.component.p pVarU2 = bVarC != null ? androidx.camera.core.impl.utils.p.U(bVarC) : null;
        in.swiggy.android.tejas.im.multicategory.models.c cVarB2 = bVar.c().b();
        if (cVarB2 != null && (bVarA = cVarB2.a()) != null) {
            pVarU = androidx.camera.core.impl.utils.p.U(bVarA);
        }
        return new in.swiggy.android.widget.instamart.item.component.r(this.f74336i, this.f74337j, eVar2, pVarU2, pVarU, strH, strG, this.p, r17, multiCategoryYGTIViewModel$asDataModel$1$1);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0069 A[PHI: r5
  0x0069: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v8 java.lang.String) binds: [B:18:0x006f, B:14:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    public final LinkedHashMap I0(EventType eventType) {
        String impressionObjectName;
        in.swiggy.android.tejas.im.analytics.b bVar = this.f74329a;
        AnalyticsData analyticsDataB = bVar.b();
        if (analyticsDataB == null) {
            analyticsDataB = new AnalyticsData(this.f74332e, null, null, "impression-notifyme-sale-banner", "click-notifyme-sale-banner", null, null, androidx.compose.ui.unit.a.q("widgetId", this.f74338k), 102, null);
        }
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
        Map<String, String> extraData = analyticsDataB.getExtraData();
        if (extraData != null) {
            linkedHashMapT.putAll(extraData);
        }
        BusinessLine businessLine = BusinessLine.Instamart;
        in.swiggy.android.widget.instamart.item.kit.b bVar2 = this.f74334g;
        int i2 = bVar2.f74366c;
        int i3 = bVar2.f74365a;
        int i4 = bVar2.b;
        GridItemOrdering gridItemOrdering = bVar2.f74368e;
        businessLine.getClass();
        gridItemOrdering.getClass();
        in.swiggy.android.dovoucher.di.a.C(linkedHashMapT, this.b, businessLine, i2, i3, i4, gridItemOrdering, this.f74335h);
        int[] iArr = u0.f74326a;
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
        in.swiggy.android.analytics.gtm.c cVarI = this.f74331d.i(this.f74332e, objName, value, strValueOf, analyticsDataB.getContext(), linkedHashMapT);
        int i6 = iArr[eventType.ordinal()];
        in.swiggy.android.analytics.interfaces.a aVar = this.f74331d;
        if (i6 == 1) {
            aVar.a(cVarI);
        } else {
            aVar.d(cVarI);
        }
        String strH = bVar.c().h();
        if (strH == null) {
            strH = "";
        }
        linkedHashMapT.put("l1NodeVal", strH);
        return linkedHashMapT;
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        I0(EventType.IMPRESSION);
    }
}
