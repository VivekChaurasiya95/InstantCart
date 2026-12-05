package com.google.android.gms.internal.auth;

import android.accounts.Account;
import com.google.android.gms.auth.account.a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.f0;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.api.q;

/* JADX INFO: loaded from: classes4.dex */
public final class zzal {
    private static final Status zza = new Status(13, null, null, null);

    public final q addWorkAccount(n nVar, String str) {
        return ((f0) nVar).b.doWrite(new zzae(this, a.f20347a, nVar, str));
    }

    public final q removeWorkAccount(n nVar, Account account) {
        return ((f0) nVar).b.doWrite(new zzag(this, a.f20347a, nVar, account));
    }

    public final void setWorkAuthenticatorEnabled(n nVar, boolean z) {
        setWorkAuthenticatorEnabledWithResult(nVar, z);
    }

    public final q setWorkAuthenticatorEnabledWithResult(n nVar, boolean z) {
        return ((f0) nVar).b.doWrite(new zzac(this, a.f20347a, nVar, z));
    }
}
