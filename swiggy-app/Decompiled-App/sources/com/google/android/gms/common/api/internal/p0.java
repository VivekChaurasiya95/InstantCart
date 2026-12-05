package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f20660a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(w wVar, Feature[] featureArr, boolean z, int i2) {
        super(featureArr, z, i2);
        this.f20660a = wVar;
    }

    @Override // com.google.android.gms.common.api.internal.x
    public final void doExecute(com.google.android.gms.common.api.b bVar, com.google.android.gms.tasks.i iVar) {
        this.f20660a.f20672a.accept(bVar, iVar);
    }
}
