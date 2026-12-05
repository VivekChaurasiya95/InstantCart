package in.swiggy.android.imCart.customisation.viewModel;

import android.content.SharedPreferences;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.BadgeType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.PrebookPriceDetails;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import kotlinx.coroutines.flow.z;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public class b extends in.swiggy.android.mvvm.aarch.a {
    public final Lazy A;
    public final Lazy B;
    public final in.swiggy.android.commonsui.utils.dls.a C;
    public u1 D;
    public InstamartProduct E;
    public double F;
    public final Lazy G;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final y f52179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f52180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f52181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f52182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f52183h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f52184i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f52185j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public dagger.a f52186k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableArrayList f52187l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableArrayList f52188m;
    public final ObservableBoolean n;
    public final in.swiggy.android.listingkit.rv.b o;
    public final ObservableBoolean p;
    public final ObservableField q;
    public final ObservableBoolean r;
    public final ObservableField s;
    public final ObservableBoolean t;
    public final int u;
    public final ObservableInt v;
    public final ObservableBoolean w;
    public final ObservableField x;
    public boolean y;
    public final Lazy z;

    public b(y yVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, j jVar, in.swiggy.android.listingkit.interfaces.k kVar2, SharedPreferences sharedPreferences, in.swiggy.android.analytics.interfaces.a aVar, boolean z) {
        yVar.getClass();
        kVar.getClass();
        cVar.getClass();
        jVar.getClass();
        kVar2.getClass();
        sharedPreferences.getClass();
        aVar.getClass();
        this.f52179d = yVar;
        this.f52180e = kVar;
        this.f52181f = cVar;
        this.f52182g = kVar2;
        this.f52183h = sharedPreferences;
        this.f52184i = aVar;
        this.f52185j = z;
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.f52187l = observableArrayList;
        this.f52188m = new ObservableArrayList();
        final int i2 = 0;
        this.n = new ObservableBoolean(false);
        this.o = new in.swiggy.android.listingkit.rv.b(observableArrayList);
        this.p = new ObservableBoolean(false);
        this.q = new ObservableField("");
        this.r = new ObservableBoolean(false);
        this.s = new ObservableField("");
        this.t = new ObservableBoolean(false);
        int iN = kVar.n(in.swiggy.dls.componentkit.e.dls_ck_dimen_45dp);
        this.u = iN;
        this.v = new ObservableInt(iN);
        this.w = new ObservableBoolean(false);
        this.x = new ObservableField("");
        final int i3 = 1;
        this.y = true;
        this.z = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.customisation.viewModel.a
            public final /* synthetic */ b b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                b bVar = this.b;
                switch (i4) {
                    case 0:
                        return kotlinx.coroutines.flow.i.r(bVar.f52179d.A());
                    case 1:
                        return kotlinx.coroutines.flow.i.r(bVar.f52179d.t());
                    case 2:
                        return kotlinx.coroutines.flow.i.r(bVar.f52179d.O());
                    default:
                        y yVar2 = bVar.f52179d;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = bVar.f52182g;
                        SharedPreferences sharedPreferences2 = bVar.f52183h;
                        yVar2.getClass();
                        sharedPreferences2.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar2, kVar3, sharedPreferences2);
                }
            }
        });
        this.A = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.customisation.viewModel.a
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
                        return kotlinx.coroutines.flow.i.r(bVar.f52179d.A());
                    case 1:
                        return kotlinx.coroutines.flow.i.r(bVar.f52179d.t());
                    case 2:
                        return kotlinx.coroutines.flow.i.r(bVar.f52179d.O());
                    default:
                        y yVar2 = bVar.f52179d;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = bVar.f52182g;
                        SharedPreferences sharedPreferences2 = bVar.f52183h;
                        yVar2.getClass();
                        sharedPreferences2.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar2, kVar3, sharedPreferences2);
                }
            }
        });
        final int i4 = 2;
        this.B = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.customisation.viewModel.a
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
                        return kotlinx.coroutines.flow.i.r(bVar.f52179d.A());
                    case 1:
                        return kotlinx.coroutines.flow.i.r(bVar.f52179d.t());
                    case 2:
                        return kotlinx.coroutines.flow.i.r(bVar.f52179d.O());
                    default:
                        y yVar2 = bVar.f52179d;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = bVar.f52182g;
                        SharedPreferences sharedPreferences2 = bVar.f52183h;
                        yVar2.getClass();
                        sharedPreferences2.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar2, kVar3, sharedPreferences2);
                }
            }
        });
        this.C = j.a(jVar, BusinessLine.Instamart, null, null, false, false, 1022);
        final int i5 = 3;
        this.G = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.imCart.customisation.viewModel.a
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
                        return kotlinx.coroutines.flow.i.r(bVar.f52179d.A());
                    case 1:
                        return kotlinx.coroutines.flow.i.r(bVar.f52179d.t());
                    case 2:
                        return kotlinx.coroutines.flow.i.r(bVar.f52179d.O());
                    default:
                        y yVar2 = bVar.f52179d;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = bVar.f52182g;
                        SharedPreferences sharedPreferences2 = bVar.f52183h;
                        yVar2.getClass();
                        sharedPreferences2.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar2, kVar3, sharedPreferences2);
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b3  */
    public final void R3(IMProductWithAnalytics iMProductWithAnalytics, in.swiggy.android.imCart.data.i iVar, String str, Boolean bool, ArrayList arrayList, HashMap map, List list, String str2, boolean z) {
        boolean z2;
        Variation variation;
        RandomAccess randomAccess;
        PrebookInfo prebookInfo;
        List<PrebookPriceDetails> bookingPriceDetails;
        PrebookInfo prebookInfo2;
        int i2;
        List list2;
        Object next;
        List<Variation> variations = iMProductWithAnalytics.getItem().getVariations();
        boolean z3 = false;
        if (!(variations instanceof Collection) || !variations.isEmpty()) {
            Iterator<T> it = variations.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((Variation) it.next()).isSuperSaver()) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
        } else {
            z2 = false;
            break;
        }
        List<Variation> variations2 = iMProductWithAnalytics.getItem().getVariations();
        int i3 = 10;
        ArrayList arrayList2 = new ArrayList(b0.q(variations2, 10));
        int i4 = 0;
        for (Object obj : variations2) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                a0.p();
                throw null;
            }
            Variation variation2 = (Variation) obj;
            if (iVar == null || (list2 = iVar.b) == null) {
                i2 = 0;
            } else {
                Iterator it2 = list2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    Variation variation3 = ((l) next).f52274c;
                    if (Intrinsics.e(variation3.getSpinId(), variation2.getSpinId()) || Intrinsics.e(variation3.getItemId(), variation2.getItemId())) {
                        if (!x.x(variation3.getItemId(), "SLASHED_", false)) {
                            break;
                        }
                    }
                }
                l lVar = (l) next;
                if (lVar != null) {
                    i2 = lVar.b;
                } else {
                    i2 = 0;
                }
            }
            String displayName = iMProductWithAnalytics.getItem().getDisplayName();
            String productId = iMProductWithAnalytics.getItem().getProductId();
            in.swiggy.android.imCart.listeners.k kVar = (in.swiggy.android.imCart.listeners.k) this.G.getF87262a();
            AnalyticsData analyticsData = iMProductWithAnalytics.getAnalyticsData();
            boolean z4 = this.r.b;
            List list3 = list == null ? EmptyList.f87280a : list;
            InstamartProduct item = iMProductWithAnalytics.getItem();
            item.getClass();
            Badge badge = (Badge) CollectionsKt.firstOrNull(item.getBadges());
            ArrayList arrayList3 = arrayList2;
            arrayList3.add(new f(displayName, variation2, productId, this.C, this.f52180e, this.f52181f, kVar, i2, this.f52184i, str, i4, analyticsData, z4, list3, bool, str2, (badge == null || badge.getBadgeType() != BadgeType.BADGE_TYPE_HANDPICKED) ? null : badge, arrayList, map, iMProductWithAnalytics.getItem().getUniqueItemId(), z2, new BaseIMVariantSelectionVM$addItems$1$1(1, this, b.class, "getStoreType", "getStoreType(Ljava/lang/String;)Ljava/lang/String;", 0), this.f52185j, iMProductWithAnalytics.getItem().isAvailable(), iMProductWithAnalytics.getItem().getParentProductId(), z));
            arrayList2 = arrayList3;
            i3 = i3;
            i4 = i5;
        }
        int i6 = i3;
        this.f52187l.addAll(arrayList2);
        ObservableArrayList observableArrayList = this.f52188m;
        observableArrayList.clear();
        Variation variation4 = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
        boolean showHalfCard = (variation4 == null || (prebookInfo2 = variation4.getPrebookInfo()) == null) ? false : prebookInfo2.getShowHalfCard();
        if (!showHalfCard || (variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations())) == null || (prebookInfo = variation.getPrebookInfo()) == null || (bookingPriceDetails = prebookInfo.getBookingPriceDetails()) == null) {
            randomAccess = EmptyList.f87280a;
        } else {
            List<PrebookPriceDetails> list4 = bookingPriceDetails;
            ArrayList arrayList4 = new ArrayList(b0.q(list4, i6));
            int i7 = 0;
            for (Object obj2 : list4) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    a0.p();
                    throw null;
                }
                arrayList4.add(new h((PrebookPriceDetails) obj2));
                i7 = i8;
            }
            randomAccess = arrayList4;
        }
        observableArrayList.addAll((Collection) randomAccess);
        if (showHalfCard && !observableArrayList.isEmpty()) {
            z3 = true;
        }
        this.n.f(z3);
        this.p.f(true);
        u1 u1Var = this.D;
        if (u1Var != null) {
            u1Var.e(null);
        }
        y yVar = this.f52179d;
        this.D = n.w(ViewModelKt.getViewModelScope(this), null, null, new BaseIMVariantSelectionVM$listenForCartChanges$1(new z((kotlinx.coroutines.flow.g) yVar.x(), (kotlinx.coroutines.flow.g) yVar.h(), (kotlin.jvm.functions.c) new BaseIMVariantSelectionVM$listenForCartChanges$updates$1(3, null)), this, null), 3);
    }

    public final in.swiggy.android.imCart.data.i S3(IMProductWithAnalytics iMProductWithAnalytics) {
        Boolean bool;
        this.E = iMProductWithAnalytics.getItem();
        this.q.f(iMProductWithAnalytics.getItem().getDisplayName());
        this.f52187l.clear();
        e0 cart = this.f52179d.getCart();
        c0 c0Var = cart instanceof c0 ? (c0) cart : null;
        in.swiggy.android.imCart.data.i iVar = c0Var != null ? c0Var.f52017a : null;
        W3(U3((iVar == null || (bool = iVar.f52270l) == null) ? false : bool.booleanValue()));
        return iVar;
    }

    public String T3(String str) {
        str.getClass();
        return "-";
    }

    public final double U3(boolean z) {
        List<Variation> variations;
        InstamartProduct instamartProduct = this.E;
        double dC = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (instamartProduct != null && (variations = instamartProduct.getVariations()) != null) {
            for (Variation variation : variations) {
                MaxSaverPrice maxSaverPrice = variation.getPrice().getMaxSaverPrice();
                int iW1 = ((in.swiggy.android.imCart.listeners.k) this.G.getF87262a()).W1(variation.getItemId(), variation.getSpinId(), ItemType.SPIN_COLLECTION_ITEM);
                dC += (maxSaverPrice == null || !z) ? in.swiggy.android.imCart.utils.a.c(variation, iW1) : maxSaverPrice.getPrice() * iW1;
            }
        }
        return dC;
    }

    public void V3(IMProductWithAnalytics iMProductWithAnalytics, Boolean bool, String str, ArrayList arrayList, HashMap map) {
        R3(iMProductWithAnalytics, S3(iMProductWithAnalytics), str, bool, arrayList, map, null, null, false);
    }

    public final void W3(double d2) {
        if (d2 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d2 = 0.0d;
        }
        this.F = d2;
        this.s.f("Item Total: ₹" + ((int) d2));
        boolean z = this.y;
        ObservableBoolean observableBoolean = this.t;
        if (z) {
            this.y = false;
            observableBoolean.f(this.F > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        }
        double d3 = this.F;
        ObservableInt observableInt = this.v;
        if (d3 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            observableInt.f(0);
        } else {
            observableBoolean.f(true);
            observableInt.f(this.u);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        n.w(ViewModelKt.getViewModelScope(this), null, null, new BaseIMVariantSelectionVM$init$1(this, null), 3).E(new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 8));
    }
}
