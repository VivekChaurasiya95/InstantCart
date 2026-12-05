package in.swiggy.android.menu.header;

import android.content.SharedPreferences;
import android.graphics.Color;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.listing.help.HelpCardWidget;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.feature.menu.pockethero.MenuHeaderLottie;
import in.swiggy.android.tejas.commons.feature.menu.reviews.model.ReviewSummary;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.FastestOutletViewType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBackgroundOverlay;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a {
    public in.swiggy.android.menu.impl.a A;
    public final ObservableBoolean A0;
    public final ObservableBoolean A1;
    public final Lazy A2;
    public in.swiggy.android.apputils.configurablerating.b B;
    public final Lazy B2;
    public IMroCartService C;
    public final ObservableField C0;
    public final ObservableBoolean C1;
    public final Lazy C2;
    public IFeatureFlags D;
    public final Lazy D2;
    public in.swiggy.android.menucommons.intefaces.a E;
    public final Lazy E2;
    public in.swiggy.android.cappingsdk.b F;
    public int F2;
    public dagger.a G;
    public final f0 G2;
    public dagger.a H;
    public final f0 H2;
    public o0 I;
    public final e0 I2;
    public final ObservableField J;
    public final b J2;
    public final ObservableBoolean K;
    public final f0 K2;
    public final ObservableField L;
    public final in.swiggy.android.feature.search.u L2;
    public final ObservableField M;
    public final ObservableInt N;
    public final ObservableBoolean O;
    public final ObservableField P;
    public final ObservableInt Q;
    public boolean R;
    public final boolean S;
    public final ObservableBoolean T;
    public final ObservableBoolean T1;
    public final ObservableInt U;
    public final ObservableField U1;
    public final ObservableBoolean V;
    public final int V1;
    public final ObservableBoolean W;
    public final ObservableBoolean W1;
    public final ObservableBoolean X;
    public final ObservableBoolean X1;
    public final ObservableField Y;
    public final ObservableInt Y1;
    public final ObservableInt Z;
    public boolean Z1;
    public final ObservableField a2;
    public final boolean b2;
    public final ObservableInt c0;
    public final ObservableBoolean c1;
    public boolean c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AnalyticsData f55876d;
    public final boolean d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RestaurantEntity f55877e;
    public final ObservableField e1;
    public final ObservableInt e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f55878f;
    public final boolean f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WidgetVariant f55879g;
    public final ObservableInt g1;
    public final ObservableInt g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.grouporder.m f55880h;
    public final ObservableField h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.grouporder.a f55881i;
    public final ObservableBoolean i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.grouporder.analytics.a f55882j;
    public final ObservableBoolean j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final FlowContext f55883k;
    public final ObservableField k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Restaurant f55884l;
    public final Lazy l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public MenuHeaderViewModelV4$MenuHeaderActions f55885m;
    public final ObservableInt m2;
    public in.swiggy.android.mvvm.services.k n;
    public final ObservableField n2;
    public in.swiggy.android.analytics.interfaces.a o;
    public final ObservableField o2;
    public in.swiggy.android.repositories.interfaces.b p;
    public boolean p0;
    public final ObservableInt p1;
    public final ObservableBoolean p2;
    public SharedPreferences q;
    public final Lazy q2;
    public in.swiggy.android.repositories.saveablecontexts.d r;
    public final ObservableBoolean r2;
    public in.swiggy.android.listingkit.handlers.a s;
    public final ObservableBoolean s2;
    public h1 t;
    public final ObservableField t2;
    public in.swiggy.android.repositories.interfaces.a u;
    public final ObservableField u2;
    public in.swiggy.android.commons.utils.contextservice.c v;
    public final Lazy v2;
    public dagger.b w;
    public final e0 w2;
    public in.swiggy.android.widget.restaurant.commons.services.i x;
    public final ObservableBoolean x1;
    public final e0 x2;
    public dagger.b y;
    public final ObservableBoolean y1;
    public final Lazy y2;
    public dagger.b z;
    public final in.swiggy.android.dash.timeline.list.viewModel.a z2;

    /* JADX WARN: Code duplicated, block: B:33:0x0176  */
    /* JADX WARN: Type inference failed for: r1v37, types: [in.swiggy.android.menu.header.f0] */
    /* JADX WARN: Type inference failed for: r1v38, types: [in.swiggy.android.menu.header.f0] */
    /* JADX WARN: Type inference failed for: r1v41, types: [in.swiggy.android.menu.header.f0] */
    public h0(AnalyticsData analyticsData, RestaurantEntity restaurantEntity, io.reactivex.internal.disposables.a aVar, WidgetVariant widgetVariant, in.swiggy.grouporder.m mVar, in.swiggy.grouporder.a aVar2, in.swiggy.grouporder.analytics.a aVar3, FlowContext flowContext) {
        boolean z;
        String title;
        TextMessage message;
        String text;
        restaurantEntity.getClass();
        aVar.getClass();
        widgetVariant.getClass();
        mVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.f55876d = analyticsData;
        this.f55877e = restaurantEntity;
        this.f55878f = aVar;
        this.f55879g = widgetVariant;
        this.f55880h = mVar;
        this.f55881i = aVar2;
        this.f55882j = aVar3;
        this.f55883k = flowContext;
        Restaurant data = restaurantEntity.getData();
        this.f55884l = data;
        this.f55885m = MenuHeaderViewModelV4$MenuHeaderActions.INVALID;
        final int i2 = 0;
        this.J = new ObservableField(0);
        this.K = new ObservableBoolean(false);
        this.L = new ObservableField("");
        this.M = new ObservableField("");
        this.N = new ObservableInt();
        this.O = new ObservableBoolean(false);
        this.P = new ObservableField("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/menu_header_rain_animation.lottie");
        int i3 = 8;
        this.Q = new ObservableInt(8);
        OrderabilityCommunication orderabilityCommunication = data.orderabilityCommunication;
        final int i4 = 1;
        this.S = (orderabilityCommunication == null || (message = orderabilityCommunication.getMessage()) == null || (text = message.getText()) == null || text.length() <= 0) ? false : true;
        this.T = new ObservableBoolean(false);
        this.U = new ObservableInt();
        this.V = new ObservableBoolean(false);
        this.W = new ObservableBoolean(true);
        this.X = new ObservableBoolean(false);
        this.Y = new ObservableField();
        this.Z = new ObservableInt();
        this.c0 = new ObservableInt(-1);
        this.A0 = new ObservableBoolean(false);
        this.C0 = new ObservableField();
        this.c1 = new ObservableBoolean(false);
        this.e1 = new ObservableField("");
        this.g1 = new ObservableInt();
        this.p1 = new ObservableInt();
        this.x1 = new ObservableBoolean(false);
        this.y1 = new ObservableBoolean(false);
        this.A1 = new ObservableBoolean(false);
        this.C1 = new ObservableBoolean(false);
        this.T1 = new ObservableBoolean(false);
        this.U1 = new ObservableField();
        this.V1 = 50;
        this.W1 = new ObservableBoolean(false);
        this.X1 = new ObservableBoolean(false);
        this.Y1 = new ObservableInt(30);
        this.Z1 = true;
        this.a2 = new ObservableField();
        HelpCardWidget helpCardWidget = data.helpCard;
        this.b2 = ((helpCardWidget == null || (title = helpCardWidget.getTitle()) == null) ? "" : title).length() > 0;
        ReviewSummary reviewSummary = data.reviewSummary;
        if (com.google.android.play.core.appupdate.b.z0(reviewSummary != null ? reviewSummary.getReviewSummaryTitle() : null)) {
            ReviewSummary reviewSummary2 = data.reviewSummary;
            if (com.google.android.play.core.appupdate.b.z0(reviewSummary2 != null ? reviewSummary2.getReviewSummaryText() : null)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        this.d2 = z;
        this.e2 = new ObservableInt(8);
        this.f2 = data.p();
        this.g2 = new ObservableInt();
        this.h2 = new ObservableField();
        this.i2 = new ObservableBoolean(false);
        this.j2 = new ObservableBoolean(false);
        this.k2 = new ObservableField();
        this.l2 = LazyKt.lazy(new e0(this, i2));
        this.m2 = new ObservableInt();
        this.n2 = new ObservableField(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        this.o2 = new ObservableField();
        this.p2 = new ObservableBoolean(false);
        this.q2 = LazyKt.lazy(new e0(this, 10));
        this.r2 = new ObservableBoolean(false);
        this.s2 = new ObservableBoolean(false);
        this.t2 = new ObservableField("");
        this.u2 = new ObservableField(Integer.valueOf(com.bumptech.glide.d.Q()));
        this.v2 = LazyKt.lazy(new e0(this, 11));
        this.w2 = new e0(this, i4);
        final int i5 = 2;
        this.x2 = new e0(this, i5);
        this.y2 = LazyKt.lazy(new e0(this, 3));
        int i6 = 4;
        this.z2 = new in.swiggy.android.dash.timeline.list.viewModel.a(this, i6);
        this.A2 = LazyKt.lazy(new e0(this, i6));
        this.B2 = LazyKt.lazy(new e0(this, 5));
        this.C2 = LazyKt.lazy(new e0(this, 6));
        this.D2 = LazyKt.lazy(new e0(this, 7));
        this.E2 = LazyKt.lazy(new e0(this, i3));
        this.G2 = new Function1(this) { // from class: in.swiggy.android.menu.header.f0
            public final /* synthetic */ h0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = i2;
                h0 h0Var = this.b;
                switch (i7) {
                    case 0:
                        h0Var.F2 = ((Integer) obj).intValue();
                        h0Var.W.f(false);
                        h0Var.X.f(true);
                        return Unit.f87273a;
                    case 1:
                        int iIntValue = ((Integer) obj).intValue();
                        h0Var.X.f(false);
                        h0Var.U3().h(h0Var.F2, iIntValue, h0Var.f55879g == WidgetVariant.VARIANT_V3_BRAND_PAGES);
                        ObservableBoolean observableBoolean = h0Var.c1;
                        in.swiggy.android.repositories.saveablecontexts.d dVar = h0Var.r;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        int i8 = dVar.f62840i;
                        if (i8 >= 3 || observableBoolean.b || !h0Var.V.b) {
                            h0Var.a4();
                        } else {
                            if (dVar == null) {
                                Intrinsics.l("restaurantsContext");
                                throw null;
                            }
                            dVar.f62840i = i8 + 1;
                            dVar.f();
                            h0Var.U3().k(false);
                            h0Var.e1.f("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/drag_finger.lottie");
                            h0Var.g1.f(h0Var.X3().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                            h0Var.p1.f(h0Var.X3().n(in.swiggy.android.commonsui.ui.g.dimen_80dp));
                            observableBoolean.f(true);
                        }
                        return Unit.f87273a;
                    default:
                        h0Var.U3().o(((Boolean) obj).booleanValue());
                        return Unit.f87273a;
                }
            }
        };
        this.H2 = new Function1(this) { // from class: in.swiggy.android.menu.header.f0
            public final /* synthetic */ h0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = i4;
                h0 h0Var = this.b;
                switch (i7) {
                    case 0:
                        h0Var.F2 = ((Integer) obj).intValue();
                        h0Var.W.f(false);
                        h0Var.X.f(true);
                        return Unit.f87273a;
                    case 1:
                        int iIntValue = ((Integer) obj).intValue();
                        h0Var.X.f(false);
                        h0Var.U3().h(h0Var.F2, iIntValue, h0Var.f55879g == WidgetVariant.VARIANT_V3_BRAND_PAGES);
                        ObservableBoolean observableBoolean = h0Var.c1;
                        in.swiggy.android.repositories.saveablecontexts.d dVar = h0Var.r;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        int i8 = dVar.f62840i;
                        if (i8 >= 3 || observableBoolean.b || !h0Var.V.b) {
                            h0Var.a4();
                        } else {
                            if (dVar == null) {
                                Intrinsics.l("restaurantsContext");
                                throw null;
                            }
                            dVar.f62840i = i8 + 1;
                            dVar.f();
                            h0Var.U3().k(false);
                            h0Var.e1.f("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/drag_finger.lottie");
                            h0Var.g1.f(h0Var.X3().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                            h0Var.p1.f(h0Var.X3().n(in.swiggy.android.commonsui.ui.g.dimen_80dp));
                            observableBoolean.f(true);
                        }
                        return Unit.f87273a;
                    default:
                        h0Var.U3().o(((Boolean) obj).booleanValue());
                        return Unit.f87273a;
                }
            }
        };
        this.I2 = new e0(this, 9);
        this.J2 = new b(this, 1);
        this.K2 = new Function1(this) { // from class: in.swiggy.android.menu.header.f0
            public final /* synthetic */ h0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i7 = i5;
                h0 h0Var = this.b;
                switch (i7) {
                    case 0:
                        h0Var.F2 = ((Integer) obj).intValue();
                        h0Var.W.f(false);
                        h0Var.X.f(true);
                        return Unit.f87273a;
                    case 1:
                        int iIntValue = ((Integer) obj).intValue();
                        h0Var.X.f(false);
                        h0Var.U3().h(h0Var.F2, iIntValue, h0Var.f55879g == WidgetVariant.VARIANT_V3_BRAND_PAGES);
                        ObservableBoolean observableBoolean = h0Var.c1;
                        in.swiggy.android.repositories.saveablecontexts.d dVar = h0Var.r;
                        if (dVar == null) {
                            Intrinsics.l("restaurantsContext");
                            throw null;
                        }
                        int i8 = dVar.f62840i;
                        if (i8 >= 3 || observableBoolean.b || !h0Var.V.b) {
                            h0Var.a4();
                        } else {
                            if (dVar == null) {
                                Intrinsics.l("restaurantsContext");
                                throw null;
                            }
                            dVar.f62840i = i8 + 1;
                            dVar.f();
                            h0Var.U3().k(false);
                            h0Var.e1.f("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/drag_finger.lottie");
                            h0Var.g1.f(h0Var.X3().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
                            h0Var.p1.f(h0Var.X3().n(in.swiggy.android.commonsui.ui.g.dimen_80dp));
                            observableBoolean.f(true);
                        }
                        return Unit.f87273a;
                    default:
                        h0Var.U3().o(((Boolean) obj).booleanValue());
                        return Unit.f87273a;
                }
            }
        };
        this.L2 = new in.swiggy.android.feature.search.u(this, i4);
    }

    public final int R3(boolean z) {
        if (z) {
            return X3().n(in.swiggy.android.commonsui.ui.g.dimen_0dp);
        }
        return !((t) this.A2.getF87262a()).v.b ? X3().n(in.swiggy.android.dls.h.spacing_medium) : X3().n(in.swiggy.android.commonsui.ui.g.dimen_18dp);
    }

    public final in.swiggy.android.commons.utils.contextservice.c S3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.v;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.commonsui.ui.view.h T3(LinearGradientWithOrientation linearGradientWithOrientation) {
        String str = this.f55884l.backgroundImage;
        int i2 = 0;
        boolean z = str == null || str.length() == 0;
        List colors = linearGradientWithOrientation.getColors();
        ArrayList arrayList = new ArrayList();
        for (Object obj : colors) {
            if (com.google.android.play.core.appupdate.b.z0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.b0.q(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(in.swiggy.android.instamart_widgets.di.b.V((String) it.next(), 0)));
        }
        ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(arrayList2, 10));
        for (Object obj2 : arrayList2) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                kotlin.collections.a0.p();
                throw null;
            }
            int iIntValue = ((Number) obj2).intValue();
            if (!z && (i2 == 0 || i2 == 1)) {
                iIntValue = Color.argb((int) (Color.alpha(iIntValue) * in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue));
            }
            arrayList3.add(Integer.valueOf(iIntValue));
            i2 = i3;
        }
        return new in.swiggy.android.commonsui.ui.view.h(linearGradientWithOrientation.getGradientDirection(), new float[]{in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0.65f, 0.84f, 1.0f}, CollectionsKt.D0(arrayList3));
    }

    public final in.swiggy.android.menu.impl.a U3() {
        in.swiggy.android.menu.impl.a aVar = this.A;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("menuClickNavigationService");
        throw null;
    }

    public final a0 V3() {
        return (a0) this.C2.getF87262a();
    }

    public final o0 W3() {
        o0 o0Var = this.I;
        if (o0Var != null) {
            return o0Var;
        }
        Intrinsics.l("menuOrderabilityCommViewModel");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k X3() {
        in.swiggy.android.mvvm.services.k kVar = this.n;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final d0 Y3() {
        return (d0) this.E2.getF87262a();
    }

    public final void Z3() {
        String str;
        Restaurant restaurant = this.f55884l;
        boolean zQ = restaurant.q();
        ObservableField observableField = this.Y;
        if (!zQ || (str = restaurant.brandHeaderText) == null || str.length() == 0) {
            observableField.f("");
            return;
        }
        this.C0.f(Float.valueOf(X3().n(in.swiggy.android.commonsui.ui.g.dimen_16dp)));
        observableField.f(restaurant.brandHeaderText);
        this.V.f(true);
        if (Intrinsics.e(this.e1.b, "https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/drag_finger.lottie")) {
            a4();
        }
    }

    public final void a4() {
        this.p1.f(X3().n(in.swiggy.android.commonsui.ui.g.dimen_32dp));
        this.e1.f("https://media-assets.swiggy.com/android/static-assets/others/lottie-migration/pull_down_arrow.lottie");
        this.g1.f(X3().n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
        this.x1.f(true);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0233  */
    /* JADX WARN: Code duplicated, block: B:103:0x023f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0243  */
    /* JADX WARN: Code duplicated, block: B:109:0x024f  */
    /* JADX WARN: Code duplicated, block: B:112:0x025b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0265  */
    /* JADX WARN: Code duplicated, block: B:118:0x026f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0282  */
    /* JADX WARN: Code duplicated, block: B:126:0x0287 A[EDGE_INSN: B:126:0x0287->B:128:0x029b BREAK  A[LOOP:1: B:116:0x0269->B:316:?]] */
    /* JADX WARN: Code duplicated, block: B:165:0x030e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:314:0x0296 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x027c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:316:? A[LOOP:1: B:116:0x0269->B:316:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0118  */
    /* JADX WARN: Code duplicated, block: B:55:0x011f  */
    /* JADX WARN: Code duplicated, block: B:57:0x0128  */
    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    /* JADX WARN: Code duplicated, block: B:60:0x0135  */
    /* JADX WARN: Code duplicated, block: B:87:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:98:0x022f  */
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
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() throws Throwable {
        WidgetVariant widgetVariant;
        String str;
        ObservableField observableField;
        ObservableBoolean observableBoolean;
        OrderabilityCommunication orderabilityCommunication;
        RestaurantBackgroundOverlay restaurantBackgroundOverlay;
        List colors;
        List list;
        Iterator it;
        RestaurantBackgroundOverlay restaurantBackgroundOverlay2;
        LinearGradientWithOrientation linearGradientWithOrientationA;
        List colors2;
        String strC;
        LinearGradientWithOrientation linearGradientWithOrientationA2;
        boolean z;
        Throwable th;
        in.swiggy.android.cappingsdk.a aVar;
        String name;
        OrderabilityCommunication orderabilityCommunication2;
        TextMessage title;
        FastestOutletViewType fastestOutletViewType;
        boolean z2;
        String str2;
        in.swiggy.grouporder.data.config.m0 m0Var;
        boolean z3;
        boolean z4 = this.r2.b;
        Restaurant restaurant = this.f55884l;
        ObservableField observableField2 = this.J;
        ObservableBoolean observableBoolean2 = this.K;
        if (z4) {
            observableBoolean2.f(false);
            observableField2.f(Integer.valueOf(R3(false)));
        } else {
            SwiggyOneInfo swiggyOneInfo = restaurant.swiggyOneInfo;
            if (swiggyOneInfo == null) {
                z3 = false;
            } else {
                String nonSwiggyOneFreedelMessage = swiggyOneInfo.getNonSwiggyOneFreedelMessage();
                if (nonSwiggyOneFreedelMessage == null) {
                    nonSwiggyOneFreedelMessage = "";
                }
                if (!com.google.android.play.core.appupdate.b.z0(nonSwiggyOneFreedelMessage)) {
                    String freeDelMessage = swiggyOneInfo.getFreeDelMessage();
                    if (freeDelMessage == null) {
                        freeDelMessage = "";
                    }
                    if (!com.google.android.play.core.appupdate.b.z0(freeDelMessage)) {
                        String exclusiveOfferMessage = swiggyOneInfo.getExclusiveOfferMessage();
                        if (exclusiveOfferMessage == null) {
                            exclusiveOfferMessage = "";
                        }
                        if (!com.google.android.play.core.appupdate.b.z0(exclusiveOfferMessage) && swiggyOneInfo.getLogoCtx() == null) {
                            z3 = false;
                        }
                    }
                }
                z3 = true;
            }
            observableBoolean2.f(z3);
            observableField2.f(Integer.valueOf(R3(z3)));
        }
        String str3 = restaurant.contentDescription;
        if (str3 == null) {
            str3 = "";
        }
        this.L.f(str3);
        V3().w.f(false);
        in.swiggy.grouporder.m mVar = this.f55880h;
        boolean zB = mVar.b();
        int i2 = 2;
        ObservableBoolean observableBoolean3 = this.s2;
        WidgetVariant widgetVariant2 = this.f55879g;
        ObservableInt observableInt = this.U;
        if (zB && restaurant.q() && Intrinsics.e(restaurant.hideGroupOrder, Boolean.FALSE)) {
            in.swiggy.android.repositories.interfaces.a aVar2 = this.u;
            if (aVar2 == null) {
                Intrinsics.l(LogSubCategory.Action.USER);
                throw null;
            }
            if (!((in.swiggy.android.repositories.saveablecontexts.f) aVar2).T() || restaurant.menuType == MenuType.HOMESTYLE_FOOD) {
                observableBoolean3.f(false);
                widgetVariant = WidgetVariant.VARIANT_V3_BRAND_PAGES;
                if (widgetVariant2 != widgetVariant) {
                    str = restaurant.backgroundImage;
                    observableField = this.h2;
                    observableBoolean = this.j2;
                    if (str == null) {
                        orderabilityCommunication = restaurant.orderabilityCommunication;
                        if (orderabilityCommunication != null) {
                            restaurantBackgroundOverlay = restaurant.restaurantBackgroundOverlay;
                            if (restaurantBackgroundOverlay != null) {
                                colors = EmptyList.f87280a;
                            } else {
                                colors = EmptyList.f87280a;
                            }
                            colors.getClass();
                            list = colors;
                            if (!(list instanceof Collection)) {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (((String) it.next()).length() != 0) {
                                            if (colors.size() >= 2) {
                                                restaurantBackgroundOverlay2 = restaurant.restaurantBackgroundOverlay;
                                                if (restaurantBackgroundOverlay2 == null) {
                                                    break;
                                                }
                                                observableField.f(T3(restaurantBackgroundOverlay2.getLinearGradient()));
                                                observableBoolean.f(true);
                                                break;
                                            }
                                        }
                                    }
                                    observableInt.f(in.swiggy.android.menu.d.gradient_menu_header_v4);
                                    break;
                                }
                            }
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((String) it.next()).length() != 0) {
                                        if (colors.size() >= 2) {
                                            restaurantBackgroundOverlay2 = restaurant.restaurantBackgroundOverlay;
                                            if (restaurantBackgroundOverlay2 == null) {
                                                break;
                                            }
                                            observableField.f(T3(restaurantBackgroundOverlay2.getLinearGradient()));
                                            observableBoolean.f(true);
                                            break;
                                        }
                                    }
                                }
                                observableInt.f(in.swiggy.android.menu.d.gradient_menu_header_v4);
                                break;
                            }
                        }
                        restaurantBackgroundOverlay = restaurant.restaurantBackgroundOverlay;
                        if (restaurantBackgroundOverlay != null) {
                            colors = EmptyList.f87280a;
                        } else {
                            colors = EmptyList.f87280a;
                        }
                        colors.getClass();
                        list = colors;
                        if (!(list instanceof Collection)) {
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((String) it.next()).length() != 0) {
                                        if (colors.size() >= 2) {
                                            restaurantBackgroundOverlay2 = restaurant.restaurantBackgroundOverlay;
                                            if (restaurantBackgroundOverlay2 == null) {
                                                break;
                                            }
                                            observableField.f(T3(restaurantBackgroundOverlay2.getLinearGradient()));
                                            observableBoolean.f(true);
                                            break;
                                        }
                                    }
                                }
                                observableInt.f(in.swiggy.android.menu.d.gradient_menu_header_v4);
                                break;
                            }
                        }
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((String) it.next()).length() != 0) {
                                    if (colors.size() >= 2) {
                                        restaurantBackgroundOverlay2 = restaurant.restaurantBackgroundOverlay;
                                        if (restaurantBackgroundOverlay2 == null) {
                                            break;
                                        }
                                        observableField.f(T3(restaurantBackgroundOverlay2.getLinearGradient()));
                                        observableBoolean.f(true);
                                        break;
                                    }
                                }
                            }
                            observableInt.f(in.swiggy.android.menu.d.gradient_menu_header_v4);
                            break;
                        }
                    }
                    orderabilityCommunication = restaurant.orderabilityCommunication;
                    if (orderabilityCommunication != null) {
                        restaurantBackgroundOverlay = restaurant.restaurantBackgroundOverlay;
                        if (restaurantBackgroundOverlay != null) {
                            colors = EmptyList.f87280a;
                        } else {
                            colors = EmptyList.f87280a;
                        }
                        colors.getClass();
                        list = colors;
                        if (!(list instanceof Collection)) {
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (((String) it.next()).length() != 0) {
                                        if (colors.size() >= 2) {
                                            restaurantBackgroundOverlay2 = restaurant.restaurantBackgroundOverlay;
                                            if (restaurantBackgroundOverlay2 == null) {
                                                break;
                                            }
                                            observableField.f(T3(restaurantBackgroundOverlay2.getLinearGradient()));
                                            observableBoolean.f(true);
                                            break;
                                        }
                                    }
                                }
                                observableInt.f(in.swiggy.android.menu.d.gradient_menu_header_v4);
                                break;
                            }
                        }
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((String) it.next()).length() != 0) {
                                    if (colors.size() >= 2) {
                                        restaurantBackgroundOverlay2 = restaurant.restaurantBackgroundOverlay;
                                        if (restaurantBackgroundOverlay2 == null) {
                                            break;
                                        }
                                        observableField.f(T3(restaurantBackgroundOverlay2.getLinearGradient()));
                                        observableBoolean.f(true);
                                        break;
                                    }
                                }
                            }
                            observableInt.f(in.swiggy.android.menu.d.gradient_menu_header_v4);
                            break;
                        }
                    }
                    restaurantBackgroundOverlay = restaurant.restaurantBackgroundOverlay;
                    if (restaurantBackgroundOverlay != null) {
                        colors = EmptyList.f87280a;
                    } else {
                        colors = EmptyList.f87280a;
                    }
                    colors.getClass();
                    list = colors;
                    if (!(list instanceof Collection)) {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((String) it.next()).length() != 0) {
                                    if (colors.size() >= 2) {
                                        restaurantBackgroundOverlay2 = restaurant.restaurantBackgroundOverlay;
                                        if (restaurantBackgroundOverlay2 == null) {
                                            break;
                                        }
                                        observableField.f(T3(restaurantBackgroundOverlay2.getLinearGradient()));
                                        observableBoolean.f(true);
                                        break;
                                    }
                                }
                            }
                            observableInt.f(in.swiggy.android.menu.d.gradient_menu_header_v4);
                            break;
                        }
                    }
                    it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((String) it.next()).length() != 0) {
                                if (colors.size() >= 2) {
                                    restaurantBackgroundOverlay2 = restaurant.restaurantBackgroundOverlay;
                                    if (restaurantBackgroundOverlay2 == null) {
                                        break;
                                    }
                                    observableField.f(T3(restaurantBackgroundOverlay2.getLinearGradient()));
                                    observableBoolean.f(true);
                                    break;
                                }
                            }
                        }
                        observableInt.f(in.swiggy.android.menu.d.gradient_menu_header_v4);
                        break;
                    }
                }
                this.R = true;
                this.c0.f(2);
                if (widgetVariant2 == widgetVariant) {
                    z = true;
                } else {
                    z = false;
                }
                this.A0.f(z);
                Z3();
            } else {
                observableInt.f(in.swiggy.android.dls.g.violet2);
                SharedPreferences sharedPreferences = mVar.f84530f;
                com.facebook.appevents.internal.e.P(sharedPreferences, "group_cart_menu_header_ftue", String.valueOf(com.facebook.appevents.j.S(-1, sharedPreferences.getString("group_cart_menu_header_ftue", "0")) + 1));
                observableBoolean3.f(true);
                in.swiggy.android.commons.utils.contextservice.c cVarS3 = S3();
                in.swiggy.grouporder.data.config.u uVarE = mVar.e();
                if (uVarE == null || (m0Var = uVarE.f84470k) == null || (str2 = m0Var.b) == null) {
                    str2 = "";
                }
                this.t2.f(((in.swiggy.android.commons.utils.contextservice.b) cVarS3).A(((in.swiggy.android.commons.utils.contextservice.b) cVarS3).r(), str2));
                this.u2.f(Integer.valueOf(com.bumptech.glide.d.Q()));
                String str4 = restaurant.mId;
                str4.getClass();
                in.swiggy.grouporder.analytics.a aVar3 = this.f55882j;
                aVar3.getClass();
                in.swiggy.android.analytics.interfaces.a aVar4 = aVar3.f84381a;
                aVar4.a(aVar4.q("menu", "impression-grp-order-ftue", "grp-order-ftue", "-", in.swiggy.grouporder.analytics.a.b(aVar3, str4)));
            }
        } else {
            observableBoolean3.f(false);
            widgetVariant = WidgetVariant.VARIANT_V3_BRAND_PAGES;
            if (widgetVariant2 != widgetVariant) {
                this.R = true;
                this.c0.f(2);
                if (widgetVariant2 == widgetVariant) {
                    z = true;
                } else {
                    z = false;
                }
                this.A0.f(z);
                Z3();
            } else {
                str = restaurant.backgroundImage;
                observableField = this.h2;
                observableBoolean = this.j2;
                if (str == null || str.length() == 0) {
                    orderabilityCommunication = restaurant.orderabilityCommunication;
                    if (orderabilityCommunication != null || !orderabilityCommunication.isRainNudge()) {
                        restaurantBackgroundOverlay = restaurant.restaurantBackgroundOverlay;
                        if (restaurantBackgroundOverlay != null || (linearGradientWithOrientationA = restaurantBackgroundOverlay.getLinearGradient()) == null || (colors = linearGradientWithOrientationA.getColors()) == null) {
                            colors = EmptyList.f87280a;
                        }
                        colors.getClass();
                        list = colors;
                        if (!(list instanceof Collection) && list.isEmpty()) {
                            observableInt.f(in.swiggy.android.menu.d.gradient_menu_header_v4);
                            break;
                        }
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (((String) it.next()).length() != 0) {
                                    if (colors.size() >= 2) {
                                        restaurantBackgroundOverlay2 = restaurant.restaurantBackgroundOverlay;
                                        if (restaurantBackgroundOverlay2 == null) {
                                            break;
                                        }
                                        observableField.f(T3(restaurantBackgroundOverlay2.getLinearGradient()));
                                        observableBoolean.f(true);
                                        break;
                                    }
                                }
                            }
                            observableInt.f(in.swiggy.android.menu.d.gradient_menu_header_v4);
                            break;
                        }
                    }
                    observableInt.f(in.swiggy.android.menu.d.menu_header_rain_comms_placeholder);
                } else {
                    HashMap mapE = kotlin.collections.p0.e(new Pair("widgetId", this.f55877e.getWidgetId()), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, restaurant.mId));
                    in.swiggy.android.commons.utils.contextservice.c cVarS4 = S3();
                    this.M.f(((in.swiggy.android.commons.utils.contextservice.b) cVarS4).y(X3().n(in.swiggy.android.menu.c.dimen_460dp), X3().n(in.swiggy.android.menu.c.dimen_460dp), restaurant.backgroundImage, this.S, ((in.swiggy.android.commons.utils.contextservice.b) cVarS4).r(), mapE));
                    RestaurantBackgroundOverlay restaurantBackgroundOverlay3 = restaurant.restaurantBackgroundOverlay;
                    if (restaurantBackgroundOverlay3 == null || (linearGradientWithOrientationA2 = restaurantBackgroundOverlay3.getLinearGradient()) == null || (colors2 = linearGradientWithOrientationA2.getColors()) == null) {
                        colors2 = EmptyList.f87280a;
                    }
                    colors2.getClass();
                    List list2 = colors2;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        if (restaurantBackgroundOverlay3 != null) {
                            strC = restaurantBackgroundOverlay3.getOverlayColor();
                        } else {
                            strC = null;
                        }
                        if (strC != null) {
                            this.k2.f(Float.valueOf(restaurantBackgroundOverlay3.getOpacity()));
                            boolean zD = restaurantBackgroundOverlay3.getShowOverlay();
                            ObservableBoolean observableBoolean4 = this.i2;
                            observableBoolean4.f(zD);
                            this.g2.f(Color.parseColor(restaurantBackgroundOverlay3.getOverlayColor()));
                        }
                    } else {
                        Iterator it2 = list2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((String) it2.next()).length() != 0) {
                                    if (colors2.size() >= 2) {
                                        observableBoolean.f(true);
                                        observableField.f(T3(restaurantBackgroundOverlay3.getLinearGradient()));
                                    }
                                }
                            }
                            if (restaurantBackgroundOverlay3 != null) {
                                strC = restaurantBackgroundOverlay3.getOverlayColor();
                            } else {
                                strC = null;
                            }
                            if (strC != null && strC.length() != 0) {
                                this.k2.f(Float.valueOf(restaurantBackgroundOverlay3.getOpacity()));
                                boolean zD2 = restaurantBackgroundOverlay3.getShowOverlay();
                                ObservableBoolean observableBoolean5 = this.i2;
                                observableBoolean5.f(zD2);
                                try {
                                    this.g2.f(Color.parseColor(restaurantBackgroundOverlay3.getOverlayColor()));
                                } catch (Exception unused) {
                                    observableBoolean5.f(false);
                                    in.swiggy.android.commons.utils.w.l("MenuHeaderViewModelV4", new Throwable(restaurantBackgroundOverlay3.getOverlayColor()));
                                }
                            }
                        }
                    }
                    this.R = true;
                    this.N.f(in.swiggy.android.menu.d.ic_placeholder_menu_header);
                }
            }
        }
        OrderabilityCommunication orderabilityCommunication3 = restaurant.orderabilityCommunication;
        if (orderabilityCommunication3 != null ? orderabilityCommunication3.isRainNudge() : false) {
            com.facebook.internal.x.L(new z(this, i2), 1000L, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
        }
        String str5 = restaurant.mLogo;
        if (str5 == null) {
            str5 = "";
        }
        boolean z5 = str5.length() > 0;
        MenuType menuType = restaurant.menuType;
        boolean z6 = menuType == MenuType.HOMESTYLE_FOOD;
        boolean z7 = menuType == MenuType.CAFE;
        if (this.I == null) {
            in.swiggy.android.mvvm.services.k kVarX3 = X3();
            in.swiggy.android.commons.utils.contextservice.c cVarS5 = S3();
            OrderabilityCommunication orderabilityCommunication4 = restaurant.orderabilityCommunication;
            boolean z8 = this.R;
            FasterOutletBanner fasterOutletBanner = restaurant.fasterOutletBanner;
            if (fasterOutletBanner != null) {
                fastestOutletViewType = fasterOutletBanner.getFastestOutletViewType();
                th = null;
            } else {
                fastestOutletViewType = null;
                th = null;
            }
            if (fastestOutletViewType == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_NUDGE) {
                z2 = true;
            } else {
                FasterOutletBanner fasterOutletBanner2 = restaurant.fasterOutletBanner;
                if ((fasterOutletBanner2 != null ? fasterOutletBanner2.getFastestOutletViewType() : th) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_HAPTIC_NUDGE) {
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            o0 o0Var = new o0(kVarX3, cVarS5, orderabilityCommunication4, z8, z5, z2, this.f55881i, null, 384);
            o0Var.init();
            this.I = o0Var;
        } else {
            th = null;
        }
        boolean z9 = W3().t.b == 0;
        ObservableBoolean observableBoolean6 = this.T;
        observableBoolean6.f(z9);
        ObservableInt observableInt2 = this.Z;
        if ((z6 || z7) && !observableBoolean6.b) {
            observableInt2.f(X3().n(in.swiggy.android.commonsui.ui.g.dimen_120dp));
        } else {
            boolean z10 = observableBoolean6.b;
            if (z10 && z5) {
                if (com.google.android.play.core.appupdate.b.z0(W3().p)) {
                    observableInt2.f(X3().n(in.swiggy.android.commonsui.ui.g.dimen_54dp));
                } else {
                    observableInt2.f(X3().n(in.swiggy.android.commonsui.ui.g.dimen_46dp));
                }
            } else if (!z10) {
                observableInt2.f(X3().n(in.swiggy.android.dls.h.spacing_small));
            } else if (com.google.android.play.core.appupdate.b.z0(W3().p)) {
                observableInt2.f(X3().n(in.swiggy.android.commonsui.ui.g.dimen_48dp));
            } else {
                observableInt2.f(X3().n(in.swiggy.android.commonsui.ui.g.dimen_40dp));
            }
        }
        String str6 = (String) this.Y.b;
        if (str6 != null && !StringsKt.T(str6)) {
            observableInt2.f(X3().n(in.swiggy.android.commonsui.ui.g.dimen_40dp) + observableInt2.b);
        }
        if ((W3().p.length() > 0) && (orderabilityCommunication2 = restaurant.orderabilityCommunication) != null && orderabilityCommunication2.getMessage() != null) {
            OrderabilityCommunication orderabilityCommunication5 = restaurant.orderabilityCommunication;
            String text = (orderabilityCommunication5 == null || (title = orderabilityCommunication5.getTitle()) == null) ? th : title.getText();
            TextMessage subTitle = restaurant.orderabilityCommunication.getSubTitle();
            String text2 = subTitle != null ? subTitle.getText() : th;
            TextMessage message = restaurant.orderabilityCommunication.getMessage();
            k().a(k().q("menu", "impression-menu-preorder-comm", restaurant.mId, null, androidx.camera.camera2.internal.l.v(defpackage.w.w("{\"title\":\"", text, "\",\"subtitle\":\"", text2, "\",\"message\":\""), message != null ? message.getText() : th, "\"}")));
        }
        if (widgetVariant2 == WidgetVariant.VARIANT_V3_BRAND_PAGES && !this.p0) {
            this.p0 = true;
            k().a(k().v(0, "menu", "impression-brand-page", restaurant.mId, (Map) this.y2.getF87262a()));
        }
        if (restaurant.pocketHeroMenuPopup != null) {
            this.p2.f(true);
            try {
                k().a(k().f(0, "menu", "impression_menu_benefit", restaurant.mId, in.swiggy.android.tejas.commons.utils.a.a().c(kotlin.collections.p0.e(new Pair("category", "POCKETHERO")))));
            } catch (Exception e2) {
                if (s.class.isAnonymousClass()) {
                    name = s.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = s.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, e2);
            }
            String str7 = restaurant.backgroundImage;
            ObservableField observableField3 = this.n2;
            ObservableField observableField4 = this.o2;
            ObservableInt observableInt3 = this.m2;
            if (str7 == null || str7.length() == 0) {
                observableInt3.f(in.swiggy.dls.componentkit.f.pocket_hero_black);
                observableField4.f(IconColor.TEXT_COLOR_LOW_EMPHASIS);
                observableField3.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            } else {
                observableInt3.f(in.swiggy.dls.componentkit.f.pocket_hero_white);
                observableField4.f(IconColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE);
                observableField3.f(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
            }
        }
        int iN = X3().n(in.swiggy.android.commonsui.ui.g.dimen_9dp);
        ObservableInt observableInt4 = this.Y1;
        observableInt4.f(iN);
        MenuHeaderLottie menuHeaderLottie = restaurant.menuHeaderLottie;
        String menuHeaderLottie2 = menuHeaderLottie != null ? menuHeaderLottie.getMenuHeaderLottie() : th;
        String str8 = restaurant.backgroundImage;
        boolean z11 = (str8 == null || str8.length() == 0 || !observableBoolean3.b) ? false : true;
        ObservableInt observableInt5 = this.Q;
        if (menuHeaderLottie2 == 0 || menuHeaderLottie2.length() == 0) {
            observableInt5.f(8);
        } else {
            this.X1.f(true);
            if (!z11) {
                in.swiggy.android.cappingsdk.b bVar = this.F;
                if (bVar == null) {
                    Intrinsics.l("frequencyCappingHelper");
                    throw th;
                }
                CappingMode cappingMode = CappingMode.VIEW;
                MenuHeaderLottie menuHeaderLottie3 = restaurant.menuHeaderLottie;
                if (menuHeaderLottie3 == null) {
                    aVar = th;
                } else {
                    String entityId = menuHeaderLottie3.getEntityId();
                    if (entityId == null) {
                        entityId = "";
                    }
                    String entityType = restaurant.menuHeaderLottie.getEntityType();
                    aVar = new in.swiggy.android.cappingsdk.a(entityId, entityType != null ? entityType : "", restaurant.menuHeaderLottie.getFrequencyCapping(), true);
                }
                bVar.c(cappingMode, aVar);
                this.U1.f(menuHeaderLottie2);
                observableInt5.f(0);
                observableInt4.f(X3().n(in.swiggy.android.commonsui.ui.g.dimen_36dp));
                k().a(k().f(0, "menu", "impression_menu_benefit", restaurant.mId, in.swiggy.android.tejas.commons.utils.a.a().c(kotlin.collections.p0.e(new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, restaurant.mId), new Pair("category", "POCKETHERO"), new Pair("lottie", "True")))));
            }
        }
        if (this.b2) {
            ((in.swiggy.android.menucommons.viewmodel.a) this.q2.getF87262a()).init();
        }
        if (this.d2) {
            SharedPreferences sharedPreferences2 = this.q;
            if (sharedPreferences2 == null) {
                Intrinsics.l("sharedPreferences");
                throw th;
            }
            if (in.swiggy.android.network.interceptors.v.t(sharedPreferences2, "review_summary_visibility", "true") && !this.c2) {
                this.e2.f(0);
                ((p0) this.B2.getF87262a()).init();
                this.c2 = true;
            }
        }
        h1 h1Var = this.t;
        if (h1Var != null) {
            this.A1.f(h1Var.f56068f);
        } else {
            Intrinsics.l("menuItemRestaurant");
            throw th;
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.o;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f55876d;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Lazy lazy = this.A2;
        if (lazy.isInitialized()) {
            ((t) lazy.getF87262a()).onCleared();
        }
    }
}
