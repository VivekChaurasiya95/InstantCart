package androidx.compose.ui.platform;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements Choreographer.FrameCallback, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f8080a;

    public l0(m0 m0Var) {
        this.f8080a = m0Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        this.f8080a.b.removeCallbacks(this);
        m0.U(this.f8080a);
        m0 m0Var = this.f8080a;
        synchronized (m0Var.f8087c) {
            if (m0Var.f8092h) {
                m0Var.f8092h = false;
                ArrayList arrayList = m0Var.f8089e;
                m0Var.f8089e = m0Var.f8090f;
                m0Var.f8090f = arrayList;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((Choreographer.FrameCallback) arrayList.get(i2)).doFrame(j2);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0.U(this.f8080a);
        m0 m0Var = this.f8080a;
        synchronized (m0Var.f8087c) {
            if (m0Var.f8089e.isEmpty()) {
                m0Var.f8086a.removeFrameCallback(this);
                m0Var.f8092h = false;
            }
        }
    }
}
