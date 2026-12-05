package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.maps.zzar;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzar f21307a;

    public g(zzar zzarVar) {
        c0.i(zzarVar);
        this.f21307a = zzarVar;
    }

    public final List a() {
        try {
            return this.f21307a.zzn();
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public final void b() {
        try {
            this.f21307a.zzp();
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void c(List list) {
        try {
            this.f21307a.zzv(list);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void d(List list) {
        c0.j(list, "points must not be null");
        try {
            this.f21307a.zzw(list);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        try {
            return this.f21307a.zzD(((g) obj).f21307a);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return false;
        }
    }

    public final int hashCode() {
        try {
            return this.f21307a.zzh();
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return 0;
        }
    }
}
