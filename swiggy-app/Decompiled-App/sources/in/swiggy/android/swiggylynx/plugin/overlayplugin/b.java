package in.swiggy.android.swiggylynx.plugin.overlayplugin;

import android.content.Intent;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.swiggy.lynx.model.request.f;
import defpackage.w;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final a Companion = a.f65425a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str = cVar.b;
        Companion.getClass();
        if (Intrinsics.e(dVar, a.b)) {
            str.getClass();
            OverlayOpenResponsePayload overlayOpenResponsePayload = ((d) this).b;
            String str2 = overlayOpenResponsePayload.f65423a;
            String str3 = overlayOpenResponsePayload.b;
            StringBuilder sbW = w.w("processOverlayOpen called — requestId=", str, " orderId=", str2, " screenName=");
            sbW.append(str3);
            LogInstrumentation.d("OverlayPlugin", sbW.toString());
            swiggyLynxWebView.b(str, 0, null, overlayOpenResponsePayload, OverlayOpenResponsePayload.INSTANCE.serializer());
            return;
        }
        if (Intrinsics.e(dVar, a.f65426c)) {
            f fVar = cVar.f26938c;
            fVar.getClass();
            d dVar2 = (d) this;
            str.getClass();
            OverlayCloseParams overlayCloseParams = ((OverlayCloseRequestPayload) fVar).f65422a;
            LogInstrumentation.d("OverlayPlugin", "processOverlayClose called — requestId=" + str + " requestCode=" + (overlayCloseParams != null ? overlayCloseParams.f65421a : null));
            Integer num = overlayCloseParams != null ? overlayCloseParams.f65421a : null;
            if (num != null && num.intValue() == 991) {
                LogInstrumentation.d("OverlayPlugin", "processOverlayClose: SUCCESS (requestCode=991) — invoking onSuccess (isSet=true)");
                dVar2.f65427c.invoke();
                com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
                return;
            }
            LogInstrumentation.d("OverlayPlugin", "processOverlayClose: non-success requestCode=" + (overlayCloseParams != null ? overlayCloseParams.f65421a : null) + " — invoking onFailure (isSet=true)");
            dVar2.f65428d.invoke("Something went wrong, please try again");
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, "Something went wrong, please try again", aVar2, aVar2.serializer());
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

    @Override // com.swiggy.lynx.plugin.a
    default void onActivityResult(int i2, int i3, Intent intent) {
    }
}
