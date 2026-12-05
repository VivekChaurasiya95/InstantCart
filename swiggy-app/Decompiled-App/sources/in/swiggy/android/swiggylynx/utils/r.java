package in.swiggy.android.swiggylynx.utils;

import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.webkit.JavascriptInterface;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.swiggylynx.plugin.dash.instamart.InstamartGetLocalCartPayload;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DealCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DinersCartStorageData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.DinersCartPayLoad;
import in.swiggy.android.swiggylynx.plugin.payment.juspayplugin.juspayeligibility.CredEligibilityCache;
import in.swiggy.android.swiggylynx.state.IMCartResponseResult;
import in.swiggy.android.swiggylynx.ui.LynxActivity;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.oldapi.models.cart.a1;
import in.swiggy.android.tejas.oldapi.models.cart.b0;
import in.swiggy.android.tejas.oldapi.models.cart.d1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class r {

    @NotNull
    public static final m Companion = new m();
    public static final kotlinx.serialization.json.r p = kotlinx.serialization.json.s.a(new in.swiggy.android.swiggylynx.plugin.cart.h(17));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dependencyconfig.g f66082a;
    public final ICartService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.swiggylynx.plugin.dinersCart.g f66083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f66084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f66085e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f66086f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.camera.view.c f66087g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.repositories.cart.interfaces.c f66088h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.repositories.cart.interfaces.f f66089i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f66090j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f66091k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.foodcart.plugins.g f66092l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final IFeatureFlags f66093m;
    public final PackageManager n;
    public final SharedPreferences o;

    public r(in.swiggy.android.dependencyconfig.g gVar, ICartService iCartService, in.swiggy.android.swiggylynx.plugin.dinersCart.g gVar2, boolean z, in.swiggy.android.analytics.newrelic.b bVar, q qVar, androidx.camera.view.c cVar, in.swiggy.android.repositories.cart.interfaces.c cVar2, in.swiggy.android.repositories.cart.interfaces.f fVar, String str, String str2, in.swiggy.android.foodcart.plugins.g gVar3, IFeatureFlags iFeatureFlags, PackageManager packageManager, SharedPreferences sharedPreferences) {
        iCartService.getClass();
        gVar2.getClass();
        cVar.getClass();
        fVar.getClass();
        this.f66082a = gVar;
        this.b = iCartService;
        this.f66083c = gVar2;
        this.f66084d = z;
        this.f66085e = bVar;
        this.f66086f = qVar;
        this.f66087g = cVar;
        this.f66088h = cVar2;
        this.f66089i = fVar;
        this.f66090j = str;
        this.f66091k = str2;
        this.f66092l = gVar3;
        this.f66093m = iFeatureFlags;
        this.n = packageManager;
        this.o = sharedPreferences;
    }

    public static String a() {
        kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
        com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
        return aVar.d(aVar2.serializer(), aVar2);
    }

    public static f d(String str) {
        if (str != null) {
            if (StringsKt.T(str) || str.equals("[object Object]")) {
                str = null;
            }
            if (str != null) {
                try {
                    return new p((SwiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest) p.b(str, SwiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest.INSTANCE.serializer()));
                } catch (Exception e2) {
                    w.l("SwiggyLynxDirectRequestProcessor", e2);
                    return o.f66080a;
                }
            }
        }
        return n.f66079a;
    }

    public final void b(String str) {
        this.f66085e.a("payment_web_native_bridge_response", p0.e(new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "direct_bridge"), new Pair("status_code", 0), new Pair("status_message", str)));
    }

    public final void c(String str, String str2, Boolean bool, String str3, String str4) {
        Pair pair = new Pair("failure_type", str);
        Pair pair2 = new Pair(PaymentConstants.PAYLOAD, str2);
        if (str3 == null) {
            str3 = "unknown";
        }
        LinkedHashMap linkedHashMapI = p0.i(pair, pair2, new Pair("flow_type", str3));
        if (bool != null) {
            linkedHashMapI.put("use_v2_structure", String.valueOf(bool.booleanValue()));
        }
        if (str4 != null) {
            linkedHashMapI.put("local_cart_type", str4);
        }
        this.f66085e.a("dineout_direct_bridge_empty_response", linkedHashMapI);
    }

    @JavascriptInterface
    public final String dineoutGetLocalCart(@NotNull String str) {
        String str2;
        Boolean bool;
        in.swiggy.android.analytics.newrelic.b bVar = this.f66085e;
        str.getClass();
        if (!this.f66084d) {
            return null;
        }
        try {
            try {
                String str3 = ((SwiggyLynxDirectRequestProcessor$DineoutGetLocalCartRequest) kotlinx.serialization.json.b.f88604d.b(str, SwiggyLynxDirectRequestProcessor$DineoutGetLocalCartRequest.INSTANCE.serializer())).f66051a;
                str2 = (str3 == null || StringsKt.T(str3)) ? null : str3;
            } catch (Exception e2) {
                w.l("SwiggyLynxDirectRequestProcessor", e2);
            }
            if (str2 == null) {
                c("parse_failure", str, null, null, null);
                return a();
            }
            try {
                bool = ((SwiggyLynxDirectRequestProcessor$DineoutGetLocalCartRequest) kotlinx.serialization.json.b.f88604d.b(str, SwiggyLynxDirectRequestProcessor$DineoutGetLocalCartRequest.INSTANCE.serializer())).b;
            } catch (Exception e3) {
                w.l("SwiggyLynxDirectRequestProcessor", e3);
                bool = null;
            }
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            DinersCartStorageData dinersCartStorageDataB = ((in.swiggy.android.docart.persistance.a) this.f66083c).b(str2);
            if (dinersCartStorageDataB == null) {
                dinersCartStorageDataB = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.q(this.f66093m, str2);
            }
            if (dinersCartStorageDataB == null) {
                c("null_cart", str, Boolean.valueOf(zBooleanValue), str2, null);
                return a();
            }
            if (str2.equals("TABLE_RESERVATION_CART")) {
                DealCartData dealCartData = dinersCartStorageDataB instanceof DealCartData ? (DealCartData) dinersCartStorageDataB : null;
                if (dealCartData != null) {
                    in.swiggy.android.notificationkit.processors.b.E(bVar, "direct_bridge_get_local_cart", dealCartData);
                }
            }
            DinersCartPayLoad dinersCartPayLoadA = this.f66082a.a(str2, dinersCartStorageDataB, Boolean.valueOf(zBooleanValue));
            if (dinersCartPayLoadA != null) {
                return kotlinx.serialization.json.b.f88604d.d(DinersCartPayLoad.INSTANCE.serializer(), dinersCartPayLoadA);
            }
            c("null_payload", str, Boolean.valueOf(zBooleanValue), str2, kotlin.jvm.internal.q.a(dinersCartStorageDataB.getClass()).f());
            return a();
        } catch (Exception e4) {
            w.l("SwiggyLynxDirectRequestProcessor", e4);
            Pair pair = new Pair(PaymentConstants.PAYLOAD, str);
            String message = e4.getMessage();
            if (message == null) {
                message = e4.toString();
            }
            bVar.a("dineout_direct_bridge_get_local_cart_fail", p0.i(pair, new Pair("payload_exception", message)));
            return a();
        }
    }

    @JavascriptInterface
    @NotNull
    public final String getIMCartFromNative() {
        try {
            q qVar = this.f66086f;
            if (qVar != null) {
                dagger.a aVar = ((LynxActivity) qVar).V;
                if (aVar == null) {
                    Intrinsics.l("imCartImprovementChangesUseCase");
                    throw null;
                }
                in.swiggy.android.swiggylynx.usecase.c cVar = (in.swiggy.android.swiggylynx.usecase.c) aVar.get();
                cVar.f66040j = false;
                IMCartResponseResult iMCartResponseResult = (IMCartResponseResult) cVar.f66037g.getValue();
                if (iMCartResponseResult != null) {
                    kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
                    return aVar2.d(z1.f88597a, aVar2.d(IMCartResponseResult.INSTANCE.serializer(), iMCartResponseResult));
                }
            }
            kotlinx.serialization.json.a aVar3 = kotlinx.serialization.json.b.f88604d;
            com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
            return aVar3.d(aVar4.serializer(), aVar4);
        } catch (Exception e2) {
            w.l("SwiggyLynxDirectRequestProcessor", e2);
            kotlinx.serialization.json.a aVar5 = kotlinx.serialization.json.b.f88604d;
            com.swiggy.lynx.model.response.a aVar6 = com.swiggy.lynx.model.response.a.INSTANCE;
            return aVar5.d(aVar6.serializer(), aVar6);
        }
    }

    @JavascriptInterface
    @NotNull
    public final String getIMHomeFromNative() {
        try {
            in.swiggy.android.instamart.repository.k kVar = (in.swiggy.android.instamart.repository.k) this.f66087g.f1978d;
            boolean zH = kVar.h();
            String string = kVar.f54096f;
            if (zH && string == null) {
                string = kVar.f54092a.getString("KEY_PAGE_CONFIG_JSON", null);
            }
            if (string != null) {
                return string;
            }
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            return aVar.d(aVar2.serializer(), aVar2);
        } catch (Exception e2) {
            w.l("SwiggyLynxDirectRequestProcessor", e2);
            kotlinx.serialization.json.a aVar3 = kotlinx.serialization.json.b.f88604d;
            com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
            return aVar3.d(aVar4.serializer(), aVar4);
        }
    }

    @JavascriptInterface
    @NotNull
    public final String getIMLocalCart() {
        try {
            boolean z = this.f66087g.f1976a;
            in.swiggy.android.dependencyconfig.g gVar = this.f66082a;
            if (z) {
                return kotlinx.serialization.json.b.f88604d.d(InstamartGetLocalCartPayload.INSTANCE.serializer(), gVar.f());
            }
            return kotlinx.serialization.json.b.f88604d.d(InstamartGetLocalCartPayload.INSTANCE.serializer(), gVar.d());
        } catch (Exception e2) {
            w.l("SwiggyLynxDirectRequestProcessor", e2);
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            return aVar.d(aVar2.serializer(), aVar2);
        }
    }

    @JavascriptInterface
    @NotNull
    public final String getIMLocalCartWithLayout() {
        try {
            in.swiggy.android.dependencyconfig.g gVar = this.f66082a;
            String str = null;
            if (!com.facebook.appevents.j.O(gVar.f41481j.getValue("android_im_cart_api_layout_kill_switch"), com.facebook.appevents.j.O(v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                in.swiggy.android.instamart.repository.i iVar = gVar.f41483l;
                String str2 = iVar.f54087g;
                iVar.f54087g = null;
                str = str2;
            }
            return str == null ? "" : str;
        } catch (Exception e2) {
            w.l("SwiggyLynxDirectRequestProcessor", e2);
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0132 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:3:0x000a, B:5:0x0012, B:10:0x0020, B:12:0x0024, B:15:0x002b, B:17:0x002f, B:19:0x0033, B:21:0x0037, B:24:0x003e, B:26:0x0042, B:28:0x0046, B:31:0x004c, B:42:0x0064, B:45:0x006b, B:57:0x0091, B:59:0x009a, B:46:0x006e, B:48:0x0075, B:52:0x0082, B:56:0x008b, B:50:0x007b, B:37:0x0059, B:60:0x00b1, B:62:0x00b5, B:63:0x00ba, B:65:0x00be, B:67:0x00c6, B:69:0x00ca, B:86:0x00f6, B:89:0x00fe, B:91:0x0104, B:93:0x0110, B:97:0x0126, B:99:0x012c, B:101:0x0132, B:102:0x0134, B:105:0x013b, B:107:0x0141, B:109:0x0152, B:112:0x0166, B:113:0x0170, B:115:0x0179, B:117:0x0182, B:124:0x0199, B:126:0x01a2, B:128:0x01b3, B:132:0x01c5, B:120:0x018c, B:122:0x0190, B:134:0x01ca, B:74:0x00d4, B:76:0x00d8, B:80:0x00e1, B:82:0x00e9, B:85:0x00f2), top: B:139:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:104:0x013a  */
    /* JADX WARN: Code duplicated, block: B:105:0x013b A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:3:0x000a, B:5:0x0012, B:10:0x0020, B:12:0x0024, B:15:0x002b, B:17:0x002f, B:19:0x0033, B:21:0x0037, B:24:0x003e, B:26:0x0042, B:28:0x0046, B:31:0x004c, B:42:0x0064, B:45:0x006b, B:57:0x0091, B:59:0x009a, B:46:0x006e, B:48:0x0075, B:52:0x0082, B:56:0x008b, B:50:0x007b, B:37:0x0059, B:60:0x00b1, B:62:0x00b5, B:63:0x00ba, B:65:0x00be, B:67:0x00c6, B:69:0x00ca, B:86:0x00f6, B:89:0x00fe, B:91:0x0104, B:93:0x0110, B:97:0x0126, B:99:0x012c, B:101:0x0132, B:102:0x0134, B:105:0x013b, B:107:0x0141, B:109:0x0152, B:112:0x0166, B:113:0x0170, B:115:0x0179, B:117:0x0182, B:124:0x0199, B:126:0x01a2, B:128:0x01b3, B:132:0x01c5, B:120:0x018c, B:122:0x0190, B:134:0x01ca, B:74:0x00d4, B:76:0x00d8, B:80:0x00e1, B:82:0x00e9, B:85:0x00f2), top: B:139:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0141 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:3:0x000a, B:5:0x0012, B:10:0x0020, B:12:0x0024, B:15:0x002b, B:17:0x002f, B:19:0x0033, B:21:0x0037, B:24:0x003e, B:26:0x0042, B:28:0x0046, B:31:0x004c, B:42:0x0064, B:45:0x006b, B:57:0x0091, B:59:0x009a, B:46:0x006e, B:48:0x0075, B:52:0x0082, B:56:0x008b, B:50:0x007b, B:37:0x0059, B:60:0x00b1, B:62:0x00b5, B:63:0x00ba, B:65:0x00be, B:67:0x00c6, B:69:0x00ca, B:86:0x00f6, B:89:0x00fe, B:91:0x0104, B:93:0x0110, B:97:0x0126, B:99:0x012c, B:101:0x0132, B:102:0x0134, B:105:0x013b, B:107:0x0141, B:109:0x0152, B:112:0x0166, B:113:0x0170, B:115:0x0179, B:117:0x0182, B:124:0x0199, B:126:0x01a2, B:128:0x01b3, B:132:0x01c5, B:120:0x018c, B:122:0x0190, B:134:0x01ca, B:74:0x00d4, B:76:0x00d8, B:80:0x00e1, B:82:0x00e9, B:85:0x00f2), top: B:139:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0151  */
    /* JADX WARN: Code duplicated, block: B:111:0x0165  */
    /* JADX WARN: Code duplicated, block: B:113:0x0170 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:3:0x000a, B:5:0x0012, B:10:0x0020, B:12:0x0024, B:15:0x002b, B:17:0x002f, B:19:0x0033, B:21:0x0037, B:24:0x003e, B:26:0x0042, B:28:0x0046, B:31:0x004c, B:42:0x0064, B:45:0x006b, B:57:0x0091, B:59:0x009a, B:46:0x006e, B:48:0x0075, B:52:0x0082, B:56:0x008b, B:50:0x007b, B:37:0x0059, B:60:0x00b1, B:62:0x00b5, B:63:0x00ba, B:65:0x00be, B:67:0x00c6, B:69:0x00ca, B:86:0x00f6, B:89:0x00fe, B:91:0x0104, B:93:0x0110, B:97:0x0126, B:99:0x012c, B:101:0x0132, B:102:0x0134, B:105:0x013b, B:107:0x0141, B:109:0x0152, B:112:0x0166, B:113:0x0170, B:115:0x0179, B:117:0x0182, B:124:0x0199, B:126:0x01a2, B:128:0x01b3, B:132:0x01c5, B:120:0x018c, B:122:0x0190, B:134:0x01ca, B:74:0x00d4, B:76:0x00d8, B:80:0x00e1, B:82:0x00e9, B:85:0x00f2), top: B:139:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:115:0x0179 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:3:0x000a, B:5:0x0012, B:10:0x0020, B:12:0x0024, B:15:0x002b, B:17:0x002f, B:19:0x0033, B:21:0x0037, B:24:0x003e, B:26:0x0042, B:28:0x0046, B:31:0x004c, B:42:0x0064, B:45:0x006b, B:57:0x0091, B:59:0x009a, B:46:0x006e, B:48:0x0075, B:52:0x0082, B:56:0x008b, B:50:0x007b, B:37:0x0059, B:60:0x00b1, B:62:0x00b5, B:63:0x00ba, B:65:0x00be, B:67:0x00c6, B:69:0x00ca, B:86:0x00f6, B:89:0x00fe, B:91:0x0104, B:93:0x0110, B:97:0x0126, B:99:0x012c, B:101:0x0132, B:102:0x0134, B:105:0x013b, B:107:0x0141, B:109:0x0152, B:112:0x0166, B:113:0x0170, B:115:0x0179, B:117:0x0182, B:124:0x0199, B:126:0x01a2, B:128:0x01b3, B:132:0x01c5, B:120:0x018c, B:122:0x0190, B:134:0x01ca, B:74:0x00d4, B:76:0x00d8, B:80:0x00e1, B:82:0x00e9, B:85:0x00f2), top: B:139:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:126:0x01a2 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:3:0x000a, B:5:0x0012, B:10:0x0020, B:12:0x0024, B:15:0x002b, B:17:0x002f, B:19:0x0033, B:21:0x0037, B:24:0x003e, B:26:0x0042, B:28:0x0046, B:31:0x004c, B:42:0x0064, B:45:0x006b, B:57:0x0091, B:59:0x009a, B:46:0x006e, B:48:0x0075, B:52:0x0082, B:56:0x008b, B:50:0x007b, B:37:0x0059, B:60:0x00b1, B:62:0x00b5, B:63:0x00ba, B:65:0x00be, B:67:0x00c6, B:69:0x00ca, B:86:0x00f6, B:89:0x00fe, B:91:0x0104, B:93:0x0110, B:97:0x0126, B:99:0x012c, B:101:0x0132, B:102:0x0134, B:105:0x013b, B:107:0x0141, B:109:0x0152, B:112:0x0166, B:113:0x0170, B:115:0x0179, B:117:0x0182, B:124:0x0199, B:126:0x01a2, B:128:0x01b3, B:132:0x01c5, B:120:0x018c, B:122:0x0190, B:134:0x01ca, B:74:0x00d4, B:76:0x00d8, B:80:0x00e1, B:82:0x00e9, B:85:0x00f2), top: B:139:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:127:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:130:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:131:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x0057  */
    /* JADX WARN: Code duplicated, block: B:40:0x0061  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4 A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:3:0x000a, B:5:0x0012, B:10:0x0020, B:12:0x0024, B:15:0x002b, B:17:0x002f, B:19:0x0033, B:21:0x0037, B:24:0x003e, B:26:0x0042, B:28:0x0046, B:31:0x004c, B:42:0x0064, B:45:0x006b, B:57:0x0091, B:59:0x009a, B:46:0x006e, B:48:0x0075, B:52:0x0082, B:56:0x008b, B:50:0x007b, B:37:0x0059, B:60:0x00b1, B:62:0x00b5, B:63:0x00ba, B:65:0x00be, B:67:0x00c6, B:69:0x00ca, B:86:0x00f6, B:89:0x00fe, B:91:0x0104, B:93:0x0110, B:97:0x0126, B:99:0x012c, B:101:0x0132, B:102:0x0134, B:105:0x013b, B:107:0x0141, B:109:0x0152, B:112:0x0166, B:113:0x0170, B:115:0x0179, B:117:0x0182, B:124:0x0199, B:126:0x01a2, B:128:0x01b3, B:132:0x01c5, B:120:0x018c, B:122:0x0190, B:134:0x01ca, B:74:0x00d4, B:76:0x00d8, B:80:0x00e1, B:82:0x00e9, B:85:0x00f2), top: B:139:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:99:0x012c A[Catch: Exception -> 0x001a, TryCatch #0 {Exception -> 0x001a, blocks: (B:3:0x000a, B:5:0x0012, B:10:0x0020, B:12:0x0024, B:15:0x002b, B:17:0x002f, B:19:0x0033, B:21:0x0037, B:24:0x003e, B:26:0x0042, B:28:0x0046, B:31:0x004c, B:42:0x0064, B:45:0x006b, B:57:0x0091, B:59:0x009a, B:46:0x006e, B:48:0x0075, B:52:0x0082, B:56:0x008b, B:50:0x007b, B:37:0x0059, B:60:0x00b1, B:62:0x00b5, B:63:0x00ba, B:65:0x00be, B:67:0x00c6, B:69:0x00ca, B:86:0x00f6, B:89:0x00fe, B:91:0x0104, B:93:0x0110, B:97:0x0126, B:99:0x012c, B:101:0x0132, B:102:0x0134, B:105:0x013b, B:107:0x0141, B:109:0x0152, B:112:0x0166, B:113:0x0170, B:115:0x0179, B:117:0x0182, B:124:0x0199, B:126:0x01a2, B:128:0x01b3, B:132:0x01c5, B:120:0x018c, B:122:0x0190, B:134:0x01ca, B:74:0x00d4, B:76:0x00d8, B:80:0x00e1, B:82:0x00e9, B:85:0x00f2), top: B:139:0x000a }] */
    @JavascriptInterface
    @NotNull
    public final String getLocalCart(String str) {
        String strA;
        String str2;
        in.swiggy.android.repositories.cart.interfaces.f fVar;
        in.swiggy.android.repositories.cart.interfaces.c cVar;
        SharedPreferences sharedPreferences;
        PackageManager packageManager;
        IFeatureFlags iFeatureFlags;
        String str3;
        List<in.swiggy.android.tejas.commons.oldapi.models.cart.a> list;
        List<d1> list2;
        a1 a1Var;
        String strA2;
        b0 b0VarH;
        List childCarts;
        a1 a1Var2;
        String strA3;
        String str4;
        Collection collection;
        SwiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest swiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest;
        SwiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant swiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant;
        SwiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest swiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest2;
        String str5 = this.f66090j;
        in.swiggy.android.dependencyconfig.g gVar = this.f66082a;
        try {
            f fVarD = d(str);
            if (fVarD instanceof o) {
                b("get_local_cart_parse_failure: Parse failure");
                strA = a();
            } else {
                strA = null;
            }
            if (strA == null) {
                p pVar = fVarD instanceof p ? (p) fVarD : null;
                String str6 = (pVar == null || (swiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest2 = pVar.f66081a) == null) ? null : swiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest2.f66052a;
                p pVar2 = fVarD instanceof p ? (p) fVarD : null;
                String str7 = (pVar2 == null || (swiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest = pVar2.f66081a) == null || (swiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant = swiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest.b) == null) ? null : swiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant.f66053a;
                if (str7 != null) {
                    str4 = !StringsKt.T(str7) ? str7 : null;
                    if (str4 == null) {
                        if (str6 != null) {
                            str4 = null;
                        } else {
                            str4 = null;
                        }
                    }
                } else if (str6 != null || StringsKt.T(str6)) {
                    str4 = null;
                } else {
                    str4 = str6;
                }
                if (str4 == null || StringsKt.T(str4)) {
                    ArrayList arrayList = new ArrayList();
                    if (str6 == null || StringsKt.T(str6)) {
                        arrayList.add("x-cart-type");
                    }
                    if (str7 == null || StringsKt.T(str7)) {
                        arrayList.add("tenant.cartType");
                    }
                    collection = arrayList;
                } else {
                    collection = EmptyList.f87280a;
                }
                if (!collection.isEmpty()) {
                    collection.getClass();
                    b("get_local_cart_expected_fields_missing: ".concat(CollectionsKt.b0(collection, null, null, null, null, 63)));
                }
            }
            in.swiggy.android.foodcart.plugins.g gVar2 = this.f66092l;
            if (gVar2 != null) {
                gVar2.b.a();
            }
            if (fVarD instanceof p) {
                SwiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest swiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest3 = ((p) fVarD).f66081a;
                SwiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant swiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant2 = swiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest3.b;
                if (swiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant2 == null || (str2 = swiggyLynxDirectRequestProcessor$GetLocalCartDirectTenant2.f66053a) == null) {
                    str2 = swiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest3.f66052a;
                    if (str2 != null || StringsKt.T(str2)) {
                    }
                } else {
                    if (StringsKt.T(str2)) {
                        str2 = null;
                    }
                    if (str2 == null) {
                        str2 = swiggyLynxDirectRequestProcessor$GetLocalCartDirectRequest3.f66052a;
                        if (str2 != null) {
                        }
                    }
                }
                boolean zM = gVar.m(str2);
                if (strA == null && ((str2 == null || StringsKt.T(str2)) && this.b.getCart().isEmpty())) {
                    strA = a();
                }
                fVar = this.f66089i;
                cVar = this.f66088h;
                sharedPreferences = this.o;
                packageManager = this.n;
                iFeatureFlags = this.f66093m;
                str3 = this.f66091k;
                if (strA == null && zM) {
                    b0VarH = gVar.h(str2);
                    if (b0VarH == null) {
                        b("get_local_cart_failure: Empty response");
                        strA = a();
                    } else {
                        childCarts = b0VarH.getChildCarts();
                        if (childCarts == null) {
                            childCarts = EmptyList.f87280a;
                        }
                        if (childCarts.isEmpty()) {
                            b("get_local_cart_failure: Empty response");
                            strA = a();
                        } else {
                            if (in.swiggy.android.widget.rxcards.viewmodels.rig.o.F(iFeatureFlags)) {
                                a1Var2 = new a1(in.swiggy.android.widget.rxcards.viewmodels.rig.h.o(packageManager), CredEligibilityCache.INSTANCE.isEligible(sharedPreferences));
                            } else {
                                a1Var2 = null;
                            }
                            String json = GsonInstrumentation.toJson(new Gson(), b0.a(b0VarH, a1Var2));
                            strA3 = d.a(str2);
                            if (strA3 == null) {
                                strA3 = str3;
                            }
                            kotlinx.serialization.json.r rVar = b.f66056a;
                            json.getClass();
                            strA = b.a(json, cVar, fVar, strA3);
                        }
                    }
                }
                if (strA == null) {
                    return strA;
                }
                in.swiggy.android.tejas.oldapi.models.cart.d dVarG = gVar.g(str2, str5, str3);
                list = dVarG.mCartItems;
                if ((list != null || !(!list.isEmpty())) && ((list2 = dVarG.subscriptionCartItems) == null || !(!list2.isEmpty()))) {
                    b("get_local_cart_failure: Empty response");
                    return a();
                }
                gVar.l(dVarG, str2, str5, str3);
                if (in.swiggy.android.widget.rxcards.viewmodels.rig.o.F(iFeatureFlags)) {
                    a1Var = new a1(in.swiggy.android.widget.rxcards.viewmodels.rig.h.o(packageManager), CredEligibilityCache.INSTANCE.isEligible(sharedPreferences));
                } else {
                    a1Var = null;
                }
                dVarG.savedPaymentInstruments = a1Var;
                String strD = kotlinx.serialization.json.b.f88604d.d(in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.serializers.a.f65126a, dVarG);
                strA2 = d.a(str2);
                if (strA2 == null) {
                    str3 = strA2;
                }
                return b.a(strD, cVar, fVar, str3);
            }
            if (!fVarD.equals(n.f66079a) && !fVarD.equals(o.f66080a)) {
                androidx.work.impl.model.p.j();
            }
            str2 = null;
            boolean zM2 = gVar.m(str2);
            if (strA == null) {
                strA = a();
            }
            fVar = this.f66089i;
            cVar = this.f66088h;
            sharedPreferences = this.o;
            packageManager = this.n;
            iFeatureFlags = this.f66093m;
            str3 = this.f66091k;
            if (strA == null) {
                b0VarH = gVar.h(str2);
                if (b0VarH == null) {
                    b("get_local_cart_failure: Empty response");
                    strA = a();
                } else {
                    childCarts = b0VarH.getChildCarts();
                    if (childCarts == null) {
                        childCarts = EmptyList.f87280a;
                    }
                    if (childCarts.isEmpty()) {
                        b("get_local_cart_failure: Empty response");
                        strA = a();
                    } else {
                        if (in.swiggy.android.widget.rxcards.viewmodels.rig.o.F(iFeatureFlags)) {
                            a1Var2 = new a1(in.swiggy.android.widget.rxcards.viewmodels.rig.h.o(packageManager), CredEligibilityCache.INSTANCE.isEligible(sharedPreferences));
                        } else {
                            a1Var2 = null;
                        }
                        String json2 = GsonInstrumentation.toJson(new Gson(), b0.a(b0VarH, a1Var2));
                        strA3 = d.a(str2);
                        if (strA3 == null) {
                            strA3 = str3;
                        }
                        kotlinx.serialization.json.r rVar2 = b.f66056a;
                        json2.getClass();
                        strA = b.a(json2, cVar, fVar, strA3);
                    }
                }
            }
            if (strA == null) {
                return strA;
            }
            in.swiggy.android.tejas.oldapi.models.cart.d dVarG2 = gVar.g(str2, str5, str3);
            list = dVarG2.mCartItems;
            if (list != null) {
                b("get_local_cart_failure: Empty response");
                return a();
            }
            b("get_local_cart_failure: Empty response");
            return a();
            gVar.l(dVarG2, str2, str5, str3);
            if (in.swiggy.android.widget.rxcards.viewmodels.rig.o.F(iFeatureFlags)) {
                a1Var = new a1(in.swiggy.android.widget.rxcards.viewmodels.rig.h.o(packageManager), CredEligibilityCache.INSTANCE.isEligible(sharedPreferences));
            } else {
                a1Var = null;
            }
            dVarG2.savedPaymentInstruments = a1Var;
            String strD2 = kotlinx.serialization.json.b.f88604d.d(in.swiggy.android.swiggylynx.plugin.cart.updateLocalCart.serializers.a.f65126a, dVarG2);
            strA2 = d.a(str2);
            if (strA2 == null) {
                str3 = strA2;
            }
            return b.a(strD2, cVar, fVar, str3);
        } catch (Exception e2) {
            w.l("SwiggyLynxDirectRequestProcessor", e2);
            b("get_local_cart_parse_failure: Parse failure");
            return a();
        }
    }

    @JavascriptInterface
    public final void hideIMCartLoader() {
        try {
            q qVar = this.f66086f;
            if (qVar != null) {
                ((LynxActivity) qVar).E1(false);
            }
        } catch (Exception e2) {
            w.l("SwiggyLynxDirectRequestProcessor", e2);
        }
    }

    @JavascriptInterface
    @NotNull
    public final String isIMNativeCartAPIInitiated() {
        try {
            q qVar = this.f66086f;
            if (qVar != null) {
                dagger.a aVar = ((LynxActivity) qVar).V;
                if (aVar == null) {
                    Intrinsics.l("imCartImprovementChangesUseCase");
                    throw null;
                }
                in.swiggy.android.swiggylynx.usecase.c cVar = (in.swiggy.android.swiggylynx.usecase.c) aVar.get();
                String strValueOf = String.valueOf(cVar.c() && cVar.f66040j);
                if (strValueOf != null) {
                    return strValueOf;
                }
            }
            return v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        } catch (Exception e2) {
            w.l("SwiggyLynxDirectRequestProcessor", e2);
            return v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        }
    }

    @JavascriptInterface
    @NotNull
    public final String getLocalCart() {
        return getLocalCart(null);
    }
}
