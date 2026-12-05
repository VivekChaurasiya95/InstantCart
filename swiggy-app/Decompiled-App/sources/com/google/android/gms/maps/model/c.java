package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.maps.zzn;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzn f21301a;

    public c(zzn zznVar) {
        c0.i(zznVar);
        this.f21301a = zznVar;
    }

    public final void a() {
        try {
            this.f21301a.zzn();
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        try {
            return this.f21301a.zzy(((c) obj).f21301a);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return false;
        }
    }

    public final int hashCode() {
        try {
            return this.f21301a.zzi();
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return 0;
        }
    }
}
