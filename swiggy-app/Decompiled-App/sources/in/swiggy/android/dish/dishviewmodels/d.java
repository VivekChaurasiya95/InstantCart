package in.swiggy.android.dish.dishviewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GradientStyle;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.CategoryStyle;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends u implements in.swiggy.android.menucommons.intefaces.f, in.swiggy.android.commonsui.analytics.a, in.swiggy.android.listingkit.interfaces.p {
    public in.swiggy.android.dodigitalmenu.viewmodel.u A0;
    public final ObservableBoolean A1;
    public String C0;
    public final ObservableField C1;
    public final MenuItemV2Entity L;
    public final io.reactivex.internal.disposables.a M;
    public Map N;
    public final d0 O;
    public final ObservableField P;
    public final ObservableField Q;
    public final ObservableArrayList R;
    public final ObservableField S;
    public final ObservableField T;
    public final ObservableField T1;
    public final ObservableField U;
    public final Lazy U1;
    public final ObservableField V;
    public final Lazy V1;
    public final ObservableBoolean W;
    public final Lazy W1;
    public final ObservableField X;
    public final Lazy X1;
    public final ObservableInt Y;
    public final Lazy Y1;
    public final ObservableField Z;
    public final Lazy Z1;
    public final Lazy a2;
    public final Lazy b2;
    public final ObservableInt c0;
    public String c1;
    public final Lazy c2;
    public final Lazy d2;
    public String e1;
    public final Lazy g1;
    public final ObservableBoolean p0;
    public final RestaurantEntity p1;
    public Map x1;
    public final HashMap y1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MenuItemV2Entity menuItemV2Entity, AnalyticsData analyticsData, io.reactivex.internal.disposables.a aVar, d0 d0Var) {
        super(menuItemV2Entity, analyticsData, aVar, d0Var.f43522a);
        menuItemV2Entity.getClass();
        aVar.getClass();
        d0Var.getClass();
        this.L = menuItemV2Entity;
        this.M = aVar;
        this.N = null;
        this.O = d0Var;
        this.P = new ObservableField();
        this.Q = new ObservableField();
        this.R = new ObservableArrayList();
        this.S = new ObservableField();
        this.T = new ObservableField(LifeCycleVideoViewConstants.ON_IDLE);
        this.U = new ObservableField();
        this.V = new ObservableField("");
        this.W = new ObservableBoolean(false);
        this.X = new ObservableField();
        this.Y = new ObservableInt(0);
        this.Z = new ObservableField(TextColor.TEXT_COLOR_HIGH_EMPHASIS_INVERSE);
        this.c0 = new ObservableInt(8);
        this.p0 = new ObservableBoolean(false);
        this.g1 = LazyKt.lazy(new c(this, 1));
        RestaurantEntity restaurantEntity = new RestaurantEntity(menuItemV2Entity.getData().getRestaurant(), null, menuItemV2Entity.getCta(), null, null, null, false, null, null, 506, null);
        this.p1 = restaurantEntity;
        boolean showRestaurantInfo = menuItemV2Entity.getShowRestaurantInfo();
        this.y1 = kotlin.collections.p0.e(new Pair("id", menuItemV2Entity.getData().getMenuItem().mId), new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, menuItemV2Entity.getData().getMenuItem().mRestaurantId), new Pair("widgetId", menuItemV2Entity.getWidgetId()));
        this.A1 = new ObservableBoolean(new ObservableBoolean(com.facebook.appevents.j.C(Boolean.valueOf(showRestaurantInfo))));
        this.C1 = new ObservableField();
        this.T1 = new ObservableField();
        this.U1 = LazyKt.lazy(new c(this, 6));
        this.V1 = LazyKt.lazy(new c(this, 7));
        this.W1 = LazyKt.lazy(new c(this, 8));
        this.X1 = LazyKt.lazy(new c(this, 9));
        this.Y1 = LazyKt.lazy(new c(this, 10));
        int i2 = 2;
        this.Z1 = LazyKt.lazy(new y(this, analyticsData, i2));
        restaurantEntity.setContextMetadata(menuItemV2Entity.getContextMetadata());
        this.a2 = LazyKt.lazy(new c(this, 11));
        this.b2 = LazyKt.lazy(new c(this, i2));
        this.c2 = LazyKt.lazy(new c(this, 5));
        this.d2 = LazyKt.lazy(new c(this, 0));
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final void A0(Map map) {
        this.x1 = map;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final void B3(Map map) {
        this.N = map;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.listingkit.interfaces.k I() {
        in.swiggy.android.listingkit.interfaces.k kVar = this.O.b;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    @Override // in.swiggy.android.dish.dishviewmodels.u
    public final void Y3(int i2, String str) {
        AnalyticsData analyticsData = this.f43687e;
        if (analyticsData != null) {
            Map mapC = h0.C(s(), (Map) this.W1.getF87262a(), this.f43692j, S3(), this.O.d());
            String context = analyticsData.getContext();
            if (context != null) {
                try {
                    JSONObject jSONObject = new JSONObject(context);
                    jSONObject.put("addButtonAction", str);
                    String string = JSONObjectInstrumentation.toString(jSONObject);
                    string.getClass();
                    context = string;
                } catch (JSONException e2) {
                    in.swiggy.android.commons.utils.w.l("DishUtils", e2);
                }
            } else {
                context = null;
            }
            k().d(k().s(analyticsData.getScreenName(), analyticsData.getClickObjectName(), analyticsData.getValue(), i2, context, mapC));
        }
    }

    @Override // in.swiggy.android.dish.dishviewmodels.u
    public final void a4() {
        in.swiggy.android.widget.instamart.item.kit.marker.c.k(this.G);
        String str = this.f43692j.mId;
        int i2 = 0;
        LambdaSubscriber lambdaSubscriber = (LambdaSubscriber) (this.O.f43522a.c().b.b ? S3().subscribeDineoutItemChanged(str) : S3().subscribeMenuItemChanged(str)).i(io.reactivex.android.schedulers.b.a()).l(new b(i2, new a(this, i2)), new b(1, new in.swiggy.android.discovery.pageviewmodels.z(26)));
        this.G = lambdaSubscriber;
        in.swiggy.android.widget.instamart.item.kit.marker.c.g(lambdaSubscriber, this.M);
    }

    public final String b4(String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                jSONObject = StringsKt.T(str) ? new JSONObject() : new JSONObject(str);
            } catch (Exception unused) {
                return str == null ? "{}" : str;
            }
        }
        jSONObject.put("pin", this.C0);
        jSONObject.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, this.p);
        jSONObject.put("table_id", this.c1);
        jSONObject.put("user-name", this.e1);
        jSONObject.put("table_no", this.c1);
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final Map f0() {
        return this.x1;
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final void f3(int i2) {
        ObservableField observableField = this.T;
        if (i2 < 100 || !w()) {
            observableField.f(LifeCycleVideoViewConstants.ON_DISAPPEARED);
        } else {
            observableField.f(LifeCycleVideoViewConstants.ON_APPEARED);
        }
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final RestaurantEntity g1() {
        return this.p1;
    }

    @Override // in.swiggy.android.dish.dishviewmodels.u, in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        GridLayout layout;
        ContainerStyle containerStyle;
        GradientStyle gradientStyle;
        super.init();
        Restaurant restaurantS = s();
        d0 d0Var = this.O;
        restaurantS.occasionDate = d0Var.f43522a.n;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = S3().getCart();
        cart.getClass();
        this.f43690h = cart;
        a4();
        this.x.f(X3());
        v vVar = d0Var.f43522a;
        this.f43691i = vVar.d().n(in.swiggy.android.commonsui.ui.g.dimen_128dp);
        MenuItemV2Entity menuItemV2Entity = this.L;
        this.A1.f(!menuItemV2Entity.getIsLastItem());
        boolean zQ = kotlin.text.x.q(menuItemV2Entity.getData().getMenuItem().r(), MenuItem.VEG, true);
        ObservableField observableField = this.Q;
        ObservableField observableField2 = this.P;
        if (zQ) {
            observableField2.f(vVar.d().f(in.swiggy.android.dls.i.dls_ic_veg_16dp));
            observableField.f(vVar.d().getString(in.swiggy.android.dish.j.item_is_veg));
        } else if (kotlin.text.x.q(menuItemV2Entity.getData().getMenuItem().r(), MenuItem.NON_VEG, true)) {
            observableField2.f(vVar.d().f(in.swiggy.android.dls.i.dls_ic_non_veg_16dp));
            observableField.f(vVar.d().getString(in.swiggy.android.dish.j.item_is_not_veg));
        }
        CategoryStyle containerStyleV2 = menuItemV2Entity.getContainerStyleV2();
        List<String> colours = (containerStyleV2 == null || (layout = containerStyleV2.getLayout()) == null || (containerStyle = layout.getContainerStyle()) == null || (gradientStyle = containerStyle.getGradientStyle()) == null) ? null : gradientStyle.getColours();
        ArrayList arrayList = new ArrayList();
        if (colours != null) {
            Iterator<T> it = colours.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N((String) it.next(), 0)));
            }
        }
        if (!arrayList.isEmpty() && arrayList.size() == 1) {
            arrayList.add(arrayList.get(0));
        }
        ObservableArrayList observableArrayList = this.R;
        observableArrayList.clear();
        observableArrayList.addAll(arrayList);
        VideoCard videoCard = menuItemV2Entity.getData().getMenuItem().videoCardInfo;
        boolean mute = videoCard != null ? videoCard.getMute() : false;
        ObservableBoolean observableBoolean = this.W;
        observableBoolean.f(mute);
        float f2 = mute ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 1.0f;
        if (w()) {
            this.S.f(new ExoPlayerCustomVideoModel(videoCard.getVideoId(), videoCard.getThumbnail(), true, videoCard.getAutoPlay(), true, true, 0L, false, f2, null, false, false, false, false, 4, BusinessLine.DigitalMenu, 11968, null));
        }
        boolean z = observableBoolean.b;
        ObservableInt observableInt = this.Y;
        if (z) {
            observableInt.f(in.swiggy.android.mxn.j.volume_mute);
        } else {
            observableInt.f(in.swiggy.android.mxn.j.volume_unmute);
        }
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final Map j2() {
        return this.N;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        String screenName;
        String impressionObjectName;
        Integer position;
        try {
            in.swiggy.android.analytics.interfaces.a aVarK = k();
            AnalyticsData analyticsData = this.f43687e;
            if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
                screenName = "DO-QR-Menu-Page";
            }
            if (analyticsData == null || (impressionObjectName = analyticsData.getImpressionObjectName()) == null) {
                impressionObjectName = "DO-QR-Special-Dish-Item-Impression";
            }
            String value = analyticsData != null ? analyticsData.getValue() : null;
            k().a(aVarK.f((analyticsData == null || (position = analyticsData.getPosition()) == null) ? 0 : position.intValue(), screenName, impressionObjectName, value, b4(analyticsData != null ? analyticsData.getContext() : null)));
        } catch (Exception unused) {
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.O.f43528h = null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        super.onClick();
    }

    @Override // in.swiggy.android.menucommons.intefaces.f
    public final in.swiggy.android.listingkit.handlers.a v3() {
        return this.O.f43524d;
    }

    @Override // in.swiggy.android.listingkit.interfaces.p
    public final boolean w() {
        return this.L.getData().getMenuItem().videoCardInfo.getVideoId().length() > 0;
    }
}
