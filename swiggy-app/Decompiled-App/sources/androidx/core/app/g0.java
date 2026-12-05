package androidx.core.app;

import android.app.Notification;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 extends s0 {
    @Override // androidx.core.app.s0
    public final void b(androidx.camera.camera2.internal.concurrent.a aVar) {
        ((Notification.Builder) aVar.f1042d).setStyle(f0.a());
    }

    @Override // androidx.core.app.s0
    public final String d() {
        return "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle";
    }
}
