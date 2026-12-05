package androidx.core.app;

import android.content.ComponentName;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComponentName f9654a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9655c;

    public r(ComponentName componentName) {
        this.f9654a = componentName;
    }

    public abstract void a(Intent intent);

    public final void b(int i2) {
        if (!this.b) {
            this.b = true;
            this.f9655c = i2;
        } else {
            if (this.f9655c == i2) {
                return;
            }
            StringBuilder sbR = defpackage.w.r(i2, "Given job ID ", " is different than previous ");
            sbR.append(this.f9655c);
            throw new IllegalArgumentException(sbR.toString());
        }
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }
}
