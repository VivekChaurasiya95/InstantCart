package in.swiggy.android.swiggylynx.plugin.modularsearch;

import android.content.Intent;
import com.swiggy.lynx.model.request.f;
import com.swiggy.lynx.plugin.d;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final a Companion = a.f65419a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        d dVar = cVar.f26937a;
        f fVar = cVar.f26938c;
        String str = cVar.b;
        Companion.getClass();
        if (Intrinsics.e(dVar, a.b)) {
            fVar.getClass();
            str.getClass();
            in.swiggy.android.commons.rxjava.d.f31917a.onNext(new in.swiggy.android.swiggylynx.model.c(((ToggleSearchBarPayload) fVar).f65417a));
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
            return;
        }
        if (Intrinsics.e(dVar, a.f65420c)) {
            fVar.getClass();
            UpdateSearchBarPayload updateSearchBarPayload = (UpdateSearchBarPayload) fVar;
            str.getClass();
            in.swiggy.android.commons.rxjava.d.f31917a.onNext(new in.swiggy.android.swiggylynx.model.d(updateSearchBarPayload.f65418a, updateSearchBarPayload.b));
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar2, aVar2.serializer());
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
        a aVar = Companion;
        aVar.getClass();
        d dVar = a.b;
        aVar.getClass();
        return a0.e(dVar, a.f65420c);
    }

    @Override // com.swiggy.lynx.plugin.a
    default void onActivityResult(int i2, int i3, Intent intent) {
    }
}
