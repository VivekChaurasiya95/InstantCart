package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class ApiMetadata extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ApiMetadata> CREATOR = x.b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ApiMetadata f20578d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ComplianceOptions f20579a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f20580c;

    static {
        ApiMetadata apiMetadata = new ApiMetadata(null, false);
        apiMetadata.f20580c = false;
        f20578d = apiMetadata;
    }

    public ApiMetadata(ComplianceOptions complianceOptions, boolean z) {
        this.f20579a = complianceOptions;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ApiMetadata)) {
            return false;
        }
        ApiMetadata apiMetadata = (ApiMetadata) obj;
        return com.facebook.appevents.j.t(this.f20579a, apiMetadata.f20579a) && this.f20580c == apiMetadata.f20580c && this.b == apiMetadata.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20579a, Boolean.valueOf(this.f20580c), Boolean.valueOf(this.b)});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f20579a);
        return defpackage.w.p(new StringBuilder(strValueOf.length() + 31), "ApiMetadata(complianceOptions=", strValueOf, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        if (this.f20580c) {
            parcel.setDataPosition(parcel.dataPosition() - 4);
            parcel.setDataSize(parcel.dataSize() - 4);
            return;
        }
        parcel.writeInt(-204102970);
        int iE1 = com.facebook.internal.x.e1(20293, parcel);
        com.facebook.internal.x.X0(parcel, 1, this.f20579a, i2, false);
        com.facebook.internal.x.d1(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        com.facebook.internal.x.f1(iE1, parcel);
    }
}
