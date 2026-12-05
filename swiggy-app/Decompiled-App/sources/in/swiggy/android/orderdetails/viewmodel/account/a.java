package in.swiggy.android.orderdetails.viewmodel.account;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.databinding.ObservableField;
import com.newrelic.agent.android.analytics.AnalyticsEvent;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.fragment.CustomDialogV4;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.orderdetails.data.TrackingStatus;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.n;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61204a;
    public final /* synthetic */ g b;

    public /* synthetic */ a(g gVar, int i2) {
        this.f61204a = i2;
        this.b = gVar;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0086  */
    /* JADX WARN: Code duplicated, block: B:27:0x0089  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0 A[PHI: r3
  0x00b0: PHI (r3v25 java.lang.String) = (r3v12 java.lang.String), (r3v27 java.lang.String) binds: [B:41:0x00b8, B:35:0x00ad] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x0188  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String str;
        String str2;
        m0 m0VarO;
        m0 m0VarO2;
        String str3;
        Object next;
        Order order;
        Order order2;
        int i2 = this.f61204a;
        int i3 = 3;
        int i4 = 1;
        g gVar = this.b;
        switch (i2) {
            case 0:
                if (gVar.C0 == TrackingStatus.TRACKABLE) {
                    return (Unit) gVar.g2.invoke();
                }
                gVar.f2.invoke();
                return Unit.f87273a;
            case 1:
                gVar.G.getClass();
                gVar.e2.invoke();
                return Unit.f87273a;
            case 2:
                return gVar.g1;
            case 3:
                gVar.p4(gVar.S);
                return Unit.f87273a;
            case 4:
                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) gVar.H).a())) {
                    in.swiggy.android.viewmodelfactoryutils.error.e.f((in.swiggy.android.viewmodelfactoryutils.error.l) gVar.y1.getF87262a(), new in.swiggy.android.tejas.commons.error.g(3, 4, null, null), null, null, false, 14);
                } else {
                    gVar.g1.W3(4, gVar.p1, gVar.B);
                }
                return Unit.f87273a;
            case 5:
                in.swiggy.android.viewmodelfactoryutils.error.l lVar = new in.swiggy.android.viewmodelfactoryutils.error.l("", new a(gVar, 2), new a(gVar, i3));
                dagger.a aVar = gVar.x1;
                if (aVar != null) {
                    ((dagger.b) aVar.get()).injectMembers(lVar);
                    return lVar;
                }
                Intrinsics.l("toingErrorVmFactoryMembersInjector");
                throw null;
            case 6:
                String str4 = gVar.S;
                ObservableField observableField = gVar.U;
                if (str4 != null) {
                    str = str4;
                } else {
                    Object obj = observableField.b;
                    str = obj != null ? ((Order) obj).mOrderId : "";
                }
                Object obj2 = observableField.b;
                if (obj2 != null) {
                    in.swiggy.android.orderdetails.controllerservices.impl.a aVar2 = gVar.E;
                    Order order3 = (Order) obj2;
                    boolean z = gVar.U1.b;
                    in.swiggy.android.commoninterfaces.l lVar2 = aVar2.f61171c;
                    if (lVar2 == null) {
                        Intrinsics.l("webConstants");
                        throw null;
                    }
                    String str5 = ((in.swiggy.android.feature.web.a) lVar2).q;
                    if (lVar2 == null) {
                        Intrinsics.l("webConstants");
                        throw null;
                    }
                    String str6 = ((in.swiggy.android.feature.web.a) lVar2).u;
                    String str7 = order3.categoryInfo;
                    str5.getClass();
                    str6.getClass();
                    Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                    ref$ObjectRef.f87429a = str5;
                    in.swiggy.android.accounts.utils.a aVar3 = new in.swiggy.android.accounts.utils.a(ref$ObjectRef, str6, str5, i4);
                    if (str7 != null && !StringsKt.T(str7)) {
                        aVar3.invoke(str7);
                    }
                    String str8 = (String) ref$ObjectRef.f87429a;
                    m mVar = aVar2.f61170a;
                    String strO = androidx.camera.camera2.internal.l.o(str8, order3.mOrderId);
                    if (z) {
                        Uri uri = Uri.parse(strO);
                        uri.getClass();
                        strO = in.swiggy.android.tejas.utils.e.a(uri, "splitOrder", "true").toString();
                        strO.getClass();
                    }
                    LynxData lynxData = new LynxData(strO.concat("&fromOrderDetails=true"), false, 1992, null, null, null, false, null, AnalyticsEvent.EVENT_TYPE_LIMIT, null);
                    int requestCode = lynxData.getRequestCode();
                    Context context = mVar.getContext();
                    context.getClass();
                    Intent intent = new Intent(context, (Class<?>) LynxActivity.class);
                    intent.putExtras(new n(lynxData, false, null, null, null, null, null, 126).b());
                    if (requestCode == -9) {
                        mVar.q0(intent);
                    } else {
                        mVar.C(intent, requestCode);
                    }
                    gVar.b4().d(gVar.b4().f(9999, "order-details", "click-help", str, gVar.K2()));
                }
                return Unit.f87273a;
            case 7:
                ObservableField observableField2 = gVar.U;
                if (observableField2.b != null) {
                    in.swiggy.android.analytics.interfaces.a aVarB4 = gVar.b4();
                    Order order4 = (Order) observableField2.b;
                    in.swiggy.android.analytics.gtm.c cVarT = aVarB4.t("order-details", "click-restaurant-cta", order4 != null ? order4.d().mId : null, 9999);
                    cVarT.getClass();
                    gVar.b4().d(cVarT);
                    in.swiggy.android.orderdetails.controllerservices.impl.a aVar4 = gVar.E;
                    Order order5 = (Order) observableField2.b;
                    String str9 = order5 != null ? order5.d().mId : null;
                    aVar4.getClass();
                    HashMap mapE = p0.e(new Pair("launch_source", "order-details"));
                    Restaurant restaurant = new Restaurant();
                    restaurant.mId = str9;
                    in.swiggy.android.listingkit.interfaces.k.v(aVar4.b, "DEEPLINK", in.swiggy.android.menucommons.generator.b.a(new in.swiggy.android.menucommons.generator.a(new RestaurantEntity(restaurant, null, null, null, null, null, false, null, null, 510, null), mapE), null), null, 4);
                }
                return Unit.f87273a;
            case 8:
                ObservableField observableField3 = gVar.U;
                Order order6 = (Order) observableField3.b;
                ICartServiceProvider iCartServiceProvider = gVar.M;
                if (iCartServiceProvider == null) {
                    Intrinsics.l("cartServiceProvider");
                    throw null;
                }
                if (order6 == null || (str = order6.d().mId) == null) {
                    String str10 = order6 != null ? order6.mRestaurantId : null;
                    str2 = str10 != null ? str10 : "";
                }
                ICartService cartServiceForRestaurant = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iCartServiceProvider, str2);
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = cartServiceForRestaurant.getCart();
                if (cart == null || !cart.isEmpty()) {
                    if (x.q((cart == null || (m0VarO2 = cart.o()) == null) ? null : m0VarO2.c(), order6 != null ? order6.d().mId : null, true)) {
                        w.e("OrderDetailsFragment", "On Reorder cartData empty");
                        gVar.r4(order6, cartServiceForRestaurant);
                    } else {
                        w.e("OrderDetailsFragment", "On Reorder cartData having items ");
                        in.swiggy.android.feature.collection.compose.b bVar = new in.swiggy.android.feature.collection.compose.b(27, gVar, order6, cartServiceForRestaurant);
                        in.swiggy.android.mxn.grid.nativemxn.i iVar = new in.swiggy.android.mxn.grid.nativemxn.i(24);
                        in.swiggy.android.orderdetails.controllerservices.impl.a aVar5 = gVar.E;
                        String strF = (cart == null || (m0VarO = cart.o()) == null) ? null : m0VarO.f();
                        aVar5.getClass();
                        try {
                            in.swiggy.android.mvvm.services.k kVar = aVar5.f61173e;
                            if (kVar == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            String string = kVar.getString(in.swiggy.android.orderdetails.i.another_restaurant_has_cart_title);
                            in.swiggy.android.mvvm.services.k kVar2 = aVar5.f61173e;
                            if (kVar2 == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            String strD = kVar2.d(in.swiggy.android.orderdetails.i.another_restaurant_has_cart_description, strF, order6 != null ? order6.d().mName : null);
                            in.swiggy.android.mvvm.services.k kVar3 = aVar5.f61173e;
                            if (kVar3 == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            String string2 = kVar3.getString(in.swiggy.android.orderdetails.i.restaurant_has_cart_positive_button);
                            in.swiggy.android.mvvm.services.k kVar4 = aVar5.f61173e;
                            if (kVar4 == null) {
                                Intrinsics.l("resourcesService");
                                throw null;
                            }
                            String string3 = kVar4.getString(in.swiggy.android.orderdetails.i.restaurant_has_cart_negative_button);
                            if (aVar5.f61172d == null) {
                                Intrinsics.l("differentialAppExperienceProvider");
                                throw null;
                            }
                            CustomDialogV4 customDialogV4N = in.swiggy.android.commonsui.ui.fragment.e.N(string, strD, string2, string3, ThemeType.DEFAULT, 768);
                            in.swiggy.android.dodineoutwidgets.di.a.M(customDialogV4N, aVar5.f61170a.getSupportFragmentManager(), "cartAlertDialog", false);
                            customDialogV4N.Q = new in.swiggy.android.dochatbot.databinding.b(bVar, iVar);
                        } catch (Exception e2) {
                            w.l("Swiggy", e2);
                        }
                    }
                } else {
                    w.e("OrderDetailsFragment", "On Reorder cartData empty");
                    gVar.r4(order6, cartServiceForRestaurant);
                }
                in.swiggy.android.analytics.interfaces.a aVarB5 = gVar.b4();
                Order order7 = (Order) observableField3.b;
                in.swiggy.android.analytics.gtm.c cVarF = aVarB5.f(9999, "order-details", "click-reorder", order7 != null ? order7.mOrderId : null, gVar.K2());
                cVarF.getClass();
                gVar.b4().d(cVarF);
                return Unit.f87273a;
            default:
                in.swiggy.android.analytics.interfaces.a aVarB6 = gVar.b4();
                in.swiggy.android.orderdetails.controllerservices.impl.a aVar6 = gVar.E;
                ObservableField observableField4 = gVar.U;
                Order order8 = (Order) observableField4.b;
                in.swiggy.android.analytics.gtm.c cVarF2 = aVarB6.f(9999, "order-details", "click-track", order8 != null ? order8.mOrderId : null, gVar.K2());
                cVarF2.getClass();
                gVar.b4().d(cVarF2);
                if (gVar.V) {
                    aVar6.f61170a.getActivity().finish();
                    return Unit.f87273a;
                }
                Order order9 = (Order) observableField4.b;
                if (order9 == null) {
                    return null;
                }
                List<Order> list = order9.childOrders;
                if (list == null || !(!list.isEmpty())) {
                    str3 = order9.mOrderId;
                } else {
                    List<Order> list2 = order9.childOrders;
                    list2.getClass();
                    Iterator<T> it = list2.iterator();
                    do {
                        if (it.hasNext()) {
                            next = it.next();
                            order2 = (Order) next;
                            order2.getClass();
                        } else {
                            next = null;
                        }
                        order = (Order) next;
                        if (order != null) {
                            str3 = order.mOrderId;
                        } else {
                            str3 = null;
                        }
                    } while (!g.v4(order2));
                    order = (Order) next;
                    if (order != null) {
                        str3 = order.mOrderId;
                    } else {
                        str3 = null;
                    }
                }
                in.swiggy.android.listingkit.interfaces.k.v(aVar6.b, "DEEPLINK", defpackage.w.k("swiggy://track-order/", str3), null, 4);
                return Unit.f87273a;
        }
    }
}
