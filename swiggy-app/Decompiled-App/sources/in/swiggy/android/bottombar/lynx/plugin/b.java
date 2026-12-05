package in.swiggy.android.bottombar.lynx.plugin;

import android.content.Intent;
import com.swiggy.lynx.model.request.c;
import com.swiggy.lynx.model.request.f;
import com.swiggy.lynx.plugin.d;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public interface b extends com.swiggy.lynx.plugin.a {
    static {
        d dVar = a.f30819a;
    }

    @Override // com.swiggy.lynx.plugin.a
    default void a(c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        if (Intrinsics.e(cVar.f26937a, a.f30819a)) {
            f fVar = cVar.f26938c;
            fVar.getClass();
            String str = cVar.b;
            str.getClass();
            String str2 = ((in.swiggy.android.bottombar.lynx.model.c) fVar).f30818a;
            HomeActivity homeActivity = (HomeActivity) ((in.swiggy.android.swiggylynx.plugin.b) this).b;
            str2.getClass();
            in.swiggy.android.feature.bottombar.f fVar2 = homeActivity.e2;
            if (fVar2 != null) {
                fVar2.l(fVar2.e(), str2);
            }
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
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
    default List e() {
        return a0.e(a.f30819a);
    }

    @Override // com.swiggy.lynx.plugin.a
    default void onActivityResult(int i2, int i3, Intent intent) {
    }
}
