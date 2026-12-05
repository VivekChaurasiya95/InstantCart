package in.swiggy.android.swiggylynx.plugin.payment.upiplugin;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.m;
import in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.IsUpiAvailableRequestPayload;
import in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.IsUpiAvailableResponsePayload;
import in.swiggy.android.swiggylynx.plugin.payment.upiplugin.upitransaction.UpiTransactionRequestPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final a Companion = a.f65623a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        String str;
        Exception exc;
        PackageManager packageManager;
        com.swiggy.lynx.webinterface.a aVar;
        String str2;
        Exception exc2;
        boolean zD;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str3 = cVar.b;
        f fVar = cVar.f26938c;
        Companion.getClass();
        if (Intrinsics.e(dVar, a.b)) {
            fVar.getClass();
            IsUpiAvailableRequestPayload isUpiAvailableRequestPayload = (IsUpiAvailableRequestPayload) fVar;
            d dVar2 = (d) this;
            str3.getClass();
            Context contextP0 = dVar2.b.P0();
            if (contextP0 == null) {
                swiggyLynxWebView.b(str3, 0, "view context unavailable", new IsUpiAvailableResponsePayload(new ArrayList()), IsUpiAvailableResponsePayload.INSTANCE.serializer());
                return;
            }
            try {
                ArrayList arrayList = isUpiAvailableRequestPayload.f65637a;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    try {
                        String str4 = (String) obj;
                        try {
                            contextP0.getPackageManager().getPackageInfo(str4, 0);
                            zD = dVar2.D(str4);
                        } catch (PackageManager.NameNotFoundException e2) {
                            w.h("UpiPlugin", e2.getMessage());
                            zD = false;
                        }
                        if (zD) {
                            arrayList2.add(obj);
                        }
                    } catch (Exception e3) {
                        exc2 = e3;
                        aVar = swiggyLynxWebView;
                        str2 = str3;
                        w.l("UpiPlugin", exc2);
                        String message = exc2.getMessage();
                        com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                        aVar.a(str2, 1, message, aVar2, aVar2.serializer());
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(arrayList2);
                aVar = swiggyLynxWebView;
                str2 = str3;
                try {
                    aVar.b(str2, 0, null, new IsUpiAvailableResponsePayload(arrayList3), IsUpiAvailableResponsePayload.INSTANCE.serializer());
                } catch (Exception e4) {
                    e = e4;
                    exc2 = e;
                    w.l("UpiPlugin", exc2);
                    String message2 = exc2.getMessage();
                    com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                    aVar.a(str2, 1, message2, aVar3, aVar3.serializer());
                }
            } catch (Exception e5) {
                e = e5;
                aVar = swiggyLynxWebView;
                str2 = str3;
            }
        } else {
            SwiggyLynxWebView swiggyLynxWebView2 = swiggyLynxWebView;
            if (Intrinsics.e(dVar, a.f65624c)) {
                fVar.getClass();
                UpiTransactionRequestPayload upiTransactionRequestPayload = (UpiTransactionRequestPayload) fVar;
                d dVar3 = (d) this;
                str3.getClass();
                try {
                    dVar3.f65636j = str3;
                    UpiTransactionRequestPayload.Params params = upiTransactionRequestPayload.f65640a;
                    dVar3.f65635i = params.f65641a;
                    dVar3.f65634h = swiggyLynxWebView2;
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(params.f65642c));
                    intent.setPackage(params.f65643d);
                    if (dVar3.f65631e) {
                        m mVar = dVar3.f65632f;
                        if (mVar != null) {
                            mVar.C(intent, 877);
                        }
                    } else {
                        dVar3.b.startActivityForResult(intent, 877);
                    }
                    return;
                } catch (Exception e6) {
                    String message3 = e6.getMessage();
                    com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                    swiggyLynxWebView2.a(str3, 1, message3, aVar4, aVar4.serializer());
                    return;
                }
            }
            if (!Intrinsics.e(dVar, a.f65625d)) {
                return;
            }
            fVar.getClass();
            IsUpiAvailableRequestPayload isUpiAvailableRequestPayload2 = (IsUpiAvailableRequestPayload) fVar;
            d dVar4 = (d) this;
            str3.getClass();
            ArrayList arrayList4 = new ArrayList();
            try {
                Context contextP1 = dVar4.b.P0();
                if (contextP1 != null) {
                    try {
                        packageManager = contextP1.getPackageManager();
                    } catch (Exception e7) {
                        exc = e7;
                        swiggyLynxWebView2 = swiggyLynxWebView2;
                        str = str3;
                        String message4 = exc.getMessage();
                        com.swiggy.lynx.model.response.a aVar5 = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView2.a(str, 1, message4, aVar5, aVar5.serializer());
                    }
                } else {
                    packageManager = null;
                }
                List<ResolveInfo> listQueryIntentActivities = packageManager != null ? packageManager.queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("upi://pay")), 0) : null;
                d0 d0Var = dVar4.f65633g;
                try {
                    UpiPlugin$processAllUpiIntentAvailableMethod$1 upiPlugin$processAllUpiIntentAvailableMethod$1 = new UpiPlugin$processAllUpiIntentAvailableMethod$1(listQueryIntentActivities, swiggyLynxWebView2, str3, arrayList4, packageManager, isUpiAvailableRequestPayload2, null);
                    str = str3;
                    try {
                        n.w(d0Var, null, null, upiPlugin$processAllUpiIntentAvailableMethod$1, 3);
                    } catch (Exception e8) {
                        e = e8;
                        exc = e;
                        String message5 = exc.getMessage();
                        com.swiggy.lynx.model.response.a aVar6 = com.swiggy.lynx.model.response.a.INSTANCE;
                        swiggyLynxWebView2.a(str, 1, message5, aVar6, aVar6.serializer());
                    }
                } catch (Exception e9) {
                    e = e9;
                    str = str3;
                }
            } catch (Exception e10) {
                e = e10;
                str = str3;
            }
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    default void b(Intent intent) {
        intent.getClass();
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
