package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.w;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class AccountChangeEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AccountChangeEvent> CREATOR = new com.google.android.exoplayer2.scheduler.a(21);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20329a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f20331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20332e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f20333f;

    public AccountChangeEvent(int i2, int i3, int i4, long j2, String str, String str2) {
        this.f20329a = i2;
        this.b = j2;
        c0.i(str);
        this.f20330c = str;
        this.f20331d = i3;
        this.f20332e = i4;
        this.f20333f = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AccountChangeEvent)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        AccountChangeEvent accountChangeEvent = (AccountChangeEvent) obj;
        return this.f20329a == accountChangeEvent.f20329a && this.b == accountChangeEvent.b && j.t(this.f20330c, accountChangeEvent.f20330c) && this.f20331d == accountChangeEvent.f20331d && this.f20332e == accountChangeEvent.f20332e && j.t(this.f20333f, accountChangeEvent.f20333f);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f20329a), Long.valueOf(this.b), this.f20330c, Integer.valueOf(this.f20331d), Integer.valueOf(this.f20332e), this.f20333f});
    }

    public final String toString() {
        String str;
        int i2 = this.f20331d;
        if (i2 == 1) {
            str = "ADDED";
        } else if (i2 == 2) {
            str = "REMOVED";
        } else if (i2 != 3) {
            str = i2 != 4 ? "UNKNOWN" : "RENAMED_TO";
        } else {
            str = "RENAMED_FROM";
        }
        StringBuilder sbW = w.w("AccountChangeEvent {accountName = ", this.f20330c, ", changeType = ", str, ", changeData = ");
        sbW.append(this.f20333f);
        sbW.append(", eventIndex = ");
        sbW.append(this.f20332e);
        sbW.append("}");
        return sbW.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20329a);
        x.d1(parcel, 2, 8);
        parcel.writeLong(this.b);
        x.Y0(parcel, 3, this.f20330c, false);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20331d);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20332e);
        x.Y0(parcel, 6, this.f20333f, false);
        x.f1(iE1, parcel);
    }
}
