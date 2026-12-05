package in.swiggy.android.imPdp.viewmodels;

/* JADX INFO: loaded from: classes6.dex */
public final class f0 implements in.swiggy.dls.im.componentkit.items.z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f52861a;
    public in.swiggy.dls.im.componentkit.items.z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f52862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f52863d;

    public final void a() {
        if (this.f52861a && this.f52862c && !this.f52863d) {
            in.swiggy.dls.im.componentkit.items.z zVar = this.b;
            if (zVar != null) {
                zVar.d();
                return;
            }
            return;
        }
        in.swiggy.dls.im.componentkit.items.z zVar2 = this.b;
        if (zVar2 != null) {
            zVar2.f();
        }
    }

    @Override // in.swiggy.dls.im.componentkit.items.z
    public final void d() {
        this.f52862c = true;
        a();
    }

    @Override // in.swiggy.dls.im.componentkit.items.z
    public final void f() {
        this.f52862c = false;
        in.swiggy.dls.im.componentkit.items.z zVar = this.b;
        if (zVar != null) {
            zVar.f();
        }
    }
}
