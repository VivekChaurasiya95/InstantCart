package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import in.swiggy.android.commonsui.exoplayerpool.ExoPlayerProvider$Priority;
import in.swiggy.dls.im.componentkit.items.Priority;
import in.swiggy.dls.im.componentkit.items.d1;
import in.swiggy.dls.im.componentkit.items.q0;
import in.swiggy.dls.im.componentkit.items.r0;

/* JADX INFO: loaded from: classes8.dex */
public final class x implements d1, r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f72566a;

    @Override // in.swiggy.dls.im.componentkit.items.d1
    public void k() {
        this.f72566a.f72570e.invoke();
    }

    @Override // in.swiggy.dls.im.componentkit.items.r0
    public void m(q0 q0Var, Priority priority) {
        priority.getClass();
        y yVar = this.f72566a;
        yVar.f72572g = q0Var;
        yVar.f72568c.f(yVar, priority == Priority.Immediate ? ExoPlayerProvider$Priority.Immediate : ExoPlayerProvider$Priority.Default);
    }

    @Override // in.swiggy.dls.im.componentkit.items.r0
    public void n(q0 q0Var) {
        y yVar = this.f72566a;
        yVar.f72572g = null;
        yVar.releasePlayer();
    }

    @Override // in.swiggy.dls.im.componentkit.items.d1
    public void o() {
        this.f72566a.f72571f.invoke();
    }
}
