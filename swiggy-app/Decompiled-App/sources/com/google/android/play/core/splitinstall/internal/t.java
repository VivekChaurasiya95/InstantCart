package com.google.android.play.core.splitinstall.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends s {
    public final /* synthetic */ com.google.android.gms.tasks.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.play.core.splitinstall.d f22816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f22817d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(c cVar, com.google.android.gms.tasks.i iVar, com.google.android.gms.tasks.i iVar2, com.google.android.play.core.splitinstall.d dVar) {
        super(iVar);
        this.f22817d = cVar;
        this.b = iVar2;
        this.f22816c = dVar;
    }

    @Override // com.google.android.play.core.splitinstall.internal.s
    public final void a() {
        synchronized (this.f22817d.f22790f) {
            try {
                c cVar = this.f22817d;
                com.google.android.gms.tasks.i iVar = this.b;
                cVar.f22789e.add(iVar);
                iVar.f21802a.addOnCompleteListener(new in.swiggy.android.widget.horizontal.menu.item.compose.factory.a(cVar, iVar, false, 10));
                if (this.f22817d.f22795k.getAndIncrement() > 0) {
                    this.f22817d.b.d("Already connected to the service.", new Object[0]);
                }
                c.b(this.f22817d, this.f22816c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
