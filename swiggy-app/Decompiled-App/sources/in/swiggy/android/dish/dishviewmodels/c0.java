package in.swiggy.android.dish.dishviewmodels;

import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.instamart_tooltip_kit.l1;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.SeparatorStyle;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ImageSize;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ImageViewState;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonHeaderStyling;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.dls.componentkit.menuitem.dishtagitem.BadgeViewTypeVariant;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class c0 extends u implements in.swiggy.android.menucommons.intefaces.f, in.swiggy.localsearch.searchable.h, in.swiggy.android.commonsui.analytics.a, in.swiggy.android.listingkit.interfaces.s {
    public final ObservableField A0;
    public final HashMap A1;
    public final Lazy A2;
    public final Lazy B2;
    public final ObservableInt C0;
    public final ObservableBoolean C1;
    public final Lazy C2;
    public final Lazy D2;
    public final Lazy E2;
    public final float F2;
    public final float G2;
    public final Lazy H2;
    public final Lazy I2;
    public int J2;
    public final Lazy K2;
    public final MenuItemV2Entity L;
    public final Lazy L2;
    public final d0 M;
    public final Lazy M2;
    public final in.swiggy.android.analytics.attribution.b N;
    public final ObservableField N2;
    public final io.reactivex.internal.disposables.a O;
    public final int O2;
    public Map P;
    public final Lazy P2;
    public final boolean Q;
    public final Lazy Q2;
    public final BusinessLine R;
    public final Lazy R2;
    public boolean S;
    public final Lazy S2;
    public SeparatorStyle T;
    public final ObservableBoolean T1;
    public final ObservableField T2;
    public final Lazy U;
    public final ObservableField U1;
    public final Lazy U2;
    public final RestaurantEntity V;
    public final ObservableField V1;
    public final Lazy V2;
    public Map W;
    public final ObservableField W1;
    public final ObservableBoolean W2;
    public n X;
    public final Lazy X1;
    public final Lazy X2;
    public q Y;
    public final Lazy Y1;
    public final Lazy Y2;
    public in.swiggy.android.menucommons.viewmodel.b Z;
    public final Lazy Z1;
    public final Lazy Z2;
    public final Lazy a2;
    public final Lazy a3;
    public boolean b2;
    public final Lazy b3;
    public final ObservableInt c0;
    public final ObservableBoolean c1;
    public String c2;
    public int c3;
    public final ObservableBoolean d2;
    public int d3;
    public final ObservableField e1;
    public final ObservableBoolean e2;
    public final ObservableFloat e3;
    public final ObservableInt f2;
    public final ObservableInt f3;
    public final ObservableInt g1;
    public final ObservableInt g2;
    public final ObservableInt g3;
    public final ObservableInt h2;
    public in.swiggy.android.widget.restaurant.commons.k h3;
    public final ObservableInt i2;
    public final com.google.android.gms.dynamic.d i3;
    public final ObservableInt j2;
    public final com.google.android.exoplayer2.text.pgs.c j3;
    public String k2;
    public final x k3;
    public boolean l2;
    public final Lazy l3;
    public final ObservableBoolean m2;
    public final Lazy m3;
    public final ObservableBoolean n2;
    public final Lazy n3;
    public final ObservableField o2;
    public final ObservableInt p0;
    public final boolean p1;
    public final ObservableBoolean p2;
    public final ObservableField q2;
    public int r2;
    public final ObservableBoolean s2;
    public final ObservableBoolean t2;
    public String u2;
    public final Lazy v2;
    public final ObservableBoolean w2;
    public LambdaSubscriber x1;
    public final Lazy x2;
    public in.swiggy.dls.componentkit.srp.d y1;
    public final Lazy y2;
    public final Lazy z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(MenuItemV2Entity menuItemV2Entity, d0 d0Var, AnalyticsData analyticsData, in.swiggy.android.analytics.attribution.b bVar, io.reactivex.internal.disposables.a aVar, boolean z, BusinessLine businessLine, int i2) {
        String str;
        super(menuItemV2Entity, analyticsData, aVar, d0Var.f43522a);
        in.swiggy.android.analytics.attribution.b bVar2 = (i2 & 8) != 0 ? null : bVar;
        final int i3 = 1;
        boolean z2 = (i2 & 64) != 0 ? true : z;
        BusinessLine businessLine2 = (i2 & 128) != 0 ? null : businessLine;
        menuItemV2Entity.getClass();
        d0Var.getClass();
        aVar.getClass();
        this.L = menuItemV2Entity;
        this.M = d0Var;
        this.N = bVar2;
        this.O = aVar;
        this.P = null;
        this.Q = z2;
        this.R = businessLine2;
        final int i4 = 2;
        this.U = LazyKt.lazy(new x(i4, this));
        RestaurantEntity restaurantEntity = new RestaurantEntity(menuItemV2Entity.getData().getRestaurant(), null, menuItemV2Entity.getCta(), null, null, null, false, null, null, 506, null);
        this.V = restaurantEntity;
        this.c0 = new ObservableInt();
        this.p0 = new ObservableInt();
        this.A0 = new ObservableField();
        final int i5 = 0;
        this.C0 = new ObservableInt(0);
        this.c1 = new ObservableBoolean(false);
        this.e1 = new ObservableField();
        this.g1 = new ObservableInt(0);
        boolean showRestaurantInfo = menuItemV2Entity.getShowRestaurantInfo();
        this.p1 = showRestaurantInfo;
        this.A1 = kotlin.collections.p0.e(new Pair("id", menuItemV2Entity.getData().getMenuItem().mId), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, menuItemV2Entity.getData().getMenuItem().mRestaurantId), new Pair("widgetId", menuItemV2Entity.getWidgetId()));
        ObservableBoolean observableBoolean = new ObservableBoolean(com.facebook.appevents.j.C(Boolean.valueOf(showRestaurantInfo)));
        this.C1 = observableBoolean;
        this.T1 = new ObservableBoolean(observableBoolean);
        this.U1 = new ObservableField("");
        this.V1 = new ObservableField();
        this.W1 = new ObservableField();
        this.X1 = LazyKt.lazy(new x(4, this));
        this.Y1 = LazyKt.lazy(new x(16, this));
        this.Z1 = LazyKt.lazy(new x(18, this));
        this.a2 = LazyKt.lazy(new x(19, this));
        this.d2 = new ObservableBoolean(true);
        this.e2 = new ObservableBoolean(false);
        this.f2 = new ObservableInt(1);
        this.g2 = new ObservableInt();
        this.h2 = new ObservableInt();
        this.i2 = new ObservableInt();
        this.j2 = new ObservableInt();
        this.m2 = new ObservableBoolean(false);
        this.n2 = new ObservableBoolean(false);
        this.o2 = new ObservableField("");
        this.p2 = new ObservableBoolean(false);
        this.q2 = new ObservableField();
        this.s2 = new ObservableBoolean(menuItemV2Entity.getIsLastItem());
        this.t2 = new ObservableBoolean(false);
        this.u2 = "layout_size_large";
        this.v2 = LazyKt.lazy(new x(20, this));
        MenuItem menuItem = this.f43692j;
        this.w2 = new ObservableBoolean((menuItem.mIsInStock || (str = menuItem.outOfStockImageId) == null || str.length() == 0) ? false : true);
        this.x2 = LazyKt.lazy(new x(22, this));
        this.y2 = LazyKt.lazy(new x(23, this));
        this.z2 = LazyKt.lazy(new x(24, this));
        this.A2 = LazyKt.lazy(new y(this, analyticsData, i3));
        this.B2 = LazyKt.lazy(new x(13, this));
        int i6 = 21;
        this.C2 = LazyKt.lazy(new x(i6, this));
        this.D2 = LazyKt.lazy(new x(25, this));
        this.E2 = LazyKt.lazy(new x(28, this));
        ImageSize imageSize = menuItemV2Entity.getData().getMenuItem().dishImageSize;
        this.F2 = imageSize != null ? imageSize.getWidth() : 0.0f;
        ImageSize imageSize2 = menuItemV2Entity.getData().getMenuItem().dishImageSize;
        this.G2 = imageSize2 != null ? imageSize2.getHeight() : 0.0f;
        int i7 = 29;
        this.H2 = LazyKt.lazy(new x(i7, this));
        this.I2 = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.dish.dishviewmodels.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i8 = i5;
                c0 c0Var = this;
                switch (i8) {
                    case 0:
                        return Integer.valueOf(c0Var.M.f43522a.d().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 1:
                        float f2 = c0Var.F2;
                        float f3 = c0Var.G2;
                        d0 d0Var2 = c0Var.M;
                        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            v vVar = d0Var2.f43522a;
                            in.swiggy.android.commons.utils.contextservice.b bVar3 = (in.swiggy.android.commons.utils.contextservice.b) vVar.a();
                            if (((int) (bVar3.b.d() / bVar3.t())) >= 414) {
                                c0Var.J2 = vVar.d().n(in.swiggy.android.dish.e.dimen_175dp);
                                iN = vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_160dp);
                            } else {
                                c0Var.J2 = vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_156dp);
                                iN = vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_144dp);
                            }
                        } else {
                            int iD = (int) (((((in.swiggy.android.commons.utils.contextservice.b) d0Var2.f43522a.a()).b.d() - ((Number) c0Var.H2.getF87262a()).intValue()) - ((Number) c0Var.I2.getF87262a()).intValue()) * f2);
                            c0Var.J2 = iD;
                            iN = (int) (iD * f3);
                        }
                        return Integer.valueOf(iN);
                    case 2:
                        return Boolean.valueOf(!com.facebook.appevents.j.O(c0Var.M.f43522a.e().getString("image_decoding_rgb_565_enabled", "true"), true));
                    default:
                        return Boolean.valueOf(com.facebook.appevents.j.O(c0Var.M.f43522a.e().getString("android_new_nudge_flow_enable", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                }
            }
        });
        this.K2 = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.dish.dishviewmodels.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i8 = i3;
                c0 c0Var = this;
                switch (i8) {
                    case 0:
                        return Integer.valueOf(c0Var.M.f43522a.d().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 1:
                        float f2 = c0Var.F2;
                        float f3 = c0Var.G2;
                        d0 d0Var2 = c0Var.M;
                        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            v vVar = d0Var2.f43522a;
                            in.swiggy.android.commons.utils.contextservice.b bVar3 = (in.swiggy.android.commons.utils.contextservice.b) vVar.a();
                            if (((int) (bVar3.b.d() / bVar3.t())) >= 414) {
                                c0Var.J2 = vVar.d().n(in.swiggy.android.dish.e.dimen_175dp);
                                iN = vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_160dp);
                            } else {
                                c0Var.J2 = vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_156dp);
                                iN = vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_144dp);
                            }
                        } else {
                            int iD = (int) (((((in.swiggy.android.commons.utils.contextservice.b) d0Var2.f43522a.a()).b.d() - ((Number) c0Var.H2.getF87262a()).intValue()) - ((Number) c0Var.I2.getF87262a()).intValue()) * f2);
                            c0Var.J2 = iD;
                            iN = (int) (iD * f3);
                        }
                        return Integer.valueOf(iN);
                    case 2:
                        return Boolean.valueOf(!com.facebook.appevents.j.O(c0Var.M.f43522a.e().getString("image_decoding_rgb_565_enabled", "true"), true));
                    default:
                        return Boolean.valueOf(com.facebook.appevents.j.O(c0Var.M.f43522a.e().getString("android_new_nudge_flow_enable", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                }
            }
        });
        this.L2 = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.dish.dishviewmodels.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i8 = i4;
                c0 c0Var = this;
                switch (i8) {
                    case 0:
                        return Integer.valueOf(c0Var.M.f43522a.d().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 1:
                        float f2 = c0Var.F2;
                        float f3 = c0Var.G2;
                        d0 d0Var2 = c0Var.M;
                        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            v vVar = d0Var2.f43522a;
                            in.swiggy.android.commons.utils.contextservice.b bVar3 = (in.swiggy.android.commons.utils.contextservice.b) vVar.a();
                            if (((int) (bVar3.b.d() / bVar3.t())) >= 414) {
                                c0Var.J2 = vVar.d().n(in.swiggy.android.dish.e.dimen_175dp);
                                iN = vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_160dp);
                            } else {
                                c0Var.J2 = vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_156dp);
                                iN = vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_144dp);
                            }
                        } else {
                            int iD = (int) (((((in.swiggy.android.commons.utils.contextservice.b) d0Var2.f43522a.a()).b.d() - ((Number) c0Var.H2.getF87262a()).intValue()) - ((Number) c0Var.I2.getF87262a()).intValue()) * f2);
                            c0Var.J2 = iD;
                            iN = (int) (iD * f3);
                        }
                        return Integer.valueOf(iN);
                    case 2:
                        return Boolean.valueOf(!com.facebook.appevents.j.O(c0Var.M.f43522a.e().getString("image_decoding_rgb_565_enabled", "true"), true));
                    default:
                        return Boolean.valueOf(com.facebook.appevents.j.O(c0Var.M.f43522a.e().getString("android_new_nudge_flow_enable", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                }
            }
        });
        final int i8 = 3;
        this.M2 = LazyKt.lazy(new Function0() { // from class: in.swiggy.android.dish.dishviewmodels.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iN;
                int i9 = i8;
                c0 c0Var = this;
                switch (i9) {
                    case 0:
                        return Integer.valueOf(c0Var.M.f43522a.d().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                    case 1:
                        float f2 = c0Var.F2;
                        float f3 = c0Var.G2;
                        d0 d0Var2 = c0Var.M;
                        if (f2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || f3 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            v vVar = d0Var2.f43522a;
                            in.swiggy.android.commons.utils.contextservice.b bVar3 = (in.swiggy.android.commons.utils.contextservice.b) vVar.a();
                            if (((int) (bVar3.b.d() / bVar3.t())) >= 414) {
                                c0Var.J2 = vVar.d().n(in.swiggy.android.dish.e.dimen_175dp);
                                iN = vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_160dp);
                            } else {
                                c0Var.J2 = vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_156dp);
                                iN = vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_144dp);
                            }
                        } else {
                            int iD = (int) (((((in.swiggy.android.commons.utils.contextservice.b) d0Var2.f43522a.a()).b.d() - ((Number) c0Var.H2.getF87262a()).intValue()) - ((Number) c0Var.I2.getF87262a()).intValue()) * f2);
                            c0Var.J2 = iD;
                            iN = (int) (iD * f3);
                        }
                        return Integer.valueOf(iN);
                    case 2:
                        return Boolean.valueOf(!com.facebook.appevents.j.O(c0Var.M.f43522a.e().getString("image_decoding_rgb_565_enabled", "true"), true));
                    default:
                        return Boolean.valueOf(com.facebook.appevents.j.O(c0Var.M.f43522a.e().getString("android_new_nudge_flow_enable", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false));
                }
            }
        });
        this.N2 = new ObservableField(0);
        this.O2 = businessLine2 == BusinessLine.DigitalMenu ? in.swiggy.android.commonsui.ui.g.dimen_120dp : in.swiggy.android.commonsui.ui.g.dimen_32dp;
        this.P2 = LazyKt.lazy(new x(i8, this));
        this.Q2 = LazyKt.lazy(new x(5, this));
        this.R2 = LazyKt.lazy(new x(6, this));
        this.S2 = LazyKt.lazy(new x(7, this));
        this.T2 = new ObservableField();
        this.U2 = LazyKt.lazy(new x(8, this));
        this.V2 = LazyKt.lazy(new x(9, this));
        this.W2 = new ObservableBoolean(false);
        this.X2 = LazyKt.lazy(new x(10, this));
        this.Y2 = LazyKt.lazy(new x(11, this));
        r4();
        restaurantEntity.setContextMetadata(menuItemV2Entity.getContextMetadata());
        this.Z2 = LazyKt.lazy(new x(12, this));
        this.a3 = LazyKt.lazy(new x(14, this));
        this.b3 = LazyKt.lazy(new x(15, this));
        this.e3 = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f3 = new ObservableInt(0);
        this.g3 = new ObservableInt();
        this.i3 = new com.google.android.gms.dynamic.d(this, i6);
        this.j3 = new com.google.android.exoplayer2.text.pgs.c(this, i7);
        this.k3 = new x(17, this);
        this.l3 = LazyKt.lazy(new x(i5, this));
        this.m3 = LazyKt.lazy(new x(i3, this));
        this.n3 = LazyKt.lazy(new y(this, analyticsData, i5));
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final void A0(Map map) {
        this.W = map;
    }

    public final void A4(String str, String str2, String str3, Map map) {
        str.getClass();
        k().d(k().i("content-item-detail", "click-item-add", str, str2, str3, map));
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final void B3(Map map) {
        this.P = map;
    }

    public final void B4() {
        this.n2.f(w4());
        String str = this.f43692j.mDescription;
        boolean z = (str == null || str.length() == 0 || !w4()) ? false : true;
        this.m2.f(z);
        if (z) {
            this.o2.f(this.M.f43522a.e().getString("item_details_message", "More Details"));
        }
    }

    public void C4() {
        if (this.y1 != null) {
            in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.x1);
            LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) S3().subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new b(6, new z(1, this)), new b(7, new in.swiggy.android.discovery.pageviewmodels.z(29)));
            this.x1 = lambdaSubscriber;
            in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, n4());
        }
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.listingkit.interfaces.k I() {
        in.swiggy.android.listingkit.interfaces.k kVar = this.M.b;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    @Override // in.swiggy.android.dish.dishviewmodels.u
    public final void Y3(int i2, String str) {
        String strU3;
        AnalyticsData analyticsDataL = l();
        if (analyticsDataL != null) {
            Map mapC = h0.C(s(), (Map) this.Y2.getF87262a(), this.f43692j, S3(), this.M.d());
            String context = analyticsDataL.getContext();
            String str2 = null;
            if (context != null) {
                try {
                    JSONObject jSONObject = new JSONObject(context);
                    jSONObject.put("Source", "null");
                    JSONObjectInstrumentation.toString(jSONObject).getClass();
                } catch (JSONException e2) {
                    in.swiggy.android.commons.utils.w.l("DishUtils", e2);
                }
                strU3 = U3(context);
            } else {
                strU3 = null;
            }
            in.swiggy.android.analytics.gtm.c cVarS = k().s(analyticsDataL.getScreenName(), androidx.camera.camera2.internal.l.o(analyticsDataL.getClickObjectName(), str), analyticsDataL.getValue(), i2, strU3, mapC);
            if (this.R == BusinessLine.DigitalMenu) {
                String context2 = analyticsDataL.getContext();
                if (context2 != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(context2);
                        jSONObject2.put("addButtonAction", str);
                        String string = JSONObjectInstrumentation.toString(jSONObject2);
                        string.getClass();
                        str2 = string;
                    } catch (JSONException e3) {
                        in.swiggy.android.commons.utils.w.l("DishUtils", e3);
                        str2 = context2;
                    }
                }
                cVarS = k().s(analyticsDataL.getScreenName(), analyticsDataL.getClickObjectName(), analyticsDataL.getValue(), i2, str2, mapC);
            }
            k().d(cVarS);
        }
    }

    @Override // in.swiggy.android.dish.dishviewmodels.u
    public void a4() {
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.G);
        boolean z = this.M.f43522a.c().b.b;
        MenuItem menuItem = this.f43692j;
        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) (z ? S3().subscribeDineoutItemChanged(menuItem.mId) : S3().subscribeMenuItemChanged(menuItem.mId)).i(io.reactivex.android.schedulers.b.a()).l(new b(4, new z(0, this)), new b(5, new in.swiggy.android.discovery.pageviewmodels.z(28)));
        this.G = lambdaSubscriber;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, n4());
    }

    public final String b4(String str, String str2) {
        try {
            String strC = kotlin.jvm.internal.m.t().c(kotlin.collections.p0.g(new Pair("collection_id", str), new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str2)));
            strC.getClass();
            return strC;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.g(e2.toString());
            return "";
        }
    }

    public final boolean c4() {
        return ((Boolean) this.Y1.getF87262a()).booleanValue();
    }

    public final boolean d4() {
        return ((Boolean) this.X1.getF87262a()).booleanValue();
    }

    public final String e4() {
        return (String) this.V2.getF87262a();
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final Map f0() {
        return this.W;
    }

    public String f4() {
        d0 d0Var = this.M;
        boolean zO = com.facebook.appevents.j.O(d0Var.d().getValue("menu_customizable_label_remove"), false);
        if (this.z) {
            return (this.R != BusinessLine.DigitalMenu && zO) ? "" : d0Var.f43522a.d().getString(in.swiggy.android.commonsui.ui.n.customization_available);
        }
        return "";
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final RestaurantEntity g1() {
        return this.V;
    }

    public final n g4() {
        n nVar = this.X;
        if (nVar != null) {
            return nVar;
        }
        Intrinsics.l("dishHeaderViewModel");
        throw null;
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final String getItemId() {
        return this.f43692j.mId.toString();
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final List getNestedProperties() {
        return EmptyList.f87280a;
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final List getProperties() {
        Object objB;
        float f2;
        String value = this.M.d().getValue("menu_client_search_config");
        if (value == null) {
            value = "{\"searchTypeWeights\":{\"exact\":1.0,\"prefix\":0.25,\"fuzzy\":0.1},\"isBestSellerFlagWeight\":{\"true\":1.25,\"false\":1.0},\"rankingGroupsDividers\":[0.25,0.75]}";
        }
        try {
            in.swiggy.android.commons.utils.gson.c cVarU = kotlin.jvm.internal.m.u();
            cVarU.getClass();
            objB = cVarU.b(value, new DishViewModelV4$getProperties$$inlined$toClass$1().getType());
        } catch (Throwable th) {
            in.swiggy.android.commons.utils.w.l("Extension", th);
            objB = null;
        }
        in.swiggy.android.dish.model.c cVar = (in.swiggy.android.dish.model.c) objB;
        if (cVar == null) {
            cVar = new in.swiggy.android.dish.model.c(0);
        }
        in.swiggy.localsearch.searchable.f fVarA = cVar.getSearchTypeWeights().a();
        Map isBestSellerFlagWeight = cVar.getIsBestSellerFlagWeight();
        MenuItem menuItem = this.f43692j;
        String str = menuItem.mName;
        str.getClass();
        in.swiggy.localsearch.text.b bVar = new in.swiggy.localsearch.text.b(str, 1.0f, kotlin.collections.x.U(new in.swiggy.localsearch.searchable.g[]{new in.swiggy.localsearch.searchable.a(fVarA), new in.swiggy.localsearch.searchable.c(fVarA), new in.swiggy.localsearch.searchable.b(fVarA)}));
        String str2 = menuItem.mCategory;
        str2.getClass();
        List listJ = kotlin.collections.a0.j(bVar, new in.swiggy.localsearch.text.b(str2, 0.25f, kotlin.collections.x.U(new in.swiggy.localsearch.searchable.g[]{new in.swiggy.localsearch.searchable.a(fVarA), new in.swiggy.localsearch.searchable.c(fVarA)})));
        Float f3 = (Float) isBestSellerFlagWeight.get(menuItem.isBestSeller);
        float fFloatValue = f3 != null ? f3.floatValue() : 1.0f;
        float f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        try {
            f2 = Integer.parseInt(kotlin.text.b0.E(1, kotlin.text.b0.D(1, i4().f56162e)));
        } catch (Exception unused) {
            f2 = 0.0f;
        }
        try {
            String str3 = menuItem.ratingCountV2;
            str3.getClass();
            f4 = Integer.parseInt(str3);
        } catch (Exception unused2) {
        }
        float fMax = Math.max(f2, f4);
        if (fMax < 0.1f) {
            fMax = 0.1f;
        }
        return CollectionsKt.j0(kotlin.collections.a0.j(new in.swiggy.localsearch.text.a(Float.valueOf(fMax)), new in.swiggy.localsearch.text.a(Float.valueOf(fFloatValue))), listJ);
    }

    @Override // in.swiggy.localsearch.searchable.h
    public final /* bridge */ float getWeight() {
        return 1.0f;
    }

    public final q h4() {
        q qVar = this.Y;
        if (qVar != null) {
            return qVar;
        }
        Intrinsics.l("dishNamePriceViewModel");
        throw null;
    }

    public final in.swiggy.android.menucommons.viewmodel.b i4() {
        in.swiggy.android.menucommons.viewmodel.b bVar = this.Z;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("dishRatingViewModel");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.dish.dishviewmodels.u, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        int iD;
        int lineCount;
        int i2;
        float fS;
        if (!this.S) {
            t4();
        }
        Restaurant restaurantS = s();
        d0 d0Var = this.M;
        v vVar = d0Var.f43522a;
        v vVar2 = d0Var.f43522a;
        restaurantS.occasionDate = vVar.n;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = S3().getCart();
        cart.getClass();
        this.f43690h = cart;
        a4();
        this.x.f(X3());
        this.f43691i = vVar2.d().n(in.swiggy.android.commonsui.ui.g.dimen_128dp);
        this.T1.f(!this.L.getIsLastItem());
        SeparatorStyle separatorStyle = this.T;
        if (separatorStyle == null) {
            separatorStyle = new SeparatorStyle("#0D02060C", 1.0f, new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), null, 8, null);
        }
        this.T2.f(new in.swiggy.android.widget.commons.i(separatorStyle, vVar2.a()));
        this.c3 = vVar2.d().a(in.swiggy.android.dish.d.shadow_ambient_2);
        this.d3 = vVar2.d().a(in.swiggy.android.dish.d.shadow_spot_2);
        ObservableBoolean observableBoolean = this.f43693k;
        boolean z = observableBoolean.b;
        ObservableBoolean observableBoolean2 = this.d2;
        if (z) {
            MenuItem menuItem = this.f43692j;
            List<MenuSpecialItemCategoryTags> list = menuItem.newSpecialCategoryTags;
            if (((list != null ? list.size() : 0) > 0) != false || m4()) {
                float fS2 = m4() ? vVar2.d().s(in.swiggy.android.commonsui.ui.g.dimen_14dp) : vVar2.d().s(in.swiggy.android.commonsui.ui.g.dimen_18dp);
                in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) vVar2.a();
                int i3 = ((int) (((float) bVar.b.d()) / bVar.t())) >= 414 ? 6 : 5;
                if (m4()) {
                    iD = ((((in.swiggy.android.commons.utils.contextservice.b) vVar2.a()).b.d() - vVar2.d().n(in.swiggy.android.dish.e.dimen_108dp)) - vVar2.d().n(in.swiggy.android.commonsui.ui.g.dimen_40dp)) - vVar2.d().n(in.swiggy.android.commonsui.ui.g.dimen_72dp);
                    i3 = 4;
                } else {
                    iD = (((in.swiggy.android.commons.utils.contextservice.b) vVar2.a()).b.d() - this.J2) - vVar2.d().n(in.swiggy.android.commonsui.ui.g.dimen_40dp);
                }
                int i4 = iD;
                String str = menuItem.mName;
                in.swiggy.android.commonsui.view.fonts.d dVar = vVar2.f43701g;
                if (dVar == null) {
                    Intrinsics.l("fontService");
                    throw null;
                }
                Typeface typefaceA = dVar.a(Font.DLSGilroyBold);
                typefaceA.getClass();
                if (i4 <= 0) {
                    lineCount = 1;
                } else {
                    TextPaint textPaint = new TextPaint();
                    textPaint.setAntiAlias(true);
                    textPaint.setTextSize(fS2);
                    textPaint.setTypeface(typefaceA);
                    textPaint.setLetterSpacing(-0.02f);
                    lineCount = new StaticLayout(str, textPaint, i4, Layout.Alignment.ALIGN_NORMAL, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false).getLineCount();
                }
                if (lineCount >= 3) {
                    lineCount = 3;
                }
                int i5 = lineCount + (i4().f56161d ? 1 : 0);
                List<MenuSpecialItemCategoryTags> list2 = menuItem.newSpecialCategoryTags;
                if ((list2 != null ? list2.size() : 0) > 0) {
                    i5++;
                }
                if (((Boolean) this.v2.getF87262a()).booleanValue() && i5 >= i3) {
                    observableBoolean2.f(false);
                }
            }
        } else {
            observableBoolean2.f(false);
        }
        in.swiggy.android.mvvm.services.k kVarD = vVar2.d();
        boolean z2 = this.p1;
        if (z2) {
            i2 = Build.VERSION.SDK_INT < 28 ? in.swiggy.android.commonsui.ui.g.dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_6dp;
        } else {
            i2 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
        }
        this.e3.f(kVarD.s(i2));
        if (com.facebook.appevents.j.C(Boolean.valueOf(z2))) {
            fS = (!observableBoolean.b || m4()) ? vVar2.d().s(in.swiggy.android.commonsui.ui.g.dimen_20dp) : vVar2.d().s(in.swiggy.android.dls.h.spacing_large);
        } else if (z2 && observableBoolean.b && s().q()) {
            fS = vVar2.d().s(in.swiggy.android.dls.h.spacing_medium);
        } else {
            fS = (!(z2 && observableBoolean.b && com.facebook.appevents.j.C(Boolean.valueOf(s().q()))) && z2 && com.facebook.appevents.j.C(Boolean.valueOf(observableBoolean.b))) ? vVar2.d().s(in.swiggy.android.dls.h.spacing_large) : vVar2.d().s(in.swiggy.android.dls.h.spacing_large);
        }
        this.f3.f((int) fS);
        Restaurant restaurantS2 = s();
        DishViewModelV4$initDataModel$1 dishViewModelV4$initDataModel$1 = new DishViewModelV4$initDataModel$1(0, this, c0.class, "onRestaurantClick", "onRestaurantClick()V", 0);
        in.swiggy.android.commons.utils.contextservice.c cVarA = vVar2.a();
        in.swiggy.android.mvvm.services.k kVarD2 = vVar2.d();
        in.swiggy.android.repositories.interfaces.b bVarF = vVar2.f();
        SharedPreferences sharedPreferencesE = vVar2.e();
        in.swiggy.android.apputils.configurablerating.b bVar2 = vVar2.f43707m;
        if (bVar2 == null) {
            Intrinsics.l("configurableRatingUtil");
            throw null;
        }
        this.h3 = new in.swiggy.android.widget.restaurant.commons.k(restaurantS2, dishViewModelV4$initDataModel$1, cVarA, kVarD2, null, bVarF, sharedPreferencesE, bVar2, this.Q, null, d0Var.d(), d0Var.c(), d0Var.b(), false, null, null, null, null, null, 1033252);
        if (((in.swiggy.android.commons.utils.contextservice.b) vVar2.a()).H()) {
            com.facebook.appevents.j.O(vVar2.e().getString("go_to_cart_enabled", "true"), false);
        }
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final Map j2() {
        return this.P;
    }

    public final in.swiggy.dls.componentkit.menuitem.n j4(List list) {
        list.getClass();
        if (list.isEmpty() || ((DishImageBadge) CollectionsKt.U(list)).getImageId().length() == 0) {
            return null;
        }
        DishImageBadge dishImageBadge = (DishImageBadge) CollectionsKt.U(list);
        Padding padding = dishImageBadge.getPadding();
        return new in.swiggy.dls.componentkit.menuitem.n(dishImageBadge.getImageId(), dishImageBadge.getSize().getWidth(), dishImageBadge.getSize().getHeight(), padding != null ? new in.swiggy.dls.common_component_kit.model.l(padding.getLeft(), padding.getTop(), padding.getRight(), padding.getBottom()) : null);
    }

    public Function0 k4() {
        return this.k3;
    }

    public final boolean l4() {
        return ((Boolean) this.S2.getF87262a()).booleanValue();
    }

    public final boolean m4() {
        return ((Boolean) this.U2.getF87262a()).booleanValue();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public void n() {
        super.n();
        MenuItemV2Entity menuItemV2Entity = this.L;
        AnalyticsData restaurantAnalyticsData = menuItemV2Entity.getRestaurantAnalyticsData();
        String impressionObjectName = restaurantAnalyticsData != null ? restaurantAnalyticsData.getImpressionObjectName() : null;
        DishViewModelV4$onImpression$1 dishViewModelV4$onImpression$1 = new DishViewModelV4$onImpression$1(1, k(), in.swiggy.android.analytics.interfaces.a.class, "handleImpressionEvent", "handleImpressionEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0);
        AnalyticsData restaurantAnalyticsData2 = menuItemV2Entity.getRestaurantAnalyticsData();
        a0 a0Var = new a0(this, dishViewModelV4$onImpression$1);
        if (impressionObjectName == null || restaurantAnalyticsData2 == null) {
            return;
        }
        a0Var.invoke(impressionObjectName, restaurantAnalyticsData2);
    }

    public io.reactivex.internal.disposables.a n4() {
        return this.O;
    }

    public final boolean o4() {
        return ((Boolean) this.Z1.getF87262a()).booleanValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.M.f43528h = null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        super.onClick();
    }

    public final void p4(int i2) {
        d0 d0Var = this.M;
        ObservableInt observableInt = this.g3;
        if (i2 == 0) {
            observableInt.f(d0Var.f43522a.d().n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
        } else {
            observableInt.f(d0Var.f43522a.d().n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
        }
    }

    public final void q4(boolean z) {
        MenuItem menuItem = this.f43692j;
        if (z) {
            menuItem.imageViewState = ImageViewState.IMAGE_VIEW_ENLARGED;
        } else {
            menuItem.imageViewState = ImageViewState.IMAGE_VIEW_COLLAPSED;
        }
        r4();
        B4();
        if (v4()) {
            return;
        }
        in.swiggy.dls.componentkit.menuitem.dishtagitem.c cVar = (in.swiggy.dls.componentkit.menuitem.dishtagitem.c) this.B2.getF87262a();
        List<DishImageBadge> list = menuItem.imageBadges;
        list.getClass();
        cVar.a(j4(list), this.e2.b ? BadgeViewTypeVariant.EnlargedDish : BadgeViewTypeVariant.Dish);
    }

    public final void r4() {
        MenuItem menuItem = this.f43692j;
        String str = menuItem.mImagePath;
        this.f43693k.f(str != null && str.length() > 0);
        this.e2.f(menuItem.imageViewState == ImageViewState.IMAGE_VIEW_ENLARGED);
    }

    public final void s4() {
        Restaurant restaurantS = s();
        ICartService iCartServiceS3 = S3();
        d0 d0Var = this.M;
        in.swiggy.android.repositories.interfaces.a aVar = d0Var.f43522a.f43702h;
        if (aVar == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        this.y1 = h0.y(restaurantS, this.f43692j, iCartServiceS3, d0Var.d(), aVar, false);
        if (this.Y != null) {
            h4().b(this.y1);
        }
    }

    public final void t4() {
        int i2;
        int i3;
        TextStyleV2 textStyleV2L0;
        LabelFont textFontName;
        DlsFontV2 dlsFontV2B0;
        String textColor;
        String text;
        this.S = true;
        this.u2 = m4() ? "layout_size_small" : "layout_size_large";
        d0 d0Var = this.M;
        v vVar = d0Var.f43522a;
        v vVar2 = d0Var.f43522a;
        this.g3.f(vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_24dp));
        this.t2.f((this.r && StringsKt.T(this.s)) ? false : true);
        this.X = new n(s(), this.f43692j, vVar2.a(), vVar2.d(), this.u2, l4(), false, null, ((in.swiggy.android.dependencyconfig.d) d0Var.a()).a(), 448);
        Restaurant restaurantS = s();
        ICartService iCartServiceS3 = S3();
        in.swiggy.android.repositories.interfaces.a aVar = vVar2.f43702h;
        in.swiggy.dls.componentkit.menuitem.v vVar3 = null;
        if (aVar == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        this.y1 = h0.y(restaurantS, this.f43692j, iCartServiceS3, d0Var.d(), aVar, false);
        this.Y = new q(this.f43692j, vVar2.d(), this.u2, vVar2.f(), d0Var.d(), d0Var.b(), d0Var.c(), ((in.swiggy.android.dependencyconfig.d) d0Var.a()).a(), this.y1, (l1) this.n3.getF87262a(), 640);
        s4();
        C4();
        in.swiggy.android.mvvm.services.k kVarD = vVar2.d();
        IFeatureFlags iFeatureFlagsD = d0Var.d();
        in.swiggy.android.repositories.interfaces.b bVarF = vVar2.f();
        l4();
        MenuItem menuItem = this.f43692j;
        this.Z = new in.swiggy.android.menucommons.viewmodel.b(menuItem, kVarD, iFeatureFlagsD, bVarF);
        if (this.R == BusinessLine.DigitalMenu) {
            this.e2.f(true);
        } else {
            ThemeType themeType = ThemeType.LIGHT;
            int i4 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
            if (i4 == 1) {
                i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
            } else if (i4 != 2) {
                i2 = i4 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
            } else {
                i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
            }
            this.N2.f(Integer.valueOf(vVar2.d().t(in.swiggy.android.dls.f.colorBackgroundPrimary, i2)));
        }
        Boolean boolValueOf = Boolean.valueOf(i4().f56161d);
        Boolean bool = Boolean.TRUE;
        boolean zEquals = boolValueOf.equals(bool);
        ObservableInt observableInt = this.p0;
        ObservableInt observableInt2 = this.c0;
        if (zEquals || Boolean.valueOf(i4().f56165h).equals(bool) || Boolean.valueOf(i4().f56166i).equals(bool)) {
            observableInt.f(vVar2.d().n(in.swiggy.android.dls.h.dimen_6dp));
            if (this.y1 == null || !i4().f56166i) {
                observableInt2.f(vVar2.d().n(in.swiggy.android.dls.h.spacing_xx_small));
            } else {
                observableInt2.f(vVar2.d().n(in.swiggy.android.dls.h.dimen_10dp));
            }
        } else {
            if (this.y1 != null) {
                observableInt.f(vVar2.d().n(in.swiggy.android.dls.h.dimen_10dp));
            } else {
                observableInt.f(vVar2.d().n(in.swiggy.android.dls.h.dimen_8dp));
            }
            observableInt2.f(vVar2.d().n(in.swiggy.android.dls.h.dimen_0dp));
        }
        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) d0Var.a()).a())) {
            this.e1.f(new in.swiggy.android.dls.imageloading.d(in.swiggy.android.commonsui.utils.dls.j.b(d0Var.c(), false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(d0Var.b(), in.swiggy.dls.componentkit.f.dls_ck_dish_placeholder, false, BucketKey$BucketKeyValue.AGGRESSIVE, false, 26)));
            if (d0Var.f43533m == null) {
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            }
            this.g1.f(in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light);
            PriceComparisonComms priceComparisonComms = menuItem.priceComparisonComms;
            if (priceComparisonComms != null && !priceComparisonComms.getData().isEmpty()) {
                ArrayList<PriceComparisonCommsItem> data = priceComparisonComms.getData();
                ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(data, 10));
                for (PriceComparisonCommsItem priceComparisonCommsItem : data) {
                    String assetType = priceComparisonCommsItem.getAssetType();
                    String str = "";
                    if (assetType == null) {
                        assetType = "";
                    }
                    boolean zK = StringsKt.K(assetType, "LOTTIE", true);
                    PriceComparisonTextBox textbox = priceComparisonCommsItem.getTextbox();
                    PriceComparisonHeaderStyling headerStyling = textbox != null ? textbox.getHeaderStyling() : null;
                    String assetId = priceComparisonCommsItem.getAssetId();
                    String str2 = assetId == null ? "" : assetId;
                    PriceComparisonTextBox textbox2 = priceComparisonCommsItem.getTextbox();
                    String str3 = (textbox2 == null || (text = textbox2.getText()) == null) ? "" : text;
                    int textSize = headerStyling != null ? headerStyling.getTextSize() : 14;
                    if (headerStyling != null && (textColor = headerStyling.getTextColor()) != null) {
                        str = textColor;
                    }
                    TextColor textColorC = in.swiggy.android.dlsutils.e.c(str, "text_color_high_emphasis");
                    if (headerStyling == null || (textFontName = headerStyling.getTextFontName()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(textFontName, DlsFontV2.V2OverlineNeutralRegular)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                        textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                    }
                    arrayList.add(new in.swiggy.dls.componentkit.menuitem.u(str2, zK, str3, textSize, textColorC, textStyleV2L0, headerStyling != null ? headerStyling.getMaxLines() : 1, false));
                }
                vVar3 = new in.swiggy.dls.componentkit.menuitem.v(arrayList, priceComparisonComms.getIsAnimationEnabled() && arrayList.size() >= 2);
            }
            this.A0.f(vVar3);
            Lazy lazy = in.swiggy.android.apputils.f0.f30325a;
            this.C0.f(in.swiggy.android.apputils.f0.a(d0Var.d()).f30322a);
            this.c1.f(true);
        }
        s();
        List<MenuSpecialItemCategoryTags> list = menuItem.newSpecialCategoryTags;
        list.getClass();
        boolean z = !list.isEmpty();
        l4();
        this.V1.f(new l(menuItem, z));
        boolean z2 = this.w;
        this.W2.f(!z2 && e4().length() > 0);
        this.W1.f(new g(e4(), !z2 && e4().length() > 0, m4()));
        MenuItemInCart menuItemInCartV = S3().getCart().v(menuItem);
        if (menuItemInCartV != null && menuItemInCartV.m() != null) {
            menuItemInCartV.m().nudgeType = menuItem.nudgeType;
            if (((Boolean) this.M2.getF87262a()).booleanValue()) {
                S3().getCart().Q(menuItemInCartV.m());
            } else {
                S3().getCart().e(menuItemInCartV.m());
            }
        }
        this.U1.f(this.L.getData().getMenuItem().mName);
        String str4 = menuItem.mImagePath;
        ObservableInt observableInt3 = this.i2;
        ObservableInt observableInt4 = this.h2;
        ObservableInt observableInt5 = this.g2;
        if (str4 == null || StringsKt.T(str4)) {
            observableInt5.f(vVar2.d().n(in.swiggy.android.commonsui.ui.g.dimen_0dp));
            observableInt4.f(vVar2.d().n(in.swiggy.android.commonsui.ui.g.dimen_8dp));
            observableInt3.f(vVar2.d().n(in.swiggy.android.commonsui.ui.g.dimen_14dp));
        } else {
            observableInt5.f(vVar2.d().n(in.swiggy.android.commonsui.ui.g.dimen_12dp));
            observableInt4.f(vVar2.d().n(in.swiggy.android.commonsui.ui.g.dimen_20dp));
            observableInt3.f(vVar2.d().n(in.swiggy.android.commonsui.ui.g.dimen_26dp));
        }
        ObservableBoolean observableBoolean = this.f43693k;
        boolean z3 = observableBoolean.b;
        boolean z4 = this.z;
        if (z3) {
            if (m4()) {
                i3 = z4 ? in.swiggy.android.commonsui.ui.g.dimen_100dp : in.swiggy.android.commonsui.ui.g.dimen_96dp;
            } else if (z4) {
                in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) vVar2.a();
                i3 = ((int) (((float) bVar.b.d()) / bVar.t())) >= 414 ? in.swiggy.android.commonsui.ui.g.dimen_160dp : in.swiggy.android.commonsui.ui.g.dimen_144dp;
            } else {
                in.swiggy.android.commons.utils.contextservice.b bVar2 = (in.swiggy.android.commons.utils.contextservice.b) vVar2.a();
                i3 = ((int) (((float) bVar2.b.d()) / bVar2.t())) >= 414 ? in.swiggy.android.commonsui.ui.g.dimen_156dp : in.swiggy.android.commonsui.ui.g.dimen_138dp;
            }
        } else if (m4()) {
            i3 = z4 ? in.swiggy.android.commonsui.ui.g.dimen_28dp : in.swiggy.android.commonsui.ui.g.dimen_32dp;
        } else {
            i3 = z4 ? in.swiggy.android.dls.h.spacing_x_large : in.swiggy.android.commonsui.ui.g.dimen_36dp;
        }
        this.j2.f((!observableBoolean.b || this.F2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || this.G2 <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) ? vVar2.d().n(i3) : ((Number) this.K2.getF87262a()).intValue());
        B4();
    }

    public final boolean u4() {
        return s().q() && this.f43692j.mIsInStock;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.listingkit.handlers.a v3() {
        return this.M.f43524d;
    }

    public final boolean v4() {
        return ((Boolean) this.z2.getF87262a()).booleanValue();
    }

    public final boolean w4() {
        d0 d0Var = this.M;
        boolean zO = com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) d0Var.f43522a.f()).b("ntr_description", "true"), com.facebook.appevents.j.O("true", false));
        boolean zO2 = com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) d0Var.f43522a.f()).b("big_image_item_details", "true"), com.facebook.appevents.j.O("true", false));
        h1 h1Var = d0Var.f43523c;
        if (h1Var == null) {
            Intrinsics.l("restaurantMetaData");
            throw null;
        }
        if (h1Var.f56068f && zO) {
            return false;
        }
        if (this.e2.b) {
            return zO2;
        }
        return true;
    }

    public final void x4() {
        Function1 function1L2;
        in.swiggy.android.dishkit.interfaces.a aVar = this.M.f43528h;
        MenuItemV2Entity menuItemV2Entity = this.L;
        if (aVar != null && (function1L2 = aVar.L2()) != null) {
            function1L2.invoke(menuItemV2Entity);
        }
        menuItemV2Entity.getClass();
        AnalyticsData analyticsData = menuItemV2Entity.getAnalyticsData();
        if (analyticsData != null) {
            String str = this.f43692j.mId;
            str.getClass();
            String strK = androidx.camera.core.impl.utils.executor.i.k("{}", "item_id", str);
            String strT3 = T3();
            if (strT3 == null) {
                strT3 = "";
            }
            String strM = androidx.camera.core.impl.utils.executor.i.m(strK, "section", strT3);
            in.swiggy.android.analytics.interfaces.a aVarK = k();
            String screenName = analyticsData.getScreenName();
            String str2 = this.p;
            if (str2 == null) {
                str2 = "-";
            }
            String str3 = str2;
            Integer position = analyticsData.getPosition();
            k().d(aVarK.s(screenName, "click-item-info", str3, position != null ? position.intValue() : 9999, strM, (Map) this.Y2.getF87262a()));
        }
    }

    public final void y4() {
        in.swiggy.android.analytics.attribution.b bVar;
        if (this.Q) {
            MenuItemV2Entity menuItemV2Entity = this.L;
            AnalyticsData restaurantAnalyticsData = menuItemV2Entity.getRestaurantAnalyticsData();
            String clickObjectName = restaurantAnalyticsData != null ? restaurantAnalyticsData.getClickObjectName() : null;
            DishViewModelV4$onRestaurantClick$1 dishViewModelV4$onRestaurantClick$1 = new DishViewModelV4$onRestaurantClick$1(1, k(), in.swiggy.android.analytics.interfaces.a.class, "handleOnClickEvent", "handleOnClickEvent(Lin/swiggy/android/analytics/gtm/GtmEventData;)V", 0);
            AnalyticsData restaurantAnalyticsData2 = menuItemV2Entity.getRestaurantAnalyticsData();
            a0 a0Var = new a0(this, dishViewModelV4$onRestaurantClick$1);
            if (clickObjectName != null && restaurantAnalyticsData2 != null) {
                a0Var.invoke(clickObjectName, restaurantAnalyticsData2);
            }
            CTA cta = menuItemV2Entity.getCta();
            super.onClick();
            if (cta != null || (bVar = this.N) == null) {
                return;
            }
            k().k(bVar);
        }
    }

    public final void z4() {
        MenuItemV2Entity menuItemV2Entity = this.L;
        this.C1.f(!menuItemV2Entity.getIsLastItem() && com.facebook.appevents.j.C(Boolean.valueOf(this.p1)));
        this.s2.f(menuItemV2Entity.getIsLastItem());
    }
}
