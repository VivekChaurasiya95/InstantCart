package androidx.camera.core.impl;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f1422a;
    public final Handler b;

    public b(Executor executor, Handler handler) {
        if (executor == null) {
            com.google.gson.internal.c.s("Null cameraExecutor");
            throw null;
        }
        this.f1422a = executor;
        if (handler != null) {
            this.b = handler;
        } else {
            com.google.gson.internal.c.s("Null schedulerHandler");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f1422a.equals(bVar.f1422a) && this.b.equals(bVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.f1422a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.f1422a + ", schedulerHandler=" + this.b + "}";
    }
}
