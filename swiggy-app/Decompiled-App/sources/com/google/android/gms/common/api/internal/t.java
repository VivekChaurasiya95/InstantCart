package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f20667a;

    public t(e eVar) {
        this.f20667a = eVar;
    }

    @Override // com.google.android.gms.common.api.internal.j
    public final void onResult(Status status) {
        this.f20667a.setResult(status);
    }
}
