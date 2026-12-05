package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import androidx.camera.camera2.internal.d2;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class a implements s1, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f3932h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f3933a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3934c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f3938g;
    public final PriorityQueue b = new PriorityQueue(11, new d2(2));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Choreographer f3935d = Choreographer.getInstance();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.appcompat.app.w0 f3936e = new androidx.appcompat.app.w0();

    /* JADX WARN: Code duplicated, block: B:10:0x0040  */
    public a(View view) {
        float refreshRate;
        this.f3933a = view;
        if (f3932h == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            f3932h = (long) (1.0E9f / refreshRate);
        }
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            this.f3937f = true;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.s1
    public final void a(q1 q1Var) {
        this.b.add(new v1(1, q1Var));
        if (this.f3934c) {
            return;
        }
        this.f3934c = true;
        this.f3933a.post(this);
    }

    public final boolean b() {
        androidx.appcompat.app.w0 w0Var = this.f3936e;
        long jA = w0Var.a();
        androidx.camera.camera2.internal.compat.a.v(jA, "compose:lazy:prefetch:available_time_nanos");
        boolean z = true;
        if (jA > 0) {
            PriorityQueue priorityQueue = this.b;
            Object objPeek = priorityQueue.peek();
            objPeek.getClass();
            if (!((v1) objPeek).b.c(w0Var)) {
                priorityQueue.poll();
                z = false;
            }
            w0Var.f331a = false;
        }
        return z;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        if (this.f3937f) {
            this.f3938g = j2;
            this.f3933a.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f3937f = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f3937f = false;
        this.f3933a.removeCallbacks(this);
        this.f3935d.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        PriorityQueue priorityQueue = this.b;
        if (!priorityQueue.isEmpty() && this.f3934c && this.f3937f) {
            View view = this.f3933a;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                boolean z = System.nanoTime() > (2 * f3932h) + nanos;
                androidx.appcompat.app.w0 w0Var = this.f3936e;
                w0Var.f331a = z;
                w0Var.b = Math.max(this.f3938g, nanos) + f3932h;
                boolean zB = false;
                while (!priorityQueue.isEmpty() && !zB) {
                    if (w0Var.f331a) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            zB = b();
                            Trace.endSection();
                        } catch (Throwable th) {
                            Trace.endSection();
                            throw th;
                        }
                    } else {
                        zB = b();
                    }
                }
                if (zB) {
                    this.f3935d.postFrameCallback(this);
                } else {
                    this.f3934c = false;
                }
                androidx.camera.camera2.internal.compat.a.v(0L, "compose:lazy:prefetch:available_time_nanos");
                return;
            }
        }
        this.f3934c = false;
    }
}
