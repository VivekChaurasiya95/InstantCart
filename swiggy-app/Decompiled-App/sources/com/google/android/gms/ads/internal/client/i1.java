package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes4.dex */
public final class i1 implements com.google.android.gms.ads.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20100a;
    public final h1 b;

    public i1(h1 h1Var) {
        String string;
        this.b = h1Var;
        try {
            f1 f1Var = (f1) h1Var;
            Parcel parcelZzda = f1Var.zzda(1, f1Var.zza());
            string = parcelZzda.readString();
            parcelZzda.recycle();
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.e.d("", e2);
            string = null;
        }
        this.f20100a = string;
    }

    public final String toString() {
        return this.f20100a;
    }
}
