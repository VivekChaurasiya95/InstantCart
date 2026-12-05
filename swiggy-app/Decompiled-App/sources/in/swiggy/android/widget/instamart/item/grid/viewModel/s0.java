package in.swiggy.android.widget.instamart.item.grid.viewModel;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class s0 extends in.swiggy.android.widget.commons.d {
    public static final List t = kotlin.collections.a0.j("#3B0050FF", "#3BF332F9", "#3BFF5200");
    public static final List u = kotlin.collections.a0.j("#E6F63BBB", "#E67442FC");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.analytics.b f74311a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.d f74312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74313d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74314e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BusinessLine f74315f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.b f74316g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f74317h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f74318i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f74319j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f74320k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f74321l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f74322m;
    public final in.swiggy.android.mvvm.services.k n;
    public final String o;
    public final boolean p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    public s0(in.swiggy.android.tejas.im.analytics.b bVar, Map map, kotlin.jvm.functions.d dVar, in.swiggy.android.analytics.interfaces.a aVar, String str, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar2, Function0 function0, int i2, int i3, String str2, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.mvvm.services.k kVar, String str3, boolean z) {
        aVar.getClass();
        str.getClass();
        businessLine.getClass();
        str2.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        this.f74311a = bVar;
        this.b = map;
        this.f74312c = dVar;
        this.f74313d = aVar;
        this.f74314e = str;
        this.f74315f = businessLine;
        this.f74316g = bVar2;
        this.f74317h = function0;
        this.f74318i = i2;
        this.f74319j = i3;
        this.f74320k = str2;
        this.f74321l = jVar;
        this.f74322m = iVar;
        this.n = kVar;
        this.o = str3;
        this.p = z;
        final int i4 = 0;
        this.q = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.q0
            public final /* synthetic */ s0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                s0 s0Var = this.b;
                switch (i5) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(s0Var.f74322m, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 28);
                    case 1:
                        return Float.valueOf(s0Var.n.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_52dp));
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = s0Var.f74321l;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        Lazy lazy = s0Var.r;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine2, Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), false, false, 1010);
                }
            }
        });
        final int i5 = 1;
        this.r = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.q0
            public final /* synthetic */ s0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                s0 s0Var = this.b;
                switch (i6) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(s0Var.f74322m, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 28);
                    case 1:
                        return Float.valueOf(s0Var.n.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_52dp));
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = s0Var.f74321l;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        Lazy lazy = s0Var.r;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine2, Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), false, false, 1010);
                }
            }
        });
        final int i6 = 2;
        this.s = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.q0
            public final /* synthetic */ s0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                s0 s0Var = this.b;
                switch (i7) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(s0Var.f74322m, in.swiggy.dls.im.componentkit.c.instamart_placeholder, false, null, false, 28);
                    case 1:
                        return Float.valueOf(s0Var.n.s(in.swiggy.dls.im.componentkit.b.im_ck_dimen_52dp));
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = s0Var.f74321l;
                        BusinessLine businessLine2 = BusinessLine.Instamart;
                        Lazy lazy = s0Var.r;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine2, Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), Integer.valueOf((int) ((Number) lazy.getF87262a()).floatValue()), false, false, 1010);
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    public final in.swiggy.android.widget.instamart.item.component.shoppingList.g F0() {
        in.swiggy.android.widget.instamart.item.component.shoppingList.b bVar;
        ?? arrayList;
        String strB;
        List listW0;
        String str;
        in.swiggy.android.tejas.commons.gradient.b bVarA;
        in.swiggy.android.tejas.im.analytics.b bVar2 = this.f74311a;
        int i2 = r0.f74283a[bVar2.c().a().ordinal()];
        if (i2 == 1) {
            bVar = null;
        } else {
            if (i2 != 2) {
                androidx.work.impl.model.p.j();
                return null;
            }
            bVar = new in.swiggy.android.widget.instamart.item.component.shoppingList.b(t, u);
        }
        in.swiggy.android.tejas.im.multicategory.models.c cVarB = bVar2.c().b();
        in.swiggy.android.widget.instamart.item.component.p pVarU = (cVarB == null || (bVarA = cVarB.a()) == null) ? null : androidx.camera.core.impl.utils.p.U(bVarA);
        ItemStyle itemStyleF = bVar2.c().f();
        List listD = bVar2.c().d();
        if (listD == null || (listW0 = CollectionsKt.w0(listD, 3)) == null) {
            arrayList = EmptyList.f87280a;
        } else {
            List<in.swiggy.android.tejas.im.multicategory.models.a> list = listW0;
            arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (in.swiggy.android.tejas.im.multicategory.models.a aVar : list) {
                in.swiggy.android.dls.imageloading.e eVar = new in.swiggy.android.dls.imageloading.e(String.valueOf(aVar.a()), (in.swiggy.android.dls.imageloading.h) this.s.getF87262a(), (in.swiggy.android.dls.imageloading.g) this.q.getF87262a());
                ItemStyle itemStyleC = aVar.c();
                ItemStyle itemStyle = itemStyleC == null ? itemStyleF : itemStyleC;
                Float fB = aVar.b();
                int iFloatValue = fB != null ? (int) fB.floatValue() : 0;
                boolean z = bVar != null;
                String str2 = this.o;
                if (str2 != null) {
                    if (StringsKt.T(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        str = str2;
                    } else if (pVarU != null) {
                        str2 = pVarU.f73988a;
                        str = str2;
                    } else {
                        str = null;
                    }
                } else if (pVarU != null) {
                    str2 = pVarU.f73988a;
                    str = str2;
                } else {
                    str = null;
                }
                arrayList.add(new in.swiggy.android.widget.instamart.item.component.shoppingList.d(eVar, itemStyle, iFloatValue, z, str));
            }
        }
        ?? r9 = arrayList;
        in.swiggy.android.tejas.im.multicategory.models.c cVarB2 = bVar2.c().b();
        if (cVarB2 == null || (strB = cVarB2.b()) == null) {
            strB = "";
        }
        in.swiggy.android.dls.imageloading.e eVar2 = new in.swiggy.android.dls.imageloading.e(strB, in.swiggy.android.commonsui.utils.dls.j.a(this.f74321l, this.f74315f, null, null, false, false, 1022), in.swiggy.android.commonsui.utils.dls.i.c(this.f74322m, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24));
        String strH = bVar2.c().h();
        String strG = bVar2.c().g();
        CTA ctaA = bVar2.a();
        return new in.swiggy.android.widget.instamart.item.component.shoppingList.g(r9, strH, strG, ctaA != null ? ctaA.getText() : null, new MultiCategoryShoppingListItemViewModel$getDataModel$1$1(0, this, s0.class, "ctaHandler", "ctaHandler()V", 0), eVar2, androidx.camera.core.impl.utils.p.U(bVar2.c().c()), this.f74318i, this.f74319j, bVar, this.o, pVarU, this.p);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006a A[PHI: r3
  0x006a: PHI (r3v4 java.lang.String) = (r3v3 java.lang.String), (r3v6 java.lang.String) binds: [B:19:0x0070, B:15:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    public final LinkedHashMap I0(EventType eventType) {
        String impressionObjectName;
        String str;
        String strC;
        in.swiggy.android.tejas.im.analytics.b bVar = this.f74311a;
        AnalyticsData analyticsDataB = bVar.b();
        if (analyticsDataB == null) {
            analyticsDataB = new AnalyticsData(this.f74314e, null, null, "impression-notifyme-sale-banner", "click-notifyme-sale-banner", null, null, androidx.compose.ui.unit.a.q("widgetId", this.f74320k), 102, null);
        }
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
        Map<String, String> extraData = analyticsDataB.getExtraData();
        if (extraData != null) {
            linkedHashMapT.putAll(extraData);
        }
        BusinessLine businessLine = BusinessLine.Instamart;
        in.swiggy.android.widget.instamart.item.kit.b bVar2 = this.f74316g;
        int i2 = bVar2.f74366c;
        int i3 = bVar2.f74365a;
        int i4 = bVar2.b;
        GridItemOrdering gridItemOrdering = bVar2.f74368e;
        businessLine.getClass();
        gridItemOrdering.getClass();
        in.swiggy.android.dovoucher.di.a.C(linkedHashMapT, this.b, businessLine, i2, i3, i4, gridItemOrdering, this.f74317h);
        int i5 = r0.b[eventType.ordinal()];
        String objName = "-";
        if (i5 != 1) {
            if (i5 != 2) {
                objName = eventType.getObjName();
            } else {
                impressionObjectName = analyticsDataB.getClickObjectName();
                if (impressionObjectName != null) {
                    str = impressionObjectName;
                }
            }
            str = objName;
        } else {
            impressionObjectName = analyticsDataB.getImpressionObjectName();
            if (impressionObjectName == null) {
                str = objName;
            } else {
                str = impressionObjectName;
            }
        }
        String strValueOf = linkedHashMapT.containsKey("vposw") ? (String) linkedHashMapT.get("vposw") : String.valueOf(bVar2.f74366c);
        String value = analyticsDataB.getValue();
        if (value == null || value.length() == 0) {
            value = bVar.c().h();
        }
        String str2 = value;
        try {
            strC = in.swiggy.android.tejas.commons.utils.a.a().c(kotlin.collections.o0.b(new Pair("listName", bVar.c().h())));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.g(e2.getMessage());
            strC = "";
        }
        in.swiggy.android.analytics.gtm.c cVarI = this.f74313d.i(this.f74314e, str, str2, strValueOf, strC, linkedHashMapT);
        int i6 = r0.b[eventType.ordinal()];
        in.swiggy.android.analytics.interfaces.a aVar = this.f74313d;
        if (i6 == 1) {
            aVar.a(cVarI);
        } else {
            aVar.d(cVarI);
        }
        return linkedHashMapT;
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        I0(EventType.IMPRESSION);
    }
}
