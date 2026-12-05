package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzayl;

/* JADX INFO: loaded from: classes4.dex */
public final class s extends zzayl implements y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.ads.mediation.b f20130a;

    public s(com.google.ads.mediation.b bVar) {
        super("com.google.android.gms.ads.internal.client.IAdClickListener");
        this.f20130a = bVar;
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 != 1) {
            return false;
        }
        this.f20130a.a();
        parcel2.writeNoException();
        return true;
    }
}
