package in.swiggy.android.swiggylynx.plugin.restempathy;

import com.swiggy.lynx.model.request.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends d {

    @NotNull
    public static final a Companion = a.f65692a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        Companion.getClass();
        if (Intrinsics.e(dVar, a.b)) {
            f fVar = cVar.f26938c;
            String str = cVar.b;
            c cVar3 = (c) this;
            fVar.getClass();
            str.getClass();
            w.h("TOFU", String.valueOf(cVar3.b));
            swiggyLynxWebView.b(str, 0, null, cVar3.b, RestEmpathyResponsePayload.INSTANCE.serializer());
        }
    }
}
