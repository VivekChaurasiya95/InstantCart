package com.google.android.play.integrity.internal;

/* JADX INFO: loaded from: classes.dex */
public final class v extends u {
    public final /* synthetic */ com.google.android.gms.tasks.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u f22895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f22896d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(e eVar, com.google.android.gms.tasks.i iVar, com.google.android.gms.tasks.i iVar2, u uVar) {
        super(iVar);
        this.b = iVar2;
        this.f22895c = uVar;
        this.f22896d = eVar;
    }

    @Override // com.google.android.play.integrity.internal.u
    public final void b() {
        synchronized (this.f22896d.f22876f) {
            try {
                e eVar = this.f22896d;
                com.google.android.gms.tasks.i iVar = this.b;
                eVar.f22875e.add(iVar);
                com.google.android.gms.tasks.q qVar = iVar.f21802a;
                androidx.work.impl.model.m mVar = new androidx.work.impl.model.m();
                mVar.f12634a = eVar;
                mVar.b = iVar;
                qVar.addOnCompleteListener(mVar);
                if (this.f22896d.f22882l.getAndIncrement() > 0) {
                    this.f22896d.b.b("Already connected to the service.", new Object[0]);
                }
                e.b(this.f22896d, this.f22895c);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
