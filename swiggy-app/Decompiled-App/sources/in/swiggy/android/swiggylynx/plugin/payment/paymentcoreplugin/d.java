package in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.view.LayoutInflater;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.animation.core.j0;
import com.facebook.appevents.j;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.accounts.fragmentservices.impl.e;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dash.activity.DashActivity;
import in.swiggy.android.repositories.cart.services.CartServiceProviderModelsKt;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.getcheckoutinfo.GetCheckoutInfoResponsePayload;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.getcheckoutinfo.GetCheckoutMetaInfoRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.orderfailed.OrderFailedRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.PostOrderRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.sendlinkaccountstatus.SendLinkAccountStatusRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.walletplugin.WalletPlugin$Companion$ActivityResponseData;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.swiggylynx.ui.LynxData;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.android.swiggylynx.ui.n;
import in.swiggy.android.swiggylynx.utils.l;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.feature.order.legacy.model.i;
import in.swiggy.android.tejas.oldapi.models.cart.v0;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.track.activities.TrackOrderActivity;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.widget.rxcards.viewmodels.rdg.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.k;
import kotlin.text.x;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    @NotNull
    public static final c Companion = new c();
    public final AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.repositories.cart.interfaces.cart.a f65553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f65554e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f65555f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.navigation.a f65556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f65557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f65558i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.deeplink.c f65559j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.swiggylynx.ui.c f65560k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.dash.postorder.a f65561l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.dash.postorder.c f65562m;
    public final in.swiggy.android.dash.postorder.b n;
    public final e o;
    public final in.swiggy.android.repositories.interfaces.a p;
    public final in.swiggy.android.tejas.feature.irctc.a q;
    public final c0 r;
    public final ICartServiceProvider s;
    public final Function1 t;
    public final Function0 u;
    public final in.swiggy.android.commons.utils.a v;
    public final IFeatureFlags w;
    public final Function1 x;

    public d(AppCompatActivity appCompatActivity, String str, in.swiggy.android.repositories.cart.interfaces.cart.a aVar, io.reactivex.disposables.a aVar2, in.swiggy.android.analytics.impl.a aVar3, SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.navigation.a aVar4, Function1 function1, boolean z, in.swiggy.android.deeplink.c cVar, in.swiggy.android.swiggylynx.ui.c cVar2, in.swiggy.android.dash.postorder.a aVar5, in.swiggy.android.dash.postorder.c cVar3, in.swiggy.android.dash.postorder.b bVar2, e eVar, String str2, in.swiggy.android.repositories.interfaces.a aVar6, in.swiggy.android.tejas.feature.irctc.a aVar7, c0 c0Var, ICartServiceProvider iCartServiceProvider, Function1 function2, Function0 function0, in.swiggy.android.commons.utils.a aVar8, IFeatureFlags iFeatureFlags, Function1 function3, int i2) {
        in.swiggy.android.dash.postorder.a aVar9 = (i2 & 4096) != 0 ? null : aVar5;
        in.swiggy.android.dash.postorder.c cVar4 = (i2 & 8192) != 0 ? null : cVar3;
        in.swiggy.android.dash.postorder.b bVar3 = (i2 & 16384) != 0 ? null : bVar2;
        Function1 function4 = (2097152 & i2) != 0 ? null : function2;
        Function0 function5 = (4194304 & i2) != 0 ? null : function0;
        Function1 function6 = (i2 & 33554432) == 0 ? function3 : null;
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        sharedPreferences.getClass();
        bVar.getClass();
        cVar.getClass();
        str2.getClass();
        this.b = appCompatActivity;
        this.f65552c = str;
        this.f65553d = aVar;
        this.f65554e = aVar3;
        this.f65555f = sharedPreferences;
        this.f65556g = aVar4;
        this.f65557h = function1;
        this.f65558i = z;
        this.f65559j = cVar;
        this.f65560k = cVar2;
        this.f65561l = aVar9;
        this.f65562m = cVar4;
        this.n = bVar3;
        this.o = eVar;
        this.p = aVar6;
        this.q = aVar7;
        this.r = c0Var;
        this.s = iCartServiceProvider;
        this.t = function4;
        this.u = function5;
        this.v = aVar8;
        this.w = iFeatureFlags;
        this.x = function6;
    }

    public static boolean E(z zVar) {
        try {
            return Intrinsics.e(new JSONObject(zVar.toString()).getJSONObject("tenancy_info").get("businessline_id").toString(), "BUSINESS_LINE_GIFTING");
        } catch (Exception unused) {
            return false;
        }
    }

    public static void K(SwiggyLynxWebView swiggyLynxWebView, String str, Exception exc) {
        String message = exc.getMessage();
        if (message == null) {
            message = "Failed to process payment core event";
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        swiggyLynxWebView.a(str, 1, message, aVar, aVar.serializer());
    }

    public final void D() {
        this.f65555f.edit().remove("last_order_category").remove("payment_pending").remove("last_order_business_line").apply();
    }

    public final void F(OrderFailedRequestPayload orderFailedRequestPayload) {
        String str;
        String paymentCode;
        String str2;
        String str3;
        Object objB = null;
        String strValueOf = String.valueOf(orderFailedRequestPayload != null ? orderFailedRequestPayload.f65575a : null);
        try {
            in.swiggy.android.commons.utils.gson.c cVarU = m.u();
            cVarU.getClass();
            objB = cVarU.b(strValueOf, new PaymentCorePlugin$logOrderFailedClevertapEvent$$inlined$toClass$1().getType());
        } catch (Throwable th) {
            w.l("Extension", th);
        }
        i iVar = (i) objB;
        HashMap map = new HashMap();
        String str4 = "NULL";
        if (orderFailedRequestPayload == null || (str = orderFailedRequestPayload.f65577d) == null) {
            str = "NULL";
        }
        map.put("Error Text", str);
        if (iVar == null || (paymentCode = iVar.getPaymentCode()) == null) {
            paymentCode = "NULL";
        }
        map.put("Payment Method", paymentCode);
        if (orderFailedRequestPayload == null || (str2 = orderFailedRequestPayload.f65578e) == null) {
            str2 = IdManager.DEFAULT_VERSION_NAME;
        }
        map.put("Total Bill Paid", str2);
        if (orderFailedRequestPayload != null && (str3 = orderFailedRequestPayload.b) != null) {
            str4 = str3;
        }
        map.put("Order ID", str4);
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) this.v).a();
        appTypeA.getClass();
        this.f65554e.k(l.f66078a[appTypeA.ordinal()] == 1 ? "Toing Order Payment Failed" : "Food Order Payment Failed", map);
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    public final void G(f fVar, String str, SwiggyLynxWebView swiggyLynxWebView) {
        Integer numValueOf;
        Restaurant restaurant;
        Integer estimatedSla;
        Set setI0;
        GetCheckoutMetaInfoRequestPayload getCheckoutMetaInfoRequestPayload = fVar instanceof GetCheckoutMetaInfoRequestPayload ? (GetCheckoutMetaInfoRequestPayload) fVar : null;
        boolean z = true;
        int iIntValue = 0;
        if (!x.q(getCheckoutMetaInfoRequestPayload != null ? getCheckoutMetaInfoRequestPayload.f65572c : null, CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE, true)) {
            if (!x.q(getCheckoutMetaInfoRequestPayload != null ? getCheckoutMetaInfoRequestPayload.f65572c : null, "aip", true)) {
                z = false;
            }
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.f65553d;
        if (aVar.j0() == null) {
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, aVar2, aVar2.serializer(), 6);
            return;
        }
        v0 v0VarJ0 = aVar.j0();
        if (v0VarJ0 != null) {
            in.swiggy.android.tejas.feature.irctc.b bVarB = com.facebook.appevents.f.b ? this.q.b() : null;
            LayoutInflater.Factory factory = this.b;
            in.swiggy.android.deeplink.interfaces.e eVar = factory instanceof in.swiggy.android.deeplink.interfaces.e ? (in.swiggy.android.deeplink.interfaces.e) factory : null;
            String scope = eVar != null ? eVar.getScope() : null;
            ICartServiceProvider iCartServiceProvider = this.s;
            if (scope == null) {
                numValueOf = null;
            } else {
                in.swiggy.android.deeplink.interfaces.e eVar2 = factory instanceof in.swiggy.android.deeplink.interfaces.e ? (in.swiggy.android.deeplink.interfaces.e) factory : null;
                String scope2 = eVar2 != null ? eVar2.getScope() : null;
                List<String> selectedRestaurantIds = scope2 != null ? iCartServiceProvider.getSelectedRestaurantIds(scope2) : null;
                if (selectedRestaurantIds == null || (setI0 = CollectionsKt.I0(selectedRestaurantIds)) == null || !iCartServiceProvider.isMultiCartEnabledForScope(scope)) {
                    numValueOf = null;
                } else {
                    List<MroCartEntry> activeCartEntriesForScope = iCartServiceProvider.getActiveCartEntriesForScope(scope);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : activeCartEntriesForScope) {
                        if (setI0.contains(((MroCartEntry) obj).getCart().g0())) {
                            arrayList.add(obj);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    int iA0 = 0;
                    while (it.hasNext()) {
                        iA0 += ((MroCartEntry) it.next()).getCart().a0();
                    }
                    numValueOf = Integer.valueOf(iA0);
                    if (iA0 <= 0) {
                        numValueOf = null;
                    }
                }
            }
            in.swiggy.android.deeplink.interfaces.e eVar3 = factory instanceof in.swiggy.android.deeplink.interfaces.e ? (in.swiggy.android.deeplink.interfaces.e) factory : null;
            String scope3 = eVar3 != null ? eVar3.getScope() : null;
            List<String> selectedRestaurantIds2 = scope3 != null ? iCartServiceProvider.getSelectedRestaurantIds(scope3) : null;
            Integer numValueOf2 = selectedRestaurantIds2 != null ? Integer.valueOf(selectedRestaurantIds2.size()) : null;
            int iA1 = (!z || numValueOf == null) ? aVar.a0() : numValueOf.intValue();
            if (!z || numValueOf2 == null || numValueOf2.intValue() < 2) {
                restaurant = v0VarJ0.mRestaurant;
            } else {
                restaurant = new Restaurant();
                restaurant.mName = numValueOf2 + " restaurants";
            }
            Restaurant restaurant2 = restaurant;
            restaurant2.getClass();
            Address addressM = aVar.M();
            if (addressM != null && (estimatedSla = addressM.getEstimatedSla()) != null) {
                iIntValue = estimatedSla.intValue();
            }
            Integer numValueOf3 = Integer.valueOf(iIntValue);
            Address addressM2 = aVar.M();
            com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, new GetCheckoutInfoResponsePayload(restaurant2, iA1, numValueOf3, addressM2 != null ? addressM2.getSlaMessageString() : null, aVar.M(), v0VarJ0.mCouponCode, v0VarJ0.discountMessage, aVar.k0(), bVarB), GetCheckoutInfoResponsePayload.INSTANCE.serializer(), 6);
        }
    }

    public final void H(PostOrderRequestPayload postOrderRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        String value;
        in.swiggy.android.navigation.a aVar;
        kotlinx.serialization.json.l lVar;
        boolean zQ = x.q(this.f65552c, "DASH", true);
        SharedPreferences sharedPreferences = this.f65555f;
        if (zQ) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean("fire_launch_api_after_order_placed", true);
            editorEdit.putBoolean("log_dash_order_confirmed", true);
            editorEdit.apply();
            D();
        }
        postOrderRequestPayload.getClass();
        z zVar = postOrderRequestPayload.f65579a;
        kotlinx.serialization.json.l lVar2 = (kotlinx.serialization.json.l) zVar.get("order_id");
        String string = null;
        String string2 = lVar2 != null ? lVar2.toString() : null;
        try {
            k kVar = Result.b;
            kotlinx.serialization.json.l lVar3 = (kotlinx.serialization.json.l) zVar.get("delivery_address");
            if (lVar3 != null && (lVar = (kotlinx.serialization.json.l) kotlinx.serialization.json.m.j(lVar3).get("id")) != null) {
                string = lVar.toString();
            }
        } catch (Throwable th) {
            k kVar2 = Result.b;
            new Result.Failure(th);
        }
        if (string2 != null && string != null && (aVar = this.f65556g) != null) {
            in.swiggy.android.feature.address.dormantNudges.a aVar2 = aVar.f60183d;
            aVar2.getClass();
            aVar2.c("recently_active_addresses", string);
        }
        try {
            if (k.a.J(postOrderRequestPayload)) {
                ((AtomicBoolean) this.r.f30298a.f22678a).set(true);
            }
        } catch (Exception e2) {
            w.l("PaymentCorePlugin", e2);
        }
        try {
            in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.b bVar = (in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.b) m.t().a(zVar.toString(), in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.b.class);
            bVar.getClass();
            IFeatureFlags iFeatureFlags = this.w;
            if (iFeatureFlags == null || (value = iFeatureFlags.getValue("order_confirmed_pending_cart_clear_enabled")) == null) {
                value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
            }
            boolean zO = j.O(value, false);
            boolean zE = E(zVar);
            boolean zQ2 = x.q(bVar.getOrderType(), "regular", true);
            if (zO && (zE || zQ2)) {
                String str2 = E(zVar) ? "gifting" : "food";
                SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                editorEdit2.putString("order_confirmed_pending_cart_clear", str2);
                editorEdit2.apply();
            }
        } catch (Exception e3) {
            w.l("PaymentCorePlugin", e3);
        }
        com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
        com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, aVar3, aVar3.serializer(), 2);
    }

    /* JADX WARN: Code duplicated, block: B:126:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:128:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:146:0x0314  */
    /* JADX WARN: Code duplicated, block: B:148:0x0317  */
    /* JADX WARN: Code duplicated, block: B:161:0x0360  */
    /* JADX WARN: Code duplicated, block: B:163:0x036d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0371  */
    /* JADX WARN: Code duplicated, block: B:167:0x0392  */
    /* JADX WARN: Code duplicated, block: B:169:0x039a  */
    /* JADX WARN: Code duplicated, block: B:171:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:175:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:177:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:184:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:187:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:188:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:191:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:192:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:195:0x0406  */
    /* JADX WARN: Code duplicated, block: B:196:0x040d  */
    /* JADX WARN: Code duplicated, block: B:199:0x042b  */
    /* JADX WARN: Code duplicated, block: B:200:0x042d  */
    /* JADX WARN: Code duplicated, block: B:204:0x043b  */
    /* JADX WARN: Code duplicated, block: B:206:0x043f  */
    /* JADX WARN: Code duplicated, block: B:207:0x0444  */
    /* JADX WARN: Code duplicated, block: B:209:0x044f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0453  */
    /* JADX WARN: Code duplicated, block: B:213:0x0472  */
    /* JADX WARN: Code duplicated, block: B:220:0x048d  */
    /* JADX WARN: Code duplicated, block: B:223:0x0494  */
    /* JADX WARN: Code duplicated, block: B:224:0x0499  */
    /* JADX WARN: Code duplicated, block: B:227:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:228:0x04a7  */
    /* JADX WARN: Code duplicated, block: B:231:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:232:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:235:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:239:0x0516  */
    /* JADX WARN: Code duplicated, block: B:240:0x051b  */
    /* JADX WARN: Code duplicated, block: B:242:0x0524  */
    /* JADX WARN: Code duplicated, block: B:244:0x052d  */
    /* JADX WARN: Code duplicated, block: B:246:0x0531  */
    /* JADX WARN: Code duplicated, block: B:248:0x0550  */
    /* JADX WARN: Code duplicated, block: B:255:0x056b  */
    /* JADX WARN: Code duplicated, block: B:258:0x0572  */
    /* JADX WARN: Code duplicated, block: B:259:0x0577  */
    /* JADX WARN: Code duplicated, block: B:262:0x0580  */
    /* JADX WARN: Code duplicated, block: B:263:0x0585  */
    /* JADX WARN: Code duplicated, block: B:266:0x058c  */
    /* JADX WARN: Code duplicated, block: B:267:0x0593  */
    /* JADX WARN: Code duplicated, block: B:270:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:274:0x05f4  */
    /* JADX WARN: Code duplicated, block: B:275:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:277:0x0601  */
    public final void I(PostOrderRequestPayload postOrderRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        in.swiggy.android.dash.postorder.b bVar;
        in.swiggy.android.tejas.feature.order.model.network.serialized.d dVar;
        in.swiggy.android.tejas.feature.order.model.network.serialized.b bVar2;
        String metadata;
        in.swiggy.android.tejas.feature.order.model.network.j jVar;
        in.swiggy.android.tejas.feature.order.model.network.c address;
        String jobId;
        String jobId2;
        int requestCode;
        Intent intent;
        List orders;
        in.swiggy.android.tejas.feature.order.model.network.serialized.a aVar;
        List orderJobs;
        in.swiggy.android.dash.postorder.c cVar;
        in.swiggy.android.tejas.feature.order.model.network.serialized.d dVar2;
        in.swiggy.android.tejas.feature.order.model.network.serialized.b bVar3;
        String metadata2;
        in.swiggy.android.tejas.feature.order.model.network.j jVar2;
        in.swiggy.android.tejas.feature.order.model.network.c address2;
        String jobId3;
        String jobId4;
        int requestCode2;
        Intent intent2;
        List orders2;
        in.swiggy.android.tejas.feature.order.model.network.serialized.a aVar2;
        List orderJobs2;
        in.swiggy.android.dash.postorder.a aVar3;
        PaymentCorePlugin$processPostOrderEventRequestInternal$5$1 paymentCorePlugin$processPostOrderEventRequestInternal$5$1;
        String str2;
        Boolean bool;
        in.swiggy.android.navigation.a aVar4;
        in.swiggy.android.tejas.feature.order.model.network.serialized.d dVar3;
        in.swiggy.android.tejas.feature.order.model.network.serialized.b bVar4;
        String metadata3;
        in.swiggy.android.tejas.feature.order.model.network.j jVar3;
        in.swiggy.android.tejas.feature.order.model.network.c address3;
        String jobId5;
        Boolean bool2;
        Function1 function1;
        String jobId6;
        List orders3;
        in.swiggy.android.tejas.feature.order.model.network.serialized.a aVar5;
        List orderJobs3;
        Order orderX;
        String str3;
        List orderSubscriptions;
        boolean z;
        List orderSubscriptions2;
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a aVar6;
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a.C0104a planDetails;
        in.swiggy.android.tejas.feature.search.models.network.response.suggestions.c.a cta;
        String link;
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a aVar7;
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a.C0104a planDetails2;
        in.swiggy.android.tejas.feature.search.models.network.response.suggestions.c.a cta2;
        String link2;
        Object failure;
        Address address4;
        Double dF;
        Double dF2;
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a aVar8;
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a.C0104a planDetails3;
        Long l2;
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a aVar9;
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a.C0104a planDetails4;
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a.C0104a planDetails5;
        in.swiggy.android.tejas.feature.search.models.network.response.suggestions.c.a planConfirmationCta;
        String link3;
        D();
        SharedPreferences sharedPreferences = this.f65555f;
        sharedPreferences.edit().putBoolean("fire_launch_api_after_order_placed", true).apply();
        Intent intent3 = new Intent();
        z zVar = postOrderRequestPayload.f65579a;
        intent3.putExtra("trackOrderJson", zVar.toString());
        String str4 = postOrderRequestPayload.f65581d;
        if (str4 != null) {
            intent3.putExtra("webViewUrl", str4);
        }
        String str5 = this.f65552c;
        intent3.putExtra("source", str5);
        intent3.putExtra("launchScreen", "payment");
        in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.b bVar5 = (in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.b) m.t().a(zVar.toString(), in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.b.class);
        List orderSubscriptions3 = bVar5.getOrderSubscriptions();
        String str6 = "";
        String str7 = (orderSubscriptions3 == null || !(orderSubscriptions3.isEmpty() ^ true) || (planDetails5 = ((in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a) bVar5.getOrderSubscriptions().get(0)).getPlanDetails()) == null || (planConfirmationCta = planDetails5.getPlanConfirmationCta()) == null || (link3 = planConfirmationCta.getLink()) == null) ? "" : link3;
        if (x.q(bVar5.getOrderType(), "SUBSCRIPTION", true)) {
            List orderSubscriptions4 = bVar5.getOrderSubscriptions();
            String strValueOf = String.valueOf((orderSubscriptions4 == null || (aVar9 = (in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a) orderSubscriptions4.get(0)) == null || (planDetails4 = aVar9.getPlanDetails()) == null) ? null : planDetails4.getIn.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver.QUERY_PARAM_PLAN_ID java.lang.String());
            String strN = ((in.swiggy.android.repositories.saveablecontexts.f) this.p).N();
            if (strN == null) {
                strN = "";
            }
            in.swiggy.android.analytics.impl.a aVar10 = this.f65554e;
            aVar10.getClass();
            try {
                if (aVar10.a().f29959f.b()) {
                    in.swiggy.android.analytics.appsflyer.b bVarA = aVar10.a();
                    bVarA.getClass();
                    HashMap map = new HashMap();
                    map.put("user_state", strN);
                    map.put("plan_ID", strValueOf);
                    bVarA.a("af_one_purchase", map);
                }
            } catch (Throwable th) {
                in.swiggy.android.analytics.impl.a.i(th);
            }
        }
        List orderSubscriptions5 = bVar5.getOrderSubscriptions();
        if ((orderSubscriptions5 != null ? orderSubscriptions5.size() : 0) > 0) {
            List orderSubscriptions6 = bVar5.getOrderSubscriptions();
            if (((orderSubscriptions6 == null || (aVar8 = (in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a) orderSubscriptions6.get(0)) == null || (planDetails3 = aVar8.getPlanDetails()) == null || (l2 = planDetails3.getIn.swiggy.android.deeplinks.resolver.SubscriptionPurchaseResolver.QUERY_PARAM_PLAN_ID java.lang.String()) == null) ? 0L : l2.longValue()) > 0) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putBoolean("refresh_home_after_super_payment", true);
                editorEdit.putBoolean("refresh_account_after_super_payment", true);
                editorEdit.apply();
            }
        }
        boolean zE = E(zVar);
        in.swiggy.android.swiggylynx.ui.c cVar2 = this.f65560k;
        AppCompatActivity appCompatActivity = this.b;
        if (zE) {
            Function1 function2 = this.x;
            if (function2 != null) {
                function2.invoke(zVar.toString());
            }
            e eVar = this.o;
            if (eVar != null) {
                PaymentCorePlugin$processPostOrderEventRequestInternal$2$1 paymentCorePlugin$processPostOrderEventRequestInternal$2$1 = new PaymentCorePlugin$processPostOrderEventRequestInternal$2$1(0, cVar2, in.swiggy.android.swiggylynx.ui.c.class, "closeView", "closeView()V", 0);
                Boolean bool3 = Boolean.TRUE;
                try {
                    k kVar = Result.b;
                    failure = (in.swiggy.android.tejas.feature.order.gifting.e) m.t().a(zVar.toString(), in.swiggy.android.tejas.feature.order.gifting.e.class);
                } catch (Throwable th2) {
                    k kVar2 = Result.b;
                    failure = new Result.Failure(th2);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                in.swiggy.android.tejas.feature.order.gifting.e eVar2 = (in.swiggy.android.tejas.feature.order.gifting.e) failure;
                if (eVar2 == null) {
                    paymentCorePlugin$processPostOrderEventRequestInternal$2$1.invoke();
                } else {
                    Function0 function0 = this.u;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    List blOrderDetails = eVar2.getBlOrderDetails();
                    in.swiggy.android.tejas.feature.order.gifting.a aVar11 = blOrderDetails != null ? (in.swiggy.android.tejas.feature.order.gifting.a) CollectionsKt.firstOrNull(blOrderDetails) : null;
                    in.swiggy.android.tejas.feature.order.gifting.c deliveryAddress = eVar2.getDeliveryAddress();
                    if (deliveryAddress != null) {
                        Address address5 = new Address();
                        address5.Z0(deliveryAddress.getName());
                        address5.v0(deliveryAddress.getAddress());
                        address5.S0(deliveryAddress.getLandmark());
                        address5.z0(deliveryAddress.getArea());
                        address5.B0(deliveryAddress.getMobile());
                        address5.x0(deliveryAddress.getAnnotation());
                        address5.A0(deliveryAddress.getCity());
                        String lat = deliveryAddress.getLat();
                        double dDoubleValue = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                        address5.T0((lat == null || (dF2 = kotlin.text.w.f(lat)) == null) ? 0.0d : dF2.doubleValue());
                        String lng = deliveryAddress.getLng();
                        if (lng != null && (dF = kotlin.text.w.f(lng)) != null) {
                            dDoubleValue = dF.doubleValue();
                        }
                        address5.U0(dDoubleValue);
                        address5.Q0(deliveryAddress.getId());
                        address5.N0(deliveryAddress.getFlatNo());
                        address4 = address5;
                    } else {
                        address4 = null;
                    }
                    com.bumptech.glide.f.O(new j0(address4, eVar, aVar11 != null ? aVar11.getOrderId() : null, ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) eVar.f29599d)).f85008d, 22));
                    if (bool3.equals(Boolean.TRUE)) {
                        String orderId = eVar2.getOrderId();
                        if (orderId != null) {
                            ((in.swiggy.android.navigation.a) eVar.b).getClass();
                            int i2 = TrackOrderActivity.N;
                            in.swiggy.android.mxn.feature.floatingwidget.view.a.k(appCompatActivity, orderId, TrackOrderType.GIFTING, 8);
                        }
                        paymentCorePlugin$processPostOrderEventRequestInternal$2$1.invoke();
                    }
                }
            }
        } else if (this.f65558i) {
            Function1 function3 = this.f65557h;
            if (function3 != null) {
                function3.invoke(intent3);
            }
        } else if (x.q(bVar5.getOrderType(), "SUBSCRIPTION", true)) {
            if (str7.length() > 0) {
                String string = zVar.toString();
                String str8 = str5 == null ? "" : str5;
                LynxData lynxData = new LynxData(str7, false, 0, null, null, null, false, null, 254, null);
                int requestCode3 = lynxData.getRequestCode();
                Intent intent4 = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
                intent4.putExtras(new n(lynxData, false, null, string, "payment", str8, null, 6).b());
                if (requestCode3 == -9) {
                    appCompatActivity.startActivity(intent4, null);
                } else {
                    appCompatActivity.startActivityForResult(intent4, requestCode3, null);
                }
                appCompatActivity.setResult(-1);
                cVar2.e0();
            } else if (!x.q(bVar5.getOrderType(), "SUBSCRIPTION", true)) {
                orderSubscriptions = bVar5.getOrderSubscriptions();
                if (orderSubscriptions != null) {
                    z = false;
                } else {
                    z = false;
                }
                if (z) {
                    Intent intent5 = new Intent();
                    intent5.putExtra("refreshLandingPage", true);
                    intent5.setAction("android.intent.action.VIEW");
                    orderSubscriptions2 = bVar5.getOrderSubscriptions();
                    if (orderSubscriptions2 != null) {
                        str6 = link;
                    }
                    intent5.setData(Uri.parse(str6));
                    intent5.addFlags(603979776);
                    this.f65559j.a(intent5, appCompatActivity, true);
                    cVar2.e0();
                } else if (x.q(str5, "DASH", true)) {
                    aVar3 = this.f65561l;
                    if (aVar3 != null) {
                        paymentCorePlugin$processPostOrderEventRequestInternal$5$1 = new PaymentCorePlugin$processPostOrderEventRequestInternal$5$1(0, cVar2, in.swiggy.android.swiggylynx.ui.c.class, "closeView", "closeView()V", 0);
                        str2 = postOrderRequestPayload.b;
                        bool = postOrderRequestPayload.f65580c;
                        aVar4 = aVar3.f40935a;
                        if (!Intrinsics.e(str2, "instamart")) {
                            dVar3 = (in.swiggy.android.tejas.feature.order.model.network.serialized.d) m.t().a(zVar.toString(), in.swiggy.android.tejas.feature.order.model.network.serialized.d.class);
                            if (dVar3 != null) {
                                bVar4 = null;
                            } else {
                                bVar4 = null;
                            }
                            in.swiggy.android.commons.utils.gson.c cVarT = m.t();
                            if (bVar4 != null) {
                                metadata3 = bVar4.getMetadata();
                            } else {
                                metadata3 = null;
                            }
                            jVar3 = (in.swiggy.android.tejas.feature.order.model.network.j) cVarT.a(metadata3, in.swiggy.android.tejas.feature.order.model.network.j.class);
                            if (jVar3 != null) {
                                address3 = jVar3.getAddress();
                            } else {
                                address3 = null;
                            }
                            Address addressM = in.swiggy.android.widget.multisizemxn.item.n.M(address3);
                            if (bVar4 != null) {
                                jobId5 = bVar4.getJobId();
                            } else {
                                jobId5 = null;
                            }
                            com.bumptech.glide.f.O(new j0(addressM, aVar3, jobId5, ((in.swiggy.koordinates.compass.impl.c) aVar3.f40936c).f85008d, 21));
                            bool2 = Boolean.TRUE;
                            if (Intrinsics.e(bool, bool2)) {
                                if (bVar4 != null) {
                                    aVar4.d(appCompatActivity, jobId6);
                                }
                                paymentCorePlugin$processPostOrderEventRequestInternal$5$1.invoke();
                            } else {
                                function1 = this.t;
                                if (function1 != null) {
                                    function1.invoke(bool2);
                                }
                            }
                        } else if (Intrinsics.e(bool, Boolean.TRUE)) {
                            String string2 = zVar.toString();
                            aVar4.getClass();
                            orderX = h.x(string2);
                            if (orderX != null) {
                                int i3 = DashActivity.n;
                                in.swiggy.android.widget.instamart.item.kit.marker.c.v(appCompatActivity, 7, str3);
                            }
                            appCompatActivity.setResult(-1, intent3);
                            paymentCorePlugin$processPostOrderEventRequestInternal$5$1.invoke();
                        }
                    }
                } else if (x.q(str5, "INSTAMAX", true)) {
                    cVar = this.f65562m;
                    if (cVar != null) {
                        PaymentCorePlugin$processPostOrderEventRequestInternal$6$1 paymentCorePlugin$processPostOrderEventRequestInternal$6$1 = new PaymentCorePlugin$processPostOrderEventRequestInternal$6$1(0, cVar2, in.swiggy.android.swiggylynx.ui.c.class, "closeView", "closeView()V", 0);
                        dVar2 = (in.swiggy.android.tejas.feature.order.model.network.serialized.d) m.t().a(zVar.toString(), in.swiggy.android.tejas.feature.order.model.network.serialized.d.class);
                        if (dVar2 != null) {
                            bVar3 = null;
                        } else {
                            bVar3 = null;
                        }
                        in.swiggy.android.commons.utils.gson.c cVarT2 = m.t();
                        if (bVar3 != null) {
                            metadata2 = bVar3.getMetadata();
                        } else {
                            metadata2 = null;
                        }
                        jVar2 = (in.swiggy.android.tejas.feature.order.model.network.j) cVarT2.a(metadata2, in.swiggy.android.tejas.feature.order.model.network.j.class);
                        if (jVar2 != null) {
                            address2 = jVar2.getAddress();
                        } else {
                            address2 = null;
                        }
                        Address addressM2 = in.swiggy.android.widget.multisizemxn.item.n.M(address2);
                        if (bVar3 != null) {
                            jobId3 = bVar3.getJobId();
                        } else {
                            jobId3 = null;
                        }
                        com.bumptech.glide.f.O(new j0(addressM2, cVar, jobId3, ((in.swiggy.koordinates.compass.impl.c) cVar.f40942c).f85008d, 24));
                        if (bVar3 != null) {
                            in.swiggy.android.navigation.a aVar12 = cVar.f40941a;
                            aVar12.getClass();
                            LynxData lynxData2 = new LynxData(androidx.camera.camera2.internal.l.o(aVar12.f60181a.A, jobId4), false, 0, null, null, null, false, null, 254, null);
                            requestCode2 = lynxData2.getRequestCode();
                            intent2 = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
                            intent2.putExtras(new n(lynxData2, false, null, null, null, null, null, 126).b());
                            if (requestCode2 == -9) {
                                appCompatActivity.startActivity(intent2, null);
                            } else {
                                appCompatActivity.startActivityForResult(intent2, requestCode2, null);
                            }
                        }
                        paymentCorePlugin$processPostOrderEventRequestInternal$6$1.invoke();
                    }
                } else if (x.q(str5, "INSANELYGOOD", true)) {
                    bVar = this.n;
                    if (bVar != null) {
                        PaymentCorePlugin$processPostOrderEventRequestInternal$7$1 paymentCorePlugin$processPostOrderEventRequestInternal$7$1 = new PaymentCorePlugin$processPostOrderEventRequestInternal$7$1(0, cVar2, in.swiggy.android.swiggylynx.ui.c.class, "closeView", "closeView()V", 0);
                        dVar = (in.swiggy.android.tejas.feature.order.model.network.serialized.d) m.t().a(zVar.toString(), in.swiggy.android.tejas.feature.order.model.network.serialized.d.class);
                        if (dVar != null) {
                            bVar2 = null;
                        } else {
                            bVar2 = null;
                        }
                        in.swiggy.android.commons.utils.gson.c cVarT3 = m.t();
                        if (bVar2 != null) {
                            metadata = bVar2.getMetadata();
                        } else {
                            metadata = null;
                        }
                        jVar = (in.swiggy.android.tejas.feature.order.model.network.j) cVarT3.a(metadata, in.swiggy.android.tejas.feature.order.model.network.j.class);
                        if (jVar != null) {
                            address = jVar.getAddress();
                        } else {
                            address = null;
                        }
                        Address addressM3 = in.swiggy.android.widget.multisizemxn.item.n.M(address);
                        if (bVar2 != null) {
                            jobId = bVar2.getJobId();
                        } else {
                            jobId = null;
                        }
                        com.bumptech.glide.f.O(new j0(addressM3, bVar, jobId, ((in.swiggy.koordinates.compass.impl.c) bVar.f40939c).f85008d, 23));
                        if (bVar2 != null) {
                            in.swiggy.android.navigation.a aVar13 = bVar.f40938a;
                            aVar13.getClass();
                            LynxData lynxData3 = new LynxData(androidx.camera.camera2.internal.l.o(aVar13.f60181a.B, jobId2), false, 0, null, null, null, false, null, 254, null);
                            requestCode = lynxData3.getRequestCode();
                            intent = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
                            intent.putExtras(new n(lynxData3, false, null, null, null, null, null, 126).b());
                            if (requestCode == -9) {
                                appCompatActivity.startActivity(intent, null);
                            } else {
                                appCompatActivity.startActivityForResult(intent, requestCode, null);
                            }
                        }
                        paymentCorePlugin$processPostOrderEventRequestInternal$7$1.invoke();
                    }
                } else {
                    appCompatActivity.setResult(-1, intent3);
                    cVar2.e0();
                }
            } else if (x.q(str5, "DASH", true)) {
                aVar3 = this.f65561l;
                if (aVar3 != null) {
                    paymentCorePlugin$processPostOrderEventRequestInternal$5$1 = new PaymentCorePlugin$processPostOrderEventRequestInternal$5$1(0, cVar2, in.swiggy.android.swiggylynx.ui.c.class, "closeView", "closeView()V", 0);
                    str2 = postOrderRequestPayload.b;
                    bool = postOrderRequestPayload.f65580c;
                    aVar4 = aVar3.f40935a;
                    if (!Intrinsics.e(str2, "instamart")) {
                        dVar3 = (in.swiggy.android.tejas.feature.order.model.network.serialized.d) m.t().a(zVar.toString(), in.swiggy.android.tejas.feature.order.model.network.serialized.d.class);
                        if (dVar3 != null) {
                            bVar4 = null;
                        } else {
                            bVar4 = null;
                        }
                        in.swiggy.android.commons.utils.gson.c cVarT4 = m.t();
                        if (bVar4 != null) {
                            metadata3 = bVar4.getMetadata();
                        } else {
                            metadata3 = null;
                        }
                        jVar3 = (in.swiggy.android.tejas.feature.order.model.network.j) cVarT4.a(metadata3, in.swiggy.android.tejas.feature.order.model.network.j.class);
                        if (jVar3 != null) {
                            address3 = jVar3.getAddress();
                        } else {
                            address3 = null;
                        }
                        Address addressM4 = in.swiggy.android.widget.multisizemxn.item.n.M(address3);
                        if (bVar4 != null) {
                            jobId5 = bVar4.getJobId();
                        } else {
                            jobId5 = null;
                        }
                        com.bumptech.glide.f.O(new j0(addressM4, aVar3, jobId5, ((in.swiggy.koordinates.compass.impl.c) aVar3.f40936c).f85008d, 21));
                        bool2 = Boolean.TRUE;
                        if (Intrinsics.e(bool, bool2)) {
                            if (bVar4 != null) {
                                aVar4.d(appCompatActivity, jobId6);
                            }
                            paymentCorePlugin$processPostOrderEventRequestInternal$5$1.invoke();
                        } else {
                            function1 = this.t;
                            if (function1 != null) {
                                function1.invoke(bool2);
                            }
                        }
                    } else if (Intrinsics.e(bool, Boolean.TRUE)) {
                        String string3 = zVar.toString();
                        aVar4.getClass();
                        orderX = h.x(string3);
                        if (orderX != null) {
                            int i4 = DashActivity.n;
                            in.swiggy.android.widget.instamart.item.kit.marker.c.v(appCompatActivity, 7, str3);
                        }
                        appCompatActivity.setResult(-1, intent3);
                        paymentCorePlugin$processPostOrderEventRequestInternal$5$1.invoke();
                    }
                }
            } else if (x.q(str5, "INSTAMAX", true)) {
                cVar = this.f65562m;
                if (cVar != null) {
                    PaymentCorePlugin$processPostOrderEventRequestInternal$6$1 paymentCorePlugin$processPostOrderEventRequestInternal$6$2 = new PaymentCorePlugin$processPostOrderEventRequestInternal$6$1(0, cVar2, in.swiggy.android.swiggylynx.ui.c.class, "closeView", "closeView()V", 0);
                    dVar2 = (in.swiggy.android.tejas.feature.order.model.network.serialized.d) m.t().a(zVar.toString(), in.swiggy.android.tejas.feature.order.model.network.serialized.d.class);
                    if (dVar2 != null) {
                        bVar3 = null;
                    } else {
                        bVar3 = null;
                    }
                    in.swiggy.android.commons.utils.gson.c cVarT5 = m.t();
                    if (bVar3 != null) {
                        metadata2 = bVar3.getMetadata();
                    } else {
                        metadata2 = null;
                    }
                    jVar2 = (in.swiggy.android.tejas.feature.order.model.network.j) cVarT5.a(metadata2, in.swiggy.android.tejas.feature.order.model.network.j.class);
                    if (jVar2 != null) {
                        address2 = jVar2.getAddress();
                    } else {
                        address2 = null;
                    }
                    Address addressM5 = in.swiggy.android.widget.multisizemxn.item.n.M(address2);
                    if (bVar3 != null) {
                        jobId3 = bVar3.getJobId();
                    } else {
                        jobId3 = null;
                    }
                    com.bumptech.glide.f.O(new j0(addressM5, cVar, jobId3, ((in.swiggy.koordinates.compass.impl.c) cVar.f40942c).f85008d, 24));
                    if (bVar3 != null) {
                        in.swiggy.android.navigation.a aVar14 = cVar.f40941a;
                        aVar14.getClass();
                        LynxData lynxData4 = new LynxData(androidx.camera.camera2.internal.l.o(aVar14.f60181a.A, jobId4), false, 0, null, null, null, false, null, 254, null);
                        requestCode2 = lynxData4.getRequestCode();
                        intent2 = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
                        intent2.putExtras(new n(lynxData4, false, null, null, null, null, null, 126).b());
                        if (requestCode2 == -9) {
                            appCompatActivity.startActivity(intent2, null);
                        } else {
                            appCompatActivity.startActivityForResult(intent2, requestCode2, null);
                        }
                    }
                    paymentCorePlugin$processPostOrderEventRequestInternal$6$2.invoke();
                }
            } else if (x.q(str5, "INSANELYGOOD", true)) {
                bVar = this.n;
                if (bVar != null) {
                    PaymentCorePlugin$processPostOrderEventRequestInternal$7$1 paymentCorePlugin$processPostOrderEventRequestInternal$7$2 = new PaymentCorePlugin$processPostOrderEventRequestInternal$7$1(0, cVar2, in.swiggy.android.swiggylynx.ui.c.class, "closeView", "closeView()V", 0);
                    dVar = (in.swiggy.android.tejas.feature.order.model.network.serialized.d) m.t().a(zVar.toString(), in.swiggy.android.tejas.feature.order.model.network.serialized.d.class);
                    if (dVar != null) {
                        bVar2 = null;
                    } else {
                        bVar2 = null;
                    }
                    in.swiggy.android.commons.utils.gson.c cVarT6 = m.t();
                    if (bVar2 != null) {
                        metadata = bVar2.getMetadata();
                    } else {
                        metadata = null;
                    }
                    jVar = (in.swiggy.android.tejas.feature.order.model.network.j) cVarT6.a(metadata, in.swiggy.android.tejas.feature.order.model.network.j.class);
                    if (jVar != null) {
                        address = jVar.getAddress();
                    } else {
                        address = null;
                    }
                    Address addressM6 = in.swiggy.android.widget.multisizemxn.item.n.M(address);
                    if (bVar2 != null) {
                        jobId = bVar2.getJobId();
                    } else {
                        jobId = null;
                    }
                    com.bumptech.glide.f.O(new j0(addressM6, bVar, jobId, ((in.swiggy.koordinates.compass.impl.c) bVar.f40939c).f85008d, 23));
                    if (bVar2 != null) {
                        in.swiggy.android.navigation.a aVar15 = bVar.f40938a;
                        aVar15.getClass();
                        LynxData lynxData5 = new LynxData(androidx.camera.camera2.internal.l.o(aVar15.f60181a.B, jobId2), false, 0, null, null, null, false, null, 254, null);
                        requestCode = lynxData5.getRequestCode();
                        intent = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
                        intent.putExtras(new n(lynxData5, false, null, null, null, null, null, 126).b());
                        if (requestCode == -9) {
                            appCompatActivity.startActivity(intent, null);
                        } else {
                            appCompatActivity.startActivityForResult(intent, requestCode, null);
                        }
                    }
                    paymentCorePlugin$processPostOrderEventRequestInternal$7$2.invoke();
                }
            } else {
                appCompatActivity.setResult(-1, intent3);
                cVar2.e0();
            }
        } else if (!x.q(bVar5.getOrderType(), "SUBSCRIPTION", true)) {
            orderSubscriptions = bVar5.getOrderSubscriptions();
            if (orderSubscriptions != null || (aVar7 = (in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a) orderSubscriptions.get(0)) == null || (planDetails2 = aVar7.getPlanDetails()) == null || (cta2 = planDetails2.getCta()) == null || (link2 = cta2.getLink()) == null) {
                z = false;
            } else {
                if (!(link2.length() == 0)) {
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                Intent intent6 = new Intent();
                intent6.putExtra("refreshLandingPage", true);
                intent6.setAction("android.intent.action.VIEW");
                orderSubscriptions2 = bVar5.getOrderSubscriptions();
                if (orderSubscriptions2 != null && (aVar6 = (in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.a) orderSubscriptions2.get(0)) != null && (planDetails = aVar6.getPlanDetails()) != null && (cta = planDetails.getCta()) != null && (link = cta.getLink()) != null) {
                    str6 = link;
                }
                intent6.setData(Uri.parse(str6));
                intent6.addFlags(603979776);
                this.f65559j.a(intent6, appCompatActivity, true);
                cVar2.e0();
            } else if (x.q(str5, "DASH", true)) {
                aVar3 = this.f65561l;
                if (aVar3 != null) {
                    paymentCorePlugin$processPostOrderEventRequestInternal$5$1 = new PaymentCorePlugin$processPostOrderEventRequestInternal$5$1(0, cVar2, in.swiggy.android.swiggylynx.ui.c.class, "closeView", "closeView()V", 0);
                    str2 = postOrderRequestPayload.b;
                    bool = postOrderRequestPayload.f65580c;
                    aVar4 = aVar3.f40935a;
                    if (!Intrinsics.e(str2, "instamart")) {
                        dVar3 = (in.swiggy.android.tejas.feature.order.model.network.serialized.d) m.t().a(zVar.toString(), in.swiggy.android.tejas.feature.order.model.network.serialized.d.class);
                        if (dVar3 != null) {
                            bVar4 = null;
                        } else {
                            bVar4 = null;
                        }
                        in.swiggy.android.commons.utils.gson.c cVarT7 = m.t();
                        if (bVar4 != null) {
                            metadata3 = bVar4.getMetadata();
                        } else {
                            metadata3 = null;
                        }
                        jVar3 = (in.swiggy.android.tejas.feature.order.model.network.j) cVarT7.a(metadata3, in.swiggy.android.tejas.feature.order.model.network.j.class);
                        if (jVar3 != null) {
                            address3 = jVar3.getAddress();
                        } else {
                            address3 = null;
                        }
                        Address addressM7 = in.swiggy.android.widget.multisizemxn.item.n.M(address3);
                        if (bVar4 != null) {
                            jobId5 = bVar4.getJobId();
                        } else {
                            jobId5 = null;
                        }
                        com.bumptech.glide.f.O(new j0(addressM7, aVar3, jobId5, ((in.swiggy.koordinates.compass.impl.c) aVar3.f40936c).f85008d, 21));
                        bool2 = Boolean.TRUE;
                        if (Intrinsics.e(bool, bool2)) {
                            if (bVar4 != null) {
                                aVar4.d(appCompatActivity, jobId6);
                            }
                            paymentCorePlugin$processPostOrderEventRequestInternal$5$1.invoke();
                        } else {
                            function1 = this.t;
                            if (function1 != null) {
                                function1.invoke(bool2);
                            }
                        }
                    } else if (Intrinsics.e(bool, Boolean.TRUE)) {
                        String string4 = zVar.toString();
                        aVar4.getClass();
                        orderX = h.x(string4);
                        if (orderX != null) {
                            int i5 = DashActivity.n;
                            in.swiggy.android.widget.instamart.item.kit.marker.c.v(appCompatActivity, 7, str3);
                        }
                        appCompatActivity.setResult(-1, intent3);
                        paymentCorePlugin$processPostOrderEventRequestInternal$5$1.invoke();
                    }
                }
            } else if (x.q(str5, "INSTAMAX", true)) {
                cVar = this.f65562m;
                if (cVar != null) {
                    PaymentCorePlugin$processPostOrderEventRequestInternal$6$1 paymentCorePlugin$processPostOrderEventRequestInternal$6$3 = new PaymentCorePlugin$processPostOrderEventRequestInternal$6$1(0, cVar2, in.swiggy.android.swiggylynx.ui.c.class, "closeView", "closeView()V", 0);
                    dVar2 = (in.swiggy.android.tejas.feature.order.model.network.serialized.d) m.t().a(zVar.toString(), in.swiggy.android.tejas.feature.order.model.network.serialized.d.class);
                    if (dVar2 != null) {
                        bVar3 = null;
                    } else {
                        bVar3 = null;
                    }
                    in.swiggy.android.commons.utils.gson.c cVarT8 = m.t();
                    if (bVar3 != null) {
                        metadata2 = bVar3.getMetadata();
                    } else {
                        metadata2 = null;
                    }
                    jVar2 = (in.swiggy.android.tejas.feature.order.model.network.j) cVarT8.a(metadata2, in.swiggy.android.tejas.feature.order.model.network.j.class);
                    if (jVar2 != null) {
                        address2 = jVar2.getAddress();
                    } else {
                        address2 = null;
                    }
                    Address addressM8 = in.swiggy.android.widget.multisizemxn.item.n.M(address2);
                    if (bVar3 != null) {
                        jobId3 = bVar3.getJobId();
                    } else {
                        jobId3 = null;
                    }
                    com.bumptech.glide.f.O(new j0(addressM8, cVar, jobId3, ((in.swiggy.koordinates.compass.impl.c) cVar.f40942c).f85008d, 24));
                    if (bVar3 != null) {
                        in.swiggy.android.navigation.a aVar16 = cVar.f40941a;
                        aVar16.getClass();
                        LynxData lynxData6 = new LynxData(androidx.camera.camera2.internal.l.o(aVar16.f60181a.A, jobId4), false, 0, null, null, null, false, null, 254, null);
                        requestCode2 = lynxData6.getRequestCode();
                        intent2 = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
                        intent2.putExtras(new n(lynxData6, false, null, null, null, null, null, 126).b());
                        if (requestCode2 == -9) {
                            appCompatActivity.startActivity(intent2, null);
                        } else {
                            appCompatActivity.startActivityForResult(intent2, requestCode2, null);
                        }
                    }
                    paymentCorePlugin$processPostOrderEventRequestInternal$6$3.invoke();
                }
            } else if (x.q(str5, "INSANELYGOOD", true)) {
                bVar = this.n;
                if (bVar != null) {
                    PaymentCorePlugin$processPostOrderEventRequestInternal$7$1 paymentCorePlugin$processPostOrderEventRequestInternal$7$3 = new PaymentCorePlugin$processPostOrderEventRequestInternal$7$1(0, cVar2, in.swiggy.android.swiggylynx.ui.c.class, "closeView", "closeView()V", 0);
                    dVar = (in.swiggy.android.tejas.feature.order.model.network.serialized.d) m.t().a(zVar.toString(), in.swiggy.android.tejas.feature.order.model.network.serialized.d.class);
                    if (dVar != null) {
                        bVar2 = null;
                    } else {
                        bVar2 = null;
                    }
                    in.swiggy.android.commons.utils.gson.c cVarT9 = m.t();
                    if (bVar2 != null) {
                        metadata = bVar2.getMetadata();
                    } else {
                        metadata = null;
                    }
                    jVar = (in.swiggy.android.tejas.feature.order.model.network.j) cVarT9.a(metadata, in.swiggy.android.tejas.feature.order.model.network.j.class);
                    if (jVar != null) {
                        address = jVar.getAddress();
                    } else {
                        address = null;
                    }
                    Address addressM9 = in.swiggy.android.widget.multisizemxn.item.n.M(address);
                    if (bVar2 != null) {
                        jobId = bVar2.getJobId();
                    } else {
                        jobId = null;
                    }
                    com.bumptech.glide.f.O(new j0(addressM9, bVar, jobId, ((in.swiggy.koordinates.compass.impl.c) bVar.f40939c).f85008d, 23));
                    if (bVar2 != null) {
                        in.swiggy.android.navigation.a aVar17 = bVar.f40938a;
                        aVar17.getClass();
                        LynxData lynxData7 = new LynxData(androidx.camera.camera2.internal.l.o(aVar17.f60181a.B, jobId2), false, 0, null, null, null, false, null, 254, null);
                        requestCode = lynxData7.getRequestCode();
                        intent = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
                        intent.putExtras(new n(lynxData7, false, null, null, null, null, null, 126).b());
                        if (requestCode == -9) {
                            appCompatActivity.startActivity(intent, null);
                        } else {
                            appCompatActivity.startActivityForResult(intent, requestCode, null);
                        }
                    }
                    paymentCorePlugin$processPostOrderEventRequestInternal$7$3.invoke();
                }
            } else {
                appCompatActivity.setResult(-1, intent3);
                cVar2.e0();
            }
        } else if (x.q(str5, "DASH", true)) {
            aVar3 = this.f65561l;
            if (aVar3 != null) {
                paymentCorePlugin$processPostOrderEventRequestInternal$5$1 = new PaymentCorePlugin$processPostOrderEventRequestInternal$5$1(0, cVar2, in.swiggy.android.swiggylynx.ui.c.class, "closeView", "closeView()V", 0);
                str2 = postOrderRequestPayload.b;
                bool = postOrderRequestPayload.f65580c;
                aVar4 = aVar3.f40935a;
                if (!Intrinsics.e(str2, "instamart")) {
                    dVar3 = (in.swiggy.android.tejas.feature.order.model.network.serialized.d) m.t().a(zVar.toString(), in.swiggy.android.tejas.feature.order.model.network.serialized.d.class);
                    if (dVar3 != null || (orders3 = dVar3.getOrders()) == null || (aVar5 = (in.swiggy.android.tejas.feature.order.model.network.serialized.a) CollectionsKt.firstOrNull(orders3)) == null || (orderJobs3 = aVar5.getOrderJobs()) == null) {
                        bVar4 = null;
                    } else {
                        bVar4 = (in.swiggy.android.tejas.feature.order.model.network.serialized.b) CollectionsKt.firstOrNull(orderJobs3);
                    }
                    in.swiggy.android.commons.utils.gson.c cVarT10 = m.t();
                    if (bVar4 != null) {
                        metadata3 = bVar4.getMetadata();
                    } else {
                        metadata3 = null;
                    }
                    jVar3 = (in.swiggy.android.tejas.feature.order.model.network.j) cVarT10.a(metadata3, in.swiggy.android.tejas.feature.order.model.network.j.class);
                    if (jVar3 != null) {
                        address3 = jVar3.getAddress();
                    } else {
                        address3 = null;
                    }
                    Address addressM10 = in.swiggy.android.widget.multisizemxn.item.n.M(address3);
                    if (bVar4 != null) {
                        jobId5 = bVar4.getJobId();
                    } else {
                        jobId5 = null;
                    }
                    com.bumptech.glide.f.O(new j0(addressM10, aVar3, jobId5, ((in.swiggy.koordinates.compass.impl.c) aVar3.f40936c).f85008d, 21));
                    bool2 = Boolean.TRUE;
                    if (Intrinsics.e(bool, bool2)) {
                        if (bVar4 != null && (jobId6 = bVar4.getJobId()) != null) {
                            aVar4.d(appCompatActivity, jobId6);
                        }
                        paymentCorePlugin$processPostOrderEventRequestInternal$5$1.invoke();
                    } else {
                        function1 = this.t;
                        if (function1 != null) {
                            function1.invoke(bool2);
                        }
                    }
                } else if (Intrinsics.e(bool, Boolean.TRUE)) {
                    String string5 = zVar.toString();
                    aVar4.getClass();
                    orderX = h.x(string5);
                    if (orderX != null && (str3 = orderX.mOrderId) != null) {
                        int i6 = DashActivity.n;
                        in.swiggy.android.widget.instamart.item.kit.marker.c.v(appCompatActivity, 7, str3);
                    }
                    appCompatActivity.setResult(-1, intent3);
                    paymentCorePlugin$processPostOrderEventRequestInternal$5$1.invoke();
                }
            }
        } else if (x.q(str5, "INSTAMAX", true)) {
            cVar = this.f65562m;
            if (cVar != null) {
                PaymentCorePlugin$processPostOrderEventRequestInternal$6$1 paymentCorePlugin$processPostOrderEventRequestInternal$6$4 = new PaymentCorePlugin$processPostOrderEventRequestInternal$6$1(0, cVar2, in.swiggy.android.swiggylynx.ui.c.class, "closeView", "closeView()V", 0);
                dVar2 = (in.swiggy.android.tejas.feature.order.model.network.serialized.d) m.t().a(zVar.toString(), in.swiggy.android.tejas.feature.order.model.network.serialized.d.class);
                if (dVar2 != null || (orders2 = dVar2.getOrders()) == null || (aVar2 = (in.swiggy.android.tejas.feature.order.model.network.serialized.a) CollectionsKt.firstOrNull(orders2)) == null || (orderJobs2 = aVar2.getOrderJobs()) == null) {
                    bVar3 = null;
                } else {
                    bVar3 = (in.swiggy.android.tejas.feature.order.model.network.serialized.b) CollectionsKt.firstOrNull(orderJobs2);
                }
                in.swiggy.android.commons.utils.gson.c cVarT11 = m.t();
                if (bVar3 != null) {
                    metadata2 = bVar3.getMetadata();
                } else {
                    metadata2 = null;
                }
                jVar2 = (in.swiggy.android.tejas.feature.order.model.network.j) cVarT11.a(metadata2, in.swiggy.android.tejas.feature.order.model.network.j.class);
                if (jVar2 != null) {
                    address2 = jVar2.getAddress();
                } else {
                    address2 = null;
                }
                Address addressM11 = in.swiggy.android.widget.multisizemxn.item.n.M(address2);
                if (bVar3 != null) {
                    jobId3 = bVar3.getJobId();
                } else {
                    jobId3 = null;
                }
                com.bumptech.glide.f.O(new j0(addressM11, cVar, jobId3, ((in.swiggy.koordinates.compass.impl.c) cVar.f40942c).f85008d, 24));
                if (bVar3 != null && (jobId4 = bVar3.getJobId()) != null) {
                    in.swiggy.android.navigation.a aVar18 = cVar.f40941a;
                    aVar18.getClass();
                    LynxData lynxData8 = new LynxData(androidx.camera.camera2.internal.l.o(aVar18.f60181a.A, jobId4), false, 0, null, null, null, false, null, 254, null);
                    requestCode2 = lynxData8.getRequestCode();
                    intent2 = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
                    intent2.putExtras(new n(lynxData8, false, null, null, null, null, null, 126).b());
                    if (requestCode2 == -9) {
                        appCompatActivity.startActivity(intent2, null);
                    } else {
                        appCompatActivity.startActivityForResult(intent2, requestCode2, null);
                    }
                }
                paymentCorePlugin$processPostOrderEventRequestInternal$6$4.invoke();
            }
        } else if (x.q(str5, "INSANELYGOOD", true)) {
            bVar = this.n;
            if (bVar != null) {
                PaymentCorePlugin$processPostOrderEventRequestInternal$7$1 paymentCorePlugin$processPostOrderEventRequestInternal$7$4 = new PaymentCorePlugin$processPostOrderEventRequestInternal$7$1(0, cVar2, in.swiggy.android.swiggylynx.ui.c.class, "closeView", "closeView()V", 0);
                dVar = (in.swiggy.android.tejas.feature.order.model.network.serialized.d) m.t().a(zVar.toString(), in.swiggy.android.tejas.feature.order.model.network.serialized.d.class);
                if (dVar != null || (orders = dVar.getOrders()) == null || (aVar = (in.swiggy.android.tejas.feature.order.model.network.serialized.a) CollectionsKt.firstOrNull(orders)) == null || (orderJobs = aVar.getOrderJobs()) == null) {
                    bVar2 = null;
                } else {
                    bVar2 = (in.swiggy.android.tejas.feature.order.model.network.serialized.b) CollectionsKt.firstOrNull(orderJobs);
                }
                in.swiggy.android.commons.utils.gson.c cVarT12 = m.t();
                if (bVar2 != null) {
                    metadata = bVar2.getMetadata();
                } else {
                    metadata = null;
                }
                jVar = (in.swiggy.android.tejas.feature.order.model.network.j) cVarT12.a(metadata, in.swiggy.android.tejas.feature.order.model.network.j.class);
                if (jVar != null) {
                    address = jVar.getAddress();
                } else {
                    address = null;
                }
                Address addressM12 = in.swiggy.android.widget.multisizemxn.item.n.M(address);
                if (bVar2 != null) {
                    jobId = bVar2.getJobId();
                } else {
                    jobId = null;
                }
                com.bumptech.glide.f.O(new j0(addressM12, bVar, jobId, ((in.swiggy.koordinates.compass.impl.c) bVar.f40939c).f85008d, 23));
                if (bVar2 != null && (jobId2 = bVar2.getJobId()) != null) {
                    in.swiggy.android.navigation.a aVar19 = bVar.f40938a;
                    aVar19.getClass();
                    LynxData lynxData9 = new LynxData(androidx.camera.camera2.internal.l.o(aVar19.f60181a.B, jobId2), false, 0, null, null, null, false, null, 254, null);
                    requestCode = lynxData9.getRequestCode();
                    intent = new Intent(appCompatActivity, (Class<?>) LynxActivity.class);
                    intent.putExtras(new n(lynxData9, false, null, null, null, null, null, 126).b());
                    if (requestCode == -9) {
                        appCompatActivity.startActivity(intent, null);
                    } else {
                        appCompatActivity.startActivityForResult(intent, requestCode, null);
                    }
                }
                paymentCorePlugin$processPostOrderEventRequestInternal$7$4.invoke();
            }
        } else {
            appCompatActivity.setResult(-1, intent3);
            cVar2.e0();
        }
        com.swiggy.lynx.model.response.a aVar20 = com.swiggy.lynx.model.response.a.INSTANCE;
        com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, aVar20, aVar20.serializer(), 2);
    }

    public final void J(SendLinkAccountStatusRequestPayload sendLinkAccountStatusRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        boolean zE = Intrinsics.e(sendLinkAccountStatusRequestPayload.f65586a, "mmt");
        AppCompatActivity appCompatActivity = this.b;
        if (zE) {
            Intent intentPutExtra = new Intent().putExtra("response", new WalletPlugin$Companion$ActivityResponseData("link-wallet", sendLinkAccountStatusRequestPayload.f65586a, (String) null, sendLinkAccountStatusRequestPayload.f65589e, 4));
            intentPutExtra.getClass();
            appCompatActivity.setResult(-1, intentPutExtra);
        } else {
            String str2 = sendLinkAccountStatusRequestPayload.f65588d;
            if (str2 != null && Intrinsics.e(sendLinkAccountStatusRequestPayload.f65590f, "ACCOUNTS")) {
                Intent intentPutExtra2 = new Intent().putExtra("response", new WalletPlugin$Companion$ActivityResponseData("link-wallet", sendLinkAccountStatusRequestPayload.f65586a, str2, (String) null, 24));
                intentPutExtra2.getClass();
                appCompatActivity.setResult(-1, intentPutExtra2);
                appCompatActivity.finish();
            }
        }
        com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
        com.swiggy.lynx.webinterface.f.b(swiggyLynxWebView, str, null, aVar, aVar.serializer(), 2);
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        b.Companion.getClass();
        return a0.e(a.b, a.f65546c, a.f65547d, a.f65548e, a.f65549f, a.f65550g, a.f65551h);
    }
}
