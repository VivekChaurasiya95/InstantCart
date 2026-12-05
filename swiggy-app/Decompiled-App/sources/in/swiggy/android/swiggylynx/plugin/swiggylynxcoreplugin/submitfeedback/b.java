package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.submitfeedback;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d {

    @NotNull
    public static final a Companion = a.f65868a;

    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a A[Catch: Exception -> 0x006f, TRY_ENTER, TryCatch #0 {Exception -> 0x006f, blocks: (B:5:0x0023, B:24:0x005f, B:23:0x005a), top: B:34:0x0023 }] */
    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        com.swiggy.lynx.webinterface.a aVar;
        Exception exc;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        Companion.getClass();
        if (Intrinsics.e(dVar, a.b)) {
            f fVar = cVar.f26938c;
            fVar.getClass();
            SubmitFeedbackPayload submitFeedbackPayload = (SubmitFeedbackPayload) fVar;
            String str = cVar.b;
            d dVar2 = (d) this;
            str.getClass();
            try {
                String str2 = submitFeedbackPayload.f65867a;
                String str3 = submitFeedbackPayload.b;
                Function1 function1 = dVar2.b;
                if (str2 == null) {
                    if (str2 == null) {
                        function1.invoke("");
                    } else {
                        function1.invoke("");
                    }
                    com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
                    aVar = swiggyLynxWebView;
                    aVar.b(str, 0, null, aVar2, aVar2.serializer());
                    return;
                }
                try {
                    if (StringsKt.K(str2, "explore", false)) {
                        if (str3 == null || str3.length() == 0) {
                            function1.invoke("swiggy://explore?show_submit_feedback=true");
                        } else {
                            function1.invoke(str3);
                        }
                    } else if (str2 == null && StringsKt.K(str2, "food-page", false)) {
                        function1.invoke(str2);
                    } else {
                        function1.invoke("");
                    }
                    com.swiggy.lynx.model.response.a aVar3 = com.swiggy.lynx.model.response.a.INSTANCE;
                    aVar = swiggyLynxWebView;
                    try {
                        aVar.b(str, 0, null, aVar3, aVar3.serializer());
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        exc = e;
                        w.l("SubmitFeedbackPlugin", exc);
                        String message = exc.getMessage();
                        com.swiggy.lynx.model.response.a aVar4 = com.swiggy.lynx.model.response.a.INSTANCE;
                        aVar.a(str, 1, message, aVar4, aVar4.serializer());
                    }
                } catch (Exception e3) {
                    exc = e3;
                    aVar = swiggyLynxWebView;
                }
            } catch (Exception e4) {
                e = e4;
                aVar = swiggyLynxWebView;
            }
            w.l("SubmitFeedbackPlugin", exc);
            String message2 = exc.getMessage();
            com.swiggy.lynx.model.response.a aVar5 = com.swiggy.lynx.model.response.a.INSTANCE;
            aVar.a(str, 1, message2, aVar5, aVar5.serializer());
        }
    }
}
