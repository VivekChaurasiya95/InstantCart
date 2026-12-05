package com.google.android.gms.cloudmessaging;

import android.os.Bundle;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n implements com.google.android.gms.tasks.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ n f20563a = new n();

    @Override // com.google.android.gms.tasks.h
    public final Task then(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i2 = a.f20526h;
        return (bundle == null || !bundle.containsKey("google.messenger")) ? com.bumptech.glide.d.J(bundle) : com.bumptech.glide.d.J(null);
    }
}
