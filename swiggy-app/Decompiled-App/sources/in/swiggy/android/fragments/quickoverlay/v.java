package in.swiggy.android.fragments.quickoverlay;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.ImageSpan;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.assure.v1.x0;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.CommonAppApplication;
import in.swiggy.android.activities.PDPLaunchType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.deeplinks.processor.DiscoveryScreenLinkProcessor;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.giftingCartKit.models.GiftingItemType;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.imCart.y;
import in.swiggy.android.imPdp.viewmodels.i0;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.BadgeType;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.Icon;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.InstamartProductRating;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.RxTag;
import in.swiggy.android.instamart_base.product.SlotInfo;
import in.swiggy.android.instamart_base.product.VariantSla;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_overlay_kit.util.PDPType;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.searchresults.ListingDecoratorEngineSource;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuAttributes;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantAvailability;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModel;
import in.swiggy.android.tejas.giftStore.models.ProductCardWidgetDataModelKt;
import in.swiggy.dls.im.componentkit.items.a0;
import in.swiggy.dls.im.componentkit.items.d0;
import in.swiggy.dls.im.componentkit.items.e0;
import in.swiggy.dls.im.componentkit.items.q0;
import in.swiggy.dls.im.componentkit.items.y0;
import in.swiggy.dls.im.componentkit.items.z;
import io.reactivex.internal.operators.flowable.m0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.collections.x;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.u1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.imCart.listeners.b, in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a, in.swiggy.android.widget.instamart.item.kit.g, in.swiggy.android.instamart_widgets_kit.pdp.a, in.swiggy.android.listingkit.handlers.c {
    public in.swiggy.android.giftingCart.d A;
    public boolean A0;
    public PDPLaunchType A1;
    public final ObservableInt A2;
    public final Lazy A3;
    public in.swiggy.android.commonsui.exoplayerpool.c B;
    public final ObservableField B2;
    public final Lazy B3;
    public dagger.a C;
    public HashMap C0;
    public PDPType C1;
    public final ObservableField C2;
    public final ObservableBoolean C3;
    public dagger.a D;
    public final ObservableBoolean D2;
    public final Lazy D3;
    public dagger.a E;
    public final ObservableField E2;
    public final Lazy E3;
    public Set F;
    public final ObservableField F2;
    public final Lazy F3;
    public Set G;
    public final ObservableField G2;
    public final Lazy G3;
    public dagger.a H;
    public final ObservableField H2;
    public final Lazy H3;
    public in.swiggy.android.instamart.repository.f I;
    public final ObservableField I2;
    public final Lazy I3;
    public in.swiggy.android.analytics.impl.a J;
    public final ObservableBoolean J2;
    public final Lazy J3;
    public in.swiggy.android.repositories.interfaces.a K;
    public final ObservableInt K2;
    public final Lazy K3;
    public in.swiggy.android.instamart.repository.k L;
    public final ObservableField L2;
    public final Lazy L3;
    public in.swiggy.android.instamart.repository.a M;
    public final ObservableBoolean M2;
    public final Lazy M3;
    public in.swiggy.koordinates.compass.core.b N;
    public final ObservableField N2;
    public final Lazy N3;
    public in.swiggy.android.viewmodelfactoryutils.l O;
    public final ObservableField O2;
    public final ObservableField O3;
    public dagger.a P;
    public final ObservableBoolean P2;
    public final in.swiggy.android.dls.titleBar.delegate.f P3;
    public dagger.a Q;
    public final ObservableField Q2;
    public final com.google.android.material.internal.l Q3;
    public dagger.a R;
    public final ObservableArrayList R2;
    public final Lazy R3;
    public dagger.b S;
    public in.swiggy.android.tejas.commons.feature.c S2;
    public final in.swiggy.android.mxn.grid.helpers.f S3;
    public dagger.b T;
    public q0 T1;
    public final ObservableBoolean T2;
    public final in.swiggy.android.mxn.grid.helpers.f T3;
    public dagger.a U;
    public boolean U1;
    public final ArrayList U2;
    public final j0 U3;
    public Set V;
    public Variation V1;
    public final ObservableArrayList V2;
    public final j0 V3;
    public Set W;
    public boolean W1;
    public final ObservableArrayList W2;
    public String W3;
    public Set X;
    public boolean X1;
    public final ObservableBoolean X2;
    public final ObservableBoolean X3;
    public dagger.a Y;
    public u1 Y1;
    public final ObservableField Y2;
    public final ObservableField Y3;
    public in.swiggy.android.mxn.grid.nativemxn.j Z;
    public boolean Z1;
    public final ObservableInt Z2;
    public final com.google.android.gms.dynamic.d Z3;
    public boolean a2;
    public final ObservableBoolean a3;
    public z a4;
    public boolean b2;
    public final ObservableBoolean b3;
    public final Lazy b4;
    public dagger.a c0;
    public ArrayList c1;
    public boolean c2;
    public final ObservableBoolean c3;
    public final Lazy c4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f51502d;
    public final Lazy d2;
    public final ObservableBoolean d3;
    public final Lazy d4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f51503e;
    public IMProductWithAnalytics e1;
    public final ObservableBoolean e2;
    public final ObservableBoolean e3;
    public final Lazy e4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f51504f;
    public final ObservableField f2;
    public final ObservableBoolean f3;
    public boolean f4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f51505g;
    public Map g1;
    public final ObservableBoolean g2;
    public final ObservableBoolean g3;
    public String g4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commonsui.lifecycle.a f51506h;
    public final ObservableBoolean h2;
    public final ObservableField h3;
    public String h4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f51507i;
    public final ObservableBoolean i2;
    public final ObservableInt i3;
    public final k i4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f51508j;
    public final ObservableBoolean j2;
    public final ObservableField j3;
    public final j0 j4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f51509k;
    public final ObservableBoolean k2;
    public final ObservableField k3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public SharedPreferences f51510l;
    public final ObservableBoolean l2;
    public final ObservableField l3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public dagger.a f51511m;
    public final ObservableBoolean m2;
    public final ObservableField m3;
    public in.swiggy.android.widget.instamart.item.kit.analytics.b n;
    public final ObservableBoolean n2;
    public final Lazy n3;
    public in.swiggy.android.services.f o;
    public final ObservableField o2;
    public final ObservableField o3;
    public in.swiggy.android.listingkit.interfaces.k p;
    public boolean p0;
    public ProductCardWidgetDataModel p1;
    public final ObservableBoolean p2;
    public final ObservableField p3;
    public dagger.a q;
    public final ObservableBoolean q2;
    public final ObservableField q3;
    public in.swiggy.android.imCart.shipment.a r;
    public final ObservableBoolean r2;
    public final ObservableBoolean r3;
    public Set s;
    public final ObservableBoolean s2;
    public final ObservableInt s3;
    public in.swiggy.android.instamart.provider.a t;
    public final ObservableField t2;
    public final ObservableInt t3;
    public IFeatureFlags u;
    public final ObservableField u2;
    public final ObservableBoolean u3;
    public in.swiggy.android.apputils.usecase.a v;
    public final ObservableBoolean v2;
    public final ObservableBoolean v3;
    public SharedPreferences w;
    public final ObservableField w2;
    public in.swiggy.android.mxn.instamart.pdp.a w3;
    public in.swiggy.android.analytics.interfaces.a x;
    public String x1;
    public final ObservableField x2;
    public in.swiggy.android.instamart_overlay_kit.data.a x3;
    public dagger.a y;
    public String y1;
    public final ObservableField y2;
    public final Lazy y3;
    public y z;
    public final ObservableBoolean z2;
    public final Lazy z3;

    public v(in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.lifecycle.a aVar) {
        jVar.getClass();
        iVar.getClass();
        cVar.getClass();
        kVar.getClass();
        this.f51502d = jVar;
        this.f51503e = iVar;
        this.f51504f = cVar;
        this.f51505g = kVar;
        this.f51506h = aVar;
        this.f51507i = new ObservableInt(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_11dp));
        this.f51508j = LazyKt.lazy(new in.swiggy.android.food.pmm.g(16));
        this.f51509k = LazyKt.lazy(new r(this, 7));
        this.A1 = PDPLaunchType.INVALID;
        this.C1 = PDPType.INVALID;
        this.U1 = true;
        this.W1 = true;
        this.d2 = LazyKt.lazy(new r(this, 12));
        this.e2 = new ObservableBoolean(false);
        this.f2 = new ObservableField(new Pair(null, -1));
        this.g2 = new ObservableBoolean(false);
        this.h2 = new ObservableBoolean(false);
        this.i2 = new ObservableBoolean(false);
        this.j2 = new ObservableBoolean(false);
        this.k2 = new ObservableBoolean(false);
        this.l2 = new ObservableBoolean(false);
        this.m2 = new ObservableBoolean(false);
        this.n2 = new ObservableBoolean(true);
        this.o2 = new ObservableField("");
        this.p2 = new ObservableBoolean(false);
        this.q2 = new ObservableBoolean(false);
        new SpannableStringBuilder("");
        new ArrayList();
        this.r2 = new ObservableBoolean(false);
        this.s2 = new ObservableBoolean(false);
        this.t2 = new ObservableField("");
        this.u2 = new ObservableField("");
        this.v2 = new ObservableBoolean(false);
        this.w2 = new ObservableField();
        this.x2 = new ObservableField();
        this.y2 = new ObservableField("");
        this.z2 = new ObservableBoolean(false);
        this.A2 = new ObservableInt(8);
        this.B2 = new ObservableField();
        this.C2 = new ObservableField("");
        this.D2 = new ObservableBoolean(false);
        this.E2 = new ObservableField("");
        this.F2 = new ObservableField("");
        this.G2 = new ObservableField();
        Boolean bool = Boolean.FALSE;
        this.H2 = new ObservableField(bool);
        this.I2 = new ObservableField("");
        this.J2 = new ObservableBoolean(false);
        this.K2 = new ObservableInt(0);
        this.L2 = new ObservableField();
        this.M2 = new ObservableBoolean(true);
        this.N2 = new ObservableField(kVar.getString(in.swiggy.dls.im.componentkit.g.im_ck_sold_out));
        this.O2 = new ObservableField(0);
        this.P2 = new ObservableBoolean(true);
        this.Q2 = new ObservableField();
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.R2 = observableArrayList;
        new LinkedHashMap();
        this.T2 = new ObservableBoolean(true);
        this.U2 = new ArrayList();
        ObservableArrayList observableArrayList2 = new ObservableArrayList();
        this.V2 = observableArrayList2;
        this.W2 = new ObservableArrayList();
        this.X2 = new ObservableBoolean(false);
        this.Y2 = new ObservableField(new a0(0, 0, "", false, true, false, null, null, null, 2016));
        this.Z2 = new ObservableInt(8);
        this.a3 = new ObservableBoolean(false);
        this.b3 = new ObservableBoolean(false);
        this.c3 = new ObservableBoolean(true);
        this.d3 = new ObservableBoolean(true);
        this.e3 = new ObservableBoolean(false);
        this.f3 = new ObservableBoolean(true);
        this.g3 = new ObservableBoolean(true);
        this.h3 = new ObservableField(new in.swiggy.dls.im.componentkit.items.productRating.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, in.swiggy.android.dlsutils.e.c(null, "color_positive"), in.swiggy.android.dlsutils.e.c(null, "text_color_high_emphasis"), in.swiggy.android.dlsutils.e.c(null, "text_color_high_emphasis"), new in.swiggy.dls.im.componentkit.items.productRating.a(EmptyList.f87280a, GradientDrawable.Orientation.LEFT_RIGHT), Integer.valueOf(in.swiggy.dls.im.componentkit.c.im_ck_stars), TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, null, null, 15362));
        this.i3 = new ObservableInt(8);
        this.j3 = new ObservableField("");
        this.k3 = new ObservableField(bool);
        this.l3 = new ObservableField(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        this.m3 = new ObservableField(Float.valueOf(1.0f));
        this.n3 = LazyKt.lazy(new r(this, 13));
        this.o3 = new ObservableField();
        this.p3 = new ObservableField();
        this.q3 = new ObservableField();
        this.r3 = new ObservableBoolean(false);
        this.s3 = new ObservableInt(8);
        this.t3 = new ObservableInt(8);
        this.u3 = new ObservableBoolean(false);
        this.v3 = new ObservableBoolean(false);
        this.y3 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new r(this, 14));
        this.z3 = LazyKt.lazy(new r(this, 15));
        this.A3 = LazyKt.lazy(new r(this, 16));
        this.B3 = LazyKt.lazy(new r(this, 17));
        this.C3 = new ObservableBoolean(false);
        this.D3 = LazyKt.lazy(new r(this, 18));
        this.E3 = LazyKt.lazy(new r(this, 19));
        this.F3 = LazyKt.lazy(new r(this, 25));
        this.G3 = LazyKt.lazy(new r(this, 26));
        this.H3 = LazyKt.lazy(new r(this, 27));
        int i2 = 28;
        this.I3 = LazyKt.lazy(new r(this, i2));
        this.J3 = LazyKt.lazy(new r(this, 1));
        this.K3 = LazyKt.lazy(new r(this, 2));
        this.L3 = LazyKt.lazy(new r(this, 3));
        int i3 = 4;
        this.M3 = LazyKt.lazy(new r(this, i3));
        this.N3 = LazyKt.lazy(new r(this, 5));
        this.O3 = new ObservableField(q4(P4(m5())));
        this.P3 = new in.swiggy.android.dls.titleBar.delegate.f(this, i3);
        this.Q3 = new com.google.android.material.internal.l(this, i2);
        this.R3 = LazyKt.lazy(new r(this, 6));
        this.S3 = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, null, null, null, 30);
        this.T3 = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList2, null, null, null, 30);
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.U3 = j0VarB;
        this.V3 = j0VarB;
        new MutableLiveData();
        this.X3 = new ObservableBoolean(false);
        this.Y3 = new ObservableField();
        this.Z3 = new com.google.android.gms.dynamic.d((byte) 0, 17);
        this.b4 = LazyKt.lazy(new r(this, 8));
        this.c4 = LazyKt.lazy(new r(this, 9));
        this.d4 = LazyKt.lazy(new r(this, 10));
        this.e4 = LazyKt.lazy(new r(this, 11));
        this.f4 = true;
        this.i4 = new k(this, 0);
        this.j4 = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
    }

    public static void D5(v vVar, int i2) {
        boolean z = (i2 & 1) == 0;
        boolean z2 = (i2 & 2) == 0;
        if (ProductCardWidgetDataModelKt.isFoodItem(vVar.p1)) {
            return;
        }
        vVar.f4 = true;
        u1 u1Var = vVar.Y1;
        if (u1Var != null) {
            u1Var.e(null);
        }
        vVar.Y1 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(vVar), null, null, new QuickOverlayViewModel$makeAPICall$1(z, z2, vVar, null), 3);
    }

    public static ProductCardWidgetDataModel G5(String str) {
        JsonElement jsonElement;
        JsonObject jsonObject = (JsonObject) in.swiggy.android.tejas.commons.utils.a.a().a(str, JsonObject.class);
        if (jsonObject != null && (jsonElement = jsonObject.get("data")) != null) {
            if (jsonElement.isJsonNull()) {
                jsonElement = null;
            }
            if (jsonElement != null) {
                JsonElement jsonElement2 = jsonObject.get("type");
                String asString = jsonElement2 != null ? jsonElement2.getAsString() : null;
                if (Intrinsics.e(asString, kotlin.jvm.internal.q.a(ProductCardWidgetDataModel.FoodItem.class).f())) {
                    Gson gson = in.swiggy.android.tejas.commons.utils.a.a().f31976a;
                    return (ProductCardWidgetDataModel) (gson == null ? gson.fromJson(jsonElement, ProductCardWidgetDataModel.FoodItem.class) : GsonInstrumentation.fromJson(gson, jsonElement, ProductCardWidgetDataModel.FoodItem.class));
                }
                if (Intrinsics.e(asString, kotlin.jvm.internal.q.a(ProductCardWidgetDataModel.MartItem.class).f())) {
                    Gson gson2 = in.swiggy.android.tejas.commons.utils.a.a().f31976a;
                    return (ProductCardWidgetDataModel) (gson2 == null ? gson2.fromJson(jsonElement, ProductCardWidgetDataModel.MartItem.class) : GsonInstrumentation.fromJson(gson2, jsonElement, ProductCardWidgetDataModel.MartItem.class));
                }
            }
        }
        return null;
    }

    public static ArrayList P5(InstamartProduct instamartProduct) {
        List<Variation> variations = instamartProduct.getVariations();
        ArrayList arrayList = new ArrayList();
        for (Object obj : variations) {
            if (obj instanceof Variation) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static final AnalyticsData R3(v vVar) {
        AnalyticsData analyticsData;
        InstamartProduct item;
        IMProductWithAnalytics iMProductWithAnalytics;
        InstamartProduct item2;
        AnalyticsData analyticsData2;
        Map<String, String> extraData;
        HashMap map = vVar.C0;
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        ArrayList arrayList = vVar.c1;
        if (arrayList != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        }
        IMProductWithAnalytics iMProductWithAnalytics2 = vVar.e1;
        if (iMProductWithAnalytics2 != null && (analyticsData2 = iMProductWithAnalytics2.getAnalyticsData()) != null && (extraData = analyticsData2.getExtraData()) != null) {
            linkedHashMap.putAll(extraData);
        }
        linkedHashMap.put("fullScreen", String.valueOf(vVar.A1 == PDPLaunchType.FULL_SCREEN));
        IMProductWithAnalytics iMProductWithAnalytics3 = vVar.e1;
        linkedHashMap.put("oos-flag", String.valueOf(iMProductWithAnalytics3 == null || (item = iMProductWithAnalytics3.getItem()) == null || !item.isAvailable() || (iMProductWithAnalytics = vVar.e1) == null || (item2 = iMProductWithAnalytics.getItem()) == null || !item2.getInStock()));
        IMProductWithAnalytics iMProductWithAnalytics4 = vVar.e1;
        if (iMProductWithAnalytics4 == null || (analyticsData = iMProductWithAnalytics4.getAnalyticsData()) == null) {
            return null;
        }
        return AnalyticsData.copy$default(analyticsData, null, null, null, null, null, null, null, linkedHashMap, 127, null);
    }

    /* JADX WARN: Code duplicated, block: B:216:0x0379  */
    /* JADX WARN: Code duplicated, block: B:218:0x037c  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public static final Object S3(v vVar, in.swiggy.android.tejas.feature.listing.l lVar, boolean z, boolean z2, ContinuationImpl continuationImpl) throws Throwable {
        QuickOverlayViewModel$handleSuccessResponse$1 quickOverlayViewModel$handleSuccessResponse$1;
        Object next;
        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarY4;
        List listF;
        Object next2;
        HashMap map;
        Map<String, String> metaData;
        Object next3;
        Variation variation;
        String spinId;
        Variation variation2;
        String strC;
        String itemId;
        List items;
        CTA ctaB;
        String screenName;
        AnalyticsData analyticsData;
        InstamartProduct item;
        List<Variation> variations;
        ObservableBoolean observableBoolean = vVar.b3;
        ObservableBoolean observableBoolean2 = vVar.C3;
        if (continuationImpl instanceof QuickOverlayViewModel$handleSuccessResponse$1) {
            quickOverlayViewModel$handleSuccessResponse$1 = (QuickOverlayViewModel$handleSuccessResponse$1) continuationImpl;
            int i2 = quickOverlayViewModel$handleSuccessResponse$1.f51452c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                quickOverlayViewModel$handleSuccessResponse$1.f51452c = i2 - Integer.MIN_VALUE;
            } else {
                quickOverlayViewModel$handleSuccessResponse$1 = new QuickOverlayViewModel$handleSuccessResponse$1(vVar, continuationImpl);
            }
        } else {
            quickOverlayViewModel$handleSuccessResponse$1 = new QuickOverlayViewModel$handleSuccessResponse$1(vVar, continuationImpl);
        }
        Object obj = quickOverlayViewModel$handleSuccessResponse$1.f51451a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = quickOverlayViewModel$handleSuccessResponse$1.f51452c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            vVar.T2.f(true);
            in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarY5 = vVar.Y4();
            if (aVarY5 == null) {
                aVarY5 = null;
            }
            if (aVarY5 != null) {
                aVarY5.f54831f.f(false);
            }
            in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarY6 = vVar.Y4();
            if (aVarY6 == null) {
                aVarY6 = null;
            }
            if (aVarY6 != null) {
                aVarY6.a();
            }
            ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.W(0, lVar.i());
            Object data = listingCardEntity != null ? listingCardEntity.getData() : null;
            CardGrid cardGrid = data instanceof CardGrid ? (CardGrid) data : null;
            GridWidgetItem widgetItem = cardGrid != null ? cardGrid.getWidgetItem() : null;
            in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
            String str = "";
            if (aVar != null && (ctaB = aVar.b()) != null) {
                ObservableField observableField = vVar.Q2;
                IMProductWithAnalytics iMProductWithAnalytics = vVar.e1;
                if (iMProductWithAnalytics == null || (analyticsData = iMProductWithAnalytics.getAnalyticsData()) == null || (screenName = analyticsData.getScreenName()) == null) {
                    screenName = "";
                }
                observableField.f(new i0(screenName, ctaB, vVar.I(), vVar.k(), vVar.c1, null, null));
            }
            IMProductWithAnalytics iMProductWithAnalytics2 = (aVar == null || (items = aVar.getItems()) == null) ? null : (IMProductWithAnalytics) CollectionsKt.W(0, items);
            vVar.S2 = aVar != null ? aVar.h() : null;
            if (iMProductWithAnalytics2 != null) {
                vVar.e1 = iMProductWithAnalytics2;
                if (observableBoolean2.b) {
                    vVar.p1 = new ProductCardWidgetDataModel.MartItem(iMProductWithAnalytics2, null, null, 4, null);
                }
                if (vVar.V1 == null) {
                    variation = null;
                } else {
                    Iterator<T> it = iMProductWithAnalytics2.getItem().getVariations().iterator();
                    do {
                        if (!it.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it.next();
                        spinId = ((Variation) next3).getSpinId();
                        variation2 = vVar.V1;
                    } while (!Intrinsics.e(spinId, variation2 != null ? variation2.getSpinId() : null));
                    variation = (Variation) next3;
                }
                if (variation != null) {
                    vVar.V1 = variation;
                }
                vVar.K5(EventType.IMPRESSION, null);
                String str2 = vVar.W3;
                in.swiggy.android.apputils.usecase.a aVar2 = vVar.v;
                if (aVar2 == null) {
                    Intrinsics.l("deeplinkAnalyticsUsecase");
                    throw null;
                }
                ArrayList arrayList = vVar.c1;
                HashMap map2 = vVar.C0;
                InstamartProduct item2 = iMProductWithAnalytics2.getItem();
                String productId = item2 != null ? item2.getProductId() : null;
                InstamartProduct item3 = iMProductWithAnalytics2.getItem();
                Boolean boolValueOf = item3 != null ? Boolean.valueOf(item3.isAvailable()) : null;
                AnalyticsData analyticsData2 = iMProductWithAnalytics2.getAnalyticsData();
                aVar2.c(str2, arrayList, map2, productId, boolValueOf, analyticsData2 != null ? analyticsData2.getContext() : null);
                vVar.M5(0);
                if (!observableBoolean2.b) {
                    Variation variationM5 = vVar.m5();
                    if (variationM5 != null && (itemId = variationM5.getItemId()) != null) {
                        str = itemId;
                    }
                    try {
                        Pair pair = new Pair("itemId", str);
                        in.swiggy.android.instamart.repository.k kVarS5 = vVar.s5();
                        StoreType storeType = StoreType.PRIMARY;
                        String strF = kVarS5.f(storeType);
                        if (strF == null) {
                            strF = vVar.r5(storeType);
                        }
                        Pair pair2 = new Pair("storeId", strF);
                        in.swiggy.android.instamart.repository.k kVarS6 = vVar.s5();
                        StoreType storeType2 = StoreType.SECONDARY;
                        String strF2 = kVarS6.f(storeType2);
                        if (strF2 == null) {
                            strF2 = vVar.r5(storeType2);
                        }
                        strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.i(pair, pair2, new Pair("secondaryStoreId", strF2)));
                    } catch (Exception e2) {
                        w.g(e2.getMessage());
                        strC = null;
                    }
                    HashMap map3 = new HashMap();
                    ArrayList arrayList2 = vVar.c1;
                    if (arrayList2 != null) {
                        x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList2, map3, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                    }
                    map3.put("bl", "IM");
                    in.swiggy.android.analytics.gtm.c cVarS = vVar.k().s(vVar.j(), "impression-share-button", "-", 9999, strC, map3);
                    if (cVarS != null) {
                        vVar.k().a(cVarS);
                    }
                }
            }
            PDPLaunchType pDPLaunchType = vVar.A1;
            PDPLaunchType pDPLaunchType2 = PDPLaunchType.FULL_SCREEN;
            if (pDPLaunchType == pDPLaunchType2) {
                if (vVar.e1 != null) {
                    vVar.R5();
                }
                if (vVar.f4) {
                    vVar.N5(pDPLaunchType2);
                    vVar.C5();
                }
            }
            observableBoolean.f(true);
            observableBoolean.b();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            HashMap map4 = new HashMap();
            int i4 = 0;
            for (ListingCardEntity listingCardEntity2 : CollectionsKt.P(lVar.i(), 1)) {
                int i5 = i4 + 1;
                RequestContextMetadata contextMetadata = listingCardEntity2.getContextMetadata();
                ArrayList arrayList5 = Intrinsics.e((contextMetadata == null || (metaData = contextMetadata.getMetaData()) == null) ? null : metaData.get("GROUPED_CARD_KEY"), OrderInfo.JOB_TYPE_INSTAMART) ? arrayList3 : arrayList4;
                HashMap map5 = vVar.C0;
                if (map5 != null) {
                    map5.put("fullScreen", String.valueOf(vVar.A1 == PDPLaunchType.FULL_SCREEN));
                    map = map5;
                } else {
                    map = null;
                }
                in.swiggy.android.viewmodelfactoryutils.l lVar2 = vVar.O;
                if (lVar2 == null) {
                    Intrinsics.l("viewModelFactory");
                    throw null;
                }
                in.swiggy.android.mvvm.base.a aVarC = lVar2.c(i5, listingCardEntity2, arrayList5, map4, BusinessLine.Instamart, new r(vVar, 22), map);
                if (aVarC != null) {
                    arrayList5.add(aVarC);
                }
                i4 = i5;
            }
            Pair pair3 = new Pair(arrayList3, arrayList4);
            ArrayList arrayList6 = vVar.U2;
            ObservableArrayList observableArrayList = vVar.R2;
            in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) CollectionsKt.d0(arrayList3);
            if (aVar3 != null) {
                in.swiggy.android.instamart_widgets_kit.pdp.b bVar = aVar3 instanceof in.swiggy.android.instamart_widgets_kit.pdp.b ? (in.swiggy.android.instamart_widgets_kit.pdp.b) aVar3 : null;
                if (bVar != null) {
                    bVar.u(true);
                }
            }
            if (arrayList3.isEmpty()) {
                in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarY7 = vVar.Y4();
                if (aVarY7 != null) {
                    observableArrayList.remove(aVarY7);
                }
                vVar.e3.f(true);
            }
            Iterator it2 = arrayList3.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.instamart_widgets.pdp.tabular.b));
            in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) next;
            if (aVar4 != null) {
                in.swiggy.android.instamart_widgets.pdp.tabular.b bVar2 = (in.swiggy.android.instamart_widgets.pdp.tabular.b) aVar4;
                Variation variation3 = vVar.V1;
                bVar2.T3(variation3 != null ? variation3.getItemId() : null);
            }
            arrayList6.clear();
            arrayList6.addAll(arrayList3);
            in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarY8 = vVar.Y4();
            if (aVarY8 == null) {
                aVarY8 = null;
            }
            if (aVarY8 != null) {
                aVarY8.a();
            }
            f0.A(observableArrayList, new in.swiggy.android.fragments.j(3));
            if (arrayList3.isEmpty()) {
                aVarY4 = vVar.Y4();
                if (aVarY4 == null) {
                    aVarY4 = null;
                }
                if (aVarY4 != null) {
                    aVarY4.f54830e.f(false);
                }
            } else {
                Iterator it3 = arrayList3.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        in.swiggy.android.mvvm.base.a aVar5 = (in.swiggy.android.mvvm.base.a) it3.next();
                        if ((aVar5 instanceof in.swiggy.android.instamart_widgets_kit.pdp.b) && ((in.swiggy.android.instamart_widgets_kit.pdp.b) aVar5).D0()) {
                            in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarY9 = vVar.Y4();
                            if (aVarY9 == null) {
                                aVarY9 = null;
                            }
                            if (aVarY9 != null) {
                                aVarY9.f54830e.f(true);
                            }
                            observableArrayList.addAll(arrayList3);
                        }
                    } else {
                        aVarY4 = vVar.Y4();
                        if (aVarY4 == null) {
                            aVarY4 = null;
                        }
                        if (aVarY4 != null) {
                            aVarY4.f54830e.f(false);
                        }
                    }
                }
            }
            List list = (List) pair3.b;
            ObservableArrayList observableArrayList2 = vVar.V2;
            in.swiggy.android.searchresults.e.a(list, vVar.f51505g, ListingDecoratorEngineSource.PDP, new in.swiggy.android.commonapp.navigator.d(false));
            in.swiggy.android.searchcommons.q qVar = new in.swiggy.android.searchcommons.q(in.swiggy.android.dls.h.spacing_medium, in.swiggy.android.commonsui.ui.f.transparent, 4);
            dagger.b bVar3 = vVar.S;
            if (bVar3 == null) {
                Intrinsics.l("searchResultGutterViewModelMembersInjector");
                throw null;
            }
            bVar3.injectMembers(qVar);
            ArrayList arrayList7 = list instanceof ArrayList ? (ArrayList) list : null;
            if (arrayList7 != null) {
                arrayList7.add(qVar);
            }
            observableArrayList2.clear();
            observableArrayList2.addAll(list);
            if (vVar.f4) {
                boolean z3 = z || z2;
                if ((vVar.F4().G() == null || z3) && (listF = lVar.f()) != null && !listF.isEmpty()) {
                    Iterator it4 = listF.iterator();
                    do {
                        if (!it4.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it4.next();
                    } while (!(((HomeConfig) next2) instanceof in.swiggy.android.tejas.im.configs.i));
                    in.swiggy.android.tejas.im.configs.i iVar = next2 instanceof in.swiggy.android.tejas.im.configs.i ? (in.swiggy.android.tejas.im.configs.i) next2 : null;
                    dagger.a aVar6 = vVar.P;
                    if (aVar6 == null) {
                        Intrinsics.l("instamartPageUseCase");
                        throw null;
                    }
                    ((in.swiggy.android.imCart.utils.b) aVar6.get()).b(iVar, (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) vVar.L4()).f85010f.getValue(), "store-item-view-instamart");
                    dagger.a aVar7 = vVar.P;
                    if (aVar7 == null) {
                        Intrinsics.l("instamartPageUseCase");
                        throw null;
                    }
                    ((in.swiggy.android.imCart.utils.b) aVar7.get()).c(iVar != null ? iVar.j() : null);
                }
            }
            if (vVar.A1 == PDPLaunchType.FULL_SCREEN || z) {
                j0 j0Var = vVar.U3;
                in.swiggy.android.commons.utils.l lVar3 = new in.swiggy.android.commons.utils.l(a.f51476a);
                quickOverlayViewModel$handleSuccessResponse$1.f51452c = 1;
                if (j0Var.emit(lVar3, quickOverlayViewModel$handleSuccessResponse$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        IMProductWithAnalytics iMProductWithAnalytics3 = vVar.e1;
        if (iMProductWithAnalytics3 != null && (item = iMProductWithAnalytics3.getItem()) != null && (variations = item.getVariations()) != null) {
        }
        in.swiggy.android.widget.instamart.item.kit.helpers.d dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) vVar.E4().get();
        dVar.getClass();
        IMProductWithAnalytics iMProductWithAnalytics4 = vVar.e1;
        dVar.d(iMProductWithAnalytics4 != null ? iMProductWithAnalytics4.getItem() : null, vVar.j(), null);
        if (!vVar.f4 || vVar.g1 == null) {
            dVar.g(vVar.V1, null);
        }
        vVar.T3();
        vVar.f4 = false;
        return Unit.f87273a;
    }

    public final in.swiggy.android.mxn.grid.helpers.f A4() {
        return this.S3;
    }

    public final boolean A5() {
        return this.A0;
    }

    public final in.swiggy.android.mxn.grid.nativemxn.j B4() {
        in.swiggy.android.mxn.grid.nativemxn.j jVar = this.Z;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.l("gridWidgetViewProviderV2");
        throw null;
    }

    public final ObservableBoolean B5() {
        return this.e3;
    }

    public final ObservableBoolean C4() {
        return this.d3;
    }

    public final void C5() {
        InstamartProduct item;
        String displayName;
        InstamartProduct item2;
        try {
            HashMap map = new HashMap();
            in.swiggy.android.repositories.interfaces.a aVar = this.K;
            if (aVar == null) {
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            }
            map.put("swuid", ((in.swiggy.android.repositories.saveablecontexts.f) aVar).J());
            String productId = this.x1;
            String str = "";
            if (productId == null) {
                IMProductWithAnalytics iMProductWithAnalytics = this.e1;
                productId = (iMProductWithAnalytics == null || (item2 = iMProductWithAnalytics.getItem()) == null) ? null : item2.getProductId();
                if (productId == null) {
                    productId = "";
                }
            }
            map.put("product_id", productId);
            IMProductWithAnalytics iMProductWithAnalytics2 = this.e1;
            if (iMProductWithAnalytics2 != null && (item = iMProductWithAnalytics2.getItem()) != null && (displayName = item.getDisplayName()) != null) {
                str = displayName;
            }
            map.put("product_name", str);
            in.swiggy.android.repositories.interfaces.a aVar2 = this.K;
            if (aVar2 == null) {
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            }
            map.put("sid", ((in.swiggy.android.repositories.saveablecontexts.f) aVar2).G());
            in.swiggy.android.repositories.interfaces.a aVar3 = this.K;
            if (aVar3 == null) {
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            }
            map.put("tid", ((in.swiggy.android.repositories.saveablecontexts.f) aVar3).K());
            in.swiggy.android.analytics.impl.a aVar4 = this.J;
            if (aVar4 != null) {
                aVar4.j("instamart_product_page", map);
            } else {
                Intrinsics.l("mSwiggyEventLogger");
                throw null;
            }
        } catch (Exception e2) {
            w.l("QuickOverlayActivity", e2);
        }
    }

    public final ObservableBoolean D4() {
        return this.c3;
    }

    public final dagger.a E4() {
        dagger.a aVar = this.R;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("instamartFavUseCase");
        throw null;
    }

    public final void E5(HashMap map) {
        if (!this.C3.b) {
            map.put("bl", "IM");
        } else {
            map.put("bl", "GIFTING");
            map.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        }
    }

    public final y F4() {
        y yVar = this.z;
        if (yVar != null) {
            return yVar;
        }
        Intrinsics.l("instamartNativeCart");
        throw null;
    }

    public final void F5() {
        String displayName;
        String productId;
        String strC;
        String itemId;
        InstamartProduct item;
        InstamartProduct item2;
        if (this.c2) {
            return;
        }
        this.c2 = true;
        IMProductWithAnalytics iMProductWithAnalytics = this.e1;
        String str = "";
        if (iMProductWithAnalytics == null || (item2 = iMProductWithAnalytics.getItem()) == null || (displayName = item2.getDisplayName()) == null) {
            displayName = "";
        }
        IMProductWithAnalytics iMProductWithAnalytics2 = this.e1;
        if (iMProductWithAnalytics2 == null || (item = iMProductWithAnalytics2.getItem()) == null || (productId = item.getProductId()) == null) {
            productId = "";
        }
        in.swiggy.android.mvvm.services.k kVar = this.f51505g;
        String strD = kVar.d(in.swiggy.android.w.share_item_message, displayName, productId);
        HashMap map = new HashMap();
        if (((Boolean) this.d2.getF87262a()).booleanValue()) {
            String str2 = this.h4;
            if (str2 == null) {
                str2 = "";
            }
            map.put("shareImageUrl", str2);
        }
        map.put("shareMessage", strD);
        map.put("shareTitle", kVar.d(in.swiggy.android.w.share_item_title, displayName));
        String str3 = this.g4;
        if (str3 == null) {
            str3 = "";
        }
        map.put("shareCacheImagePath", str3);
        map.put("sharePageType", "");
        in.swiggy.android.listingkit.interfaces.k.v(I(), "share_cta", null, map, 2);
        Variation variationM5 = m5();
        if (variationM5 != null && (itemId = variationM5.getItemId()) != null) {
            str = itemId;
        }
        try {
            Pair pair = new Pair("itemId", str);
            in.swiggy.android.instamart.repository.k kVarS5 = s5();
            StoreType storeType = StoreType.PRIMARY;
            String strF = kVarS5.f(storeType);
            if (strF == null) {
                strF = r5(storeType);
            }
            Pair pair2 = new Pair("storeId", strF);
            in.swiggy.android.instamart.repository.k kVarS6 = s5();
            StoreType storeType2 = StoreType.SECONDARY;
            String strF2 = kVarS6.f(storeType2);
            if (strF2 == null) {
                strF2 = r5(storeType2);
            }
            strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.i(pair, pair2, new Pair("secondaryStoreId", strF2)));
        } catch (Exception e2) {
            w.g(e2.getMessage());
            strC = null;
        }
        HashMap map2 = new HashMap();
        ArrayList arrayList = this.c1;
        if (arrayList != null) {
            x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map2, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        }
        E5(map2);
        in.swiggy.android.analytics.gtm.c cVarS = k().s(j(), "click-share-button", "-", 9999, strC, map2);
        if (cVarS != null) {
            k().d(cVarS);
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new QuickOverlayViewModel$onShareButtonClicked$1(this, null), 3);
    }

    public final dagger.a G4() {
        dagger.a aVar = this.C;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("instamartWrapperUseCase");
        throw null;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final ObservableField H3() {
        return this.Y3;
    }

    public final BusinessLine H4() {
        return (BusinessLine) this.B3.getF87262a();
    }

    public final void H5() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new QuickOverlayViewModel$refreshPage$1(this, null), 3);
    }

    public final in.swiggy.android.listingkit.interfaces.k I() {
        in.swiggy.android.listingkit.interfaces.k kVar = this.p;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    public final int I4() {
        ProductCardWidgetDataModel productCardWidgetDataModel = this.p1;
        if (productCardWidgetDataModel != null) {
            if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.MartItem) {
                return x4().c(((ProductCardWidgetDataModel.MartItem) productCardWidgetDataModel).getProduct().getItem().getProductId(), GiftingItemType.INSTAMART);
            }
            if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.FoodItem) {
                in.swiggy.android.giftingCart.d dVarX4 = x4();
                String str = ((ProductCardWidgetDataModel.FoodItem) productCardWidgetDataModel).getDishItem().getData().getMenuItem().mId;
                str.getClass();
                return dVarX4.c(str, GiftingItemType.FOOD);
            }
            androidx.work.impl.model.p.j();
        }
        return 0;
    }

    public final void I5() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new QuickOverlayViewModel$retryDataHandler$1(this, null), 3);
    }

    public final ObservableBoolean J4() {
        return this.P2;
    }

    public final void J5() {
        String itemId;
        String strC;
        Variation variationM5 = m5();
        if (variationM5 == null || (itemId = variationM5.getItemId()) == null) {
            itemId = "";
        }
        try {
            Pair pair = new Pair("itemId", itemId);
            in.swiggy.android.instamart.repository.k kVarS5 = s5();
            StoreType storeType = StoreType.PRIMARY;
            String strF = kVarS5.f(storeType);
            if (strF == null) {
                strF = r5(storeType);
            }
            Pair pair2 = new Pair("storeId", strF);
            in.swiggy.android.instamart.repository.k kVarS6 = s5();
            StoreType storeType2 = StoreType.SECONDARY;
            String strF2 = kVarS6.f(storeType2);
            if (strF2 == null) {
                strF2 = r5(storeType2);
            }
            strC = in.swiggy.android.tejas.commons.utils.a.a().c(p0.i(pair, pair2, new Pair("secondaryStoreId", strF2)));
        } catch (Exception e2) {
            w.g(e2.getMessage());
            strC = null;
        }
        String str = strC;
        HashMap map = new HashMap();
        ArrayList arrayList = this.c1;
        if (arrayList != null) {
            x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        }
        E5(map);
        in.swiggy.android.analytics.gtm.c cVarS = k().s(j(), "click-go-back", "-", 9999, str, map);
        if (cVarS != null) {
            k().d(cVarS);
        }
    }

    public final PDPLaunchType K4() {
        return this.A1;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00d9 A[PHI: r3
  0x00d9: PHI (r3v17 java.lang.String) = (r3v16 java.lang.String), (r3v20 java.lang.String) binds: [B:58:0x00df, B:54:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    public final LinkedHashMap K5(EventType eventType, String str) {
        AnalyticsData analyticsData;
        String impressionObjectName;
        InstamartProduct item;
        InstamartProduct item2;
        IMProductWithAnalytics iMProductWithAnalytics;
        InstamartProduct item3;
        IMProductWithAnalytics iMProductWithAnalytics2 = this.e1;
        if (iMProductWithAnalytics2 == null || (analyticsData = iMProductWithAnalytics2.getAnalyticsData()) == null) {
            ProductCardWidgetDataModel productCardWidgetDataModel = this.p1;
            analyticsData = productCardWidgetDataModel != null ? productCardWidgetDataModel.getAnalyticsData() : null;
            if (analyticsData == null) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData != null) {
            linkedHashMap.putAll(extraData);
        }
        boolean z = this.A1 == PDPLaunchType.FULL_SCREEN;
        if (!this.C3.b) {
            in.swiggy.android.widget.instamart.item.kit.a.d(linkedHashMap, this.C0, BusinessLine.Instamart, 1, 1, 1, 1, new r(this, 21));
        }
        E5(linkedHashMap);
        linkedHashMap.put("fullScreen", String.valueOf(z));
        IMProductWithAnalytics iMProductWithAnalytics3 = this.e1;
        linkedHashMap.put("oos-flag", String.valueOf(iMProductWithAnalytics3 == null || (item2 = iMProductWithAnalytics3.getItem()) == null || !item2.isAvailable() || (iMProductWithAnalytics = this.e1) == null || (item3 = iMProductWithAnalytics.getItem()) == null || !item3.getInStock()));
        linkedHashMap.put("flashSale", String.valueOf(Intrinsics.e(this.H2.b, Boolean.TRUE)));
        IMProductWithAnalytics iMProductWithAnalytics4 = this.e1;
        if (iMProductWithAnalytics4 != null && (item = iMProductWithAnalytics4.getItem()) != null) {
            com.google.android.play.core.splitinstall.l.h(linkedHashMap, item);
        }
        int[] iArr = t.f51500e;
        int i2 = iArr[eventType.ordinal()];
        String objName = "-";
        if (i2 == 1) {
            impressionObjectName = analyticsData.getImpressionObjectName();
            if (impressionObjectName != null) {
                objName = impressionObjectName;
            }
        } else if (i2 != 2) {
            String context = analyticsData.getContext();
            objName = (context == null || !StringsKt.K(context, "adTrackingId", false) || eventType == EventType.CLICK_DEC) ? eventType.getObjName() : androidx.camera.camera2.internal.l.o(eventType.getObjName(), "-ad");
        } else {
            impressionObjectName = analyticsData.getClickObjectName();
            if (impressionObjectName != null) {
                objName = impressionObjectName;
            }
        }
        if (str != null) {
            linkedHashMap.put("storeId", str);
        }
        in.swiggy.android.analytics.gtm.c cVarS = k().s(j(), objName, "-", 0, analyticsData.getContext(), linkedHashMap);
        if (iArr[eventType.ordinal()] == 1) {
            k().a(cVarS);
            return null;
        }
        k().d(cVarS);
        return linkedHashMap;
    }

    public final in.swiggy.koordinates.compass.core.b L4() {
        in.swiggy.koordinates.compass.core.b bVar = this.N;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("locationContext");
        throw null;
    }

    public final void L5(MenuItemV2Entity menuItemV2Entity, String str) {
        AnalyticsData analyticsData;
        LinkedHashMap linkedHashMap;
        MenuItem menuItem = menuItemV2Entity.getData().getMenuItem();
        Restaurant restaurant = menuItemV2Entity.getData().getRestaurant();
        ProductCardWidgetDataModel productCardWidgetDataModel = this.p1;
        if (productCardWidgetDataModel == null || (analyticsData = productCardWidgetDataModel.getAnalyticsData()) == null) {
            return;
        }
        String strM = defpackage.w.m(restaurant.mId, "~", menuItem.mId);
        in.swiggy.android.analytics.interfaces.a aVarK = k();
        String strJ = j();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("rest_id", restaurant.mId);
        linkedHashMap2.put("item_id", menuItem.mId);
        String str2 = restaurant.adTrackingID;
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap2.put("adTrackingId", str2);
        linkedHashMap2.put("actual_price", String.valueOf(menuItem.n()));
        linkedHashMap2.put("shown_price", String.valueOf(menuItem.e()));
        String strC = kotlin.jvm.internal.m.r().c(linkedHashMap2);
        strC.getClass();
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData != null) {
            linkedHashMap = new LinkedHashMap(extraData);
            ArrayList arrayList = new ArrayList();
            int i2 = menuItem.itemLevelDiscount;
            boolean z = true;
            if (i2 != 1 && i2 != 3) {
                z = false;
            }
            Boolean bool = menuItem.isBolt;
            if (bool != null && bool.booleanValue()) {
                arrayList.add("Bolt");
            }
            Boolean bool2 = menuItem.isBestSeller;
            if (bool2 != null && bool2.booleanValue()) {
                arrayList.add("Bestseller");
            }
            if (z) {
                arrayList.add("BXGY");
            }
            linkedHashMap.put("Badges", CollectionsKt.b0(arrayList, null, null, null, null, 63));
        } else {
            linkedHashMap = null;
        }
        in.swiggy.android.analytics.gtm.c cVarS = aVarK.s(strJ, str, strM, 9999, strC, linkedHashMap);
        cVarS.getClass();
        k().d(cVarS);
    }

    public final ObservableField M4() {
        return this.Y2;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0160  */
    /* JADX WARN: Code duplicated, block: B:111:0x0196  */
    /* JADX WARN: Code duplicated, block: B:112:0x0198  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:96:0x014d A[PHI: r7
  0x014d: PHI (r7v11 java.lang.String) = (r7v7 java.lang.String), (r7v13 java.lang.String) binds: [B:105:0x0162, B:94:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    public final void M5(int i2) {
        Object obj;
        Object failure;
        Throwable thA;
        Object obj2;
        String str;
        HashMap map;
        ArrayList arrayList;
        in.swiggy.android.analytics.gtm.c cVarS;
        String str2;
        String itemId;
        Object obj3;
        Object obj4;
        IMProductWithAnalytics iMProductWithAnalytics;
        AnalyticsData analyticsData;
        String str3;
        SlotInfo slotInfo;
        InstamartProduct item;
        InstamartProduct item2;
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.android.instamart.repository.k kVarS5 = s5();
            StoreType storeType = StoreType.PRIMARY;
            String strF = kVarS5.f(storeType);
            if (strF == null) {
                strF = r5(storeType);
            }
            in.swiggy.android.instamart.repository.k kVarS6 = s5();
            StoreType storeType2 = StoreType.SECONDARY;
            String strF2 = kVarS6.f(storeType2);
            if (strF2 == null) {
                strF2 = r5(storeType2);
            }
            IMProductWithAnalytics iMProductWithAnalytics2 = this.e1;
            boolean z = (iMProductWithAnalytics2 == null || (item2 = iMProductWithAnalytics2.getItem()) == null || !item2.isAvailable()) ? false : true;
            IMProductWithAnalytics iMProductWithAnalytics3 = this.e1;
            boolean z2 = (iMProductWithAnalytics3 == null || (item = iMProductWithAnalytics3.getItem()) == null || !item.getInStock()) ? false : true;
            if (StringsKt.T(strF)) {
                str2 = RestaurantSla.NOT_SERVICEABLE;
            } else {
                in.swiggy.android.instamart.provider.a aVar = this.t;
                if (aVar == null) {
                    Intrinsics.l("storeSlaProvider");
                    throw null;
                }
                if (aVar.a(strF)) {
                    str2 = "SERVICEABLE";
                } else {
                    str2 = RestaurantSla.NOT_SERVICEABLE;
                }
            }
            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
            Variation variationM5 = m5();
            if (variationM5 == null || (itemId = variationM5.getItemId()) == null) {
                itemId = "";
            }
            Pair pair = new Pair("itemId", itemId);
            Pair pair2 = new Pair("storeId", strF);
            Pair pair3 = new Pair("secondaryStoreId", strF2);
            obj = null;
            try {
                String strG = s5().g(strF);
                if (strG == null) {
                    strG = "";
                }
                Pair pair4 = new Pair("storeIDflag", strG);
                if (StringsKt.T(strF)) {
                    obj3 = "CLOSE";
                } else {
                    in.swiggy.android.instamart.provider.a aVar2 = this.t;
                    if (aVar2 == null) {
                        Intrinsics.l("storeSlaProvider");
                        throw null;
                    }
                    if (aVar2.a(strF)) {
                        obj3 = "OPEN";
                    } else {
                        obj3 = "CLOSE";
                    }
                }
                Pair pair5 = new Pair("primary_store_status", obj3);
                if (StringsKt.T(strF2)) {
                    obj4 = "CLOSE";
                } else {
                    in.swiggy.android.instamart.provider.a aVar3 = this.t;
                    if (aVar3 == null) {
                        Intrinsics.l("storeSlaProvider");
                        throw null;
                    }
                    if (aVar3.a(strF2)) {
                        obj4 = "OPEN";
                    } else {
                        obj4 = "CLOSE";
                    }
                }
                Pair pair6 = new Pair("secondary_store_status", obj4);
                Variation variationM6 = m5();
                Pair pair7 = new Pair("slot_availability", String.valueOf((variationM6 == null || (slotInfo = variationM6.getSlotInfo()) == null || !slotInfo.isAvailable()) ? false : true));
                try {
                    Pair pair8 = new Pair("item_availability", String.valueOf(z));
                    Pair pair9 = new Pair("availability_flag", String.valueOf(z && z2));
                    Pair pair10 = new Pair("user_location_status", str2);
                    String context = this.W3;
                    if (context == null) {
                        iMProductWithAnalytics = this.e1;
                        if (iMProductWithAnalytics != null || (analyticsData = iMProductWithAnalytics.getAnalyticsData()) == null) {
                            context = null;
                        } else {
                            context = analyticsData.getContext();
                        }
                        str3 = context != null ? context : "";
                    } else {
                        if (StringsKt.T(context)) {
                            context = null;
                        }
                        if (context == null) {
                            iMProductWithAnalytics = this.e1;
                            if (iMProductWithAnalytics != null) {
                                context = null;
                            } else {
                                context = null;
                            }
                            if (context != null) {
                            }
                        }
                    }
                    failure = dVarA.c(p0.g(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, new Pair("deep_link", str3)));
                } catch (Throwable th) {
                    th = th;
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
            } catch (Throwable th2) {
                th = th2;
                kotlin.k kVar3 = Result.b;
                failure = new Result.Failure(th);
                thA = Result.a(failure);
                if (thA == null) {
                    obj2 = failure;
                } else {
                    w.g(thA.getMessage());
                    obj2 = obj;
                }
                str = (String) obj2;
                if (str == null) {
                    return;
                }
                map = new HashMap();
                arrayList = this.c1;
                if (arrayList != null) {
                    x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                }
                E5(map);
                map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, String.valueOf(i2 + 1));
                map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, "1");
                map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, "1");
                cVarS = k().s(j(), "impression-image", "-", 9999, str, map);
                if (cVarS != null) {
                    k().a(cVarS);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            obj = null;
        }
        thA = Result.a(failure);
        if (thA == null) {
            obj2 = failure;
        } else {
            w.g(thA.getMessage());
            obj2 = obj;
        }
        str = (String) obj2;
        if (str == null) {
            return;
        }
        map = new HashMap();
        arrayList = this.c1;
        if (arrayList != null) {
            x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        }
        E5(map);
        map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, String.valueOf(i2 + 1));
        map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, "1");
        map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, "1");
        cVarS = k().s(j(), "impression-image", "-", 9999, str, map);
        if (cVarS != null) {
            k().a(cVarS);
        }
    }

    public final ObservableBoolean N4() {
        return this.a3;
    }

    public final void N5(PDPLaunchType pDPLaunchType) {
        String itemId;
        String str;
        ProductCardWidgetDataModel productCardWidgetDataModel;
        String str2;
        List<String> attributeTags;
        Price price;
        pDPLaunchType.getClass();
        Variation variationM5 = m5();
        if (variationM5 == null || (itemId = variationM5.getItemId()) == null) {
            itemId = "";
        }
        boolean z = pDPLaunchType == PDPLaunchType.FULL_SCREEN;
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("itemId", itemId);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str = string;
        } catch (JSONException e2) {
            w.l("SearchUtils", e2);
            str = "{}";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        in.swiggy.android.instamart.repository.k kVarS5 = s5();
        StoreType storeType = StoreType.PRIMARY;
        String strF = kVarS5.f(storeType);
        if (strF == null) {
            strF = r5(storeType);
        }
        linkedHashMap.put("storeId", strF);
        in.swiggy.android.instamart.repository.k kVarS6 = s5();
        StoreType storeType2 = StoreType.SECONDARY;
        String strF2 = kVarS6.f(storeType2);
        if (strF2 == null) {
            strF2 = r5(storeType2);
        }
        linkedHashMap.put("secondaryStoreId", strF2);
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        ArrayList arrayList = this.c1;
        aVar.getClass();
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList));
        linkedHashMap.put("fullScreen", String.valueOf(z));
        E5(linkedHashMap);
        k().p(k().s(j(), "screen-view", "-", 9999, str, linkedHashMap));
        if (this.C3.b && (productCardWidgetDataModel = this.p1) != null) {
            try {
                kotlin.k kVar = Result.b;
                HashMap mapE = p0.e(new Pair("Product ID", productCardWidgetDataModel.getProductId()));
                if (productCardWidgetDataModel instanceof ProductCardWidgetDataModel.MartItem) {
                    InstamartProduct item = ((ProductCardWidgetDataModel.MartItem) productCardWidgetDataModel).getProduct().getItem();
                    Variation variation = (Variation) CollectionsKt.firstOrNull(item.getVariations());
                    mapE.put("Product Name", item.getDisplayName());
                    mapE.put("Category Name", variation != null ? variation.getCategory() : null);
                    if (variation == null || (price = variation.getPrice()) == null) {
                        str2 = null;
                    } else {
                        str2 = "₹" + ((int) price.getDiscounted());
                    }
                    mapE.put("Item Price", str2);
                    mapE.put("Tags", (variation == null || (attributeTags = variation.getAttributeTags()) == null) ? null : CollectionsKt.b0(attributeTags, null, null, null, null, 63));
                } else {
                    if (!(productCardWidgetDataModel instanceof ProductCardWidgetDataModel.FoodItem)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    MenuItem menuItem = ((ProductCardWidgetDataModel.FoodItem) productCardWidgetDataModel).getDishItem().getData().getMenuItem();
                    mapE.put("Product Name", menuItem.mName);
                    mapE.put("Category Name", menuItem.mCategory);
                    mapE.put("Item Price", "₹" + ((int) menuItem.e()));
                }
                in.swiggy.android.analytics.impl.a aVar2 = this.J;
                if (aVar2 != null) {
                    aVar2.k("giftables_product_viewed", mapE);
                } else {
                    Intrinsics.l("mSwiggyEventLogger");
                    throw null;
                }
            } catch (Throwable th) {
                kotlin.k kVar2 = Result.b;
                new Result.Failure(th);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        if (this.C3.b) {
            return;
        }
        ((h1) G4().get()).h();
    }

    public final List O4(Variation variation) {
        List<MediaItem> mediaItems = variation.getMediaItems();
        ArrayList arrayList = new ArrayList(b0.q(mediaItems, 10));
        Iterator<T> it = mediaItems.iterator();
        while (true) {
            Object d0Var = null;
            if (!it.hasNext()) {
                break;
            }
            MediaItem mediaItem = (MediaItem) it.next();
            int type = mediaItem.getType();
            if (type == com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_VIDEO.INSTANCE.f26880a) {
                d0Var = new e0(mediaItem.getId(), new androidx.compose.foundation.contextmenu.i(22, mediaItem, this), new kotlin.jvm.functions.c() { // from class: in.swiggy.android.fragments.quickoverlay.n
                    @Override // kotlin.jvm.functions.c
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Context context = (Context) obj;
                        String str = (String) obj2;
                        String str2 = (String) obj3;
                        context.getClass();
                        str.getClass();
                        str2.getClass();
                        VideoPlayerUtil videoPlayerUtil = VideoPlayerUtil.INSTANCE;
                        SharedPreferences sharedPreferences = this.f51490a.f51510l;
                        if (sharedPreferences != null) {
                            return videoPlayerUtil.providesMediaSource(context, sharedPreferences, str, str2);
                        }
                        Intrinsics.l("sharedPreferences");
                        throw null;
                    }
                }, mediaItem.getThumbnailId(), this.P3, this.Q3, new in.swiggy.android.customisationsheets.sheets.viewmodels.h(24, this, mediaItem), 384);
            } else if (type == com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_IMAGE.INSTANCE.f26880a) {
                d0Var = new d0(mediaItem.getId(), Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), null, 4);
            }
            arrayList.add(d0Var);
        }
        ArrayList arrayListS = CollectionsKt.S(arrayList);
        if (!arrayListS.isEmpty()) {
            return arrayListS;
        }
        List<String> images = variation.getImages();
        ArrayList arrayList2 = new ArrayList(b0.q(images, 10));
        Iterator<T> it2 = images.iterator();
        while (it2.hasNext()) {
            arrayList2.add(new d0((String) it2.next(), Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), null, 4));
        }
        return arrayList2;
    }

    public final void O5() {
        this.p0 = true;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        if (!this.C3.b) {
            ((h1) G4().get()).i(ViewModelKt.getViewModelScope(this));
        }
        dagger.a aVar = this.P;
        if (aVar == null) {
            Intrinsics.l("instamartPageUseCase");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        ((in.swiggy.android.imCart.utils.b) obj).a(j(), false, new r(this, 20));
    }

    public final int P4(Variation variation) {
        List<String> images;
        List<MediaItem> mediaItems;
        List<MediaItem> mediaItems2 = variation != null ? variation.getMediaItems() : null;
        if (mediaItems2 != null && !mediaItems2.isEmpty()) {
            if (variation == null || (mediaItems = variation.getMediaItems()) == null) {
                return 0;
            }
            return mediaItems.size();
        }
        List<String> images2 = variation != null ? variation.getImages() : null;
        if (images2 == null || images2.isEmpty() || variation == null || (images = variation.getImages()) == null) {
            return 0;
        }
        return images.size();
    }

    public final ObservableField Q4() {
        return this.I2;
    }

    public final void Q5(Variation variation) {
        Price price;
        Price price2;
        Price price3;
        Integer numValueOf = null;
        Integer numValueOf2 = (variation == null || (price3 = variation.getPrice()) == null) ? null : Integer.valueOf((int) price3.getActual());
        if (variation != null && (price2 = variation.getPrice()) != null) {
            numValueOf = Integer.valueOf((int) price2.getDiscounted());
        }
        boolean zE = Intrinsics.e(numValueOf2, numValueOf);
        String strI = "";
        if (!zE && variation != null && (price = variation.getPrice()) != null) {
            strI = androidx.camera.camera2.internal.l.i((int) price.getActual(), "₹");
        }
        this.E2.f(strI);
    }

    public final ObservableBoolean R4() {
        return this.J2;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02b4 A[PHI: r3
  0x02b4: PHI (r3v100 java.util.Iterator) = 
  (r3v99 java.util.Iterator)
  (r3v99 java.util.Iterator)
  (r3v99 java.util.Iterator)
  (r3v102 java.util.Iterator)
  (r3v99 java.util.Iterator)
 binds: [B:94:0x0297, B:96:0x029d, B:98:0x02a3, B:524:0x02b4, B:102:0x02b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:177:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:183:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:191:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:297:0x0600 A[EDGE_INSN: B:297:0x0600->B:298:0x0601 BREAK  A[LOOP:6: B:292:0x05ea->B:534:?]] */
    /* JADX WARN: Code duplicated, block: B:334:0x0714  */
    /* JADX WARN: Code duplicated, block: B:352:0x0768  */
    /* JADX WARN: Code duplicated, block: B:355:0x0789  */
    /* JADX WARN: Code duplicated, block: B:425:0x0897  */
    /* JADX WARN: Code duplicated, block: B:431:0x08c8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v47, types: [in.swiggy.android.commons.utils.contextservice.b] */
    /* JADX WARN: Type inference failed for: r1v105 */
    /* JADX WARN: Type inference failed for: r1v106, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v112 */
    /* JADX WARN: Type inference failed for: r1v113, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v132 */
    /* JADX WARN: Type inference failed for: r1v133 */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v2, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2, types: [in.swiggy.android.dls.addbutton.a] */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v60, types: [androidx.databinding.ObservableField] */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r3v108 */
    /* JADX WARN: Type inference failed for: r3v109 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [in.swiggy.android.instamart_base.product.Badge] */
    /* JADX WARN: Type inference failed for: r3v33, types: [in.swiggy.android.instamart_widgets.pdp.offerpanel.k] */
    /* JADX WARN: Type inference failed for: r3v77 */
    /* JADX WARN: Type inference failed for: r3v78, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r6v10, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r8v37 */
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
    public final void R5() throws Throwable {
        Throwable th;
        ObservableInt observableInt;
        String str;
        boolean z;
        InstamartProduct item;
        ?? aVar;
        in.swiggy.android.dls.addbutton.g gVar;
        ?? r3;
        Object obj;
        int i2;
        Object objA;
        ProductCardWidgetDataModel productCardWidgetDataModel;
        MenuItemV2Entity asMenuItemV2Entity;
        ListingMenuItem data;
        MenuItem menuItem;
        MenuItemV2Entity asMenuItemV2Entity2;
        ListingMenuItem data2;
        Object next;
        String str2;
        String id;
        MenuItemV2Entity asMenuItemV2Entity3;
        boolean z2;
        IMProductWithAnalytics asIMProductWithAnalytics;
        InstamartProduct item2;
        InstamartProduct item3;
        MenuItemV2Entity asMenuItemV2Entity4;
        IMProductWithAnalytics asIMProductWithAnalytics2;
        InstamartProduct item4;
        InstamartProduct item5;
        IMProductWithAnalytics iMProductWithAnalytics;
        InstamartProduct item6;
        InstamartProduct item7;
        List<Badge> badges;
        IMProductWithAnalytics asIMProductWithAnalytics3;
        InstamartProduct item8;
        InstamartProduct item9;
        List<Variation> variations;
        Object objValueOf;
        String displayName;
        ?? r1;
        MenuItemV2Entity asMenuItemV2Entity5;
        ListingMenuItem data3;
        Restaurant restaurant;
        ?? r2;
        ?? r4;
        ?? r5;
        String str3;
        MenuItemV2Entity asMenuItemV2Entity6;
        ListingMenuItem data4;
        MenuItem menuItem2;
        List<DishImageBadge> list;
        InstamartProduct item10;
        List<Badge> badges2;
        Iterator it;
        InstamartProduct item11;
        List<Badge> badges3;
        InstamartProduct item12;
        Variation variation;
        String title;
        InstamartProduct item13;
        Variation variation2;
        Variation variationM5 = m5();
        if (variationM5 != null) {
            S5(variationM5);
        }
        ProductCardWidgetDataModel productCardWidgetDataModel2 = this.p1;
        ObservableInt observableInt2 = this.K2;
        String str4 = "";
        if (productCardWidgetDataModel2 != null) {
            IMProductWithAnalytics asIMProductWithAnalytics4 = productCardWidgetDataModel2.getAsIMProductWithAnalytics();
            ObservableField observableField = this.O3;
            if (asIMProductWithAnalytics4 != null && (item13 = asIMProductWithAnalytics4.getItem()) != null && (variation2 = (Variation) CollectionsKt.firstOrNull(P5(item13))) != null) {
                observableField.f(q4(P4(variation2)));
                a6(variation2.getShortDescription());
                Q5(variation2);
                T5(variation2);
                V5(variation2);
            }
            MenuItemV2Entity asMenuItemV2Entity7 = productCardWidgetDataModel2.getAsMenuItemV2Entity();
            if (asMenuItemV2Entity7 != null) {
                observableField.f(q4(1));
                a6(asMenuItemV2Entity7.getData().getMenuItem().mCategory);
                String strI = androidx.camera.camera2.internal.l.i((int) asMenuItemV2Entity7.getData().getMenuItem().n(), "₹");
                String strI2 = androidx.camera.camera2.internal.l.i((int) asMenuItemV2Entity7.getData().getMenuItem().e(), "₹");
                boolean zEquals = strI2.equals("₹0");
                ObservableField observableField2 = this.F2;
                if (zEquals) {
                    observableField2.f(strI);
                } else {
                    observableField2.f(strI2);
                    this.E2.f(strI);
                }
                this.G2.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                List<ItemLevelOfferTags> list2 = asMenuItemV2Entity7.getData().getMenuItem().itemLevelOfferTag;
                list2.getClass();
                ItemLevelOfferTags itemLevelOfferTags = (ItemLevelOfferTags) CollectionsKt.firstOrNull(list2);
                if (itemLevelOfferTags == null || (title = itemLevelOfferTags.getTitle()) == null) {
                    title = "";
                }
                this.I2.f(title);
                this.J2.f(!StringsKt.T(title));
            }
            observableInt2.f(I4());
            IMProductWithAnalytics asIMProductWithAnalytics5 = productCardWidgetDataModel2.getAsIMProductWithAnalytics();
            ObservableField observableField3 = this.C2;
            if (asIMProductWithAnalytics5 != null && (item12 = asIMProductWithAnalytics5.getItem()) != null && (variation = (Variation) CollectionsKt.firstOrNull(P5(item12))) != null) {
                observableField3.f(variation.getQuantitySecondaryDescription().length() == 0 ? variation.getQuantityPrimaryDescription() : androidx.camera.camera2.internal.l.p(variation.getQuantityPrimaryDescription(), " (", variation.getQuantitySecondaryDescription(), ")"));
            }
            MenuItemV2Entity asMenuItemV2Entity8 = productCardWidgetDataModel2.getAsMenuItemV2Entity();
            if (asMenuItemV2Entity8 != null) {
                MenuAttributes menuAttributes = asMenuItemV2Entity8.getData().getMenuItem().itemAttributes;
                observableField3.f((menuAttributes == null || !com.bumptech.glide.d.e0(menuAttributes.portionSize)) ? "" : menuAttributes.portionSize);
            }
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new QuickOverlayViewModel$updateDataForGiftingItem$3(this, null), 3);
        }
        ObservableBoolean observableBoolean = this.h2;
        observableBoolean.f(false);
        ObservableBoolean observableBoolean2 = this.i2;
        observableBoolean2.f(false);
        ObservableBoolean observableBoolean3 = this.k2;
        observableBoolean3.f(false);
        ObservableBoolean observableBoolean4 = this.j2;
        observableBoolean4.f(false);
        ObservableField observableField4 = this.o3;
        observableField4.f(null);
        ObservableField observableField5 = this.p3;
        observableField5.f(null);
        ObservableField observableField6 = this.q3;
        observableField6.f(null);
        ArrayList arrayList = new ArrayList();
        IMProductWithAnalytics asIMProductWithAnalytics6 = this.e1;
        if (asIMProductWithAnalytics6 != null) {
            th = null;
        } else {
            ProductCardWidgetDataModel productCardWidgetDataModel3 = this.p1;
            if (productCardWidgetDataModel3 != null) {
                asIMProductWithAnalytics6 = productCardWidgetDataModel3.getAsIMProductWithAnalytics();
                th = null;
            } else {
                asIMProductWithAnalytics6 = null;
                th = null;
            }
        }
        ObservableBoolean observableBoolean5 = this.C3;
        ObservableBoolean observableBoolean6 = this.g2;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f51504f;
        if (asIMProductWithAnalytics6 == null || (item10 = asIMProductWithAnalytics6.getItem()) == null || (badges2 = item10.getBadges()) == null) {
            observableInt = observableInt2;
            str = "";
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = badges2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    observableInt = observableInt2;
                    str = str4;
                    break;
                }
                str = str4;
                Object next2 = it2.next();
                Badge badge = (Badge) next2;
                Iterator it3 = it2;
                if (observableBoolean5.b) {
                    BadgeType badgeType = badge.getBadgeType();
                    observableInt = observableInt2;
                    if (badgeType != BadgeType.BADGE_TYPE_GIFTING) {
                        break;
                    }
                } else {
                    observableInt = observableInt2;
                }
                arrayList2.add(next2);
                str4 = str;
                observableInt2 = observableInt;
                it2 = it3;
            }
            Iterator it4 = arrayList2.iterator();
            while (it4.hasNext()) {
                Badge badge2 = (Badge) it4.next();
                int i3 = t.f51499d[badge2.getBadgeType().ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        observableBoolean2.f(true);
                        arrayList.add(new in.swiggy.android.instamart.pdp.a(badge2.getBadgeType(), badge2.getText(), null, null, null, 28));
                    } else if (i3 == 3) {
                        observableBoolean3.f(true);
                        this.o2.f(badge2.getText());
                        arrayList.add(new in.swiggy.android.instamart.pdp.a(badge2.getBadgeType(), badge2.getText(), null, null, null, 28));
                    } else if (i3 == 4) {
                        observableBoolean4.f(true);
                        arrayList.add(new in.swiggy.android.instamart.pdp.a(badge2.getBadgeType(), badge2.getText(), null, null, null, 28));
                    } else if (i3 == 5) {
                        observableBoolean6.f(true);
                        BadgeType badgeType2 = badge2.getBadgeType();
                        String text = badge2.getText();
                        Icon icon = badge2.getIcon();
                        arrayList.add(new in.swiggy.android.instamart.pdp.a(badgeType2, text, ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(BusinessLine.Instamart, icon != null ? icon.getCreativeId() : th), null, null, 24));
                    }
                    it = it4;
                } else {
                    IMProductWithAnalytics iMProductWithAnalytics2 = this.e1;
                    if (iMProductWithAnalytics2 == null || (item11 = iMProductWithAnalytics2.getItem()) == null || (badges3 = item11.getBadges()) == null) {
                        it = it4;
                        observableBoolean.f(true);
                        arrayList.add(new in.swiggy.android.instamart.pdp.a(badge2.getBadgeType(), badge2.getText(), null, null, null, 28));
                    } else {
                        List<Badge> list3 = badges3;
                        if ((list3 instanceof Collection) && list3.isEmpty()) {
                            it = it4;
                            observableBoolean.f(true);
                            arrayList.add(new in.swiggy.android.instamart.pdp.a(badge2.getBadgeType(), badge2.getText(), null, null, null, 28));
                        } else {
                            Iterator it5 = list3.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    it = it4;
                                    if (((Badge) it5.next()).getBadgeType() != BadgeType.BADGE_TYPE_GOURMET) {
                                        it4 = it;
                                    }
                                } else {
                                    it = it4;
                                    observableBoolean.f(true);
                                    arrayList.add(new in.swiggy.android.instamart.pdp.a(badge2.getBadgeType(), badge2.getText(), null, null, null, 28));
                                }
                            }
                        }
                    }
                }
                it4 = it;
            }
        }
        ProductCardWidgetDataModel productCardWidgetDataModel4 = this.p1;
        if (productCardWidgetDataModel4 != null && (asMenuItemV2Entity6 = productCardWidgetDataModel4.getAsMenuItemV2Entity()) != null && (data4 = asMenuItemV2Entity6.getData()) != null && (menuItem2 = data4.getMenuItem()) != null && (list = menuItem2.imageBadges) != null) {
            for (DishImageBadge dishImageBadge : list) {
                observableBoolean6.f(true);
                arrayList.add(new in.swiggy.android.instamart.pdp.a(BadgeType.BADGE_TYPE_GIFTING, dishImageBadge.getName(), ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), dishImageBadge.getImageId()), null, null, 24));
            }
        }
        if (arrayList.size() > 0) {
            observableField4.f(arrayList.get(0));
        }
        if (arrayList.size() > 1) {
            observableField5.f(arrayList.get(1));
        }
        if (arrayList.size() > 2) {
            observableField6.f(arrayList.get(2));
        }
        if (observableBoolean5.b) {
            this.s3.f(observableField5.b != null ? 0 : 8);
            this.t3.f(observableField6.b != null ? 0 : 8);
        }
        this.P2.f(observableBoolean.b || observableBoolean3.b || this.p2.b || observableBoolean2.b || observableBoolean4.b || observableBoolean6.b);
        ProductCardWidgetDataModel productCardWidgetDataModel5 = this.p1;
        ObservableBoolean observableBoolean7 = this.v2;
        if (productCardWidgetDataModel5 == null || (asMenuItemV2Entity5 = productCardWidgetDataModel5.getAsMenuItemV2Entity()) == null || (data3 = asMenuItemV2Entity5.getData()) == null || (restaurant = data3.getRestaurant()) == null) {
            observableBoolean7.f(false);
        } else {
            observableBoolean7.f(true);
            String str5 = restaurant.mName;
            if (str5 != null) {
                boolean zT = StringsKt.T(str5);
                r2 = str5;
                if (zT) {
                    r2 = th;
                }
            } else {
                r2 = th;
            }
            String str6 = restaurant.locality;
            if (str6 != null) {
                boolean zT2 = StringsKt.T(str6);
                r4 = str6;
                if (zT2) {
                    r4 = th;
                }
            } else {
                r4 = th;
            }
            RestaurantSla restaurantSla = restaurant.sla;
            if (restaurantSla == null || (str3 = restaurantSla.lastMileDistanceString) == null) {
                r5 = th;
            } else {
                boolean zT3 = StringsKt.T(str3);
                r5 = str3;
                if (zT3) {
                    r5 = th;
                }
            }
            this.u2.f(CollectionsKt.b0(x.v(new String[]{r2, r4, r5}), ", ", null, null, null, 62));
        }
        IMProductWithAnalytics iMProductWithAnalytics3 = this.e1;
        if (iMProductWithAnalytics3 != null) {
            w5(iMProductWithAnalytics3);
        }
        ProductCardWidgetDataModel productCardWidgetDataModel6 = this.p1;
        if (productCardWidgetDataModel6 != null) {
            IMProductWithAnalytics asIMProductWithAnalytics7 = productCardWidgetDataModel6.getAsIMProductWithAnalytics();
            if (asIMProductWithAnalytics7 != null) {
                w5(asIMProductWithAnalytics7);
            }
            MenuItemV2Entity asMenuItemV2Entity9 = productCardWidgetDataModel6.getAsMenuItemV2Entity();
            if (asMenuItemV2Entity9 != null) {
                asMenuItemV2Entity9.getData().getMenuItem();
                String strO = asMenuItemV2Entity9.getData().getRestaurant().o();
                if (strO != null) {
                    String upperCase = strO.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    r1 = upperCase;
                } else {
                    r1 = th;
                }
                this.r2.f(!(r1 == 0 || StringsKt.T(r1)));
                this.t2.f(r1);
            }
        }
        IMProductWithAnalytics iMProductWithAnalytics4 = this.e1;
        ObservableField observableField7 = this.w2;
        ObservableField observableField8 = this.x2;
        if (iMProductWithAnalytics4 != null) {
            observableField7.f(new SpannableString(iMProductWithAnalytics4.getItem().getDisplayName()));
            observableField8.f(iMProductWithAnalytics4.getItem().getDisplayName());
        }
        ProductCardWidgetDataModel productCardWidgetDataModel7 = this.p1;
        in.swiggy.android.mvvm.services.k kVar = this.f51505g;
        if (productCardWidgetDataModel7 != null) {
            IMProductWithAnalytics asIMProductWithAnalytics8 = productCardWidgetDataModel7.getAsIMProductWithAnalytics();
            if (asIMProductWithAnalytics8 != null) {
                displayName = asIMProductWithAnalytics8.getItem().getDisplayName();
                Variation variationM6 = m5();
                ?? vegClassifier = variationM6 != null ? variationM6.getVegClassifier() : th;
                int i4 = vegClassifier == 0 ? -1 : t.f51498c[vegClassifier.ordinal()];
                objValueOf = i4 != 1 ? i4 != 2 ? th : Boolean.FALSE : Boolean.TRUE;
            } else {
                objValueOf = th;
                displayName = str;
            }
            MenuItemV2Entity asMenuItemV2Entity10 = productCardWidgetDataModel7.getAsMenuItemV2Entity();
            if (asMenuItemV2Entity10 != null) {
                displayName = asMenuItemV2Entity10.getData().getMenuItem().mName;
                displayName.getClass();
                objValueOf = Boolean.valueOf(asMenuItemV2Entity10.getData().getMenuItem().mIsVeg);
                observableField8.f(asMenuItemV2Entity10.getData().getMenuItem().mName);
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Drawable drawableF = kVar.f(Intrinsics.e(objValueOf, Boolean.TRUE) ? in.swiggy.android.dls.i.dls_ic_veg_12dp : in.swiggy.android.dls.i.dls_ic_non_veg_12dp);
            drawableF.setBounds(0, 0, drawableF.getIntrinsicWidth(), drawableF.getIntrinsicHeight());
            int i5 = Build.VERSION.SDK_INT >= 29 ? 2 : 1;
            if (objValueOf != null) {
                ImageSpan imageSpan = new ImageSpan(drawableF, i5);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) " ");
                spannableStringBuilder.setSpan(imageSpan, length, spannableStringBuilder.length(), 17);
                spannableStringBuilder.append((CharSequence) " ");
            }
            spannableStringBuilder.append((CharSequence) displayName);
            observableField7.f(new SpannableString(new SpannedString(spannableStringBuilder)));
            observableField8.f(displayName);
        }
        ArrayList arrayList3 = new ArrayList();
        IMProductWithAnalytics iMProductWithAnalytics5 = this.e1;
        if (iMProductWithAnalytics5 != null && (item9 = iMProductWithAnalytics5.getItem()) != null && (variations = item9.getVariations()) != null) {
            Iterator it6 = variations.iterator();
            while (it6.hasNext()) {
                List attributeTags = ((Variation) it6.next()).getAttributeTags();
                arrayList3.addAll(attributeTags != null ? attributeTags : EmptyList.f87280a);
            }
        }
        ProductCardWidgetDataModel productCardWidgetDataModel8 = this.p1;
        if (productCardWidgetDataModel8 != null && (asIMProductWithAnalytics3 = productCardWidgetDataModel8.getAsIMProductWithAnalytics()) != null && (item8 = asIMProductWithAnalytics3.getItem()) != null) {
            Iterator it7 = P5(item8).iterator();
            while (it7.hasNext()) {
                List attributeTags2 = ((Variation) it7.next()).getAttributeTags();
                arrayList3.addAll(attributeTags2 != null ? attributeTags2 : EmptyList.f87280a);
            }
        }
        IMProductWithAnalytics iMProductWithAnalytics6 = this.e1;
        if (iMProductWithAnalytics6 != null && (item7 = iMProductWithAnalytics6.getItem()) != null && (badges = item7.getBadges()) != null) {
            List<Badge> list4 = badges;
            if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                Iterator it8 = list4.iterator();
                while (true) {
                    if (it8.hasNext()) {
                        if (((Badge) it8.next()).getBadgeType() == BadgeType.BADGE_TYPE_HANDPICKED) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
        } else {
            z = false;
            break;
        }
        Object aVar2 = arrayList3.isEmpty() ? th : new in.swiggy.dls.im.componentkit.items.a(CollectionsKt.E0(CollectionsKt.H0(arrayList3)), z ? TextColor.COLOR_PRIMARY_HANDPICKED : TextColor.TEXT_COLOR_MED_EMPHASIS, z ? in.swiggy.android.dls.g.color_light_pink : in.swiggy.android.dls.g.slate05, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, in.swiggy.dls.im.componentkit.c.im_ck_attributes_drawable_v2, 0, null, 224);
        ObservableInt observableInt3 = this.A2;
        if (aVar2 == null) {
            observableInt3.f(8);
        } else {
            observableInt3.f(0);
            this.B2.f(aVar2);
        }
        if (observableBoolean5.b) {
            ProductCardWidgetDataModel productCardWidgetDataModel9 = this.p1;
            if (productCardWidgetDataModel9 != null) {
                if (productCardWidgetDataModel9 instanceof ProductCardWidgetDataModel.MartItem) {
                    final IMProductWithAnalytics product = ((ProductCardWidgetDataModel.MartItem) productCardWidgetDataModel9).getProduct();
                    product.getItem();
                    int i6 = observableInt.b;
                    InstamartProduct item14 = product.getItem();
                    final int i7 = 0;
                    final int i8 = 1;
                    gVar = new in.swiggy.android.dls.addbutton.g(in.swiggy.android.dls.addbutton.q.f43981c, new Function0(this) { // from class: in.swiggy.android.fragments.quickoverlay.o
                        public final /* synthetic */ v b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Pair pair;
                            int i9 = i7;
                            IMProductWithAnalytics iMProductWithAnalytics7 = product;
                            v vVar = this.b;
                            switch (i9) {
                                case 0:
                                    if (iMProductWithAnalytics7.getItem().getVariations().size() > 1) {
                                        vVar.K5(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE, null);
                                        vVar.I().h("OPEN_GIFTING_VARIANT_SELECTION", null, null, p0.e(new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics7)));
                                    } else {
                                        InstamartProduct item15 = iMProductWithAnalytics7.getItem();
                                        Variation variation3 = (Variation) CollectionsKt.firstOrNull(item15.getVariations());
                                        if (vVar.I4() == 0) {
                                            vVar.K5(EventType.CLICK_ADD, variation3 != null ? variation3.getStoreId() : null);
                                        } else {
                                            vVar.K5(EventType.CLICK_INCR, variation3 != null ? variation3.getStoreId() : null);
                                        }
                                        if (variation3 != null) {
                                            vVar.x4().f(new in.swiggy.android.giftingCartKit.operations.d(item15.getProductId(), in.swiggy.android.imCart.utils.a.f(variation3.copy(((-9) & 1) != 0 ? variation3.itemId : null, ((-9) & 2) != 0 ? variation3.spinId : null, ((-9) & 4) != 0 ? variation3.storeId : null, ((-9) & 8) != 0 ? variation3.name : item15.getDisplayName(), ((-9) & 16) != 0 ? variation3.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variation3.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variation3.subCategoryType : null, ((-9) & 128) != 0 ? variation3.brandName : null, ((-9) & 256) != 0 ? variation3.images : null, ((-9) & 512) != 0 ? variation3.mediaItems : null, ((-9) & 1024) != 0 ? variation3.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variation3.isSuperSaver : false, ((-9) & 4096) != 0 ? variation3.price : null, ((-9) & 8192) != 0 ? variation3.category : null, ((-9) & 16384) != 0 ? variation3.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation3.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation3.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variation3.weightInfo : null, ((-9) & 262144) != 0 ? variation3.inStock : false, ((-9) & 524288) != 0 ? variation3.couponLessOffers : null, ((-9) & 1048576) != 0 ? variation3.isStockLimited : false, ((-9) & 2097152) != 0 ? variation3.shipmentId : null, ((-9) & 4194304) != 0 ? variation3.shortDescription : null, ((-9) & 8388608) != 0 ? variation3.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variation3.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variation3.isRxRequired : false, ((-9) & 67108864) != 0 ? variation3.isKycRequired : false, ((-9) & 134217728) != 0 ? variation3.rxTag : null, ((-9) & 268435456) != 0 ? variation3.healthTag : null, ((-9) & 536870912) != 0 ? variation3.defaultTag : null, ((-9) & 1073741824) != 0 ? variation3.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variation3.attributeTags : null, (131071 & 1) != 0 ? variation3.isPrintItem : false, (131071 & 2) != 0 ? variation3.printAttributes : null, (131071 & 4) != 0 ? variation3.sla : null, (131071 & 8) != 0 ? variation3.instamartProductRating : null, (131071 & 16) != 0 ? variation3.isWishListed : false, (131071 & 32) != 0 ? variation3.aiAttributeTags : null, (131071 & 64) != 0 ? variation3.emiInfo : null, (131071 & 128) != 0 ? variation3.offerPanels : null, (131071 & 256) != 0 ? variation3.offerCallout : null, (131071 & 512) != 0 ? variation3.stealDealInfo : null, (131071 & 1024) != 0 ? variation3.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variation3.obdCallOut : null, (131071 & 4096) != 0 ? variation3.prebookInfo : null, (131071 & 8192) != 0 ? variation3.quantityLeftText : null, (131071 & 16384) != 0 ? variation3.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation3.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation3.styleAttributes : null), item15.getProductId(), false, 0, null, null, item15.getParentProductId(), null, null, 222), vVar.j(), item15.getUniqueItemId()));
                                        }
                                    }
                                    break;
                                default:
                                    in.swiggy.android.imCart.e0 cart = vVar.x4().f51641a.getCart();
                                    if (cart instanceof c0) {
                                        List list5 = ((c0) cart).f52017a.b;
                                        ArrayList arrayList4 = new ArrayList();
                                        for (Object obj2 : list5) {
                                            if (Intrinsics.e(((in.swiggy.android.imCart.data.l) obj2).f52273a, iMProductWithAnalytics7.getItem().getProductId())) {
                                                arrayList4.add(obj2);
                                            }
                                        }
                                        int size = arrayList4.size();
                                        if (size == 0) {
                                            pair = new Pair(Boolean.FALSE, null);
                                        } else if (size != 1) {
                                            pair = new Pair(Boolean.TRUE, null);
                                        } else {
                                            Boolean bool = Boolean.FALSE;
                                            in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) CollectionsKt.firstOrNull(arrayList4);
                                            pair = new Pair(bool, lVar != null ? lVar.f52274c : null);
                                        }
                                    } else {
                                        pair = new Pair(Boolean.FALSE, null);
                                    }
                                    boolean zBooleanValue = ((Boolean) pair.f87263a).booleanValue();
                                    Variation variation4 = (Variation) pair.b;
                                    if (zBooleanValue) {
                                        vVar.K5(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE, null);
                                        vVar.I().h("OPEN_GIFTING_VARIANT_SELECTION", null, null, p0.e(new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics7)));
                                    } else {
                                        vVar.K5(EventType.CLICK_DEC, variation4 != null ? variation4.getStoreId() : null);
                                        if (variation4 != null) {
                                            vVar.x4().f(new in.swiggy.android.giftingCartKit.operations.b(iMProductWithAnalytics7.getItem().getProductId(), variation4.getItemId(), variation4.getSpinId(), 1, iMProductWithAnalytics7.getItem().getUniqueItemId()));
                                        }
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, new Function0(this) { // from class: in.swiggy.android.fragments.quickoverlay.o
                        public final /* synthetic */ v b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Pair pair;
                            int i9 = i8;
                            IMProductWithAnalytics iMProductWithAnalytics7 = product;
                            v vVar = this.b;
                            switch (i9) {
                                case 0:
                                    if (iMProductWithAnalytics7.getItem().getVariations().size() > 1) {
                                        vVar.K5(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE, null);
                                        vVar.I().h("OPEN_GIFTING_VARIANT_SELECTION", null, null, p0.e(new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics7)));
                                    } else {
                                        InstamartProduct item15 = iMProductWithAnalytics7.getItem();
                                        Variation variation3 = (Variation) CollectionsKt.firstOrNull(item15.getVariations());
                                        if (vVar.I4() == 0) {
                                            vVar.K5(EventType.CLICK_ADD, variation3 != null ? variation3.getStoreId() : null);
                                        } else {
                                            vVar.K5(EventType.CLICK_INCR, variation3 != null ? variation3.getStoreId() : null);
                                        }
                                        if (variation3 != null) {
                                            vVar.x4().f(new in.swiggy.android.giftingCartKit.operations.d(item15.getProductId(), in.swiggy.android.imCart.utils.a.f(variation3.copy(((-9) & 1) != 0 ? variation3.itemId : null, ((-9) & 2) != 0 ? variation3.spinId : null, ((-9) & 4) != 0 ? variation3.storeId : null, ((-9) & 8) != 0 ? variation3.name : item15.getDisplayName(), ((-9) & 16) != 0 ? variation3.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variation3.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variation3.subCategoryType : null, ((-9) & 128) != 0 ? variation3.brandName : null, ((-9) & 256) != 0 ? variation3.images : null, ((-9) & 512) != 0 ? variation3.mediaItems : null, ((-9) & 1024) != 0 ? variation3.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variation3.isSuperSaver : false, ((-9) & 4096) != 0 ? variation3.price : null, ((-9) & 8192) != 0 ? variation3.category : null, ((-9) & 16384) != 0 ? variation3.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation3.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation3.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variation3.weightInfo : null, ((-9) & 262144) != 0 ? variation3.inStock : false, ((-9) & 524288) != 0 ? variation3.couponLessOffers : null, ((-9) & 1048576) != 0 ? variation3.isStockLimited : false, ((-9) & 2097152) != 0 ? variation3.shipmentId : null, ((-9) & 4194304) != 0 ? variation3.shortDescription : null, ((-9) & 8388608) != 0 ? variation3.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variation3.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variation3.isRxRequired : false, ((-9) & 67108864) != 0 ? variation3.isKycRequired : false, ((-9) & 134217728) != 0 ? variation3.rxTag : null, ((-9) & 268435456) != 0 ? variation3.healthTag : null, ((-9) & 536870912) != 0 ? variation3.defaultTag : null, ((-9) & 1073741824) != 0 ? variation3.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variation3.attributeTags : null, (131071 & 1) != 0 ? variation3.isPrintItem : false, (131071 & 2) != 0 ? variation3.printAttributes : null, (131071 & 4) != 0 ? variation3.sla : null, (131071 & 8) != 0 ? variation3.instamartProductRating : null, (131071 & 16) != 0 ? variation3.isWishListed : false, (131071 & 32) != 0 ? variation3.aiAttributeTags : null, (131071 & 64) != 0 ? variation3.emiInfo : null, (131071 & 128) != 0 ? variation3.offerPanels : null, (131071 & 256) != 0 ? variation3.offerCallout : null, (131071 & 512) != 0 ? variation3.stealDealInfo : null, (131071 & 1024) != 0 ? variation3.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variation3.obdCallOut : null, (131071 & 4096) != 0 ? variation3.prebookInfo : null, (131071 & 8192) != 0 ? variation3.quantityLeftText : null, (131071 & 16384) != 0 ? variation3.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation3.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation3.styleAttributes : null), item15.getProductId(), false, 0, null, null, item15.getParentProductId(), null, null, 222), vVar.j(), item15.getUniqueItemId()));
                                        }
                                    }
                                    break;
                                default:
                                    in.swiggy.android.imCart.e0 cart = vVar.x4().f51641a.getCart();
                                    if (cart instanceof c0) {
                                        List list5 = ((c0) cart).f52017a.b;
                                        ArrayList arrayList4 = new ArrayList();
                                        for (Object obj2 : list5) {
                                            if (Intrinsics.e(((in.swiggy.android.imCart.data.l) obj2).f52273a, iMProductWithAnalytics7.getItem().getProductId())) {
                                                arrayList4.add(obj2);
                                            }
                                        }
                                        int size = arrayList4.size();
                                        if (size == 0) {
                                            pair = new Pair(Boolean.FALSE, null);
                                        } else if (size != 1) {
                                            pair = new Pair(Boolean.TRUE, null);
                                        } else {
                                            Boolean bool = Boolean.FALSE;
                                            in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) CollectionsKt.firstOrNull(arrayList4);
                                            pair = new Pair(bool, lVar != null ? lVar.f52274c : null);
                                        }
                                    } else {
                                        pair = new Pair(Boolean.FALSE, null);
                                    }
                                    boolean zBooleanValue = ((Boolean) pair.f87263a).booleanValue();
                                    Variation variation4 = (Variation) pair.b;
                                    if (zBooleanValue) {
                                        vVar.K5(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE, null);
                                        vVar.I().h("OPEN_GIFTING_VARIANT_SELECTION", null, null, p0.e(new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics7)));
                                    } else {
                                        vVar.K5(EventType.CLICK_DEC, variation4 != null ? variation4.getStoreId() : null);
                                        if (variation4 != null) {
                                            vVar.x4().f(new in.swiggy.android.giftingCartKit.operations.b(iMProductWithAnalytics7.getItem().getProductId(), variation4.getItemId(), variation4.getSpinId(), 1, iMProductWithAnalytics7.getItem().getUniqueItemId()));
                                        }
                                    }
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, new in.swiggy.android.food.pmm.g(15), null, i6, (item14.getVariations().size() <= 1 || this.S2 != null) ? th : Integer.valueOf(item14.getVariations().size()), ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_BACKGROUND, null, null, null, null, null, null, null, 260352);
                } else {
                    ObservableInt observableInt4 = observableInt;
                    if (!(productCardWidgetDataModel9 instanceof ProductCardWidgetDataModel.FoodItem)) {
                        androidx.work.impl.model.p.j();
                        return;
                    }
                    final MenuItemV2Entity dishItem = ((ProductCardWidgetDataModel.FoodItem) productCardWidgetDataModel9).getDishItem();
                    final int i9 = 0;
                    final int i10 = 1;
                    gVar = new in.swiggy.android.dls.addbutton.g(in.swiggy.android.dls.addbutton.q.f43981c, new Function0(this) { // from class: in.swiggy.android.fragments.quickoverlay.m
                        public final /* synthetic */ v b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i11 = i9;
                            MenuItemV2Entity menuItemV2Entity = dishItem;
                            v vVar = this.b;
                            switch (i11) {
                                case 0:
                                    if (vVar.I4() == 0) {
                                        vVar.L5(menuItemV2Entity, "click-item-add");
                                    } else {
                                        vVar.L5(menuItemV2Entity, "click-item-increment");
                                    }
                                    vVar.x4().f(new in.swiggy.android.giftingCartKit.operations.c(menuItemV2Entity.getData().getMenuItem(), menuItemV2Entity.getData().getRestaurant(), MenuItem.NON_VEG, null, 24));
                                    break;
                                default:
                                    vVar.L5(menuItemV2Entity, "click-item-decrement");
                                    vVar.x4().f(new in.swiggy.android.giftingCartKit.operations.a(menuItemV2Entity.getData().getMenuItem(), menuItemV2Entity.getData().getRestaurant(), MenuItem.NON_VEG));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, new Function0(this) { // from class: in.swiggy.android.fragments.quickoverlay.m
                        public final /* synthetic */ v b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i11 = i10;
                            MenuItemV2Entity menuItemV2Entity = dishItem;
                            v vVar = this.b;
                            switch (i11) {
                                case 0:
                                    if (vVar.I4() == 0) {
                                        vVar.L5(menuItemV2Entity, "click-item-add");
                                    } else {
                                        vVar.L5(menuItemV2Entity, "click-item-increment");
                                    }
                                    vVar.x4().f(new in.swiggy.android.giftingCartKit.operations.c(menuItemV2Entity.getData().getMenuItem(), menuItemV2Entity.getData().getRestaurant(), MenuItem.NON_VEG, null, 24));
                                    break;
                                default:
                                    vVar.L5(menuItemV2Entity, "click-item-decrement");
                                    vVar.x4().f(new in.swiggy.android.giftingCartKit.operations.a(menuItemV2Entity.getData().getMenuItem(), menuItemV2Entity.getData().getRestaurant(), MenuItem.NON_VEG));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    }, new in.swiggy.android.food.pmm.g(14), null, observableInt4.b, null, ItemEmphasis.LOW, null, AddItemButtonV2Variant.PRIMARY_BACKGROUND, null, null, null, null, null, null, null, 260352);
                }
                obj = gVar;
            } else {
                obj = th;
            }
        } else {
            ObservableInt observableInt5 = observableInt;
            IMProductWithAnalytics iMProductWithAnalytics7 = this.e1;
            if (iMProductWithAnalytics7 == null || (item = iMProductWithAnalytics7.getItem()) == null) {
                obj = th;
            } else {
                int i11 = observableInt5.b;
                ?? ValueOf = (item.getVariations().size() <= 1 || this.S2 != null) ? th : Integer.valueOf(item.getVariations().size());
                in.swiggy.android.dls.addbutton.q qVar = in.swiggy.android.dls.addbutton.q.f43981c;
                if (item.getVariations().size() != 1) {
                    aVar = th;
                } else {
                    Badge badge3 = (Badge) CollectionsKt.firstOrNull(item.getBadges());
                    if (badge3 != null) {
                        BadgeType badgeType3 = badge3.getBadgeType();
                        r3 = badge3;
                        if (badgeType3 != BadgeType.BADGE_TYPE_HANDPICKED) {
                            r3 = th;
                        }
                    } else {
                        r3 = th;
                    }
                    if (r3 != 0) {
                        aVar = new in.swiggy.android.dls.addbutton.a(new in.swiggy.android.dls.addbutton.b(in.swiggy.dls.im.componentkit.f.handpicked_white_thumbs_up), Integer.valueOf(k.a.z(r3.getBackgroundColor(), "#9E1E62")));
                    } else {
                        aVar = th;
                    }
                }
                gVar = new in.swiggy.android.dls.addbutton.g(qVar, new l(item, this), new l(this, item), null, null, i11, ValueOf, ItemEmphasis.LOW, aVar, AddItemButtonV2Variant.PRIMARY_BACKGROUND, null, null, null, null, null, null, null, 260352);
                obj = gVar;
            }
        }
        if (obj != null) {
            this.L2.f(obj);
        }
        IMProductWithAnalytics iMProductWithAnalytics8 = this.e1;
        ObservableBoolean observableBoolean8 = this.M2;
        if (iMProductWithAnalytics8 != null && iMProductWithAnalytics8.getItem() != null) {
            IMProductWithAnalytics iMProductWithAnalytics9 = this.e1;
            observableBoolean8.f((iMProductWithAnalytics9 == null || (item5 = iMProductWithAnalytics9.getItem()) == null || !item5.isAvailable() || (iMProductWithAnalytics = this.e1) == null || (item6 = iMProductWithAnalytics.getItem()) == null || !item6.getInStock()) ? false : true);
        }
        ProductCardWidgetDataModel productCardWidgetDataModel10 = this.p1;
        if (productCardWidgetDataModel10 != null && (asIMProductWithAnalytics2 = productCardWidgetDataModel10.getAsIMProductWithAnalytics()) != null && (item4 = asIMProductWithAnalytics2.getItem()) != null) {
            observableBoolean8.f(item4.getInStock());
        }
        ProductCardWidgetDataModel productCardWidgetDataModel11 = this.p1;
        if (productCardWidgetDataModel11 != null && (asMenuItemV2Entity4 = productCardWidgetDataModel11.getAsMenuItemV2Entity()) != null) {
            observableBoolean8.f(asMenuItemV2Entity4.getData().getMenuItem().mIsInStock);
        }
        U5();
        IMProductWithAnalytics iMProductWithAnalytics10 = this.e1;
        ObservableBoolean observableBoolean9 = this.c3;
        if (iMProductWithAnalytics10 != null && (item3 = iMProductWithAnalytics10.getItem()) != null) {
            observableBoolean9.f(item3.isAvailable() && item3.getInStock());
        }
        ProductCardWidgetDataModel productCardWidgetDataModel12 = this.p1;
        ObservableBoolean observableBoolean10 = this.d3;
        if (productCardWidgetDataModel12 != null && (asIMProductWithAnalytics = productCardWidgetDataModel12.getAsIMProductWithAnalytics()) != null && (item2 = asIMProductWithAnalytics.getItem()) != null) {
            observableBoolean10.f(item2.isAvailable() && item2.getInStock());
            observableBoolean9.f(item2.getInStock());
        }
        ProductCardWidgetDataModel productCardWidgetDataModel13 = this.p1;
        if (productCardWidgetDataModel13 != null && (asMenuItemV2Entity3 = productCardWidgetDataModel13.getAsMenuItemV2Entity()) != null) {
            RestaurantAvailability restaurantAvailability = asMenuItemV2Entity3.getData().getRestaurant().availability;
            if (restaurantAvailability != null) {
                z2 = restaurantAvailability.isOpen && asMenuItemV2Entity3.getData().getMenuItem().mIsInStock;
            }
            observableBoolean10.f(z2);
            observableBoolean9.f(asMenuItemV2Entity3.getData().getMenuItem().mIsInStock);
        }
        T3();
        j jVar = new j(0, new in.swiggy.android.fragments.j(2));
        ObservableArrayList observableArrayList = this.R2;
        observableArrayList.removeIf(jVar);
        Set set = this.V;
        if (set == null) {
            Intrinsics.l("offerPanelItemViewModelFactories");
            throw null;
        }
        in.swiggy.android.instamart_widgets.pdp.offerpanel.f fVar = (in.swiggy.android.instamart_widgets.pdp.offerpanel.f) CollectionsKt.V(set);
        if (fVar != null) {
            Variation variationM7 = m5();
            ?? A = variationM7 != null ? fVar.a(variationM7.getItemId(), variationM7.getOfferPanels(), j(), false) : th;
            if (A == 0 || A.isEmpty()) {
                i2 = 0;
                objA = th;
            } else {
                Set set2 = this.W;
                if (set2 == null) {
                    Intrinsics.l("pdpOfferPanelsViewModelFactories");
                    throw th;
                }
                ?? r6 = (in.swiggy.android.instamart_widgets.pdp.offerpanel.k) CollectionsKt.V(set2);
                if (r6 == 0) {
                    objA = th;
                    i2 = 0;
                } else {
                    i2 = 0;
                    objA = r6.a(A, this.c1, false);
                }
            }
        } else {
            objA = th;
            i2 = 0;
        }
        if (objA != null) {
            observableArrayList.add(i2, objA);
        }
        U3();
        Variation variationM8 = m5();
        if (variationM8 != null) {
            Iterator it9 = variationM8.getMediaItems().iterator();
            do {
                if (!it9.hasNext()) {
                    next = th;
                    break;
                }
                next = it9.next();
            } while (((MediaItem) next).getType() != com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_IMAGE.INSTANCE.f26880a);
            MediaItem mediaItem = (MediaItem) next;
            if (mediaItem == null || (id = mediaItem.getId()) == null) {
                str2 = (String) CollectionsKt.firstOrNull(variationM8.getImages());
                if (str2 == null) {
                    str2 = str;
                }
            } else {
                str2 = id;
            }
            if (!StringsKt.T(str2)) {
                this.h4 = str2;
                ?? r7 = th;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r7, r7, new QuickOverlayViewModel$cacheShareImage$1(this, str2, r7), 3);
            }
        }
        if (this.e1 != null) {
            Z5();
        }
        ProductCardWidgetDataModel productCardWidgetDataModel14 = this.p1;
        if (productCardWidgetDataModel14 != null && productCardWidgetDataModel14.getAsIMProductWithAnalytics() != null) {
            Z5();
        }
        ProductCardWidgetDataModel productCardWidgetDataModel15 = this.p1;
        if (productCardWidgetDataModel15 != null && productCardWidgetDataModel15.getAsMenuItemV2Entity() != null && (productCardWidgetDataModel = this.p1) != null && (asMenuItemV2Entity = productCardWidgetDataModel.getAsMenuItemV2Entity()) != null && (data = asMenuItemV2Entity.getData()) != null && (menuItem = data.getMenuItem()) != null) {
            int i12 = in.swiggy.android.dishkit.d0.string_with_peranthisis;
            ProductCardWidgetDataModel productCardWidgetDataModel16 = this.p1;
            in.swiggy.dls.componentkit.menuitem.rating.e eVarC = in.swiggy.android.mxn.gifting.utils.a.c(menuItem, kVar, i12, (productCardWidgetDataModel16 == null || (asMenuItemV2Entity2 = productCardWidgetDataModel16.getAsMenuItemV2Entity()) == null || (data2 = asMenuItemV2Entity2.getData()) == null) ? null : data2.getRestaurant(), 8);
            ObservableInt observableInt6 = this.i3;
            if (eVarC == null) {
                observableInt6.f(8);
            } else {
                this.h3.f(in.swiggy.android.mxn.gifting.utils.a.d(eVarC));
                observableInt6.f(0);
            }
        }
        ProductCardWidgetDataModel productCardWidgetDataModel17 = this.p1;
        if (productCardWidgetDataModel17 != null && productCardWidgetDataModel17.getAsMenuItemV2Entity() != null) {
            ObservableArrayList observableArrayList2 = this.V2;
            observableArrayList2.clear();
            in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) this.e4.getF87262a();
            if (aVar3 != null) {
                observableArrayList2.add(aVar3);
            }
        }
        W5();
    }

    public final ObservableField S4() {
        return this.N2;
    }

    public final void S5(Variation variation) {
        InstamartProduct item;
        String icon;
        this.O3.f(q4(P4(variation)));
        boolean z = false;
        if (variation != null) {
            boolean zIsRxRequired = variation.isRxRequired();
            ObservableBoolean observableBoolean = this.q2;
            if (!zIsRxRequired || variation.getRxTag() == null) {
                observableBoolean.f(false);
            } else {
                observableBoolean.f(true);
                Lazy lazy = this.y3;
                in.swiggy.android.instamart_widgets.rxdescription.a aVar = (in.swiggy.android.instamart_widgets.rxdescription.a) lazy.getF87262a();
                if (aVar != null) {
                    RxTag rxTag = variation.getRxTag();
                    if (rxTag == null || (icon = rxTag.getIcon()) == null) {
                        icon = "InstamartAssets/Prescription.png";
                    }
                    aVar.f54887f.f(icon);
                }
                in.swiggy.android.instamart_widgets.rxdescription.a aVar2 = (in.swiggy.android.instamart_widgets.rxdescription.a) lazy.getF87262a();
                if (aVar2 != null) {
                    aVar2.a();
                }
            }
        }
        a6(variation.getShortDescription());
        this.C2.f(variation.getQuantitySecondaryDescription().length() == 0 ? variation.getQuantityPrimaryDescription() : androidx.camera.camera2.internal.l.p(variation.getQuantityPrimaryDescription(), " (", variation.getQuantitySecondaryDescription(), ")"));
        IMProductWithAnalytics iMProductWithAnalytics = this.e1;
        if (iMProductWithAnalytics != null && (item = iMProductWithAnalytics.getItem()) != null) {
            boolean z2 = item.getVariations().size() > 1;
            boolean z3 = item.isAvailable() && item.getInStock();
            if (z2 && z3) {
                z = true;
            }
            this.D2.f(z);
            this.K2.f(l4().A3(item.getProductId(), ItemType.SPIN_COLLECTION_ITEM));
        }
        Q5(variation);
        T5(variation);
        V5(variation);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new QuickOverlayViewModel$updateDataOnFrontVariationChange$1(this, null), 3);
    }

    public final void T3() {
        j jVar = new j(1, new in.swiggy.android.fragments.j(4));
        ObservableArrayList observableArrayList = this.R2;
        observableArrayList.removeIf(jVar);
        dagger.a aVar = this.D;
        if (aVar == null) {
            Intrinsics.l("openBoxDeliveryViewModelFactory");
            throw null;
        }
        in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b bVar = (in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b) aVar.get();
        Variation variationM5 = m5();
        in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.a aVarA = bVar.a(variationM5 != null ? variationM5.getObdCallOut() : null, j());
        if (aVarA != null) {
            observableArrayList.add(0, aVarA);
        }
    }

    public final ObservableField T4() {
        return this.m3;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0033  */
    public final void T5(Variation variation) {
        boolean z;
        Variation variationM5 = m5();
        if (variationM5 != null) {
            in.swiggy.android.imCart.listeners.k kVarL4 = l4();
            ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
            kVarL4.getClass();
            itemType.getClass();
            FlashSalePrice flashSalePrice = variationM5.getPrice().getFlashSalePrice();
            if (flashSalePrice != null && kVarL4.W1(variationM5.getItemId(), variationM5.getSpinId(), itemType) <= flashSalePrice.getRedemptionUnits()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        ObservableField observableField = this.H2;
        observableField.f(boolValueOf);
        boolean zE = Intrinsics.e(observableField.b, Boolean.TRUE);
        ObservableField observableField2 = this.F2;
        if (zE) {
            observableField2.f("");
        } else {
            Variation variationM6 = m5();
            observableField2.f(variationM6 != null ? androidx.camera.camera2.internal.l.i((int) in.swiggy.android.imCart.utils.a.d(variationM6, l4()), "₹") : "");
            this.G2.f((!this.a3.b || variation.getPrice().getMaxSaverPrice() == null) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_DISABLED);
        }
        this.r3.f(variation.getPrice().getFlashSalePrice() != null);
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void U1(List list, boolean z, int i2, int i3, ObservableInt observableInt, int[] iArr, ObservableInt observableInt2, boolean z2) {
        list.getClass();
        observableInt.getClass();
        if (i2 >= list.size() || i2 < 0) {
            return;
        }
        in.swiggy.android.mxn.instamart.pdp.a aVar = this.w3;
        if (aVar != null) {
            aVar.j();
        }
        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) list.get(i2);
        if (z) {
            in.swiggy.android.mxn.instamart.pdp.a aVar3 = new in.swiggy.android.mxn.instamart.pdp.a(list);
            dagger.a aVar4 = this.U;
            if (aVar4 == null) {
                Intrinsics.l("imPdpRendererMembersInjector");
                throw null;
            }
            ((dagger.b) aVar4.get()).injectMembers(aVar3);
            aVar3.h(observableInt, new ObservableInt(), iArr, i2, aVar2, observableInt2, z2);
            this.w3 = aVar3;
        }
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final ObservableBoolean U2() {
        return this.X3;
    }

    public final void U3() {
        String str;
        MenuItemV2Entity asMenuItemV2Entity;
        ListingMenuItem data;
        MenuItem menuItem;
        ProductCardWidgetDataModel productCardWidgetDataModel = this.p1;
        if (productCardWidgetDataModel == null || (asMenuItemV2Entity = productCardWidgetDataModel.getAsMenuItemV2Entity()) == null || (data = asMenuItemV2Entity.getData()) == null || (menuItem = data.getMenuItem()) == null || (str = menuItem.mDescription) == null) {
            str = "";
        }
        if (!StringsKt.T(str)) {
            in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
            eVar.i(str);
            eVar.h(TextStyleV2.BODY3_NEUTRAL_REGULAR);
            eVar.b(TextColor.TEXT_COLOR_MED_EMPHASIS);
            in.swiggy.android.instamart_widgets_kit.pdp.content.c cVar = new in.swiggy.android.instamart_widgets_kit.pdp.content.c(eVar);
            Set set = this.G;
            if (set == null) {
                Intrinsics.l("descriptionTextViewModelFactories");
                throw null;
            }
            in.swiggy.android.instamart_widgets.pdp.content.d dVar = (in.swiggy.android.instamart_widgets.pdp.content.d) CollectionsKt.V(set);
            if (dVar == null) {
                return;
            }
            ArrayList arrayList = this.U2;
            arrayList.clear();
            in.swiggy.android.food.pmm.g gVar = new in.swiggy.android.food.pmm.g(13);
            int i2 = in.swiggy.android.dls.h.spacing_medium;
            in.swiggy.android.mvvm.services.k kVar = this.f51505g;
            arrayList.addAll(kotlin.collections.z.c(in.swiggy.android.instamart_widgets.pdp.content.d.a(dVar, cVar, gVar, false, new in.swiggy.dls.componentkit.menuitem.rating.c((int) kVar.s(i2), (int) kVar.s(in.swiggy.android.dls.h.spacing_medium), 0, (int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_20dp)), false, null, 52)));
        }
        ObservableBoolean observableBoolean = this.C3;
        if (observableBoolean.b) {
            in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarY4 = Y4();
            in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVar = aVarY4 != null ? aVarY4 : null;
            if (aVar != null) {
                aVar.f54833h.f(true);
                aVar.f54831f.f(false);
                aVar.a();
            }
        }
        boolean z = (observableBoolean.b && !ProductCardWidgetDataModelKt.isMartItem(this.p1) && StringsKt.T(str)) ? false : true;
        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarY5 = Y4();
        if (!z || aVarY5 == null) {
            return;
        }
        ObservableArrayList observableArrayList = this.R2;
        if (observableArrayList.contains(aVarY5)) {
            return;
        }
        observableArrayList.add(aVarY5);
    }

    public final ObservableField U4() {
        return this.j3;
    }

    public final void U5() {
        Variation variationM5;
        if (this.C3.b || (variationM5 = m5()) == null) {
            return;
        }
        a0 a0VarB = in.swiggy.android.imCart.utils.a.b(variationM5, this.a3.b, false);
        ObservableInt observableInt = this.Z2;
        if (a0VarB == null) {
            observableInt.f(8);
            return;
        }
        this.Y2.f(a0VarB);
        observableInt.f(0);
        this.f51507i.f(0);
    }

    public final void V3(int i2) {
        Integer num = (Integer) this.O2.b;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(num != null ? num.intValue() : 0, i2);
        valueAnimatorOfInt.setDuration(250L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.fragments.quickoverlay.p
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                valueAnimator.getClass();
                ObservableField observableField = this.f51493a.O2;
                Object animatedValue = valueAnimator.getAnimatedValue();
                animatedValue.getClass();
                observableField.f((Integer) animatedValue);
            }
        });
        valueAnimatorOfInt.start();
    }

    public final ObservableField V4() {
        return this.l3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0041  */
    public final void V5(Variation variation) {
        String description;
        String discount;
        Variation variationM5 = m5();
        if (variationM5 != null) {
            FlashSalePrice flashSalePrice = variationM5.getPrice().getFlashSalePrice();
            if (flashSalePrice != null) {
                in.swiggy.android.imCart.listeners.k kVarL4 = l4();
                ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
                kVarL4.getClass();
                itemType.getClass();
                FlashSalePrice flashSalePrice2 = variationM5.getPrice().getFlashSalePrice();
                if (flashSalePrice2 != null && kVarL4.W1(variationM5.getItemId(), variationM5.getSpinId(), itemType) <= flashSalePrice2.getRedemptionUnits()) {
                    description = variationM5.getPrice().getOffer().getDescription();
                } else {
                    description = flashSalePrice.getListingDescription();
                }
            } else {
                description = variationM5.getPrice().getOffer().getDescription();
            }
        } else {
            description = "";
        }
        FlashSalePrice flashSalePrice3 = variation.getPrice().getFlashSalePrice();
        String listingDescription = flashSalePrice3 != null ? flashSalePrice3.getListingDescription() : null;
        MaxSaverPrice maxSaverPrice = variation.getPrice().getMaxSaverPrice();
        if (maxSaverPrice == null || (discount = maxSaverPrice.getDiscount()) == null) {
            discount = "";
        }
        if (this.a3.b && variation.getPrice().getMaxSaverPrice() != null) {
            description = discount;
        } else if (StringsKt.T(description)) {
            description = listingDescription;
        }
        this.I2.f(description != null ? description : "");
        this.J2.f(true ^ (description == null || StringsKt.T(description)));
    }

    public final void W3() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new QuickOverlayViewModel$dismiss$1(this, null), 3);
    }

    public final ObservableField W4() {
        return this.k3;
    }

    public final void W5() {
        Price price;
        Variation variationM5 = m5();
        boolean z = false;
        ObservableBoolean observableBoolean = this.a3;
        String pricePerUnit = null;
        a0 a0VarB = variationM5 != null ? in.swiggy.android.imCart.utils.a.b(variationM5, observableBoolean.b, false) : null;
        if (observableBoolean.b && a0VarB != null) {
            z = true;
        }
        if ((a0VarB != null && a0VarB.f83756h && Intrinsics.e(this.H2.b, Boolean.TRUE)) || z) {
            if (a0VarB != null) {
                pricePerUnit = a0VarB.f83759k;
            }
        } else if (variationM5 != null && (price = variationM5.getPrice()) != null) {
            pricePerUnit = price.getPricePerUnit();
        }
        ObservableField observableField = this.k3;
        if (pricePerUnit == null || StringsKt.T(pricePerUnit) || !((Boolean) this.n3.getF87262a()).booleanValue()) {
            observableField.f(Boolean.FALSE);
            return;
        }
        observableField.f(Boolean.TRUE);
        this.m3.f(Float.valueOf(z ? 0.6f : 1.0f));
        this.l3.f(z ? TextColor.MAX_SAVER_PRIMARY : TextColor.TEXT_COLOR_LOW_EMPHASIS);
        this.j3.f(this.f51505g.d(in.swiggy.dls.im.componentkit.g.im_ck_ppu_price, pricePerUnit));
    }

    public final HashMap X3(HashMap map) {
        if (map == null) {
            return null;
        }
        Set setU = x.U(new String[]{"requestId", "bl", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, "storeId", "secondaryStoreId"});
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (setU.contains(str)) {
                map2.put(str, str2);
            }
        }
        in.swiggy.android.instamart.repository.k kVarS5 = s5();
        StoreType storeType = StoreType.PRIMARY;
        String strF = kVarS5.f(storeType);
        if (strF == null) {
            strF = r5(storeType);
        }
        map2.put("storeId", strF);
        in.swiggy.android.instamart.repository.k kVarS6 = s5();
        StoreType storeType2 = StoreType.SECONDARY;
        String strF2 = kVarS6.f(storeType2);
        if (strF2 == null) {
            strF2 = r5(storeType2);
        }
        map2.put("secondaryStoreId", strF2);
        if (map2.isEmpty()) {
            return null;
        }
        return map2;
    }

    public final IMProductWithAnalytics X4() {
        return this.e1;
    }

    public final void X5() {
        if (this.C3.b) {
            int i2 = in.swiggy.android.commonsui.ui.g.dimen_52dp;
            in.swiggy.android.mvvm.services.k kVar = this.f51505g;
            int iN = kVar.n(i2);
            if (this.a2) {
                iN += kVar.n(in.swiggy.android.commonsui.ui.g.dimen_127dp);
            }
            if (this.W1) {
                if (!this.U1) {
                    V3(iN);
                } else {
                    this.O2.f(Integer.valueOf(iN));
                    this.U1 = false;
                }
            }
        }
    }

    public final ObservableField Y3() {
        return this.Q2;
    }

    public final in.swiggy.android.instamart_widgets.pdp.productdetailscta.a Y4() {
        return (in.swiggy.android.instamart_widgets.pdp.productdetailscta.a) this.R3.getF87262a();
    }

    public final void Y5() {
        int iN;
        boolean z = this.Z1;
        in.swiggy.android.mvvm.services.k kVar = this.f51505g;
        if (z) {
            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_127dp);
        } else {
            iN = this.b2 ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_52dp) : 0;
        }
        if (this.W1) {
            if (!this.U1) {
                V3(iN);
            } else {
                this.O2.f(Integer.valueOf(iN));
                this.U1 = false;
            }
        }
    }

    public final ObservableField Z3() {
        return this.E2;
    }

    public final ObservableField Z4() {
        return this.h3;
    }

    public final void Z5() {
        in.swiggy.dls.im.componentkit.items.productRating.b bVarS;
        Variation variationM5 = m5();
        if (variationM5 == null) {
            return;
        }
        InstamartProductRating instamartProductRating = variationM5.getInstamartProductRating();
        ObservableInt observableInt = this.i3;
        if (instamartProductRating == null) {
            observableInt.f(8);
            return;
        }
        if (this.C3.b) {
            in.swiggy.dls.componentkit.menuitem.rating.e eVarB = in.swiggy.android.mxn.gifting.utils.a.b(variationM5, this.f51505g, true);
            bVarS = eVarB != null ? in.swiggy.android.mxn.gifting.utils.a.d(eVarB) : null;
        } else {
            bVarS = com.google.android.play.core.splitinstall.l.s(variationM5, true);
        }
        this.h3.f(bVarS);
        observableInt.f(0);
    }

    public final ObservableField a4() {
        return this.L2;
    }

    public final ObservableInt a5() {
        return this.K2;
    }

    public final void a6(String str) {
        if (str == null) {
            str = "";
        }
        this.y2.f(str);
        this.z2.f(!StringsKt.T(str));
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final void b0(boolean z) {
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final z b1() {
        return this.a4;
    }

    public final ObservableBoolean b4() {
        return this.M2;
    }

    public final ObservableField b5() {
        return this.C2;
    }

    public final void b6(IMProductWithAnalytics iMProductWithAnalytics) {
        InstamartProduct item;
        IMProductWithAnalytics iMProductWithAnalytics2;
        InstamartProduct item2;
        PrebookInfo prebookInfo;
        HashMap mapE = p0.e(new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics), new Pair("INSTAMART_SHOW_CROSS_SELL", Boolean.FALSE));
        if (this.C3.b) {
            mapE.put("IS_GIFTING_FLOW", Boolean.TRUE);
        }
        if (H4() == BusinessLine.Instamart) {
            Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
            mapE.put("INSTAMART_SHOW_MULTI_VARIANT_HC", Boolean.valueOf(((Boolean) this.f51509k.getF87262a()).booleanValue() && !((variation == null || (prebookInfo = variation.getPrebookInfo()) == null) ? false : prebookInfo.getShowHalfCard())));
        }
        HashMap map = this.C0;
        if (map == null) {
            map = new HashMap();
        }
        HashMap map2 = map;
        map2.put("fullScreen", String.valueOf(this.A1 == PDPLaunchType.FULL_SCREEN));
        IMProductWithAnalytics iMProductWithAnalytics3 = this.e1;
        map2.put("oos-flag", String.valueOf(iMProductWithAnalytics3 == null || (item = iMProductWithAnalytics3.getItem()) == null || !item.isAvailable() || (iMProductWithAnalytics2 = this.e1) == null || (item2 = iMProductWithAnalytics2.getItem()) == null || !item2.getInStock()));
        map2.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        I().r("OPEN_VARIANT_SELECTION", null, mapE, this.c1, map2);
    }

    public final ObservableField c4() {
        return this.B2;
    }

    public final ObservableBoolean c5() {
        return this.e2;
    }

    public final ObservableInt d4() {
        return this.A2;
    }

    public final in.swiggy.android.listingkit.f d5() {
        return (in.swiggy.android.listingkit.f) this.H3.getF87262a();
    }

    public final ObservableBoolean e4() {
        return this.f3;
    }

    public final in.swiggy.android.mxn.grid.helpers.f e5() {
        return this.T3;
    }

    public final ObservableField f4() {
        return this.o3;
    }

    public final ObservableArrayList f5() {
        return this.V2;
    }

    public final ObservableField g4() {
        return this.p3;
    }

    public final ObservableField g5() {
        return this.u2;
    }

    public final ObservableField h4() {
        return this.q3;
    }

    public final ObservableBoolean h5() {
        return this.v2;
    }

    public final ObservableInt i4() {
        return this.s3;
    }

    public final ObservableBoolean i5() {
        return this.q2;
    }

    public final String j() {
        return (String) this.A3.getF87262a();
    }

    public final ObservableInt j4() {
        return this.t3;
    }

    public final ObservableBoolean j5() {
        return this.p2;
    }

    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.x;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final in.swiggy.android.commonsui.exoplayerpool.c k3() {
        in.swiggy.android.commonsui.exoplayerpool.c cVar = this.B;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("exoPlayerProvider");
        throw null;
    }

    public final ObservableInt k4() {
        return this.f51507i;
    }

    public final ObservableField k5() {
        return this.O3;
    }

    public final in.swiggy.android.imCart.listeners.k l4() {
        return (in.swiggy.android.imCart.listeners.k) this.N3.getF87262a();
    }

    public final ObservableField l5() {
        return this.O2;
    }

    public final ObservableField m4() {
        return this.f2;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00c0 A[SYNTHETIC] */
    public final Variation m5() {
        IMProductWithAnalytics asIMProductWithAnalytics;
        InstamartProduct item;
        Iterator<T> it;
        Object next;
        Variation variation;
        Object next2;
        Object next3;
        Variation variation2;
        Variation variation3 = this.V1;
        if (variation3 != null) {
            return variation3;
        }
        IMProductWithAnalytics iMProductWithAnalytics = this.e1;
        Object obj = null;
        if (iMProductWithAnalytics != null && (item = iMProductWithAnalytics.getItem()) != null) {
            in.swiggy.android.imCart.e0 cart = F4().getCart();
            if (cart instanceof c0) {
                Iterator it2 = ((c0) cart).f52017a.b.iterator();
                loop0: while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) next2;
                    List<Variation> variations = item.getVariations();
                    if (!(variations instanceof Collection) || !variations.isEmpty()) {
                        Iterator<T> it3 = variations.iterator();
                        while (it3.hasNext()) {
                            if (Intrinsics.e(((Variation) it3.next()).getItemId(), lVar.f52274c.getItemId())) {
                                break loop0;
                            }
                        }
                    }
                }
                in.swiggy.android.imCart.data.l lVar2 = (in.swiggy.android.imCart.data.l) next2;
                String itemId = (lVar2 == null || (variation2 = lVar2.f52274c) == null) ? null : variation2.getItemId();
                if (itemId != null) {
                    Iterator<T> it4 = item.getVariations().iterator();
                    do {
                        if (!it4.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it4.next();
                    } while (!Intrinsics.e(((Variation) next3).getItemId(), itemId));
                    variation = (Variation) next3;
                    if (variation == null) {
                        it = item.getVariations().iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!((Variation) next).isListingVariant());
                        variation = (Variation) next;
                        if (variation == null) {
                            variation = (Variation) CollectionsKt.firstOrNull(item.getVariations());
                        }
                    }
                } else {
                    it = item.getVariations().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!((Variation) next).isListingVariant());
                    variation = (Variation) next;
                    if (variation == null) {
                        variation = (Variation) CollectionsKt.firstOrNull(item.getVariations());
                    }
                }
            } else {
                it = item.getVariations().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!((Variation) next).isListingVariant());
                variation = (Variation) next;
                if (variation == null) {
                    variation = (Variation) CollectionsKt.firstOrNull(item.getVariations());
                }
            }
            this.V1 = variation;
        }
        ProductCardWidgetDataModel productCardWidgetDataModel = this.p1;
        if (productCardWidgetDataModel != null && (asIMProductWithAnalytics = productCardWidgetDataModel.getAsIMProductWithAnalytics()) != null) {
            ArrayList arrayListP5 = P5(asIMProductWithAnalytics.getItem());
            for (Object obj2 : arrayListP5) {
                if (((Variation) obj2).isListingVariant()) {
                    obj = obj2;
                    break;
                }
            }
            Variation variation4 = (Variation) obj;
            if (variation4 == null) {
                variation4 = (Variation) CollectionsKt.firstOrNull(arrayListP5);
            }
            this.V1 = variation4;
        }
        return this.V1;
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        InstamartProduct item;
        InstamartProduct item2;
        iVar.getClass();
        boolean z = iVar instanceof in.swiggy.android.imCart.operations.d;
        ObservableInt observableInt = this.K2;
        if (z) {
            observableInt.f(0);
            Variation variationM5 = m5();
            if (variationM5 != null) {
                T5(variationM5);
                V5(variationM5);
            }
        } else if (iVar instanceof in.swiggy.android.imCart.operations.e) {
            in.swiggy.android.imCart.operations.e eVar = (in.swiggy.android.imCart.operations.e) iVar;
            String str = eVar.f52417a;
            IMProductWithAnalytics iMProductWithAnalytics = this.e1;
            if (Intrinsics.e(str, (iMProductWithAnalytics == null || (item2 = iMProductWithAnalytics.getItem()) == null) ? null : item2.getProductId())) {
                observableInt.f(observableInt.b - eVar.f52419d);
                Variation variationM6 = m5();
                if (variationM6 != null) {
                    T5(variationM6);
                    V5(variationM6);
                }
            }
        } else if (iVar instanceof in.swiggy.android.imCart.operations.f) {
            in.swiggy.android.imCart.operations.f fVar = (in.swiggy.android.imCart.operations.f) iVar;
            String str2 = fVar.f52421a;
            IMProductWithAnalytics iMProductWithAnalytics2 = this.e1;
            if (Intrinsics.e(str2, (iMProductWithAnalytics2 == null || (item = iMProductWithAnalytics2.getItem()) == null) ? null : item.getProductId())) {
                if (fVar.f52425f) {
                    observableInt.f(l4().A3(str2, ItemType.SPIN_COLLECTION_ITEM));
                    return;
                }
                observableInt.f(l4().A3(str2, ItemType.SPIN_COLLECTION_ITEM));
                Variation variation = fVar.b.f52274c;
                Variation variation2 = this.V1;
                if (!Intrinsics.e(variation2 != null ? variation2.getItemId() : null, variation.getItemId())) {
                    this.V1 = variation;
                    Object obj = E4().get();
                    obj.getClass();
                    ((in.swiggy.android.widget.instamart.item.kit.helpers.d) obj).g(variation, null);
                    S5(variation);
                }
                Variation variationM7 = m5();
                if (variationM7 != null) {
                    T5(variationM7);
                    V5(variationM7);
                }
            }
        }
        for (in.swiggy.android.mvvm.base.a aVar : this.R2) {
            if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
            }
        }
        for (in.swiggy.android.mvvm.base.a aVar2 : this.U2) {
            if (aVar2 instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar2).n1(iVar);
            }
        }
        for (in.swiggy.android.mvvm.base.a aVar3 : this.V2) {
            if (aVar3 instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar3).n1(iVar);
            }
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new QuickOverlayViewModel$cartUpdated$4(this, iVar, null), 3);
    }

    public final ObservableBoolean n4() {
        return this.b3;
    }

    public final ObservableBoolean n5() {
        return this.g3;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final com.google.android.gms.dynamic.d o3() {
        return this.Z3;
    }

    public final ObservableField o4() {
        return this.y2;
    }

    public final ObservableBoolean o5() {
        return this.s2;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        ((in.swiggy.android.widget.instamart.item.kit.helpers.d) E4().get()).f();
        dagger.a aVar = this.Y;
        if (aVar == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        Object obj = aVar.get();
        io.reactivex.disposables.a aVar2 = obj instanceof io.reactivex.disposables.a ? (io.reactivex.disposables.a) obj : null;
        if (aVar2 != null) {
            aVar2.dispose();
        }
        ((in.swiggy.android.viewmodelfactoryutils.error.j) this.z3.getF87262a()).a();
        try {
            kotlin.k kVar = Result.b;
            releasePlayer();
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
        super.onCleared();
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public final void onPlayerAvailable(com.google.android.exoplayer2.r rVar) {
        q0 q0Var = this.T1;
        if (q0Var != null) {
            q0Var.onPlayerAvailable(rVar);
        }
        if (this.T1 == null) {
            releasePlayer();
        }
    }

    public final ObservableBoolean p4() {
        return this.z2;
    }

    public final ObservableField p5() {
        return this.t2;
    }

    public final in.swiggy.android.mxn.grid.viewmodels.a0 q4(int i2) {
        return new in.swiggy.android.mxn.grid.viewmodels.a0(new GridScrollDotIndicator(this.C3.b ? "#F15700" : "#FF0050FF", this.f51505g.b(in.swiggy.android.commonsui.ui.f.pdp_dots_inactive_color), 8.0f, 8.0f, 6.0f, this.P2.b ? 3 : 5, 8.0f, false, null, null, 768, null), this.f51504f, i2, true, true);
    }

    public final ObservableBoolean q5() {
        return this.r2;
    }

    public final IFeatureFlags r4() {
        IFeatureFlags iFeatureFlags = this.u;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final String r5(StoreType storeType) {
        String str;
        String str2;
        in.swiggy.android.imCart.e0 cart = F4().getCart();
        if (!(cart instanceof c0)) {
            return "";
        }
        if (storeType == StoreType.PRIMARY) {
            in.swiggy.android.instamart_base.store.l lVar = (in.swiggy.android.instamart_base.store.l) CollectionsKt.firstOrNull(((c0) cart).f52017a.f52260a);
            return (lVar == null || (str2 = lVar.f54244a) == null) ? "" : str2;
        }
        in.swiggy.android.instamart_base.store.l lVar2 = (in.swiggy.android.instamart_base.store.l) CollectionsKt.W(1, ((c0) cart).f52017a.f52260a);
        return (lVar2 == null || (str = lVar2.f54244a) == null) ? "" : str;
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public final void releasePlayer() {
        q0 q0Var = this.T1;
        if (q0Var != null) {
            q0Var.releasePlayer();
        }
        V1();
    }

    public final ObservableField s4() {
        return this.F2;
    }

    public final in.swiggy.android.instamart.repository.k s5() {
        in.swiggy.android.instamart.repository.k kVar = this.L;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("storeIdRepository");
        throw null;
    }

    public final ObservableField t4() {
        return this.G2;
    }

    public final ObservableField t5() {
        return this.w2;
    }

    public final ObservableField u4() {
        return this.H2;
    }

    public final in.swiggy.android.listingkit.f u5() {
        return (in.swiggy.android.listingkit.f) this.G3.getF87262a();
    }

    public final in.swiggy.android.dls.imageloading.e v4() {
        MenuItemV2Entity asMenuItemV2Entity;
        ListingMenuItem data;
        MenuItem menuItem;
        String str;
        ProductCardWidgetDataModel productCardWidgetDataModel = this.p1;
        if (productCardWidgetDataModel == null || (asMenuItemV2Entity = productCardWidgetDataModel.getAsMenuItemV2Entity()) == null || (data = asMenuItemV2Entity.getData()) == null || (menuItem = data.getMenuItem()) == null || (str = menuItem.mImagePath) == null) {
            return null;
        }
        return new in.swiggy.android.dls.imageloading.e(str, (in.swiggy.android.dls.imageloading.h) this.J3.getF87262a(), (in.swiggy.android.dls.imageloading.g) this.L3.getF87262a());
    }

    public final ObservableArrayList v5() {
        return this.R2;
    }

    public final d0 w4() {
        MenuItemV2Entity asMenuItemV2Entity;
        ListingMenuItem data;
        MenuItem menuItem;
        String str;
        ProductCardWidgetDataModel productCardWidgetDataModel = this.p1;
        if (productCardWidgetDataModel == null || (asMenuItemV2Entity = productCardWidgetDataModel.getAsMenuItemV2Entity()) == null || (data = asMenuItemV2Entity.getData()) == null || (menuItem = data.getMenuItem()) == null || (str = menuItem.mImagePath) == null) {
            return null;
        }
        return new d0(str, Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), null, 4);
    }

    public final void w5(IMProductWithAnalytics iMProductWithAnalytics) {
        VariantSla sla;
        Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics.getItem().getVariations());
        y0 y0VarT = null;
        if (variation != null && (sla = variation.getSla()) != null && !StringsKt.T(sla.getValue()) && !StringsKt.T(sla.getUnit())) {
            String strM = defpackage.w.m(sla.getValue(), " ", sla.getUnit());
            String backgroundColor = sla.getBackgroundColor();
            String textColor = sla.getTextColor();
            String icon = sla.getIcon();
            if (icon == null) {
                icon = "";
            }
            in.swiggy.android.instamart_base.store.i iVar = new in.swiggy.android.instamart_base.store.i(strM, backgroundColor, textColor, true, icon);
            String value = r4().getValue("sold_out_text");
            if (value == null) {
                value = "Sold Out!";
            }
            String str = value;
            String value2 = r4().getValue("unavailable_sla_text");
            if (value2 == null) {
                value2 = "Currently unavailable";
            }
            y0VarT = in.swiggy.android.widgetlist.menufooter.di.a.T(iVar, true, str, value2, this.f51502d, this.f51503e, BusinessLine.Instamart);
        }
        InstamartProduct item = iMProductWithAnalytics.getItem();
        boolean z = item.getInStock() && item.isAvailable();
        ObservableBoolean observableBoolean = this.r2;
        if (y0VarT != null) {
            String str2 = y0VarT.f84200a;
            in.swiggy.android.dls.imageloading.e eVar = y0VarT.f84202d;
            if (z) {
                observableBoolean.f(true);
                this.s2.f(!StringsKt.T(eVar.f45173a));
                boolean zT = StringsKt.T(eVar.f45173a);
                ObservableField observableField = this.t2;
                if (zT) {
                    observableField.f(str2);
                    return;
                }
                Locale locale = Locale.ROOT;
                locale.getClass();
                String upperCase = str2.toUpperCase(locale);
                upperCase.getClass();
                observableField.f(upperCase);
                return;
            }
        }
        observableBoolean.f(false);
    }

    public final in.swiggy.android.giftingCart.d x4() {
        in.swiggy.android.giftingCart.d dVar = this.A;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l(DiscoveryScreenLinkProcessor.QUERY_PARAM_OPEN_GIFTING_CART);
        throw null;
    }

    public final void x5(Bundle bundle) {
        Object obj;
        ProductCardWidgetDataModel productCardWidgetDataModelG5;
        String string;
        String string2;
        String string3;
        if (bundle != null) {
            try {
                obj = bundle.get("parentWidgetData");
            } catch (Throwable th) {
                w.k(th);
                return;
            }
        } else {
            obj = null;
        }
        HashMap map = obj instanceof HashMap ? (HashMap) obj : null;
        this.C0 = map;
        this.C0 = X3(map);
        Object obj2 = bundle != null ? bundle.get("parentData") : null;
        this.c1 = obj2 instanceof ArrayList ? (ArrayList) obj2 : null;
        Object obj3 = bundle != null ? bundle.get("KEY_ITEM") : null;
        IMProductWithAnalytics iMProductWithAnalytics = obj3 instanceof IMProductWithAnalytics ? (IMProductWithAnalytics) obj3 : null;
        this.e1 = iMProductWithAnalytics;
        this.g1 = iMProductWithAnalytics != null ? iMProductWithAnalytics.getVariantsWishlistMap() : null;
        if (bundle == null || (string3 = bundle.getString("KEY_GIFTING_ITEM")) == null) {
            productCardWidgetDataModelG5 = null;
        } else {
            try {
                productCardWidgetDataModelG5 = G5(string3);
            } catch (Exception e2) {
                W3();
                String str = CommonAppApplication.c0;
                String str2 = CommonAppApplication.c0;
                w.l("CommonAppApplication", e2);
                productCardWidgetDataModelG5 = null;
            }
        }
        this.p1 = productCardWidgetDataModelG5;
        this.x1 = bundle != null ? bundle.getString("product_id") : null;
        this.y1 = bundle != null ? bundle.getString("spinId") : null;
        if (bundle != null) {
            bundle.getString("parentProductId");
        }
        String string4 = bundle != null ? bundle.getString("orignal_deeplink") : null;
        if (string4 != null && string4.length() != 0) {
            this.W3 = string4;
        }
        if (bundle == null || (string = bundle.getString("KEY_LAUNCH_TYPE")) == null) {
            string = "FULL_SCREEN";
        }
        this.A1 = PDPLaunchType.valueOf(string);
        if (bundle == null || (string2 = bundle.getString("KEY_PDP_TYPE")) == null) {
            string2 = "INVALID";
        }
        PDPType pDPTypeValueOf = PDPType.valueOf(string2);
        this.C1 = pDPTypeValueOf;
        this.C3.f(pDPTypeValueOf == PDPType.GIFTING);
    }

    public final ProductCardWidgetDataModel y4() {
        return this.p1;
    }

    public final void y5() {
        String spinId;
        int i2 = t.b[this.A1.ordinal()];
        if (i2 == 1) {
            D5(this, 3);
        } else if (i2 == 2 || i2 == 3) {
            R5();
            D5(this, 3);
            N5(this.A1);
            C5();
        } else {
            if (i2 != 4) {
                androidx.work.impl.model.p.j();
                return;
            }
            W3();
        }
        ObservableBoolean observableBoolean = this.C3;
        if (observableBoolean.b) {
            boolean z = x4().e() > 0;
            this.a2 = z;
            this.v3.f(z);
            this.K2.f(I4());
            ((in.swiggy.android.discovery.gifting.f) z4().get()).e(ViewModelKt.getViewModelScope(this));
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new QuickOverlayViewModel$listenForGiftingCartUpdates$1(this, null), 3);
            X5();
        } else {
            this.u3.f(true);
            in.swiggy.android.widget.instamart.item.kit.helpers.d dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) E4().get();
            dVar.getClass();
            IMProductWithAnalytics iMProductWithAnalytics = this.e1;
            dVar.d(iMProductWithAnalytics != null ? iMProductWithAnalytics.getItem() : null, j(), null);
            Variation variationM5 = m5();
            if (variationM5 != null && (spinId = variationM5.getSpinId()) != null) {
                Map map = this.g1;
                dVar.g(variationM5, map != null ? (Boolean) map.get(spinId) : null);
            }
            ((h1) G4().get()).f(ViewModelKt.getViewModelScope(this));
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new QuickOverlayViewModel$listenCartUpdates$1(this, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new QuickOverlayViewModel$listenCartUpdates$2(this, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new QuickOverlayViewModel$listenForMaxSaverUnlockUpdate$1(this, null), 3);
            dagger.a aVar = this.Y;
            if (aVar == null) {
                Intrinsics.l("disposableContainer");
                throw null;
            }
            io.reactivex.internal.disposables.a aVar2 = (io.reactivex.internal.disposables.a) aVar.get();
            in.swiggy.android.repositories.interfaces.a aVar3 = this.K;
            if (aVar3 == null) {
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            }
            m0 m0VarP = ((in.swiggy.android.repositories.saveablecontexts.f) aVar3).O.i(io.reactivex.schedulers.f.f86927c).p(io.reactivex.android.schedulers.b.a());
            final k kVar = new k(this, 1);
            aVar2.b(m0VarP.k(new io.reactivex.functions.b() { // from class: in.swiggy.android.fragments.quickoverlay.q
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    kVar.invoke(obj);
                }
            }));
        }
        if (observableBoolean.b) {
            return;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new QuickOverlayViewModel$observeCrossSell$1(this, null), 3);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new QuickOverlayViewModel$observeCrossSell$2(this, null), 3);
    }

    public final dagger.a z4() {
        dagger.a aVar = this.Q;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("giftingWrapperUseCase");
        throw null;
    }

    public final ObservableBoolean z5() {
        return this.r3;
    }
}
