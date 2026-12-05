package com.google.android.play.core.integrity;

import com.google.android.play.integrity.internal.af;

/* JADX INFO: loaded from: classes4.dex */
public abstract class s extends com.google.android.play.integrity.internal.u {
    public final /* synthetic */ t b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, com.google.android.gms.tasks.i iVar) {
        super(iVar);
        this.b = tVar;
    }

    @Override // com.google.android.play.integrity.internal.u
    public final void a(Exception exc) {
        if (!(exc instanceof af)) {
            super.a(exc);
        } else if (t.d(this.b)) {
            super.a(new StandardIntegrityException(-2, exc));
        } else {
            super.a(new StandardIntegrityException(-9, exc));
        }
    }
}
