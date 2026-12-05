package in.swiggy.android.swiggylynx.state;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.swiggylynx.model.PaymentType;
import in.swiggy.android.swiggylynx.model.WebViewLastState;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a Companion = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SharedPreferences f65912a;
    public in.swiggy.android.swiggylynx.utils.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f65913c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.imOverlay.ui.b f65914d;

    public b(SharedPreferences sharedPreferences) {
        sharedPreferences.getClass();
        this.f65912a = sharedPreferences;
        this.f65913c = LazyKt.lazy(new in.swiggy.android.swiggylynx.plugin.payment.upiplugin.isupiavailable.a(21));
    }

    public static void e(b bVar) {
        bVar.f65914d = new in.swiggy.android.imOverlay.ui.b(bVar, 24);
        Handler handler = (Handler) bVar.f65913c.getF87262a();
        in.swiggy.android.imOverlay.ui.b bVar2 = bVar.f65914d;
        if (bVar2 != null) {
            handler.postDelayed(bVar2, 100L);
        } else {
            Intrinsics.l("resetRunnable");
            throw null;
        }
    }

    public final PaymentType a() {
        try {
            String strB = b();
            kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
            aVar.getClass();
            return ((WebViewLastState) aVar.b(strB, WebViewLastState.INSTANCE.serializer())).a();
        } catch (Exception e2) {
            w.l("LynxStateManagerImpl", e2);
            return null;
        }
    }

    public final String b() {
        String string = this.f65912a.getString("webview_last_state", "");
        return string == null ? "" : string;
    }

    public final boolean c(Bundle bundle) {
        String string = bundle != null ? bundle.getString("has_activity_recreated", "") : null;
        return (string != null ? string : "").equals("true");
    }

    public final void d(Bundle bundle) {
        if (bundle != null) {
            bundle.putString("has_activity_recreated", "true");
        }
    }

    public final void f(Bundle bundle) {
        if (c(bundle)) {
            return;
        }
        e(this);
    }

    public final void g(Bundle bundle, String str) {
        bundle.getClass();
        bundle.putString("last_visited_url", str);
    }

    public final void h(in.swiggy.android.swiggylynx.utils.a aVar) {
        this.b = aVar;
    }

    public final boolean i(Bundle bundle) {
        String string = this.f65912a.getString("android_enable_webview_refresh_handling", "true");
        if (string == null) {
            string = "";
        }
        return string.equals("true") && com.google.android.play.core.appupdate.b.v0(b()) && c(bundle);
    }
}
