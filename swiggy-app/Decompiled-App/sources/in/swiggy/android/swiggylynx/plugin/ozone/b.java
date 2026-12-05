package in.swiggy.android.swiggylynx.plugin.ozone;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.d {

    @NotNull
    public static final a Companion = a.f65436a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        Companion.getClass();
        if (Intrinsics.e(dVar, a.b)) {
            f fVar = cVar.f26938c;
            String str = cVar.b;
            d dVar2 = (d) this;
            fVar.getClass();
            str.getClass();
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(dVar2.f65438d);
            e eVar = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar3 = kotlinx.coroutines.scheduling.d.f88225a;
            ((in.swiggy.android.feature.ozone.c) dVar2.f65437c).getClass();
            n.w(lifecycleScope, dVar3.plus(new androidx.compose.ui.text.font.n(a0.f87708a, 4)), null, new OzonePlugin$processUpdateAccessToken$1(dVar2, str, swiggyLynxWebView, null), 2);
        }
    }
}
