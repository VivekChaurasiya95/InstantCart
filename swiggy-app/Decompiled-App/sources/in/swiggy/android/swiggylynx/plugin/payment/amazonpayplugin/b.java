package in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Base64;
import androidx.navigation.u;
import com.amazon.android.apay.commonlibrary.interfaces.external.MerchantConstants;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonAuthorizationResponse;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayError;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayTransactionMetadataRequest;
import com.amazon.android.apay.commonlibrary.interfaces.model.AmazonPayTransactionRequest;
import com.payu.threedsbase.constants.APIConstants;
import com.swiggy.lynx.webinterface.f;
import defpackage.w;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.swiggylynx.plugin.cart.h;
import in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.payusingamazon.requestdata.PayUsingAmazonRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.payusingamazon.requestdata.ProceedToPayV2Data;
import in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.payusingamazon.responsedata.GetApayMetadataResponsePayload;
import in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.payusingamazon.responsedata.LinkWalletV2ResponsePayload;
import in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.payusingamazon.responsedata.ProceedToPayV2ResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.l;
import kotlinx.serialization.json.r;
import kotlinx.serialization.json.s;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements d {

    @NotNull
    public static final a Companion = new a();
    public final in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f65440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SwiggyLynxWebView f65441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f65442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public SwiggyLynxWebView f65443f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f65444g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final r f65445h;

    public b(in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility.c cVar, SharedPreferences sharedPreferences, in.swiggy.android.analytics.newrelic.b bVar) {
        sharedPreferences.getClass();
        this.b = cVar;
        this.f65440c = sharedPreferences;
        this.f65445h = s.a(new h(4));
    }

    public static final void G(SwiggyLynxWebView swiggyLynxWebView, String str, b bVar) {
        f.b(swiggyLynxWebView, str, null, new ProceedToPayV2ResponsePayload(APIConstants.FAILURE), ProceedToPayV2ResponsePayload.INSTANCE.serializer(), 2);
        bVar.f65444g = null;
        bVar.f65443f = null;
    }

    public final void D(SwiggyLynxWebView swiggyLynxWebView, String str) {
        str.getClass();
        in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility.c cVar = this.b;
        Context contextP0 = cVar.b.P0();
        Activity activity = contextP0 instanceof Activity ? (Activity) contextP0 : null;
        String str2 = "";
        if (activity == null) {
            cVar.b(p0.i(new Pair("op", "op_metadata"), new Pair("error_message", "missing activity context")));
        } else {
            AmazonPayTransactionMetadataRequest amazonPayTransactionMetadataRequest = new AmazonPayTransactionMetadataRequest(p0.e(new Pair(MerchantConstants.MERCHANT_ID, "A1ARLXJTNUTBI")));
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String strA = com.amazon.android.amazonpay.api.a.a(amazonPayTransactionMetadataRequest, activity);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                Long l2 = v.f60258c;
                Long lValueOf = l2 != null ? Long.valueOf(jCurrentTimeMillis - l2.longValue()) : null;
                in.swiggy.android.analytics.newrelic.b bVar = cVar.f65461c;
                LinkedHashMap linkedHashMapI = p0.i(new Pair("metadata_call_duration_ms", Long.valueOf(jCurrentTimeMillis2)));
                if (lValueOf != null) {
                    linkedHashMapI.put("time_since_sdk_init_ms", Long.valueOf(lValueOf.longValue()));
                }
                bVar.a("apay_metadata_timing_event", linkedHashMapI);
                str2 = strA;
            } catch (AmazonPayError e2) {
                cVar.b(p0.i(new Pair("op", "op_metadata"), new Pair("error_message", w.n("apayError: type=", e2.getF14680a(), ", msg=", e2.getB()))));
            } catch (Throwable th) {
                cVar.b(p0.i(new Pair("op", "op_metadata"), new Pair("error_message", w.k("throwable: msg=", th.getMessage()))));
            }
        }
        swiggyLynxWebView.b(str, 0, null, new GetApayMetadataResponsePayload(str2), GetApayMetadataResponsePayload.INSTANCE.serializer());
    }

    public final void E(SwiggyLynxWebView swiggyLynxWebView, String str) {
        String strEncodeToString;
        str.getClass();
        this.f65441d = swiggyLynxWebView;
        this.f65442e = str;
        in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility.c cVar = this.b;
        Context contextP0 = cVar.b.P0();
        Activity activity = contextP0 instanceof Activity ? (Activity) contextP0 : null;
        if (activity == null) {
            cVar.b(p0.i(new Pair("op", "op_link"), new Pair("error_message", "missing activity context")));
            return;
        }
        StringBuilder sb = new StringBuilder(64);
        SecureRandom secureRandom = new SecureRandom();
        for (int i2 = 0; i2 < 64; i2++) {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-._~".charAt(secureRandom.nextInt(66)));
        }
        String string = sb.toString();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            Charset charset = StandardCharsets.US_ASCII;
            charset.getClass();
            byte[] bytes = string.getBytes(charset);
            bytes.getClass();
            strEncodeToString = Base64.encodeToString(messageDigest.digest(bytes), 11);
            strEncodeToString.getClass();
        } catch (Exception e2) {
            e2.printStackTrace();
            cVar.b(p0.i(new Pair("op", "op_code_challenge"), new Pair("error_message", w.k("throwable: msg=", e2.getMessage()))));
            strEncodeToString = "";
        }
        cVar.f65462d = string;
        try {
            com.amazon.android.amazonpay.api.a.c(activity, strEncodeToString);
        } catch (AmazonPayError e3) {
            cVar.b(p0.i(new Pair("op", "op_link"), new Pair("error_message", w.n("apayError: type=", e3.getF14680a(), ", msg=", e3.getB()))));
            f.b(swiggyLynxWebView, str, null, new LinkWalletV2ResponsePayload(APIConstants.FAILURE, "", "", "", ""), LinkWalletV2ResponsePayload.INSTANCE.serializer(), 2);
            this.f65442e = null;
            this.f65441d = null;
        } catch (Throwable th) {
            cVar.b(p0.i(new Pair("op", "op_link"), new Pair("error_message", w.k("throwable: msg=", th.getMessage()))));
            f.b(swiggyLynxWebView, str, null, new LinkWalletV2ResponsePayload(APIConstants.FAILURE, "", "", "", ""), LinkWalletV2ResponsePayload.INSTANCE.serializer(), 2);
            this.f65442e = null;
            this.f65441d = null;
        }
    }

    public final void F(PayUsingAmazonRequestPayload payUsingAmazonRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        Object failure;
        payUsingAmazonRequestPayload.getClass();
        str.getClass();
        l lVar = payUsingAmazonRequestPayload.b;
        if (lVar == null) {
            G(swiggyLynxWebView, str, this);
            return;
        }
        try {
            k kVar = Result.b;
            failure = (ProceedToPayV2Data) this.f65445h.a(ProceedToPayV2Data.INSTANCE.serializer(), lVar);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        ProceedToPayV2Data proceedToPayV2Data = (ProceedToPayV2Data) failure;
        String str2 = proceedToPayV2Data != null ? proceedToPayV2Data.b : null;
        if (str2 == null || StringsKt.T(str2)) {
            G(swiggyLynxWebView, str, this);
            return;
        }
        this.f65444g = str;
        this.f65443f = swiggyLynxWebView;
        String str3 = proceedToPayV2Data != null ? proceedToPayV2Data.b : null;
        in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility.c cVar = this.b;
        Context contextP0 = cVar.b.P0();
        Activity activity = contextP0 instanceof Activity ? (Activity) contextP0 : null;
        if (activity == null) {
            cVar.b(p0.i(new Pair("op", "op_charge"), new Pair("error_message", "missing activity context")));
            G(swiggyLynxWebView, str, this);
            return;
        }
        String string = str3 != null ? StringsKt.u0(str3).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() == 0) {
            cVar.b(p0.i(new Pair("op", "op_charge"), new Pair("error_message", "empty or null payUrl")));
            G(swiggyLynxWebView, str, this);
            return;
        }
        try {
            com.amazon.android.amazonpay.api.a.d(new AmazonPayTransactionRequest(string, p0.e(new Pair(MerchantConstants.MERCHANT_ID, "A1ARLXJTNUTBI"))), activity);
        } catch (AmazonPayError e2) {
            cVar.b(p0.i(new Pair("op", "op_charge"), new Pair("error_message", w.n("apayError: type=", e2.getF14680a(), ", msg=", e2.getB()))));
            G(swiggyLynxWebView, str, this);
        } catch (Throwable th2) {
            cVar.b(p0.i(new Pair("op", "op_charge"), new Pair("error_message", w.k("throwable: msg=", th2.getMessage()))));
            G(swiggyLynxWebView, str, this);
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void b(Intent intent) {
        intent.getClass();
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        d.Companion.getClass();
        return a0.e(c.b);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0131  */
    /* JADX WARN: Code duplicated, block: B:48:0x0134  */
    /* JADX WARN: Code duplicated, block: B:50:0x0138  */
    /* JADX WARN: Code duplicated, block: B:51:0x013b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0144  */
    /* JADX WARN: Code duplicated, block: B:61:0x015e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0161  */
    /* JADX WARN: Code duplicated, block: B:64:0x0164  */
    /* JADX WARN: Code duplicated, block: B:66:0x0167  */
    /* JADX WARN: Code duplicated, block: B:67:0x0169  */
    /* JADX WARN: Code duplicated, block: B:69:0x016c  */
    /* JADX WARN: Code duplicated, block: B:70:0x016f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0172  */
    /* JADX WARN: Code duplicated, block: B:73:0x0174  */
    /* JADX WARN: Code duplicated, block: B:75:0x0177  */
    /* JADX WARN: Code duplicated, block: B:76:0x017a  */
    /* JADX WARN: Code duplicated, block: B:78:0x017d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0180  */
    @Override // com.swiggy.lynx.plugin.a
    public final void onActivityResult(int i2, int i3, Intent intent) {
        in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility.b bVar;
        Iterable iterableE0;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        AmazonPayError amazonPayErrorFromIntent;
        String str12 = APIConstants.FAILURE;
        in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility.c cVar = this.b;
        if (i2 != 888) {
            if (i2 != 999) {
                return;
            }
            String str13 = this.f65444g;
            SwiggyLynxWebView swiggyLynxWebView = this.f65443f;
            if (str13 == null || swiggyLynxWebView == null) {
                return;
            }
            if (i3 == 0) {
                if (intent == null) {
                    amazonPayErrorFromIntent = null;
                } else {
                    try {
                        k kVar = Result.b;
                        amazonPayErrorFromIntent = new AmazonPayError("", "").fromIntent(intent);
                    } catch (Throwable th) {
                        k kVar2 = Result.b;
                        new Result.Failure(th);
                        amazonPayErrorFromIntent = null;
                    }
                }
                if (amazonPayErrorFromIntent != null) {
                    cVar.a(p0.i(new Pair("event_source", "event_source_sdk"), new Pair("op", "op_charge"), new Pair("error_message", w.n("apayError: type=", amazonPayErrorFromIntent.getF14680a(), ", msg=", amazonPayErrorFromIntent.getB()))));
                }
            }
            this.f65444g = null;
            this.f65443f = null;
            if (i3 == -1) {
                str12 = "SUCCESS";
            }
            swiggyLynxWebView.b(str13, 0, null, new ProceedToPayV2ResponsePayload(str12), ProceedToPayV2ResponsePayload.INSTANCE.serializer());
            return;
        }
        String str14 = this.f65442e;
        SwiggyLynxWebView swiggyLynxWebView2 = this.f65441d;
        if (str14 == null || swiggyLynxWebView2 == null) {
            return;
        }
        if (intent != null) {
            if (i3 != -1) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    Set<String> setKeySet = extras.keySet();
                    if (setKeySet == null || (iterableE0 = CollectionsKt.E0(setKeySet)) == null) {
                        iterableE0 = EmptyList.f87280a;
                    }
                    String strB0 = CollectionsKt.b0(iterableE0, ",", null, null, new u(2, extras), 30);
                    cVar.b(p0.i(new Pair("op", "op_link"), new Pair("error_message", "linkResultError: bundle=".concat(strB0))));
                    in.swiggy.android.commons.utils.w.h("APB", strB0);
                }
            } else {
                AmazonAuthorizationResponse amazonAuthorizationResponseFromIntent = AmazonAuthorizationResponse.INSTANCE.fromIntent(intent);
                String f14675a = amazonAuthorizationResponseFromIntent.getF14675a();
                if (f14675a == null) {
                    f14675a = "";
                }
                String upperCase = f14675a.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                bVar = new in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.utility.b(upperCase, amazonAuthorizationResponseFromIntent.getB(), amazonAuthorizationResponseFromIntent.getF14676c(), amazonAuthorizationResponseFromIntent.getF14677d());
            }
            str = cVar.f65462d;
            cVar.f65462d = null;
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            if (bVar != null) {
                str3 = bVar.f65458a;
            } else {
                str3 = null;
            }
            if (Intrinsics.e(str3, "GRANTED")) {
                SharedPreferences.Editor editorEdit = this.f65440c.edit();
                editorEdit.putBoolean("amazonPayLinked", false);
                editorEdit.apply();
            }
            if (bVar != null || (str11 = bVar.f65458a) == null) {
                str4 = APIConstants.FAILURE;
            } else {
                str4 = str11;
            }
            if (bVar != null) {
                str5 = bVar.b;
            } else {
                str5 = null;
            }
            if (str5 == null) {
                str6 = "";
            } else {
                str6 = str5;
            }
            if (bVar != null) {
                str7 = bVar.f65459c;
            } else {
                str7 = null;
            }
            if (str7 == null) {
                str8 = "";
            } else {
                str8 = str7;
            }
            if (bVar != null) {
                str9 = bVar.f65460d;
            } else {
                str9 = null;
            }
            if (str9 == null) {
                str10 = "";
            } else {
                str10 = str9;
            }
            swiggyLynxWebView2.b(str14, 0, null, new LinkWalletV2ResponsePayload(str4, str6, str8, str10, str2), LinkWalletV2ResponsePayload.INSTANCE.serializer());
            this.f65442e = null;
            this.f65441d = null;
        }
        cVar.b(p0.i(new Pair("op", "op_link"), new Pair("error_message", "intent data is null in ActivityResult")));
        bVar = null;
        str = cVar.f65462d;
        cVar.f65462d = null;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        if (bVar != null) {
            str3 = bVar.f65458a;
        } else {
            str3 = null;
        }
        if (Intrinsics.e(str3, "GRANTED")) {
            SharedPreferences.Editor editorEdit2 = this.f65440c.edit();
            editorEdit2.putBoolean("amazonPayLinked", false);
            editorEdit2.apply();
        }
        if (bVar != null) {
            str4 = APIConstants.FAILURE;
        } else {
            str4 = APIConstants.FAILURE;
        }
        if (bVar != null) {
            str5 = bVar.b;
        } else {
            str5 = null;
        }
        if (str5 == null) {
            str6 = "";
        } else {
            str6 = str5;
        }
        if (bVar != null) {
            str7 = bVar.f65459c;
        } else {
            str7 = null;
        }
        if (str7 == null) {
            str8 = "";
        } else {
            str8 = str7;
        }
        if (bVar != null) {
            str9 = bVar.f65460d;
        } else {
            str9 = null;
        }
        if (str9 == null) {
            str10 = "";
        } else {
            str10 = str9;
        }
        swiggyLynxWebView2.b(str14, 0, null, new LinkWalletV2ResponsePayload(str4, str6, str8, str10, str2), LinkWalletV2ResponsePayload.INSTANCE.serializer());
        this.f65442e = null;
        this.f65441d = null;
    }
}
