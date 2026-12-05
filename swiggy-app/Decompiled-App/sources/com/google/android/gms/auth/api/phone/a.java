package com.google.android.gms.auth.api.phone;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.auth.account.f;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.api.h;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.j;
import com.google.android.gms.common.api.k;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends k {
    private static final h zza;
    private static final com.google.android.gms.common.api.a zzb;
    private static final i zzc;

    static {
        h hVar = new h();
        zza = hVar;
        f fVar = new f(1);
        zzb = fVar;
        zzc = new i("SmsRetriever.API", fVar, hVar);
    }

    public a(Activity activity) {
        super(activity, activity, zzc, e.d1, j.f20687c);
    }

    public a(Context context) {
        super(context, null, zzc, e.d1, j.f20687c);
    }
}
