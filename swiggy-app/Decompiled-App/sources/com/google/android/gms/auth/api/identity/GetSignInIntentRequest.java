package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.camera.core.impl.w0;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class GetSignInIntentRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GetSignInIntentRequest> CREATOR = new com.google.android.exoplayer2.scheduler.a(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20414a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20415c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f20416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f20418f;

    public GetSignInIntentRequest(String str, String str2, int i2, String str3, String str4, boolean z) {
        c0.i(str);
        this.f20414a = str;
        this.b = str2;
        this.f20415c = str3;
        this.f20416d = str4;
        this.f20417e = z;
        this.f20418f = i2;
    }

    public static w0 a(GetSignInIntentRequest getSignInIntentRequest) {
        w0 w0Var = new w0();
        String str = getSignInIntentRequest.f20414a;
        c0.i(str);
        w0Var.f1638c = str;
        w0Var.f1641f = getSignInIntentRequest.f20416d;
        w0Var.f1639d = getSignInIntentRequest.b;
        w0Var.f1637a = getSignInIntentRequest.f20417e;
        w0Var.b = getSignInIntentRequest.f20418f;
        String str2 = getSignInIntentRequest.f20415c;
        if (str2 != null) {
            w0Var.f1640e = str2;
        }
        return w0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof GetSignInIntentRequest)) {
            return false;
        }
        GetSignInIntentRequest getSignInIntentRequest = (GetSignInIntentRequest) obj;
        return com.facebook.appevents.j.t(this.f20414a, getSignInIntentRequest.f20414a) && com.facebook.appevents.j.t(this.f20416d, getSignInIntentRequest.f20416d) && com.facebook.appevents.j.t(this.b, getSignInIntentRequest.b) && com.facebook.appevents.j.t(Boolean.valueOf(this.f20417e), Boolean.valueOf(getSignInIntentRequest.f20417e)) && this.f20418f == getSignInIntentRequest.f20418f;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20414a, this.b, this.f20416d, Boolean.valueOf(this.f20417e), Integer.valueOf(this.f20418f)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, this.f20414a, false);
        x.Y0(parcel, 2, this.b, false);
        x.Y0(parcel, 3, this.f20415c, false);
        x.Y0(parcel, 4, this.f20416d, false);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20417e ? 1 : 0);
        x.d1(parcel, 6, 4);
        parcel.writeInt(this.f20418f);
        x.f1(iE1, parcel);
    }
}
