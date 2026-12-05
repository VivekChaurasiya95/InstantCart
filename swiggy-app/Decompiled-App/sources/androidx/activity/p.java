package androidx.activity;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class p implements n, ViewTreeObserver.OnDrawListener, Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f182a = SystemClock.uptimeMillis() + 10000;
    public Runnable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ComponentActivity f184d;

    public p(ComponentActivity componentActivity) {
        this.f184d = componentActivity;
    }

    public final void a(View view) {
        view.getClass();
        if (this.f183c) {
            return;
        }
        this.f183c = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        this.b = runnable;
        View decorView = this.f184d.getWindow().getDecorView();
        decorView.getClass();
        if (!this.f183c) {
            decorView.postOnAnimation(new o(this, 0));
        } else if (Intrinsics.e(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        Runnable runnable = this.b;
        ComponentActivity componentActivity = this.f184d;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f182a) {
                this.f183c = false;
                componentActivity.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.b = null;
        if (componentActivity.getFullyDrawnReporter().b()) {
            this.f183c = false;
            componentActivity.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f184d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
