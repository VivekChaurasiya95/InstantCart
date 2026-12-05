package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Looper;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends f {
    @NonNull
    public g buildClient(@NonNull Context context, @NonNull Looper looper, @NonNull com.google.android.gms.common.internal.h hVar, @NonNull Object obj, @NonNull com.google.android.gms.common.api.internal.g gVar, @NonNull com.google.android.gms.common.api.internal.p pVar) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    @NonNull
    @Deprecated
    public g buildClient(@NonNull Context context, @NonNull Looper looper, @NonNull com.google.android.gms.common.internal.h hVar, @NonNull Object obj, @NonNull l lVar, @NonNull m mVar) {
        return buildClient(context, looper, hVar, obj, (com.google.android.gms.common.api.internal.g) lVar, (com.google.android.gms.common.api.internal.p) mVar);
    }
}
