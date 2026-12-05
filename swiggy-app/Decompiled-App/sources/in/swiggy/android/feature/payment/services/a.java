package in.swiggy.android.feature.payment.services;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.os.Build;
import android.util.AndroidRuntimeException;
import android.webkit.CookieManager;
import androidx.camera.core.impl.utils.executor.i;
import androidx.compose.animation.core.j0;
import androidx.fragment.app.FragmentActivity;
import androidx.work.impl.model.z;
import com.facebook.appevents.internal.e;
import com.facebook.appevents.j;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.moengage.core.internal.utils.f;
import in.swiggy.android.analytics.appsflyer.g;
import in.swiggy.android.commoninterfaces.l;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsFeature.orderIdStore.BusinessLine;
import in.swiggy.android.compass.defaulting.d;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver;
import in.swiggy.android.discovery.services.b0;
import in.swiggy.android.payment.CartObject;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartContext;
import in.swiggy.android.swiggylynx.plugin.SwiggyLynxPluginData;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.widget.multisizemxn.item.n;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import in.swiggy.koordinates.compass.core.b;
import in.swiggy.koordinates.compass.core.dataModels.q;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.k;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.feature.payment.services.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMroCartService f49692a;
    public final ICartOperationsService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f49693c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f49694d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f49695e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.nps.service.a f49696f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f49697g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f49698h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SharedPreferences f49699i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final l f49700j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f f49701k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final d f49702l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a f49703m;
    public final in.swiggy.android.commonsFeature.orderIdStore.liveOrder.a n;
    public final IFeatureFlags o;
    public final dagger.a p;
    public final in.swiggy.android.commonapp.worker.a q;
    public final in.swiggy.android.commoninterfaces.d r;

    public a(IMroCartService iMroCartService, ICartOperationsService iCartOperationsService, c cVar, b bVar, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.repositories.nps.service.a aVar2, in.swiggy.android.analytics.impl.a aVar3, in.swiggy.android.analytics.interfaces.a aVar4, SharedPreferences sharedPreferences, l lVar, LocationManager locationManager, f fVar, d dVar, in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar5, in.swiggy.android.commonsFeature.orderIdStore.liveOrder.a aVar6, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.a aVar7, dagger.a aVar8, in.swiggy.android.commonapp.worker.a aVar9, in.swiggy.android.commoninterfaces.d dVar2) {
        iMroCartService.getClass();
        iCartOperationsService.getClass();
        cVar.getClass();
        bVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        sharedPreferences.getClass();
        lVar.getClass();
        locationManager.getClass();
        dVar.getClass();
        aVar5.getClass();
        aVar6.getClass();
        iFeatureFlags.getClass();
        aVar7.getClass();
        aVar8.getClass();
        aVar9.getClass();
        dVar2.getClass();
        this.f49692a = iMroCartService;
        this.b = iCartOperationsService;
        this.f49693c = cVar;
        this.f49694d = bVar;
        this.f49695e = aVar;
        this.f49696f = aVar2;
        this.f49697g = aVar3;
        this.f49698h = aVar4;
        this.f49699i = sharedPreferences;
        this.f49700j = lVar;
        this.f49701k = fVar;
        this.f49702l = dVar;
        this.f49703m = aVar5;
        this.n = aVar6;
        this.o = iFeatureFlags;
        this.p = aVar8;
        this.q = aVar9;
        this.r = dVar2;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x025b  */
    /* JADX WARN: Code duplicated, block: B:136:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:241:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:243:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:244:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:246:0x05f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:247:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:250:0x0600  */
    /* JADX WARN: Code duplicated, block: B:254:0x060a  */
    public final void a(String str, String str2, String str3, String str4, FragmentActivity fragmentActivity) {
        Object obj;
        Object obj2;
        in.swiggy.android.repositories.interfaces.a aVar;
        String str5;
        IFeatureFlags iFeatureFlags;
        in.swiggy.android.tejas.feature.order.model.network.serialized.a aVar2;
        String str6;
        boolean z;
        Address addressM;
        List orders;
        in.swiggy.android.tejas.feature.order.model.network.serialized.a aVar3;
        List orderJobs;
        String str7;
        IFeatureFlags iFeatureFlags2;
        int i2;
        ICartOperationsService iCartOperationsService;
        String value;
        SharedPreferences sharedPreferences;
        int i3;
        List orderSubscriptions;
        List orderSubscriptions2;
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a aVar4;
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a.C0104a planDetails;
        in.swiggy.android.tejas.feature.search.models.network.response.suggestions.c.a planConfirmationCta;
        String link;
        String str8;
        Object failure;
        String str9 = str;
        String str10 = str3;
        fragmentActivity.getClass();
        Order orderX = str9 != null ? h.x(str9) : null;
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.b bVar = (in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.b) m.t().a(str9, in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.b.class);
        in.swiggy.android.tejas.feature.order.model.network.serialized.a aVarS = str2 != null ? in.swiggy.android.widget.griddishfirst.view.di.a.s(str2) : null;
        SharedPreferences sharedPreferences2 = this.f49699i;
        boolean zC = j.C(Boolean.valueOf(x.q(sharedPreferences2.getString("last_order_business_line", null), "dash", true)));
        Boolean boolValueOf = Boolean.valueOf(x.q(sharedPreferences2.getString("last_order_business_line", null), "dash", true));
        Boolean bool = Boolean.TRUE;
        boolean z2 = boolValueOf.equals(bool) && Boolean.valueOf(x.q(sharedPreferences2.getString("last_order_category", null), "instamart", true)).equals(bool);
        String strD = d(orderX, aVarS, str10);
        in.swiggy.android.repositories.interfaces.a aVar5 = this.f49695e;
        b bVar2 = this.f49694d;
        IFeatureFlags iFeatureFlags3 = this.o;
        in.swiggy.android.commonsFeature.orderIdStore.liveOrder.a aVar6 = this.n;
        if (zC) {
            String str11 = ((in.swiggy.koordinates.compass.impl.c) bVar2).f85008d;
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = b().getCart();
            obj2 = "instamart";
            aVar2 = aVarS;
            str6 = "last_order_category";
            obj = "dash";
            aVar = aVar5;
            str5 = "";
            iFeatureFlags = iFeatureFlags3;
            com.bumptech.glide.f.O(new j0(cart != null ? cart.M() : null, strD, str11, this, 28));
            in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = b().getCart();
            in.swiggy.android.analytics.impl.a aVar7 = this.f49697g;
            aVar7.getClass();
            try {
                if (aVar7.a().f29959f.b()) {
                    in.swiggy.android.analytics.appsflyer.b bVarA = aVar7.a();
                    HashMap mapF = bVarA.f(cart2, orderX);
                    z = true;
                    try {
                        str8 = strD;
                        try {
                            bVarA.a(g.f29965j.Q(bVarA.f29958e), mapF);
                            if (orderX.isDormantUser) {
                                bVarA.a("af_food_du_purchase", mapF);
                            }
                        } catch (Throwable th) {
                            th = th;
                            in.swiggy.android.analytics.impl.a.i(th);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str8 = strD;
                    }
                } else {
                    str8 = strD;
                    z = true;
                }
            } catch (Throwable th3) {
                th = th3;
                str8 = strD;
                z = true;
            }
            try {
                if (aVar7.c().y()) {
                    aVar7.c().G(orderX);
                }
            } catch (Throwable th4) {
                in.swiggy.android.analytics.impl.a.i(th4);
            }
            try {
                ((in.swiggy.android.analytics.thirdparty.a) aVar7.b()).getClass();
                ((in.swiggy.android.analytics.thirdparty.a) aVar7.b()).k(cart2, orderX);
            } catch (Throwable th5) {
                in.swiggy.android.analytics.impl.a.i(th5);
            }
            String strB = ((in.swiggy.android.repositories.saveablecontexts.h) ((in.swiggy.android.repositories.interfaces.b) this.f49701k.f24608a)).b("private_brands_restaurant_ids", str5);
            in.swiggy.android.dls.compose.filterchip.dropdown.a aVar8 = new in.swiggy.android.dls.compose.filterchip.dropdown.a(4, strB, orderX, this);
            if (com.google.android.play.core.appupdate.b.v0(strB)) {
                aVar8.invoke(strB);
            }
            try {
                k kVar = Result.b;
                failure = str9 != null ? in.swiggy.android.tejas.commons.utils.a.a().a(str9, in.swiggy.android.tejas.feature.order.legacy.model.Order.class) : null;
            } catch (Throwable th6) {
                k kVar2 = Result.b;
                failure = new Result.Failure(th6);
            }
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            in.swiggy.android.tejas.feature.order.legacy.model.Order order = (in.swiggy.android.tejas.feature.order.legacy.model.Order) failure;
            aVar7.getClass();
            try {
                ((in.swiggy.android.analytics.thirdparty.a) aVar7.b()).getClass();
                ((in.swiggy.android.analytics.thirdparty.a) aVar7.b()).c(order);
            } catch (Throwable th7) {
                in.swiggy.android.analytics.impl.a.i(th7);
            }
            if ("true".equalsIgnoreCase(orderX != null ? orderX.mIsFirstOrder : null)) {
                aVar7.getClass();
                try {
                    if (aVar7.a().f29959f.b()) {
                        aVar7.a().e(orderX);
                    }
                } catch (Throwable th8) {
                    in.swiggy.android.analytics.impl.a.i(th8);
                }
                in.swiggy.android.repositories.cart.interfaces.cart.a cart3 = b().getCart();
                aVar7.getClass();
                try {
                    ((in.swiggy.android.analytics.thirdparty.a) aVar7.b()).getClass();
                    ((in.swiggy.android.analytics.thirdparty.a) aVar7.b()).p(cart3, orderX);
                } catch (Throwable th9) {
                    in.swiggy.android.analytics.impl.a.i(th9);
                }
                aVar7.getClass();
                try {
                    if (aVar7.c().y()) {
                        aVar7.c().A(orderX);
                    }
                } catch (Throwable th10) {
                    in.swiggy.android.analytics.impl.a.i(th10);
                }
                this.f49698h.a(this.f49698h.f(9999, "payment", "first-transaction", str8, ((in.swiggy.android.repositories.saveablecontexts.f) aVar).t()));
            }
            if (!com.facebook.appevents.f.b && orderX != null) {
                if (orderX.isBulkOrder.booleanValue()) {
                    List<Order> list = orderX.childOrders;
                    list.getClass();
                    if (list.isEmpty()) {
                        String str12 = orderX.mOrderId;
                        str12.getClass();
                        aVar6.a(str12, BusinessLine.FOOD);
                    } else {
                        List<Order> list2 = orderX.childOrders;
                        if (list2 != null) {
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                String str13 = ((Order) it.next()).mOrderId;
                                str13.getClass();
                                aVar6.a(str13, BusinessLine.FOOD);
                            }
                        }
                    }
                } else {
                    String str14 = orderX.mOrderId;
                    str14.getClass();
                    aVar6.a(str14, BusinessLine.FOOD);
                }
            }
            in.swiggy.android.repositories.cart.interfaces.cart.a cart4 = b().getCart();
            h(cart4 != null ? cart4.M() : null);
        } else {
            obj = "dash";
            obj2 = "instamart";
            aVar = aVar5;
            str5 = "";
            iFeatureFlags = iFeatureFlags3;
            aVar2 = aVarS;
            str6 = "last_order_category";
            z = true;
            if (z2) {
                if (k.a.B(iFeatureFlags) && Intrinsics.e(str10, "HomeActivityViewModel")) {
                    if (aVar2 != null) {
                        List orderJobs2 = aVar2.getOrderJobs();
                        in.swiggy.android.tejas.feature.order.model.network.serialized.b bVar3 = orderJobs2 != null ? (in.swiggy.android.tejas.feature.order.model.network.serialized.b) CollectionsKt.firstOrNull(orderJobs2) : null;
                        in.swiggy.android.tejas.feature.order.model.network.j jVar = (in.swiggy.android.tejas.feature.order.model.network.j) m.t().a(bVar3 != null ? bVar3.getMetadata() : null, in.swiggy.android.tejas.feature.order.model.network.j.class);
                        addressM = n.M(jVar != null ? jVar.getAddress() : null);
                    } else {
                        addressM = null;
                    }
                } else if (str9 != null) {
                    in.swiggy.android.tejas.feature.order.model.network.serialized.d dVar = (in.swiggy.android.tejas.feature.order.model.network.serialized.d) m.t().a(str9.toString(), in.swiggy.android.tejas.feature.order.model.network.serialized.d.class);
                    in.swiggy.android.tejas.feature.order.model.network.serialized.b bVar4 = (dVar == null || (orders = dVar.getOrders()) == null || (aVar3 = (in.swiggy.android.tejas.feature.order.model.network.serialized.a) CollectionsKt.firstOrNull(orders)) == null || (orderJobs = aVar3.getOrderJobs()) == null) ? null : (in.swiggy.android.tejas.feature.order.model.network.serialized.b) CollectionsKt.firstOrNull(orderJobs);
                    in.swiggy.android.tejas.feature.order.model.network.j jVar2 = (in.swiggy.android.tejas.feature.order.model.network.j) m.t().a(bVar4 != null ? bVar4.getMetadata() : null, in.swiggy.android.tejas.feature.order.model.network.j.class);
                    addressM = n.M(jVar2 != null ? jVar2.getAddress() : null);
                } else {
                    addressM = null;
                }
                com.bumptech.glide.f.O(new j0(addressM, strD, ((in.swiggy.koordinates.compass.impl.c) bVar2).f85008d, this, 28));
                if (strD != null) {
                    aVar6.a(strD, BusinessLine.DASH);
                }
                h(addressM);
            }
        }
        String str15 = (bVar == null || (orderSubscriptions = bVar.getOrderSubscriptions()) == null || (orderSubscriptions.isEmpty() ^ true) != z || (orderSubscriptions2 = bVar.getOrderSubscriptions()) == null || (aVar4 = (in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a) orderSubscriptions2.get(0)) == null || (planDetails = aVar4.getPlanDetails()) == null || (planConfirmationCta = planDetails.getPlanConfirmationCta()) == null || (link = planConfirmationCta.getLink()) == null) ? str5 : link;
        if (!com.google.android.play.core.appupdate.b.v0(str15)) {
            if (str9 != null || str2 != null) {
                String string = sharedPreferences2.getString("last_order_business_line", null);
                String strO = string != null ? o6.o(string) : null;
                str7 = str6;
                String string2 = sharedPreferences2.getString(str7, null);
                String strO2 = string2 != null ? o6.o(string2) : null;
                String strD2 = d(orderX, aVar2, str10);
                if (Intrinsics.e(strO, obj)) {
                    boolean zE = Intrinsics.e(strO2, obj2);
                    l lVar = this.f49700j;
                    if (zE) {
                        iFeatureFlags2 = iFeatureFlags;
                        if (j.O(iFeatureFlags2.getValue("enable_track_convergence"), false)) {
                            int i4 = TrackOrderActivity.N;
                            in.swiggy.android.mxn.feature.floatingwidget.view.a.f(fragmentActivity, strD2, null);
                        } else {
                            LynxData lynxData = new LynxData(androidx.camera.camera2.internal.l.o(((in.swiggy.android.feature.web.a) lVar).y, strD2), false, 0, null, null, null, false, androidx.compose.ui.unit.a.p("showInAppRating", "true"), 126, null);
                            int requestCode = lynxData.getRequestCode();
                            Intent intent = new Intent(fragmentActivity, (Class<?>) LynxActivity.class);
                            intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
                            if (requestCode == -9) {
                                fragmentActivity.startActivity(intent, null);
                            } else {
                                fragmentActivity.startActivityForResult(intent, requestCode, null);
                            }
                        }
                    } else {
                        iFeatureFlags2 = iFeatureFlags;
                        if (x.q(strO2, "instamax", true)) {
                            LynxData lynxData2 = new LynxData(androidx.camera.camera2.internal.l.o(((in.swiggy.android.feature.web.a) lVar).A, strD2), false, 0, null, null, null, false, null, 254, null);
                            int requestCode2 = lynxData2.getRequestCode();
                            Intent intent2 = new Intent(fragmentActivity, (Class<?>) LynxActivity.class);
                            intent2.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData2, false, null, null, null, null, null, 126).b());
                            if (requestCode2 == -9) {
                                fragmentActivity.startActivity(intent2, null);
                            } else {
                                fragmentActivity.startActivityForResult(intent2, requestCode2, null);
                            }
                        } else if (x.q(strO2, "insanelygood", true)) {
                            LynxData lynxData3 = new LynxData(androidx.camera.camera2.internal.l.o(((in.swiggy.android.feature.web.a) lVar).B, strD2), false, 0, null, null, null, false, null, 254, null);
                            int requestCode3 = lynxData3.getRequestCode();
                            Intent intent3 = new Intent(fragmentActivity, (Class<?>) LynxActivity.class);
                            intent3.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData3, false, null, null, null, null, null, 126).b());
                            if (requestCode3 == -9) {
                                fragmentActivity.startActivity(intent3, null);
                            } else {
                                fragmentActivity.startActivityForResult(intent3, requestCode3, null);
                            }
                        } else if (x.q(strO2, "genie", true)) {
                            LynxData lynxData4 = new LynxData(androidx.camera.camera2.internal.l.o(((in.swiggy.android.feature.web.a) lVar).z, strD2), false, 0, null, null, null, false, null, 254, null);
                            int requestCode4 = lynxData4.getRequestCode();
                            Intent intent4 = new Intent(fragmentActivity, (Class<?>) LynxActivity.class);
                            intent4.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData4, false, null, null, null, null, null, 126).b());
                            if (requestCode4 == -9) {
                                fragmentActivity.startActivity(intent4, null);
                            } else {
                                fragmentActivity.startActivityForResult(intent4, requestCode4, null);
                            }
                        } else if (strD2 != null) {
                            int i5 = DashActivity.n;
                            in.swiggy.android.widget.instamart.item.kit.marker.c.v(fragmentActivity, 2, strD2);
                        }
                    }
                } else {
                    iFeatureFlags2 = iFeatureFlags;
                    int i6 = TrackOrderActivity.N;
                    in.swiggy.android.mxn.feature.floatingwidget.view.a.d(fragmentActivity, orderX, str10, str4, false);
                }
                boolean zV0 = com.google.android.play.core.appupdate.b.v0(((in.swiggy.android.repositories.saveablecontexts.f) aVar).t());
                in.swiggy.android.commons.utils.contextservice.b bVar5 = (in.swiggy.android.commons.utils.contextservice.b) this.f49693c;
                bVar5.u();
                String upperCase = Build.MANUFACTURER.toUpperCase();
                upperCase.getClass();
                bVar5.u();
                String strS = z.s();
                strS.getClass();
                this.q.getClass();
                i2 = 0;
                i.j0(fragmentActivity, false, zV0, upperCase, strS);
            }
            iCartOperationsService = this.b;
            if (zC) {
                iCartOperationsService.clearAllFoodCartsForAllScopes();
                sharedPreferences = this.f49696f.f62814a.f62813a;
                i3 = sharedPreferences.getInt("android_nps_local_order_count", i2);
                if (i3 <= 3) {
                    sharedPreferences.edit().putInt("android_nps_local_order_count", i3 + 1).apply();
                } else {
                    sharedPreferences.edit().putInt("android_nps_local_order_count", i2).apply();
                }
                com.bumptech.glide.f.O(new in.swiggy.android.feature.home.b(8, this, orderX));
            } else if (z2) {
                iCartOperationsService.clearInstamartCart();
            }
            value = iFeatureFlags2.getValue("order_confirmed_pending_cart_clear_enabled");
            if (value == null) {
                value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            if (j.O(value, false)) {
                SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
                editorEdit.remove("order_confirmed_pending_cart_clear");
                editorEdit.apply();
            }
            SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
            editorEdit2.remove("last_order_business_line");
            editorEdit2.remove(str7);
            editorEdit2.apply();
            e.P(sharedPreferences2, "is_custom_flow_cart", Boolean.FALSE);
        }
        if (str9 == null) {
            str9 = str5;
        }
        String str16 = str4 == null ? str5 : str4;
        if (str10 == null) {
            str10 = str5;
        }
        LynxData lynxData5 = new LynxData(str15, false, 0, null, null, null, false, null, 254, null);
        int requestCode5 = lynxData5.getRequestCode();
        Intent intent5 = new Intent(fragmentActivity, (Class<?>) LynxActivity.class);
        intent5.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData5, false, null, str9, str16, str10, null, 6).b());
        if (requestCode5 == -9) {
            fragmentActivity.startActivity(intent5, null);
        } else {
            fragmentActivity.startActivityForResult(intent5, requestCode5, null);
        }
        iFeatureFlags2 = iFeatureFlags;
        str7 = str6;
        i2 = 0;
        iCartOperationsService = this.b;
        if (zC) {
            iCartOperationsService.clearAllFoodCartsForAllScopes();
            sharedPreferences = this.f49696f.f62814a.f62813a;
            i3 = sharedPreferences.getInt("android_nps_local_order_count", i2);
            if (i3 <= 3) {
                sharedPreferences.edit().putInt("android_nps_local_order_count", i3 + 1).apply();
            } else {
                sharedPreferences.edit().putInt("android_nps_local_order_count", i2).apply();
            }
            com.bumptech.glide.f.O(new in.swiggy.android.feature.home.b(8, this, orderX));
        } else if (z2) {
            iCartOperationsService.clearInstamartCart();
        }
        value = iFeatureFlags2.getValue("order_confirmed_pending_cart_clear_enabled");
        if (value == null) {
            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
        if (j.O(value, false)) {
            SharedPreferences.Editor editorEdit3 = sharedPreferences2.edit();
            editorEdit3.remove("order_confirmed_pending_cart_clear");
            editorEdit3.apply();
        }
        SharedPreferences.Editor editorEdit4 = sharedPreferences2.edit();
        editorEdit4.remove("last_order_business_line");
        editorEdit4.remove(str7);
        editorEdit4.apply();
        e.P(sharedPreferences2, "is_custom_flow_cart", Boolean.FALSE);
    }

    public final ICartService b() {
        return this.f49692a.getCartService(new MroCartContext("", null, 2, null));
    }

    public final LynxData c(SharedPreferences sharedPreferences, String str, String str2, String str3) {
        String string;
        sharedPreferences.getClass();
        String string2 = sharedPreferences.getString("web_payment_url", "");
        if (string2 == null) {
            string2 = "";
        }
        if (!com.google.android.play.core.appupdate.b.v0(string2)) {
            this.r.getClass();
            string2 = "https://payments.swiggy.com";
        }
        String str4 = string2;
        e();
        Set setB = x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData(null));
        LinkedHashMap linkedHashMapI = p0.i(new Pair("cartAddressId", ""), new Pair("marketplaceId", "1"), new Pair("marketplaceCategory", "FOOD"), new Pair("cityid", str2), new Pair("planid", str), new Pair("quantity", "1"), new Pair(SubscriptionPurchaseResolver.QUERY_PARAM_BL, "swiggy_super"), new Pair("x-web-checkout-flow", "payment"), new Pair("accessibility-enabled", String.valueOf(((in.swiggy.android.commons.utils.contextservice.b) this.f49693c).H())));
        linkedHashMapI.put("postPaymentRedirectionLink", str3 != null ? str3 : "");
        if (x.x(str4, "https://payments-staging.swiggy.com", false) && (string = sharedPreferences.getString("payment-secret-key", "22ZsWnFBjrQc2vu6eqQE")) != null && !StringsKt.T(string)) {
            linkedHashMapI.put("payment-secret-key", string);
        }
        LynxData lynxData = new LynxData(str4, false, 409, linkedHashMapI, setB, null, false, null, 226, null);
        if (Intrinsics.e(sharedPreferences.getString("cookies_remove_web_payment", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), "true")) {
            try {
                CookieManager cookieManager = CookieManager.getInstance();
                String cookie = cookieManager.getCookie(str4);
                w.e("PaymentCartObjectServiceImpl", cookie);
                if (cookie != null) {
                    for (String str5 : (String[]) new Regex(";").i(cookie).toArray(new String[0])) {
                        String[] strArr = (String[]) new Regex("=").i(str5).toArray(new String[0]);
                        if (Intrinsics.e(StringsKt.u0(strArr[0]).toString(), "x-web-checkout-flow")) {
                            cookieManager.setCookie(str4, strArr[0] + "=;");
                            break;
                        }
                    }
                }
                w.e("PaymentCartObjectServiceImpl", cookieManager.getCookie(str4));
                return lynxData;
            } catch (AndroidRuntimeException e2) {
                w.l("PaymentCartObjectServiceImpl", e2);
            }
        }
        return lynxData;
    }

    public final String d(Order order, in.swiggy.android.tejas.feature.order.model.network.serialized.a aVar, String str) {
        if (k.a.B(this.o) && Intrinsics.e(str, "HomeActivityViewModel")) {
            if (j.C(Boolean.valueOf(x.q(this.f49699i.getString("last_order_business_line", null), "dash", true)))) {
                if (order != null) {
                    return order.mOrderId;
                }
            } else if (aVar != null) {
                return aVar.getId();
            }
        } else if (order != null) {
            return order.mOrderId;
        }
        return null;
    }

    public final CartObject e() {
        CartObject cartObject;
        m0 m0VarO;
        m0 m0VarO2;
        Address addressM;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = b().getCart();
        Boolean boolValueOf = null;
        in.swiggy.android.repositories.interfaces.a aVar = this.f49695e;
        dagger.a aVar2 = this.p;
        if (cart == null || b().getCart().j0() == null) {
            String strF = f();
            String strT = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).t();
            strT.getClass();
            cartObject = new CartObject(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, strF, 0, null, null, strT, ((in.swiggy.android.dataencryption.userdetails.g) aVar2.get()).d(), ((in.swiggy.android.dataencryption.userdetails.g) aVar2.get()).f());
        } else {
            double dA = b().getCart().j0().a();
            double dB = b().getCart().j0().b();
            String value = b().getCartType().getValue();
            String strF2 = f();
            int iA0 = b().getCart().a0();
            String strK0 = b().getCart().k0();
            in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = b().getCart();
            String id = (cart2 == null || (addressM = cart2.M()) == null) ? null : addressM.getId();
            String strT2 = ((in.swiggy.android.repositories.saveablecontexts.f) aVar).t();
            strT2.getClass();
            cartObject = new CartObject(dA, dB, value, strF2, iA0, strK0, id, strT2, ((in.swiggy.android.dataencryption.userdetails.g) aVar2.get()).d(), ((in.swiggy.android.dataencryption.userdetails.g) aVar2.get()).f());
            try {
                in.swiggy.android.commons.utils.c.x(b());
            } catch (Exception e2) {
                w.l("PaymentCartObjectServiceImpl", e2);
            }
            String str = b().getCart().j0().cartId;
        }
        in.swiggy.android.repositories.saveablecontexts.f fVar = (in.swiggy.android.repositories.saveablecontexts.f) aVar;
        String strT3 = fVar.t();
        strT3.getClass();
        cartObject.a(strT3);
        cartObject.b(((in.swiggy.android.dataencryption.userdetails.g) aVar2.get()).d());
        cartObject.c(((in.swiggy.android.dataencryption.userdetails.g) aVar2.get()).f());
        fVar.Z();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart3 = b().getCart();
        if (cart3 != null && (m0VarO2 = cart3.o()) != null) {
            m0VarO2.c();
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart4 = b().getCart();
        if (cart4 != null && (m0VarO = cart4.o()) != null) {
            boolValueOf = Boolean.valueOf(m0VarO.isCafe);
        }
        Intrinsics.e(boolValueOf, Boolean.TRUE);
        in.swiggy.koordinates.compass.core.dataModels.j jVar = (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f49694d).f85010f.getValue();
        if (jVar.b instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
            double d2 = jVar.f84864a.f85061a;
        }
        in.swiggy.android.compass.defaulting.e eVar = this.f49702l.f33064h;
        return cartObject;
    }

    public final String f() {
        if (b().getCart() != null && b().getCart().M() != null) {
            return b().getCart().M().getId();
        }
        b bVar = this.f49694d;
        bVar.getClass();
        q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
        if (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) {
            return ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).a();
        }
        return null;
    }

    public final void g(Activity activity) {
        activity.getClass();
        LynxData lynxData = new LynxData(((in.swiggy.android.feature.web.a) this.f49700j).M, false, 0, null, x0.b(new SwiggyLynxPluginData.PaymentLynxPluginData("payment")), null, false, null, 238, null);
        int requestCode = lynxData.getRequestCode();
        Intent intent = new Intent(activity, (Class<?>) LynxActivity.class);
        intent.putExtras(new in.swiggy.android.swiggylynx.ui.n(lynxData, false, null, null, null, null, null, 126).b());
        if (requestCode == -9) {
            activity.startActivity(intent, null);
        } else {
            activity.startActivityForResult(intent, requestCode, null);
        }
    }

    public final void h(Address address) {
        String id = address != null ? address.getId() : null;
        if (!Intrinsics.e(address != null ? Boolean.valueOf(b0.P(address.Y())) : null, Boolean.TRUE) || id == null) {
            return;
        }
        ((in.swiggy.koordinates.compass.impl.c) this.f49694d).g(new in.swiggy.koordinates.core.e(address.getLatitude(), address.getLongitude()), id);
        e.P(this.f49699i, "last_delivered_address_id", id);
    }
}
