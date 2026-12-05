package in.swiggy.android.swiggylynx.plugin.fileupload;

import android.content.Intent;
import com.swiggy.lynx.model.request.f;
import in.swiggy.android.swiggylynx.plugin.fileupload.payload.FileUploadPayload;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.List;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface d extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final c Companion = c.f65326a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        Companion.getClass();
        if (Intrinsics.e(dVar, c.b)) {
            f fVar = cVar.f26938c;
            fVar.getClass();
            FileUploadPayload fileUploadPayload = (FileUploadPayload) fVar;
            String str = cVar.b;
            b bVar = (b) this;
            str.getClass();
            String str2 = (String) fileUploadPayload.f65328a.get("order_id");
            if (str2 == null || str2.length() == 0) {
                com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
                swiggyLynxWebView.a(str, 1, null, aVar, aVar.serializer());
                return;
            }
            u1 u1Var = bVar.f65325e;
            if (u1Var != null) {
                u1Var.e(null);
            }
            bVar.f65325e = n.w(bVar.f65323c, null, null, new FileUploadPlugin$submitUploadedFiles$1(bVar, str, swiggyLynxWebView, fileUploadPayload, str2, null), 3);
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
        Companion.getClass();
        return z.c(c.b);
    }

    @Override // com.swiggy.lynx.plugin.a
    default void onActivityResult(int i2, int i3, Intent intent) {
    }
}
