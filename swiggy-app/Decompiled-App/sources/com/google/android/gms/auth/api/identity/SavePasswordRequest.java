package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class SavePasswordRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<SavePasswordRequest> CREATOR = new com.google.android.exoplayer2.offline.b(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SignInPassword f20425a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20426c;

    public SavePasswordRequest(SignInPassword signInPassword, String str, int i2) {
        c0.i(signInPassword);
        this.f20425a = signInPassword;
        this.b = str;
        this.f20426c = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof SavePasswordRequest)) {
            return false;
        }
        SavePasswordRequest savePasswordRequest = (SavePasswordRequest) obj;
        return com.facebook.appevents.j.t(this.f20425a, savePasswordRequest.f20425a) && com.facebook.appevents.j.t(this.b, savePasswordRequest.b) && this.f20426c == savePasswordRequest.f20426c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20425a, this.b});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 1, this.f20425a, i2, false);
        x.Y0(parcel, 2, this.b, false);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20426c);
        x.f1(iE1, parcel);
    }
}
