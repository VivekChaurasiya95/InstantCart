package in.swiggy.android.compose.screen.host;

import android.content.SharedPreferences;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.util.Constants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.CartOrderabilityNudgeBanner;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.DiscountInfo;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuOfferNudge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.menuprogressbar.model.InlineImage;
import in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails;
import in.swiggy.android.tejas.feature.menuprogressbar.model.OfferNudgePresentationInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class z7 {
    public MenuOfferNudge A;
    public Map B;
    public boolean C;
    public boolean D;
    public long E;
    public int F;
    public String G;
    public final AtomicInteger H;
    public final AtomicInteger I;
    public final AtomicInteger J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ICartServiceProvider f35969a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f35970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f35971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f35972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dagger.c9 f35973f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f35974g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dish.impl.c f35975h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dagger.l8 f35976i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dagger.n8 f35977j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f35978k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f35979l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final kotlinx.coroutines.flow.q0 f35980m;
    public final kotlinx.coroutines.flow.e0 n;
    public kotlinx.coroutines.d0 o;
    public Restaurant p;
    public kotlinx.coroutines.u1 q;
    public kotlinx.coroutines.u1 r;
    public kotlinx.coroutines.u1 s;
    public rg t;
    public String u;
    public Integer v;
    public MenuOfferProgressMilestone w;
    public String x;
    public String y;
    public Boolean z;

    public z7(ICartServiceProvider iCartServiceProvider, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.dagger.c9 c9Var, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.dish.impl.c cVar, in.swiggy.android.dagger.l8 l8Var, in.swiggy.android.dagger.n8 n8Var) {
        iCartServiceProvider.getClass();
        sharedPreferences.getClass();
        iFeatureFlags.getClass();
        aVar.getClass();
        aVar2.getClass();
        c9Var.getClass();
        bVar.getClass();
        cVar.getClass();
        l8Var.getClass();
        n8Var.getClass();
        this.f35969a = iCartServiceProvider;
        this.b = sharedPreferences;
        this.f35970c = iFeatureFlags;
        this.f35971d = aVar;
        this.f35972e = aVar2;
        this.f35973f = c9Var;
        this.f35974g = bVar;
        this.f35975h = cVar;
        this.f35976i = l8Var;
        this.f35977j = n8Var;
        kotlinx.coroutines.flow.q0 q0VarA = kotlinx.coroutines.flow.i.a(p9.f35365a);
        this.f35978k = q0VarA;
        this.f35979l = kotlinx.coroutines.flow.i.d(q0VarA);
        kotlinx.coroutines.flow.q0 q0VarA2 = kotlinx.coroutines.flow.i.a(Boolean.FALSE);
        this.f35980m = q0VarA2;
        this.n = kotlinx.coroutines.flow.i.d(q0VarA2);
        this.w = MenuOfferProgressMilestone.OneCircle;
        this.B = kotlin.collections.p0.c();
        this.E = Long.MIN_VALUE;
        this.H = new AtomicInteger();
        this.I = new AtomicInteger();
        this.J = new AtomicInteger();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x021d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0221 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:106:0x0227  */
    /* JADX WARN: Code duplicated, block: B:109:0x022e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0233  */
    /* JADX WARN: Code duplicated, block: B:113:0x023e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0241  */
    /* JADX WARN: Code duplicated, block: B:117:0x024b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0253  */
    /* JADX WARN: Code duplicated, block: B:122:0x025b  */
    /* JADX WARN: Code duplicated, block: B:123:0x025e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0261  */
    /* JADX WARN: Code duplicated, block: B:126:0x0267  */
    /* JADX WARN: Code duplicated, block: B:129:0x0273 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:136:0x028c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0292  */
    /* JADX WARN: Code duplicated, block: B:150:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:152:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:155:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:158:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:160:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:163:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:166:0x0308  */
    /* JADX WARN: Code duplicated, block: B:168:0x030e  */
    /* JADX WARN: Code duplicated, block: B:169:0x0313  */
    /* JADX WARN: Code duplicated, block: B:171:0x0316  */
    /* JADX WARN: Code duplicated, block: B:172:0x0318  */
    /* JADX WARN: Code duplicated, block: B:175:0x0336 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:176:0x0338  */
    /* JADX WARN: Code duplicated, block: B:178:0x033e  */
    /* JADX WARN: Code duplicated, block: B:179:0x0340 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:181:0x0344  */
    /* JADX WARN: Code duplicated, block: B:183:0x034a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:185:0x0350  */
    /* JADX WARN: Code duplicated, block: B:187:0x0354  */
    /* JADX WARN: Code duplicated, block: B:190:0x035a  */
    /* JADX WARN: Code duplicated, block: B:191:0x035d  */
    /* JADX WARN: Code duplicated, block: B:192:0x0360  */
    /* JADX WARN: Code duplicated, block: B:194:0x0367 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:198:0x037a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:199:0x037c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x0381 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:204:0x03a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:205:0x03a5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:210:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:213:0x03eb A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:214:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:216:0x0408  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:96:0x0208  */
    /* JADX WARN: Code duplicated, block: B:97:0x020a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r36v2 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:214:0x03ec -> B:215:0x03fa). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:216:0x0408 -> B:217:0x041f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:213:0x03eb
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(in.swiggy.android.compose.screen.host.z7 r35, in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant r36, in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails r37, in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails r38, kotlin.coroutines.jvm.internal.ContinuationImpl r39) {
        /*
            Method dump skipped, instruction units count: 1092
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.screen.host.z7.a(in.swiggy.android.compose.screen.host.z7, in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant, in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails, in.swiggy.android.tejas.feature.menuprogressbar.model.NudgeOfferDetails, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public static boolean e(Restaurant restaurant) {
        Long value;
        Relevance relevance = restaurant.relevance;
        if ((relevance != null ? relevance.getType() : null) != RelevanceType.MENU_CART_REJECT_AND_MENU_PROGRESS_BAR) {
            return false;
        }
        CartOrderabilityNudgeBanner cartOrderabilityNudgeBanner = restaurant.cartOrderabilityNudge;
        return ((cartOrderabilityNudgeBanner == null || (value = cartOrderabilityNudgeBanner.getValue()) == null) ? 0L : value.longValue()) == 0;
    }

    public static String f(NudgeOfferDetails nudgeOfferDetails) {
        StringBuilder sb = new StringBuilder();
        List offerNudgePresentationInfo = nudgeOfferDetails.getOfferNudgePresentationInfo();
        if (offerNudgePresentationInfo == null) {
            offerNudgePresentationInfo = EmptyList.f87280a;
        }
        sb.append(offerNudgePresentationInfo.size());
        List<OfferNudgePresentationInfo> offerNudgePresentationInfo2 = nudgeOfferDetails.getOfferNudgePresentationInfo();
        if (offerNudgePresentationInfo2 == null) {
            offerNudgePresentationInfo2 = EmptyList.f87280a;
        }
        for (OfferNudgePresentationInfo offerNudgePresentationInfo3 : offerNudgePresentationInfo2) {
            sb.append('|');
            sb.append(offerNudgePresentationInfo3.getProgress());
            sb.append('|');
            sb.append(offerNudgePresentationInfo3.getHeader());
            sb.append('|');
            sb.append(offerNudgePresentationInfo3.getSubHeader());
            sb.append('|');
            InlineImage headerImage = offerNudgePresentationInfo3.getHeaderImage();
            String url = null;
            sb.append(headerImage != null ? headerImage.getUrl() : null);
            sb.append('|');
            InlineImage subheaderImage = offerNudgePresentationInfo3.getSubheaderImage();
            if (subheaderImage != null) {
                url = subheaderImage.getUrl();
            }
            sb.append(url);
        }
        return sb.toString();
    }

    public static MenuOfferProgressMilestone k(OfferNudgePresentationInfo offerNudgePresentationInfo, boolean z, boolean z2, MenuOfferProgressMilestone menuOfferProgressMilestone) {
        Integer progress = offerNudgePresentationInfo.getProgress();
        if (progress != null && progress.intValue() == 100) {
            return MenuOfferProgressMilestone.Unlocked;
        }
        if (Intrinsics.e(offerNudgePresentationInfo.getState(), "NUDGE_WITH_TWO_CIRCLE")) {
            return MenuOfferProgressMilestone.TwoCircle;
        }
        if (!z && offerNudgePresentationInfo.getState() == null) {
            return MenuOfferProgressMilestone.OneCircle;
        }
        if (z && menuOfferProgressMilestone == MenuOfferProgressMilestone.Unlocked) {
            return MenuOfferProgressMilestone.TwoCircle;
        }
        if (!z && z2) {
            return MenuOfferProgressMilestone.TwoCircle;
        }
        MenuOfferProgressMilestone menuOfferProgressMilestone2 = MenuOfferProgressMilestone.TwoCircle;
        return menuOfferProgressMilestone == menuOfferProgressMilestone2 ? menuOfferProgressMilestone2 : MenuOfferProgressMilestone.OneCircle;
    }

    public final void b(Restaurant restaurant, ye yeVar) {
        String str = restaurant.mId;
        Restaurant restaurant2 = this.p;
        if (!Intrinsics.e(str, restaurant2 != null ? restaurant2.mId : null) || StringsKt.T(yeVar.f35948a)) {
            return;
        }
        kotlinx.coroutines.u1 u1Var = this.r;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.t = null;
        this.C = true;
        this.B = yeVar.f35949c;
        n("impression-toast-cart-reject", true);
        kotlinx.coroutines.u1 u1Var2 = this.s;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        kotlinx.coroutines.d0 d0Var = this.o;
        this.s = d0Var != null ? kotlinx.coroutines.n.w(d0Var, null, null, new MenuBottomNudgeController$activateCartReject$1(this, restaurant, yeVar, null), 3) : null;
    }

    public final void c() {
        androidx.compose.ui.unit.a.s(this.b, "MenuProgressBarCacheData");
    }

    public final ICartService d() {
        Restaurant restaurant = this.p;
        String str = restaurant != null ? restaurant.mId : null;
        if (str == null) {
            str = "";
        }
        return this.f35969a.getCartService(new CartServiceProviderContext(str, null, 2, null));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0026  */
    public final NudgeOfferDetails g() {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            String string = this.b.getString("MenuProgressBarCacheData", null);
            if (string == null) {
                failure = null;
            } else {
                if (StringsKt.T(string)) {
                    string = null;
                }
                if (string != null) {
                    failure = (NudgeOfferDetails) kotlin.jvm.internal.m.t().a(string, NudgeOfferDetails.class);
                } else {
                    failure = null;
                }
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        return (NudgeOfferDetails) (failure instanceof Result.Failure ? null : failure);
    }

    public final void h() {
        if (this.C) {
            return;
        }
        ICartService iCartServiceD = d();
        eg egVar = new eg(this, 9);
        iCartServiceD.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartServiceD.getCart();
        if (cart == null) {
            iCartServiceD.setOnCartChangedListener(new in.swiggy.android.cartkit.a(iCartServiceD, new com.moengage.pushbase.internal.action.b(iCartServiceD, egVar, false, 29), 0));
        } else {
            egVar.invoke(cart);
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:126:0x020a  */
    /* JADX WARN: Code duplicated, block: B:152:0x027f  */
    public final void i(in.swiggy.android.repositories.cart.interfaces.cart.a aVar, boolean z) {
        n nVarD;
        n nVarD2;
        Object next;
        MenuOfferNudge menuOfferNudge;
        Pair pair;
        boolean z2;
        Double maxValue;
        kotlinx.coroutines.d0 d0Var;
        Restaurant restaurant = this.p;
        Object m9Var = p9.f35365a;
        kotlinx.coroutines.flow.q0 q0Var = this.f35978k;
        kotlinx.coroutines.flow.q0 q0Var2 = this.f35980m;
        if (restaurant == null || aVar.isEmpty() || aVar.d() <= 0 || !Intrinsics.e(restaurant.mId, aVar.g0())) {
            boolean zIsEmpty = aVar.isEmpty();
            kotlinx.coroutines.u1 u1Var = this.q;
            if (u1Var != null) {
                u1Var.e(null);
            }
            kotlinx.coroutines.u1 u1Var2 = this.r;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            this.t = null;
            q0Var.getClass();
            q0Var.l(null, m9Var);
            Boolean bool = Boolean.FALSE;
            q0Var2.getClass();
            q0Var2.l(null, bool);
            if (zIsEmpty) {
                this.v = null;
                this.w = MenuOfferProgressMilestone.OneCircle;
                this.x = null;
                this.y = null;
                this.z = null;
                this.A = null;
            }
            if (aVar.isEmpty()) {
                c();
                return;
            }
            return;
        }
        boolean zE = e(restaurant);
        IFeatureFlags iFeatureFlags = this.f35970c;
        boolean z3 = true;
        if (zE) {
            Boolean bool2 = Boolean.TRUE;
            q0Var2.getClass();
            q0Var2.l(null, bool2);
            if (Intrinsics.e(this.u, restaurant.mId)) {
                l(restaurant);
                if (z) {
                    m(restaurant);
                    return;
                }
                return;
            }
            if (!com.facebook.appevents.j.O(iFeatureFlags.getValue("wp_menu_progress_bar_refresh_on_resume"), true)) {
                l(restaurant);
                return;
            }
            j();
            NudgeOfferDetails nudgeOfferDetailsG = g();
            String nudgeOffersMeta = nudgeOfferDetailsG != null ? nudgeOfferDetailsG.getNudgeOffersMeta() : null;
            if (nudgeOffersMeta == null || StringsKt.T(nudgeOffersMeta)) {
                c();
            } else {
                this.b.edit().putString("MenuProgressBarCacheData", kotlin.jvm.internal.m.t().c(new NudgeOfferDetails(null, nudgeOffersMeta, false, null, 61))).apply();
            }
            this.u = restaurant.mId;
            if (z) {
                m(restaurant);
                return;
            }
            return;
        }
        boolean zQ = restaurant.q();
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (zQ) {
            Relevance relevance = restaurant.relevance;
            if ((relevance != null ? relevance.getType() : null) == RelevanceType.MENU_CART_REJECT) {
                Relevance relevance2 = restaurant.relevance;
                String sectionId = relevance2 != null ? relevance2.getSectionId() : null;
                if (sectionId != null && !StringsKt.T(sectionId)) {
                    kotlinx.coroutines.u1 u1Var3 = this.r;
                    if (u1Var3 != null) {
                        u1Var3.e(null);
                    }
                    q0Var.getClass();
                    q0Var.l(null, m9Var);
                    Boolean bool3 = Boolean.FALSE;
                    q0Var2.getClass();
                    q0Var2.l(null, bool3);
                    if (!z || this.D || (d0Var = this.o) == null) {
                        return;
                    }
                    long jNanoTime = System.nanoTime() / Constants.Network.MAX_PAYLOAD_SIZE;
                    long jQ = (long) (com.facebook.appevents.j.Q(((in.swiggy.android.repositories.saveablecontexts.h) this.f35974g).b("cart_reject_api_throttle", "0"), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) * 1000.0d);
                    if (jQ < 0) {
                        jQ = 0;
                    }
                    long j2 = this.E;
                    if (j2 == Long.MIN_VALUE || jNanoTime - j2 >= jQ) {
                        this.E = jNanoTime;
                        kotlinx.coroutines.u1 u1Var4 = this.q;
                        if (u1Var4 != null) {
                            u1Var4.e(null);
                        }
                        this.q = kotlinx.coroutines.n.w(d0Var, null, null, new MenuBottomNudgeController$scheduleStandaloneCartRejectFetch$1(this, restaurant, null), 3);
                        return;
                    }
                    return;
                }
            }
        }
        kotlinx.coroutines.u1 u1Var5 = this.q;
        if (u1Var5 != null) {
            u1Var5.e(null);
        }
        kotlinx.coroutines.u1 u1Var6 = this.r;
        if (u1Var6 != null) {
            u1Var6.e(null);
        }
        Boolean bool4 = Boolean.FALSE;
        q0Var2.getClass();
        q0Var2.l(null, bool4);
        boolean zO = com.facebook.appevents.j.O(iFeatureFlags.getValue("enable_menu_total_disparity_for_nudge_banners"), true);
        boolean zO2 = com.facebook.appevents.j.O(iFeatureFlags.getValue("and_bxgy_offer_enabled_v2"), false);
        Regex regex = b8.f34674a;
        if (!Intrinsics.e(restaurant.mId, aVar.g0()) || aVar.isEmpty()) {
            nVarD = null;
        } else {
            Iterable<MenuOfferNudge> iterable = restaurant.nudgeBanners;
            if (iterable == null) {
                iterable = EmptyList.f87280a;
            }
            ArrayList arrayList = new ArrayList();
            for (MenuOfferNudge menuOfferNudge2 : iterable) {
                if (menuOfferNudge2.getMinValue() == d2 && menuOfferNudge2.getMaxValue() == d2) {
                    int iC = b8.c(aVar, menuOfferNudge2, restaurant, zO2);
                    String couponCode = menuOfferNudge2.getCouponCode();
                    boolean z4 = ((couponCode == null || couponCode.length() == 0) && !b8.e(menuOfferNudge2)) ? false : z3;
                    String couponCode2 = menuOfferNudge2.getCouponCode();
                    if (couponCode2 == null || couponCode2.length() == 0) {
                        double dI = b8.i(aVar);
                        DiscountInfo discountInfo = menuOfferNudge2.getDiscountInfo();
                        if (dI > ((discountInfo == null || (maxValue = discountInfo.getMaxValue()) == null) ? d2 : maxValue.doubleValue())) {
                            z2 = z3;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    if (iC < menuOfferNudge2.getMinItemCount() || !(z4 || z2)) {
                        pair = null;
                    } else {
                        pair = new Pair(menuOfferNudge2, Double.valueOf(menuOfferNudge2.getMinItemCount()));
                    }
                } else if (b8.a(aVar, menuOfferNudge2, zO) < menuOfferNudge2.getMinValue()) {
                    pair = null;
                } else {
                    pair = new Pair(menuOfferNudge2, Double.valueOf(menuOfferNudge2.getMinValue()));
                }
                if (pair != null) {
                    arrayList.add(pair);
                }
                z3 = true;
                d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    double dDoubleValue = ((Number) ((Pair) next).b).doubleValue();
                    do {
                        Object next2 = it.next();
                        double dDoubleValue2 = ((Number) ((Pair) next2).b).doubleValue();
                        if (Double.compare(dDoubleValue, dDoubleValue2) < 0) {
                            next = next2;
                            dDoubleValue = dDoubleValue2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            Pair pair2 = (Pair) next;
            if (pair2 == null || (menuOfferNudge = (MenuOfferNudge) pair2.f87263a) == null) {
                nVarD = null;
            } else {
                nVarD = b8.d(menuOfferNudge, restaurant, aVar, zO, zO2);
            }
        }
        MenuOfferNudge menuOfferNudge3 = this.A;
        if (menuOfferNudge3 != null) {
            if ((nVarD != null ? nVarD.f35295e : null) == menuOfferNudge3 || menuOfferNudge3.getLottieShown()) {
                menuOfferNudge3 = null;
            }
            if (menuOfferNudge3 != null && (nVarD2 = b8.d(menuOfferNudge3, restaurant, aVar, zO, zO2)) != null) {
                if (nVarD2.f35294d) {
                    nVarD2 = null;
                }
                if (nVarD2 != null) {
                    nVarD = nVarD2;
                }
            }
        }
        if (nVarD != null) {
            String str = nVarD.f35292a;
            String str2 = this.y;
            MenuOfferNudge menuOfferNudge4 = nVarD.f35295e;
            boolean z5 = nVarD.f35294d;
            boolean z6 = Intrinsics.e(str2, str) && Intrinsics.e(this.z, Boolean.TRUE) && !z5;
            this.y = str;
            this.z = Boolean.valueOf(z5);
            this.A = menuOfferNudge4;
            if (!z5) {
                menuOfferNudge4.t();
                ICartService iCartServiceD = d();
                eg egVar = new eg(nVarD, 10);
                iCartServiceD.getClass();
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartServiceD.getCart();
                if (cart == null) {
                    iCartServiceD.setOnCartChangedListener(new in.swiggy.android.cartkit.a(iCartServiceD, new com.moengage.pushbase.internal.action.b(iCartServiceD, egVar, false, 29), 0));
                } else {
                    egVar.invoke(cart);
                }
            }
            if ((!z5 || !menuOfferNudge4.getLockedImpressionRecorded()) && (z5 || !menuOfferNudge4.getUnLockedImpressionRecorded())) {
                if (z5) {
                    menuOfferNudge4.s();
                } else {
                    menuOfferNudge4.u();
                }
                Integer badgeType = menuOfferNudge4.getBadgeType();
                String strC = kotlin.jvm.internal.m.t().c(kotlin.collections.o0.b(new Pair("nudgeType", (badgeType != null && badgeType.intValue() == 4) ? "blck" : "-")));
                String couponCode3 = menuOfferNudge4.getCouponCode();
                if (couponCode3 == null) {
                    couponCode3 = "";
                }
                String strConcat = couponCode3.concat("-offer-nudge");
                String str3 = nVarD.b;
                in.swiggy.android.analytics.interfaces.a aVar2 = this.f35972e;
                aVar2.a(aVar2.q("menu", strConcat, str3, "-", strC));
            }
            m9Var = new m9(nVarD.b, nVarD.f35293c, nVarD.f35294d, z6 ? this.H.incrementAndGet() : 0, nVarD.f35298h, menuOfferNudge4.getBadgeType());
        }
        q0Var.getClass();
        q0Var.l(null, m9Var);
    }

    public final void j() {
        kotlinx.coroutines.u1 u1Var = this.r;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.t = null;
        this.v = null;
        this.w = MenuOfferProgressMilestone.OneCircle;
        this.x = null;
        kotlinx.coroutines.flow.q0 q0Var = this.f35978k;
        q0Var.getClass();
        q0Var.l(null, p9.f35365a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x004b  */
    public final void l(Restaurant restaurant) {
        boolean z;
        if (Intrinsics.e(this.u, restaurant.mId)) {
            return;
        }
        this.u = restaurant.mId;
        NudgeOfferDetails nudgeOfferDetailsG = g();
        p9 p9Var = p9.f35365a;
        kotlinx.coroutines.flow.q0 q0Var = this.f35978k;
        if (nudgeOfferDetailsG != null) {
            if (com.facebook.appevents.j.O(this.f35970c.getValue("wp_menu_progress_bar_cache_for_all_users"), true)) {
                z = true;
            } else {
                in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) this.f35971d;
                Boolean boolX = fVar.X();
                Boolean bool = Boolean.TRUE;
                if (boolX.equals(bool) && Intrinsics.e(fVar.P(), bool)) {
                    z = false;
                } else {
                    z = true;
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long timeStamp = nudgeOfferDetailsG.getTimeStamp();
            long jLongValue = (jCurrentTimeMillis - (timeStamp != null ? timeStamp.longValue() : 0L)) / 1000;
            if (z && e(restaurant) && 0 <= jLongValue && jLongValue < 1801) {
                List offerNudgePresentationInfo = nudgeOfferDetailsG.getOfferNudgePresentationInfo();
                OfferNudgePresentationInfo offerNudgePresentationInfo2 = offerNudgePresentationInfo != null ? (OfferNudgePresentationInfo) CollectionsKt.d0(offerNudgePresentationInfo) : null;
                if (offerNudgePresentationInfo2 == null) {
                    q0Var.getClass();
                    q0Var.l(null, p9Var);
                    return;
                }
                NudgeOfferDetails nudgeOfferDetailsA = NudgeOfferDetails.a(nudgeOfferDetailsG, true, null, 59);
                MenuOfferProgressMilestone menuOfferProgressMilestone = MenuOfferProgressMilestone.OneCircle;
                MenuOfferProgressMilestone menuOfferProgressMilestoneK = k(offerNudgePresentationInfo2, true, false, menuOfferProgressMilestone);
                OfferNudgePresentationInfo offerNudgePresentationInfo3 = offerNudgePresentationInfo2;
                q9 q9VarQ = q(offerNudgePresentationInfo3, nudgeOfferDetailsA, menuOfferProgressMilestoneK, menuOfferProgressMilestone, 0, false, false, true, true);
                q0Var.getClass();
                q0Var.l(null, q9VarQ);
                Boolean bool2 = Boolean.TRUE;
                kotlinx.coroutines.flow.q0 q0Var2 = this.f35980m;
                q0Var2.getClass();
                q0Var2.l(null, bool2);
                this.v = offerNudgePresentationInfo3.getProgress();
                this.w = menuOfferProgressMilestoneK;
                this.x = f(nudgeOfferDetailsA);
                String str = restaurant.mId;
                if (str == null) {
                    str = "";
                }
                o(str, offerNudgePresentationInfo3, nudgeOfferDetailsA);
                return;
            }
        }
        c();
        q0Var.getClass();
        q0Var.l(null, p9Var);
    }

    public final void m(Restaurant restaurant) {
        kotlinx.coroutines.d0 d0Var = this.o;
        if (d0Var == null) {
            return;
        }
        kotlinx.coroutines.u1 u1Var = this.q;
        if (u1Var != null) {
            u1Var.e(null);
        }
        Boolean bool = Boolean.TRUE;
        kotlinx.coroutines.flow.q0 q0Var = this.f35980m;
        q0Var.getClass();
        q0Var.l(null, bool);
        this.q = kotlinx.coroutines.n.w(d0Var, null, null, new MenuBottomNudgeController$scheduleProgressFetch$1(this, restaurant, null), 3);
    }

    public final void n(String str, boolean z) {
        String str2;
        Restaurant restaurant = this.p;
        if (restaurant == null || (str2 = restaurant.mId) == null) {
            str2 = "-";
        }
        String str3 = str2;
        boolean zIsEmpty = this.B.isEmpty();
        in.swiggy.android.analytics.interfaces.a aVar = this.f35972e;
        in.swiggy.android.analytics.gtm.c cVarT = zIsEmpty ? aVar.t("menu", str, str3, 9999) : aVar.v(9999, "menu", str, str3, this.B);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f35972e;
        if (z) {
            aVar2.a(cVarT);
        } else {
            aVar2.d(cVarT);
        }
    }

    public final void o(String str, OfferNudgePresentationInfo offerNudgePresentationInfo, NudgeOfferDetails nudgeOfferDetails) {
        if (StringsKt.T(str)) {
            return;
        }
        String strC = kotlin.jvm.internal.m.t().c(kotlin.collections.o0.b(new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str)));
        ICartService iCartServiceD = d();
        b6 b6Var = new b6(nudgeOfferDetails, offerNudgePresentationInfo, this, strC, 1);
        iCartServiceD.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartServiceD.getCart();
        if (cart == null) {
            iCartServiceD.setOnCartChangedListener(new in.swiggy.android.cartkit.a(iCartServiceD, new com.moengage.pushbase.internal.action.b(iCartServiceD, b6Var, false, 29), 0));
        } else {
            b6Var.invoke(cart);
        }
    }

    public final void p(Restaurant restaurant) {
        Restaurant restaurant2 = this.p;
        if (!Intrinsics.e(restaurant2 != null ? restaurant2.mId : null, restaurant != null ? restaurant.mId : null)) {
            kotlinx.coroutines.u1 u1Var = this.q;
            if (u1Var != null) {
                u1Var.e(null);
            }
            kotlinx.coroutines.u1 u1Var2 = this.r;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            kotlinx.coroutines.u1 u1Var3 = this.s;
            if (u1Var3 != null) {
                u1Var3.e(null);
            }
            this.t = null;
            this.u = null;
            this.v = null;
            this.w = MenuOfferProgressMilestone.OneCircle;
            this.x = null;
            this.y = null;
            this.z = null;
            this.A = null;
            this.B = kotlin.collections.p0.c();
            this.C = false;
            this.D = false;
            this.E = Long.MIN_VALUE;
            this.F = 0;
            this.G = null;
            kotlinx.coroutines.flow.q0 q0Var = this.f35978k;
            q0Var.getClass();
            q0Var.l(null, p9.f35365a);
            Boolean bool = Boolean.FALSE;
            kotlinx.coroutines.flow.q0 q0Var2 = this.f35980m;
            q0Var2.getClass();
            q0Var2.l(null, bool);
            this.f35975h.f43728a = false;
        }
        this.p = restaurant;
        if (this.o != null) {
            h();
        }
    }

    public final q9 q(OfferNudgePresentationInfo offerNudgePresentationInfo, NudgeOfferDetails nudgeOfferDetails, MenuOfferProgressMilestone menuOfferProgressMilestone, MenuOfferProgressMilestone menuOfferProgressMilestone2, int i2, boolean z, boolean z2, boolean z3, boolean z4) {
        he heVarH;
        Integer progress = offerNudgePresentationInfo.getProgress();
        int iD = kotlin.ranges.r.d(progress != null ? progress.intValue() : 0, 0, 100);
        String header = offerNudgePresentationInfo.getHeader();
        String str = header == null ? "" : header;
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        if (menuOfferProgressMilestone == MenuOfferProgressMilestone.Unlocked) {
            String subHeader = offerNudgePresentationInfo.getSubHeader();
            heVarH = new he(subHeader != null ? subHeader : "", emptyList);
        } else {
            String subHeader2 = offerNudgePresentationInfo.getSubHeader();
            heVarH = b8.h(subHeader2 != null ? subHeader2 : "");
        }
        return new q9(str, heVarH.f35017a, iD, kotlin.ranges.r.d(i2, 0, 100), menuOfferProgressMilestone, menuOfferProgressMilestone2, offerNudgePresentationInfo.getHeaderImage(), offerNudgePresentationInfo.getSubheaderImage(), nudgeOfferDetails.getIsForwardProgress(), z2 ? this.I.incrementAndGet() : 0, z ? this.J.incrementAndGet() : 0, z3, z4, emptyList, heVarH.b);
    }
}
