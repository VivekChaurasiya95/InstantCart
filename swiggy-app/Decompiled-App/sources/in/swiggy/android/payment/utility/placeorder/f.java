package in.swiggy.android.payment.utility.placeorder;

import android.content.SharedPreferences;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.accounts.viewmodel.i;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.mvvm.home.viewmodel.s;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.payment.PaymentSource;
import in.swiggy.android.tejas.feature.order.legacy.model.Order;
import in.swiggy.android.tejas.payment.model.juspaywallet.JuspayAuthTokenV3Response;
import in.swiggy.android.widget.compact.item.compose.factory.j;
import io.reactivex.internal.operators.flowable.g0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.p0;
import kotlin.collections.z;
import org.npci.upi.security.pinactivitycomponent.CLConstants;
import retrofit2.Response;

/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static final List p = z.c("www.swiggy.com/justpay/response.php.*status_id=.*");
    public static final String q = CLConstants.OUTPUT_CRED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f61809a;
    public final in.swiggy.android.tejas.payment.manager.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.network.providers.d f61810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final io.reactivex.disposables.a f61811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f61812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f61813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.payment.utility.paymentservice.service.a f61814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SharedPreferences f61815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f61816i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f61817j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f61818k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f61819l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f61820m;
    public long n;
    public int o;

    public f(in.swiggy.android.tejas.payment.manager.c cVar, in.swiggy.android.tejas.network.providers.d dVar, io.reactivex.disposables.a aVar, WeakReference weakReference, k kVar, in.swiggy.android.payment.utility.paymentservice.service.a aVar2, in.swiggy.android.analytics.newrelic.b bVar, SharedPreferences sharedPreferences, in.swiggy.android.analytics.interfaces.a aVar3, in.swiggy.android.payment.utility.juspay.b bVar2, in.swiggy.android.analytics.impl.a aVar4, in.swiggy.android.commons.utils.a aVar5) {
        cVar.getClass();
        dVar.getClass();
        aVar.getClass();
        weakReference.getClass();
        kVar.getClass();
        aVar2.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        aVar3.getClass();
        bVar2.getClass();
        aVar4.getClass();
        aVar5.getClass();
        bVar.getClass();
        this.f61809a = bVar;
        this.b = cVar;
        this.f61810c = dVar;
        this.f61811d = aVar;
        this.f61812e = weakReference;
        this.f61813f = kVar;
        this.f61814g = aVar2;
        this.f61815h = sharedPreferences;
        this.f61816i = aVar3;
        this.f61817j = aVar4;
        this.f61818k = aVar5;
        this.f61819l = 1;
        this.f61820m = 3;
    }

    public static final void a(f fVar, Order order) {
        String strF;
        String strA;
        String strValueOf;
        String strD;
        String strB;
        String strE;
        List listC;
        HashMap map = new HashMap();
        String str = "";
        if (order == null || (strF = order.getStoreId()) == null) {
            strF = "";
        }
        map.put(CollectionLinkProcessor.QUERY_PARAM_REST_ID, strF);
        if (order == null || (strA = order.getCouponApplied()) == null) {
            strA = "";
        }
        map.put("coupon_applied", strA);
        map.put("cuisine_list", "");
        if (order == null || (strValueOf = String.valueOf(order.getIsFirstOrder())) == null) {
            strValueOf = "";
        }
        map.put("first_order", strValueOf);
        map.put("number_of_items", String.valueOf((order == null || (listC = order.getOrderItems()) == null) ? 0 : listC.size()));
        if (order == null || (strD = order.getPaymentMethod()) == null) {
            strD = "";
        }
        map.put(FirebaseAnalytics.Param.PAYMENT_TYPE, strD);
        if (order == null || (strB = order.getOrderId()) == null) {
            strB = "";
        }
        map.put("order_id", strB);
        if (order != null && (strE = order.getStoreArea()) != null) {
            str = strE;
        }
        map.put("restaurant_area", str);
        map.put("total_amount", String.valueOf(order != null ? order.getTotalAmount() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
        in.swiggy.android.analytics.impl.a aVar = fVar.f61817j;
        aVar.getClass();
        try {
            if (aVar.a().f29959f.b()) {
                aVar.a().d(map);
            }
        } catch (Throwable th) {
            in.swiggy.android.analytics.impl.a.i(th);
        }
        try {
            if (aVar.c().y()) {
                aVar.c().F(map);
            }
        } catch (Throwable th2) {
            in.swiggy.android.analytics.impl.a.i(th2);
        }
    }

    public final void b(j jVar, String str, Map map, Map map2, Map map3, String str2, Map map4, boolean z) {
        map.getClass();
        str2.getClass();
        c cVar = new c(map4, this, jVar);
        c cVar2 = new c(jVar, this, map4);
        i iVar = new i(jVar, 6);
        in.swiggy.android.tejas.network.providers.d dVar = this.f61810c;
        dVar.getClass();
        in.swiggy.android.tejas.network.providers.c cVar3 = new in.swiggy.android.tejas.network.providers.c(dVar, cVar, cVar2, iVar);
        int length = str.length();
        io.reactivex.disposables.a aVar = this.f61811d;
        in.swiggy.android.tejas.payment.manager.c cVar4 = this.b;
        if (length == 0) {
            cVar4.e(String.valueOf(this.o)).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).a(cVar3);
            aVar.b(cVar3);
        } else {
            cVar4.f(str, map, map2, map3, str2, z).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).a(cVar3);
            aVar.b(cVar3);
        }
    }

    public final void c(final in.swiggy.android.payment.utility.b bVar) {
        final int i2 = 1;
        io.reactivex.functions.b bVar2 = new io.reactivex.functions.b() { // from class: in.swiggy.android.payment.utility.placeorder.a
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                JuspayAuthTokenV3Response juspayAuthTokenV3Response;
                int i3 = i2;
                in.swiggy.android.payment.utility.b bVar3 = bVar;
                switch (i3) {
                    case 0:
                        bVar3.a();
                        break;
                    default:
                        Response response = (Response) obj;
                        in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) response.body();
                        Map authTokens = (aVar == null || (juspayAuthTokenV3Response = (JuspayAuthTokenV3Response) aVar.getData()) == null) ? null : juspayAuthTokenV3Response.getAuthTokens();
                        if (!response.isSuccessful() || aVar == null || !aVar.h() || authTokens == null || authTokens.isEmpty()) {
                            bVar3.a();
                        } else {
                            bVar3.e(authTokens);
                        }
                        break;
                }
            }
        };
        final int i3 = 0;
        io.reactivex.functions.b bVar3 = new io.reactivex.functions.b() { // from class: in.swiggy.android.payment.utility.placeorder.a
            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                JuspayAuthTokenV3Response juspayAuthTokenV3Response;
                int i4 = i3;
                in.swiggy.android.payment.utility.b bVar4 = bVar;
                switch (i4) {
                    case 0:
                        bVar4.a();
                        break;
                    default:
                        Response response = (Response) obj;
                        in.swiggy.android.tejas.commons.api.models.a aVar = (in.swiggy.android.tejas.commons.api.models.a) response.body();
                        Map authTokens = (aVar == null || (juspayAuthTokenV3Response = (JuspayAuthTokenV3Response) aVar.getData()) == null) ? null : juspayAuthTokenV3Response.getAuthTokens();
                        if (!response.isSuccessful() || aVar == null || !aVar.h() || authTokens == null || authTokens.isEmpty()) {
                            bVar4.a();
                        } else {
                            bVar4.e(authTokens);
                        }
                        break;
                }
            }
        };
        i iVar = new i(bVar, 4);
        in.swiggy.android.tejas.network.providers.d dVar = this.f61810c;
        dVar.getClass();
        in.swiggy.android.tejas.network.providers.b bVar4 = new in.swiggy.android.tejas.network.providers.b(dVar, bVar2, bVar3, iVar);
        new g0(new io.reactivex.internal.operators.flowable.z(this.b.g(d.f61806a[((in.swiggy.android.dependencyconfig.d) this.f61818k).a().ordinal()] == 1 ? "CHECKOUT,DASH" : "CHECKOUT").p(io.reactivex.schedulers.f.f86927c), new in.swiggy.android.payment.services.eligibility.a(new in.swiggy.android.nux.login.b(this, 8), 9))).i(io.reactivex.android.schedulers.b.a()).a(bVar4);
        this.f61811d.b(bVar4);
    }

    public final void d(String str, String str2, String str3, Map map) {
        HashMap map2 = new HashMap();
        if (str == null) {
            str = "";
        }
        map2.put(str2, str);
        map2.put("payment_method", "none");
        if (str3 == null) {
            str3 = "-";
        }
        map2.put("order_id", str3);
        if (map != null) {
            map2.putAll(map);
        }
        this.f61809a.h(str2.concat("_error_event"), map2);
    }

    public final void e(s sVar, String str, Map map, HashMap map2, Map map3, String str2, LinkedHashMap linkedHashMap, boolean z) {
        map.getClass();
        str2.getClass();
        in.swiggy.android.payment.utility.paymentservice.service.a aVar = this.f61814g;
        aVar.getClass();
        if (((in.swiggy.android.payment.utility.paymentservice.b) aVar).f61800a == PaymentSource.REGULAR) {
            j jVar = new j(18, sVar, this);
            if (str.length() == 0) {
                b(jVar, "", p0.c(), null, null, "", linkedHashMap, z);
                return;
            } else {
                b(jVar, str, map, map2, map3, str2, linkedHashMap, z);
                return;
            }
        }
        final in.swiggy.android.mxn.feature.dineout.entityTile.ui.f fVar = new in.swiggy.android.mxn.feature.dineout.entityTile.ui.f(2);
        final int i2 = 0;
        io.reactivex.functions.b bVar = new io.reactivex.functions.b(fVar, this, i2) { // from class: in.swiggy.android.payment.utility.placeorder.b

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f61802a;
            public final /* synthetic */ f b;

            {
                this.f61802a = i2;
                this.b = this;
            }

            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                Integer statusCode;
                int i3 = this.f61802a;
                f fVar2 = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.payment.utility.paymentservice.service.a aVar2 = fVar2.f61814g;
                        Response response = (Response) obj;
                        if (response != null) {
                            if (response.isSuccessful() && response.body() != null) {
                                in.swiggy.android.tejas.commons.api.models.b bVar2 = (in.swiggy.android.tejas.commons.api.models.b) response.body();
                                if (bVar2 == null || (statusCode = bVar2.getStatusCode()) == null || statusCode.intValue() != 1) {
                                    in.swiggy.android.tejas.commons.api.models.b bVar3 = (in.swiggy.android.tejas.commons.api.models.b) response.body();
                                    String statusMessage = bVar3 != null ? bVar3.getStatusMessage() : null;
                                    aVar2.getClass();
                                    fVar2.d(statusMessage, "dash_confirm_transaction", null, null);
                                }
                            } else {
                                in.swiggy.android.tejas.commons.api.models.b bVar4 = (in.swiggy.android.tejas.commons.api.models.b) response.body();
                                String statusMessage2 = bVar4 != null ? bVar4.getStatusMessage() : null;
                                aVar2.getClass();
                                fVar2.d(statusMessage2, "dash_confirm_transaction", null, null);
                            }
                        }
                        break;
                    default:
                        Throwable th = (Throwable) obj;
                        th.getClass();
                        String message = th.getMessage();
                        fVar2.f61814g.getClass();
                        fVar2.d(message, "dash_confirm_transaction", null, null);
                        break;
                }
            }
        };
        final int i3 = 1;
        io.reactivex.functions.b bVar2 = new io.reactivex.functions.b(fVar, this, i3) { // from class: in.swiggy.android.payment.utility.placeorder.b

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ int f61802a;
            public final /* synthetic */ f b;

            {
                this.f61802a = i3;
                this.b = this;
            }

            @Override // io.reactivex.functions.b
            public final void accept(Object obj) {
                Integer statusCode;
                int i4 = this.f61802a;
                f fVar2 = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.payment.utility.paymentservice.service.a aVar2 = fVar2.f61814g;
                        Response response = (Response) obj;
                        if (response != null) {
                            if (response.isSuccessful() && response.body() != null) {
                                in.swiggy.android.tejas.commons.api.models.b bVar3 = (in.swiggy.android.tejas.commons.api.models.b) response.body();
                                if (bVar3 == null || (statusCode = bVar3.getStatusCode()) == null || statusCode.intValue() != 1) {
                                    in.swiggy.android.tejas.commons.api.models.b bVar4 = (in.swiggy.android.tejas.commons.api.models.b) response.body();
                                    String statusMessage = bVar4 != null ? bVar4.getStatusMessage() : null;
                                    aVar2.getClass();
                                    fVar2.d(statusMessage, "dash_confirm_transaction", null, null);
                                }
                            } else {
                                in.swiggy.android.tejas.commons.api.models.b bVar5 = (in.swiggy.android.tejas.commons.api.models.b) response.body();
                                String statusMessage2 = bVar5 != null ? bVar5.getStatusMessage() : null;
                                aVar2.getClass();
                                fVar2.d(statusMessage2, "dash_confirm_transaction", null, null);
                            }
                        }
                        break;
                    default:
                        Throwable th = (Throwable) obj;
                        th.getClass();
                        String message = th.getMessage();
                        fVar2.f61814g.getClass();
                        fVar2.d(message, "dash_confirm_transaction", null, null);
                        break;
                }
            }
        };
        i iVar = new i(fVar, 5);
        in.swiggy.android.tejas.network.providers.d dVar = this.f61810c;
        dVar.getClass();
        in.swiggy.android.tejas.network.providers.b bVar3 = new in.swiggy.android.tejas.network.providers.b(dVar, bVar, bVar2, iVar);
        this.b.d().p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).a(bVar3);
        this.f61811d.b(bVar3);
        com.bumptech.glide.f.m(new in.swiggy.android.nux.loginsignup.ui.otp.a(9, this, sVar), 1L, TimeUnit.SECONDS);
    }
}
