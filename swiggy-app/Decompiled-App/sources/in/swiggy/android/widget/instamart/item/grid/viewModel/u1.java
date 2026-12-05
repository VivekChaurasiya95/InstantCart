package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.commonsui.exoplayerpool.ExoPlayerProvider$Priority;
import in.swiggy.dls.im.componentkit.items.Priority;

/* JADX INFO: loaded from: classes8.dex */
public final class u1 implements in.swiggy.dls.im.componentkit.items.r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w1 f74327a;

    public u1(w1 w1Var) {
        this.f74327a = w1Var;
    }

    @Override // in.swiggy.dls.im.componentkit.items.r0
    public final void m(in.swiggy.dls.im.componentkit.items.q0 q0Var, Priority priority) {
        priority.getClass();
        w1 w1Var = this.f74327a;
        w1Var.Y = q0Var;
        ExoPlayerProvider$Priority exoPlayerProvider$Priority = priority == Priority.Immediate ? ExoPlayerProvider$Priority.Immediate : ExoPlayerProvider$Priority.Default;
        exoPlayerProvider$Priority.getClass();
        w1Var.k3().f(w1Var, exoPlayerProvider$Priority);
    }

    @Override // in.swiggy.dls.im.componentkit.items.r0
    public final void n(in.swiggy.dls.im.componentkit.items.q0 q0Var) {
        w1 w1Var = this.f74327a;
        w1Var.Y = null;
        w1Var.releasePlayer();
    }
}
