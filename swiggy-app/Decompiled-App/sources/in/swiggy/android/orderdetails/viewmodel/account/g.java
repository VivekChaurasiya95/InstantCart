package in.swiggy.android.orderdetails.viewmodel.account;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commonapp.search.compose.result.overlays.m;
import in.swiggy.android.commons.exceptions.Swiggy429InternalErrorException;
import in.swiggy.android.commons.exceptions.SwiggyInternalErrorException;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.orderdetails.data.TrackingStatus;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.models.order.OrderItem;
import in.swiggy.android.tejas.oldapi.network.requests.u;
import in.swiggy.android.tejas.oldapi.network.responses.h0;
import in.swiggy.android.view.SwiggyTextView;
import in.swiggy.android.view.SwiggyToolbar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.flow.q;
import kotlinx.coroutines.u1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends in.swiggy.android.base.a {
    public static final String h2 = "OrderDetailsFragment.order.id";
    public static final String i2 = "Non network error on order details";
    public in.swiggy.android.services.h A0;
    public final ObservableField A1;
    public TrackingStatus C0;
    public final ObservableBoolean C1;
    public final in.swiggy.android.orderdetails.controllerservices.impl.b D;
    public final in.swiggy.android.orderdetails.controllerservices.impl.a E;
    public final in.swiggy.android.tejas.apiServices.f F;
    public final in.swiggy.android.differentialapps.b G;
    public final in.swiggy.android.commons.utils.a H;
    public final in.swiggy.android.swiggylocation.base.a I;
    public dagger.b J;
    public dagger.b K;
    public in.swiggy.android.accounts.fragmentservices.impl.e L;
    public ICartServiceProvider M;
    public IMroCartService N;
    public final ObservableInt O;
    public final ObservableArrayList P;
    public final ObservableArrayList Q;
    public String R;
    public String S;
    public boolean T;
    public final ObservableBoolean T1;
    public final ObservableField U;
    public final ObservableBoolean U1;
    public boolean V;
    public final ObservableBoolean V1;
    public final ObservableInt W;
    public final ObservableBoolean W1;
    public final ObservableInt X;
    public final ObservableField X1;
    public final ObservableBoolean Y;
    public u1 Y1;
    public String Z;
    public u1 Z1;
    public String a2;
    public in.swiggy.android.orderdetails.decx.b b2;
    public String c0;
    public boolean c1;
    public final in.swiggy.android.commonsui.viewpager.indicatordots.b c2;
    public final a d2;
    public boolean e1;
    public final a e2;
    public final a f2;
    public final in.swiggy.android.viewmodelfactoryutils.f g1;
    public final a g2;
    public String p0;
    public final d p1;
    public dagger.a x1;
    public final Lazy y1;

    /* JADX WARN: Type inference failed for: r1v11, types: [in.swiggy.android.orderdetails.viewmodel.account.d] */
    public g(in.swiggy.android.orderdetails.controllerservices.impl.b bVar, in.swiggy.android.orderdetails.controllerservices.impl.a aVar, in.swiggy.android.tejas.apiServices.f fVar, in.swiggy.android.differentialapps.b bVar2, in.swiggy.android.commons.utils.a aVar2, in.swiggy.android.swiggylocation.base.a aVar3) {
        bVar.getClass();
        aVar.getClass();
        fVar.getClass();
        bVar2.getClass();
        aVar2.getClass();
        aVar3.getClass();
        this.D = bVar;
        this.E = aVar;
        this.F = fVar;
        this.G = bVar2;
        this.H = aVar2;
        this.I = aVar3;
        this.O = new ObservableInt(-1);
        this.P = new ObservableArrayList();
        this.Q = new ObservableArrayList();
        this.U = new ObservableField();
        this.W = new ObservableInt();
        this.X = new ObservableInt();
        this.Y = new ObservableBoolean(false);
        this.C0 = TrackingStatus.UNDEFINED;
        new ObservableArrayList();
        this.g1 = new in.swiggy.android.viewmodelfactoryutils.f(in.swiggy.android.commonsui.ui.h.connection_error, null);
        this.p1 = new e0() { // from class: in.swiggy.android.orderdetails.viewmodel.account.d
            @Override // in.swiggy.android.commons.utils.e0
            public final void run() {
                g gVar = this.f61208a;
                gVar.p4(gVar.S);
            }
        };
        this.y1 = LazyKt.lazy(new a(this, 5));
        this.A1 = new ObservableField();
        this.C1 = new ObservableBoolean(false);
        this.T1 = new ObservableBoolean(false);
        this.U1 = new ObservableBoolean(false);
        this.V1 = new ObservableBoolean(false);
        this.W1 = new ObservableBoolean(false);
        this.X1 = new ObservableField();
        this.c2 = new in.swiggy.android.commonsui.viewpager.indicatordots.b(this, 3);
        this.d2 = new a(this, 6);
        this.e2 = new a(this, 7);
        this.f2 = new a(this, 8);
        this.g2 = new a(this, 9);
    }

    public static boolean v4(Order order) {
        if (x.q(order.mPostStatus, "cancelled", true)) {
            return false;
        }
        String str = order.mOrderDeliveryStatus;
        str.getClass();
        String lowerCase = str.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return !lowerCase.equals(Order.ORDER_STATUS_DELIVERED);
    }

    public final String K2() throws JSONException {
        Order order = (Order) this.U.b;
        if (order == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("flow", v4(order) ? "live-order" : "repeat-order");
        List<Order> list = order.childOrders;
        boolean z = false;
        jSONObject.put("is_splitable_order", list != null && (list.isEmpty() ^ true));
        Boolean bool = order.isBulkOrder;
        if (bool != null && bool.equals(Boolean.TRUE)) {
            z = true;
        }
        jSONObject.put("is_bulk_order", z);
        return JSONObjectInstrumentation.toString(jSONObject);
    }

    @Override // in.swiggy.android.base.a, in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        Object obj;
        super.P3();
        String str = this.S;
        if (com.bumptech.glide.d.a0(str) && (obj = this.U.b) != null) {
            Order order = (Order) obj;
            str = order != null ? order.mOrderId : null;
        }
        p4(str);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        dagger.b bVar = this.J;
        if (bVar == null) {
            Intrinsics.l("illustrationDetailViewModelMemberInjector");
            throw null;
        }
        bVar.injectMembers(this.g1);
        if (com.bumptech.glide.d.e0(this.R)) {
            Order orderB = Order.b(this.R);
            ObservableField observableField = this.U;
            observableField.f(orderB);
            if (observableField.b != null) {
                w4();
                Order order = (Order) observableField.b;
                if (order == null || !order.g()) {
                    t4();
                } else {
                    s4();
                }
                Order order2 = (Order) observableField.b;
                this.T1.f(order2 != null ? order2.e() : false);
            }
        }
    }

    @Override // in.swiggy.android.base.g
    public final void l4(Bundle bundle) {
        String string = bundle != null ? bundle.getString(l.V) : null;
        this.R = string;
        w.j("json", string);
        this.S = bundle != null ? bundle.getString(h2) : null;
        Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.getBoolean("is_from_track", false)) : null;
        Boolean bool = Boolean.TRUE;
        this.V = Intrinsics.e(boolValueOf, bool);
        this.T = Intrinsics.e(bundle != null ? Boolean.valueOf(bundle.getBoolean("is_for_refunds", false)) : null, bool);
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        this.V1.f(true);
    }

    public final void p4(String str) {
        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.H).a())) {
            this.e1 = false;
            U3(210);
        } else {
            this.c1 = false;
            U3(87);
        }
        u1 u1Var = this.Z1;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.flow.g<in.swiggy.android.tejas.commons.api.models.a<h0>> gVarB = this.F.a().b(str);
        gVarB.getClass();
        this.Z1 = kotlinx.coroutines.flow.i.o(new n(new q(new OrderDetailsFragmentViewModel$getOrderFromOrderId$2(this, null), new q(kotlinx.coroutines.flow.i.n(gVarB, in.swiggy.android.commons.utils.e.f31962c), new OrderDetailsFragmentViewModel$getOrderFromOrderId$1(this, null), 3)), new OrderDetailsFragmentViewModel$getOrderFromOrderId$3(this, null), 1), ViewModelKt.getViewModelScope(this));
    }

    public final void q4(Throwable th) {
        boolean z = false;
        o4(false);
        in.swiggy.android.dependencyconfig.d dVar = (in.swiggy.android.dependencyconfig.d) this.H;
        if (com.bumptech.glide.d.h0(dVar.a())) {
            this.e1 = true;
            U3(210);
        } else {
            this.c1 = true;
            U3(87);
        }
        boolean z2 = th instanceof Swiggy429InternalErrorException;
        Lazy lazy = this.y1;
        in.swiggy.android.viewmodelfactoryutils.f fVar = this.g1;
        if (!z2) {
            boolean z3 = th instanceof SwiggyInternalErrorException;
            d dVar2 = this.p1;
            if (z3) {
                if (com.bumptech.glide.d.h0(dVar.a())) {
                    in.swiggy.android.viewmodelfactoryutils.error.e.f((in.swiggy.android.viewmodelfactoryutils.error.l) lazy.getF87262a(), new in.swiggy.android.tejas.commons.error.g(3, 1, null, null), null, null, false, 14);
                    return;
                } else {
                    fVar.W3(1, dVar2, this.B);
                    return;
                }
            }
            if (((in.swiggy.android.commons.utils.contextservice.b) V3()).J()) {
                if (com.bumptech.glide.d.h0(dVar.a())) {
                    in.swiggy.android.viewmodelfactoryutils.error.e.f((in.swiggy.android.viewmodelfactoryutils.error.l) lazy.getF87262a(), new in.swiggy.android.tejas.commons.error.q("", null, null, null, null, 30), null, null, false, 14);
                    return;
                } else {
                    fVar.W3(2, dVar2, this.B);
                    return;
                }
            }
            if (com.bumptech.glide.d.h0(dVar.a())) {
                in.swiggy.android.viewmodelfactoryutils.error.e.f((in.swiggy.android.viewmodelfactoryutils.error.l) lazy.getF87262a(), new in.swiggy.android.tejas.commons.error.l(), null, null, false, 14);
                return;
            } else {
                fVar.W3(0, dVar2, this.B);
                return;
            }
        }
        if (com.bumptech.glide.d.h0(dVar.a())) {
            in.swiggy.android.viewmodelfactoryutils.error.e.f((in.swiggy.android.viewmodelfactoryutils.error.l) lazy.getF87262a(), new in.swiggy.android.tejas.commons.error.g(3, 3, null, null), null, null, false, 14);
        } else {
            fVar.W3(3, null, this.B);
        }
        in.swiggy.android.accounts.fragmentservices.impl.e eVar = this.L;
        if (eVar == null) {
            Intrinsics.l("swiggyInternalErrorHandler");
            throw null;
        }
        SharedPreferences sharedPreferencesA4 = a4();
        io.reactivex.disposables.a aVar = this.v;
        aVar.getClass();
        int i3 = 4;
        a aVar2 = new a(this, 4);
        in.swiggy.android.tejas.apiServices.f fVar2 = this.F;
        fVar2.getClass();
        String string = sharedPreferencesA4.getString("swiggy_stringsVersion", "0");
        LinkedHashMap linkedHashMapG = in.swiggy.android.utils.k.g();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMapG.entrySet()) {
            String str = (String) entry.getKey();
            str.getClass();
            for (int i4 = 0; i4 < str.length(); i4++) {
                if (Character.isUpperCase(str.charAt(i4))) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                    break;
                }
            }
        }
        u uVar = new u(string, linkedHashMap);
        uVar.a(((in.swiggy.android.feature.featureFlags.v2.usecase.a) eVar.f29600e).a(ConfigSource.SETTINGS));
        if ((System.currentTimeMillis() - sharedPreferencesA4.getLong("settings_api_call_time", 0L)) / 1000 < com.facebook.appevents.j.U(-1L, sharedPreferencesA4.getString("android_settings_api_call_time_limit_in_seconds", "1800"))) {
            aVar2.invoke();
            return;
        }
        in.swiggy.android.tejas.oldapi.c cVar = new in.swiggy.android.tejas.oldapi.c(new com.phonepe.intent.sdk.api.c(10, sharedPreferencesA4, eVar), null);
        in.swiggy.android.menupage.provider.c cVar2 = new in.swiggy.android.menupage.provider.c(aVar2, 17);
        m mVar = new m(aVar2, i3);
        in.swiggy.android.tejas.feature.settings.repository.a aVar3 = (in.swiggy.android.tejas.feature.settings.repository.a) eVar.f29599d;
        Object obj = ((dagger.a) eVar.b).get();
        obj.getClass();
        Object obj2 = ((dagger.a) eVar.f29598c).get();
        obj2.getClass();
        boolean zE = Intrinsics.e(((IFeatureFlags) obj).getValue("enable_launch_settings_proto_migration"), "true");
        if (((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) obj2)).c("launch_settings_proto_enabled").equals("true") && zE) {
            z = true;
        }
        aVar.b(fVar2.h(uVar, "app_launch", cVar, cVar2, mVar, aVar3, Boolean.valueOf(z)));
    }

    public final void r4(Order order, ICartService iCartService) {
        if (order != null) {
            String str = order.d().mId;
            if (str == null) {
                str = order.mRestaurantId;
            }
            ICartServiceProvider iCartServiceProvider = this.M;
            if (iCartServiceProvider == null) {
                Intrinsics.l("cartServiceProvider");
                throw null;
            }
            str.getClass();
            iCartServiceProvider.clearSiblingRestaurantCartsForMro(new CartServiceProviderContext(str, null, 2, null), order.c());
        }
        iCartService.switchCart(CartType.REGULAR);
        iCartService.reorderFromPreviousOrder(order);
        iCartService.save();
        IMroCartService iMroCartService = this.N;
        if (iMroCartService == null) {
            Intrinsics.l("mroCartService");
            throw null;
        }
        iMroCartService.copyToDefaultCartService(iCartService);
        com.facebook.appevents.internal.e.P(a4(), "CART_FROM_REORDER", Boolean.TRUE);
        in.swiggy.android.listingkit.interfaces.k.v(this.E.b, "DEEPLINK", "swiggy://cart?cartEntry=Reorder_OrderDetails&cartSource=Reorder_OrderDetails", null, 4);
        b4().k(new in.swiggy.android.analytics.attribution.b("order-details", "restaurant", order != null ? order.mOrderId : null, "previous_orders", (in.swiggy.android.analytics.attribution.a) null, 32));
    }

    public final void s4() {
        l lVar;
        ObservableArrayList observableArrayList = this.P;
        observableArrayList.clear();
        ObservableArrayList observableArrayList2 = this.Q;
        observableArrayList2.clear();
        Order order = (Order) this.U.b;
        if (order != null) {
            lVar = new l(this.F, this.D, order, this.T);
        } else {
            lVar = null;
        }
        if (lVar != null) {
            dagger.b bVar = this.K;
            if (bVar == null) {
                Intrinsics.l("orderDetailsViewPagerViewModelMemberInjector");
                throw null;
            }
            bVar.injectMembers(lVar);
            String str = lVar.F.mOrderId;
            lVar.T = Intrinsics.e(this.a2, str) ? this.b2 : null;
            lVar.U = new c(0, this, str);
        }
        observableArrayList.add(Y3().getString(in.swiggy.android.orderdetails.i.details));
        observableArrayList2.add(lVar);
        if (lVar != null) {
            lVar.init();
        }
    }

    public final void t4() {
        l lVar;
        ObservableArrayList observableArrayList = this.P;
        observableArrayList.clear();
        ObservableArrayList observableArrayList2 = this.Q;
        observableArrayList2.clear();
        Order order = (Order) this.U.b;
        if (order != null) {
            lVar = new l(this.F, this.D, order, this.T);
        } else {
            lVar = null;
        }
        if (lVar != null) {
            dagger.b bVar = this.K;
            if (bVar == null) {
                Intrinsics.l("orderDetailsViewPagerViewModelMemberInjector");
                throw null;
            }
            bVar.injectMembers(lVar);
            String str = lVar.F.mOrderId;
            in.swiggy.android.orderdetails.decx.b bVar2 = this.b2;
            if (!Intrinsics.e(this.a2, str)) {
                bVar2 = null;
            }
            lVar.T = bVar2;
            lVar.U = new c(0, this, str);
        }
        observableArrayList.add(Y3().getString(in.swiggy.android.orderdetails.i.details));
        observableArrayList2.add(lVar);
        u1 u1Var = this.Y1;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.Y1 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new OrderDetailsFragmentViewModel$initTabs$2(this, null), 3);
    }

    public final void u4() {
        MenuItem menuItemFindItem;
        View actionView;
        MenuItem menuItemFindItem2;
        View actionView2;
        in.swiggy.android.services.h hVar = this.A0;
        if (hVar != null) {
            Toolbar toolbar = hVar.f64394a;
            hVar.h(this.Z);
            if (toolbar instanceof SwiggyToolbar) {
                ((SwiggyToolbar) toolbar).setTitleCopyable(true);
            }
            toolbar.setSubtitle(this.c0);
            String str = this.p0;
            if (str != null && !StringsKt.T(str)) {
                try {
                    toolbar.getClass();
                    ((SwiggyToolbar) toolbar).setContentDescription(str);
                } catch (Exception e2) {
                    w.l("ToolbarService", e2);
                }
            }
            hVar.b(new View.OnClickListener() { // from class: in.swiggy.android.orderdetails.viewmodel.account.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f61209a.E.f61170a.getActivity().finish();
                }
            });
            TrackingStatus trackingStatus = this.C0;
            TrackingStatus trackingStatus2 = TrackingStatus.NON_TRACKABLE;
            int i3 = 3;
            ObservableField observableField = this.A1;
            ObservableField observableField2 = this.U;
            ObservableBoolean observableBoolean = this.C1;
            if (trackingStatus != trackingStatus2) {
                if (trackingStatus != TrackingStatus.TRACKABLE) {
                    observableBoolean.f(false);
                    return;
                }
                Object obj = observableField2.b;
                if (obj != null && !((Order) obj).g()) {
                    hVar.i(in.swiggy.android.orderdetails.h.menu_help);
                    int i4 = in.swiggy.android.orderdetails.f.menu_help;
                    b bVar = new b(this, 0);
                    Menu menu = toolbar.getMenu();
                    if (menu != null && (menuItemFindItem = menu.findItem(i4)) != null && (actionView = menuItemFindItem.getActionView()) != null) {
                        actionView.setOnClickListener(new in.swiggy.android.dogallery.views.a(bVar, i3));
                    }
                }
                x4();
                observableField.f(Y3().getString(in.swiggy.android.orderdetails.i.track_order_text));
                observableBoolean.f(true);
                return;
            }
            hVar.i(in.swiggy.android.orderdetails.h.menu_help);
            Order order = (Order) observableField2.b;
            if (order != null && order.g()) {
                int i5 = in.swiggy.android.orderdetails.f.menu_help;
                Menu menu2 = toolbar.getMenu();
                MenuItem menuItemFindItem3 = menu2 != null ? menu2.findItem(i5) : null;
                if (menuItemFindItem3 != null) {
                    menuItemFindItem3.setVisible(false);
                }
            }
            int i6 = in.swiggy.android.orderdetails.f.menu_help;
            b bVar2 = new b(this, 1);
            Menu menu3 = toolbar.getMenu();
            if (menu3 != null && (menuItemFindItem2 = menu3.findItem(i6)) != null && (actionView2 = menuItemFindItem2.getActionView()) != null) {
                actionView2.setOnClickListener(new in.swiggy.android.dogallery.views.a(bVar2, i3));
            }
            x4();
            Order order2 = (Order) observableField2.b;
            if (order2 != null && !order2.h()) {
                observableBoolean.f(false);
            } else {
                observableBoolean.f(true);
                observableField.f(Y3().getString(in.swiggy.android.orderdetails.i.order_card_reorder_button_text));
            }
        }
    }

    public final void w4() {
        String strD;
        List<OrderItem> list;
        String str;
        List listI;
        List<OrderItem> list2;
        List<OrderItem> list3;
        String strD2;
        List<OrderItem> list4;
        List listI2;
        List<OrderItem> list5;
        List<OrderItem> list6;
        boolean zT = v.t(a4(), "enable_order_detail_ui_changes", "true");
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        ObservableField observableField = this.U;
        if (zT) {
            Order order = (Order) observableField.b;
            String strC = com.bumptech.glide.d.C(order != null ? order.mOrderStatus : null);
            this.Z = f4().d(in.swiggy.android.commonsui.ui.n.order_number, order != null ? order.mOrderId : null);
            this.c0 = "";
            this.c0 = strC.concat(" , ");
            if (((order == null || (list6 = order.mOrderItems) == null) ? 0 : list6.size()) > 1) {
                strD2 = f4().d(in.swiggy.android.dash.l.item_count_plural, (order == null || (list5 = order.mOrderItems) == null) ? null : Integer.valueOf(list5.size()));
            } else {
                strD2 = f4().d(in.swiggy.android.dash.l.item_count_singular, (order == null || (list4 = order.mOrderItems) == null) ? null : Integer.valueOf(list4.size()));
            }
            if (order != null) {
                in.swiggy.android.mvvm.services.k kVarF4 = f4();
                int i3 = in.swiggy.android.orderdetails.i.track_order_details_toolbar;
                in.swiggy.android.mvvm.services.k kVarF5 = f4();
                int i4 = in.swiggy.android.commonsui.ui.n.order_number;
                String str2 = order.mOrderId;
                String[] strArr = (str2 == null || (listI2 = new Regex("").i(str2)) == null) ? null : (String[]) listI2.toArray(new String[0]);
                this.p0 = kVarF4.d(i3, kVarF5.d(i4, strArr != null ? com.bumptech.glide.d.i0(" ", strArr.length, strArr) : null), androidx.camera.camera2.internal.l.o(this.c0, strD2), s.q(order.mTotalAmount));
            }
            String str3 = this.c0;
            if (order != null) {
                d2 = order.mTotalAmount;
            }
            this.c0 = androidx.camera.camera2.internal.l.p(str3, strD2, " , ", s.q(d2));
            return;
        }
        in.swiggy.android.mvvm.services.k kVarF6 = f4();
        int i5 = in.swiggy.android.commonsui.ui.n.order_number;
        Order order2 = (Order) observableField.b;
        this.Z = kVarF6.d(i5, order2 != null ? order2.mOrderId : null);
        this.c0 = "";
        Order order3 = (Order) observableField.b;
        this.c0 = defpackage.w.D("", order3 != null ? order3.mOrderStatus : null, " , ");
        Order order4 = (Order) observableField.b;
        if (((order4 == null || (list3 = order4.mOrderItems) == null) ? 0 : list3.size()) > 1) {
            in.swiggy.android.mvvm.services.k kVarF7 = f4();
            int i6 = in.swiggy.android.dash.l.item_count_plural;
            Order order5 = (Order) observableField.b;
            strD = kVarF7.d(i6, (order5 == null || (list2 = order5.mOrderItems) == null) ? null : Integer.valueOf(list2.size()));
        } else {
            in.swiggy.android.mvvm.services.k kVarF8 = f4();
            int i7 = in.swiggy.android.dash.l.item_count_singular;
            Order order6 = (Order) observableField.b;
            strD = kVarF8.d(i7, (order6 == null || (list = order6.mOrderItems) == null) ? null : Integer.valueOf(list.size()));
        }
        if (observableField.b != null) {
            in.swiggy.android.mvvm.services.k kVarF9 = f4();
            int i8 = in.swiggy.android.orderdetails.i.track_order_details_toolbar;
            in.swiggy.android.mvvm.services.k kVarF10 = f4();
            int i9 = in.swiggy.android.commonsui.ui.n.order_number;
            Order order7 = (Order) observableField.b;
            String[] strArr2 = (order7 == null || (str = order7.mOrderId) == null || (listI = new Regex("").i(str)) == null) ? null : (String[]) listI.toArray(new String[0]);
            String strD3 = kVarF10.d(i9, strArr2 != null ? com.bumptech.glide.d.i0(" ", strArr2.length, strArr2) : null);
            String strO = androidx.camera.camera2.internal.l.o(this.c0, strD);
            Order order8 = (Order) observableField.b;
            this.p0 = kVarF9.d(i8, strD3, strO, s.q(order8 != null ? order8.mTotalAmount : 0.0d));
        }
        String str4 = this.c0;
        Order order9 = (Order) observableField.b;
        if (order9 != null) {
            d2 = order9.mTotalAmount;
        }
        this.c0 = androidx.camera.camera2.internal.l.p(str4, strD, " , ", s.q(d2));
    }

    public final void x4() {
        int color;
        in.swiggy.android.services.h hVar = this.A0;
        if (hVar != null) {
            MenuItem menuItemFindItem = hVar.f64394a.getMenu().findItem(in.swiggy.android.orderdetails.f.menu_help);
            View actionView = menuItemFindItem != null ? menuItemFindItem.getActionView() : null;
            SwiggyTextView swiggyTextView = actionView != null ? (SwiggyTextView) actionView.findViewById(in.swiggy.android.orderdetails.f.helpText) : null;
            if (swiggyTextView != null) {
                this.G.getClass();
                int i3 = f.f61210a[ThemeType.DEFAULT.ordinal()];
                if (i3 != 1) {
                    color = i3 != 2 ? swiggyTextView.getContext().getColor(in.swiggy.android.commonsui.ui.f.primary_common_color) : swiggyTextView.getContext().getColor(in.swiggy.android.dls.g.darkSpringGreen);
                } else {
                    color = swiggyTextView.getContext().getColor(in.swiggy.android.commonsui.ui.f.violet_bright);
                }
                swiggyTextView.setTextColor(color);
            }
        }
    }
}
