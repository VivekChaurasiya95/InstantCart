package in.swiggy.android.swiggylynx.plugin.location;

import android.content.Intent;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.android.gms.maps.model.LatLng;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.List;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final a Companion = a.f65388a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        String str;
        cVar.getClass();
        cVar2.getClass();
        com.swiggy.lynx.plugin.d dVar = cVar.f26937a;
        String str2 = cVar.b;
        com.swiggy.lynx.model.request.f fVar = cVar.f26938c;
        if (!Intrinsics.e(dVar, a.b)) {
            if (Intrinsics.e(dVar, a.f65389c)) {
                y(fVar, str2, swiggyLynxWebView);
                return;
            }
            return;
        }
        g gVar = (g) this;
        fVar.getClass();
        str2.getClass();
        in.swiggy.koordinates.compass.core.b bVar = gVar.f65394d;
        j jVar = (j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue();
        List listP = ((in.swiggy.android.repositories.saveablecontexts.f) gVar.b).p();
        listP.getClass();
        in.swiggy.android.swiggylocation.helpers.a aVarM = in.swiggy.android.utils.toolargetool.d.m(bVar, listP, gVar.f65397g);
        if (aVarM != null && (str = aVarM.f64732a) != null && str.length() != 0) {
            gVar.D(swiggyLynxWebView, str2, aVarM);
            return;
        }
        in.swiggy.koordinates.core.e eVar = jVar.f84864a;
        LatLng latLng = new LatLng(eVar.f85061a, eVar.b);
        u1 u1Var = gVar.f65400j;
        if (u1Var != null) {
            u1Var.e(null);
        }
        gVar.f65400j = n.w(LifecycleOwnerKt.getLifecycleScope(gVar.f65393c), null, null, new LocationPlugin$getReverseGeocodeData$1(gVar, latLng, swiggyLynxWebView, str2, null), 3);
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
        return a0.e(a.b, a.f65389c);
    }

    void y(com.swiggy.lynx.model.request.f fVar, String str, SwiggyLynxWebView swiggyLynxWebView);
}
