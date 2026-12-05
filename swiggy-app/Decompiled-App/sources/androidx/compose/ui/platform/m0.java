package androidx.compose.ui.platform;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends kotlinx.coroutines.z {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Lazy f8084k = LazyKt.lazy(AndroidUiDispatcher$Companion$Main$2.b);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final k0 f8085l = new k0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Choreographer f8086a;
    public final Handler b;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8091g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8092h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final o0 f8094j;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f8087c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.collections.r f8088d = new kotlin.collections.r();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f8089e = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f8090f = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l0 f8093i = new l0(this);

    public m0(Choreographer choreographer, Handler handler) {
        this.f8086a = choreographer;
        this.b = handler;
        this.f8094j = new o0(choreographer, this);
    }

    public static final void U(m0 m0Var) {
        Runnable runnable;
        boolean z;
        do {
            synchronized (m0Var.f8087c) {
                kotlin.collections.r rVar = m0Var.f8088d;
                runnable = (Runnable) (rVar.isEmpty() ? null : rVar.removeFirst());
            }
            while (runnable != null) {
                runnable.run();
                synchronized (m0Var.f8087c) {
                    kotlin.collections.r rVar2 = m0Var.f8088d;
                    runnable = (Runnable) (rVar2.isEmpty() ? null : rVar2.removeFirst());
                }
            }
            synchronized (m0Var.f8087c) {
                if (m0Var.f8088d.isEmpty()) {
                    z = false;
                    m0Var.f8091g = false;
                } else {
                    z = true;
                }
            }
        } while (z);
    }

    @Override // kotlinx.coroutines.z
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        synchronized (this.f8087c) {
            this.f8088d.addLast(runnable);
            if (!this.f8091g) {
                this.f8091g = true;
                this.b.post(this.f8093i);
                if (!this.f8092h) {
                    this.f8092h = true;
                    this.f8086a.postFrameCallback(this.f8093i);
                }
            }
        }
    }
}
