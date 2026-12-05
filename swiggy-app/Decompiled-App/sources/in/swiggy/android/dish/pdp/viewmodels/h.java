package in.swiggy.android.dish.pdp.viewmodels;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.SpannableString;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.apputils.f0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.android.dish.dishviewmodels.n;
import in.swiggy.android.dish.dishviewmodels.r0;
import in.swiggy.android.dishkit.r;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.AddButtonConfiguration;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonHeaderStyling;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.widget.restaurant.commons.k;
import in.swiggy.dls.componentkit.menuitem.u;
import in.swiggy.dls.componentkit.menuitem.v;
import io.reactivex.internal.operators.flowable.a0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.m;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.repositories.cart.interfaces.a, in.swiggy.android.menucommons.helpers.a {
    public in.swiggy.android.repositories.interfaces.a A;
    public RequestContextMetadata A0;
    public in.swiggy.android.apputils.f B;
    public in.swiggy.android.repositories.cart.interfaces.cart.a C;
    public boolean C0;
    public n M;
    public k N;
    public in.swiggy.android.dish.dishviewmodels.g O;
    public in.swiggy.android.menucommons.viewmodel.b P;
    public in.swiggy.dls.componentkit.srp.d V;
    public AnalyticsData X;
    public AnalyticsData Y;
    public boolean Y1;
    public boolean Z;
    public boolean Z1;
    public HashMap c0;
    public int c2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public MenuItem f43766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Restaurant f43767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AddButtonConfiguration f43768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Bundle f43769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f43770k;
    public boolean k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f43771l;
    public boolean l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public SharedPreferences f43772m;
    public in.swiggy.android.repositories.interfaces.b n;
    public in.swiggy.android.analytics.interfaces.a o;
    public androidx.camera.view.c o2;
    public i p;
    public HashMap p0;
    public boolean p1;
    public j q;
    public in.swiggy.android.commons.utils.a r;
    public in.swiggy.android.listingkit.interfaces.k s;
    public in.swiggy.android.dish.badge.d t;
    public HashMap w2;
    public ICartService x;
    public in.swiggy.android.apputils.configurablerating.b y;
    public IFeatureFlags z;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableInt f43763d = new ObservableInt();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f43764e = new ObservableInt();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f43765f = new ObservableField();
    public final Lazy u = LazyKt.lazy(new e(this, 9));
    public final Lazy v = LazyKt.lazy(new e(this, 2));
    public final Lazy w = LazyKt.lazy(new e(this, 8));
    public final in.swiggy.android.dish.impl.a D = new in.swiggy.android.dish.impl.a();
    public final Lazy E = LazyKt.lazy(new e(this, 10));
    public final Lazy F = LazyKt.lazy(new e(this, 11));
    public final Lazy G = LazyKt.lazy(new e(this, 12));
    public final Lazy H = LazyKt.lazy(new e(this, 13));
    public final ObservableField I = new ObservableField();
    public final ObservableField J = new ObservableField();
    public final ObservableInt K = new ObservableInt();
    public final ObservableBoolean L = new ObservableBoolean();
    public final ObservableField Q = new ObservableField();
    public final ObservableInt R = new ObservableInt(0);
    public final ObservableBoolean S = new ObservableBoolean(false);
    public final ObservableField T = new ObservableField();
    public final ObservableField U = new ObservableField();
    public final ObservableField W = new ObservableField();
    public final ObservableInt c1 = new ObservableInt();
    public final ObservableBoolean e1 = new ObservableBoolean();
    public final ObservableBoolean g1 = new ObservableBoolean();
    public final Lazy x1 = LazyKt.lazy(new e(this, 14));
    public final Lazy y1 = LazyKt.lazy(new e(this, 15));
    public final Lazy A1 = LazyKt.lazy(new e(this, 16));
    public final Lazy C1 = LazyKt.lazy(new e(this, 19));
    public final Lazy T1 = LazyKt.lazy(new e(this, 20));
    public final Lazy U1 = LazyKt.lazy(new e(this, 21));
    public final Lazy V1 = LazyKt.lazy(new e(this, 22));
    public String W1 = "";
    public final io.reactivex.disposables.a X1 = new io.reactivex.disposables.a();
    public final Lazy a2 = LazyKt.lazy(new e(this, 23));
    public ObservableBoolean b2 = new ObservableBoolean();
    public String d2 = "";
    public String e2 = "";
    public final ObservableInt f2 = new ObservableInt();
    public final ObservableInt g2 = new ObservableInt();
    public final ObservableInt h2 = new ObservableInt();
    public final ObservableBoolean i2 = new ObservableBoolean();
    public final ObservableInt j2 = new ObservableInt();
    public final Lazy m2 = LazyKt.lazy(new in.swiggy.android.discovery.utils.cache.c(10));
    public final Lazy n2 = LazyKt.lazy(new e(this, 24));
    public final ObservableField p2 = new ObservableField();
    public final Lazy q2 = LazyKt.lazy(new e(this, 25));
    public final Lazy r2 = LazyKt.lazy(new e(this, 0));
    public final Lazy s2 = LazyKt.lazy(new e(this, 1));
    public final Lazy t2 = LazyKt.lazy(new e(this, 3));
    public final Lazy u2 = LazyKt.lazy(new e(this, 4));
    public final Lazy v2 = LazyKt.lazy(new in.swiggy.android.discovery.utils.cache.c(9));
    public final Lazy x2 = LazyKt.lazy(new e(this, 5));
    public final Lazy y2 = LazyKt.lazy(new e(this, 6));
    public final Lazy z2 = LazyKt.lazy(new e(this, 7));
    public final ObservableInt A2 = new ObservableInt(0);

    public final in.swiggy.android.commons.utils.a R3() {
        in.swiggy.android.commons.utils.a aVar = this.r;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    public final AppType S3() {
        return (AppType) this.y1.getF87262a();
    }

    public final ICartService T3() {
        ICartService iCartService = this.x;
        if (iCartService != null) {
            return iCartService;
        }
        Intrinsics.l("cartService");
        throw null;
    }

    public final in.swiggy.android.commons.utils.contextservice.c U3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f43771l;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.dish.impl.a V3() {
        return this.D;
    }

    public final IFeatureFlags W3() {
        IFeatureFlags iFeatureFlags = this.z;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final in.swiggy.android.dls.addbutton.g X3() {
        return (in.swiggy.android.dls.addbutton.g) this.z2.getF87262a();
    }

    public final int Y3() {
        in.swiggy.android.apputils.f fVar = this.B;
        if (fVar == null) {
            Intrinsics.l("flowUtil");
            throw null;
        }
        if (fVar.b.b) {
            MenuItem menuItem = this.f43766g;
            if (menuItem != null) {
                return ((in.swiggy.android.docart.cart.a) T3().getDineoutCart()).e(menuItem);
            }
            return 0;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.C;
        if (aVar != null) {
            return aVar.c0(this.f43766g);
        }
        Intrinsics.l("cart");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k Z3() {
        in.swiggy.android.mvvm.services.k kVar = this.f43770k;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final SharedPreferences a4() {
        SharedPreferences sharedPreferences = this.f43772m;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    @Override // in.swiggy.android.menucommons.helpers.a
    public final ListingMenuItem b3() {
        MenuItem menuItem = this.f43766g;
        if (menuItem == null) {
            menuItem = new MenuItem();
        }
        Restaurant restaurant = this.f43767h;
        if (restaurant == null) {
            restaurant = new Restaurant();
        }
        return new ListingMenuItem(menuItem, restaurant, null, null, null, 28, null);
    }

    public final boolean b4() {
        MenuItem menuItem = this.f43766g;
        return menuItem != null && menuItem.mIsMealItem;
    }

    public final in.swiggy.android.analytics.interfaces.a c4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.o;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    public final void d4(MenuItem menuItem, Restaurant restaurant) {
        ICartService iCartServiceT3 = T3();
        IFeatureFlags iFeatureFlagsW3 = W3();
        in.swiggy.android.repositories.interfaces.a aVar = this.A;
        if (aVar == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        in.swiggy.dls.componentkit.srp.d dVarY = h0.y(restaurant, menuItem, iCartServiceT3, iFeatureFlagsW3, aVar, true);
        this.V = dVarY;
        ObservableBoolean observableBoolean = this.i2;
        ObservableInt observableInt = this.h2;
        if (dVarY != null) {
            this.U.f(new r0(dVarY, Z3(), null));
            observableInt.f(0);
            observableBoolean.f(h0.u(restaurant, T3(), W3()));
        } else {
            observableInt.f(8);
            observableBoolean.f(false);
        }
        this.l2 = observableInt.b != 0;
        m4();
    }

    public final void e4() {
        if (this.Q.b != null) {
            this.S.f(false);
        }
    }

    public final void f4() {
        if (this.Q.b != null) {
            this.S.f(true);
        }
    }

    public final void g4(int i2, String str) {
        LinkedHashMap linkedHashMap;
        AnalyticsData analyticsData = this.X;
        if (analyticsData != null) {
            Map<String, String> extraData = this.p0;
            if (extraData == null) {
                extraData = analyticsData.getExtraData();
            }
            if (extraData != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(extraData);
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.C;
                if (aVar == null) {
                    Intrinsics.l("cart");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = aVar.B().iterator();
                while (it.hasNext()) {
                    arrayList.add(((MenuItemInCart) it.next()).m().mId);
                }
                linkedHashMap2.put("soft_cart_items", arrayList.toString());
                Restaurant restaurant = this.f43767h;
                MenuItem menuItem = this.f43766g;
                if (restaurant != null && menuItem != null) {
                    linkedHashMap2.putAll(new LinkedHashMap(h0.C(restaurant, linkedHashMap2, menuItem, T3(), W3())));
                }
                linkedHashMap = linkedHashMap2;
            } else {
                linkedHashMap = null;
            }
            c4().d((linkedHashMap == null || linkedHashMap.isEmpty()) ? c4().f(i2, analyticsData.getScreenName(), str, analyticsData.getValue(), analyticsData.getContext()) : c4().s(analyticsData.getScreenName(), str, analyticsData.getValue(), i2, analyticsData.getContext(), linkedHashMap));
        }
    }

    public final void h4(Bundle bundle) {
        this.f43769j = bundle;
    }

    public final void i4(in.swiggy.android.repositories.cart.interfaces.cart.a aVar) {
        aVar.getClass();
        this.C = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:67:0x0147  */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        boolean z;
        String str;
        String str2;
        AddButtonConfiguration addButtonConfiguration;
        if (this.x != null) {
            T3().setOnCartChangedListener(this);
        }
        Bundle bundle = this.f43769j;
        if (bundle != null) {
            Serializable serializable = bundle.getSerializable("menu_details");
            this.f43766g = (serializable == null || !(serializable instanceof MenuItem)) ? null : (MenuItem) serializable;
            Serializable serializable2 = bundle.getSerializable("restaurant");
            this.f43767h = (serializable2 == null || !(serializable2 instanceof Restaurant)) ? null : (Restaurant) serializable2;
            Serializable serializable3 = bundle.getSerializable("item_analytics_data");
            this.X = (serializable3 == null || !(serializable3 instanceof AnalyticsData)) ? null : (AnalyticsData) serializable3;
            Serializable serializable4 = bundle.getSerializable("rx_analytics_data");
            this.Y = (serializable4 == null || !(serializable4 instanceof AnalyticsData)) ? null : (AnalyticsData) serializable4;
            this.Z = bundle.getBoolean("enable_dish_ads");
            Serializable serializable5 = bundle.getSerializable("search_result_data");
            this.c0 = (serializable5 == null || !(serializable5 instanceof HashMap)) ? null : (HashMap) serializable5;
            Serializable serializable6 = bundle.getSerializable("search_context");
            this.A0 = (serializable6 == null || !(serializable6 instanceof RequestContextMetadata)) ? null : (RequestContextMetadata) serializable6;
            this.C0 = bundle.getBoolean("show_restaurant");
            Serializable serializable7 = bundle.getSerializable("extra_data");
            this.p0 = (serializable7 == null || !(serializable7 instanceof HashMap)) ? null : (HashMap) serializable7;
            this.Y1 = bundle.getBoolean("launched_from_search_page");
            this.Z1 = bundle.getBoolean("aip_unserviceable");
            String string = bundle.getString("add_button_configuration");
            if (string != null) {
                kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                aVar.getClass();
                addButtonConfiguration = (AddButtonConfiguration) aVar.b(string, AddButtonConfiguration.INSTANCE.serializer());
            } else {
                addButtonConfiguration = null;
            }
            this.f43768i = addButtonConfiguration;
        }
        com.facebook.appevents.internal.e.P(a4(), "launched_from_search_page", Boolean.valueOf(this.Y1));
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = T3().getCart();
        cart.getClass();
        this.C = cart;
        this.c1.f((int) Z3().s(in.swiggy.android.dls.h.spacing_large));
        Lazy lazy = this.F;
        Boolean bool = (Boolean) lazy.getF87262a();
        Boolean bool2 = Boolean.TRUE;
        boolean zE = Intrinsics.e(bool, bool2);
        Lazy lazy2 = this.E;
        boolean z2 = false;
        if (zE && (str2 = (String) lazy2.getF87262a()) != null && str2.length() == 0) {
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            f fVar = new f(ref$BooleanRef, 0);
            in.swiggy.android.dish.impl.a aVar2 = this.D;
            aVar2.getClass();
            aVar2.f43725a.setValue(new l(new r(fVar)));
            if (ref$BooleanRef.f87424a || b4() || this.Z1) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        this.e1.f(z);
        if (Intrinsics.e((Boolean) lazy.getF87262a(), bool2) && (str = (String) lazy2.getF87262a()) != null && com.google.android.play.core.appupdate.b.v0(str) && !this.Z1 && !b4()) {
            z2 = true;
        }
        this.g1.f(z2);
        MenuItem menuItem = this.f43766g;
        this.w2 = p0.e(new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, menuItem != null ? menuItem.mRestaurantId : null), new Pair("id", menuItem != null ? menuItem.mId : null));
        Restaurant restaurant = this.f43767h;
        MenuItem menuItem2 = this.f43766g;
        Function2 function2 = new Function2() { // from class: in.swiggy.android.dish.pdp.viewmodels.d
            /* JADX WARN: Code duplicated, block: B:132:0x0319  */
            /* JADX WARN: Code duplicated, block: B:141:0x0369  */
            /* JADX WARN: Multi-variable type inference failed */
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
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                final int i2;
                boolean z3;
                int i3;
                String str3;
                String title;
                String subTitle;
                Integer numV;
                boolean z4;
                String str4;
                v vVar;
                String textColor;
                TextStyleV2 textStyleV2L0;
                LabelFont textFontName;
                DlsFontV2 dlsFontV2B0;
                String text;
                h hVar = this.f43759a;
                Restaurant restaurant2 = (Restaurant) obj;
                MenuItem menuItem3 = (MenuItem) obj2;
                restaurant2.getClass();
                menuItem3.getClass();
                AppType appTypeS3 = hVar.S3();
                appTypeS3.getClass();
                hVar.M = new n(restaurant2, menuItem3, hVar.U3(), hVar.Z3(), "layout_size_large", false, false, in.swiggy.android.dish.utils.b.f43848a[appTypeS3.ordinal()] == 1 ? new in.swiggy.android.dish.datamodel.a() : null, hVar.S3(), 224);
                in.swiggy.android.mvvm.services.k kVarZ3 = hVar.Z3();
                IFeatureFlags iFeatureFlagsW3 = hVar.W3();
                in.swiggy.android.repositories.interfaces.b bVar = hVar.n;
                if (bVar == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                hVar.P = new in.swiggy.android.menucommons.viewmodel.b(menuItem3, kVarZ3, iFeatureFlagsW3, bVar);
                ObservableField observableField = hVar.Q;
                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) hVar.R3()).a())) {
                    ObservableField observableField2 = hVar.T;
                    j jVar = hVar.q;
                    if (jVar == null) {
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                    }
                    in.swiggy.android.commonsui.utils.dls.a aVarB = j.b(jVar, false, null, null, false, false, 511);
                    i iVar = hVar.p;
                    if (iVar == null) {
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    }
                    observableField2.f(new in.swiggy.android.dls.imageloading.d(aVarB, i.c(iVar, in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 26)));
                    PriceComparisonComms priceComparisonComms = menuItem3.priceComparisonComms;
                    if (priceComparisonComms == null || priceComparisonComms.getData().isEmpty()) {
                        vVar = null;
                    } else {
                        ArrayList<PriceComparisonCommsItem> data = priceComparisonComms.getData();
                        ArrayList arrayList = new ArrayList(b0.q(data, 10));
                        for (PriceComparisonCommsItem priceComparisonCommsItem : data) {
                            String assetType = priceComparisonCommsItem.getAssetType();
                            if (assetType == null) {
                                assetType = "";
                            }
                            boolean zK = StringsKt.K(assetType, "LOTTIE", true);
                            PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
                            PriceComparisonHeaderStyling headerStyling = textbox != null ? textbox.getHeaderStyling() : null;
                            String assetId = priceComparisonCommsItem.getAssetId();
                            String str5 = assetId == null ? "" : assetId;
                            PriceComparisonTextBox textbox2 = priceComparisonCommsItem.getTextbox();
                            String str6 = (textbox2 == null || (text = textbox2.getText()) == null) ? "" : text;
                            int textSize = headerStyling != null ? headerStyling.getTextSize() : 14;
                            if (headerStyling == null || (textColor = headerStyling.getTextColor()) == null) {
                                textColor = "";
                            }
                            TextColor textColorC = in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis");
                            if (headerStyling == null || (textFontName = headerStyling.getTextFontName()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(textFontName, DlsFontV2.V2OverlineNeutralRegular)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                                textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                            }
                            arrayList.add(new u(str5, zK, str6, textSize, textColorC, textStyleV2L0, headerStyling != null ? headerStyling.getMaxLines() : 1, false));
                        }
                        vVar = new v(arrayList, priceComparisonComms.getIsAnimationEnabled() && arrayList.size() >= 2);
                    }
                    observableField.f(vVar);
                    ObservableInt observableInt = hVar.R;
                    Lazy lazy3 = f0.f30325a;
                    observableInt.f(f0.a(hVar.W3()).f30322a);
                    hVar.S.f(observableField.b != null);
                }
                MenuItemFullDetailsViewModelV4$init$1$1 menuItemFullDetailsViewModelV4$init$1$1 = new MenuItemFullDetailsViewModelV4$init$1$1(0, hVar, h.class, "onRestaurantClick", "onRestaurantClick()V", 0);
                in.swiggy.android.commons.utils.contextservice.c cVarU3 = hVar.U3();
                in.swiggy.android.mvvm.services.k kVarZ4 = hVar.Z3();
                in.swiggy.android.repositories.interfaces.b bVar2 = hVar.n;
                if (bVar2 == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                SharedPreferences sharedPreferencesA4 = hVar.a4();
                in.swiggy.android.apputils.configurablerating.b bVar3 = hVar.y;
                if (bVar3 == null) {
                    Intrinsics.l("configurableRatingUtil");
                    throw null;
                }
                IFeatureFlags iFeatureFlagsW4 = hVar.W3();
                i iVar2 = hVar.p;
                if (iVar2 == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                j jVar2 = hVar.q;
                if (jVar2 == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                final int i4 = 0;
                String str7 = "";
                hVar.N = new k(restaurant2, menuItemFullDetailsViewModelV4$init$1$1, cVarU3, kVarZ4, null, bVar2, sharedPreferencesA4, bVar3, false, null, iFeatureFlagsW4, jVar2, iVar2, false, null, null, (in.swiggy.android.widget.restaurant.commons.model.a) hVar.A1.getF87262a(), null, null, 902688);
                hVar.O = new in.swiggy.android.dish.dishviewmodels.g((String) hVar.H.getF87262a(), com.google.android.play.core.appupdate.b.v0((String) hVar.H.getF87262a()), false);
                String str8 = menuItem3.mImagePath;
                hVar.p1 = !(str8 == null || str8.length() == 0);
                ObservableField observableField3 = hVar.W;
                MenuItem menuItem4 = hVar.f43766g;
                List<MenuSpecialItemCategoryTags> list = menuItem4 != null ? menuItem4.newSpecialCategoryTags : null;
                observableField3.f(new in.swiggy.android.dish.dishviewmodels.l(menuItem4, !(list == null || list.isEmpty())));
                MenuItem menuItem5 = hVar.f43766g;
                if (menuItem5 != null && (str4 = menuItem5.mId) != null && hVar.x != null) {
                    in.swiggy.android.apputils.f fVar2 = hVar.B;
                    if (fVar2 == null) {
                        Intrinsics.l("flowUtil");
                        throw null;
                    }
                    io.reactivex.d dVarSubscribeDineoutItemChanged = fVar2.b.b ? hVar.T3().subscribeDineoutItemChanged(str4) : hVar.T3().subscribeMenuItemChanged(str4);
                    io.reactivex.disposables.a aVar3 = hVar.X1;
                    a0 a0VarI = dVarSubscribeDineoutItemChanged.i(io.reactivex.android.schedulers.b.a());
                    final f fVar3 = new f(hVar, 1);
                    final int i5 = 2;
                    io.reactivex.functions.b bVar4 = new io.reactivex.functions.b() { // from class: in.swiggy.android.dish.pdp.viewmodels.g
                        @Override // io.reactivex.functions.b
                        public final void accept(Object obj3) {
                            int i6 = i5;
                            Function1 function1 = fVar3;
                            switch (i6) {
                                case 0:
                                    ((androidx.compose.foundation.i) function1).invoke(obj3);
                                    break;
                                case 1:
                                    ((in.swiggy.android.dish.dishviewmodels.f0) function1).invoke(obj3);
                                    break;
                                case 2:
                                    ((f) function1).invoke(obj3);
                                    break;
                                default:
                                    ((in.swiggy.android.dish.dishviewmodels.f0) function1).invoke(obj3);
                                    break;
                            }
                        }
                    };
                    final in.swiggy.android.dish.dishviewmodels.f0 f0Var = new in.swiggy.android.dish.dishviewmodels.f0(hVar, 5);
                    final int i6 = 3;
                    aVar3.b(a0VarI.l(bVar4, new io.reactivex.functions.b() { // from class: in.swiggy.android.dish.pdp.viewmodels.g
                        @Override // io.reactivex.functions.b
                        public final void accept(Object obj3) {
                            int i7 = i6;
                            Function1 function1 = f0Var;
                            switch (i7) {
                                case 0:
                                    ((androidx.compose.foundation.i) function1).invoke(obj3);
                                    break;
                                case 1:
                                    ((in.swiggy.android.dish.dishviewmodels.f0) function1).invoke(obj3);
                                    break;
                                case 2:
                                    ((f) function1).invoke(obj3);
                                    break;
                                default:
                                    ((in.swiggy.android.dish.dishviewmodels.f0) function1).invoke(obj3);
                                    break;
                            }
                        }
                    }));
                }
                hVar.d4(menuItem3, restaurant2);
                if (hVar.V != null) {
                    io.reactivex.disposables.a aVar4 = hVar.X1;
                    a0 a0VarI2 = hVar.T3().subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a());
                    final androidx.compose.foundation.i iVar3 = new androidx.compose.foundation.i(29, hVar, restaurant2, menuItem3);
                    io.reactivex.functions.b bVar5 = new io.reactivex.functions.b() { // from class: in.swiggy.android.dish.pdp.viewmodels.g
                        @Override // io.reactivex.functions.b
                        public final void accept(Object obj3) {
                            int i7 = i4;
                            Function1 function1 = iVar3;
                            switch (i7) {
                                case 0:
                                    ((androidx.compose.foundation.i) function1).invoke(obj3);
                                    break;
                                case 1:
                                    ((in.swiggy.android.dish.dishviewmodels.f0) function1).invoke(obj3);
                                    break;
                                case 2:
                                    ((f) function1).invoke(obj3);
                                    break;
                                default:
                                    ((in.swiggy.android.dish.dishviewmodels.f0) function1).invoke(obj3);
                                    break;
                            }
                        }
                    };
                    final in.swiggy.android.dish.dishviewmodels.f0 f0Var2 = new in.swiggy.android.dish.dishviewmodels.f0(hVar, 4);
                    i2 = 1;
                    aVar4.b(a0VarI2.l(bVar5, new io.reactivex.functions.b() { // from class: in.swiggy.android.dish.pdp.viewmodels.g
                        @Override // io.reactivex.functions.b
                        public final void accept(Object obj3) {
                            int i7 = i2;
                            Function1 function1 = f0Var2;
                            switch (i7) {
                                case 0:
                                    ((androidx.compose.foundation.i) function1).invoke(obj3);
                                    break;
                                case 1:
                                    ((in.swiggy.android.dish.dishviewmodels.f0) function1).invoke(obj3);
                                    break;
                                case 2:
                                    ((f) function1).invoke(obj3);
                                    break;
                                default:
                                    ((in.swiggy.android.dish.dishviewmodels.f0) function1).invoke(obj3);
                                    break;
                            }
                        }
                    }));
                } else {
                    i2 = 1;
                }
                ObservableBoolean observableBoolean = hVar.L;
                Boolean boolValueOf = Boolean.valueOf(menuItem3.y());
                Boolean bool3 = Boolean.TRUE;
                if (boolValueOf.equals(bool3)) {
                    String strM = menuItem3.m();
                    if (Intrinsics.e(strM != null ? Boolean.valueOf(StringsKt.T(strM)) : null, bool3)) {
                        z3 = i2;
                    } else {
                        z3 = 0;
                    }
                } else {
                    z3 = 0;
                }
                observableBoolean.f(z3);
                hVar.K.f(hVar.Y3());
                hVar.A2.f(hVar.Y3());
                int iD = ((in.swiggy.android.commons.utils.contextservice.b) hVar.U3()).b.d();
                in.swiggy.android.commons.utils.contextservice.c cVarU4 = hVar.U3();
                if (com.facebook.appevents.c.f15950a) {
                    in.swiggy.android.commons.utils.contextservice.b bVar6 = (in.swiggy.android.commons.utils.contextservice.b) cVarU4;
                    float fT = bVar6.t();
                    if (fT <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        z4 = false;
                    } else {
                        in.swiggy.android.commons.utils.j jVar3 = bVar6.b;
                        z4 = in.swiggy.android.discovery.viewmodels.l.z((int) (Math.min(jVar3.d(), jVar3.c()) / fT));
                    }
                    if (z4) {
                        i3 = i2;
                    } else {
                        i3 = 0;
                    }
                } else {
                    i3 = 0;
                }
                ObservableInt observableInt2 = hVar.f43764e;
                if (i3 != 0 && (numV = in.swiggy.android.discovery.services.b0.V(iD)) != null) {
                    iD = numV.intValue();
                }
                observableInt2.f(iD);
                hVar.c2 = hVar.Z3().n(in.swiggy.android.commonsui.ui.g.dimen_150dp);
                hVar.f43763d.f((int) (((double) hVar.f43764e.b) / 1.519d));
                hVar.f43765f.f(menuItem3.mName);
                ObservableField observableField4 = hVar.I;
                boolean zU = menuItem3.u();
                Lazy lazy4 = hVar.n2;
                observableField4.f(zU ? ((Boolean) lazy4.getF87262a()).booleanValue() ? new SpannableString(m.Q(menuItem3.g())) : new SpannableString(m.Q(menuItem3.f())) : ((Boolean) lazy4.getF87262a()).booleanValue() ? new SpannableString(m.Q(menuItem3.i())) : new SpannableString(m.Q(menuItem3.h())));
                hVar.J.f(menuItem3.u() ? new SpannableString(menuItem3.h()) : new SpannableString(str7));
                if (menuItem3.v()) {
                    n nVar = hVar.M;
                    if (nVar == null) {
                        Intrinsics.l("dishHeaderViewModel");
                        throw null;
                    }
                    if (!nVar.a()) {
                        List<ItemLevelOfferTags> list2 = menuItem3.itemLevelOfferTag;
                        list2.getClass();
                        ItemLevelOfferTags itemLevelOfferTags = (ItemLevelOfferTags) CollectionsKt.firstOrNull(list2);
                        if (itemLevelOfferTags == null || (title = itemLevelOfferTags.getTitle()) == null) {
                            title = str7;
                        }
                        List<ItemLevelOfferTags> list3 = menuItem3.itemLevelOfferTag;
                        list3.getClass();
                        ItemLevelOfferTags itemLevelOfferTags2 = (ItemLevelOfferTags) CollectionsKt.firstOrNull(list3);
                        if (itemLevelOfferTags2 != null && (subTitle = itemLevelOfferTags2.getSubTitle()) != null) {
                            str7 = subTitle;
                        }
                        if (!StringsKt.T(title) || !StringsKt.T(str7)) {
                            hVar.W1 = StringsKt.u0(title + " " + str7).toString();
                        }
                    }
                }
                hVar.k2 = menuItem3.u();
                hVar.l2 = hVar.h2.b != 0 ? i2 : 0;
                hVar.m4();
                hVar.b2 = new ObservableBoolean((menuItem3.mIsInStock || (str3 = menuItem3.outOfStockImageId) == null || str3.length() == 0) ? 0 : i2);
                in.swiggy.android.commons.utils.contextservice.c cVarU5 = hVar.U3();
                int i7 = hVar.c2;
                hVar.d2 = ((in.swiggy.android.commons.utils.contextservice.b) cVarU5).z(i7, i7, menuItem3.outOfStockImageId, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVarU5).r() : null, hVar.w2, false, false);
                hVar.e2 = in.swiggy.android.commons.utils.contextservice.c.h(hVar.U3(), menuItem3.outOfStockImageId, false, hVar.w2);
                if (hVar.b4()) {
                    ObservableField observableField5 = hVar.p2;
                    in.swiggy.android.dls.addbutton.g gVarX3 = hVar.X3();
                    ObservableInt observableInt3 = hVar.K;
                    boolean z5 = hVar.Z1;
                    in.swiggy.android.tejas.feature.meal.a aVar5 = in.swiggy.android.tejas.feature.meal.a.INSTANCE;
                    IFeatureFlags iFeatureFlagsW5 = hVar.W3();
                    aVar5.getClass();
                    String strA = in.swiggy.android.tejas.feature.meal.a.a(iFeatureFlagsW5);
                    d0 viewModelScope = ViewModelKt.getViewModelScope(hVar);
                    gVarX3.getClass();
                    observableInt3.getClass();
                    viewModelScope.getClass();
                    String strH = menuItem3.h();
                    String strF = menuItem3.f();
                    Double d2 = menuItem3.mFinalPrice;
                    if (d2 == null || d2.doubleValue() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || StringsKt.T(strF) || strF.equals(strH)) {
                        strF = null;
                    }
                    String strM2 = menuItem3.m();
                    boolean z6 = menuItem3.mIsInStock;
                    observableField5.f(new in.swiggy.android.dish.pdp.views.b(strF == null ? strH : strF, strA, strF != null ? strH : null, observableInt3, gVarX3, null, null, (!z6 || z5) ? i2 : 0, !z6 ? strM2 : null, viewModelScope, null, null));
                }
                return Unit.f87273a;
            }
        };
        if (restaurant == null || menuItem2 == null) {
            return;
        }
        function2.invoke(restaurant, menuItem2);
    }

    public final void j4(ICartService iCartService) {
        this.x = iCartService;
    }

    public final void k4(androidx.camera.view.c cVar) {
        this.o2 = cVar;
    }

    public final void l4(boolean z) {
        SharedPreferences.Editor editorEdit = a4().edit();
        editorEdit.putBoolean("CART_CHANGED", true);
        editorEdit.putBoolean("IS_CART_CHANGED_FROM_MENU", z);
        editorEdit.apply();
    }

    public final void m4() {
        int i2;
        if (b4()) {
            i2 = 8;
        } else {
            i2 = (this.k2 && this.l2) ? 4 : 0;
        }
        this.f2.f(i2);
        this.g2.f((!this.k2 || b4() || this.l2) ? 8 : 0);
        this.j2.f((this.k2 && !b4() && this.l2) ? 0 : 8);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.a
    public final void onCartChanged() {
        if (a4().getBoolean("launched_from_search_page", false)) {
            l4(false);
        }
        a4().edit().remove("launched_from_search_page").apply();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.X1.dispose();
        this.o2 = null;
        if (this.x != null) {
            T3().removeOnCartChangedListener(this);
        }
        super.onCleared();
    }

    @Override // in.swiggy.android.menucommons.helpers.a
    public final ObservableInt w0() {
        return this.A2;
    }
}
