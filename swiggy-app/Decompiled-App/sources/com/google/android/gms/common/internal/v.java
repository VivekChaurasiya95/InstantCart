package com.google.android.gms.common.internal;

import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f20797a;
    public final /* synthetic */ com.google.android.gms.common.api.internal.l b;

    public v(Intent intent, com.google.android.gms.common.api.internal.l lVar) {
        this.f20797a = intent;
        this.b = lVar;
    }

    @Override // com.google.android.gms.common.internal.w
    public final void a() {
        Intent intent = this.f20797a;
        if (intent != null) {
            this.b.startActivityForResult(intent, 2);
        }
    }
}
