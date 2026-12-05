package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class m0 extends q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.google.android.exoplayer2.upstream.p f20649d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(com.google.android.exoplayer2.upstream.p pVar, o oVar, boolean z, int i2) {
        super(oVar, z, i2);
        this.f20649d = pVar;
    }

    @Override // com.google.android.gms.common.api.internal.q
    public final void b(com.google.android.gms.common.api.b bVar, com.google.android.gms.tasks.i iVar) {
        ((s) this.f20649d.f19640c).accept(bVar, iVar);
    }
}
