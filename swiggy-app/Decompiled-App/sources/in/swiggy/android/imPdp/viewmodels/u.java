package in.swiggy.android.imPdp.viewmodels;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.swiggy.assure.v1.x0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.VideoPlayerUtil;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.BadgeType;
import in.swiggy.android.instamart_base.product.CalloutInfo;
import in.swiggy.android.instamart_base.product.CalloutMedia;
import in.swiggy.android.instamart_base.product.CalloutType;
import in.swiggy.android.instamart_base.product.CustomizationItemType;
import in.swiggy.android.instamart_base.product.DefaultTag;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.HealthTag;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.InstamartProductRating;
import in.swiggy.android.instamart_base.product.ItemCustomization;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.MediaItem;
import in.swiggy.android.instamart_base.product.OBDCalloutInfo;
import in.swiggy.android.instamart_base.product.OfferHighlights;
import in.swiggy.android.instamart_base.product.OfferPanel;
import in.swiggy.android.instamart_base.product.PrebookInfo;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.RxTag;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.SlotInfo;
import in.swiggy.android.instamart_base.product.SwitchCallout;
import in.swiggy.android.instamart_base.product.SwitchStyleAttributes;
import in.swiggy.android.instamart_base.product.VariantSla;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.product.ViewStyling;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.searchresults.ListingDecoratorEngineSource;
import in.swiggy.android.tejas.commons.feature.DisplayStyle;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.dls.im.componentkit.items.o0;
import in.swiggy.dls.im.componentkit.items.p0;
import in.swiggy.dls.im.componentkit.items.q0;
import in.swiggy.dls.im.componentkit.items.y0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class u extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.imCart.listeners.b, in.swiggy.android.widget.instamart.item.kit.g {
    public final Lazy A;
    public Set A0;
    public dagger.a A1;
    public final ObservableField A2;
    public final ObservableArrayList A3;
    public final Lazy A4;
    public final Lazy B;
    public final ObservableField B2;
    public final ObservableBoolean B3;
    public final Lazy B4;
    public in.swiggy.android.apputils.usecase.a C;
    public Set C0;
    public u1 C1;
    public final ObservableField C2;
    public final ObservableField C3;
    public final Lazy C4;
    public SharedPreferences D;
    public final ObservableBoolean D2;
    public final ObservableBoolean D3;
    public final ObservableField D4;
    public in.swiggy.android.analytics.interfaces.a E;
    public final ObservableBoolean E2;
    public boolean E3;
    public final com.google.android.material.internal.l E4;
    public dagger.a F;
    public final ObservableField F2;
    public final Lazy F3;
    public final in.swiggy.android.dochatbot.databinding.b F4;
    public in.swiggy.android.imCart.y G;
    public final ObservableField G2;
    public final ObservableBoolean G3;
    public final Lazy G4;
    public in.swiggy.android.imCart.u H;
    public final ObservableField H2;
    public final ObservableBoolean H3;
    public final Lazy H4;
    public in.swiggy.android.commonsui.exoplayerpool.c I;
    public final ObservableBoolean I2;
    public float I3;
    public final in.swiggy.android.mxn.grid.helpers.f I4;
    public dagger.a J;
    public final ObservableField J2;
    public final ObservableFloat J3;
    public final in.swiggy.android.mxn.grid.helpers.f J4;
    public dagger.a K;
    public final ObservableField K2;
    public final ObservableInt K3;
    public String K4;
    public dagger.a L;
    public final ObservableField L2;
    public final ObservableBoolean L3;
    public final f0 L4;
    public in.swiggy.android.instamart.repository.f M;
    public final ObservableField M2;
    public boolean M3;
    public final Lazy M4;
    public in.swiggy.android.analytics.impl.a N;
    public final ObservableField N2;
    public boolean N3;
    public boolean N4;
    public in.swiggy.android.repositories.interfaces.a O;
    public final ObservableBoolean O2;
    public in.swiggy.android.tejas.feature.listing.l O3;
    public g0 O4;
    public in.swiggy.android.instamart.repository.k P;
    public final ObservableInt P2;
    public String P3;
    public boolean P4;
    public in.swiggy.android.instamart.repository.a Q;
    public final ObservableBoolean Q2;
    public in.swiggy.android.tejas.commons.instamart.grid.models.a Q3;
    public in.swiggy.android.tejas.im.feature.k Q4;
    public in.swiggy.koordinates.compass.core.b R;
    public final ObservableField R2;
    public final ObservableInt R3;
    public String R4;
    public in.swiggy.android.viewmodelfactoryutils.l S;
    public final ObservableBoolean S2;
    public final ObservableField S3;
    public String S4;
    public dagger.a T;
    public final Lazy T1;
    public final ObservableField T2;
    public final ObservableField T3;
    public final n T4;
    public dagger.a U;
    public final Lazy U1;
    public final ObservableBoolean U2;
    public final ObservableField U3;
    public final Lazy U4;
    public dagger.b V;
    public Boolean V1;
    public final ObservableField V2;
    public final ObservableField V3;
    public boolean V4;
    public in.swiggy.android.imPdp.clicknavigation.b W;
    public final Lazy W1;
    public final ObservableBoolean W2;
    public final ObservableBoolean W3;
    public final com.google.android.material.snackbar.e W4;
    public in.swiggy.android.instamart_overlay_kit.data.a X;
    public HashMap X1;
    public final Lazy X2;
    public final ObservableBoolean X3;
    public final ObservableBoolean X4;
    public dagger.a Y;
    public ArrayList Y1;
    public final ArrayList Y2;
    public final ObservableInt Y3;
    public Set Z;
    public IMProductWithAnalytics Z1;
    public final ObservableBoolean Z2;
    public int Z3;
    public String a2;
    public final Lazy a3;
    public final ObservableInt a4;
    public Map b2;
    public final ObservableArrayList b3;
    public int b4;
    public Set c0;
    public Set c1;
    public String c2;
    public final ObservableBoolean c3;
    public int c4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f52935d;
    public AnalyticsData d2;
    public final ObservableField d3;
    public final Lazy d4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f52936e;
    public Set e1;
    public String e2;
    public final ObservableInt e3;
    public final ObservableBoolean e4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f52937f;
    public q0 f2;
    public final ObservableField f3;
    public final ObservableBoolean f4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f52938g;
    public dagger.a g1;
    public boolean g2;
    public final ObservableBoolean g3;
    public final ObservableBoolean g4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f52939h;
    public Variation h2;
    public final ObservableBoolean h3;
    public d h4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f52940i;
    public final boolean i2;
    public final ObservableBoolean i3;
    public in.swiggy.android.dls.span.d i4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f52941j;
    public u1 j2;
    public final ObservableBoolean j3;
    public String j4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonsui.lifecycle.a f52942k;
    public boolean k2;
    public final ObservableField k3;
    public boolean k4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f52943l;
    public boolean l2;
    public final ObservableInt l3;
    public final ObservableField l4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.perfkit.mediapolicy.e f52944m;
    public boolean m2;
    public final boolean m3;
    public final ObservableField m4;
    public final ObservableField n;
    public final ObservableBoolean n2;
    public final ObservableField n3;
    public final ObservableField n4;
    public in.swiggy.android.tejas.commons.feature.c o;
    public final ObservableField o2;
    public final ObservableBoolean o3;
    public final ObservableField o4;
    public final Lazy p;
    public Set p0;
    public dagger.a p1;
    public final ObservableBoolean p2;
    public final ObservableBoolean p3;
    public boolean p4;
    public final Lazy q;
    public final ObservableBoolean q2;
    public final ObservableBoolean q3;
    public final Lazy q4;
    public final Lazy r;
    public final ObservableBoolean r2;
    public final ObservableField r3;
    public final Lazy r4;
    public final LinkedHashMap s;
    public final ObservableBoolean s2;
    public final in.swiggy.android.composer.feature.settings.ui.e s3;
    public final Lazy s4;
    public SharedPreferences t;
    public final ObservableBoolean t2;
    public final Lazy t3;
    public final Lazy t4;
    public in.swiggy.android.widget.instamart.item.kit.analytics.b u;
    public final ObservableBoolean u2;
    public final ObservableArrayList u3;
    public final Lazy u4;
    public in.swiggy.android.services.f v;
    public final ObservableBoolean v2;
    public final Lazy v3;
    public final Lazy v4;
    public in.swiggy.android.listingkit.interfaces.k w;
    public final ObservableBoolean w2;
    public final ObservableField w3;
    public final Lazy w4;
    public in.swiggy.android.imCart.shipment.a x;
    public dagger.a x1;
    public final ObservableBoolean x2;
    public final ObservableField x3;
    public final Lazy x4;
    public in.swiggy.android.instamart.provider.a y;
    public dagger.a y1;
    public final ObservableBoolean y2;
    public final ObservableField y3;
    public final Lazy y4;
    public IFeatureFlags z;
    public final ObservableField z2;
    public final ObservableBoolean z3;
    public final Lazy z4;

    public u(in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commons.utils.contextservice.c cVar, boolean z, ObservableInt observableInt, int i2, in.swiggy.android.commonsui.lifecycle.a aVar, boolean z2) {
        observableInt.getClass();
        this.f52935d = kVar;
        this.f52936e = jVar;
        this.f52937f = iVar;
        this.f52938g = cVar;
        this.f52939h = z;
        this.f52940i = observableInt;
        this.f52941j = i2;
        this.f52942k = aVar;
        this.f52943l = z2;
        this.n = new ObservableField();
        this.p = LazyKt.lazy(new in.swiggy.android.imOverlay.multivariant.viewmodel.j(12));
        this.q = LazyKt.lazy(new m(this, 13));
        this.r = LazyKt.lazy(new m(this, 22));
        this.s = new LinkedHashMap();
        this.A = LazyKt.lazy(new m(this, 24));
        this.B = LazyKt.lazy(new m(this, 25));
        this.T1 = LazyKt.lazy(new m(this, 26));
        this.U1 = LazyKt.lazy(new in.swiggy.android.imOverlay.multivariant.viewmodel.j(14));
        this.W1 = LazyKt.lazy(new m(this, 27));
        this.g2 = true;
        this.i2 = true;
        int i3 = 0;
        this.n2 = new ObservableBoolean(false);
        this.o2 = new ObservableField(new Pair(null, -1));
        this.p2 = new ObservableBoolean(false);
        this.q2 = new ObservableBoolean(false);
        this.r2 = new ObservableBoolean(false);
        this.s2 = new ObservableBoolean(false);
        this.t2 = new ObservableBoolean(false);
        this.u2 = new ObservableBoolean(false);
        this.v2 = new ObservableBoolean(false);
        this.w2 = new ObservableBoolean(false);
        this.x2 = new ObservableBoolean(false);
        this.y2 = new ObservableBoolean(false);
        this.z2 = new ObservableField("");
        this.A2 = new ObservableField("");
        this.B2 = new ObservableField(new n0(false, 0, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_2dp), "", null, null, ""));
        this.C2 = new ObservableField("");
        this.D2 = new ObservableBoolean(false);
        this.E2 = new ObservableBoolean(false);
        this.F2 = new ObservableField();
        this.G2 = new ObservableField("");
        this.H2 = new ObservableField("");
        this.I2 = new ObservableBoolean(false);
        this.J2 = new ObservableField("");
        this.K2 = new ObservableField("");
        this.L2 = new ObservableField();
        Boolean bool = Boolean.FALSE;
        this.M2 = new ObservableField(bool);
        this.N2 = new ObservableField("");
        this.O2 = new ObservableBoolean(false);
        this.P2 = new ObservableInt(0);
        this.Q2 = new ObservableBoolean(false);
        this.R2 = new ObservableField();
        this.S2 = new ObservableBoolean(true);
        this.T2 = new ObservableField(kVar.getString(in.swiggy.dls.im.componentkit.g.im_ck_sold_out));
        this.U2 = new ObservableBoolean(true);
        this.V2 = new ObservableField(0);
        this.W2 = new ObservableBoolean(true);
        this.X2 = LazyKt.lazy(new m(this, 28));
        this.Y2 = new ArrayList();
        this.Z2 = new ObservableBoolean(true);
        int i4 = 29;
        this.a3 = LazyKt.lazy(new m(this, i4));
        this.b3 = new ObservableArrayList();
        this.c3 = new ObservableBoolean(false);
        this.d3 = new ObservableField(new in.swiggy.dls.im.componentkit.items.a0(0, 0, "", false, true, false, null, null, null, 2016));
        this.e3 = new ObservableInt(8);
        this.f3 = new ObservableField(p0.f83954a);
        this.g3 = new ObservableBoolean(false);
        this.h3 = new ObservableBoolean(false);
        this.i3 = new ObservableBoolean(true);
        this.j3 = new ObservableBoolean(false);
        this.k3 = new ObservableField(new in.swiggy.dls.im.componentkit.items.productRating.b(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, in.swiggy.android.dlsutils.e.c(null, "color_positive"), in.swiggy.android.dlsutils.e.c(null, "text_color_high_emphasis"), in.swiggy.android.dlsutils.e.c(null, "text_color_high_emphasis"), new in.swiggy.dls.im.componentkit.items.productRating.a(EmptyList.f87280a, GradientDrawable.Orientation.LEFT_RIGHT), Integer.valueOf(in.swiggy.dls.im.componentkit.c.im_ck_stars), TextStyleV2.OVERLINE_NEUTRAL_BOLD, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, null, null, 15362));
        this.l3 = new ObservableInt(8);
        this.m3 = z2;
        this.n3 = new ObservableField();
        this.o3 = new ObservableBoolean(false);
        this.p3 = new ObservableBoolean(false);
        this.q3 = new ObservableBoolean(false);
        this.r3 = new ObservableField();
        this.s3 = new in.swiggy.android.composer.feature.settings.ui.e();
        this.t3 = LazyKt.lazy(new m(this, 3));
        this.u3 = new ObservableArrayList();
        this.v3 = LazyKt.lazy(new m(this, 4));
        this.w3 = new ObservableField();
        this.x3 = new ObservableField();
        this.y3 = new ObservableField();
        this.z3 = new ObservableBoolean(true);
        this.A3 = new ObservableArrayList();
        this.B3 = new ObservableBoolean(true);
        this.C3 = new ObservableField();
        this.D3 = new ObservableBoolean(false);
        int i5 = 5;
        this.F3 = LazyKt.lazy(new m(this, i5));
        this.G3 = new ObservableBoolean(false);
        this.H3 = new ObservableBoolean(false);
        this.I3 = 0.9f;
        this.J3 = new ObservableFloat(0.9f);
        this.K3 = new ObservableInt();
        this.L3 = new ObservableBoolean(false);
        this.M3 = z2;
        this.N3 = true;
        this.R3 = new ObservableInt(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_11dp));
        this.S3 = new ObservableField("");
        this.T3 = new ObservableField(bool);
        this.U3 = new ObservableField(TextColor.TEXT_COLOR_LOW_EMPHASIS);
        this.V3 = new ObservableField(Float.valueOf(1.0f));
        this.W3 = new ObservableBoolean(false);
        this.X3 = new ObservableBoolean(false);
        this.Y3 = new ObservableInt(0);
        this.a4 = new ObservableInt(0);
        this.d4 = LazyKt.lazy(new m(this, 6));
        this.e4 = new ObservableBoolean(false);
        this.f4 = new ObservableBoolean(false);
        this.g4 = new ObservableBoolean(false);
        this.l4 = new ObservableField();
        this.m4 = new ObservableField();
        this.n4 = new ObservableField();
        this.o4 = new ObservableField();
        this.q4 = LazyKt.lazy(new m(this, 7));
        this.r4 = LazyKt.lazy(new m(this, 8));
        this.s4 = LazyKt.lazy(new m(this, 9));
        this.t4 = LazyKt.lazy(new m(this, 10));
        this.u4 = LazyKt.lazy(new m(this, 11));
        this.v4 = LazyKt.lazy(new m(this, 12));
        this.w4 = LazyKt.lazy(new m(this, 14));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.x4 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new m(this, 15));
        this.y4 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new m(this, 16));
        this.z4 = LazyKt.lazy(new m(this, 17));
        this.A4 = LazyKt.lazy(new m(this, 18));
        this.B4 = LazyKt.lazy(new m(this, 19));
        this.C4 = LazyKt.lazy(new m(this, 20));
        this.D4 = new ObservableField();
        this.E4 = new com.google.android.material.internal.l(this, i4);
        this.F4 = new in.swiggy.android.dochatbot.databinding.b(this, i5);
        this.G4 = LazyKt.lazy(new m(this, 21));
        this.H4 = LazyKt.lazy(new in.swiggy.android.imOverlay.multivariant.viewmodel.j(13));
        this.I4 = new in.swiggy.android.mxn.grid.helpers.f(u4(), null, null, null, 30);
        this.J4 = new in.swiggy.android.mxn.grid.helpers.f(n4(), null, null, null, 30);
        kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        new MutableLiveData();
        f0 f0Var = new f0();
        f0Var.f52861a = z;
        this.L4 = f0Var;
        this.M4 = LazyKt.lazy(new m(this, i3));
        this.N4 = true;
        this.T4 = new n(this, i3);
        this.U4 = LazyKt.lazy(new m(this, 23));
        this.W4 = new com.google.android.material.snackbar.e(this, 22);
        this.X4 = new ObservableBoolean(true);
    }

    public static void F4(u uVar, int i2) {
        boolean z = (i2 & 1) == 0;
        boolean z2 = (i2 & 4) == 0;
        if (z2 || !uVar.P4) {
            uVar.N4 = true;
            if (z) {
                uVar.r4().a();
                in.swiggy.android.instamart.repository.a aVar = uVar.Q;
                if (aVar == null) {
                    Intrinsics.l("discountInfoRepository");
                    throw null;
                }
                aVar.f54063a = null;
                uVar.s.clear();
            }
            uVar.c3.f(false);
            in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM4 = uVar.m4();
            if (aVarM4 != null) {
                aVarM4.b();
            }
            in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM5 = uVar.m4();
            if (aVarM5 != null) {
                aVarM5.f54833h.f(true);
            }
            u1 u1Var = uVar.j2;
            if (u1Var != null) {
                u1Var.e(null);
            }
            uVar.j2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(uVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new IMPdpItemViewModel$makeAPICall$$inlined$ioScope$1(null, uVar, z, z2), 2);
        }
    }

    public static void G4(u uVar, in.swiggy.android.tejas.im.feature.k kVar) {
        kVar.getClass();
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) uVar.s.get(V3(kVar));
        u1 u1Var = uVar.j2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        uVar.Q4 = kVar;
        uVar.j2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(uVar), null, null, new IMPdpItemViewModel$makeAPICall$2(uVar, fVar, kVar, null), 3);
    }

    public static final HashMap R3(u uVar) {
        Variation variationP4;
        if (uVar.Z1 == null || !((Boolean) uVar.W1.getF87262a()).booleanValue() || (variationP4 = uVar.p4()) == null) {
            return null;
        }
        HashMap map = new HashMap();
        String superCategory = variationP4.getSuperCategory();
        if (superCategory != null && superCategory.length() != 0) {
            String superCategory2 = variationP4.getSuperCategory();
            if (superCategory2 == null) {
                superCategory2 = "";
            }
            map.put("product.l1_category_id", superCategory2);
        }
        if (variationP4.getCategory().length() != 0) {
            String category = variationP4.getCategory();
            if (category == null) {
                category = "";
            }
            map.put("product.l2_category_id", category);
        }
        if (variationP4.getSubCategoryType().length() != 0) {
            String subCategoryType = variationP4.getSubCategoryType();
            map.put("product.l3_category_id", subCategoryType != null ? subCategoryType : "");
        }
        if (map.isEmpty()) {
            return null;
        }
        return map;
    }

    public static final AnalyticsData S3(u uVar) {
        AnalyticsData analyticsData;
        InstamartProduct item;
        IMProductWithAnalytics iMProductWithAnalytics;
        InstamartProduct item2;
        AnalyticsData analyticsData2;
        Map<String, String> extraData;
        HashMap map = uVar.X1;
        LinkedHashMap linkedHashMap = map != null ? new LinkedHashMap(map) : new LinkedHashMap();
        ArrayList arrayList = uVar.Y1;
        if (arrayList != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        }
        IMProductWithAnalytics iMProductWithAnalytics2 = uVar.Z1;
        if (iMProductWithAnalytics2 != null && (analyticsData2 = iMProductWithAnalytics2.getAnalyticsData()) != null && (extraData = analyticsData2.getExtraData()) != null) {
            linkedHashMap.putAll(extraData);
        }
        linkedHashMap.put("fullScreen", String.valueOf(uVar.m3));
        IMProductWithAnalytics iMProductWithAnalytics3 = uVar.Z1;
        boolean z = true;
        if (iMProductWithAnalytics3 != null && (item = iMProductWithAnalytics3.getItem()) != null && item.isAvailable() && (iMProductWithAnalytics = uVar.Z1) != null && (item2 = iMProductWithAnalytics.getItem()) != null && item2.getInStock()) {
            z = false;
        }
        linkedHashMap.put("oos-flag", String.valueOf(z));
        IMProductWithAnalytics iMProductWithAnalytics4 = uVar.Z1;
        if (iMProductWithAnalytics4 == null || (analyticsData = iMProductWithAnalytics4.getAnalyticsData()) == null) {
            return null;
        }
        return AnalyticsData.copy$default(analyticsData, null, null, null, null, null, null, null, linkedHashMap, 127, null);
    }

    public static String V3(in.swiggy.android.tejas.im.feature.k kVar) {
        ArrayList arrayList = new ArrayList();
        String productId = kVar.getProductId();
        if (productId == null) {
            productId = "";
        }
        arrayList.add(productId);
        String parentProductId = kVar.getParentProductId();
        if (parentProductId == null) {
            parentProductId = "";
        }
        arrayList.add(parentProductId);
        for (in.swiggy.android.tejas.im.feature.a aVar : CollectionsKt.s0(new t(), kVar.getAttributes())) {
            String name = aVar.getName();
            String value = aVar.getValue();
            if (value == null) {
                value = "";
            }
            com.appsflyer.internal.k.x(name, ":", value, arrayList);
        }
        return String.valueOf(CollectionsKt.b0(arrayList, "||", null, null, null, 62).hashCode());
    }

    public final void A4() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new IMPdpItemViewModel$observeCrossSell$1(this, null), 3);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new IMPdpItemViewModel$observeCrossSell$2(this, null), 3);
        int i2 = in.swiggy.android.commonsui.ui.g.dimen_16dp;
        in.swiggy.android.mvvm.services.k kVar = this.f52935d;
        float fN = kVar.n(i2) * 2.0f;
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f52938g;
        float fD = (bVar.b.d() - fN) / bVar.b.d();
        this.I3 = fD;
        ObservableInt observableInt = this.K3;
        boolean z = this.f52943l;
        ObservableFloat observableFloat = this.J3;
        if (z) {
            observableFloat.f(1.0f);
            observableInt.f(0);
        } else {
            observableFloat.f(fD);
            observableInt.f(kVar.n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
        }
    }

    public final boolean B4() {
        return ((Boolean) this.r.getF87262a()).booleanValue();
    }

    public final boolean C4() {
        return this.f52940i.b == this.f52941j;
    }

    public final boolean D4() {
        Boolean bool = this.V1;
        if (bool != null) {
            return bool.booleanValue();
        }
        return !in.swiggy.android.feature.home.bookinghud.f.q(e4()).f69592a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0053 A[EDGE_INSN: B:22:0x0053->B:23:0x0054 BREAK  A[LOOP:1: B:17:0x003f->B:89:?]] */
    public final void E4(HealthTag healthTag, List list) {
        ArrayList arrayList;
        c0 c0Var;
        ArrayList arrayList2;
        DefaultTag defaultTag;
        u uVar = this;
        ObservableArrayList observableArrayList = uVar.A3;
        observableArrayList.clear();
        List<DefaultTag> list2 = list == null ? EmptyList.f87280a : list;
        ArrayList<DefaultTag> arrayList3 = new ArrayList();
        for (DefaultTag defaultTag2 : list2) {
            if (defaultTag2 == null) {
                defaultTag = null;
                break;
            }
            List<String> labels = defaultTag2.getLabels();
            if (!(labels instanceof Collection) || !labels.isEmpty()) {
                Iterator<T> it = labels.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((String) it.next()).length() > 0) {
                            defaultTag = defaultTag2;
                            break;
                        }
                    } else {
                        defaultTag = null;
                        break;
                    }
                }
            } else {
                defaultTag = null;
                break;
            }
            if (defaultTag != null) {
                arrayList3.add(defaultTag);
            }
        }
        ObservableBoolean observableBoolean = uVar.B3;
        if ((healthTag == null || healthTag.getLabels().isEmpty()) && arrayList3.isEmpty()) {
            observableBoolean.f(false);
            return;
        }
        observableBoolean.f(true);
        Variation variation = uVar.h2;
        boolean z = variation != null && variation.isSwitchItem();
        Lazy lazy = uVar.F3;
        if (healthTag != null) {
            List<String> labels2 = healthTag.getLabels();
            if (labels2 == null) {
                labels2 = EmptyList.f87280a;
            }
            ArrayList arrayList4 = new ArrayList();
            for (String str : labels2) {
                if (str == null) {
                    arrayList2 = arrayList4;
                    c0Var = null;
                } else {
                    TextColor textColorG = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(healthTag.getTextColor(), "button_background_primary"), TextColor.RATING_EXCELLENT);
                    String strL = in.swiggy.android.commons.utils.contextservice.c.l(uVar.f52938g, ((Number) lazy.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), healthTag.getIcon(), BusinessLine.Instamart, 48);
                    String backgroundColor = healthTag.getBackgroundColor();
                    Variation variationP4 = uVar.p4();
                    arrayList2 = arrayList4;
                    c0Var = new c0(strL, str, backgroundColor, textColorG, z, variationP4 != null ? variationP4.getItemId() : null, uVar.r4().f(StoreType.PRIMARY), uVar.k());
                }
                if (c0Var != null) {
                    arrayList2.add(c0Var);
                }
                arrayList4 = arrayList2;
            }
            arrayList = arrayList4;
        } else {
            arrayList = null;
        }
        ArrayList arrayList5 = new ArrayList();
        for (DefaultTag defaultTag3 : arrayList3) {
            List<String> labels3 = defaultTag3.getLabels();
            ArrayList<String> arrayList6 = new ArrayList();
            for (Object obj : labels3) {
                if (((String) obj).length() > 0) {
                    arrayList6.add(obj);
                }
            }
            ArrayList arrayList7 = new ArrayList(kotlin.collections.b0.q(arrayList6, 10));
            for (String str2 : arrayList6) {
                TextColor textColorG2 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(defaultTag3.getTextColor(), "button_background_primary"), TextColor.RATING_EXCELLENT);
                String strL2 = in.swiggy.android.commons.utils.contextservice.c.l(uVar.f52938g, ((Number) lazy.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), defaultTag3.getIcon(), BusinessLine.Instamart, 48);
                String backgroundColor2 = defaultTag3.getBackgroundColor();
                Variation variationP5 = uVar.p4();
                ArrayList arrayList8 = arrayList7;
                arrayList8.add(new c0(strL2, str2, backgroundColor2, textColorG2, z, variationP5 != null ? variationP5.getItemId() : null, uVar.r4().f(StoreType.PRIMARY), uVar.k()));
                arrayList7 = arrayList8;
                uVar = this;
            }
            kotlin.collections.f0.u(arrayList7, arrayList5);
            uVar = this;
        }
        observableArrayList.addAll(arrayList5);
        if (arrayList != null) {
            observableArrayList.addAll(arrayList);
        }
    }

    public final void H4() {
        k().d(k().s("store-item-view-instamart", "click-egift-customize-pdp", "-", 9999, Y3(), Z3()));
        String strV4 = v4();
        if (strV4 == null) {
            return;
        }
        d dVar = this.h4;
        if (dVar != null) {
            dVar.invoke(strV4);
        } else {
            I().c(null, "OPEN_GIFT_CARD_CUSTOMIZATION", strV4);
        }
    }

    public final in.swiggy.android.listingkit.interfaces.k I() {
        in.swiggy.android.listingkit.interfaces.k kVar = this.w;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0158  */
    /* JADX WARN: Code duplicated, block: B:88:0x015b  */
    public void I4(in.swiggy.android.tejas.feature.listing.l lVar) {
        HashMap map;
        Object next;
        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM4;
        InstamartProduct item;
        List<Variation> variations;
        Map<String, String> metaData;
        String itemId;
        lVar.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap map2 = new HashMap();
        HashMap map3 = this.X1;
        Variation variation = null;
        if (map3 != null) {
            map3.put("fullScreen", String.valueOf(this.m3));
            Variation variationP4 = p4();
            if (variationP4 == null || (itemId = variationP4.getItemId()) == null) {
                itemId = "";
            }
            map3.put("itemId", itemId);
            map = map3;
        } else {
            map = null;
        }
        boolean z = false;
        int i2 = 0;
        for (ListingCardEntity listingCardEntity : CollectionsKt.P(lVar.i(), 1)) {
            int i3 = i2 + 1;
            RequestContextMetadata contextMetadata = listingCardEntity.getContextMetadata();
            ArrayList arrayList3 = Intrinsics.e((contextMetadata == null || (metaData = contextMetadata.getMetaData()) == null) ? null : metaData.get("GROUPED_CARD_KEY"), OrderInfo.JOB_TYPE_INSTAMART) ? arrayList : arrayList2;
            in.swiggy.android.viewmodelfactoryutils.l lVar2 = this.S;
            if (lVar2 == null) {
                Intrinsics.l("viewModelFactory");
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVarC = lVar2.c(i3, listingCardEntity, arrayList3, map2, BusinessLine.Instamart, new q(this, 2), map);
            if (aVarC != null) {
                arrayList3.add(aVarC);
            }
            i2 = i3;
        }
        Pair pair = new Pair(arrayList, arrayList2);
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.d0(arrayList);
        if (aVar != null) {
            in.swiggy.android.instamart_widgets_kit.pdp.b bVar = aVar instanceof in.swiggy.android.instamart_widgets_kit.pdp.b ? (in.swiggy.android.instamart_widgets_kit.pdp.b) aVar : null;
            if (bVar != null) {
                bVar.u(true);
            }
        }
        if (arrayList.isEmpty()) {
            in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM5 = m4();
            if (aVarM5 != null) {
                u4().remove(aVarM5);
            }
            this.j3.f(true);
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof in.swiggy.android.instamart_widgets.pdp.tabular.b));
        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) next;
        if (aVar2 != null) {
            in.swiggy.android.instamart_widgets.pdp.tabular.b bVar2 = (in.swiggy.android.instamart_widgets.pdp.tabular.b) aVar2;
            Variation variation2 = this.h2;
            bVar2.T3(variation2 != null ? variation2.getItemId() : null);
        }
        ArrayList arrayList4 = this.Y2;
        arrayList4.clear();
        arrayList4.addAll(arrayList);
        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM6 = m4();
        if (aVarM6 == null) {
            aVarM6 = null;
        }
        if (aVarM6 != null) {
            aVarM6.a();
        }
        kotlin.collections.f0.A(u4(), new in.swiggy.android.fragments.j(17));
        if (arrayList.isEmpty()) {
            aVarM4 = m4();
            if (aVarM4 == null) {
                aVarM4 = null;
            }
            if (aVarM4 != null) {
                aVarM4.f54830e.f(false);
            }
        } else {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) it2.next();
                    if ((aVar3 instanceof in.swiggy.android.instamart_widgets_kit.pdp.b) && ((in.swiggy.android.instamart_widgets_kit.pdp.b) aVar3).D0()) {
                        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM7 = m4();
                        if (aVarM7 == null) {
                            aVarM7 = null;
                        }
                        if (aVarM7 != null) {
                            aVarM7.f54830e.f(true);
                        }
                        u4().addAll(arrayList);
                    }
                } else {
                    aVarM4 = m4();
                    if (aVarM4 == null) {
                        aVarM4 = null;
                    }
                    if (aVarM4 != null) {
                        aVarM4.f54830e.f(false);
                    }
                }
            }
        }
        List list = (List) pair.b;
        ListingDecoratorEngineSource listingDecoratorEngineSource = ListingDecoratorEngineSource.PDP;
        dagger.a aVar4 = this.y1;
        if (aVar4 == null) {
            Intrinsics.l("commonAppUtil");
            throw null;
        }
        ((in.swiggy.android.discovery.usecases.g) aVar4.get()).getClass();
        in.swiggy.android.searchresults.e.a(list, this.f52935d, listingDecoratorEngineSource, new in.swiggy.android.commonapp.navigator.d(z));
        in.swiggy.android.searchcommons.q qVar = new in.swiggy.android.searchcommons.q(in.swiggy.android.dls.h.spacing_medium, in.swiggy.android.commonsui.ui.f.transparent, 4);
        dagger.b bVar3 = this.V;
        if (bVar3 == null) {
            Intrinsics.l("searchResultGutterViewModelMembersInjector");
            throw null;
        }
        bVar3.injectMembers(qVar);
        ArrayList arrayList5 = list instanceof ArrayList ? (ArrayList) list : null;
        if (arrayList5 != null) {
            arrayList5.add(qVar);
        }
        n4().clear();
        n4().addAll(list);
        IMProductWithAnalytics iMProductWithAnalytics = this.Z1;
        if (iMProductWithAnalytics != null && (item = iMProductWithAnalytics.getItem()) != null && (variations = item.getVariations()) != null) {
            variation = variations.get(0);
        }
        z4(variation);
        T3();
        U3();
    }

    public final in.swiggy.dls.im.componentkit.items.e0 J4(MediaItem mediaItem) {
        return new in.swiggy.dls.im.componentkit.items.e0(mediaItem.getId(), new androidx.compose.foundation.contextmenu.i(24, mediaItem, this), new kotlin.jvm.functions.c() { // from class: in.swiggy.android.imPdp.viewmodels.r
            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                Context context = (Context) obj;
                String str = (String) obj2;
                String str2 = (String) obj3;
                context.getClass();
                str.getClass();
                str2.getClass();
                VideoPlayerUtil videoPlayerUtil = VideoPlayerUtil.INSTANCE;
                SharedPreferences sharedPreferences = this.f52931a.t;
                if (sharedPreferences != null) {
                    return videoPlayerUtil.providesMediaSource(context, sharedPreferences, str, str2);
                }
                Intrinsics.l("sharedPreferences");
                throw null;
            }
        }, mediaItem.getThumbnailId(), this.E4, this.F4, new in.swiggy.android.customisationsheets.sheets.viewmodels.h(28, this, mediaItem), new n(this, 2), true);
    }

    public ObservableArrayList K4() {
        return new ObservableArrayList();
    }

    public ObservableArrayList L4() {
        return new ObservableArrayList();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d  */
    public final void M4() {
        boolean z;
        InstamartProduct item;
        ItemCustomization itemCustomization;
        IMProductWithAnalytics iMProductWithAnalytics = this.Z1;
        if (((iMProductWithAnalytics == null || (item = iMProductWithAnalytics.getItem()) == null || (itemCustomization = item.getItemCustomization()) == null) ? null : itemCustomization.getItemType()) == CustomizationItemType.DIGITAL_GIFT_CARD) {
            int i2 = this.P2.b;
            String strV4 = v4();
            z = (i2 < 1 || strV4 == null || StringsKt.T(strV4)) ? false : true;
        }
        this.Q2.f(z);
        in.swiggy.android.dls.span.d dVar = this.i4;
        if (dVar != null) {
            dVar.invoke(Boolean.valueOf(z));
        }
        N4();
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f  */
    public final void N4() {
        Object next;
        in.swiggy.android.imCart.data.l lVar;
        in.swiggy.android.imCart.data.l lVar2;
        Variation variationP4 = p4();
        in.swiggy.android.imCart.e0 cart = h4().getCart();
        if (variationP4 != null) {
            in.swiggy.android.imCart.c0 c0Var = cart instanceof in.swiggy.android.imCart.c0 ? (in.swiggy.android.imCart.c0) cart : null;
            if (c0Var == null) {
                lVar = null;
            } else {
                Iterator it = c0Var.f52017a.b.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    lVar2 = (in.swiggy.android.imCart.data.l) next;
                    if (Intrinsics.e(lVar2.f52274c.getItemId(), variationP4.getItemId())) {
                        break;
                    }
                } while (!Intrinsics.e(lVar2.f52274c.getSpinId(), variationP4.getSpinId()));
                lVar = (in.swiggy.android.imCart.data.l) next;
            }
        } else {
            lVar = null;
        }
        List list = lVar != null ? lVar.p : null;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        String str = this.j4;
        int i2 = in.swiggy.android.imPdp.o.gift_card_strip_recipient_self;
        in.swiggy.android.mvvm.services.k kVar = this.f52935d;
        String string = kVar.getString(i2);
        String string2 = kVar.getString(in.swiggy.android.imPdp.o.gift_card_strip_recipient_other);
        list.getClass();
        string.getClass();
        string2.getClass();
        in.swiggy.android.imCart.data.o oVar = (in.swiggy.android.imCart.data.o) CollectionsKt.firstOrNull(list);
        if (oVar != null) {
            String str2 = oVar.f52319e;
            if (kotlin.text.x.q(oVar.f52321g, "SELF", true)) {
                str = string;
            } else if (!StringsKt.T(str2)) {
                str = String.format(string2, Arrays.copyOf(new Object[]{str2}, 1));
            }
        }
        this.l4.f(str);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        dagger.a aVar = this.J;
        if (aVar != null) {
            ((h1) aVar.get()).h();
        } else {
            Intrinsics.l("instamartWrapperUseCase");
            throw null;
        }
    }

    public final void O4() {
        in.swiggy.android.mvvm.base.a aVar;
        Pair pair = (Pair) this.o2.b;
        if (pair == null || (aVar = (in.swiggy.android.mvvm.base.a) pair.f87263a) == null) {
            return;
        }
        aVar.onRelease();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        dagger.a aVar = this.J;
        if (aVar == null) {
            Intrinsics.l("instamartWrapperUseCase");
            throw null;
        }
        ((h1) aVar.get()).i(ViewModelKt.getViewModelScope(this));
        dagger.a aVar2 = this.U;
        if (aVar2 == null) {
            Intrinsics.l("instamartPageUseCase");
            throw null;
        }
        Object obj = aVar2.get();
        obj.getClass();
        ((in.swiggy.android.imCart.utils.b) obj).a("store-item-view-instamart", false, new m(this, 1));
    }

    /* JADX WARN: Code duplicated, block: B:125:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a9  */
    public final LinkedHashMap P4(EventType eventType, String str) {
        String impressionObjectName;
        String str2;
        AnalyticsData analyticsData;
        String context;
        in.swiggy.android.analytics.gtm.c cVarS;
        boolean zBooleanValue;
        AnalyticsData analyticsData2;
        String impressionObjectName2;
        InstamartProduct item;
        InstamartProduct item2;
        IMProductWithAnalytics iMProductWithAnalytics;
        InstamartProduct item3;
        AnalyticsData analyticsData3;
        Map<String, String> extraData;
        AnalyticsData analyticsData4;
        IMProductWithAnalytics iMProductWithAnalytics2 = this.Z1;
        if ((iMProductWithAnalytics2 != null ? iMProductWithAnalytics2.getAnalyticsData() : null) == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IMProductWithAnalytics iMProductWithAnalytics3 = this.Z1;
        String context2 = (iMProductWithAnalytics3 == null || (analyticsData4 = iMProductWithAnalytics3.getAnalyticsData()) == null) ? null : analyticsData4.getContext();
        String str3 = this.c2;
        if (context2 == null) {
            context2 = "";
        }
        String strW = in.swiggy.android.menupage.fragment.g.w(context2);
        if (str3 == null) {
            str3 = "";
        }
        String strW2 = in.swiggy.android.menupage.fragment.g.w(str3);
        boolean z = false;
        boolean z2 = (strW == null || StringsKt.T(strW) || strW2 == null || StringsKt.T(strW2) || !strW.equals(strW2)) ? false : true;
        IMProductWithAnalytics iMProductWithAnalytics4 = this.Z1;
        if (iMProductWithAnalytics4 != null && (analyticsData3 = iMProductWithAnalytics4.getAnalyticsData()) != null && (extraData = analyticsData3.getExtraData()) != null) {
            linkedHashMap.putAll(extraData);
        }
        in.swiggy.android.widget.instamart.item.kit.a.d(linkedHashMap, this.X1, BusinessLine.Instamart, 1, 1, 1, 1, new q(this, 1));
        linkedHashMap.put("fullScreen", String.valueOf(this.m3));
        IMProductWithAnalytics iMProductWithAnalytics5 = this.Z1;
        linkedHashMap.put("oos-flag", String.valueOf(iMProductWithAnalytics5 == null || (item2 = iMProductWithAnalytics5.getItem()) == null || !item2.isAvailable() || (iMProductWithAnalytics = this.Z1) == null || (item3 = iMProductWithAnalytics.getItem()) == null || !item3.getInStock()));
        linkedHashMap.put("flashSale", String.valueOf(Intrinsics.e(this.M2.b, Boolean.TRUE)));
        linkedHashMap.put("bl", "IM");
        IMProductWithAnalytics iMProductWithAnalytics6 = this.Z1;
        if (iMProductWithAnalytics6 != null && (item = iMProductWithAnalytics6.getItem()) != null) {
            com.google.android.play.core.splitinstall.l.h(linkedHashMap, item);
        }
        AnalyticsData analyticsData5 = this.d2;
        boolean z3 = (analyticsData5 == null || (impressionObjectName2 = analyticsData5.getImpressionObjectName()) == null || !StringsKt.K(impressionObjectName2, "-ad", true)) ? false : true;
        int[] iArr = s.f52934d;
        int i2 = iArr[eventType.ordinal()];
        Lazy lazy = this.A;
        String strO = "-";
        if (i2 != 1) {
            if (i2 != 2) {
                strO = (z3 && z2 && eventType != EventType.CLICK_DEC) ? androidx.camera.camera2.internal.l.o(eventType.getObjName(), "-ad") : eventType.getObjName();
            } else {
                IMProductWithAnalytics iMProductWithAnalytics7 = this.Z1;
                if (iMProductWithAnalytics7 == null || (analyticsData2 = iMProductWithAnalytics7.getAnalyticsData()) == null || (impressionObjectName = analyticsData2.getClickObjectName()) == null) {
                }
            }
        } else {
            impressionObjectName = z2 ? strO : strO;
        }
        if (str != null) {
            linkedHashMap.put("storeId", str);
        }
        if (z3 && z2) {
            int i3 = iArr[eventType.ordinal()];
            if (i3 != 1) {
                zBooleanValue = i3 != 3;
            } else {
                zBooleanValue = ((Boolean) lazy.getF87262a()).booleanValue();
            }
            if (zBooleanValue) {
                z = true;
            }
        }
        if (!z) {
            IMProductWithAnalytics iMProductWithAnalytics8 = this.Z1;
            if (iMProductWithAnalytics8 == null || (analyticsData = iMProductWithAnalytics8.getAnalyticsData()) == null) {
                str2 = null;
            } else {
                context = analyticsData.getContext();
            }
            cVarS = k().s("store-item-view-instamart", impressionObjectName, "-", 0, str2, linkedHashMap);
            if (iArr[eventType.ordinal()] == 1) {
                k().a(cVarS);
                return null;
            }
            k().d(cVarS);
            return linkedHashMap;
        }
        context = this.c2;
        str2 = context;
        cVarS = k().s("store-item-view-instamart", impressionObjectName, "-", 0, str2, linkedHashMap);
        if (iArr[eventType.ordinal()] == 1) {
            k().a(cVarS);
            return null;
        }
        k().d(cVarS);
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0160  */
    /* JADX WARN: Code duplicated, block: B:111:0x0196  */
    /* JADX WARN: Code duplicated, block: B:112:0x0198  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:118:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:121:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:96:0x014d A[PHI: r7
  0x014d: PHI (r7v11 java.lang.String) = (r7v7 java.lang.String), (r7v13 java.lang.String) binds: [B:105:0x0162, B:94:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    public final void Q4(int i2) {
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
            in.swiggy.android.instamart.repository.k kVarR4 = r4();
            StoreType storeType = StoreType.PRIMARY;
            String strF = kVarR4.f(storeType);
            if (strF == null) {
                strF = q4(storeType);
            }
            in.swiggy.android.instamart.repository.k kVarR5 = r4();
            StoreType storeType2 = StoreType.SECONDARY;
            String strF2 = kVarR5.f(storeType2);
            if (strF2 == null) {
                strF2 = q4(storeType2);
            }
            IMProductWithAnalytics iMProductWithAnalytics2 = this.Z1;
            boolean z = (iMProductWithAnalytics2 == null || (item2 = iMProductWithAnalytics2.getItem()) == null || !item2.isAvailable()) ? false : true;
            IMProductWithAnalytics iMProductWithAnalytics3 = this.Z1;
            boolean z2 = (iMProductWithAnalytics3 == null || (item = iMProductWithAnalytics3.getItem()) == null || !item.getInStock()) ? false : true;
            if (StringsKt.T(strF)) {
                str2 = RestaurantSla.NOT_SERVICEABLE;
            } else {
                in.swiggy.android.instamart.provider.a aVar = this.y;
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
            Variation variationP4 = p4();
            if (variationP4 == null || (itemId = variationP4.getItemId()) == null) {
                itemId = "";
            }
            Pair pair = new Pair("itemId", itemId);
            Pair pair2 = new Pair("storeId", strF);
            Pair pair3 = new Pair("secondaryStoreId", strF2);
            obj = null;
            try {
                String strG = r4().g(strF);
                if (strG == null) {
                    strG = "";
                }
                Pair pair4 = new Pair("storeIDflag", strG);
                if (StringsKt.T(strF)) {
                    obj3 = "CLOSE";
                } else {
                    in.swiggy.android.instamart.provider.a aVar2 = this.y;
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
                    in.swiggy.android.instamart.provider.a aVar3 = this.y;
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
                Variation variationP5 = p4();
                Pair pair7 = new Pair("slot_availability", String.valueOf((variationP5 == null || (slotInfo = variationP5.getSlotInfo()) == null || !slotInfo.isAvailable()) ? false : true));
                try {
                    Pair pair8 = new Pair("item_availability", String.valueOf(z));
                    Pair pair9 = new Pair("availability_flag", String.valueOf(z && z2));
                    Pair pair10 = new Pair("user_location_status", str2);
                    String context = this.K4;
                    if (context == null) {
                        iMProductWithAnalytics = this.Z1;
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
                            iMProductWithAnalytics = this.Z1;
                            if (iMProductWithAnalytics != null) {
                                context = null;
                            } else {
                                context = null;
                            }
                            if (context != null) {
                            }
                        }
                    }
                    failure = dVarA.c(kotlin.collections.p0.g(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, new Pair("deep_link", str3)));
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
                    in.swiggy.android.commons.utils.w.g(thA.getMessage());
                    obj2 = obj;
                }
                str = (String) obj2;
                if (str == null) {
                    return;
                }
                map = new HashMap();
                arrayList = this.Y1;
                if (arrayList != null) {
                    x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
                }
                map.put("bl", "IM");
                map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, String.valueOf(i2 + 1));
                map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, "1");
                map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, "1");
                cVarS = k().s("store-item-view-instamart", "impression-image", "-", 9999, str, map);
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
            in.swiggy.android.commons.utils.w.g(thA.getMessage());
            obj2 = obj;
        }
        str = (String) obj2;
        if (str == null) {
            return;
        }
        map = new HashMap();
        arrayList = this.Y1;
        if (arrayList != null) {
            x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList, map, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        }
        map.put("bl", "IM");
        map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, String.valueOf(i2 + 1));
        map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, "1");
        map.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, "1");
        cVarS = k().s("store-item-view-instamart", "impression-image", "-", 9999, str, map);
        if (cVarS != null) {
            k().a(cVarS);
        }
    }

    public final void R4() {
        Variation variationP4 = p4();
        if (variationP4 != null) {
            in.swiggy.android.mxn.grid.viewmodels.a0 a0Var = (in.swiggy.android.mxn.grid.viewmodels.a0) this.D4.b;
            if (a0Var != null) {
                a0Var.c(k4(variationP4) > 1);
            }
            this.n2.f(true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x013c  */
    public final void S4() {
        InstamartProduct item;
        List<Badge> badges;
        InstamartProduct item2;
        List<Badge> badges2;
        Variation variation;
        ObservableBoolean observableBoolean = this.p2;
        observableBoolean.f(false);
        ObservableBoolean observableBoolean2 = this.s2;
        observableBoolean2.f(false);
        ObservableBoolean observableBoolean3 = this.q2;
        observableBoolean3.f(false);
        ObservableBoolean observableBoolean4 = this.r2;
        observableBoolean4.f(false);
        ObservableField observableField = this.w3;
        observableField.f(null);
        ObservableField observableField2 = this.x3;
        observableField2.f(null);
        ObservableField observableField3 = this.y3;
        observableField3.f(null);
        ArrayList arrayList = new ArrayList();
        IMProductWithAnalytics iMProductWithAnalytics = this.Z1;
        int i2 = 2;
        if (iMProductWithAnalytics != null && (item = iMProductWithAnalytics.getItem()) != null && (badges = item.getBadges()) != null) {
            for (Badge badge : badges) {
                if (arrayList.size() <= 3) {
                    int i3 = s.b[badge.getBadgeType().ordinal()];
                    if (i3 == 1) {
                        IMProductWithAnalytics iMProductWithAnalytics2 = this.Z1;
                        if (iMProductWithAnalytics2 != null && (item2 = iMProductWithAnalytics2.getItem()) != null && (badges2 = item2.getBadges()) != null) {
                            List<Badge> list = badges2;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator<T> it = list.iterator();
                                do {
                                    if (!it.hasNext()) {
                                        observableBoolean.f(true);
                                        arrayList.add(new in.swiggy.android.instamart.pdp.a(badge.getBadgeType(), badge.getText(), null, badge.getTextColor(), null, 20));
                                        break;
                                        break;
                                    }
                                } while (((Badge) it.next()).getBadgeType() != BadgeType.BADGE_TYPE_GOURMET);
                            } else {
                                observableBoolean.f(true);
                                arrayList.add(new in.swiggy.android.instamart.pdp.a(badge.getBadgeType(), badge.getText(), null, badge.getTextColor(), null, 20));
                                break;
                                break;
                            }
                        } else {
                            observableBoolean.f(true);
                            arrayList.add(new in.swiggy.android.instamart.pdp.a(badge.getBadgeType(), badge.getText(), null, badge.getTextColor(), null, 20));
                            break;
                        }
                    } else if (i3 == i2) {
                        observableBoolean3.f(true);
                        arrayList.add(new in.swiggy.android.instamart.pdp.a(badge.getBadgeType(), badge.getText(), null, badge.getTextColor(), null, 20));
                    } else if (i3 != 3) {
                        if (i3 != 4) {
                            observableBoolean2.f(true);
                            arrayList.add(new in.swiggy.android.instamart.pdp.a(badge.getBadgeType(), badge.getText(), null, badge.getTextColor(), null, 20));
                        } else {
                            observableBoolean2.f(true);
                            arrayList.add(new in.swiggy.android.instamart.pdp.a(badge.getBadgeType(), badge.getText(), null, badge.getTextColor(), "#F0F8FF", 4));
                        }
                    } else if (this.p4 && ((variation = this.h2) == null || !variation.isSwitchItem())) {
                        observableBoolean4.f(true);
                        arrayList.add(new in.swiggy.android.instamart.pdp.a(badge.getBadgeType(), badge.getText(), null, badge.getTextColor(), badge.getBackgroundColor(), 4));
                    }
                }
                i2 = 2;
            }
        }
        if (arrayList.size() > 0) {
            observableField.f(arrayList.get(0));
        }
        if (arrayList.size() > 1) {
            observableField2.f(arrayList.get(1));
        }
        if (arrayList.size() > 2) {
            observableField3.f(arrayList.get(2));
        }
        Variation variation2 = this.h2;
        HealthTag healthTag = variation2 != null ? variation2.getHealthTag() : null;
        Variation variation3 = this.h2;
        E4(healthTag, variation3 != null ? variation3.getDefaultTag() : null);
        if (arrayList.isEmpty()) {
            return;
        }
        Y4();
    }

    public final void T3() {
        String screenName;
        AnalyticsData analyticsData;
        if (((Boolean) this.q.getF87262a()).booleanValue()) {
            return;
        }
        u4().removeIf(new k(0, new in.swiggy.android.fragments.j(18)));
        dagger.a aVar = this.p1;
        if (aVar == null) {
            Intrinsics.l("openBoxDeliveryViewModelFactory");
            throw null;
        }
        in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b bVar = (in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.b) aVar.get();
        Variation variationP4 = p4();
        OBDCalloutInfo obdCallOut = variationP4 != null ? variationP4.getObdCallOut() : null;
        IMProductWithAnalytics iMProductWithAnalytics = this.Z1;
        if (iMProductWithAnalytics == null || (analyticsData = iMProductWithAnalytics.getAnalyticsData()) == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = "";
        }
        in.swiggy.android.mxn.instamart.grid.viewModel.openboxdelivery.a aVarA = bVar.a(obdCallOut, screenName);
        if (aVarA != null) {
            u4().add(0, aVarA);
        }
    }

    public void T4(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
    }

    public final void U3() {
        ArrayList arrayListA;
        String screenName;
        AnalyticsData analyticsData;
        Lazy lazy = this.q;
        if (((Boolean) lazy.getF87262a()).booleanValue()) {
            return;
        }
        u4().removeIf(new k(1, new in.swiggy.android.fragments.j(16)));
        Set set = this.Z;
        in.swiggy.android.instamart_widgets.pdp.offerpanel.j jVarA = null;
        if (set == null) {
            Intrinsics.l("offerPanelItemViewModelFactories");
            throw null;
        }
        in.swiggy.android.instamart_widgets.pdp.offerpanel.f fVar = (in.swiggy.android.instamart_widgets.pdp.offerpanel.f) CollectionsKt.V(set);
        if (fVar != null) {
            Variation variationP4 = p4();
            if (variationP4 != null) {
                String itemId = variationP4.getItemId();
                List<OfferPanel> offerPanels = variationP4.getOfferPanels();
                IMProductWithAnalytics iMProductWithAnalytics = this.Z1;
                if (iMProductWithAnalytics == null || (analyticsData = iMProductWithAnalytics.getAnalyticsData()) == null || (screenName = analyticsData.getScreenName()) == null) {
                    screenName = "";
                }
                arrayListA = fVar.a(itemId, offerPanels, screenName, false);
            } else {
                arrayListA = null;
            }
            if (arrayListA != null && !arrayListA.isEmpty()) {
                Set set2 = this.c0;
                if (set2 == null) {
                    Intrinsics.l("pdpOfferPanelsViewModelFactories");
                    throw null;
                }
                in.swiggy.android.instamart_widgets.pdp.offerpanel.k kVar = (in.swiggy.android.instamart_widgets.pdp.offerpanel.k) CollectionsKt.V(set2);
                if (kVar != null) {
                    jVarA = kVar.a(arrayListA, this.Y1, ((Boolean) lazy.getF87262a()).booleanValue());
                }
            }
        }
        if (jVarA != null) {
            u4().add(0, jVarA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x0218 A[EDGE_INSN: B:120:0x0218->B:121:0x0219 BREAK  A[LOOP:1: B:115:0x0202->B:237:?]] */
    /* JADX WARN: Code duplicated, block: B:158:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:81:0x018f  */
    public final void U4() {
        y0 y0VarT;
        String displayName;
        boolean z;
        in.swiggy.android.dls.addbutton.g gVar;
        Object next;
        String id;
        InstamartProduct item;
        InstamartProduct item2;
        IMProductWithAnalytics iMProductWithAnalytics;
        InstamartProduct item3;
        InstamartProduct item4;
        in.swiggy.android.dls.addbutton.a aVar;
        InstamartProduct item5;
        List<Badge> badges;
        InstamartProduct item6;
        List<Variation> variations;
        InstamartProduct item7;
        InstamartProduct item8;
        List<Variation> variations2;
        Variation variation;
        VariantSla sla;
        f5(p4());
        b5();
        Variation variationP4 = p4();
        if (variationP4 == null) {
            return;
        }
        V4(variationP4);
        S4();
        Y4();
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar2 = this.Q3;
        in.swiggy.android.tejas.commons.feature.healthhub.b bVarI = aVar2 != null ? aVar2.i() : null;
        String str = "";
        boolean z2 = false;
        ObservableField observableField = this.C3;
        if (bVarI == null) {
            observableField.f(null);
            this.E3 = false;
        } else {
            this.E3 = false;
            in.swiggy.android.tejas.commons.feature.healthhub.c cVarA = bVarI.a();
            List listB = bVarI.b();
            String strA = cVarA.a();
            b0 b0Var = new b0(bVarI, strA == null ? "" : strA, this.D3, new IMPdpItemViewModel$updateNutrientViewModel$model$1(0, this, u.class, "sendNutrientInfoClickEvent", "sendNutrientInfoClickEvent()V", 0));
            ObservableArrayList observableArrayList = b0Var.f52835e;
            observableArrayList.clear();
            List<in.swiggy.android.tejas.commons.feature.healthhub.a> list = listB;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (in.swiggy.android.tejas.commons.feature.healthhub.a aVar3 : list) {
                String strA2 = aVar3.a();
                if (strA2 == null) {
                    strA2 = "";
                }
                String strC = aVar3.c();
                if (strC == null) {
                    strC = "";
                }
                String strB = aVar3.b();
                if (strB == null) {
                    strB = "";
                }
                arrayList.add(new a0(strA2, strC, strB));
            }
            observableArrayList.addAll(arrayList);
            observableField.f(b0Var);
            k().a(l4("impression-nutrients-info"));
        }
        IMProductWithAnalytics iMProductWithAnalytics2 = this.Z1;
        if (iMProductWithAnalytics2 == null || (item8 = iMProductWithAnalytics2.getItem()) == null || (variations2 = item8.getVariations()) == null || (variation = (Variation) CollectionsKt.firstOrNull(variations2)) == null || (sla = variation.getSla()) == null || StringsKt.T(sla.getValue()) || StringsKt.T(sla.getUnit())) {
            y0VarT = null;
        } else {
            String strM = defpackage.w.m(sla.getValue(), " ", sla.getUnit());
            String backgroundColor = sla.getBackgroundColor();
            String textColor = sla.getTextColor();
            String icon = sla.getIcon();
            in.swiggy.android.instamart_base.store.i iVar = new in.swiggy.android.instamart_base.store.i(strM, backgroundColor, textColor, true, icon == null ? "" : icon);
            String value = e4().getValue("sold_out_text");
            if (value == null) {
                value = "Sold Out!";
            }
            String str2 = value;
            String value2 = e4().getValue("unavailable_sla_text");
            if (value2 == null) {
                value2 = "Currently unavailable";
            }
            y0VarT = in.swiggy.android.widgetlist.menufooter.di.a.T(iVar, true, str2, value2, this.f52936e, this.f52937f, BusinessLine.Instamart);
        }
        IMProductWithAnalytics iMProductWithAnalytics3 = this.Z1;
        InstamartProduct item9 = iMProductWithAnalytics3 != null ? iMProductWithAnalytics3.getItem() : null;
        boolean z3 = item9 != null && item9.getInStock() && item9.isAvailable();
        ObservableBoolean observableBoolean = this.x2;
        if (y0VarT != null) {
            String str3 = y0VarT.f84200a;
            in.swiggy.android.dls.imageloading.e eVar = y0VarT.f84202d;
            if (z3) {
                observableBoolean.f(true);
                this.y2.f(!StringsKt.T(eVar.f45173a));
                boolean zT = StringsKt.T(eVar.f45173a);
                ObservableField observableField2 = this.z2;
                if (zT) {
                    if (str3 == null) {
                        str3 = "";
                    }
                    observableField2.f(str3);
                } else {
                    Locale locale = Locale.ROOT;
                    locale.getClass();
                    String upperCase = str3.toUpperCase(locale);
                    upperCase.getClass();
                    observableField2.f(upperCase);
                }
            } else {
                observableBoolean.f(false);
            }
        } else {
            observableBoolean.f(false);
        }
        IMProductWithAnalytics iMProductWithAnalytics4 = this.Z1;
        if (iMProductWithAnalytics4 == null || (item7 = iMProductWithAnalytics4.getItem()) == null || (displayName = item7.getDisplayName()) == null) {
            displayName = "";
        }
        this.A2.f(displayName);
        ArrayList arrayList2 = new ArrayList();
        IMProductWithAnalytics iMProductWithAnalytics5 = this.Z1;
        if (iMProductWithAnalytics5 != null && (item6 = iMProductWithAnalytics5.getItem()) != null && (variations = item6.getVariations()) != null) {
            Iterator<T> it = variations.iterator();
            while (it.hasNext()) {
                List attributeTags = ((Variation) it.next()).getAttributeTags();
                arrayList2.addAll(attributeTags != null ? attributeTags : EmptyList.f87280a);
            }
        }
        IMProductWithAnalytics iMProductWithAnalytics6 = this.Z1;
        if (iMProductWithAnalytics6 != null && (item5 = iMProductWithAnalytics6.getItem()) != null && (badges = item5.getBadges()) != null) {
            List<Badge> list2 = badges;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator<T> it2 = list2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((Badge) it2.next()).getBadgeType() == BadgeType.BADGE_TYPE_HANDPICKED) {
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
        in.swiggy.dls.im.componentkit.items.a aVar4 = arrayList2.isEmpty() ? null : new in.swiggy.dls.im.componentkit.items.a(CollectionsKt.E0(CollectionsKt.H0(arrayList2)), z ? TextColor.COLOR_PRIMARY_HANDPICKED : TextColor.TEXT_COLOR_MED_EMPHASIS, z ? in.swiggy.android.dls.g.color_light_pink : in.swiggy.android.dls.g.slate05, TextStyleV2.OVERLINE_NEUTRAL_MEDIUM, in.swiggy.dls.im.componentkit.c.im_ck_attributes_drawable_v2, 0, null, 224);
        ObservableBoolean observableBoolean2 = this.E2;
        if (aVar4 == null) {
            observableBoolean2.f(false);
        } else {
            observableBoolean2.f(true);
            this.F2.f(aVar4);
        }
        IMProductWithAnalytics iMProductWithAnalytics7 = this.Z1;
        if (iMProductWithAnalytics7 == null || (item4 = iMProductWithAnalytics7.getItem()) == null) {
            gVar = null;
        } else {
            int i2 = this.P2.b;
            Integer numValueOf = (item4.getVariations().size() <= 1 || this.o != null) ? null : Integer.valueOf(item4.getVariations().size());
            in.swiggy.android.dls.addbutton.q qVar = in.swiggy.android.dls.addbutton.q.f43981c;
            if (item4.getVariations().size() != 1) {
                aVar = null;
            } else {
                Badge badge = (Badge) CollectionsKt.firstOrNull(item4.getBadges());
                if (badge == null || badge.getBadgeType() != BadgeType.BADGE_TYPE_HANDPICKED) {
                    badge = null;
                }
                if (badge != null) {
                    aVar = new in.swiggy.android.dls.addbutton.a(new in.swiggy.android.dls.addbutton.b(in.swiggy.dls.im.componentkit.f.handpicked_white_thumbs_up), Integer.valueOf(k.a.z(badge.getBackgroundColor(), "#9E1E62")));
                } else {
                    aVar = null;
                }
            }
            gVar = new in.swiggy.android.dls.addbutton.g(qVar, new p(item4, this), new p(this, item4), null, null, i2, numValueOf, ItemEmphasis.LOW, aVar, AddItemButtonV2Variant.PRIMARY_BACKGROUND, null, null, null, null, null, null, null, 260352);
        }
        if (gVar != null) {
            this.R2.f(gVar);
        }
        IMProductWithAnalytics iMProductWithAnalytics8 = this.Z1;
        if (iMProductWithAnalytics8 != null && iMProductWithAnalytics8.getItem() != null) {
            IMProductWithAnalytics iMProductWithAnalytics9 = this.Z1;
            this.S2.f((iMProductWithAnalytics9 == null || (item2 = iMProductWithAnalytics9.getItem()) == null || !item2.isAvailable() || (iMProductWithAnalytics = this.Z1) == null || (item3 = iMProductWithAnalytics.getItem()) == null || !item3.getInStock()) ? false : true);
        }
        IMProductWithAnalytics iMProductWithAnalytics10 = this.Z1;
        if (iMProductWithAnalytics10 != null && (item = iMProductWithAnalytics10.getItem()) != null) {
            this.i3.f(item.isAvailable() && item.getInStock());
        }
        T3();
        U3();
        g5();
        Variation variationP5 = p4();
        if (variationP5 != null) {
            Iterator<T> it3 = variationP5.getMediaItems().iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (((MediaItem) next).getType() != com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_IMAGE.INSTANCE.f26880a);
            MediaItem mediaItem = (MediaItem) next;
            if (mediaItem == null || (id = mediaItem.getId()) == null) {
                String str4 = (String) CollectionsKt.firstOrNull(variationP5.getImages());
                if (str4 != null) {
                    str = str4;
                }
            } else {
                str = id;
            }
            if (!StringsKt.T(str)) {
                this.S4 = str;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new IMPdpItemViewModel$cacheShareImage$$inlined$ioScope$1(null, this, str), 2);
            }
        }
        Variation variationP6 = p4();
        if (variationP6 != null) {
            InstamartProductRating instamartProductRating = variationP6.getInstamartProductRating();
            ObservableInt observableInt = this.l3;
            if (instamartProductRating == null) {
                observableInt.f(8);
            } else {
                this.k3.f(com.google.android.play.core.splitinstall.l.s(variationP6, true));
                observableInt.f(0);
                String itemRating = instamartProductRating.getItemRating();
                if ((itemRating == null || itemRating.length() == 0) && !observableBoolean.b) {
                    z2 = true;
                }
                this.f4.f(z2);
            }
        }
        d5();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    public final void V4(Variation variation) {
        SwitchCallout switchCallout;
        Price price;
        InstamartProduct item;
        InstamartProduct item2;
        ItemCustomization itemCustomization;
        String str;
        String icon;
        String strB;
        ViewStyling imageSize;
        InstamartProduct item3;
        List<CalloutInfo> callouts;
        Object next;
        variation.getClass();
        f5(variation);
        IMProductWithAnalytics iMProductWithAnalytics = this.Z1;
        if (iMProductWithAnalytics == null || (item3 = iMProductWithAnalytics.getItem()) == null || (callouts = item3.getCallouts()) == null) {
            switchCallout = null;
        } else {
            if (!variation.isSwitchItem()) {
                callouts = null;
            }
            if (callouts != null) {
                Iterator<T> it = callouts.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((CalloutInfo) next).getType() != CalloutType.CALLOUT_TYPE_SWITCH);
                CalloutInfo calloutInfo = (CalloutInfo) next;
                if (calloutInfo != null) {
                    switchCallout = calloutInfo.getSwitchCallout();
                } else {
                    switchCallout = null;
                }
            } else {
                switchCallout = null;
            }
        }
        String strI = "";
        ObservableField observableField = this.B2;
        in.swiggy.android.mvvm.services.k kVar = this.f52935d;
        if (switchCallout == null || StringsKt.T(switchCallout.getText())) {
            observableField.f(new n0(false, 0, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_2dp), "", null, null, ""));
        } else {
            int i2 = -kVar.n(in.swiggy.android.commonsui.ui.g.dimen_14dp);
            CalloutMedia logo = switchCallout.getLogo();
            String creativeId = logo != null ? logo.getCreativeId() : null;
            if (creativeId == null || StringsKt.T(creativeId) || (imageSize = switchCallout.getImageSize()) == null) {
                strB = "";
            } else {
                float width = imageSize.getWidth();
                in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f52938g;
                int iQ = com.google.android.play.core.appupdate.b.Q(width, bVar.f31949a);
                int iQ2 = com.google.android.play.core.appupdate.b.Q(imageSize.getHeight(), bVar.f31949a);
                strB = in.swiggy.android.commonsui.utils.dls.j.a(this.f52936e, BusinessLine.Instamart, Integer.valueOf(iQ), Integer.valueOf(iQ2), false, false, 994).b(iQ2, iQ, creativeId);
            }
            strB.getClass();
            observableField.f(new n0(true, i2, i2, switchCallout.getText(), switchCallout.getBackground(), switchCallout.getImageSize(), strB));
        }
        this.D4.f(d4(variation));
        R4();
        boolean zIsRxRequired = variation.isRxRequired();
        boolean z = false;
        ObservableBoolean observableBoolean = this.v2;
        if (!zIsRxRequired || variation.getRxTag() == null) {
            observableBoolean.f(false);
        } else {
            observableBoolean.f(true);
            Lazy lazy = this.x4;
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
        boolean zIsRxRequired2 = variation.isRxRequired();
        ObservableBoolean observableBoolean2 = this.w2;
        if (zIsRxRequired2 || !variation.isKycRequired()) {
            observableBoolean2.f(false);
        } else {
            observableBoolean2.f(true);
            in.swiggy.android.instamart_widgets.kycdescription.b bVar2 = (in.swiggy.android.instamart_widgets.kycdescription.b) this.y4.getF87262a();
            if (bVar2 != null) {
                Regex regex = new Regex("<b>(.*?)</b>");
                kotlin.text.n nVarB = regex.b("<b>ID Verification needed: </b> Upload after ordering to confirm your LPG order");
                if (nVarB == null || (str = (String) CollectionsKt.W(1, nVarB.a())) == null) {
                    str = "";
                }
                String string = StringsKt.u0(regex.replace("<b>ID Verification needed: </b> Upload after ordering to confirm your LPG order", "")).toString();
                in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
                eVar.i(str);
                eVar.h(TextStyleV2.OVERLINE_NEUTRAL_BOLD);
                TextColor textColor = TextColor.COLOR_WARNING;
                eVar.b(textColor);
                eVar.i(string);
                eVar.h(TextStyleV2.OVERLINE_NEUTRAL_MEDIUM);
                eVar.b(textColor);
                bVar2.b.f(eVar);
            }
        }
        String shortDescription = variation.getShortDescription();
        if (shortDescription == null) {
            shortDescription = "";
        }
        this.C2.f(shortDescription);
        this.D2.f(!StringsKt.T(shortDescription));
        String quantityPrimaryDescription = variation.getQuantitySecondaryDescription().length() == 0 ? variation.getQuantityPrimaryDescription() : androidx.camera.camera2.internal.l.p(variation.getQuantityPrimaryDescription(), " (", variation.getQuantitySecondaryDescription(), ")");
        IMProductWithAnalytics iMProductWithAnalytics2 = this.Z1;
        this.G2.f(((iMProductWithAnalytics2 == null || (item2 = iMProductWithAnalytics2.getItem()) == null || (itemCustomization = item2.getItemCustomization()) == null) ? null : itemCustomization.getItemType()) == CustomizationItemType.DIGITAL_GIFT_CARD ? "" : quantityPrimaryDescription);
        this.H2.f(quantityPrimaryDescription);
        IMProductWithAnalytics iMProductWithAnalytics3 = this.Z1;
        if (iMProductWithAnalytics3 != null && (item = iMProductWithAnalytics3.getItem()) != null) {
            boolean z2 = item.getVariations().size() > 1;
            boolean z3 = item.isAvailable() && item.getInStock();
            if (z2 && z3) {
                z = true;
            }
            this.I2.f(z);
            in.swiggy.android.tejas.commons.feature.c cVar = this.o;
            ObservableInt observableInt = this.P2;
            if (cVar == null || !B4()) {
                observableInt.f(c4().A3(item.getProductId(), ItemType.SPIN_COLLECTION_ITEM));
            } else {
                observableInt.f(c4().W1(variation.getItemId(), variation.getSpinId(), ItemType.SPIN_COLLECTION_ITEM));
            }
        }
        M4();
        Price price2 = variation.getPrice();
        Integer numValueOf = price2 != null ? Integer.valueOf((int) price2.getActual()) : null;
        Price price3 = variation.getPrice();
        if (!Intrinsics.e(numValueOf, price3 != null ? Integer.valueOf((int) price3.getDiscounted()) : null) && (price = variation.getPrice()) != null) {
            strI = androidx.camera.camera2.internal.l.i((int) price.getActual(), "₹");
        }
        this.J2.f(strI);
        W4(variation);
        c5(variation);
        ((ObservableField) this.r4.getF87262a()).f(j4(variation));
    }

    public final void W3(boolean z) {
        this.n3.f(null);
        this.q3.f(false);
        Iterator<T> it = this.A3.iterator();
        while (it.hasNext()) {
            ((c0) it.next()).f52854i.f(false);
        }
        f0 f0Var = this.L4;
        if (!z) {
            if (f0Var.f52863d) {
                f0Var.f52863d = false;
                f0Var.a();
                return;
            }
            return;
        }
        in.swiggy.dls.im.componentkit.items.z zVar = f0Var.b;
        if (zVar != null) {
            zVar.f();
        }
        f0Var.b = null;
        f0Var.f52862c = false;
        f0Var.f52863d = false;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:53:0x0104  */
    public final void W4(Variation variation) {
        String itemId;
        String screenName;
        AnalyticsData analyticsData;
        boolean z;
        TextColor textColor;
        double d2 = in.swiggy.android.imCart.utils.a.d(variation, c4());
        this.U2.f(d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        if (d2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            try {
                Variation variationP4 = p4();
                if (variationP4 == null || (itemId = variationP4.getItemId()) == null) {
                    itemId = "";
                }
                Pair pair = new Pair("item_id", itemId);
                IMProductWithAnalytics iMProductWithAnalytics = this.Z1;
                if (iMProductWithAnalytics == null || (analyticsData = iMProductWithAnalytics.getAnalyticsData()) == null || (screenName = analyticsData.getScreenName()) == null) {
                    screenName = "";
                }
                LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(pair, new Pair("screen_name", screenName));
                in.swiggy.android.instamart.repository.k kVarR4 = r4();
                StoreType storeType = StoreType.PRIMARY;
                String strF = kVarR4.f(storeType);
                if (strF == null) {
                    strF = q4(storeType);
                }
                linkedHashMapI.put("store_id", strF);
                in.swiggy.android.instamart.repository.k kVarR5 = r4();
                StoreType storeType2 = StoreType.SECONDARY;
                String strF2 = kVarR5.f(storeType2);
                if (strF2 == null) {
                    strF2 = q4(storeType2);
                }
                linkedHashMapI.put("secondaryStoreId", strF2);
                com.facebook.appevents.j.H("instamart_pdp_price_hidden", linkedHashMapI);
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.g(e2.getMessage());
            }
        }
        Variation variationP5 = p4();
        if (variationP5 != null) {
            in.swiggy.android.imCart.listeners.k kVarC4 = c4();
            ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
            kVarC4.getClass();
            itemType.getClass();
            FlashSalePrice flashSalePrice = variationP5.getPrice().getFlashSalePrice();
            if (flashSalePrice != null && kVarC4.W1(variationP5.getItemId(), variationP5.getSpinId(), itemType) <= flashSalePrice.getRedemptionUnits()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        ObservableField observableField = this.M2;
        observableField.f(boolValueOf);
        boolean zE = Intrinsics.e(observableField.b, Boolean.TRUE);
        ObservableField observableField2 = this.K2;
        if (zE) {
            observableField2.f("");
        } else {
            observableField2.f(t4());
            if (!this.g3.b || variation.getPrice().getMaxSaverPrice() == null) {
                SalePrice salePrice = variation.getPrice().getSalePrice();
                if ((salePrice != null ? Double.valueOf(salePrice.getOfferPrice()) : null) != null) {
                    textColor = TextColor.TEXT_COLOR_DISABLED;
                } else {
                    textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
                }
            } else {
                textColor = TextColor.TEXT_COLOR_DISABLED;
            }
            this.L2.f(textColor);
        }
        this.G3.f(variation.getPrice().getFlashSalePrice() != null);
    }

    public HashMap X3() {
        return null;
    }

    public void X4() {
    }

    public final String Y3() {
        Variation variationP4 = p4();
        String itemId = variationP4 != null ? variationP4.getItemId() : null;
        if (itemId == null) {
            itemId = "";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("itemId", itemId);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            return string;
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("SearchUtils", e2);
            return "{}";
        }
    }

    public final void Y4() {
        ArrayList arrayList;
        InstamartProduct item;
        List<Badge> badges;
        IMProductWithAnalytics iMProductWithAnalytics = this.Z1;
        if (iMProductWithAnalytics == null || (item = iMProductWithAnalytics.getItem()) == null || (badges = item.getBadges()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : badges) {
                Badge badge = (Badge) obj;
                if (badge.getBadgeType() != BadgeType.BADGE_TYPE_INVALID && badge.getBadgeType() != BadgeType.BADGE_TYPE_DEFAULT && badge.getBadgeType() != BadgeType.BADGE_TYPE_AD) {
                    arrayList.add(obj);
                }
            }
        }
        this.W2.f(true ^ (arrayList == null || arrayList.isEmpty()));
        this.D4.f(d4(p4()));
        R4();
    }

    public final LinkedHashMap Z3() {
        AnalyticsData analyticsData;
        Map<String, String> extraData;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IMProductWithAnalytics iMProductWithAnalytics = this.Z1;
        if (iMProductWithAnalytics != null && (analyticsData = iMProductWithAnalytics.getAnalyticsData()) != null && (extraData = analyticsData.getExtraData()) != null) {
            linkedHashMap.putAll(extraData);
        }
        in.swiggy.android.widget.instamart.item.kit.a.d(linkedHashMap, this.X1, BusinessLine.Instamart, 1, 1, 1, 1, new q(this, 0));
        linkedHashMap.put("bl", "IM");
        Variation variationP4 = p4();
        String storeId = variationP4 != null ? variationP4.getStoreId() : null;
        if (storeId == null) {
            storeId = "";
        }
        linkedHashMap.put("storeId", storeId);
        return linkedHashMap;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0104  */
    /* JADX WARN: Code duplicated, block: B:64:0x0148  */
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
    public final void Z4(in.swiggy.android.tejas.feature.listing.l lVar) {
        in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVarA;
        Object[] objArr;
        List presentationInfo;
        String quantitySecondaryDescription;
        InstamartProduct item;
        List<Variation> variations;
        Variation variation;
        ObservableBoolean observableBoolean = this.h3;
        char c2 = 1;
        observableBoolean.f(true);
        observableBoolean.b();
        boolean zB4 = B4();
        ObservableBoolean observableBoolean2 = this.X3;
        if (zB4) {
            in.swiggy.android.tejas.commons.feature.c cVar = this.o;
            int i2 = 0;
            if (cVar != null) {
                IMProductWithAnalytics iMProductWithAnalytics = this.Z1;
                ArrayList arrayList = this.Y1;
                in.swiggy.android.analytics.interfaces.a aVarK = k();
                HashMap map = this.X1;
                String strF = r4().f(StoreType.PRIMARY);
                boolean z = this.m3;
                ObservableField observableField = this.M2;
                in.swiggy.android.instamart_widgets_kit.multivariant.a aVar = new in.swiggy.android.instamart_widgets_kit.multivariant.a(iMProductWithAnalytics, z, arrayList, observableField, aVarK, map, null, strF, null);
                dagger.a aVar2 = this.A1;
                if (aVar2 == null) {
                    Intrinsics.l("multiVariantViewModelFactory");
                    throw null;
                }
                Object obj = aVar2.get();
                obj.getClass();
                in.swiggy.android.instamart_widgets.multivariant.a aVar3 = (in.swiggy.android.instamart_widgets.multivariant.a) CollectionsKt.V((Iterable) obj);
                if (aVar3 != null) {
                    boolean zE = Intrinsics.e(observableField.b, Boolean.TRUE);
                    boolean z2 = this.g3.b;
                    o oVar = new o(this, i2);
                    n nVar = new n(this, c2 == true ? 1 : 0);
                    boolean zBooleanValue = ((Boolean) this.d4.getF87262a()).booleanValue();
                    IMProductWithAnalytics iMProductWithAnalytics2 = this.Z1;
                    if (iMProductWithAnalytics2 == null || (item = iMProductWithAnalytics2.getItem()) == null || (variations = item.getVariations()) == null || (variation = (Variation) CollectionsKt.W(0, variations)) == null || (quantitySecondaryDescription = variation.getQuantitySecondaryDescription()) == null) {
                        quantitySecondaryDescription = "";
                    }
                    String str = quantitySecondaryDescription;
                    in.swiggy.android.commonsui.view.decorations.d dVar = (in.swiggy.android.commonsui.view.decorations.d) this.p.getF87262a();
                    Set set = this.A0;
                    if (set == null) {
                        Intrinsics.l("colorVariantContainerViewModelFactory");
                        throw null;
                    }
                    in.swiggy.android.instamart_widgets.colorvariant.c cVar2 = (in.swiggy.android.instamart_widgets.colorvariant.c) CollectionsKt.V(set);
                    Set set2 = this.C0;
                    if (set2 == null) {
                        Intrinsics.l("imageVariantContainerViewModelFactory");
                        throw null;
                    }
                    in.swiggy.android.instamart_widgets.imagevariant.c cVar3 = (in.swiggy.android.instamart_widgets.imagevariant.c) CollectionsKt.V(set2);
                    Set set3 = this.c1;
                    if (set3 == null) {
                        Intrinsics.l("quantityVariantContainerViewModelFactory");
                        throw null;
                    }
                    in.swiggy.android.instamart_widgets.quantityvariant.c cVar4 = (in.swiggy.android.instamart_widgets.quantityvariant.c) CollectionsKt.V(set3);
                    Set set4 = this.e1;
                    if (set4 == null) {
                        Intrinsics.l("sizeVariantContainerViewModelFactory");
                        throw null;
                    }
                    fVarA = aVar3.a(cVar, aVar, this.f52936e, zE, z2, this.f52937f, this.f52935d, oVar, nVar, zBooleanValue, str, null, dVar, cVar2, cVar3, cVar4, (in.swiggy.android.instamart_widgets.sizevariant.c) CollectionsKt.V(set4));
                    fVarA.init();
                } else {
                    fVarA = null;
                }
            } else {
                fVarA = null;
            }
            in.swiggy.android.tejas.commons.feature.c cVar5 = this.o;
            if (cVar5 == null || (presentationInfo = cVar5.getPresentationInfo()) == null) {
                objArr = true;
            } else {
                List list = presentationInfo;
                if ((list instanceof Collection) && list.isEmpty()) {
                    objArr = true;
                } else {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            DisplayStyle displayStyle = ((in.swiggy.android.tejas.commons.feature.e) it.next()).getDisplayStyle();
                            int i3 = displayStyle == null ? -1 : s.f52932a[displayStyle.ordinal()];
                            if (i3 == 1 || i3 == 2) {
                                objArr = false;
                            }
                        } else {
                            objArr = true;
                        }
                    }
                }
            }
            observableBoolean2.f(fVarA == null || objArr == true);
            this.W3.f(fVarA != null);
            if (fVarA == null) {
                fVarA = null;
            }
            ObservableField observableField2 = this.n;
            if (fVarA != null) {
                observableField2.f(fVarA);
            }
            observableField2.b();
        } else {
            observableBoolean2.f(true);
        }
        I4(lVar);
        S4();
    }

    public final HashMap a4(HashMap map) {
        if (map == null) {
            return null;
        }
        Set setU = kotlin.collections.x.U(new String[]{"requestId", "bl", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, "storeId", "secondaryStoreId"});
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (setU.contains(str)) {
                map2.put(str, str2);
            }
        }
        in.swiggy.android.instamart.repository.k kVarR4 = r4();
        StoreType storeType = StoreType.PRIMARY;
        String strF = kVarR4.f(storeType);
        if (strF == null) {
            strF = q4(storeType);
        }
        map2.put("storeId", strF);
        in.swiggy.android.instamart.repository.k kVarR5 = r4();
        StoreType storeType2 = StoreType.SECONDARY;
        String strF2 = kVarR5.f(storeType2);
        if (strF2 == null) {
            strF2 = q4(storeType2);
        }
        map2.put("secondaryStoreId", strF2);
        if (map2.isEmpty()) {
            return null;
        }
        return map2;
    }

    public void a5(boolean z) {
        dagger.a aVar = this.K;
        if (aVar == null) {
            Intrinsics.l("maxSaverStateUpdateHandler");
            throw null;
        }
        in.swiggy.android.imCart.listeners.l lVar = (in.swiggy.android.imCart.listeners.l) aVar.get();
        ObservableArrayList observableArrayListU4 = u4();
        lVar.getClass();
        in.swiggy.android.imCart.listeners.l.a(observableArrayListU4, z);
        dagger.a aVar2 = this.K;
        if (aVar2 == null) {
            Intrinsics.l("maxSaverStateUpdateHandler");
            throw null;
        }
        in.swiggy.android.imCart.listeners.l lVar2 = (in.swiggy.android.imCart.listeners.l) aVar2.get();
        ObservableArrayList observableArrayListN4 = n4();
        lVar2.getClass();
        in.swiggy.android.imCart.listeners.l.a(observableArrayListN4, z);
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final void b0(boolean z) {
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final in.swiggy.dls.im.componentkit.items.z b1() {
        return this.L4;
    }

    public final LinkedHashMap b4(boolean z) {
        InstamartProduct item;
        InstamartProduct item2;
        IMProductWithAnalytics iMProductWithAnalytics;
        InstamartProduct item3;
        AnalyticsData analyticsData;
        Map<String, String> extraData;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IMProductWithAnalytics iMProductWithAnalytics2 = this.Z1;
        if (iMProductWithAnalytics2 != null && (analyticsData = iMProductWithAnalytics2.getAnalyticsData()) != null && (extraData = analyticsData.getExtraData()) != null) {
            linkedHashMap.putAll(extraData);
        }
        in.swiggy.android.widget.instamart.item.kit.a.d(linkedHashMap, this.X1, BusinessLine.Instamart, this.f52941j, 1, 1, 1, new m(this, 2));
        linkedHashMap.put("fullScreen", String.valueOf(z));
        IMProductWithAnalytics iMProductWithAnalytics3 = this.Z1;
        boolean z2 = true;
        if (iMProductWithAnalytics3 != null && (item2 = iMProductWithAnalytics3.getItem()) != null && item2.isAvailable() && (iMProductWithAnalytics = this.Z1) != null && (item3 = iMProductWithAnalytics.getItem()) != null && item3.getInStock()) {
            z2 = false;
        }
        linkedHashMap.put("oos-flag", String.valueOf(z2));
        linkedHashMap.put("flashSale", String.valueOf(Intrinsics.e(this.M2.b, Boolean.TRUE)));
        IMProductWithAnalytics iMProductWithAnalytics4 = this.Z1;
        if (iMProductWithAnalytics4 != null && (item = iMProductWithAnalytics4.getItem()) != null) {
            com.google.android.play.core.splitinstall.l.h(linkedHashMap, item);
        }
        return linkedHashMap;
    }

    public final void b5() {
        Variation variationP4 = p4();
        if (variationP4 == null) {
            return;
        }
        in.swiggy.dls.im.componentkit.items.a0 a0VarB = in.swiggy.android.imCart.utils.a.b(variationP4, this.g3.b, false);
        ObservableField observableField = this.f3;
        ObservableInt observableInt = this.e3;
        if (a0VarB == null) {
            observableInt.f(8);
            SalePrice salePrice = variationP4.getPrice().getSalePrice();
            observableField.f(salePrice != null ? new o0(Integer.valueOf((int) salePrice.getOfferPrice()), variationP4.getInStock(), 2) : p0.f83954a);
        } else {
            this.d3.f(a0VarB);
            observableInt.f(0);
            observableField.f(p0.f83954a);
            this.R3.f(0);
        }
    }

    public final in.swiggy.android.imCart.listeners.k c4() {
        return (in.swiggy.android.imCart.listeners.k) this.C4.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007b  */
    public final void c5(Variation variation) {
        String discount;
        List<OfferHighlights> offerHighlights;
        List<OfferHighlights> offerHighlights2;
        String strS4 = s4();
        FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
        ArrayList arrayList = null;
        String listingDescription = flashSalePrice != null ? flashSalePrice.getListingDescription() : null;
        MaxSaverPrice maxSaverPrice = variation.getPrice().getMaxSaverPrice();
        if (maxSaverPrice == null || (discount = maxSaverPrice.getDiscount()) == null) {
            discount = "";
        }
        ObservableBoolean observableBoolean = this.g3;
        if (observableBoolean.b && variation.getPrice().getMaxSaverPrice() != null) {
            strS4 = discount;
        } else if (StringsKt.T(strS4)) {
            strS4 = listingDescription;
        }
        this.N2.f(strS4 != null ? strS4 : "");
        this.O2.f(!(strS4 == null || StringsKt.T(strS4)));
        if (!observableBoolean.b || variation.getPrice().getMaxSaverPrice() == null) {
            Price price = variation.getPrice();
            if (price != null) {
                SalePrice salePrice = price.getSalePrice();
                offerHighlights = (salePrice == null || (offerHighlights2 = salePrice.getOfferHighlights()) == null) ? price.getOffer().getOfferHighlights() : offerHighlights2;
            } else {
                offerHighlights = null;
            }
        } else {
            MaxSaverPrice maxSaverPrice2 = variation.getPrice().getMaxSaverPrice();
            if (maxSaverPrice2 != null) {
                offerHighlights = maxSaverPrice2.getOfferHighlights();
            } else {
                offerHighlights = null;
            }
        }
        if (offerHighlights != null) {
            List<OfferHighlights> list = offerHighlights;
            arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
            for (OfferHighlights offerHighlights3 : list) {
                arrayList.add(new in.swiggy.dls.im.componentkit.items.o(8, in.swiggy.android.dlsutils.e.c(offerHighlights3.getTextColor(), "text_color_high_emphasis"), TextStyleV2.BODY3_NEUTRAL_BOLD, variation.getPrice().getFlashSalePrice() != null ? s4() : offerHighlights3.getText()));
            }
        }
        ((in.swiggy.android.instamart_widgets.multivariant.viewmodel.h) this.u4.getF87262a()).R3(arrayList);
    }

    public final in.swiggy.android.mxn.grid.viewmodels.a0 d4(Variation variation) {
        return new in.swiggy.android.mxn.grid.viewmodels.a0(new GridScrollDotIndicator("#0050FF", "#66686E", 5.0f, 5.0f, 5.0f, this.W2.b ? 3 : 5, 6.0f, false, null, null, 768, null), this.f52938g, k4(variation), true, true);
    }

    public final void d5() {
        Price price;
        Price price2;
        Variation variationP4 = p4();
        boolean z = false;
        ObservableBoolean observableBoolean = this.g3;
        String pricePerUnit = null;
        in.swiggy.dls.im.componentkit.items.a0 a0VarB = variationP4 != null ? in.swiggy.android.imCart.utils.a.b(variationP4, observableBoolean.b, false) : null;
        if (observableBoolean.b && a0VarB != null) {
            z = true;
        }
        if ((a0VarB == null || !a0VarB.f83756h || !Intrinsics.e(this.M2.b, Boolean.TRUE)) && !z) {
            if (((variationP4 == null || (price2 = variationP4.getPrice()) == null) ? null : price2.getSalePrice()) != null) {
                SalePrice salePrice = variationP4.getPrice().getSalePrice();
                if (salePrice != null) {
                    pricePerUnit = salePrice.getUnitLevelPrice();
                }
            } else if (variationP4 != null && (price = variationP4.getPrice()) != null) {
                pricePerUnit = price.getPricePerUnit();
            }
        } else if (a0VarB != null) {
            pricePerUnit = a0VarB.f83759k;
        }
        ObservableField observableField = this.T3;
        if (pricePerUnit == null || StringsKt.T(pricePerUnit) || !((Boolean) this.d4.getF87262a()).booleanValue()) {
            observableField.f(Boolean.FALSE);
            return;
        }
        observableField.f(Boolean.TRUE);
        this.V3.f(Float.valueOf(z ? 0.6f : 1.0f));
        this.U3.f(z ? TextColor.MAX_SAVER_PRIMARY : TextColor.TEXT_COLOR_LOW_EMPHASIS);
        this.S3.f(this.f52935d.d(in.swiggy.dls.im.componentkit.g.im_ck_ppu_price, pricePerUnit));
    }

    public final IFeatureFlags e4() {
        IFeatureFlags iFeatureFlags = this.z;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final void e5() {
        int iN;
        boolean z = this.k2;
        in.swiggy.android.mvvm.services.k kVar = this.f52935d;
        if (z) {
            iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_127dp);
        } else {
            iN = this.l2 ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_52dp) : 0;
        }
        if (this.i2) {
            boolean z2 = this.g2;
            ObservableField observableField = this.V2;
            if (z2) {
                observableField.f(Integer.valueOf(iN));
                this.g2 = false;
                return;
            }
            Integer num = (Integer) observableField.b;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(num != null ? num.intValue() : 0, iN);
            valueAnimatorOfInt.setDuration(250L);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: in.swiggy.android.imPdp.viewmodels.l
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    valueAnimator.getClass();
                    ObservableField observableField2 = this.f52902a.V2;
                    Object animatedValue = valueAnimator.getAnimatedValue();
                    animatedValue.getClass();
                    observableField2.f((Integer) animatedValue);
                }
            });
            valueAnimatorOfInt.start();
        }
    }

    public final in.swiggy.android.imPdp.clicknavigation.b f4() {
        in.swiggy.android.imPdp.clicknavigation.b bVar = this.W;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("imIPdpClickNavigationService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    public final void f5(Variation variation) {
        boolean z;
        SwitchStyleAttributes switchStyleAttributes;
        String offerPriceColor = null;
        if (variation != null) {
            boolean z2 = this.g3.b;
            if (variation.isSwitchItem() && in.swiggy.android.imCart.utils.a.b(variation, z2, false) == null) {
                SalePrice salePrice = variation.getPrice().getSalePrice();
                if ((salePrice != null ? Double.valueOf(salePrice.getOfferPrice()) : null) == null) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.p3.f(z);
        if (z && variation != null && (switchStyleAttributes = variation.getSwitchStyleAttributes()) != null) {
            offerPriceColor = switchStyleAttributes.getOfferPriceColor();
        }
        this.r3.f(offerPriceColor);
        boolean z3 = variation != null && variation.isSwitchItem();
        this.o3.f(C4() && z3);
        if (z3) {
            return;
        }
        W3(false);
    }

    public final dagger.a g4() {
        dagger.a aVar = this.Y;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("instamartFavUseCase");
        throw null;
    }

    public void g5() {
        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM4 = m4();
        if (aVarM4 == null || u4().contains(aVarM4)) {
            return;
        }
        u4().add(aVarM4);
    }

    public final in.swiggy.android.imCart.y h4() {
        in.swiggy.android.imCart.y yVar = this.G;
        if (yVar != null) {
            return yVar;
        }
        Intrinsics.l("instamartNativeCart");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ca  */
    public final void h5(IMProductWithAnalytics iMProductWithAnalytics) {
        IMProductWithAnalytics iMProductWithAnalytics2;
        boolean z;
        InstamartProduct item;
        InstamartProduct item2;
        PrebookInfo prebookInfo;
        AnalyticsData analyticsDataCopyWithModifiedContext;
        String impressionObjectName;
        AnalyticsData analyticsData = this.d2;
        if ((analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) ? false : StringsKt.K(impressionObjectName, "-ad", false)) {
            AnalyticsData analyticsData2 = iMProductWithAnalytics.getAnalyticsData();
            if (analyticsData2 != null) {
                String str = this.c2;
                if (str == null) {
                    str = "";
                }
                analyticsDataCopyWithModifiedContext = analyticsData2.copyWithModifiedContext(str);
            } else {
                analyticsDataCopyWithModifiedContext = null;
            }
            iMProductWithAnalytics2 = iMProductWithAnalytics;
            iMProductWithAnalytics = IMProductWithAnalytics.copy$default(iMProductWithAnalytics2, null, analyticsDataCopyWithModifiedContext, null, null, null, false, 61, null);
        } else {
            iMProductWithAnalytics2 = iMProductWithAnalytics;
        }
        Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics2.getItem().getVariations());
        HashMap mapE = kotlin.collections.p0.e(new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics), new Pair("INSTAMART_SHOW_CROSS_SELL", Boolean.FALSE), new Pair("INSTAMART_SHOW_MULTI_VARIANT_HC", Boolean.valueOf(((Boolean) this.t4.getF87262a()).booleanValue() && !((variation == null || (prebookInfo = variation.getPrebookInfo()) == null) ? false : prebookInfo.getShowHalfCard()))));
        HashMap map = this.X1;
        if (map == null) {
            map = new HashMap();
        }
        HashMap map2 = map;
        map2.put("fullScreen", String.valueOf(this.m3));
        IMProductWithAnalytics iMProductWithAnalytics3 = this.Z1;
        if ((iMProductWithAnalytics3 == null || (item2 = iMProductWithAnalytics3.getItem()) == null || !item2.isAvailable()) ? false : true) {
            IMProductWithAnalytics iMProductWithAnalytics4 = this.Z1;
            z = iMProductWithAnalytics4 != null && (item = iMProductWithAnalytics4.getItem()) != null && item.getInStock() ? false : true;
        }
        map2.put("oos-flag", String.valueOf(z));
        map2.remove(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY);
        I().r("OPEN_VARIANT_SELECTION", null, mapE, this.Y1, map2);
    }

    public final in.swiggy.koordinates.compass.core.b i4() {
        in.swiggy.koordinates.compass.core.b bVar = this.R;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("locationContext");
        throw null;
    }

    public ObservableArrayList i5() {
        return u4();
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        if (this.N3) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new IMPdpItemViewModel$sendScreenViewEventOnVisible$1(this, null), 3);
            this.N3 = false;
        }
    }

    public final List j4(Variation variation) {
        if (variation == null) {
            return EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        for (MediaItem mediaItem : variation.getMediaItems()) {
            String id = mediaItem.getId();
            int type = mediaItem.getType();
            if (type == com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_VIDEO.INSTANCE.f26880a) {
                arrayList.add(J4(mediaItem));
            } else if (type == com.swiggy.im.v1.Variation.Media.MediaType.MEDIA_TYPE_IMAGE.INSTANCE.f26880a) {
                arrayList.add((((Boolean) this.t3.getF87262a()).booleanValue() && StringsKt.K(id, ".mp4", false)) ? J4(mediaItem) : new in.swiggy.dls.im.componentkit.items.d0(mediaItem.getId(), Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), null, 4));
            }
        }
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        List<String> images = variation.getImages();
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(images, 10));
        Iterator<T> it = images.iterator();
        while (it.hasNext()) {
            arrayList2.add(new in.swiggy.dls.im.componentkit.items.d0((String) it.next(), Integer.valueOf(in.swiggy.dls.im.componentkit.a.im_ck_bg_color_srp), null, 4));
        }
        return arrayList2;
    }

    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.E;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.g
    public final in.swiggy.android.commonsui.exoplayerpool.c k3() {
        in.swiggy.android.commonsui.exoplayerpool.c cVar = this.I;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("exoPlayerProvider");
        throw null;
    }

    public final int k4(Variation variation) {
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

    public final in.swiggy.android.analytics.gtm.c l4(String str) throws JSONException {
        String strA;
        in.swiggy.android.tejas.commons.feature.healthhub.c cVarA;
        LinkedHashMap linkedHashMapT = com.airbnb.lottie.compose.a.t("bl", "IM");
        JSONObject jSONObject = new JSONObject();
        b0 b0Var = (b0) this.C3.b;
        if (b0Var == null || (cVarA = b0Var.f52832a.a()) == null || (strA = cVarA.a()) == null) {
            strA = "-";
        }
        jSONObject.put("nutrients-title", strA);
        Variation variationP4 = p4();
        String itemId = variationP4 != null ? variationP4.getItemId() : null;
        if (itemId == null) {
            itemId = "";
        }
        jSONObject.put("item_id", itemId);
        return k().s(str, "store-item-view-instamart", "-", 0, JSONObjectInstrumentation.toString(jSONObject), linkedHashMapT);
    }

    public final in.swiggy.android.instamart_widgets.pdp.productdetailscta.a m4() {
        return (in.swiggy.android.instamart_widgets.pdp.productdetailscta.a) this.G4.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        InstamartProduct item;
        InstamartProduct item2;
        Object k0Var;
        InstamartProduct item3;
        InstamartProduct item4;
        iVar.getClass();
        Variation variation = this.h2;
        ObservableField observableField = this.n3;
        if (variation == null || !variation.isSwitchItem()) {
            observableField.f(null);
        } else {
            IMProductWithAnalytics iMProductWithAnalytics = this.Z1;
            String productId = (iMProductWithAnalytics == null || (item4 = iMProductWithAnalytics.getItem()) == null) ? null : item4.getProductId();
            IMProductWithAnalytics iMProductWithAnalytics2 = this.Z1;
            String overlayImageText = (iMProductWithAnalytics2 == null || (item3 = iMProductWithAnalytics2.getItem()) == null) ? null : item3.getOverlayImageText();
            if (overlayImageText == null) {
                overlayImageText = "";
            }
            boolean zC4 = C4();
            in.swiggy.android.composer.feature.settings.ui.e eVar = this.s3;
            eVar.getClass();
            j0 j0Var = j0.f52899a;
            j0 j0Var2 = j0.b;
            if (iVar instanceof in.swiggy.android.imCart.operations.d) {
                k0Var = j0Var;
            } else {
                if (iVar instanceof in.swiggy.android.imCart.operations.e) {
                    if (Intrinsics.e(((in.swiggy.android.imCart.operations.e) iVar).f52417a, productId)) {
                        k0Var = j0Var;
                    }
                } else if (iVar instanceof in.swiggy.android.imCart.operations.f) {
                    in.swiggy.android.imCart.operations.f fVar = (in.swiggy.android.imCart.operations.f) iVar;
                    if (zC4) {
                        boolean z = fVar.f52425f;
                        boolean z2 = fVar.f52428i;
                        if (!z && Intrinsics.e(fVar.f52421a, productId) && fVar.b.f52274c.isSwitchItem() && ((fVar.f52427h || z2) && !StringsKt.T(overlayImageText))) {
                            int iIntValue = ((Number) eVar.b.invoke()).intValue();
                            if (z2) {
                                iIntValue++;
                            }
                            k0Var = new k0(new in.swiggy.android.widget.instamart.item.component.x0(overlayImageText, iIntValue, null));
                        }
                    }
                }
                k0Var = j0Var2;
            }
            if (k0Var instanceof k0) {
                observableField.f(new in.swiggy.android.commons.utils.l(((k0) k0Var).f52901a));
            } else if (k0Var.equals(j0Var)) {
                observableField.f(null);
            } else if (!k0Var.equals(j0Var2)) {
                androidx.work.impl.model.p.j();
                return;
            }
        }
        ObservableInt observableInt = this.P2;
        int i2 = observableInt.b;
        if (iVar instanceof in.swiggy.android.imCart.operations.d) {
            if (B4() && this.o != null) {
                in.swiggy.android.imCart.u uVar = this.H;
                if (uVar == null) {
                    Intrinsics.l("bxGyStateHandler");
                    throw null;
                }
                uVar.b(null, iVar);
            }
            observableInt.f(0);
            Variation variationP4 = p4();
            if (variationP4 != null) {
                W4(variationP4);
                c5(variationP4);
            }
        } else if (iVar instanceof in.swiggy.android.imCart.operations.e) {
            in.swiggy.android.imCart.operations.e eVar2 = (in.swiggy.android.imCart.operations.e) iVar;
            String str = eVar2.f52417a;
            IMProductWithAnalytics iMProductWithAnalytics3 = this.Z1;
            if (Intrinsics.e(str, (iMProductWithAnalytics3 == null || (item2 = iMProductWithAnalytics3.getItem()) == null) ? null : item2.getProductId())) {
                if (B4() && this.o != null) {
                    in.swiggy.android.imCart.u uVar2 = this.H;
                    if (uVar2 == null) {
                        Intrinsics.l("bxGyStateHandler");
                        throw null;
                    }
                    uVar2.b(null, iVar);
                }
                observableInt.f(observableInt.b - eVar2.f52419d);
                Variation variationP5 = p4();
                if (variationP5 != null) {
                    W4(variationP5);
                    c5(variationP5);
                }
            }
        } else if (iVar instanceof in.swiggy.android.imCart.operations.f) {
            in.swiggy.android.imCart.operations.f fVar2 = (in.swiggy.android.imCart.operations.f) iVar;
            String str2 = fVar2.f52421a;
            in.swiggy.android.imCart.data.l lVar = fVar2.b;
            IMProductWithAnalytics iMProductWithAnalytics4 = this.Z1;
            if (Intrinsics.e(str2, (iMProductWithAnalytics4 == null || (item = iMProductWithAnalytics4.getItem()) == null) ? null : item.getProductId())) {
                if (!B4() || this.o == null) {
                    observableInt.f(c4().A3(str2, ItemType.SPIN_COLLECTION_ITEM));
                } else {
                    observableInt.f(c4().W1(lVar.f52274c.getItemId(), lVar.f52274c.getSpinId(), ItemType.SPIN_COLLECTION_ITEM));
                }
                if (!fVar2.f52425f) {
                    Variation variation2 = lVar.f52274c;
                    Variation variation3 = this.h2;
                    if (!Intrinsics.e(variation3 != null ? variation3.getItemId() : null, variation2.getItemId())) {
                        this.h2 = variation2;
                        Object obj = g4().get();
                        obj.getClass();
                        ((in.swiggy.android.widget.instamart.item.kit.helpers.d) obj).g(variation2, null);
                        V4(variation2);
                        E4(variation2.getHealthTag(), variation2.getDefaultTag());
                    }
                    Variation variationP6 = p4();
                    if (variationP6 != null) {
                        W4(variationP6);
                        c5(variationP6);
                    }
                }
            }
        }
        f4().f52738a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.instamart.pdp.b(i2, observableInt.b)));
        LinkedHashSet<in.swiggy.android.mvvm.base.a> linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(u4());
        linkedHashSet.addAll(this.Y2);
        linkedHashSet.addAll(n4());
        for (in.swiggy.android.mvvm.base.a aVar : linkedHashSet) {
            if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
            }
        }
        T4(iVar);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new IMPdpItemViewModel$cartUpdated$2(this, iVar, null), 3);
        in.swiggy.android.imCart.e0 cart = h4().getCart();
        if (cart instanceof in.swiggy.android.imCart.c0) {
            this.k2 = !((in.swiggy.android.imCart.c0) cart).f52017a.b.isEmpty();
        }
        e5();
        M4();
    }

    public final ObservableArrayList n4() {
        return (ObservableArrayList) this.a3.getF87262a();
    }

    public final dagger.a o4() {
        dagger.a aVar = this.g1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("searchViewProvider");
        throw null;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.o3.f(false);
        this.p3.f(false);
        this.r3.f(null);
        W3(true);
        this.C3.f(null);
        this.E3 = false;
        ((in.swiggy.android.widget.instamart.item.kit.helpers.d) g4().get()).f();
        super.onCleared();
        u1 u1Var = this.j2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        releasePlayer();
        O4();
        this.o2.f(new Pair(null, 0));
        ObservableField observableField = this.n;
        in.swiggy.android.instamart_widgets.multivariant.viewmodel.f fVar = (in.swiggy.android.instamart_widgets.multivariant.viewmodel.f) observableField.b;
        if (fVar != null) {
            fVar.onRelease();
        }
        observableField.f(null);
        ObservableArrayList observableArrayList = this.u3;
        Iterator<T> it = observableArrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
        observableArrayList.clear();
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public final void onPlayerAvailable(com.google.android.exoplayer2.r rVar) {
        q0 q0Var = this.f2;
        if (q0Var != null) {
            q0Var.onPlayerAvailable(rVar);
        }
        if (this.f2 == null) {
            releasePlayer();
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:54:0x00da  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:? A[LOOP:4: B:52:0x00d4->B:80:?, LOOP_END, SYNTHETIC] */
    public final Variation p4() {
        InstamartProduct item;
        Iterator<T> it;
        Object next;
        Variation variation;
        Object next2;
        Object next3;
        Variation variation2;
        Variation variation3 = this.h2;
        if (variation3 != null) {
            return variation3;
        }
        IMProductWithAnalytics iMProductWithAnalytics = this.Z1;
        Object obj = null;
        if (iMProductWithAnalytics == null || (item = iMProductWithAnalytics.getItem()) == null) {
            return null;
        }
        in.swiggy.android.imCart.e0 cart = h4().getCart();
        if (cart instanceof in.swiggy.android.imCart.c0) {
            Iterator it2 = ((in.swiggy.android.imCart.c0) cart).f52017a.b.iterator();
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
                    } while (((Variation) next).getPrice().getFlashSalePrice() == null);
                    variation = (Variation) next;
                    if (variation == null) {
                        for (Object obj2 : item.getVariations()) {
                            if (((Variation) obj2).isListingVariant()) {
                                obj = obj2;
                                break;
                            }
                        }
                        variation = (Variation) obj;
                        if (variation == null) {
                            variation = (Variation) CollectionsKt.firstOrNull(item.getVariations());
                        }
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
                } while (((Variation) next).getPrice().getFlashSalePrice() == null);
                variation = (Variation) next;
                if (variation == null) {
                    while (r2.hasNext()) {
                        if (((Variation) obj2).isListingVariant()) {
                            obj = obj2;
                            break;
                        }
                    }
                    variation = (Variation) obj;
                    if (variation == null) {
                        variation = (Variation) CollectionsKt.firstOrNull(item.getVariations());
                    }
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
            } while (((Variation) next).getPrice().getFlashSalePrice() == null);
            variation = (Variation) next;
            if (variation == null) {
                while (r2.hasNext()) {
                    if (((Variation) obj2).isListingVariant()) {
                        obj = obj2;
                        break;
                    }
                }
                variation = (Variation) obj;
                if (variation == null) {
                    variation = (Variation) CollectionsKt.firstOrNull(item.getVariations());
                }
            }
        }
        this.h2 = variation;
        return variation;
    }

    public final String q4(StoreType storeType) {
        String str;
        String str2;
        in.swiggy.android.imCart.e0 cart = h4().getCart();
        if (!(cart instanceof in.swiggy.android.imCart.c0)) {
            return "";
        }
        if (storeType == StoreType.PRIMARY) {
            in.swiggy.android.instamart_base.store.l lVar = (in.swiggy.android.instamart_base.store.l) CollectionsKt.firstOrNull(((in.swiggy.android.imCart.c0) cart).f52017a.f52260a);
            return (lVar == null || (str2 = lVar.f54244a) == null) ? "" : str2;
        }
        in.swiggy.android.instamart_base.store.l lVar2 = (in.swiggy.android.instamart_base.store.l) CollectionsKt.W(1, ((in.swiggy.android.imCart.c0) cart).f52017a.f52260a);
        return (lVar2 == null || (str = lVar2.f54244a) == null) ? "" : str;
    }

    public final in.swiggy.android.instamart.repository.k r4() {
        in.swiggy.android.instamart.repository.k kVar = this.P;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("storeIdRepository");
        throw null;
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.b
    public final void releasePlayer() {
        q0 q0Var = this.f2;
        if (q0Var != null) {
            q0Var.releasePlayer();
        }
        V1();
    }

    public final String s4() {
        Variation variationP4 = p4();
        if (variationP4 == null) {
            return "";
        }
        FlashSalePrice flashSalePrice = variationP4.getPrice().getFlashSalePrice();
        if (flashSalePrice != null) {
            in.swiggy.android.imCart.listeners.k kVarC4 = c4();
            ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
            kVarC4.getClass();
            itemType.getClass();
            FlashSalePrice flashSalePrice2 = variationP4.getPrice().getFlashSalePrice();
            if (flashSalePrice2 == null || kVarC4.W1(variationP4.getItemId(), variationP4.getSpinId(), itemType) > flashSalePrice2.getRedemptionUnits()) {
                return flashSalePrice.getListingDescription();
            }
        }
        return variationP4.getPrice().getOffer().getDescription();
    }

    public final String t4() {
        Variation variationP4 = p4();
        return variationP4 != null ? androidx.camera.camera2.internal.l.i((int) in.swiggy.android.imCart.utils.a.d(variationP4, c4()), "₹") : "";
    }

    public final ObservableArrayList u4() {
        return (ObservableArrayList) this.X2.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    public final String v4() {
        String strN;
        Object next;
        in.swiggy.android.imCart.data.l lVar;
        in.swiggy.android.imCart.data.l lVar2;
        Variation variation;
        Variation variationP4 = p4();
        in.swiggy.android.imCart.e0 cart = h4().getCart();
        if (variationP4 != null) {
            strN = in.swiggy.android.dodineoutwidgets.di.a.n(variationP4);
            if (strN == null) {
                in.swiggy.android.imCart.c0 c0Var = cart instanceof in.swiggy.android.imCart.c0 ? (in.swiggy.android.imCart.c0) cart : null;
                if (c0Var == null) {
                    lVar = null;
                } else {
                    Iterator it = c0Var.f52017a.b.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        lVar2 = (in.swiggy.android.imCart.data.l) next;
                        if (Intrinsics.e(lVar2.f52274c.getItemId(), variationP4.getItemId())) {
                            break;
                        }
                    } while (!Intrinsics.e(lVar2.f52274c.getSpinId(), variationP4.getSpinId()));
                    lVar = (in.swiggy.android.imCart.data.l) next;
                }
                if (lVar == null || (variation = lVar.f52274c) == null) {
                    strN = null;
                } else {
                    strN = in.swiggy.android.dodineoutwidgets.di.a.n(variation);
                }
            }
        } else {
            strN = null;
        }
        if (strN != null) {
            return strN;
        }
        if (variationP4 == null) {
            return null;
        }
        return Uri.parse("swiggy://instamart/giftCustomize").buildUpon().appendQueryParameter("spinId", variationP4.getSpinId()).build().toString();
    }

    public void w4(boolean z) {
        this.p3.f(false);
        this.r3.f(null);
        this.o3.f(false);
        W3(false);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new IMPdpItemViewModel$handleErrorResponse$1(z, this, null), 3);
    }

    public final void x4(in.swiggy.android.tejas.f fVar, boolean z) {
        if (fVar instanceof in.swiggy.android.tejas.h) {
            y4((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c(), z);
        } else {
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return;
            }
            w4(false);
        }
        if (this.f52939h) {
            Boolean bool = (Boolean) this.U1.getF87262a();
            bool.getClass();
            Pair pair = new Pair("is_low_end_device", bool);
            Pair pair2 = new Pair("fullScreen", Boolean.valueOf(this.m3));
            Boolean bool2 = (Boolean) this.B.getF87262a();
            bool2.getClass();
            LinkedHashMap linkedHashMapI = kotlin.collections.p0.i(pair, pair2, new Pair("im_gd_enabled", bool2));
            in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(2, "browse_pdp", linkedHashMapI));
        }
    }

    public final void y4(in.swiggy.android.tejas.feature.listing.l lVar, boolean z) {
        Object obj;
        Object obj2;
        AnalyticsData analyticsData;
        String screenName;
        Object next;
        Object next2;
        int iD;
        String itemId;
        in.swiggy.android.tejas.im.configs.o oVarC;
        int iB;
        List listF;
        Object next3;
        Object next4;
        Variation variation;
        String spinId;
        Variation variation2;
        String itemId2;
        String strC;
        List items;
        CTA ctaB;
        String screenName2;
        this.Z2.f(true);
        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM4 = m4();
        if (aVarM4 != null) {
            aVarM4.f54831f.f(false);
        }
        in.swiggy.android.instamart_widgets.pdp.productdetailscta.a aVarM5 = m4();
        if (aVarM5 != null) {
            aVarM5.a();
        }
        ListingCardEntity listingCardEntity = (ListingCardEntity) CollectionsKt.W(0, lVar.i());
        Object data = listingCardEntity != null ? listingCardEntity.getData() : null;
        CardGrid cardGrid = data instanceof CardGrid ? (CardGrid) data : null;
        GridWidgetItem widgetItem = cardGrid != null ? cardGrid.getWidgetItem() : null;
        in.swiggy.android.tejas.commons.instamart.grid.models.a aVar = widgetItem instanceof in.swiggy.android.tejas.commons.instamart.grid.models.a ? (in.swiggy.android.tejas.commons.instamart.grid.models.a) widgetItem : null;
        ObservableField observableField = this.o4;
        String str = "";
        if (aVar == null || (ctaB = aVar.b()) == null) {
            observableField.f(null);
        } else {
            AnalyticsData analytics = ctaB.getAnalytics();
            if (analytics == null || (screenName2 = analytics.getScreenName()) == null) {
                screenName2 = "";
            }
            in.swiggy.android.listingkit.interfaces.k kVarI = I();
            in.swiggy.android.analytics.interfaces.a aVarK = k();
            ArrayList arrayList = this.Y1;
            Variation variationP4 = p4();
            i0 i0Var = new i0(screenName2, ctaB, kVarI, aVarK, arrayList, variationP4 != null ? variationP4.getItemId() : null, r4().f(StoreType.PRIMARY));
            observableField.f(i0Var);
            i0Var.n();
        }
        this.Q3 = aVar;
        IMProductWithAnalytics iMProductWithAnalytics = (aVar == null || (items = aVar.getItems()) == null) ? null : (IMProductWithAnalytics) CollectionsKt.W(0, items);
        this.o = aVar != null ? aVar.h() : null;
        String str2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY;
        if (iMProductWithAnalytics != null) {
            obj = "bl";
            this.Z1 = IMProductWithAnalytics.copy$default(iMProductWithAnalytics, null, null, this.a2, null, null, false, 59, null);
            if (this.h2 == null) {
                variation = null;
            } else {
                Iterator<T> it = iMProductWithAnalytics.getItem().getVariations().iterator();
                do {
                    if (!it.hasNext()) {
                        next4 = null;
                        break;
                    } else {
                        next4 = it.next();
                        spinId = ((Variation) next4).getSpinId();
                        variation2 = this.h2;
                    }
                } while (!Intrinsics.e(spinId, variation2 != null ? variation2.getSpinId() : null));
                variation = (Variation) next4;
            }
            if (variation != null) {
                this.h2 = variation;
            }
            P4(EventType.IMPRESSION, null);
            String str3 = this.K4;
            in.swiggy.android.apputils.usecase.a aVar2 = this.C;
            if (aVar2 == null) {
                Intrinsics.l("deeplinkAnalyticsUsecase");
                throw null;
            }
            ArrayList arrayList2 = this.Y1;
            HashMap map = this.X1;
            InstamartProduct item = iMProductWithAnalytics.getItem();
            String productId = item != null ? item.getProductId() : null;
            InstamartProduct item2 = iMProductWithAnalytics.getItem();
            Boolean boolValueOf = item2 != null ? Boolean.valueOf(item2.isAvailable()) : null;
            AnalyticsData analyticsData2 = iMProductWithAnalytics.getAnalyticsData();
            aVar2.c(str3, arrayList2, map, productId, boolValueOf, analyticsData2 != null ? analyticsData2.getContext() : null);
            Q4(0);
            Variation variationP5 = p4();
            if (variationP5 == null || (itemId2 = variationP5.getItemId()) == null) {
                itemId2 = "";
            }
            try {
                obj2 = "itemId";
                try {
                    Pair pair = new Pair(obj2, itemId2);
                    in.swiggy.android.instamart.repository.k kVarR4 = r4();
                    StoreType storeType = StoreType.PRIMARY;
                    String strF = kVarR4.f(storeType);
                    if (strF == null) {
                        strF = q4(storeType);
                    }
                    Pair pair2 = new Pair("storeId", strF);
                    in.swiggy.android.instamart.repository.k kVarR5 = r4();
                    StoreType storeType2 = StoreType.SECONDARY;
                    String strF2 = kVarR5.f(storeType2);
                    if (strF2 == null) {
                        strF2 = q4(storeType2);
                    }
                    strC = in.swiggy.android.tejas.commons.utils.a.a().c(kotlin.collections.p0.i(pair, pair2, new Pair("secondaryStoreId", strF2)));
                } catch (Exception e2) {
                    e = e2;
                    in.swiggy.android.commons.utils.w.g(e.getMessage());
                    strC = null;
                }
            } catch (Exception e3) {
                e = e3;
                obj2 = "itemId";
            }
            HashMap map2 = new HashMap();
            ArrayList arrayList3 = this.Y1;
            if (arrayList3 != null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                str2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY;
                x0.w(aVar3, arrayList3, map2, str2);
            } else {
                str2 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY;
            }
            map2.put(obj, "IM");
            in.swiggy.android.analytics.gtm.c cVarS = k().s("store-item-view-instamart", "impression-share-button", "-", 9999, strC, map2);
            if (cVarS != null) {
                k().a(cVarS);
            }
        } else {
            obj = "bl";
            obj2 = "itemId";
        }
        if (this.N4 && ((h4().G() == null || z) && (listF = lVar.f()) != null && !listF.isEmpty())) {
            Iterator it2 = listF.iterator();
            do {
                if (!it2.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it2.next();
            } while (!(((HomeConfig) next3) instanceof in.swiggy.android.tejas.im.configs.i));
            in.swiggy.android.tejas.im.configs.i iVar = next3 instanceof in.swiggy.android.tejas.im.configs.i ? (in.swiggy.android.tejas.im.configs.i) next3 : null;
            dagger.a aVar4 = this.U;
            if (aVar4 == null) {
                Intrinsics.l("instamartPageUseCase");
                throw null;
            }
            ((in.swiggy.android.imCart.utils.b) aVar4.get()).b(iVar, (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) i4()).f85010f.getValue(), "store-item-view-instamart");
            dagger.a aVar5 = this.U;
            if (aVar5 == null) {
                Intrinsics.l("instamartPageUseCase");
                throw null;
            }
            ((in.swiggy.android.imCart.utils.b) aVar5.get()).c(iVar != null ? iVar.j() : null);
        }
        this.P3 = null;
        this.k4 = false;
        List listF2 = lVar.f();
        if (listF2 != null && !listF2.isEmpty()) {
            List list = listF2;
            Iterator it3 = list.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!(((HomeConfig) next) instanceof in.swiggy.android.tejas.im.configs.f));
            in.swiggy.android.tejas.im.configs.f fVar = next instanceof in.swiggy.android.tejas.im.configs.f ? (in.swiggy.android.tejas.im.configs.f) next : null;
            Iterator it4 = list.iterator();
            do {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
            } while (!(((HomeConfig) next2) instanceof in.swiggy.android.tejas.im.configs.j));
            in.swiggy.android.tejas.im.configs.j jVar = next2 instanceof in.swiggy.android.tejas.im.configs.j ? (in.swiggy.android.tejas.im.configs.j) next2 : null;
            this.P3 = jVar != null ? jVar.b() : null;
            if (fVar != null && (iB = fVar.b()) >= 0) {
                this.Y3.f(iB);
            }
            if (fVar != null && (oVarC = fVar.c()) != null) {
                this.k4 = true;
                this.j4 = oVarC.a();
                N4();
                this.m4.f("IM-Assets/StripEdge.png");
                this.n4.f("#DEF0FF");
            }
            if (fVar != null && (iD = fVar.d()) > 0) {
                this.Z3 = iD - 1;
                this.g4.f(true);
                SharedPreferences sharedPreferences = this.t;
                if (sharedPreferences == null) {
                    Intrinsics.l("sharedPreferences");
                    throw null;
                }
                int iIntValue = Integer.valueOf(sharedPreferences.getInt("view_similar_count", 0)).intValue();
                boolean z2 = !in.swiggy.android.menupage.fragment.g.b && iIntValue < 3;
                if (z2) {
                    com.facebook.appevents.internal.e.P(sharedPreferences, "view_similar_count", Integer.valueOf(iIntValue + 1));
                    in.swiggy.android.menupage.fragment.g.b = true;
                }
                this.e4.f(z2);
                HashMap map3 = new HashMap();
                ArrayList arrayList4 = this.Y1;
                if (arrayList4 != null) {
                    x0.w(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE, arrayList4, map3, str2);
                }
                map3.put(obj, "IM");
                Variation variationP6 = p4();
                if (variationP6 == null || (itemId = variationP6.getItemId()) == null) {
                    itemId = "";
                }
                map3.put(obj2, itemId);
                in.swiggy.android.analytics.gtm.c cVarV = k().v(9999, "store-item-view-instamart", "impression-view-similar", "-", map3);
                if (cVarV != null) {
                    k().a(cVarV);
                }
            }
        }
        this.O3 = lVar;
        this.p4 = true;
        if (C4()) {
            Z4(lVar);
        }
        in.swiggy.android.widget.instamart.item.kit.helpers.d dVar = (in.swiggy.android.widget.instamart.item.kit.helpers.d) g4().get();
        Object obj3 = g4().get();
        obj3.getClass();
        in.swiggy.android.widget.instamart.item.kit.helpers.d dVar2 = (in.swiggy.android.widget.instamart.item.kit.helpers.d) obj3;
        IMProductWithAnalytics iMProductWithAnalytics2 = this.Z1;
        InstamartProduct item3 = iMProductWithAnalytics2 != null ? iMProductWithAnalytics2.getItem() : null;
        IMProductWithAnalytics iMProductWithAnalytics3 = this.Z1;
        if (iMProductWithAnalytics3 != null && (analyticsData = iMProductWithAnalytics3.getAnalyticsData()) != null && (screenName = analyticsData.getScreenName()) != null) {
            str = screenName;
        }
        dVar2.d(item3, str, null);
        if (!this.N4 || this.b2 == null) {
            dVar.getClass();
            dVar.g(this.h2, null);
        }
        this.N4 = false;
    }

    public final void z4(Variation variation) {
        String selectedMultiVariantText;
        InstamartProduct item;
        ItemCustomization itemCustomization;
        if (B4() && this.o != null) {
            this.h2 = variation;
            if (variation != null) {
                ((ObservableField) this.q4.getF87262a()).f(new in.swiggy.android.dls.imageloading.e(in.swiggy.android.instamart.utils.b.f(variation), (in.swiggy.android.dls.imageloading.h) this.z4.getF87262a(), (in.swiggy.android.dls.imageloading.g) this.A4.getF87262a()));
            }
            in.swiggy.android.tejas.commons.feature.c cVar = this.o;
            if (cVar == null || (selectedMultiVariantText = cVar.getSelectedMultiVariantText()) == null) {
                selectedMultiVariantText = "";
            }
            IMProductWithAnalytics iMProductWithAnalytics = this.Z1;
            this.G2.f(((iMProductWithAnalytics == null || (item = iMProductWithAnalytics.getItem()) == null || (itemCustomization = item.getItemCustomization()) == null) ? null : itemCustomization.getItemType()) != CustomizationItemType.DIGITAL_GIFT_CARD ? selectedMultiVariantText : "");
            this.H2.f(selectedMultiVariantText);
        }
        U4();
    }
}
