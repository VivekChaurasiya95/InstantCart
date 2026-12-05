package in.swiggy.android.mvvm.viewmodels;

import android.text.SpannableString;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.repositories.cart.services.MroCartScope;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.CartOrderabilityNudgeBanner;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.android.tejas.oldapi.models.cart.v0;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
public class k extends in.swiggy.android.base.h implements in.swiggy.android.repositories.cart.interfaces.a {
    public static final /* synthetic */ int u2 = 0;
    public final ObservableField A;
    public final ObservableBoolean A0;
    public LambdaSubscriber A1;
    public final ObservableField B;
    public final ObservableField C;
    public final ObservableBoolean C0;
    public ConsumerSingleObserver C1;
    public final ObservableField D;
    public final ObservableField E;
    public final ObservableField F;
    public final ObservableInt G;
    public final ObservableBoolean H;
    public final ObservableField I;
    public final ObservableBoolean J;
    public final ObservableFloat K;
    public final ObservableInt L;
    public final ObservableField M;
    public final ObservableInt N;
    public final ObservableInt O;
    public final ObservableFloat P;
    public final ObservableBoolean Q;
    public final ObservableInt R;
    public final ObservableBoolean S;
    public final ObservableBoolean T;
    public LambdaSubscriber T1;
    public final ObservableBoolean U;
    public LambdaSubscriber U1;
    public final ObservableInt V;
    public ICartService V1;
    public final ObservableInt W;
    public ICartService W1;
    public final ObservableInt X;
    public ICartServiceProvider X1;
    public final ObservableInt Y;
    public String Y1;
    public final ObservableInt Z;
    public String Z1;
    public final ObservableBoolean a2;
    public final ObservableBoolean b2;
    public final ObservableInt c0;
    public final ObservableBoolean c1;
    public final ObservableBoolean c2;
    public final ObservableInt d2;
    public Restaurant e1;
    public final ObservableBoolean e2;
    public final ObservableInt f2;
    public final in.swiggy.android.cartkit.interfaces.b g1;
    public final ObservableField g2;
    public FlowContext h2;
    public in.swiggy.android.menupage.viewmodel.i i2;
    public in.swiggy.android.commonapp.navigator.e j2;
    public in.swiggy.grouporder.a k2;
    public final in.swiggy.android.tejas.feature.relevance.b l2;
    public IFeatureFlags m2;
    public in.swiggy.android.commons.utils.a n2;
    public final Lazy o2;
    public final ObservableInt p0;
    public final io.reactivex.disposables.a p1;
    public final Lazy p2;
    public final Lazy q2;
    public final Lazy r2;
    public final i s2;
    public in.swiggy.android.menupage.viewmodel.l t2;
    public final ObservableBoolean v;
    public final ObservableInt w;
    public final ObservableField x;
    public final in.swiggy.android.menupage.service.b x1;
    public final ObservableField y;
    public final io.reactivex.processors.c y1;
    public final ObservableField z;

    public k(in.swiggy.android.cartkit.interfaces.b bVar, io.reactivex.disposables.a aVar, in.swiggy.android.menupage.service.b bVar2, in.swiggy.android.tejas.feature.relevance.b bVar3) {
        bVar.getClass();
        aVar.getClass();
        final int i2 = 0;
        this.v = new ObservableBoolean(false);
        this.w = new ObservableInt();
        this.x = new ObservableField();
        this.y = new ObservableField();
        this.z = new ObservableField();
        this.A = new ObservableField("");
        this.B = new ObservableField("");
        this.C = new ObservableField("");
        this.D = new ObservableField("");
        this.E = new ObservableField("");
        this.F = new ObservableField("");
        this.G = new ObservableInt(0);
        this.H = new ObservableBoolean(false);
        this.I = new ObservableField("");
        this.J = new ObservableBoolean(false);
        this.K = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.L = new ObservableInt();
        this.M = new ObservableField(Boolean.FALSE);
        this.N = new ObservableInt();
        this.O = new ObservableInt();
        this.P = new ObservableFloat();
        this.Q = new ObservableBoolean(false);
        this.R = new ObservableInt(in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark);
        this.S = new ObservableBoolean(false);
        this.T = new ObservableBoolean(false);
        this.U = new ObservableBoolean(false);
        this.V = new ObservableInt();
        this.W = new ObservableInt();
        this.X = new ObservableInt();
        this.Y = new ObservableInt();
        this.Z = new ObservableInt();
        this.c0 = new ObservableInt();
        this.p0 = new ObservableInt();
        this.A0 = new ObservableBoolean(false);
        this.C0 = new ObservableBoolean(false);
        this.c1 = new ObservableBoolean(false);
        this.y1 = new io.reactivex.processors.c();
        this.a2 = new ObservableBoolean(false);
        this.b2 = new ObservableBoolean(false);
        this.c2 = new ObservableBoolean(false);
        this.d2 = new ObservableInt(in.swiggy.android.dls.g.slateAlpha92);
        this.e2 = new ObservableBoolean(false);
        this.f2 = new ObservableInt();
        this.g2 = new ObservableField();
        this.o2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.viewmodels.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zO;
                int i3 = i2;
                k kVar = this.b;
                switch (i3) {
                    case 0:
                        zO = com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) kVar.g4()).b("menu_crouton_discounted_price_visiblity", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
                        break;
                    case 1:
                        zO = com.facebook.appevents.j.O(kVar.o4().getValue("wp_menu_progress_bar_cache_for_all_users"), true);
                        break;
                    case 2:
                        zO = com.facebook.appevents.j.O(kVar.o4().getValue("wp_menu_non_discounted_amount_for_nudge"), true);
                        break;
                    default:
                        zO = com.facebook.appevents.j.O(kVar.o4().getValue("wp_menu_progress_bar_refresh_on_resume"), true);
                        break;
                }
                return Boolean.valueOf(zO);
            }
        });
        final int i3 = 1;
        this.p2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.viewmodels.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zO;
                int i4 = i3;
                k kVar = this.b;
                switch (i4) {
                    case 0:
                        zO = com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) kVar.g4()).b("menu_crouton_discounted_price_visiblity", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
                        break;
                    case 1:
                        zO = com.facebook.appevents.j.O(kVar.o4().getValue("wp_menu_progress_bar_cache_for_all_users"), true);
                        break;
                    case 2:
                        zO = com.facebook.appevents.j.O(kVar.o4().getValue("wp_menu_non_discounted_amount_for_nudge"), true);
                        break;
                    default:
                        zO = com.facebook.appevents.j.O(kVar.o4().getValue("wp_menu_progress_bar_refresh_on_resume"), true);
                        break;
                }
                return Boolean.valueOf(zO);
            }
        });
        final int i4 = 2;
        this.q2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.viewmodels.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zO;
                int i5 = i4;
                k kVar = this.b;
                switch (i5) {
                    case 0:
                        zO = com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) kVar.g4()).b("menu_crouton_discounted_price_visiblity", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
                        break;
                    case 1:
                        zO = com.facebook.appevents.j.O(kVar.o4().getValue("wp_menu_progress_bar_cache_for_all_users"), true);
                        break;
                    case 2:
                        zO = com.facebook.appevents.j.O(kVar.o4().getValue("wp_menu_non_discounted_amount_for_nudge"), true);
                        break;
                    default:
                        zO = com.facebook.appevents.j.O(kVar.o4().getValue("wp_menu_progress_bar_refresh_on_resume"), true);
                        break;
                }
                return Boolean.valueOf(zO);
            }
        });
        final int i5 = 3;
        this.r2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.viewmodels.h
            public final /* synthetic */ k b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                boolean zO;
                int i6 = i5;
                k kVar = this.b;
                switch (i6) {
                    case 0:
                        zO = com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) kVar.g4()).b("menu_crouton_discounted_price_visiblity", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
                        break;
                    case 1:
                        zO = com.facebook.appevents.j.O(kVar.o4().getValue("wp_menu_progress_bar_cache_for_all_users"), true);
                        break;
                    case 2:
                        zO = com.facebook.appevents.j.O(kVar.o4().getValue("wp_menu_non_discounted_amount_for_nudge"), true);
                        break;
                    default:
                        zO = com.facebook.appevents.j.O(kVar.o4().getValue("wp_menu_progress_bar_refresh_on_resume"), true);
                        break;
                }
                return Boolean.valueOf(zO);
            }
        });
        this.s2 = new i(this, i2);
        this.g1 = bVar;
        this.p1 = aVar;
        this.x1 = bVar2;
        this.l2 = bVar3;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    public static void G4(k kVar, String str, List list, int i2) {
        double dI0;
        String str2 = (i2 & 2) != 0 ? "-" : "checkout-all";
        boolean z = (i2 & 4) == 0;
        if ((i2 & 8) != 0) {
            list = kVar.m4();
            if (!z4(list)) {
                list = null;
            }
            if (list == null) {
                list = EmptyList.f87280a;
            }
        }
        kVar.getClass();
        if (list.size() <= 1) {
            return;
        }
        MroCartScope mroCartScopeFromScopeValue = MroCartScope.INSTANCE.fromScopeValue(((MroCartEntry) CollectionsKt.U(list)).getContext().getScope());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = list.iterator();
        double d2 = 0.0d;
        while (it.hasNext()) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((MroCartEntry) it.next()).getCart();
            v0 v0VarJ0 = cart.j0();
            if (v0VarJ0 != null) {
                double d3 = v0VarJ0.mOrderTotal;
                Double dValueOf = Double.valueOf(d3);
                if (d3 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    dValueOf = null;
                }
                if (dValueOf != null) {
                    dI0 = dValueOf.doubleValue();
                } else {
                    dI0 = cart.i0();
                }
            } else {
                dI0 = cart.i0();
            }
            d2 += dI0;
        }
        kotlinx.serialization.json.d0 d0VarB = kotlinx.serialization.json.m.b(Double.valueOf(d2));
        d0VarB.getClass();
        in.swiggy.android.analytics.gtm.c cVarF = kVar.b4().f(9999, "menu", str, str2, com.swiggy.gandalf.widgets.v2.h.r(linkedHashMap));
        if (z) {
            kVar.b4().a(cVarF);
        } else {
            kVar.b4().d(cVarF);
        }
    }

    public static boolean z4(List list) {
        MroCartContext context;
        MroCartEntry mroCartEntry = (MroCartEntry) CollectionsKt.firstOrNull(list);
        String scope = (mroCartEntry == null || (context = mroCartEntry.getContext()) == null) ? null : context.getScope();
        if (list.size() <= 1) {
            return false;
        }
        MroCartScope.Companion companion = MroCartScope.INSTANCE;
        return companion.fromScopeValue(scope) == MroCartScope.MRO || companion.fromScopeValue(scope) == MroCartScope.AIP;
    }

    public final void A4() {
        String name;
        List offerNudgePresentationInfo;
        OfferNudgePresentationInfo offerNudgePresentationInfo2;
        Integer progress;
        List offerNudgePresentationInfo3;
        OfferNudgePresentationInfo offerNudgePresentationInfo4;
        try {
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarK4 = k4();
            in.swiggy.android.menupage.service.b bVar = this.x1;
            if (bVar != null) {
                bVar.l();
            }
            q4();
            in.swiggy.android.commonapp.navigator.e.L();
            q4();
            NudgeOfferDetails nudgeOfferDetailsE = in.swiggy.android.commonapp.navigator.e.e(a4());
            q4();
            if (!in.swiggy.android.commonapp.navigator.e.P(nudgeOfferDetailsE, this.e1, d4(), a4(), ((Boolean) this.p2.getF87262a()).booleanValue())) {
                a4().edit().remove("MenuProgressBarCacheData").apply();
                return;
            }
            if (nudgeOfferDetailsE != null) {
                nudgeOfferDetailsE.i(true);
            }
            if (nudgeOfferDetailsE != null && (offerNudgePresentationInfo = nudgeOfferDetailsE.getOfferNudgePresentationInfo()) != null && (offerNudgePresentationInfo2 = (OfferNudgePresentationInfo) offerNudgePresentationInfo.get(0)) != null && (progress = offerNudgePresentationInfo2.getProgress()) != null && progress.intValue() == 100 && (offerNudgePresentationInfo3 = nudgeOfferDetailsE.getOfferNudgePresentationInfo()) != null && (offerNudgePresentationInfo4 = (OfferNudgePresentationInfo) offerNudgePresentationInfo3.get(0)) != null) {
                offerNudgePresentationInfo4.j(false);
            }
            List offerNudgePresentationInfo5 = nudgeOfferDetailsE != null ? nudgeOfferDetailsE.getOfferNudgePresentationInfo() : null;
            if (offerNudgePresentationInfo5 == null || offerNudgePresentationInfo5.isEmpty() || Intrinsics.e(nudgeOfferDetailsE, new NudgeOfferDetails(null, null, false, null, 63)) || bVar == null) {
                return;
            }
            bVar.q(nudgeOfferDetailsE, aVarK4 != null ? aVarK4.g0() : null);
        } catch (Exception e2) {
            if (getClass().isAnonymousClass()) {
                name = getClass().getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = getClass().getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.e(name, e2.toString());
        }
    }

    public final void B4() {
        ICartServiceProvider iCartServiceProvider = this.X1;
        if (iCartServiceProvider != null && this.U1 == null) {
            io.reactivex.disposables.b bVarL = iCartServiceProvider.subscribeActiveCartEntries().i(io.reactivex.android.schedulers.b.a()).l(new f(7, new g(this, 4)), new f(8, new g(this, 5)));
            this.U1 = (LambdaSubscriber) bVarL;
            this.p1.b(bVarL);
        }
    }

    public final void C4() {
        ICartService iCartServiceL4 = l4();
        ICartService iCartService = this.V1;
        if (iCartService == iCartServiceL4) {
            return;
        }
        if (iCartService != null) {
            iCartService.removeOnCartChangedListener(this);
        }
        LambdaSubscriber lambdaSubscriber = this.T1;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        iCartServiceL4.setOnCartChangedListener(this);
        io.reactivex.disposables.b bVarL = iCartServiceL4.subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new f(0, new g(this, 6)), new f(1, new g(this, 0)));
        this.T1 = (LambdaSubscriber) bVarL;
        this.p1.b(bVarL);
        this.V1 = iCartServiceL4;
    }

    public final void D4() {
        ObservableBoolean observableBoolean = this.b2;
        observableBoolean.f(false);
        if (i4()) {
            observableBoolean.f(true);
            return;
        }
        ICartService iCartServiceL4 = l4();
        Restaurant restaurant = this.e1;
        in.swiggy.android.discovery.b.D(restaurant != null ? restaurant.mId : null, new in.swiggy.android.dls.span.d(26, iCartServiceL4, this));
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarK4 = k4();
        if (aVarK4 == null || in.swiggy.android.feature.egregiouscart.d.p0(a4(), aVarK4, this.g1)) {
            return;
        }
        String strG0 = aVarK4.g0();
        if (strG0 != null) {
            if (StringsKt.T(strG0)) {
                strG0 = null;
            }
            if (strG0 != null) {
                List listC = kotlin.collections.z.c(strG0);
                ICartServiceProvider iCartServiceProvider = this.X1;
                if (iCartServiceProvider != null) {
                    ICartServiceProvider.retainSelectedRestaurantIds$default(iCartServiceProvider, null, listC, 1, null);
                }
            }
        }
        K4();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b4 A[Catch: Exception -> 0x0023, TryCatch #0 {Exception -> 0x0023, blocks: (B:3:0x0009, B:6:0x001e, B:10:0x0027, B:12:0x002f, B:14:0x0033, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:22:0x0045, B:24:0x004b, B:32:0x0064, B:36:0x006c, B:38:0x0074, B:39:0x0077, B:41:0x00a1, B:43:0x00b4, B:45:0x00b9, B:46:0x00c0, B:104:0x01e2, B:48:0x00d8, B:51:0x00de, B:53:0x00e7, B:55:0x00f4, B:57:0x00f9, B:58:0x0100, B:59:0x0116, B:62:0x011c, B:66:0x0126, B:68:0x012a, B:71:0x0130, B:73:0x0136, B:75:0x013c, B:77:0x014a, B:79:0x0152, B:80:0x0155, B:82:0x0162, B:83:0x0177, B:84:0x018c, B:85:0x0190, B:88:0x0196, B:92:0x01a0, B:94:0x01a4, B:97:0x01aa, B:98:0x01ae, B:100:0x01b4, B:102:0x01bc, B:103:0x01bf, B:26:0x004f), top: B:118:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:102:0x01bc A[Catch: Exception -> 0x0023, TryCatch #0 {Exception -> 0x0023, blocks: (B:3:0x0009, B:6:0x001e, B:10:0x0027, B:12:0x002f, B:14:0x0033, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:22:0x0045, B:24:0x004b, B:32:0x0064, B:36:0x006c, B:38:0x0074, B:39:0x0077, B:41:0x00a1, B:43:0x00b4, B:45:0x00b9, B:46:0x00c0, B:104:0x01e2, B:48:0x00d8, B:51:0x00de, B:53:0x00e7, B:55:0x00f4, B:57:0x00f9, B:58:0x0100, B:59:0x0116, B:62:0x011c, B:66:0x0126, B:68:0x012a, B:71:0x0130, B:73:0x0136, B:75:0x013c, B:77:0x014a, B:79:0x0152, B:80:0x0155, B:82:0x0162, B:83:0x0177, B:84:0x018c, B:85:0x0190, B:88:0x0196, B:92:0x01a0, B:94:0x01a4, B:97:0x01aa, B:98:0x01ae, B:100:0x01b4, B:102:0x01bc, B:103:0x01bf, B:26:0x004f), top: B:118:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x004f A[Catch: Exception -> 0x0023, TRY_LEAVE, TryCatch #0 {Exception -> 0x0023, blocks: (B:3:0x0009, B:6:0x001e, B:10:0x0027, B:12:0x002f, B:14:0x0033, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:22:0x0045, B:24:0x004b, B:32:0x0064, B:36:0x006c, B:38:0x0074, B:39:0x0077, B:41:0x00a1, B:43:0x00b4, B:45:0x00b9, B:46:0x00c0, B:104:0x01e2, B:48:0x00d8, B:51:0x00de, B:53:0x00e7, B:55:0x00f4, B:57:0x00f9, B:58:0x0100, B:59:0x0116, B:62:0x011c, B:66:0x0126, B:68:0x012a, B:71:0x0130, B:73:0x0136, B:75:0x013c, B:77:0x014a, B:79:0x0152, B:80:0x0155, B:82:0x0162, B:83:0x0177, B:84:0x018c, B:85:0x0190, B:88:0x0196, B:92:0x01a0, B:94:0x01a4, B:97:0x01aa, B:98:0x01ae, B:100:0x01b4, B:102:0x01bc, B:103:0x01bf, B:26:0x004f), top: B:118:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0190 A[Catch: Exception -> 0x0023, TryCatch #0 {Exception -> 0x0023, blocks: (B:3:0x0009, B:6:0x001e, B:10:0x0027, B:12:0x002f, B:14:0x0033, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:22:0x0045, B:24:0x004b, B:32:0x0064, B:36:0x006c, B:38:0x0074, B:39:0x0077, B:41:0x00a1, B:43:0x00b4, B:45:0x00b9, B:46:0x00c0, B:104:0x01e2, B:48:0x00d8, B:51:0x00de, B:53:0x00e7, B:55:0x00f4, B:57:0x00f9, B:58:0x0100, B:59:0x0116, B:62:0x011c, B:66:0x0126, B:68:0x012a, B:71:0x0130, B:73:0x0136, B:75:0x013c, B:77:0x014a, B:79:0x0152, B:80:0x0155, B:82:0x0162, B:83:0x0177, B:84:0x018c, B:85:0x0190, B:88:0x0196, B:92:0x01a0, B:94:0x01a4, B:97:0x01aa, B:98:0x01ae, B:100:0x01b4, B:102:0x01bc, B:103:0x01bf, B:26:0x004f), top: B:118:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0196 A[Catch: Exception -> 0x0023, TryCatch #0 {Exception -> 0x0023, blocks: (B:3:0x0009, B:6:0x001e, B:10:0x0027, B:12:0x002f, B:14:0x0033, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:22:0x0045, B:24:0x004b, B:32:0x0064, B:36:0x006c, B:38:0x0074, B:39:0x0077, B:41:0x00a1, B:43:0x00b4, B:45:0x00b9, B:46:0x00c0, B:104:0x01e2, B:48:0x00d8, B:51:0x00de, B:53:0x00e7, B:55:0x00f4, B:57:0x00f9, B:58:0x0100, B:59:0x0116, B:62:0x011c, B:66:0x0126, B:68:0x012a, B:71:0x0130, B:73:0x0136, B:75:0x013c, B:77:0x014a, B:79:0x0152, B:80:0x0155, B:82:0x0162, B:83:0x0177, B:84:0x018c, B:85:0x0190, B:88:0x0196, B:92:0x01a0, B:94:0x01a4, B:97:0x01aa, B:98:0x01ae, B:100:0x01b4, B:102:0x01bc, B:103:0x01bf, B:26:0x004f), top: B:118:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x019b  */
    /* JADX WARN: Code duplicated, block: B:91:0x019e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x01a4 A[Catch: Exception -> 0x0023, TryCatch #0 {Exception -> 0x0023, blocks: (B:3:0x0009, B:6:0x001e, B:10:0x0027, B:12:0x002f, B:14:0x0033, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:22:0x0045, B:24:0x004b, B:32:0x0064, B:36:0x006c, B:38:0x0074, B:39:0x0077, B:41:0x00a1, B:43:0x00b4, B:45:0x00b9, B:46:0x00c0, B:104:0x01e2, B:48:0x00d8, B:51:0x00de, B:53:0x00e7, B:55:0x00f4, B:57:0x00f9, B:58:0x0100, B:59:0x0116, B:62:0x011c, B:66:0x0126, B:68:0x012a, B:71:0x0130, B:73:0x0136, B:75:0x013c, B:77:0x014a, B:79:0x0152, B:80:0x0155, B:82:0x0162, B:83:0x0177, B:84:0x018c, B:85:0x0190, B:88:0x0196, B:92:0x01a0, B:94:0x01a4, B:97:0x01aa, B:98:0x01ae, B:100:0x01b4, B:102:0x01bc, B:103:0x01bf, B:26:0x004f), top: B:118:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:97:0x01aa A[Catch: Exception -> 0x0023, TryCatch #0 {Exception -> 0x0023, blocks: (B:3:0x0009, B:6:0x001e, B:10:0x0027, B:12:0x002f, B:14:0x0033, B:16:0x0039, B:18:0x003d, B:20:0x0041, B:22:0x0045, B:24:0x004b, B:32:0x0064, B:36:0x006c, B:38:0x0074, B:39:0x0077, B:41:0x00a1, B:43:0x00b4, B:45:0x00b9, B:46:0x00c0, B:104:0x01e2, B:48:0x00d8, B:51:0x00de, B:53:0x00e7, B:55:0x00f4, B:57:0x00f9, B:58:0x0100, B:59:0x0116, B:62:0x011c, B:66:0x0126, B:68:0x012a, B:71:0x0130, B:73:0x0136, B:75:0x013c, B:77:0x014a, B:79:0x0152, B:80:0x0155, B:82:0x0162, B:83:0x0177, B:84:0x018c, B:85:0x0190, B:88:0x0196, B:92:0x01a0, B:94:0x01a4, B:97:0x01aa, B:98:0x01ae, B:100:0x01b4, B:102:0x01bc, B:103:0x01bf, B:26:0x004f), top: B:118:0x0009 }] */
    public final void E4(boolean z) {
        String name;
        boolean z2;
        int iD;
        Restaurant restaurant;
        String str;
        Relevance relevance;
        Relevance relevance2;
        ObservableFloat observableFloat = this.P;
        ObservableFloat observableFloat2 = this.K;
        try {
            C4();
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarK4 = k4();
            boolean z3 = a4().getBoolean("CART_CHANGED", false);
            ObservableBoolean observableBoolean = this.C0;
            in.swiggy.android.menupage.service.b bVar = this.x1;
            observableBoolean.f(bVar != null ? bVar.a() : false);
            Restaurant restaurant2 = this.e1;
            if (((restaurant2 == null || (relevance2 = restaurant2.relevance) == null) ? null : relevance2.getType()) != RelevanceType.MENU_ITEM_CART_UPDATE) {
                Restaurant restaurant3 = this.e1;
                if (((restaurant3 == null || (relevance = restaurant3.relevance) == null) ? null : relevance.getType()) != RelevanceType.MENU_CART_REJECT_AND_MENU_PROGRESS_BAR) {
                    z2 = false;
                } else if (in.swiggy.android.feature.egregiouscart.d.K(a4()).getIsEnabled()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            } else if (in.swiggy.android.feature.egregiouscart.d.K(a4()).getIsEnabled()) {
                z2 = true;
            } else {
                z2 = false;
            }
            io.reactivex.processors.c cVar = this.y1;
            if (z3 && this.e1 != null && z2 && z) {
                q4();
                in.swiggy.android.commonapp.navigator.e.L();
                if (bVar != null) {
                    bVar.l();
                }
                q4();
                NudgeOfferDetails nudgeOfferDetailsE = in.swiggy.android.commonapp.navigator.e.e(a4());
                q4();
                if (!in.swiggy.android.commonapp.navigator.e.P(nudgeOfferDetailsE, this.e1, d4(), a4(), ((Boolean) this.p2.getF87262a()).booleanValue())) {
                    a4().edit().remove("MenuProgressBarCacheData").apply();
                }
                if (nudgeOfferDetailsE != null) {
                    nudgeOfferDetailsE.j();
                }
                if (nudgeOfferDetailsE != null) {
                    in.swiggy.android.feature.egregiouscart.d.m0(nudgeOfferDetailsE, a4());
                }
                a4().edit().remove("CART_CHANGED").apply();
                cVar.onNext(Boolean.TRUE);
            } else if (z3 && this.e1 != null && z2) {
                q4();
                if (in.swiggy.android.commonapp.navigator.e.u()) {
                    q4();
                    NudgeOfferDetails nudgeOfferDetailsE2 = in.swiggy.android.commonapp.navigator.e.e(a4());
                    if (nudgeOfferDetailsE2 != null) {
                        nudgeOfferDetailsE2.j();
                    }
                    if (nudgeOfferDetailsE2 != null) {
                        in.swiggy.android.feature.egregiouscart.d.m0(nudgeOfferDetailsE2, a4());
                    }
                }
                a4().edit().remove("CART_CHANGED").apply();
                cVar.onNext(Boolean.TRUE);
            } else if (this.e1 != null) {
                if ((aVarK4 != null ? aVarK4.d() : 0) > 0 && z) {
                    Restaurant restaurant4 = this.e1;
                    if (Intrinsics.e(restaurant4 != null ? restaurant4.mId : null, aVarK4 != null ? aVarK4.g0() : null)) {
                        if (((Boolean) this.r2.getF87262a()).booleanValue()) {
                            q4();
                            in.swiggy.android.commonapp.navigator.e.L();
                            if (bVar != null) {
                                bVar.l();
                            }
                            q4();
                            NudgeOfferDetails nudgeOfferDetailsE3 = in.swiggy.android.commonapp.navigator.e.e(a4());
                            if (nudgeOfferDetailsE3 != null) {
                                in.swiggy.android.feature.egregiouscart.d.m0(new NudgeOfferDetails(null, nudgeOfferDetailsE3.getNudgeOffersMeta(), false, null, 61), a4());
                            }
                            a4().edit().remove("CART_CHANGED").apply();
                            cVar.onNext(Boolean.TRUE);
                        } else {
                            A4();
                        }
                    } else if (this.e1 != null) {
                        if (aVarK4 != null) {
                            iD = aVarK4.d();
                        } else {
                            iD = 0;
                        }
                        if (iD > 0) {
                            restaurant = this.e1;
                            if (restaurant != null) {
                                str = restaurant.mId;
                            } else {
                                str = null;
                            }
                            if (!Intrinsics.e(str, aVarK4 != null ? aVarK4.g0() : null)) {
                                q4();
                                in.swiggy.android.commonapp.navigator.e.L();
                                if (bVar != null) {
                                    bVar.l();
                                }
                                observableFloat2.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                observableFloat2.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_88dp));
                                observableFloat.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_88dp));
                            }
                        }
                    }
                } else if (this.e1 != null) {
                    if (aVarK4 != null) {
                        iD = aVarK4.d();
                    } else {
                        iD = 0;
                    }
                    if (iD > 0) {
                        restaurant = this.e1;
                        if (restaurant != null) {
                            str = restaurant.mId;
                        } else {
                            str = null;
                        }
                        if (!Intrinsics.e(str, aVarK4 != null ? aVarK4.g0() : null)) {
                            q4();
                            in.swiggy.android.commonapp.navigator.e.L();
                            if (bVar != null) {
                                bVar.l();
                            }
                            observableFloat2.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            observableFloat2.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_88dp));
                            observableFloat.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_88dp));
                        }
                    }
                }
            } else if (this.e1 != null) {
                if (aVarK4 != null) {
                    iD = aVarK4.d();
                } else {
                    iD = 0;
                }
                if (iD > 0 && z) {
                    restaurant = this.e1;
                    if (restaurant != null) {
                        str = restaurant.mId;
                    } else {
                        str = null;
                    }
                    if (!Intrinsics.e(str, aVarK4 != null ? aVarK4.g0() : null)) {
                        q4();
                        in.swiggy.android.commonapp.navigator.e.L();
                        if (bVar != null) {
                            bVar.l();
                        }
                        observableFloat2.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        observableFloat2.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_88dp));
                        observableFloat.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_88dp));
                    }
                }
            }
            I4();
        } catch (Exception e2) {
            if (getClass().isAnonymousClass()) {
                name = getClass().getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = getClass().getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.e(name, e2.toString());
        }
    }

    public final void F4() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarK4 = k4();
        ObservableBoolean observableBoolean = this.v;
        if (aVarK4 == null) {
            observableBoolean.f(false);
            this.H.f(false);
            this.Y1 = null;
            this.Z1 = null;
            this.G.f(0);
            this.E.f("");
            this.F.f("");
            y4(false);
            return;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarK5 = k4();
        boolean z = aVarK5 != null && aVarK5.u() == com.facebook.appevents.f.b;
        if ((aVarK5 == null || !aVarK5.isEmpty()) && z) {
            H4();
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new CartFabViewModel$whenCartNotNull$1(this, null), 3);
            y4(true);
        } else {
            observableBoolean.f(false);
            this.Y1 = null;
            this.Z1 = null;
            y4(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d7  */
    public void H4() {
        String strF;
        Restaurant restaurant;
        m0 m0VarO;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarK4 = k4();
        ICartService iCartServiceL4 = l4();
        List listM4 = m4();
        List list = z4(listM4) ? listM4 : null;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        List list2 = listM4;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((MroCartEntry) it.next()).getCart());
        }
        int size = arrayList.size();
        int iD = aVarK4 != null ? aVarK4.d() : 0;
        this.G.f(size);
        this.H.f(size > 1);
        if (listM4.size() != 1) {
            this.Y1 = null;
        }
        if (list.size() <= 1) {
            list = null;
        }
        if ((list != null ? CollectionsKt.b0(list, CLConstants.SALT_DELIMETER, null, null, new in.swiggy.android.menupage.viewmodel.q(10), 30) : null) == null) {
            this.Z1 = null;
        }
        this.E.f(iD + f4().j(in.swiggy.android.foodcommons.g.cart_crouton_item, iD));
        if (aVarK4 == null || (strF = aVarK4.f0()) == null) {
            if (aVarK4 != null || (m0VarO = aVarK4.o()) == null) {
                strF = null;
            } else {
                strF = m0VarO.f();
            }
            if (strF == null) {
                restaurant = this.e1;
                if (restaurant != null) {
                    strF = restaurant.mName;
                } else {
                    strF = null;
                }
                if (strF == null) {
                    strF = "";
                }
            }
        } else {
            if (StringsKt.T(strF)) {
                strF = null;
            }
            if (strF == null) {
                if (aVarK4 != null) {
                    strF = null;
                } else {
                    strF = null;
                }
                if (strF == null) {
                    restaurant = this.e1;
                    if (restaurant != null) {
                        strF = restaurant.mName;
                    } else {
                        strF = null;
                    }
                    if (strF == null) {
                        strF = "";
                    }
                }
            }
        }
        this.F.f(strF);
        this.I.f(f4().getString(in.swiggy.android.foodcommons.i.cart_crouton_view_cart_v4));
        SpannableString spannableString = new SpannableString("");
        double dX = aVarK4 != null ? aVarK4.X() : 0.0d;
        int iD2 = aVarK4 != null ? aVarK4.d() : 0;
        ObservableField observableField = this.z;
        ObservableField observableField2 = this.y;
        ObservableField observableField3 = this.x;
        if (iD2 <= 0) {
            observableField3.f(f4().getString(in.swiggy.android.foodcommons.i.cart_crouton_no_items_added_yet));
            observableField2.f("");
            observableField.f(spannableString.toString());
        } else {
            observableField3.f(String.valueOf(aVarK4 != null ? aVarK4.d() : 0));
            ObservableBoolean observableBoolean = this.A0;
            observableBoolean.f(false);
            double dI0 = aVarK4 != null ? aVarK4.i0() : 0.0d;
            if (iCartServiceL4.getIsFromReorder().booleanValue()) {
                dI0 = h4();
            }
            if (dI0 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                String strQ = in.swiggy.android.dish.dishviewmodels.s.q(dI0);
                if (kotlin.text.x.q(aVarK4 != null ? aVarK4.n() : null, "FinalPrice", true) && dX > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    spannableString = in.swiggy.android.widget.instamart.item.kit.marker.c.C(this, in.swiggy.android.dish.dishviewmodels.s.q(dI0 + dX), strQ);
                } else if (dX > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    spannableString = in.swiggy.android.widget.instamart.item.kit.marker.c.C(this, strQ, in.swiggy.android.dish.dishviewmodels.s.q(dI0 - dX));
                } else {
                    spannableString = new SpannableString(strQ);
                    this.A.f("");
                }
            }
            if (observableBoolean.b) {
                observableField2.f(f4().j(in.swiggy.android.foodcommons.g.cart_crouton_item, aVarK4 != null ? aVarK4.d() : 0));
            } else {
                observableField2.f(f4().j(in.swiggy.android.foodcommons.g.cart_crouton_item_with_added, aVarK4 != null ? aVarK4.d() : 0));
            }
            observableField.f(spannableString.toString());
        }
        j4();
    }

    public final void I4() {
        String name;
        try {
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarK4 = k4();
            boolean zJ4 = J4();
            ObservableInt observableInt = this.p0;
            ObservableInt observableInt2 = this.c0;
            ObservableInt observableInt3 = this.Z;
            ObservableInt observableInt4 = this.Y;
            ObservableInt observableInt5 = this.X;
            ObservableInt observableInt6 = this.W;
            ObservableInt observableInt7 = this.V;
            ObservableBoolean observableBoolean = this.S;
            ObservableBoolean observableBoolean2 = this.U;
            if (!zJ4) {
                observableBoolean2.f(false);
                observableBoolean.f(w4(false));
                observableInt7.f(f4().a(in.swiggy.android.commonsui.ui.f.transparent));
                observableInt6.f(f4().n(in.swiggy.android.dls.h.spacing_x_small));
                observableInt5.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                observableInt4.f(f4().n(in.swiggy.android.dls.h.spacing_large));
                observableInt3.f(s4());
                observableInt2.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                observableInt.f(f4().n(in.swiggy.android.dls.h.spacing_large));
                return;
            }
            boolean z = true;
            observableBoolean2.f(true);
            if ((aVarK4 != null ? aVarK4.d() : 0) <= 0) {
                z = false;
            }
            observableBoolean.f(w4(z));
            observableInt7.f(f4().a(in.swiggy.android.commonsui.ui.f.white100));
            observableInt6.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
            observableInt5.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
            observableInt4.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
            observableInt3.f(s4());
            observableInt2.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
            observableInt.f(f4().n(in.swiggy.android.dls.h.spacing_large));
        } catch (Exception e2) {
            if (getClass().isAnonymousClass()) {
                name = getClass().getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = getClass().getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.e(name, e2.toString());
        }
    }

    public boolean J4() {
        CartOrderabilityNudgeBanner cartOrderabilityNudgeBanner;
        Long value;
        Relevance relevance;
        Restaurant restaurant = this.e1;
        if (((restaurant == null || (relevance = restaurant.relevance) == null) ? null : relevance.getType()) != RelevanceType.MENU_CART_REJECT_AND_MENU_PROGRESS_BAR) {
            return false;
        }
        Restaurant restaurant2 = this.e1;
        return ((restaurant2 == null || (cartOrderabilityNudgeBanner = restaurant2.cartOrderabilityNudge) == null || (value = cartOrderabilityNudgeBanner.getValue()) == null) ? 0L : value.longValue()) == 0;
    }

    public final void K4() {
        G4(this, "click-view-cart", null, 12);
        this.g1.s();
        this.a2.f(true);
        in.swiggy.android.widget.multisizemxn.item.n.v(this);
    }

    public final double h4() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarK4 = k4();
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        for (MenuItemInCart menuItemInCart : aVarK4 != null ? aVarK4.B() : EmptyList.f87280a) {
            if (menuItemInCart != null && menuItemInCart.m() != null && !menuItemInCart.m().z()) {
                float fL = (float) menuItemInCart.l();
                if (menuItemInCart.m().x() && menuItemInCart.m().variantsV2PriceInRupees == null) {
                    fL = (float) menuItemInCart.f();
                }
                d2 += (double) fL;
            }
        }
        return d2;
    }

    public final boolean i4() {
        Long value;
        Restaurant restaurant = this.e1;
        CartOrderabilityNudgeBanner cartOrderabilityNudgeBanner = restaurant != null ? restaurant.cartOrderabilityNudge : null;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarK4 = k4();
        Restaurant restaurant2 = this.e1;
        if (Intrinsics.e(restaurant2 != null ? restaurant2.mId : null, aVarK4 != null ? aVarK4.g0() : null)) {
            return (aVarK4 != null ? aVarK4.l() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) < ((double) ((cartOrderabilityNudgeBanner == null || (value = cartOrderabilityNudgeBanner.getValue()) == null) ? 0L : value.longValue()));
        }
        return false;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        B4();
        C4();
        this.K.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_88dp));
        q4();
        in.swiggy.android.commonapp.navigator.e.N(true);
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = l4().getCart();
        int i2 = 0;
        if (cart != null) {
            int iD = cart.d();
            q4();
            in.swiggy.android.commonapp.navigator.e.t(iD > 0);
        }
        F4();
        this.B.z(new j(this, i2));
    }

    public final void j4() {
        String str;
        m0 m0VarO;
        m0 m0VarO2;
        m0 m0VarO3;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarK4 = k4();
        Restaurant restaurant = this.e1;
        ObservableField observableField = this.D;
        if (restaurant != null) {
            String strF = null;
            if (!kotlin.text.x.q(restaurant.mId, (aVarK4 == null || (m0VarO3 = aVarK4.o()) == null) ? null : m0VarO3.c(), true)) {
                String string = f4().getString(in.swiggy.android.foodcommons.i.cart_crouton_from_restaurant);
                if (aVarK4 != null && (m0VarO2 = aVarK4.o()) != null) {
                    strF = m0VarO2.f();
                }
                observableField.f(String.format(string, Arrays.copyOf(new Object[]{strF}, 1)));
                this.B.f("");
                this.Q.f(false);
            } else if (in.swiggy.android.network.interceptors.v.t(a4(), "android_show_menu_extra_charges", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                if (((aVarK4 == null || (m0VarO = aVarK4.o()) == null) ? 0L : m0VarO.occasionDate) <= 0 || i4()) {
                    observableField.f(f4().getString(in.swiggy.android.foodcommons.i.cart_crouton_extra_charges));
                } else {
                    observableField.f(f4().getString(in.swiggy.android.foodcommons.i.cart_crouton_no_extra_charges));
                }
            } else {
                observableField.f("");
            }
            x4();
        }
        Restaurant restaurant2 = this.e1;
        ObservableInt observableInt = this.N;
        ObservableInt observableInt2 = this.O;
        if (restaurant2 == null || ((str = (String) this.z.b) != null && str.equals(""))) {
            observableField.f("");
            observableInt2.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_18dp));
            observableInt.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_18dp));
        }
        if (this.J.b) {
            return;
        }
        observableInt2.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
        observableInt.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
    }

    public final in.swiggy.android.repositories.cart.interfaces.cart.a k4() {
        return l4().getCart();
    }

    public final ICartService l4() {
        String str;
        ICartService iCartService = this.W1;
        if (iCartService != null) {
            return iCartService;
        }
        Restaurant restaurant = this.e1;
        String string = (restaurant == null || (str = restaurant.mId) == null) ? null : StringsKt.u0(str).toString();
        if (string == null) {
            string = "";
        }
        ICartServiceProvider iCartServiceProvider = this.X1;
        if (iCartServiceProvider != null) {
            return iCartServiceProvider.getCartService(new CartServiceProviderContext(string, null, 2, null));
        }
        com.google.gson.internal.c.t("CartServiceProvider must be set before CartFabViewModel is used");
        return null;
    }

    public final List m4() {
        ArrayList arrayList;
        List<MroCartEntry> activeCartEntries;
        ICartServiceProvider iCartServiceProvider = this.X1;
        if (iCartServiceProvider == null || (activeCartEntries = iCartServiceProvider.getActiveCartEntries()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : activeCartEntries) {
                MroCartEntry mroCartEntry = (MroCartEntry) obj;
                if (!mroCartEntry.getCart().isEmpty() && mroCartEntry.getCart().u() == com.facebook.appevents.f.b) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList == null ? EmptyList.f87280a : arrayList;
    }

    public final in.swiggy.android.repositories.cart.interfaces.cart.a n4() {
        return l4().getCart();
    }

    public final IFeatureFlags o4() {
        IFeatureFlags iFeatureFlags = this.m2;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x005d A[Catch: Exception -> 0x000c, TryCatch #0 {Exception -> 0x000c, blocks: (B:3:0x0001, B:5:0x0007, B:11:0x0013, B:12:0x0019, B:16:0x002e, B:21:0x0039, B:23:0x003d, B:25:0x0041, B:27:0x0047, B:29:0x004b, B:31:0x004f, B:33:0x0053, B:35:0x0059, B:38:0x0064, B:42:0x00a1, B:45:0x00a9, B:47:0x00ad, B:49:0x00b1, B:50:0x00b5, B:52:0x00b9, B:54:0x00c1, B:55:0x00c4, B:56:0x00d5, B:37:0x005d, B:40:0x0076), top: B:70:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0076 A[Catch: Exception -> 0x000c, TryCatch #0 {Exception -> 0x000c, blocks: (B:3:0x0001, B:5:0x0007, B:11:0x0013, B:12:0x0019, B:16:0x002e, B:21:0x0039, B:23:0x003d, B:25:0x0041, B:27:0x0047, B:29:0x004b, B:31:0x004f, B:33:0x0053, B:35:0x0059, B:38:0x0064, B:42:0x00a1, B:45:0x00a9, B:47:0x00ad, B:49:0x00b1, B:50:0x00b5, B:52:0x00b9, B:54:0x00c1, B:55:0x00c4, B:56:0x00d5, B:37:0x005d, B:40:0x0076), top: B:70:0x0001 }] */
    @Override // in.swiggy.android.repositories.cart.interfaces.a
    public final void onCartChanged() {
        String name;
        Relevance relevance;
        Relevance relevance2;
        Relevance relevance3;
        try {
            in.swiggy.android.repositories.cart.interfaces.cart.a aVarK4 = k4();
            if ((aVarK4 != null ? aVarK4.d() : 0) > 0) {
                q4();
                in.swiggy.android.commonapp.navigator.e.t(true);
            }
            boolean isEnabled = in.swiggy.android.feature.egregiouscart.d.K(a4()).getIsEnabled();
            in.swiggy.android.menupage.service.b bVar = this.x1;
            RelevanceType type = null;
            if (isEnabled) {
                if (bVar != null && bVar.b()) {
                    Restaurant restaurant = this.e1;
                    if (((restaurant == null || (relevance3 = restaurant.relevance) == null) ? null : relevance3.getType()) == RelevanceType.MENU_ITEM_CART_UPDATE) {
                        this.y1.onNext(Boolean.TRUE);
                    } else {
                        Restaurant restaurant2 = this.e1;
                        if (((restaurant2 == null || (relevance2 = restaurant2.relevance) == null) ? null : relevance2.getType()) == RelevanceType.MENU_CART_REJECT_AND_MENU_PROGRESS_BAR) {
                            this.y1.onNext(Boolean.TRUE);
                        }
                    }
                    a4().edit().remove("CART_CHANGED").apply();
                } else if (isEnabled) {
                    com.facebook.appevents.internal.e.P(a4(), "CART_CHANGED", Boolean.TRUE);
                    com.facebook.appevents.internal.e.P(a4(), "IS_CART_CHANGED_FROM_MENU", Boolean.valueOf(!Boolean.valueOf(a4().getBoolean("IS_MENU_ON_PAUSE", false)).booleanValue()));
                }
            } else if (isEnabled) {
                com.facebook.appevents.internal.e.P(a4(), "CART_CHANGED", Boolean.TRUE);
                com.facebook.appevents.internal.e.P(a4(), "IS_CART_CHANGED_FROM_MENU", Boolean.valueOf(!Boolean.valueOf(a4().getBoolean("IS_MENU_ON_PAUSE", false)).booleanValue()));
            }
            if ((aVarK4 != null ? aVarK4.d() : 0) == 0) {
                Restaurant restaurant3 = this.e1;
                if (restaurant3 != null && (relevance = restaurant3.relevance) != null) {
                    type = relevance.getType();
                }
                if (type == RelevanceType.MENU_CART_REJECT_AND_MENU_PROGRESS_BAR) {
                    q4();
                    in.swiggy.android.commonapp.navigator.e.L();
                    if (bVar != null) {
                        bVar.l();
                    }
                    a4().edit().remove("MenuProgressBarCacheData").apply();
                }
            }
            I4();
        } catch (Exception e2) {
            if (getClass().isAnonymousClass()) {
                name = getClass().getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = getClass().getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.e(name, e2.toString());
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        String name;
        try {
            ICartService iCartService = this.V1;
            if (iCartService != null) {
                iCartService.removeOnCartChangedListener(this);
            }
            LambdaSubscriber lambdaSubscriber = this.T1;
            if (lambdaSubscriber != null) {
                SubscriptionHelper.cancel(lambdaSubscriber);
            }
            this.V1 = null;
            this.T1 = null;
            LambdaSubscriber lambdaSubscriber2 = this.U1;
            if (lambdaSubscriber2 != null) {
                SubscriptionHelper.cancel(lambdaSubscriber2);
            }
            LambdaSubscriber lambdaSubscriber3 = this.A1;
            if (lambdaSubscriber3 != null) {
                SubscriptionHelper.cancel(lambdaSubscriber3);
            }
            ConsumerSingleObserver consumerSingleObserver = this.C1;
            if (consumerSingleObserver != null) {
                consumerSingleObserver.dispose();
            }
            this.t2 = null;
        } catch (Exception e2) {
            if (getClass().isAnonymousClass()) {
                name = getClass().getName();
                if (name.length() > 23) {
                    name = name.substring(name.length() - 23, name.length());
                }
            } else {
                name = getClass().getSimpleName();
                if (name.length() > 23) {
                    name = name.substring(0, 23);
                }
            }
            in.swiggy.android.commons.utils.w.l(name, e2);
        } finally {
            super.onCleared();
        }
    }

    public final in.swiggy.grouporder.a p4() {
        in.swiggy.grouporder.a aVar = this.k2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("groupCartMenuSessionHandler");
        throw null;
    }

    public final in.swiggy.android.commonapp.navigator.e q4() {
        in.swiggy.android.commonapp.navigator.e eVar = this.j2;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("menuProgressBarInteractor");
        throw null;
    }

    public final ObservableInt r4() {
        return this.w;
    }

    public final int s4() {
        boolean z;
        if (J4()) {
            in.swiggy.android.commons.utils.contextservice.c cVarV3 = V3();
            boolean z2 = false;
            if (com.facebook.appevents.c.f15950a) {
                in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVarV3;
                float fT = bVar.t();
                if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    z = false;
                } else {
                    in.swiggy.android.commons.utils.j jVar = bVar.b;
                    z = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
                }
                if (z) {
                    z2 = true;
                }
            }
            if (!z2) {
                return f4().n(in.swiggy.android.commonsui.ui.g.dimen_10dp);
            }
        }
        return f4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
    }

    public final ObservableBoolean t4() {
        return this.U;
    }

    public kotlin.jvm.functions.i u4() {
        return this.s2;
    }

    public final ObservableBoolean v4() {
        return this.H;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002f  */
    public final boolean w4(boolean z) {
        boolean z2;
        boolean z3;
        in.swiggy.android.commons.utils.contextservice.c cVarV3 = V3();
        if (com.facebook.appevents.c.f15950a) {
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVarV3;
            float fT = bVar.t();
            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                z3 = false;
            } else {
                in.swiggy.android.commons.utils.j jVar = bVar.b;
                z3 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
            }
            if (z3) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (z2) {
            return false;
        }
        return z;
    }

    public void x4() {
        boolean zJ4 = J4();
        boolean z = this.J.b;
        ObservableFloat observableFloat = this.P;
        ObservableInt observableInt = this.N;
        ObservableInt observableInt2 = this.O;
        if (!z && !zJ4) {
            q4();
            in.swiggy.android.commonapp.navigator.e.N(false);
            observableInt2.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
            observableInt.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
            observableFloat.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_88dp));
            return;
        }
        if (!zJ4) {
            q4();
            in.swiggy.android.commonapp.navigator.e.N(false);
            observableInt2.f(f4().n(in.swiggy.android.dls.h.spacing_medium));
            observableInt.f(f4().n(in.swiggy.android.dls.h.spacing_medium));
            observableFloat.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_98dp));
            return;
        }
        CharSequence charSequence = (CharSequence) this.D.b;
        if (charSequence == null || charSequence.length() == 0) {
            observableInt2.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_18dp));
            observableInt.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_18dp));
        } else {
            observableInt2.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
            observableInt.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
        }
        q4();
        if (in.swiggy.android.commonapp.navigator.e.u()) {
            this.K.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_88dp));
            observableFloat.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_88dp));
        }
    }

    public final void y4(boolean z) {
        ObservableInt observableInt = this.w;
        if (z) {
            observableInt.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_64dp));
        } else {
            observableInt.f(f4().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
        }
    }
}
