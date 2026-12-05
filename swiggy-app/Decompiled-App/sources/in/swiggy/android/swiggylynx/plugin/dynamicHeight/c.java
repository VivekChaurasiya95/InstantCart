package in.swiggy.android.swiggylynx.plugin.dynamicHeight;

import android.content.Intent;
import com.swiggy.lynx.model.request.f;
import com.swiggy.lynx.plugin.d;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.List;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements com.swiggy.lynx.plugin.a {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f65307c = new d("GET_WEBVIEW_HALFCARD_HEIGHT", DynamicWidgetHeightRequestPayload.INSTANCE.serializer());
    public final a b;

    public c(a aVar) {
        this.b = aVar;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        if (Intrinsics.e(cVar.f26937a, f65307c)) {
            f fVar = cVar.f26938c;
            DynamicWidgetHeightRequestPayload dynamicWidgetHeightRequestPayload = fVar instanceof DynamicWidgetHeightRequestPayload ? (DynamicWidgetHeightRequestPayload) fVar : null;
            if (dynamicWidgetHeightRequestPayload != null) {
                ((DynamicWidgetFragment) this.b).T1(dynamicWidgetHeightRequestPayload.f65306a);
            }
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void b(Intent intent) {
        intent.getClass();
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void c() {
    }

    @Override // com.swiggy.lynx.plugin.a
    public final boolean d(com.swiggy.lynx.webinterface.c cVar) {
        cVar.getClass();
        return false;
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        return z.c(f65307c);
    }

    @Override // com.swiggy.lynx.plugin.a
    public final void onActivityResult(int i2, int i3, Intent intent) {
    }
}
