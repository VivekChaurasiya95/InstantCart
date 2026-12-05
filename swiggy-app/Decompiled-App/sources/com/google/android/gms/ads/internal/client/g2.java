package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import com.google.android.gms.internal.ads.zzayl;
import com.google.android.gms.internal.ads.zzaym;

/* JADX INFO: loaded from: classes4.dex */
public final class g2 extends zzayl implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h2 f20091a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(h2 h2Var) {
        super("com.google.android.gms.ads.internal.client.IAdLoader");
        this.f20091a = h2Var;
    }

    @Override // com.google.android.gms.ads.internal.client.e0
    public final void L(zzm zzmVar) {
        com.google.android.gms.ads.internal.util.client.e.c("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
        com.google.android.gms.ads.internal.util.client.c.f20218a.post(new androidx.appcompat.app.y(this, 17));
    }

    @Override // com.google.android.gms.internal.ads.zzayl
    public final boolean zzde(int i2, Parcel parcel, Parcel parcel2, int i3) {
        if (i2 == 1) {
            zzaym.zzc(parcel);
            com.google.android.gms.ads.internal.util.client.e.c("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
            com.google.android.gms.ads.internal.util.client.c.f20218a.post(new androidx.appcompat.app.y(this, 17));
            parcel2.writeNoException();
            return true;
        }
        if (i2 == 2) {
            parcel2.writeNoException();
            parcel2.writeString(null);
            return true;
        }
        if (i2 == 3) {
            parcel2.writeNoException();
            int i4 = zzaym.zza;
            parcel2.writeInt(0);
            return true;
        }
        if (i2 == 4) {
            parcel2.writeNoException();
            parcel2.writeString(null);
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        parcel.readInt();
        zzaym.zzc(parcel);
        com.google.android.gms.ads.internal.util.client.e.c("This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date.");
        com.google.android.gms.ads.internal.util.client.c.f20218a.post(new androidx.appcompat.app.y(this, 17));
        parcel2.writeNoException();
        return true;
    }
}
