package in.swiggy.android.dish.dishviewmodels;

import android.content.SharedPreferences;
import android.text.SpannableString;
import android.text.style.StrikethroughSpan;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.menucommons.utils.AppTypeRatingConfig;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 implements in.swiggy.android.mvvm.base.a {
    public m A;
    public in.swiggy.dls.componentkit.menuitem.rating.e A0;
    public in.swiggy.android.repositories.cart.interfaces.cart.a B;
    public LambdaSubscriber C;
    public final Lazy C0;
    public LambdaSubscriber D;
    public final ObservableInt E;
    public final ObservableInt F;
    public final String G;
    public String H;
    public SpannableString I;
    public boolean J;
    public String K;
    public final ObservableBoolean L;
    public final ObservableBoolean M;
    public final ObservableInt N;
    public final ObservableBoolean O;
    public final ObservableField P;
    public final ObservableBoolean Q;
    public final boolean R;
    public final Lazy S;
    public final ObservableField T;
    public in.swiggy.dls.componentkit.srp.d U;
    public final Lazy V;
    public final Lazy W;
    public final Lazy X;
    public final HashMap Y;
    public final Lazy Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f43568a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AnalyticsData f43569c;
    public final Lazy c0;
    public final Lazy c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f43570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.cartkit.interfaces.a f43571e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dishkit.interfaces.a f43572f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f43573g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f43574h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f43575i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f43576j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f43577k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f43578l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f43579m;
    public final String n;
    public in.swiggy.android.commons.utils.contextservice.c o;
    public IFeatureFlags p;
    public boolean p0;
    public in.swiggy.android.mvvm.services.k q;
    public ICartServiceProvider r;
    public ICartService s;
    public in.swiggy.android.apputils.f t;
    public in.swiggy.android.analytics.interfaces.a u;
    public SharedPreferences v;
    public dagger.a w;
    public dagger.a x;
    public in.swiggy.android.repositories.interfaces.a y;
    public n z;

    public i0(MenuItem menuItem, Restaurant restaurant, AnalyticsData analyticsData, io.reactivex.internal.disposables.a aVar, in.swiggy.android.cartkit.interfaces.a aVar2, in.swiggy.android.dishkit.interfaces.a aVar3, in.swiggy.android.listingkit.interfaces.k kVar, int i2, String str, String str2, boolean z, boolean z2, boolean z3, String str3) {
        menuItem.getClass();
        restaurant.getClass();
        aVar.getClass();
        str3.getClass();
        this.f43568a = menuItem;
        this.b = restaurant;
        this.f43569c = analyticsData;
        this.f43570d = aVar;
        this.f43571e = aVar2;
        this.f43572f = aVar3;
        this.f43573g = kVar;
        this.f43574h = i2;
        this.f43575i = str;
        this.f43576j = str2;
        this.f43577k = z;
        this.f43578l = z2;
        this.f43579m = z3;
        this.n = str3;
        this.E = new ObservableInt();
        this.F = new ObservableInt();
        this.G = menuItem.mName;
        this.H = "";
        this.I = new SpannableString("");
        this.K = "";
        int i3 = 0;
        this.L = new ObservableBoolean(false);
        this.M = new ObservableBoolean(false);
        this.N = new ObservableInt();
        this.O = new ObservableBoolean();
        this.P = new ObservableField(new in.swiggy.dls.componentkit.menuitem.i0(0, false));
        this.Q = new ObservableBoolean(false);
        String str4 = menuItem.mImagePath;
        int i4 = 1;
        this.R = !(str4 == null || str4.length() == 0);
        this.S = LazyKt.lazy(new g0(this, 2));
        this.T = new ObservableField();
        this.V = LazyKt.lazy(new g0(this, 3));
        this.W = LazyKt.lazy(new g0(this, 4));
        this.X = LazyKt.lazy(new g0(this, 5));
        this.Y = kotlin.collections.p0.e(new Pair("id", menuItem.mId), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, menuItem.mRestaurantId));
        this.Z = LazyKt.lazy(new g0(this, 6));
        this.c0 = LazyKt.lazy(new g0(this, 7));
        this.C0 = LazyKt.lazy(new g0(this, i3));
        this.c1 = LazyKt.lazy(new g0(this, i4));
    }

    public static final void a(i0 i0Var) {
        MenuItem menuItem = i0Var.f43568a;
        menuItem.isFromMenuCrossSellSource = true;
        try {
            i0Var.f43571e.j(menuItem, i0Var.b, MenuItem.NON_VEG);
        } finally {
            menuItem.isFromMenuCrossSellSource = false;
        }
    }

    public final ICartService b() {
        ICartService iCartService = this.s;
        if (iCartService != null) {
            return iCartService;
        }
        Intrinsics.l("cartService");
        throw null;
    }

    public final String c(String str) {
        String context;
        AnalyticsData analyticsData = this.f43569c;
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        Restaurant restaurant = this.b;
        String strK = androidx.camera.core.impl.utils.executor.i.k(context, "adFlag", String.valueOf(restaurant.isPromoted));
        MenuItem menuItem = this.f43568a;
        String str2 = menuItem.mImagePath;
        boolean z = str2 == null || str2.length() == 0;
        strK.getClass();
        String strK2 = androidx.camera.core.impl.utils.executor.i.k(strK, "imageFlag", String.valueOf(!z));
        strK2.getClass();
        String strM = androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.o(androidx.camera.core.impl.utils.executor.i.k(strK2, "Source", str), String.valueOf(this.f43574h)), "source_item_id", this.f43576j), "source_item_section", this.f43575i), "section", "cross sell");
        ArrayList arrayList = new ArrayList();
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.B;
        if (aVar == null) {
            Intrinsics.l("cart");
            throw null;
        }
        Iterator it = aVar.B().iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemInCart) it.next()).m().mId);
        }
        String strM2 = androidx.camera.core.impl.utils.executor.i.m(strM, "soft_cart_items", arrayList.toString());
        String str3 = restaurant.mId;
        str3.getClass();
        String strM3 = androidx.camera.core.impl.utils.executor.i.m(strM2, "restaurantid", str3);
        String str4 = menuItem.mId;
        str4.getClass();
        return androidx.camera.core.impl.utils.executor.i.m(strM3, "item_id", str4);
    }

    public final in.swiggy.android.commons.utils.contextservice.c d() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.o;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.analytics.interfaces.a e() {
        in.swiggy.android.analytics.interfaces.a aVar = this.u;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final in.swiggy.android.apputils.f f() {
        in.swiggy.android.apputils.f fVar = this.t;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("flowUtil");
        throw null;
    }

    public final int g() {
        boolean z = f().b.b;
        MenuItem menuItem = this.f43568a;
        if (z) {
            in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart = b().getDineoutCart();
            if (dineoutCart != null) {
                return ((in.swiggy.android.docart.cart.a) dineoutCart).e(menuItem);
            }
            return 0;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.B;
        if (aVar != null) {
            return aVar.c0(menuItem);
        }
        Intrinsics.l("cart");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k h() {
        in.swiggy.android.mvvm.services.k kVar = this.q;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final void i(MenuItem menuItem, Restaurant restaurant) {
        ICartService iCartServiceB = b();
        IFeatureFlags iFeatureFlags = this.p;
        if (iFeatureFlags == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        in.swiggy.android.repositories.interfaces.a aVar = this.y;
        if (aVar == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        in.swiggy.dls.componentkit.srp.d dVarY = h0.y(restaurant, menuItem, iCartServiceB, iFeatureFlags, aVar, false);
        this.U = dVarY;
        ObservableBoolean observableBoolean = this.O;
        ObservableInt observableInt = this.N;
        if (dVarY == null) {
            observableInt.f(8);
            observableBoolean.f(false);
            return;
        }
        this.T.f(new r0(dVarY, h(), null));
        observableInt.f(0);
        ICartService iCartServiceB2 = b();
        IFeatureFlags iFeatureFlags2 = this.p;
        if (iFeatureFlags2 != null) {
            observableBoolean.f(h0.u(restaurant, iCartServiceB2, iFeatureFlags2));
        } else {
            Intrinsics.l("featureFlags");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:50:0x015d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0162  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v70 */
    /* JADX WARN: Type inference failed for: r1v71 */
    /* JADX WARN: Type inference failed for: r1v74 */
    /* JADX WARN: Type inference failed for: r1v75 */
    /* JADX WARN: Type inference failed for: r1v76 */
    /* JADX WARN: Type inference failed for: r1v77 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        Pair pair;
        ?? r5;
        boolean z;
        String title;
        String subTitle;
        ?? r1;
        boolean z2;
        String strD = "";
        if (this.s == null) {
            ICartServiceProvider iCartServiceProvider = this.r;
            if (iCartServiceProvider == null) {
                Intrinsics.l("cartServiceProvider");
                throw null;
            }
            String str = this.b.mId;
            if (str == null) {
                str = "";
            }
            boolean z3 = f().b.b;
            ICartService iCartService = f().f30324a;
            if (iCartService == null) {
                iCartService = null;
            }
            ICartService iCartServiceP = in.swiggy.android.dodineoutwidgets.di.a.p(iCartServiceProvider, str, z3, iCartService);
            iCartServiceP.getClass();
            this.s = iCartServiceP;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = b().getCart();
        cart.getClass();
        this.B = cart;
        if (f().b.b) {
            pair = new Pair(Integer.valueOf(h().n(in.swiggy.android.commonsui.ui.g.dimen_236dp)), Integer.valueOf(h().n(in.swiggy.android.commonsui.ui.g.dimen_107dp)));
        } else {
            pair = new Pair(Integer.valueOf((int) (((double) ((in.swiggy.android.commons.utils.contextservice.b) d()).v().a().b) * 0.75d)), Integer.valueOf(h0.c0(this.f43568a, this.b) ? h().n(in.swiggy.android.commonsui.ui.g.dimen_136dp) : h().n(in.swiggy.android.commonsui.ui.g.dimen_124dp)));
        }
        int iIntValue = ((Number) pair.f87263a).intValue();
        int iIntValue2 = ((Number) pair.b).intValue();
        in.swiggy.android.commons.utils.contextservice.c cVarD = d();
        ?? r7 = 1;
        int i2 = 0;
        if (com.facebook.appevents.c.f15950a) {
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVarD;
            float fT = bVar.t();
            if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                z2 = false;
            } else {
                in.swiggy.android.commons.utils.j jVar = bVar.b;
                z2 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar.d(), jVar.c()) / fT));
            }
            if (z2) {
                r5 = true;
            } else {
                r5 = false;
            }
        } else {
            r5 = false;
        }
        if (r5 != false) {
            iIntValue /= 2;
        }
        this.E.f(iIntValue);
        this.F.f(iIntValue2);
        Restaurant restaurant = this.b;
        MenuItem menuItem = this.f43568a;
        in.swiggy.android.commons.utils.contextservice.c cVarD2 = d();
        in.swiggy.android.mvvm.services.k kVarH = h();
        in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) d();
        boolean z4 = ((int) (((float) bVar2.b.d()) / bVar2.t())) < 380;
        dagger.a aVar = this.x;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        this.z = new n(restaurant, menuItem, cVarD2, kVarH, "layout_size_small", false, z4, null, ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) aVar.get())).a(), 256);
        RatingsPresentationConfig ratingsPresentationConfig = this.f43568a.ratingsPresentationConfig;
        if (ratingsPresentationConfig == null) {
            z = false;
        } else {
            String ratingIconColor = ratingsPresentationConfig.getRatingIconColor();
            if (ratingIconColor == null) {
                r1 = false;
            } else {
                if ((ratingIconColor.length() > 0) == true) {
                    r1 = true;
                } else {
                    r1 = false;
                }
            }
            if (r1 == true) {
                z = true;
            } else {
                z = false;
            }
        }
        this.p0 = z;
        this.A0 = in.swiggy.android.menucommons.utils.b.a(this.f43568a, h(), in.swiggy.android.dishkit.d0.string_with_peranthisis, AppTypeRatingConfig.Swiggy);
        if (this.f43568a.v()) {
            MenuItem menuItem2 = this.f43568a;
            int i3 = menuItem2.itemLevelDiscount;
            if ((i3 == 1 || i3 == 3) == false) {
                List<ItemLevelOfferTags> list = menuItem2.itemLevelOfferTag;
                list.getClass();
                ItemLevelOfferTags itemLevelOfferTags = (ItemLevelOfferTags) CollectionsKt.firstOrNull(list);
                if (itemLevelOfferTags == null || (title = itemLevelOfferTags.getTitle()) == null) {
                    title = "";
                }
                List<ItemLevelOfferTags> list2 = this.f43568a.itemLevelOfferTag;
                list2.getClass();
                ItemLevelOfferTags itemLevelOfferTags2 = (ItemLevelOfferTags) CollectionsKt.firstOrNull(list2);
                if (itemLevelOfferTags2 == null || (subTitle = itemLevelOfferTags2.getSubTitle()) == null) {
                    subTitle = "";
                }
                if (!StringsKt.T(title) || !StringsKt.T(subTitle)) {
                    this.H = StringsKt.u0(title + " " + subTitle).toString();
                }
            }
        }
        boolean zU = this.f43568a.u();
        MenuItem menuItem3 = this.f43568a;
        if (zU) {
            SpannableString spannableStringValueOf = SpannableString.valueOf(menuItem3.h());
            this.I = spannableStringValueOf;
            spannableStringValueOf.setSpan(new StrikethroughSpan(), 0, this.I.length(), 33);
            this.J = true;
            this.K = this.f43568a.f();
        } else {
            this.K = menuItem3.h();
        }
        i(this.f43568a, this.b);
        Restaurant restaurant2 = this.b;
        MenuItem menuItem4 = this.f43568a;
        if (this.U != null) {
            in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.D);
            LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) b().subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new b(10, new androidx.compose.foundation.i(28, this, restaurant2, menuItem4)), new b(11, new f0(r7 == true ? 1 : 0)));
            this.D = lambdaSubscriber;
            in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, this.f43570d);
        }
        this.L.f(this.I.length() > 0);
        this.M.f((this.I.length() > 0) == true && this.p0);
        in.swiggy.android.mvvm.services.k kVarH2 = h();
        String str2 = this.f43568a.rating;
        str2.getClass();
        String str3 = this.f43568a.ratingCountV2;
        if (str3 != null && !StringsKt.T(str3)) {
            strD = defpackage.w.D("(", str3, ")");
        }
        this.A = new m(kVarH2, str2, strD, this.M.b);
        k();
        MenuItem menuItem5 = this.f43568a;
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.C);
        LambdaSubscriber lambdaSubscriber2 = (LambdaSubscriber) (f().b.b ? b().subscribeDineoutItemChanged(menuItem5.mId) : b().subscribeMenuItemChanged(menuItem5.mId)).i(io.reactivex.android.schedulers.b.a()).l(new b(8, new a(this, 2)), new b(9, new f0(i2)));
        this.C = lambdaSubscriber2;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber2, this.f43570d);
    }

    public final void j() {
        HashMap mapE = kotlin.collections.p0.e(new Pair("cartSource", "Accessibility"), new Pair("cartEntry", "Accessibility"));
        AnalyticsData analyticsData = this.f43569c;
        if (analyticsData != null) {
            e().d(e().t(analyticsData.getScreenName(), "click-a11y-go-to-cart", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) d()).H()), 9999));
            e().d(e().f(9999, analyticsData.getScreenName(), "click-cart-button", this.b.mId, "item_list"));
        }
        in.swiggy.android.listingkit.interfaces.k.v(this.f43573g, "web_cart", null, mapE, 2);
    }

    public final void k() {
        int iG = g();
        ObservableField observableField = this.P;
        in.swiggy.dls.componentkit.menuitem.i0 i0Var = (in.swiggy.dls.componentkit.menuitem.i0) observableField.b;
        int i2 = i0Var != null ? i0Var.f81074a : 0;
        MenuItem menuItem = this.f43568a;
        if (i2 < iG) {
            if (iG == 1) {
                ((in.swiggy.android.commons.utils.contextservice.b) d()).M(h0.class, h().getString(in.swiggy.android.dishkit.d0.cart_item_added_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) d()).M(h0.class, h().d(in.swiggy.android.dishkit.d0.cart_item_added_content_description, menuItem.mName, Integer.valueOf(iG)));
            }
        } else if (i2 > iG) {
            if (iG == 0) {
                ((in.swiggy.android.commons.utils.contextservice.b) d()).M(h0.class, h().getString(in.swiggy.android.dishkit.d0.cart_item_removed_short));
            } else {
                ((in.swiggy.android.commons.utils.contextservice.b) d()).M(h0.class, h().d(in.swiggy.android.dishkit.d0.cart_item_removed_content_description, menuItem.mName, Integer.valueOf(iG)));
            }
        }
        int iG2 = g();
        observableField.f(new in.swiggy.dls.componentkit.menuitem.i0(iG2, true));
        this.Q.f(iG2 != 0);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002e A[PHI: r15
  0x002e: PHI (r15v1 java.lang.String) = (r15v0 java.lang.String), (r15v4 java.lang.String) binds: [B:14:0x001f, B:18:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    public final void m(String str, Integer num, Map map, String str2) {
        String str3;
        Map map2;
        String string;
        LinkedHashMap linkedHashMap = null;
        AnalyticsData analyticsData = this.f43569c;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        String str4 = screenName == null ? "" : screenName;
        if (f().b.b) {
            str = "add-item";
        }
        String str5 = str;
        if (str2 != null) {
            str3 = str2;
        } else {
            str2 = analyticsData != null ? analyticsData.getValue() : null;
            if (str2 == null) {
                str3 = "";
            } else {
                str3 = str2;
            }
        }
        int iIntValue = num != null ? num.intValue() : 0;
        String strC = c("direct");
        String strK = this.f43568a.k();
        if (strK == null || (string = strK.toString()) == null) {
            map2 = map;
        } else {
            String strValueOf = String.valueOf(this.O.b);
            strValueOf.getClass();
            if (map != null) {
                linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put("extra_offer_price", string);
                linkedHashMap.put("is_extra_offer_unlocked", strValueOf);
            }
            if (linkedHashMap == null) {
                map2 = map;
            } else {
                map2 = linkedHashMap;
            }
        }
        e().d(e().s(str4, str5, str3, iIntValue, strC, map2));
    }
}
