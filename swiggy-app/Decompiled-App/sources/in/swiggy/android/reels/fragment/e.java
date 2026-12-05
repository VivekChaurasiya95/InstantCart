package in.swiggy.android.reels.fragment;

import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.dodineoutwidgets.viewmodels.h;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.pnrscan_kit.l;
import in.swiggy.android.reels.model.i;
import in.swiggy.android.reels.model.m;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.error.s;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.BoltMenuItemEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.home.model.pageconfig.f;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.handlers.a {
    public final LinkedHashMap A;
    public boolean B;
    public final Lazy C;
    public in.swiggy.android.viewmodelfactoryutils.error.e D;
    public final ObservableBoolean E;
    public final in.swiggy.android.doutils.viewmodels.b F;
    public final ObservableBoolean G;
    public final ObservableBoolean H;
    public f I;
    public final MutableLiveData J;
    public final MutableLiveData K;
    public final c L;
    public dagger.a M;
    public d0 N;
    public dagger.b O;
    public final Lazy P;
    public boolean Q;
    public final ObservableArrayList R;
    public final Lazy S;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.imshoppinglist.databinding.f f62456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f62457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f62458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.reels.analytics.b f62459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final h f62460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.reels.usecase.a f62461i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f62462j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f62463k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f62464l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LambdaSubscriber f62465m;
    public final io.reactivex.android.schedulers.e n;
    public final io.reactivex.disposables.a o;
    public boolean p;
    public LambdaSubscriber q;
    public dagger.a r;
    public dagger.b s;
    public dagger.a t;
    public dagger.a u;
    public dagger.a v;
    public int w;
    public boolean x;
    public final Lazy y;
    public String z;

    public e(in.swiggy.android.imshoppinglist.databinding.f fVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, String str, in.swiggy.android.mxn.feature.reels.analytics.b bVar, h hVar, in.swiggy.android.mxn.feature.reels.usecase.a aVar) {
        kVar.getClass();
        cVar.getClass();
        bVar.getClass();
        hVar.getClass();
        aVar.getClass();
        this.f62456d = fVar;
        this.f62457e = cVar;
        this.f62458f = str;
        this.f62459g = bVar;
        this.f62460h = hVar;
        this.f62461i = aVar;
        this.f62462j = true;
        this.n = io.reactivex.android.schedulers.b.a();
        io.reactivex.schedulers.f.f86927c.getClass();
        this.o = new io.reactivex.disposables.a();
        this.p = true;
        this.y = LazyKt.lazy(new c(this, 4));
        this.z = "";
        this.A = new LinkedHashMap();
        this.C = LazyKt.lazy(new l(1));
        this.E = new ObservableBoolean(false);
        this.F = new in.swiggy.android.doutils.viewmodels.b();
        this.G = new ObservableBoolean(false);
        this.H = new ObservableBoolean(false);
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.J = mutableLiveData;
        this.K = mutableLiveData;
        this.L = new c(this, 1);
        this.P = LazyKt.lazy(new c(this, 2));
        this.R = new ObservableArrayList();
        this.S = LazyKt.lazy(new c(this, 3));
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        if (this.f62463k) {
            return;
        }
        R3(i.f62474a);
        Bundle bundle = this.f57508a;
        if (Intrinsics.e(bundle != null ? bundle.getString("business_line") : null, "BUSINESS_LINE_REGULAR") && this.f62464l) {
            LambdaSubscriber lambdaSubscriber = this.f62465m;
            if (lambdaSubscriber != null) {
                LambdaSubscriber lambdaSubscriber2 = lambdaSubscriber.isDisposed() ? null : lambdaSubscriber;
                if (lambdaSubscriber2 != null) {
                    SubscriptionHelper.cancel(lambdaSubscriber2);
                }
            }
            int i2 = io.reactivex.d.f86431a;
            io.reactivex.disposables.b bVarL = io.reactivex.d.q(2L, TimeUnit.SECONDS, io.reactivex.schedulers.f.b).i(this.n).l(new in.swiggy.android.payment.services.eligibility.a(new d(this, 0), 13), new in.swiggy.android.perfkit.perfprofiling.network.a(2, new in.swiggy.android.perfkit.jankstats.i(27)));
            this.f62465m = (LambdaSubscriber) bVarL;
            this.o.b(bVarL);
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.a
    public final void Q0(ListingCardEntity listingCardEntity) {
        int iIntValue;
        String screenName;
        String context;
        Integer position;
        String string;
        String value;
        String string2;
        listingCardEntity.getClass();
        if (!this.f62463k && this.f62462j && (listingCardEntity instanceof BoltMenuItemEntity)) {
            BoltMenuItemEntity boltMenuItemEntity = (BoltMenuItemEntity) listingCardEntity;
            dagger.a aVar = this.v;
            if (aVar == null) {
                Intrinsics.l("cartServiceProvider");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            String str = boltMenuItemEntity.getData().getRestaurant().mId;
            str.getClass();
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartServiceForRestaurant((ICartServiceProvider) obj, str).getCart();
            int iS = cart.S();
            String strG0 = cart.g0();
            strG0.getClass();
            if (StringsKt.T(strG0)) {
                strG0 = null;
            }
            String str2 = "";
            if (strG0 == null && (strG0 = boltMenuItemEntity.getData().getRestaurant().mId) == null) {
                strG0 = "";
            }
            b4();
            LinkedHashMap linkedHashMap = this.A;
            Integer num = (Integer) linkedHashMap.get(strG0);
            int iIntValue2 = 0;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = Intrinsics.e(this.z, strG0) ? this.w : 0;
            }
            if (iIntValue > iS) {
                iIntValue = 0;
            }
            if (StringsKt.T(this.z) && iIntValue > 0) {
                this.z = strG0;
            }
            boolean z = !Intrinsics.e(this.z, strG0) || iIntValue == 0;
            if (z) {
                this.w = 0;
            }
            if (z) {
                iIntValue = 0;
            }
            boolean z2 = iS >= 1 && iIntValue < iS;
            if (z && z2) {
                Bundle bundle = this.f57508a;
                String str3 = (bundle == null || (string2 = bundle.getString("source")) == null) ? "" : string2;
                AnalyticsData analyticsData = boltMenuItemEntity.getAnalyticsData();
                String str4 = (analyticsData == null || (value = analyticsData.getValue()) == null) ? "" : value;
                Bundle bundle2 = this.f57508a;
                String str5 = (bundle2 == null || (string = bundle2.getString("source")) == null) ? "" : string;
                AnalyticsData analyticsData2 = boltMenuItemEntity.getAnalyticsData();
                if (analyticsData2 != null && (position = analyticsData2.getPosition()) != null) {
                    iIntValue2 = position.intValue();
                }
                AnalyticsData analyticsData3 = boltMenuItemEntity.getAnalyticsData();
                String str6 = (analyticsData3 == null || (context = analyticsData3.getContext()) == null) ? "" : context;
                AnalyticsData analyticsData4 = boltMenuItemEntity.getAnalyticsData();
                if (analyticsData4 != null && (screenName = analyticsData4.getScreenName()) != null) {
                    str2 = screenName;
                }
                Bundle bundle3 = this.f57508a;
                String string3 = bundle3 != null ? bundle3.getString("collection_id") : null;
                in.swiggy.android.mxn.feature.reels.analytics.b bVar = this.f62459g;
                bVar.getClass();
                bVar.b.k(new in.swiggy.android.analytics.attribution.b(str2, "collection", string3, (String) null, new in.swiggy.android.analytics.attribution.a(null, null, Integer.valueOf(iIntValue2), null, null, str3, null, null, str4, str5, str6, null, null, null, 14555), 40));
                n.w(ViewModelKt.getViewModelScope(this), null, null, new ReelsViewModel$handleMenuCartItemNavigation$1(this, boltMenuItemEntity, null), 3);
            }
            this.z = strG0;
            this.w = iS;
            if (StringsKt.T(strG0)) {
                return;
            }
            if (iS == 0) {
                linkedHashMap.remove(strG0);
            } else {
                linkedHashMap.put(strG0, Integer.valueOf(iS));
            }
        }
    }

    public final void R3(m mVar) {
        this.J.setValue(new in.swiggy.android.commons.utils.l(mVar));
    }

    public final ObservableArrayList S3() {
        return this.R;
    }

    public final h T3() {
        return this.f62460h;
    }

    public final in.swiggy.android.mxn.feature.reels.analytics.b U3() {
        return this.f62459g;
    }

    public final MutableLiveData V3() {
        return this.K;
    }

    public final boolean W3() {
        return this.E.b;
    }

    public final boolean X3() {
        return this.f62462j && !this.f62463k;
    }

    public final boolean Y3() {
        return this.f62463k;
    }

    public final void Z3() {
        this.Q = true;
        boolean zIsEmpty = this.R.isEmpty();
        if (zIsEmpty) {
            this.E.f(false);
            this.G.f(true);
            R3(in.swiggy.android.reels.model.e.f62470a);
        }
        n.w(ViewModelKt.getViewModelScope(this), null, null, new ReelsViewModel$makeApiCall$1(this, zIsEmpty, null), 3);
    }

    public final void a4(s sVar) {
        sVar.getClass();
        in.swiggy.android.viewmodelfactoryutils.error.e eVar = this.D;
        if (eVar != null) {
            in.swiggy.android.viewmodelfactoryutils.error.e.f(eVar, sVar, new in.swiggy.android.logging.error.a(this.f62458f, ""), null, false, 12);
        }
        Bundle bundle = this.f57508a;
        boolean zE = Intrinsics.e(bundle != null ? bundle.getString("business_line") : null, "BUSINESS_LINE_REGULAR");
        in.swiggy.android.doutils.viewmodels.b bVar = this.F;
        if (zE || ((in.swiggy.android.commons.utils.contextservice.b) this.f62457e).J()) {
            bVar.R3();
        } else {
            d0 d0Var = this.N;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            bVar.T3(d0Var.i(), new c(this, 0));
        }
        this.E.f(true);
        R3(in.swiggy.android.reels.model.c.f62468a);
    }

    public final void b4() {
        if (this.B) {
            return;
        }
        dagger.a aVar = this.v;
        if (aVar == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        for (MroCartEntry mroCartEntry : ((ICartServiceProvider) aVar.get()).getActiveCartEntries()) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = mroCartEntry.getCart();
            String restaurantId = mroCartEntry.getContext().getRestaurantId();
            if (StringsKt.T(restaurantId)) {
                restaurantId = null;
            }
            if (restaurantId != null) {
                this.A.put(restaurantId, Integer.valueOf(cart.S()));
            }
        }
        this.B = true;
    }

    public final void c4(boolean z) {
        this.p = z;
    }

    public final void d4(boolean z) {
        this.f62462j = z;
    }

    public final void e4(boolean z) {
        this.f62463k = z;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        Z3();
        in.swiggy.android.viewmodelfactoryutils.error.e eVar = new in.swiggy.android.viewmodelfactoryutils.error.e((in.swiggy.android.viewmodelfactoryutils.f) this.C.getF87262a(), (Function0) null, new ReelsViewModel$init$1(0, this, e.class, "makeApiCall", "makeApiCall()V", 0), this.f62458f);
        this.D = eVar;
        dagger.b bVar = this.s;
        if (bVar == null) {
            Intrinsics.l("errorVmFactoryMembersInjector");
            throw null;
        }
        bVar.injectMembers(eVar);
        b4();
    }

    public final String j() {
        return this.f62458f;
    }
}
