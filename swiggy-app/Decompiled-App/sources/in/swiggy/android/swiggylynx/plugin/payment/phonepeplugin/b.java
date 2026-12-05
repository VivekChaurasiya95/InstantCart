package in.swiggy.android.swiggylynx.plugin.payment.phonepeplugin;

import android.content.Context;
import android.content.Intent;
import com.payu.threedsbase.constants.APIConstants;
import com.phonepe.intent.sdk.api.PhonePe;
import com.phonepe.intent.sdk.api.PhonePeInitException;
import com.phonepe.intent.sdk.api.TransactionRequest;
import com.phonepe.intent.sdk.api.TransactionRequestBuilder;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.swiggylynx.plugin.payment.phonepeplugin.isphonepeavailable.IsPhonePeAvailableResponsePayload;
import in.swiggy.android.swiggylynx.plugin.payment.phonepeplugin.model.PhonePePreRequisites;
import in.swiggy.android.swiggylynx.plugin.payment.phonepeplugin.payusingphonepe.PhonePeMakePaymentRequestPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d {

    @NotNull
    public static final a Companion = a.f65593a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        TransactionRequest transactionRequestBuild;
        m mVar;
        String str;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str2 = cVar.b;
        f fVar = cVar.f26938c;
        Companion.getClass();
        if (Intrinsics.e(dVar, a.b)) {
            fVar.getClass();
            str2.getClass();
            swiggyLynxWebView.b(str2, 0, null, new IsPhonePeAvailableResponsePayload(), IsPhonePeAvailableResponsePayload.INSTANCE.serializer());
            return;
        }
        if (Intrinsics.e(dVar, a.f65594c)) {
            fVar.getClass();
            PhonePeMakePaymentRequestPayload phonePeMakePaymentRequestPayload = (PhonePeMakePaymentRequestPayload) fVar;
            d dVar2 = (d) this;
            str2.getClass();
            dVar2.f65598f = swiggyLynxWebView;
            dVar2.f65600h = str2;
            dVar2.f65599g = phonePeMakePaymentRequestPayload.b;
            PhonePePreRequisites phonePePreRequisites = phonePeMakePaymentRequestPayload.f65608a;
            Intent transactionIntent = null;
            w.e("PhonePePlugin", "data -> " + (phonePePreRequisites != null ? phonePePreRequisites.f65605e : null));
            if (phonePePreRequisites == null) {
                SwiggyLynxWebView swiggyLynxWebView2 = dVar2.f65598f;
                if (swiggyLynxWebView2 != null) {
                    String str3 = dVar2.f65600h;
                    com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView2.a(str3, 1, "empty phonepe requisite data", aVar, aVar.serializer());
                    return;
                }
                return;
            }
            HashMap<String, String> map = new HashMap<>();
            String str4 = phonePePreRequisites.f65605e;
            if (str4 == null) {
                str4 = "";
            }
            map.put("X-CALLBACK-URL", str4);
            map.put("X-CALLBACK-MODE", APIConstants.HTTP_REQUEST_TYPE_POST);
            try {
                transactionRequestBuild = new TransactionRequestBuilder().setData(String.valueOf(phonePePreRequisites.f65602a)).setChecksum(String.valueOf(phonePePreRequisites.b)).setUrl(String.valueOf(phonePePreRequisites.f65603c)).setHeaders(map).build();
            } catch (Exception e2) {
                dVar2.D(e2);
                transactionRequestBuild = null;
            }
            if (transactionRequestBuild != null) {
                try {
                    boolean zE = Intrinsics.e(phonePePreRequisites.f65606f, Boolean.TRUE);
                    in.swiggy.android.swiggylynx.ui.c cVar3 = dVar2.b;
                    if (zE) {
                        Context contextP0 = cVar3.P0();
                        if (contextP0 != null && (str = phonePePreRequisites.f65607g) != null) {
                            transactionIntent = PhonePe.getImplicitIntent(contextP0, transactionRequestBuild, str);
                        }
                    } else {
                        transactionIntent = PhonePe.getTransactionIntent(transactionRequestBuild);
                    }
                    if (!dVar2.f65596d) {
                        if (transactionIntent != null) {
                            cVar3.startActivityForResult(transactionIntent, 977);
                        }
                    } else {
                        if (transactionIntent == null || (mVar = dVar2.f65597e) == null) {
                            return;
                        }
                        mVar.C(transactionIntent, 977);
                    }
                } catch (PhonePeInitException e3) {
                    dVar2.D(e3);
                }
            }
        }
    }
}
