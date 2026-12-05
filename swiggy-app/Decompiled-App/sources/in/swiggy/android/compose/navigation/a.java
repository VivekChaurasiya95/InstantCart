package in.swiggy.android.compose.navigation;

import android.content.Intent;
import androidx.lifecycle.SavedStateHandle;
import com.google.android.material.internal.l;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f33832a;
    public final b b;

    public a(h hVar, b bVar) {
        hVar.getClass();
        bVar.getClass();
        this.f33832a = hVar;
        this.b = bVar;
    }

    public final void a() {
        com.payu.crashlogger.e.p();
        l lVar = this.f33832a.a().b;
        lVar.getClass();
        com.payu.crashlogger.e.p();
        ((SavedStateHandle) lVar.b).set("compose_navigation_pending_external_request_id", null);
    }

    public final void b() {
        com.payu.crashlogger.e.p();
        l lVar = this.f33832a.a().b;
        b bVar = this.b;
        bVar.getClass();
        com.payu.crashlogger.e.p();
        String str = bVar.f33833a;
        if (str == null) {
            defpackage.e.f("External Activity navigation requires an active navigation invocation");
            return;
        }
        lVar.getClass();
        SavedStateHandle savedStateHandle = (SavedStateHandle) lVar.b;
        com.payu.crashlogger.e.p();
        if (StringsKt.T(str)) {
            com.google.gson.internal.c.t("requestId must not be blank");
            return;
        }
        if (((String) savedStateHandle.get("compose_navigation_pending_external_request_id")) != null) {
            defpackage.e.f("Only one external Activity result request can be pending");
            return;
        }
        savedStateHandle.set("compose_navigation_pending_external_request_id", str);
        try {
            bVar.d(NavigationInvocationOutcome.ExternalActivityForResult);
        } catch (Throwable th) {
            com.payu.crashlogger.e.p();
            savedStateHandle.set("compose_navigation_pending_external_request_id", null);
            throw th;
        }
    }

    public final boolean c(Intent intent, int i2) {
        com.payu.crashlogger.e.p();
        h hVar = this.f33832a;
        l lVar = hVar.a().b;
        String str = (String) ((SavedStateHandle) lVar.b).get("compose_navigation_pending_external_request_id");
        if (str == null) {
            return false;
        }
        com.payu.crashlogger.e.p();
        ((SavedStateHandle) lVar.b).set("compose_navigation_pending_external_request_id", null);
        hVar.a().f33844a.r(new in.swiggy.android.compose.navigation.kit.b(i2, intent, str));
        return true;
    }
}
