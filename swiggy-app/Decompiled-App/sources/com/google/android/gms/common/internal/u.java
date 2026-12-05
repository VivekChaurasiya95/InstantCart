package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
public final class u extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Intent f20795a;
    public final /* synthetic */ Activity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f20796c;

    public u(Activity activity, Intent intent, int i2) {
        this.f20795a = intent;
        this.b = activity;
        this.f20796c = i2;
    }

    @Override // com.google.android.gms.common.internal.w
    public final void a() {
        Intent intent = this.f20795a;
        if (intent != null) {
            this.b.startActivityForResult(intent, this.f20796c);
        }
    }
}
