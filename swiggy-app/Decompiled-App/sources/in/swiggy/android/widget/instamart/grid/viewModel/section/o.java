package in.swiggy.android.widget.instamart.grid.viewModel.section;

import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.imCart.y;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.widget.instamart.item.grid.viewModel.o2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements in.swiggy.android.widget.commons.grid.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f73726a;
    public final in.swiggy.android.imCart.listeners.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.d f73727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f73728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.g f73729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.g f73730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f73731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f73732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f73733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f73734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final GridItemOrdering f73735k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f73736l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final y f73737m;
    public final in.swiggy.android.listingkit.interfaces.k n;
    public final Function1 o;
    public final in.swiggy.android.widget.instamart.item.kit.dependencies.a p;
    public final BusinessLine q;
    public final String r;
    public final String s;
    public final String t;
    public final IFeatureFlags u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;

    public o(List list, in.swiggy.android.imCart.listeners.k kVar, kotlin.jvm.functions.d dVar, in.swiggy.android.commonsui.utils.dls.a aVar, in.swiggy.android.commonsui.utils.dls.g gVar, in.swiggy.android.commonsui.utils.dls.g gVar2, Map map, in.swiggy.android.analytics.interfaces.a aVar2, int i2, int i3, GridItemOrdering gridItemOrdering, Function0 function0, y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function1, in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar3, BusinessLine businessLine, String str, String str2, String str3) {
        list.getClass();
        aVar2.getClass();
        kVar2.getClass();
        aVar3.getClass();
        businessLine.getClass();
        this.f73726a = list;
        this.b = kVar;
        this.f73727c = dVar;
        this.f73728d = aVar;
        this.f73729e = gVar;
        this.f73730f = gVar2;
        this.f73731g = map;
        this.f73732h = aVar2;
        this.f73733i = i2;
        this.f73734j = i3;
        this.f73735k = gridItemOrdering;
        this.f73736l = function0;
        this.f73737m = yVar;
        this.n = kVar2;
        this.o = function1;
        this.p = aVar3;
        this.q = businessLine;
        this.r = str;
        this.s = str2;
        this.t = str3;
        this.u = aVar3.b.f74126d;
        final int i4 = 0;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.grid.viewModel.section.n
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0066  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                String value2;
                int i5 = i4;
                boolean z = true;
                o oVar = this.b;
                switch (i5) {
                    case 0:
                        IFeatureFlags iFeatureFlags = oVar.u;
                        if ((iFeatureFlags == null || (value2 = iFeatureFlags.getValue("im_pdp_popup")) == null) ? com.facebook.appevents.j.O("true", false) : com.facebook.appevents.j.O(value2, false)) {
                            z = (iFeatureFlags == null || (value = iFeatureFlags.getValue("android_enable_im_pdp_popup")) == null) ? com.facebook.appevents.j.O("true", false) : com.facebook.appevents.j.O(value, false);
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        IFeatureFlags iFeatureFlags2 = oVar.p.b.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        IFeatureFlags iFeatureFlags3 = oVar.p.b.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags3 != null ? iFeatureFlags3.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                }
            }
        });
        final int i5 = 1;
        this.w = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.grid.viewModel.section.n
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0066  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                String value2;
                int i6 = i5;
                boolean z = true;
                o oVar = this.b;
                switch (i6) {
                    case 0:
                        IFeatureFlags iFeatureFlags = oVar.u;
                        if ((iFeatureFlags == null || (value2 = iFeatureFlags.getValue("im_pdp_popup")) == null) ? com.facebook.appevents.j.O("true", false) : com.facebook.appevents.j.O(value2, false)) {
                            z = (iFeatureFlags == null || (value = iFeatureFlags.getValue("android_enable_im_pdp_popup")) == null) ? com.facebook.appevents.j.O("true", false) : com.facebook.appevents.j.O(value, false);
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        IFeatureFlags iFeatureFlags2 = oVar.p.b.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        IFeatureFlags iFeatureFlags3 = oVar.p.b.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags3 != null ? iFeatureFlags3.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                }
            }
        });
        final int i6 = 2;
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.grid.viewModel.section.n
            public final /* synthetic */ o b;

            {
                this.b = this;
            }

            /* JADX WARN: Code duplicated, block: B:32:0x0066  */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String value;
                String value2;
                int i7 = i6;
                boolean z = true;
                o oVar = this.b;
                switch (i7) {
                    case 0:
                        IFeatureFlags iFeatureFlags = oVar.u;
                        if ((iFeatureFlags == null || (value2 = iFeatureFlags.getValue("im_pdp_popup")) == null) ? com.facebook.appevents.j.O("true", false) : com.facebook.appevents.j.O(value2, false)) {
                            z = (iFeatureFlags == null || (value = iFeatureFlags.getValue("android_enable_im_pdp_popup")) == null) ? com.facebook.appevents.j.O("true", false) : com.facebook.appevents.j.O(value, false);
                        }
                        return Boolean.valueOf(z);
                    case 1:
                        IFeatureFlags iFeatureFlags2 = oVar.p.b.f74126d;
                        if (!in.swiggy.android.orderdetails.utils.b.H(iFeatureFlags2) && !in.swiggy.android.orderdetails.utils.b.I(iFeatureFlags2)) {
                            z = false;
                        }
                        return Boolean.valueOf(z);
                    default:
                        IFeatureFlags iFeatureFlags3 = oVar.p.b.f74126d;
                        return com.airbnb.lottie.compose.a.i("true", iFeatureFlags3 != null ? iFeatureFlags3.getValue("android_im_auto_add_to_cart_enabled") : null, false);
                }
            }
        });
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int g() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int h() {
        return 0;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final List j() {
        o oVar = this;
        ObservableInt observableInt = new ObservableInt(0);
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = oVar.p.b;
        List list = oVar.f73726a;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.im.analytics.d dVar = (in.swiggy.android.tejas.im.analytics.d) obj;
            in.swiggy.android.instamart_base.widgets.a aVarB = dVar.b();
            AnalyticsData analyticsDataA = dVar.a();
            ValuePerceptionSectionViewModel$getItemBaseVMList$1$1 valuePerceptionSectionViewModel$getItemBaseVMList$1$1 = new ValuePerceptionSectionViewModel$getItemBaseVMList$1$1(1, oVar, o.class, "variantSelectionAction", "variantSelectionAction(Lin/swiggy/android/tejas/commons/instamart/analytics/IMProductWithAnalytics;)V", 0);
            o oVar2 = oVar;
            String productId = dVar.b().f54259c.getProductId();
            ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
            in.swiggy.android.widget.instamart.item.dependencies.a aVar2 = aVar;
            in.swiggy.android.imCart.listeners.k kVar = oVar2.b;
            int iA3 = kVar.A3(productId, itemType);
            GridItemOrdering gridItemOrdering = oVar2.f73735k;
            if (gridItemOrdering == null) {
                gridItemOrdering = GridItemOrdering.COLUMN_WISE;
            }
            ArrayList arrayList2 = arrayList;
            ObservableInt observableInt2 = observableInt;
            arrayList2.add(new o2(aVarB, oVar2.f73728d, oVar2.f73729e, analyticsDataA, valuePerceptionSectionViewModel$getItemBaseVMList$1$1, new in.swiggy.address.formV2.ui.buildingPhoto.e(oVar2, 14), iA3, kVar, oVar2.f73731g, oVar2.f73732h, new in.swiggy.android.widget.instamart.item.kit.b(oVar2.f73733i, oVar2.f73734j, i2, -1, gridItemOrdering), oVar2.f73730f, oVar2.f73736l, oVar2.f73737m, oVar2.n, oVar2.o, observableInt2, ((Boolean) oVar2.x.getF87262a()).booleanValue(), ((Boolean) oVar2.w.getF87262a()).booleanValue(), oVar2.q, oVar2.r, oVar2.s, oVar2.t, aVar2));
            oVar = this;
            arrayList = arrayList2;
            observableInt = observableInt2;
            aVar = aVar2;
            i2 = i3;
        }
        return arrayList;
    }

    @Override // in.swiggy.android.widget.commons.grid.a
    public final int o() {
        return 0;
    }
}
