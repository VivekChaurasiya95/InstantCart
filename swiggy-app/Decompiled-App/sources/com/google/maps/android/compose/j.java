package com.google.maps.android.compose;

import kotlin.Result;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements com.google.android.gms.maps.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.coroutines.j f23409a;

    public j(kotlin.coroutines.j jVar) {
        this.f23409a = jVar;
    }

    @Override // com.google.android.gms.maps.i
    public final void a(com.google.android.gms.maps.g gVar) {
        kotlin.k kVar = Result.b;
        this.f23409a.resumeWith(gVar);
    }
}
