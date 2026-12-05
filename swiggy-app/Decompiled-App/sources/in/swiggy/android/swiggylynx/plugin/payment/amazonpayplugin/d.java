package in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin;

import android.content.SharedPreferences;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.payusingamazon.requestdata.PayUsingAmazonRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.payusingamazon.responsedata.AmazonPayAvailableResponsePayload;
import in.swiggy.android.swiggylynx.plugin.payment.amazonpayplugin.payusingamazon.responsedata.WasPreviouslyLinkedResponsePayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface d extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final c Companion = c.f65446a;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        com.swiggy.lynx.webinterface.a aVar;
        Exception exc;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        Companion.getClass();
        if (!Intrinsics.e(dVar, c.b)) {
            return;
        }
        f fVar = cVar.f26938c;
        fVar.getClass();
        PayUsingAmazonRequestPayload payUsingAmazonRequestPayload = (PayUsingAmazonRequestPayload) fVar;
        String str = cVar.b;
        b bVar = (b) this;
        str.getClass();
        try {
            String str2 = payUsingAmazonRequestPayload.f65447a;
            int iHashCode = str2.hashCode();
            SharedPreferences sharedPreferences = bVar.f65440c;
            try {
                switch (iHashCode) {
                    case -1766303746:
                        if (str2.equals("WAS_PREVIOUSLY_LINKED")) {
                            WasPreviouslyLinkedResponsePayload wasPreviouslyLinkedResponsePayload = new WasPreviouslyLinkedResponsePayload(sharedPreferences.getBoolean("amazonPayLinked", false));
                            aVar = swiggyLynxWebView;
                            try {
                                aVar.b(str, 0, null, wasPreviouslyLinkedResponsePayload, WasPreviouslyLinkedResponsePayload.INSTANCE.serializer());
                            } catch (Exception e2) {
                                e = e2;
                            }
                        }
                        exc = e;
                        String message = exc.getMessage();
                        com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                        aVar.a(str, 1, message, aVar2, aVar2.serializer());
                        break;
                    case -1392350563:
                        if (str2.equals("LINK_WALLET_V2")) {
                            bVar.E(swiggyLynxWebView, str);
                        }
                        break;
                    case -1067083386:
                        if (str2.equals("PROCEED_TO_PAY_V2")) {
                            bVar.F(payUsingAmazonRequestPayload, str, swiggyLynxWebView);
                        }
                        break;
                    case 1146402430:
                        if (str2.equals("GET_APAY_METADATA")) {
                            bVar.D(swiggyLynxWebView, str);
                        }
                        break;
                    case 1372471742:
                        if (str2.equals("IS_AMAZON_SDK_AVAILABLE")) {
                            try {
                                try {
                                    swiggyLynxWebView.b(str, 0, null, new AmazonPayAvailableResponsePayload("true".equals(sharedPreferences.getString("android_amazonpay_enabled_v2", "true"))), AmazonPayAvailableResponsePayload.INSTANCE.serializer());
                                } catch (Exception e3) {
                                    e = e3;
                                    swiggyLynxWebView = swiggyLynxWebView;
                                    exc = e;
                                    aVar = swiggyLynxWebView;
                                    String message2 = exc.getMessage();
                                    com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                                    aVar.a(str, 1, message2, aVar3, aVar3.serializer());
                                    return;
                                }
                            } catch (Exception e4) {
                                e = e4;
                            }
                            break;
                        }
                        break;
                }
            } catch (Exception e5) {
                e = e5;
            }
        } catch (Exception e6) {
            e = e6;
            aVar = swiggyLynxWebView;
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    default void c() {
    }

    @Override // com.swiggy.lynx.plugin.a
    default boolean d(com.swiggy.lynx.webinterface.c cVar) {
        cVar.getClass();
        return false;
    }
}
