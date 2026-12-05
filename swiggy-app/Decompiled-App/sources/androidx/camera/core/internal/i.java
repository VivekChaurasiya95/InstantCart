package androidx.camera.core.internal;

import androidx.camera.core.s0;
import androidx.camera.core.t0;
import kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0 f1674a;
    public final Object b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t0 f1676d;

    public i(s0 s0Var) {
        this.f1674a = s0Var;
    }

    @Override // androidx.camera.core.s0
    public final void a(long j2, t0 t0Var) {
        Unit unit;
        t0Var.getClass();
        synchronized (this.b) {
            this.f1675c = true;
            this.f1676d = t0Var;
        }
        s0 s0Var = this.f1674a;
        if (s0Var != null) {
            s0Var.a(j2, new t0() { // from class: androidx.camera.core.internal.h
                @Override // androidx.camera.core.t0
                public final void d() {
                    i iVar = this.f1673a;
                    synchronized (iVar.b) {
                        try {
                            if (iVar.f1676d == null) {
                                in.swiggy.android.instamart_widgets.di.b.h0("ScreenFlashWrapper", "apply: pendingListener is null!");
                            }
                            iVar.c();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
            unit = Unit.f87273a;
        } else {
            unit = null;
        }
        if (unit == null) {
            in.swiggy.android.instamart_widgets.di.b.u("ScreenFlashWrapper", "apply: screenFlash is null!");
            c();
        }
    }

    public final void b() {
        Unit unit;
        synchronized (this.b) {
            try {
                if (this.f1675c) {
                    s0 s0Var = this.f1674a;
                    if (s0Var != null) {
                        s0Var.clear();
                        unit = Unit.f87273a;
                    } else {
                        unit = null;
                    }
                    if (unit == null) {
                        in.swiggy.android.instamart_widgets.di.b.u("ScreenFlashWrapper", "completePendingScreenFlashClear: screenFlash is null!");
                    }
                } else {
                    in.swiggy.android.instamart_widgets.di.b.h0("ScreenFlashWrapper", "completePendingScreenFlashClear: none pending!");
                }
                this.f1675c = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        synchronized (this.b) {
            try {
                t0 t0Var = this.f1676d;
                if (t0Var != null) {
                    t0Var.d();
                }
                this.f1676d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.camera.core.s0
    public final void clear() {
        b();
    }
}
