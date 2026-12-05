package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class x implements Parcelable.Creator {
    public static final x b = new x(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20692a;

    public /* synthetic */ x(int i2) {
        this.f20692a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ComplianceOptions complianceOptions = null;
        String strW = null;
        boolean zT = false;
        int iA0 = 0;
        int iA1 = 0;
        switch (this.f20692a) {
            case 0:
                int iDataPosition = parcel.dataPosition();
                if (parcel.readInt() != -204102970) {
                    parcel.setDataPosition(iDataPosition - 4);
                    return ApiMetadata.f20578d;
                }
                int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM0) {
                    int i2 = parcel.readInt();
                    char c2 = (char) i2;
                    if (c2 == 1) {
                        complianceOptions = (ComplianceOptions) in.swiggy.android.feature.logout.a.v(parcel, i2, ComplianceOptions.CREATOR);
                    } else if (c2 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    } else {
                        zT = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM0, parcel);
                return new ApiMetadata(complianceOptions, zT);
            case 1:
                int iM1 = in.swiggy.android.feature.logout.a.m0(parcel);
                boolean zT2 = true;
                int iA2 = 0;
                int iA3 = 0;
                while (parcel.dataPosition() < iM1) {
                    int i3 = parcel.readInt();
                    char c3 = (char) i3;
                    if (c3 == 1) {
                        iA1 = in.swiggy.android.feature.logout.a.a0(i3, parcel);
                    } else if (c3 == 2) {
                        iA2 = in.swiggy.android.feature.logout.a.a0(i3, parcel);
                    } else if (c3 == 3) {
                        iA3 = in.swiggy.android.feature.logout.a.a0(i3, parcel);
                    } else if (c3 != 4) {
                        in.swiggy.android.feature.logout.a.i0(i3, parcel);
                    } else {
                        zT2 = in.swiggy.android.feature.logout.a.T(i3, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM1, parcel);
                return new ComplianceOptions(iA1, iA2, iA3, zT2);
            default:
                int iM2 = in.swiggy.android.feature.logout.a.m0(parcel);
                while (parcel.dataPosition() < iM2) {
                    int i4 = parcel.readInt();
                    char c4 = (char) i4;
                    if (c4 == 1) {
                        iA0 = in.swiggy.android.feature.logout.a.a0(i4, parcel);
                    } else if (c4 != 2) {
                        in.swiggy.android.feature.logout.a.i0(i4, parcel);
                    } else {
                        strW = in.swiggy.android.feature.logout.a.w(i4, parcel);
                    }
                }
                in.swiggy.android.feature.logout.a.B(iM2, parcel);
                return new Scope(iA0, strW);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        switch (this.f20692a) {
            case 0:
                return new ApiMetadata[i2];
            case 1:
                return new ComplianceOptions[i2];
            default:
                return new Scope[i2];
        }
    }
}
