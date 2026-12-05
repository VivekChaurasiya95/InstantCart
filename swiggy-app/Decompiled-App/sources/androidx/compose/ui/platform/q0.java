package androidx.compose.ui.platform;

import android.os.Build;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class q0 implements r2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f8121a;

    public q0(ViewConfiguration viewConfiguration) {
        this.f8121a = viewConfiguration;
    }

    @Override // androidx.compose.ui.platform.r2
    public final long a() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // androidx.compose.ui.platform.r2
    public final long b() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // androidx.compose.ui.platform.r2
    public final float c() {
        if (Build.VERSION.SDK_INT >= 34) {
            return r0.b(this.f8121a);
        }
        return 2.0f;
    }

    @Override // androidx.compose.ui.platform.r2
    public final float e() {
        return this.f8121a.getScaledMaximumFlingVelocity();
    }

    @Override // androidx.compose.ui.platform.r2
    public final float f() {
        return this.f8121a.getScaledTouchSlop();
    }

    @Override // androidx.compose.ui.platform.r2
    public final float g() {
        if (Build.VERSION.SDK_INT >= 34) {
            return r0.a(this.f8121a);
        }
        return 16.0f;
    }
}
