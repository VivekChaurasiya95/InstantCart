package in.swiggy.android.track.v4.viewmodels.immersiveads.player;

import in.swiggy.android.commonsui.exoplayerpool.ExoPlayerProvider$Priority;
import in.swiggy.android.commonsui.exoplayerpool.c;
import in.swiggy.android.commonsui.exoplayerpool.d;
import in.swiggy.android.commonsui.exoplayerpool.e;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f67567a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicBoolean f67568c;

    public a(e eVar) {
        d dVar = new d(eVar);
        this.f67567a = eVar;
        this.b = dVar;
        this.f67568c = new AtomicBoolean();
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.c
    public final void a() {
        this.b.a();
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.c
    public final void b() {
        this.b.b();
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.c
    public final void c(in.swiggy.android.commonsui.exoplayerpool.b bVar) {
        bVar.getClass();
        this.b.c(bVar);
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.c
    public final void d() {
        this.b.d();
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.c
    public final void e(in.swiggy.android.commonsui.exoplayerpool.b bVar) {
        bVar.getClass();
        this.b.e(bVar);
    }

    @Override // in.swiggy.android.commonsui.exoplayerpool.c
    public final void f(in.swiggy.android.commonsui.exoplayerpool.b bVar, ExoPlayerProvider$Priority exoPlayerProvider$Priority) {
        bVar.getClass();
        exoPlayerProvider$Priority.getClass();
        if (this.f67568c.get()) {
            return;
        }
        this.b.f(bVar, exoPlayerProvider$Priority);
    }
}
