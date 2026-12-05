package androidx.activity.compose.internal;

import androidx.activity.i0;

/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.navigationevent.c f142a;
    public final i0 b;

    public c(androidx.navigationevent.c cVar, i0 i0Var) {
        this.f142a = cVar;
        this.b = i0Var;
        if ((cVar == null ? i0Var : cVar) != null) {
            return;
        }
        com.google.gson.internal.c.t("At least one dispatcher (NavigationEventDispatcher or OnBackPressedDispatcher) must be non-null.");
        throw null;
    }
}
