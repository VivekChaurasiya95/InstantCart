package in.swiggy.android.swiggylynx.plugin.tns;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import com.swiggy.lynx.model.request.f;
import com.swiggy.lynx.plugin.d;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import in.swiggy.koordinates.compass.core.dataModels.j;
import in.swiggy.koordinates.core.e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.flow.q0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public interface b extends com.swiggy.lynx.plugin.a {

    @NotNull
    public static final a Companion = a.f65896a;

    @Override // com.swiggy.lynx.plugin.a
    default void a(com.swiggy.lynx.model.request.c cVar, SwiggyLynxWebView swiggyLynxWebView, com.swiggy.lynx.webinterface.c cVar2) {
        Location location;
        cVar.getClass();
        cVar2.getClass();
        d dVar = cVar.f26937a;
        Companion.getClass();
        if (Intrinsics.e(dVar, a.b)) {
            f fVar = cVar.f26938c;
            String str = cVar.b;
            c cVar3 = (c) this;
            fVar.getClass();
            str.getClass();
            SharedPreferences sharedPreferences = cVar3.b;
            String string = sharedPreferences.getString("API_INTEGRITY", "");
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar3.f65897c;
            String strValueOf = String.valueOf(m.I(bVar.E(), "in.swiggy.deliveryapp"));
            String strW = m.w();
            in.swiggy.koordinates.compass.impl.c cVar4 = (in.swiggy.koordinates.compass.impl.c) cVar3.f65898d;
            q0 q0Var = cVar4.f85010f;
            in.swiggy.koordinates.compass.core.dataModels.a aVar = (in.swiggy.koordinates.compass.core.dataModels.a) cVar4.f85012h.getValue();
            in.swiggy.android.commons.utils.gson.c cVarT = m.t();
            if (aVar != null) {
                e eVar = aVar.f84847a;
                location = new Location(String.valueOf(eVar.f85061a), String.valueOf(eVar.b));
            } else {
                location = new Location("", "");
            }
            String strC = cVarT.c(location);
            String strB = bVar.B();
            String str2 = strB == null ? "" : strB;
            String str3 = string == null ? "" : string;
            String strValueOf2 = String.valueOf(1895);
            String str4 = strW == null ? "" : strW;
            strC.getClass();
            in.swiggy.android.tejas.feature.tns.model.a aVar2 = new in.swiggy.android.tejas.feature.tns.model.a(Double.valueOf(((j) q0Var.getValue()).f84864a.f85061a), Double.valueOf(((j) q0Var.getValue()).f84864a.b));
            boolean zI = in.swiggy.android.feature.logout.a.I();
            Boolean boolValueOf = Boolean.valueOf(sharedPreferences.getBoolean("IS_OTP_AUTO_READ", false));
            String str5 = Build.MANUFACTURER;
            String str6 = Build.MODEL;
            swiggyLynxWebView.b(str, 0, null, new TnsIngestionPayload(str3, strValueOf, strValueOf2, strC, aVar2, str4, zI, boolValueOf, str2), TnsIngestionPayload.INSTANCE.serializer());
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
