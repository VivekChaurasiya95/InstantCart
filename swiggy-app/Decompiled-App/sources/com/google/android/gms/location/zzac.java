package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.w;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class zzac extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzac> CREATOR = new com.google.android.gms.identity.intents.model.b(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21154a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f21155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f21156d;

    public zzac(int i2, int i3, long j2, long j3) {
        this.f21154a = i2;
        this.b = i3;
        this.f21155c = j2;
        this.f21156d = j3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzac) {
            zzac zzacVar = (zzac) obj;
            if (this.f21154a == zzacVar.f21154a && this.b == zzacVar.b && this.f21155c == zzacVar.f21155c && this.f21156d == zzacVar.f21156d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.b), Integer.valueOf(this.f21154a), Long.valueOf(this.f21156d), Long.valueOf(this.f21155c)});
    }

    public final String toString() {
        StringBuilder sbU = w.u("NetworkLocationStatus: Wifi status: ", " Cell status: ", this.f21154a, this.b, " elapsed time NS: ");
        sbU.append(this.f21156d);
        sbU.append(" system time ms: ");
        sbU.append(this.f21155c);
        return sbU.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f21154a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.d1(parcel, 3, 8);
        parcel.writeLong(this.f21155c);
        x.d1(parcel, 4, 8);
        parcel.writeLong(this.f21156d);
        x.f1(iE1, parcel);
    }
}
