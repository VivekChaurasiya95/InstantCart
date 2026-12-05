package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public class ClientIdentity extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ClientIdentity> CREATOR = new com.google.android.exoplayer2.offline.b(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20719a;
    public final String b;

    public ClientIdentity(int i2, String str) {
        this.f20719a = i2;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientIdentity)) {
            return false;
        }
        ClientIdentity clientIdentity = (ClientIdentity) obj;
        return clientIdentity.f20719a == this.f20719a && com.facebook.appevents.j.t(clientIdentity.b, this.b);
    }

    public final int hashCode() {
        return this.f20719a;
    }

    public final String toString() {
        int i2 = this.f20719a;
        int length = String.valueOf(i2).length();
        String str = this.b;
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(str).length());
        sb.append(i2);
        sb.append(":");
        sb.append(str);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20719a);
        com.facebook.internal.x.Y0(parcel, 2, this.b, false);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
