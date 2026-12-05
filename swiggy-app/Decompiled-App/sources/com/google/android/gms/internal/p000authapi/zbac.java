package com.google.android.gms.internal.p000authapi;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.internal.p;
import com.google.android.gms.common.internal.h;
import defpackage.e;

/* JADX INFO: loaded from: classes4.dex */
final class zbac extends a {
    @Override // com.google.android.gms.common.api.a
    public final /* synthetic */ g buildClient(Context context, Looper looper, h hVar, Object obj, com.google.android.gms.common.api.internal.g gVar, p pVar) {
        if (obj == null) {
            return new zbg(context, looper, null, hVar, gVar, pVar);
        }
        e.c();
        return null;
    }
}
