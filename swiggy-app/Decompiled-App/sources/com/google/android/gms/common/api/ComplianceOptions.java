package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ComplianceOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ComplianceOptions> CREATOR = new x(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20581a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20583d;

    public ComplianceOptions(int i2, int i3, int i4, boolean z) {
        this.f20581a = i2;
        this.b = i3;
        this.f20582c = i4;
        this.f20583d = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ComplianceOptions)) {
            return false;
        }
        ComplianceOptions complianceOptions = (ComplianceOptions) obj;
        return this.f20581a == complianceOptions.f20581a && this.b == complianceOptions.b && this.f20582c == complianceOptions.f20582c && this.f20583d == complianceOptions.f20583d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f20581a), Integer.valueOf(this.b), Integer.valueOf(this.f20582c), Boolean.valueOf(this.f20583d)});
    }

    public final String toString() {
        int i2 = this.f20581a;
        int length = String.valueOf(i2).length();
        int i3 = this.b;
        int length2 = String.valueOf(i3).length();
        int i4 = this.f20582c;
        int length3 = String.valueOf(i4).length();
        boolean z = this.f20583d;
        StringBuilder sb = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z).length() + 1);
        androidx.compose.ui.unit.a.r(i2, i3, "ComplianceOptions{callerProductId=", ", dataOwnerProductId=", sb);
        sb.append(", processingReason=");
        sb.append(i4);
        sb.append(", isUserData=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20581a);
        com.facebook.internal.x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        com.facebook.internal.x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20582c);
        com.facebook.internal.x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20583d ? 1 : 0);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
