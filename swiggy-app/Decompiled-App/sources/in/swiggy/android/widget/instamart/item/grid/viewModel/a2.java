package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.PrebookPriceDetails;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a2 extends in.swiggy.android.widget.commons.d implements in.swiggy.android.imCart.listeners.k, in.swiggy.android.imCart.listeners.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.listeners.k f74152a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IMProductWithAnalytics f74153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f74154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f74155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.tejas.im.prebook.a f74156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnalyticsData f74157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.analytics.a f74158h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f74159i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f74160j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f74161k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f74162l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f74163m;
    public final in.swiggy.android.analytics.interfaces.a n;
    public final ObservableField o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableField r;
    public final ObservableField s;
    public final Lazy t;
    public final Lazy u;
    public final ObservableArrayList v;
    public final ObservableArrayList w;
    public final in.swiggy.dls.common_component_kit.util.a x;
    public final Lazy y;
    public final Lazy z;

    public a2(int i2, IMProductWithAnalytics iMProductWithAnalytics, int i3, int i4, in.swiggy.android.tejas.im.prebook.a aVar, AnalyticsData analyticsData, in.swiggy.android.widget.instamart.item.kit.analytics.a aVar2, Function0 function0, String str, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.imCart.listeners.k kVar2) {
        kVar.getClass();
        iVar.getClass();
        jVar.getClass();
        aVar3.getClass();
        this.f74152a = kVar2;
        this.b = i2;
        this.f74153c = iMProductWithAnalytics;
        this.f74154d = i3;
        this.f74155e = i4;
        this.f74156f = aVar;
        this.f74157g = analyticsData;
        this.f74158h = aVar2;
        this.f74159i = function0;
        this.f74160j = str;
        this.f74161k = kVar;
        this.f74162l = iVar;
        this.f74163m = jVar;
        this.n = aVar3;
        this.o = new ObservableField("");
        this.p = new ObservableField("");
        this.q = new ObservableField("");
        this.r = new ObservableField();
        this.s = new ObservableField("");
        final int i5 = 0;
        this.t = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.y1
            public final /* synthetic */ a2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                a2 a2Var = this.b;
                switch (i6) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(a2Var.f74162l, 0, false, null, false, 31);
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = a2Var.f74163m;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        in.swiggy.android.mvvm.services.k kVar3 = a2Var.f74161k;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine, Integer.valueOf(kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_56dp)), Integer.valueOf(kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_56dp)), false, false, 1010);
                    default:
                        IMProductWithAnalytics iMProductWithAnalytics2 = a2Var.f74153c;
                        return Float.valueOf((iMProductWithAnalytics2.getItem().isAvailable() && iMProductWithAnalytics2.getItem().getInStock()) ? 1.0f : 0.5f);
                }
            }
        });
        final int i6 = 1;
        this.u = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.y1
            public final /* synthetic */ a2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                a2 a2Var = this.b;
                switch (i7) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(a2Var.f74162l, 0, false, null, false, 31);
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = a2Var.f74163m;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        in.swiggy.android.mvvm.services.k kVar3 = a2Var.f74161k;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine, Integer.valueOf(kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_56dp)), Integer.valueOf(kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_56dp)), false, false, 1010);
                    default:
                        IMProductWithAnalytics iMProductWithAnalytics2 = a2Var.f74153c;
                        return Float.valueOf((iMProductWithAnalytics2.getItem().isAvailable() && iMProductWithAnalytics2.getItem().getInStock()) ? 1.0f : 0.5f);
                }
            }
        });
        this.v = new ObservableArrayList();
        this.w = new ObservableArrayList();
        final int i7 = 2;
        this.x = new in.swiggy.dls.common_component_kit.util.a(kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp), 2);
        this.y = LazyKt.lazy(new in.swiggy.android.widget.instamart.item.component.l0(5));
        this.z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.instamart.item.grid.viewModel.y1
            public final /* synthetic */ a2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                a2 a2Var = this.b;
                switch (i8) {
                    case 0:
                        return in.swiggy.android.commonsui.utils.dls.i.c(a2Var.f74162l, 0, false, null, false, 31);
                    case 1:
                        in.swiggy.android.commonsui.utils.dls.j jVar2 = a2Var.f74163m;
                        BusinessLine businessLine = BusinessLine.Instamart;
                        in.swiggy.android.mvvm.services.k kVar3 = a2Var.f74161k;
                        return in.swiggy.android.commonsui.utils.dls.j.a(jVar2, businessLine, Integer.valueOf(kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_56dp)), Integer.valueOf(kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_56dp)), false, false, 1010);
                    default:
                        IMProductWithAnalytics iMProductWithAnalytics2 = a2Var.f74153c;
                        return Float.valueOf((iMProductWithAnalytics2.getItem().isAvailable() && iMProductWithAnalytics2.getItem().getInStock()) ? 1.0f : 0.5f);
                }
            }
        });
    }

    public static b2 K0(PrebookPriceDetails prebookPriceDetails) {
        return new b2(prebookPriceDetails.getDescription(), prebookPriceDetails.getPrice(), prebookPriceDetails.getPriceTextStyle(), prebookPriceDetails.getPriceTextColor(), prebookPriceDetails.getStrikeThrough());
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final int A3(String str, ItemType itemType) {
        str.getClass();
        itemType.getClass();
        return this.f74152a.A3(str, itemType);
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final List B0(String str) {
        str.getClass();
        return this.f74152a.B0(str);
    }

    public final boolean F0() {
        Variation variation;
        in.swiggy.android.imCart.e0 cart = this.f74152a.getCart();
        if (cart instanceof in.swiggy.android.imCart.c0) {
            List list = ((in.swiggy.android.imCart.c0) cart).f52017a.b;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String spinId = ((in.swiggy.android.imCart.data.l) it.next()).f52274c.getSpinId();
                    InstamartProduct item = this.f74153c.getItem();
                    if (!in.swiggy.android.dagger.n0.A(item)) {
                        Iterator<T> it2 = item.getVariations().iterator();
                        do {
                            if (!it2.hasNext()) {
                                variation = item.getVariations().get(0);
                                break;
                            }
                            variation = (Variation) it2.next();
                        } while (!variation.isListingVariant());
                    } else {
                        variation = null;
                    }
                    if (Intrinsics.e(spinId, variation != null ? variation.getSpinId() : null)) {
                        return true;
                    }
                }
            }
        } else if (!Intrinsics.e(cart, in.swiggy.android.imCart.d0.f52209a)) {
            androidx.work.impl.model.p.j();
            return false;
        }
        return false;
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final Triple G(InstamartProduct instamartProduct, boolean z, boolean z2) {
        instamartProduct.getClass();
        return this.f74152a.G(instamartProduct, z, z2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x007b A[PHI: r13
  0x007b: PHI (r13v1 java.lang.String) = 
  (r13v0 java.lang.String)
  (r13v17 java.lang.String)
  (r13v18 java.lang.String)
  (r13v20 java.lang.String)
  (r13v24 java.lang.String)
 binds: [B:15:0x004f, B:33:0x008e, B:30:0x0086, B:28:0x007d, B:26:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x0088  */
    public final LinkedHashMap I0(EventType eventType, String str, String str2) {
        String str3;
        String strG;
        String str4;
        String strM;
        AnalyticsData analyticsData = this.f74157g;
        if (analyticsData == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData != null) {
            linkedHashMap.putAll(extraData);
        }
        Map<String, String> extraData2 = analyticsData.getExtraData();
        if (extraData2 != null && (str4 = extraData2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY)) != null && (strM = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.m(str4)) != null) {
        }
        in.swiggy.android.widget.instamart.item.kit.a.d(linkedHashMap, analyticsData.getExtraData(), BusinessLine.Instamart, this.b, 0, this.f74154d, this.f74155e, this.f74159i);
        com.google.android.play.core.splitinstall.l.h(linkedHashMap, this.f74153c.getItem());
        if (str2 != null) {
            str3 = str2;
        } else {
            int i2 = z1.f74362a[eventType.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    String context = analyticsData.getContext();
                    str2 = (context == null || !StringsKt.K(context, "adTrackingId", false) || eventType == EventType.CLICK_DEC) ? eventType.getObjName() : androidx.camera.camera2.internal.l.o(eventType.getObjName(), "-ad");
                } else {
                    str2 = analyticsData.getClickObjectName();
                    if (str2 == null) {
                        str3 = "-";
                    }
                }
                str3 = str2;
            } else {
                str2 = analyticsData.getImpressionObjectName();
                if (str2 == null) {
                    str3 = "-";
                } else {
                    str3 = str2;
                }
            }
        }
        if (str != null) {
            linkedHashMap.put("storeId", str);
            in.swiggy.android.widget.instamart.item.kit.analytics.a aVar = this.f74158h;
            if (aVar == null || (strG = aVar.f74363a.g(str)) == null) {
                strG = "-";
            }
            if (!strG.equals("-") || !linkedHashMap.containsKey("storeIDflag")) {
                linkedHashMap.put("storeIDflag", strG);
            }
        }
        String value = analyticsData.getValue();
        String strValueOf = linkedHashMap.containsKey("vposw") ? (String) linkedHashMap.get("vposw") : String.valueOf(this.b);
        linkedHashMap.put("bl", "IM");
        in.swiggy.android.analytics.gtm.c cVarI = this.n.i(this.f74160j, str3, value == null ? "-" : value, strValueOf, analyticsData.getContext(), linkedHashMap);
        int i3 = z1.f74362a[eventType.ordinal()];
        in.swiggy.android.analytics.interfaces.a aVar2 = this.n;
        if (i3 == 1) {
            aVar2.a(cVarI);
            return null;
        }
        aVar2.d(cVarI);
        return linkedHashMap;
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final int W1(String str, String str2, ItemType itemType) {
        str.getClass();
        str2.getClass();
        itemType.getClass();
        return this.f74152a.W1(str, str2, itemType);
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final boolean X2(InstamartProduct instamartProduct) {
        instamartProduct.getClass();
        return this.f74152a.X2(instamartProduct);
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final Object d(OfferToastInfo offerToastInfo, SuspendLambda suspendLambda) {
        return this.f74152a.d(offerToastInfo, suspendLambda);
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final in.swiggy.android.imCart.e0 getCart() {
        return this.f74152a.getCart();
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        Variation variation;
        super.init();
        EventType eventType = EventType.IMPRESSION;
        IMProductWithAnalytics iMProductWithAnalytics = this.f74153c;
        InstamartProduct item = iMProductWithAnalytics.getItem();
        if (!in.swiggy.android.dagger.n0.A(item)) {
            Iterator<T> it = item.getVariations().iterator();
            do {
                if (!it.hasNext()) {
                    variation = item.getVariations().get(0);
                    break;
                }
                variation = (Variation) it.next();
            } while (!variation.isListingVariant());
        } else {
            variation = null;
        }
        I0(eventType, variation != null ? variation.getStoreId() : null, null);
        ObservableField observableField = this.r;
        in.swiggy.android.tejas.im.prebook.a aVar = this.f74156f;
        if (aVar == null) {
            observableField.f(null);
        } else {
            in.swiggy.android.widget.instamart.item.component.p pVarU = androidx.camera.core.impl.utils.p.U(aVar.a());
            if (pVarU != null) {
                int i2 = in.swiggy.android.widget_instamart_item.b.im_ck_prebook_card_border;
                in.swiggy.android.mvvm.services.k kVar = this.f74161k;
                int iA = kVar.a(i2);
                float f2 = (!iMProductWithAnalytics.getItem().isAvailable() || iMProductWithAnalytics.getItem().getInStock()) ? 1.0f : 0.5f;
                GradientDrawable gradientDrawableD = com.swiggy.assure.v1.x0.d(0);
                gradientDrawableD.setCornerRadius(kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp));
                gradientDrawableD.setStroke(kVar.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_1dp), Color.argb(kotlin.ranges.r.d((int) (Color.alpha(iA) * f2), 0, 255), Color.red(iA), Color.green(iA), Color.blue(iA)));
                int[] iArrK = in.swiggy.android.widget.instamart.item.component.s0.k(pVarU);
                ArrayList arrayList = new ArrayList(iArrK.length);
                for (int i3 : iArrK) {
                    arrayList.add(Integer.valueOf(Color.argb(kotlin.ranges.r.d(gradientDrawableD.getAlpha() * Color.alpha(i3), 0, 255), Color.red(i3), Color.green(i3), Color.blue(i3))));
                }
                gradientDrawableD.setColors(CollectionsKt.D0(arrayList));
                gradientDrawableD.setGradientType(0);
                gradientDrawableD.setOrientation(pVarU.f73990d);
                observableField.f(gradientDrawableD);
            }
        }
        this.q.f(F0() ? "REMOVE" : "ADD");
        Variation variationE = in.swiggy.android.instamart.utils.b.e(iMProductWithAnalytics.getItem());
        if (variationE != null) {
            this.o.f(variationE.getName());
            this.p.f(variationE.getQuantityPrimaryDescription());
            this.s.f(in.swiggy.android.instamart.utils.b.f(variationE));
            PrebookInfo prebookInfo = variationE.getPrebookInfo();
            if (prebookInfo != null) {
                ObservableArrayList observableArrayList = this.v;
                observableArrayList.clear();
                ObservableArrayList observableArrayList2 = this.w;
                observableArrayList2.clear();
                List<PrebookPriceDetails> priceDetails = prebookInfo.getPriceDetails();
                ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(priceDetails, 10));
                Iterator<T> it2 = priceDetails.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(K0((PrebookPriceDetails) it2.next()));
                }
                observableArrayList.addAll(arrayList2);
                List<PrebookPriceDetails> bookingPriceDetails = prebookInfo.getBookingPriceDetails();
                ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(bookingPriceDetails, 10));
                Iterator<T> it3 = bookingPriceDetails.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(K0((PrebookPriceDetails) it3.next()));
                }
                observableArrayList.addAll(arrayList3);
                List<PrebookPriceDetails> pendingPriceDetails = prebookInfo.getPendingPriceDetails();
                ArrayList arrayList4 = new ArrayList(kotlin.collections.b0.q(pendingPriceDetails, 10));
                Iterator<T> it4 = pendingPriceDetails.iterator();
                while (it4.hasNext()) {
                    arrayList4.add(K0((PrebookPriceDetails) it4.next()));
                }
                observableArrayList2.addAll(arrayList4);
            }
        }
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final void j3(String str) {
        this.f74152a.j3(str);
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        this.q.f(F0() ? "REMOVE" : "ADD");
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final void o(in.swiggy.android.imCart.operations.i iVar) {
        this.f74152a.o(iVar);
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final void p(in.swiggy.android.imCart.q qVar) {
        this.f74152a.p(qVar);
    }

    @Override // in.swiggy.android.imCart.listeners.k
    public final Object s3(Set set, kotlin.coroutines.d dVar) {
        return this.f74152a.s3(set, dVar);
    }
}
