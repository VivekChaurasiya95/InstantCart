package in.swiggy.android.widget.instamart.item.grid.viewModel;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public class y0 extends in.swiggy.android.widget.commons.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.analytics.b f74346a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.d f74347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74348d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74349e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BusinessLine f74350f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.b f74351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f74352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f74353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f74354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f74355k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f74356l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f74357m;
    public final String n;
    public final Lazy o;
    public final Lazy p;

    public y0(in.swiggy.android.tejas.im.analytics.b bVar, Map map, kotlin.jvm.functions.d dVar, in.swiggy.android.analytics.interfaces.a aVar, String str, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar2, Function0 function0, int i2, int i3, String str2, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.mvvm.services.k kVar, String str3) {
        bVar.getClass();
        aVar.getClass();
        str.getClass();
        businessLine.getClass();
        str2.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        this.f74346a = bVar;
        this.b = map;
        this.f74347c = dVar;
        this.f74348d = aVar;
        this.f74349e = str;
        this.f74350f = businessLine;
        this.f74351g = bVar2;
        this.f74352h = function0;
        this.f74353i = i2;
        this.f74354j = i3;
        this.f74355k = str2;
        this.f74356l = jVar;
        this.f74357m = iVar;
        this.n = str3;
        final int i4 = 0;
        this.o = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.w0
            public final /* synthetic */ y0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                y0 y0Var = this.b;
                switch (i5) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(y0Var.f74357m, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 28);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.j.a(y0Var.f74356l, BusinessLine.Instamart, null, null, false, false, 1022);
                }
            }
        });
        final int i5 = 1;
        this.p = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.w0
            public final /* synthetic */ y0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                y0 y0Var = this.b;
                switch (i6) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(y0Var.f74357m, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 28);
                    default:
                        return in.swiggy.android.commonsui.utils.dls.j.a(y0Var.f74356l, BusinessLine.Instamart, null, null, false, false, 1022);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.util.ArrayList] */
    public in.swiggy.android.widget.instamart.item.component.shoppingList.h F0() {
        ?? arrayList;
        in.swiggy.android.tejas.commons.gradient.b bVarA;
        List listW0;
        in.swiggy.android.tejas.im.analytics.b bVar = this.f74346a;
        List listD = bVar.c().d();
        if (listD == null || (listW0 = CollectionsKt.w0(listD, 3)) == null) {
            arrayList = EmptyList.f87280a;
        } else {
            List<in.swiggy.android.tejas.im.multicategory.models.a> list = listW0;
            arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (in.swiggy.android.tejas.im.multicategory.models.a aVar : list) {
                String strValueOf = String.valueOf(aVar.a());
                Lazy lazy = this.p;
                in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) lazy.getF87262a();
                Lazy lazy2 = this.o;
                arrayList.add(new in.swiggy.android.widget.instamart.item.component.shoppingList.e(aVar.e(), new in.swiggy.android.dls.imageloading.e(strValueOf, hVar, (in.swiggy.android.dls.imageloading.g) lazy2.getF87262a()), new in.swiggy.android.dls.imageloading.e(String.valueOf(aVar.d()), (in.swiggy.android.dls.imageloading.h) lazy.getF87262a(), (in.swiggy.android.dls.imageloading.g) lazy2.getF87262a())));
            }
        }
        ?? r17 = arrayList;
        String strE = bVar.c().e();
        if (strE == null) {
            strE = "";
        }
        in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(strE, in.swiggy.android.commonsui.utils.dls.j.a(this.f74356l, this.f74350f, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.c(this.f74357m, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24));
        String strH = bVar.c().h();
        String strG = bVar.c().g();
        MultiCategoryYmalViewModel$asDataModel$1$1 multiCategoryYmalViewModel$asDataModel$1$1 = new MultiCategoryYmalViewModel$asDataModel$1$1(0, this, y0.class, "ctaHandler", "ctaHandler()V", 0);
        in.swiggy.android.tejas.im.multicategory.models.c cVarB = bVar.c().b();
        in.swiggy.android.widget.instamart.item.component.p pVarU = (cVarB == null || (bVarA = cVarB.a()) == null) ? null : androidx.camera.core.impl.utils.p.U(bVarA);
        in.swiggy.android.tejas.commons.gradient.b bVarC = bVar.c().c();
        return new in.swiggy.android.widget.instamart.item.component.shoppingList.h(this.f74353i, this.f74354j, eVar, pVarU, bVarC != null ? androidx.camera.core.impl.utils.p.U(bVarC) : null, strH, strG, this.n, r17, multiCategoryYmalViewModel$asDataModel$1$1);
    }

    public final void I0() {
        LinkedHashMap linkedHashMapK0 = K0(EventType.CLICK);
        BusinessLine businessLine = BusinessLine.Instamart;
        Function0 function0 = this.f74352h;
        ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
        businessLine.getClass();
        HashMap map = new HashMap();
        map.putAll(linkedHashMapK0);
        String str = this.f74349e;
        if (str != null) {
            map.put("screenName", str);
        }
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        in.swiggy.android.dagger.n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
        map.remove("storeId");
        arrayList2.add(map);
        CTA ctaA = this.f74346a.a();
        if (ctaA != null) {
            this.f74347c.invoke(ctaA.getType(), ctaA.getLink(), null, arrayList2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0069 A[PHI: r5
  0x0069: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v8 java.lang.String) binds: [B:18:0x006f, B:14:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    public final LinkedHashMap K0(EventType eventType) {
        String impressionObjectName;
        in.swiggy.android.tejas.im.analytics.b bVar = this.f74346a;
        AnalyticsData analyticsDataB = bVar.b();
        if (analyticsDataB == null) {
            analyticsDataB = new AnalyticsData(this.f74349e, null, null, "impression-notifyme-sale-banner", "click-notifyme-sale-banner", null, null, androidx.compose.ui.unit.a.q("widgetId", this.f74355k), 102, null);
        }
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
        Map<String, String> extraData = analyticsDataB.getExtraData();
        if (extraData != null) {
            linkedHashMapT.putAll(extraData);
        }
        BusinessLine businessLine = BusinessLine.Instamart;
        in.swiggy.android.widget.instamart.item.kit.b bVar2 = this.f74351g;
        int i2 = bVar2.f74366c;
        int i3 = bVar2.f74365a;
        int i4 = bVar2.b;
        GridItemOrdering gridItemOrdering = bVar2.f74368e;
        businessLine.getClass();
        gridItemOrdering.getClass();
        in.swiggy.android.dovoucher.di.a.C(linkedHashMapT, this.b, businessLine, i2, i3, i4, gridItemOrdering, this.f74352h);
        int[] iArr = x0.f74344a;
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
        in.swiggy.android.analytics.gtm.c cVarI = this.f74348d.i(this.f74349e, objName, value, strValueOf, analyticsDataB.getContext(), linkedHashMapT);
        int i6 = iArr[eventType.ordinal()];
        in.swiggy.android.analytics.interfaces.a aVar = this.f74348d;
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
        K0(EventType.IMPRESSION);
    }
}
