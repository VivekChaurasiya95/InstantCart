package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.maps.zzao;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzao f21306a;

    public f(zzao zzaoVar) {
        c0.i(zzaoVar);
        this.f21306a = zzaoVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        try {
            return this.f21306a.zzB(((f) obj).f21306a);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return false;
        }
    }

    public final int hashCode() {
        try {
            return this.f21306a.zzi();
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return 0;
        }
    }
}
