package in.swiggy.android.imCart.crouton;

import android.os.Handler;
import android.text.SpannedString;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.couponless_offers_kit.data.discount.CTA;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_base.store.data.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f52117a;
    public final in.swiggy.android.instamart.repository.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.g f52118c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.a f52119d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f52120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f52121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final y f52122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f52123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f52124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f52125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f52126k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f52127l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f52128m;
    public final in.swiggy.android.commonsui.swipeslider.e n;
    public CouponLessCroutonData o;
    public Double p;
    public final HashMap q;
    public final g r;
    public final g s;

    /* JADX WARN: Type inference failed for: r1v10, types: [in.swiggy.android.imCart.crouton.g] */
    /* JADX WARN: Type inference failed for: r1v9, types: [in.swiggy.android.imCart.crouton.g] */
    public h(String str, in.swiggy.android.instamart.repository.a aVar, in.swiggy.android.commonsui.utils.dls.g gVar, in.swiggy.android.commonsui.utils.dls.a aVar2, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar, y yVar, Function0 function0) {
        aVar.getClass();
        aVar3.getClass();
        kVar.getClass();
        yVar.getClass();
        this.f52117a = str;
        this.b = aVar;
        this.f52118c = gVar;
        this.f52119d = aVar2;
        this.f52120e = aVar3;
        this.f52121f = kVar;
        this.f52122g = yVar;
        this.f52123h = function0;
        final int i2 = 0;
        this.f52124i = new ObservableBoolean(false);
        this.f52125j = new ObservableField("");
        this.f52126k = new ObservableField(SpannedString.valueOf(""));
        this.f52127l = new ObservableField("");
        this.f52128m = LazyKt.lazy(new in.swiggy.android.food.pmm.g(21));
        this.n = new in.swiggy.android.commonsui.swipeslider.e(this, 29);
        this.q = new HashMap();
        this.r = new Function0(this) { // from class: in.swiggy.android.imCart.crouton.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA cta;
                String str2;
                int i3 = i2;
                h hVar = this.b;
                switch (i3) {
                    case 0:
                        hVar.c();
                        in.swiggy.android.analytics.gtm.c cVarA = hVar.a("click-close-couponless-mov-nudge");
                        if (cVarA != null) {
                            hVar.f52120e.d(cVarA);
                        }
                        break;
                    default:
                        hVar.c();
                        CouponLessCroutonData couponLessCroutonData = hVar.o;
                        if (couponLessCroutonData != null && (cta = couponLessCroutonData.f39095h) != null && (str2 = cta.b) != null) {
                            in.swiggy.android.listingkit.interfaces.k kVar2 = hVar.f52121f;
                            String strConcat = "swiggy://stores".concat(str2);
                            Function0 function1 = hVar.f52123h;
                            in.swiggy.android.listingkit.interfaces.k.q(kVar2, "deeplink", strConcat, null, function1 != null ? (ArrayList) function1.invoke() : null, 4);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i3 = 1;
        this.s = new Function0(this) { // from class: in.swiggy.android.imCart.crouton.g
            public final /* synthetic */ h b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CTA cta;
                String str2;
                int i4 = i3;
                h hVar = this.b;
                switch (i4) {
                    case 0:
                        hVar.c();
                        in.swiggy.android.analytics.gtm.c cVarA = hVar.a("click-close-couponless-mov-nudge");
                        if (cVarA != null) {
                            hVar.f52120e.d(cVarA);
                        }
                        break;
                    default:
                        hVar.c();
                        CouponLessCroutonData couponLessCroutonData = hVar.o;
                        if (couponLessCroutonData != null && (cta = couponLessCroutonData.f39095h) != null && (str2 = cta.b) != null) {
                            in.swiggy.android.listingkit.interfaces.k kVar2 = hVar.f52121f;
                            String strConcat = "swiggy://stores".concat(str2);
                            Function0 function1 = hVar.f52123h;
                            in.swiggy.android.listingkit.interfaces.k.q(kVar2, "deeplink", strConcat, null, function1 != null ? (ArrayList) function1.invoke() : null, 4);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        };
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009b  */
    public final in.swiggy.android.analytics.gtm.c a(String str) {
        String strC;
        Object objC;
        int iDoubleValue;
        List couponLessDiscounts;
        Object next;
        n nudge;
        Integer frequency;
        List couponLessDiscounts2;
        Object next2;
        n nudge2;
        Double threshold;
        in.swiggy.android.instamart.repository.a aVar = this.b;
        try {
            CouponLessCroutonData couponLessCroutonData = this.o;
            if (couponLessCroutonData != null) {
                String str2 = couponLessCroutonData.f39092e;
                String strC2 = this.f52117a;
                if (strC2 == null) {
                    e0 cart = this.f52122g.getCart();
                    strC2 = cart instanceof c0 ? in.swiggy.android.discovery.viewmodels.l.L(((c0) cart).f52017a.f52260a).c(StoreType.PRIMARY) : null;
                }
                Pair pair = new Pair("storeId", strC2 != null ? strC2.toString() : null);
                Pair pair2 = new Pair("message", couponLessCroutonData.f39090c);
                CTA cta = couponLessCroutonData.f39095h;
                Pair pair3 = new Pair("ctaText", cta != null ? cta.f39088a : null);
                String str3 = str2 == null ? "" : str2;
                in.swiggy.android.instamart_base.store.data.h hVar = aVar.f54063a;
                int iIntValue = 0;
                if (hVar == null || (couponLessDiscounts2 = hVar.getCouponLessDiscounts()) == null) {
                    iDoubleValue = 0;
                } else {
                    Iterator it = couponLessDiscounts2.iterator();
                    do {
                        if (!it.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it.next();
                    } while (!Intrinsics.e(((in.swiggy.android.instamart_base.store.data.e) next2).getOfferId(), str3));
                    in.swiggy.android.instamart_base.store.data.e eVar = (in.swiggy.android.instamart_base.store.data.e) next2;
                    if (eVar == null || (nudge2 = eVar.getNudge()) == null || (threshold = nudge2.getThreshold()) == null) {
                        iDoubleValue = 0;
                    } else {
                        iDoubleValue = (int) threshold.doubleValue();
                    }
                }
                Pair pair4 = new Pair("nudgeThreshold", String.valueOf(iDoubleValue));
                String str4 = str2 == null ? "" : str2;
                in.swiggy.android.instamart_base.store.data.h hVar2 = aVar.f54063a;
                if (hVar2 != null && (couponLessDiscounts = hVar2.getCouponLessDiscounts()) != null) {
                    Iterator it2 = couponLessDiscounts.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.e(((in.swiggy.android.instamart_base.store.data.e) next).getOfferId(), str4));
                    in.swiggy.android.instamart_base.store.data.e eVar2 = (in.swiggy.android.instamart_base.store.data.e) next;
                    if (eVar2 != null && (nudge = eVar2.getNudge()) != null && (frequency = nudge.getFrequency()) != null) {
                        iIntValue = frequency.intValue();
                    }
                }
                Pair pair5 = new Pair("nudgeFrequency", String.valueOf(iIntValue));
                Integer num = (Integer) this.q.get(str2 == null ? "" : str2);
                Pair pair6 = new Pair("nudgeViewCount", num != null ? String.valueOf(num.intValue()) : null);
                Pair pair7 = new Pair("offerId", str2);
                if (str2 == null) {
                    str2 = "";
                }
                Pair pair8 = new Pair("itemId", b(str2));
                Double d2 = this.p;
                Pair pair9 = new Pair("cartTotal", d2 != null ? String.valueOf(d2.doubleValue()) : null);
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                Function0 function0 = this.f52123h;
                ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
                aVar2.getClass();
                objC = p0.i(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList)));
            } else {
                objC = p0.c();
            }
            strC = in.swiggy.android.tejas.commons.utils.a.a().c(objC);
        } catch (Exception unused) {
            strC = null;
        }
        LinkedHashMap linkedHashMapI = p0.i(new Pair("bl", "IM"));
        if (this.o != null) {
            return this.f52120e.s("Instamart", str, "-", 9999, strC, linkedHashMapI);
        }
        return null;
    }

    public final String b(String str) {
        List<in.swiggy.android.imCart.data.l> list;
        e0 cart = this.f52122g.getCart();
        in.swiggy.android.imCart.data.i iVar = cart instanceof c0 ? ((c0) cart).f52017a : null;
        String itemId = "";
        if (iVar != null && (list = iVar.b) != null) {
            for (in.swiggy.android.imCart.data.l lVar : list) {
                List<String> couponLessOffers = lVar.f52274c.getCouponLessOffers();
                if (couponLessOffers != null && couponLessOffers.contains(str)) {
                    itemId = lVar.f52274c.getItemId();
                }
            }
        }
        return itemId;
    }

    public final void c() {
        ((Handler) this.f52128m.getF87262a()).removeCallbacks(this.n);
        this.f52124i.f(false);
    }
}
