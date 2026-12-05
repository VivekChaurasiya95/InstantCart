package androidx.core.app;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends r {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f9628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PowerManager.WakeLock f9629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PowerManager.WakeLock f9630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f9632h;

    public l(Context context, ComponentName componentName) {
        super(componentName);
        this.f9628d = context.getApplicationContext();
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, componentName.getClassName() + ":launch");
        this.f9629e = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
        PowerManager.WakeLock wakeLockNewWakeLock2 = powerManager.newWakeLock(1, componentName.getClassName() + ":run");
        this.f9630f = wakeLockNewWakeLock2;
        wakeLockNewWakeLock2.setReferenceCounted(false);
    }

    @Override // androidx.core.app.r
    public final void a(Intent intent) {
        Intent intent2 = new Intent(intent);
        intent2.setComponent(this.f9654a);
        if (this.f9628d.startService(intent2) != null) {
            synchronized (this) {
                try {
                    if (!this.f9631g) {
                        this.f9631g = true;
                        if (!this.f9632h) {
                            this.f9629e.acquire(60000L);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // androidx.core.app.r
    public final void c() {
        synchronized (this) {
            try {
                if (this.f9632h) {
                    if (this.f9631g) {
                        this.f9629e.acquire(60000L);
                    }
                    this.f9632h = false;
                    this.f9630f.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.core.app.r
    public final void d() {
        synchronized (this) {
            try {
                if (!this.f9632h) {
                    this.f9632h = true;
                    this.f9630f.acquire(600000L);
                    this.f9629e.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.core.app.r
    public final void e() {
        synchronized (this) {
            this.f9631g = false;
        }
    }
}
