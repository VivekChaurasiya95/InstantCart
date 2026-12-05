package in.swiggy.android.imOverlay.multivariant.viewmodel;

import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class u implements in.swiggy.android.mvvm.base.a, in.swiggy.android.instamart_overlay_kit.minimxn.a, in.swiggy.android.imCart.listeners.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f52656a;
    public final in.swiggy.android.listingkit.interfaces.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f52657c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f52658d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.imOverlay.multivariant.util.a f52659e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f52660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final LinkedHashSet f52661g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f52662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f52663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f52664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f52665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public double f52666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f52667m;
    public final Lazy n;

    public u(y yVar, in.swiggy.android.listingkit.interfaces.k kVar, SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar2, in.swiggy.android.imOverlay.multivariant.util.a aVar, Function0 function0) {
        yVar.getClass();
        kVar.getClass();
        sharedPreferences.getClass();
        kVar2.getClass();
        aVar.getClass();
        this.f52656a = yVar;
        this.b = kVar;
        this.f52657c = sharedPreferences;
        this.f52658d = kVar2;
        this.f52659e = aVar;
        this.f52660f = function0;
        this.f52661g = new LinkedHashSet();
        this.f52662h = new ObservableField("");
        this.f52663i = new ObservableBoolean();
        this.f52664j = new ObservableBoolean(false);
        this.n = LazyKt.lazy(new in.swiggy.android.fragments.scenesOnboarding.c(this, 9));
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.a
    public final void a(List list, in.swiggy.android.tejas.commons.feature.c cVar) {
        List presentationInfo;
        LinkedHashSet linkedHashSet = this.f52661g;
        linkedHashSet.clear();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Iterator<T> it2 = ((IMProductWithAnalytics) it.next()).getItem().getVariations().iterator();
                while (it2.hasNext()) {
                    linkedHashSet.add(((Variation) it2.next()).getSpinId());
                }
            }
        }
        if (cVar != null && (presentationInfo = cVar.getPresentationInfo()) != null) {
            Iterator it3 = presentationInfo.iterator();
            while (it3.hasNext()) {
                List options = ((in.swiggy.android.tejas.commons.feature.e) it3.next()).getOptions();
                if (options != null) {
                    Iterator it4 = options.iterator();
                    while (it4.hasNext()) {
                        List spinIds = ((in.swiggy.android.tejas.commons.feature.g) it4.next()).getSpinIds();
                        if (spinIds != null) {
                            linkedHashSet.addAll(spinIds);
                        }
                    }
                }
            }
        }
        b(false);
    }

    public final void b(boolean z) {
        double dC;
        List<in.swiggy.android.imCart.data.l> list;
        boolean z2 = this.f52665k;
        ArrayList<Variation> arrayList = new ArrayList();
        Lazy lazy = this.n;
        e0 cart = ((in.swiggy.android.imCart.listeners.k) lazy.getF87262a()).getCart();
        c0 c0Var = cart instanceof c0 ? (c0) cart : null;
        if (c0Var == null || (list = c0Var.f52017a.b) == null) {
            dC = 0.0d;
        } else {
            for (in.swiggy.android.imCart.data.l lVar : list) {
                LinkedHashSet linkedHashSet = this.f52661g;
                if (linkedHashSet == null || !linkedHashSet.isEmpty()) {
                    Iterator it = linkedHashSet.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.e((String) it.next(), lVar.f52274c.getSpinId())) {
                            arrayList.add(lVar.f52274c);
                            break;
                        }
                    }
                }
            }
            dC = 0.0d;
            for (Variation variation : arrayList) {
                MaxSaverPrice maxSaverPrice = variation.getPrice().getMaxSaverPrice();
                int iW1 = ((in.swiggy.android.imCart.listeners.k) lazy.getF87262a()).W1(variation.getItemId(), variation.getSpinId(), ItemType.SPIN_COLLECTION_ITEM);
                dC += (maxSaverPrice == null || !z2) ? in.swiggy.android.imCart.utils.a.c(variation, iW1) : maxSaverPrice.getPrice() * iW1;
            }
        }
        this.f52666l = dC;
        this.f52662h.f(this.f52658d.d(in.swiggy.android.mxn.n.items_total, String.valueOf(dC)));
        this.f52664j.f(z);
        this.f52663i.f(this.f52666l > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
    }

    @Override // in.swiggy.android.instamart_overlay_kit.minimxn.a
    public final void f(boolean z) {
        this.f52665k = z;
        b(false);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        Variation variation;
        InstamartProduct item;
        List<Variation> variations;
        InstamartProduct item2;
        String productId;
        InstamartProduct item3;
        InstamartProduct item4;
        String productId2;
        InstamartProduct item5;
        InstamartProduct item6;
        List<Variation> variations2;
        Object next;
        iVar.getClass();
        b(true);
        IMProductWithAnalytics iMProductWithAnalyticsA = this.f52659e.a();
        String uniqueItemId = null;
        if (iMProductWithAnalyticsA == null || (item6 = iMProductWithAnalyticsA.getItem()) == null || (variations2 = item6.getVariations()) == null) {
            if (iMProductWithAnalyticsA != null || (item = iMProductWithAnalyticsA.getItem()) == null || (variations = item.getVariations()) == null) {
                variation = null;
            } else {
                variation = (Variation) CollectionsKt.firstOrNull(variations);
            }
            if (variation == null) {
                return;
            }
        } else {
            Iterator<T> it = variations2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((Variation) next).getSpinId(), iMProductWithAnalyticsA.getFrontSpinId()));
            variation = (Variation) next;
            if (variation == null) {
                if (iMProductWithAnalyticsA != null) {
                    variation = null;
                } else {
                    variation = null;
                }
                if (variation == null) {
                    return;
                }
            }
        }
        double d2 = this.f52666l;
        Lazy lazy = this.n;
        String str = "";
        if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && !this.f52667m && (iVar instanceof in.swiggy.android.imCart.operations.f) && ((in.swiggy.android.imCart.operations.f) iVar).f52424e) {
            this.f52667m = true;
            String uniqueItemId2 = (iMProductWithAnalyticsA == null || (item5 = iMProductWithAnalyticsA.getItem()) == null) ? null : item5.getUniqueItemId();
            String str2 = (iMProductWithAnalyticsA == null || (item4 = iMProductWithAnalyticsA.getItem()) == null || (productId2 = item4.getProductId()) == null) ? "" : productId2;
            String superCategory = variation.getSuperCategory();
            String category = variation.getCategory();
            String brandName = variation.getBrandName();
            ((in.swiggy.android.imCart.listeners.k) lazy.getF87262a()).p(new in.swiggy.android.imCart.p(str2, uniqueItemId2, superCategory, category, !StringsKt.T(brandName) ? brandName : null));
            return;
        }
        if (d2 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            this.f52667m = false;
            if (iMProductWithAnalyticsA != null && (item3 = iMProductWithAnalyticsA.getItem()) != null) {
                uniqueItemId = item3.getUniqueItemId();
            }
            if (iMProductWithAnalyticsA != null && (item2 = iMProductWithAnalyticsA.getItem()) != null && (productId = item2.getProductId()) != null) {
                str = productId;
            }
            ((in.swiggy.android.imCart.listeners.k) lazy.getF87262a()).p(new in.swiggy.android.imCart.o(uniqueItemId, str));
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
    }
}
