package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iM0 = in.swiggy.android.feature.logout.a.m0(parcel);
        boolean zT = false;
        int iA0 = 0;
        boolean zT2 = false;
        BeginSignInRequest.PasswordRequestOptions passwordRequestOptions = null;
        BeginSignInRequest.GoogleIdTokenRequestOptions googleIdTokenRequestOptions = null;
        String strW = null;
        BeginSignInRequest.PasskeysRequestOptions passkeysRequestOptions = null;
        BeginSignInRequest.PasskeyJsonRequestOptions passkeyJsonRequestOptions = null;
        while (parcel.dataPosition() < iM0) {
            int i2 = parcel.readInt();
            switch ((char) i2) {
                case 1:
                    passwordRequestOptions = (BeginSignInRequest.PasswordRequestOptions) in.swiggy.android.feature.logout.a.v(parcel, i2, BeginSignInRequest.PasswordRequestOptions.CREATOR);
                    break;
                case 2:
                    googleIdTokenRequestOptions = (BeginSignInRequest.GoogleIdTokenRequestOptions) in.swiggy.android.feature.logout.a.v(parcel, i2, BeginSignInRequest.GoogleIdTokenRequestOptions.CREATOR);
                    break;
                case 3:
                    strW = in.swiggy.android.feature.logout.a.w(i2, parcel);
                    break;
                case 4:
                    zT = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    break;
                case 5:
                    iA0 = in.swiggy.android.feature.logout.a.a0(i2, parcel);
                    break;
                case 6:
                    passkeysRequestOptions = (BeginSignInRequest.PasskeysRequestOptions) in.swiggy.android.feature.logout.a.v(parcel, i2, BeginSignInRequest.PasskeysRequestOptions.CREATOR);
                    break;
                case 7:
                    passkeyJsonRequestOptions = (BeginSignInRequest.PasskeyJsonRequestOptions) in.swiggy.android.feature.logout.a.v(parcel, i2, BeginSignInRequest.PasskeyJsonRequestOptions.CREATOR);
                    break;
                case '\b':
                    zT2 = in.swiggy.android.feature.logout.a.T(i2, parcel);
                    break;
                default:
                    in.swiggy.android.feature.logout.a.i0(i2, parcel);
                    break;
            }
        }
        in.swiggy.android.feature.logout.a.B(iM0, parcel);
        return new BeginSignInRequest(passwordRequestOptions, googleIdTokenRequestOptions, strW, zT, iA0, passkeysRequestOptions, passkeyJsonRequestOptions, zT2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new BeginSignInRequest[i2];
    }
}
