package coil.request;

import android.os.Looper;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.b1;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f13391a;
    public u b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u1 f13392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f13393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f13394e;

    public w(View view) {
        this.f13391a = view;
    }

    public final synchronized void a() {
        u1 u1Var = this.f13392c;
        if (u1Var != null) {
            u1Var.e(null);
        }
        b1 b1Var = b1.f87717a;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f13392c = kotlinx.coroutines.n.w(b1Var, kotlinx.coroutines.internal.m.f88127a.f87714d, null, new ViewTargetRequestManager$dispose$1(this, null), 2);
        this.b = null;
    }

    public final synchronized u b() {
        u uVar = this.b;
        if (uVar != null && Intrinsics.e(Looper.myLooper(), Looper.getMainLooper()) && this.f13394e) {
            this.f13394e = false;
            return uVar;
        }
        u1 u1Var = this.f13392c;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.f13392c = null;
        u uVar2 = new u(this.f13391a);
        this.b = uVar2;
        return uVar2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        v vVar = this.f13393d;
        if (vVar == null) {
            return;
        }
        this.f13394e = true;
        vVar.f13387a.b(vVar.b);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        v vVar = this.f13393d;
        if (vVar == null) {
            return;
        }
        Lifecycle lifecycle = vVar.f13389d;
        vVar.f13390e.e(null);
        coil.target.a aVar = vVar.f13388c;
        if (aVar instanceof LifecycleObserver) {
            lifecycle.removeObserver(aVar);
        }
        lifecycle.removeObserver(vVar);
    }
}
