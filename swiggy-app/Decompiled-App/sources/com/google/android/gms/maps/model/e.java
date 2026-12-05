package com.google.android.gms.maps.model;

import android.os.RemoteException;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.internal.maps.zzaj;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final zzaj f21305a;

    public e(zzaj zzajVar) {
        c0.i(zzajVar);
        this.f21305a = zzajVar;
    }

    public final LatLng a() {
        try {
            return this.f21305a.zzj();
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public final Object b() {
        try {
            return com.google.android.gms.dynamic.b.k(this.f21305a.zzi());
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return null;
        }
    }

    public final void c() {
        try {
            this.f21305a.zzo();
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void d(b bVar) {
        zzaj zzajVar = this.f21305a;
        try {
            if (bVar == null) {
                zzajVar.zzt(null);
            } else {
                zzajVar.zzt(bVar.f21300a);
            }
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void e(LatLng latLng) {
        if (latLng == null) {
            com.google.gson.internal.c.t("latlng cannot be null - a position is required.");
            return;
        }
        try {
            this.f21305a.zzw(latLng);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        try {
            return this.f21305a.zzE(((e) obj).f21305a);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return false;
        }
    }

    public final void f(float f2) {
        try {
            this.f21305a.zzx(f2);
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final void g(Object obj) {
        try {
            this.f21305a.zzz(new com.google.android.gms.dynamic.b(obj));
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
        }
    }

    public final int hashCode() {
        try {
            return this.f21305a.zzg();
        } catch (RemoteException e2) {
            com.google.android.exoplayer2.extractor.mp3.d.i(e2);
            return 0;
        }
    }
}
