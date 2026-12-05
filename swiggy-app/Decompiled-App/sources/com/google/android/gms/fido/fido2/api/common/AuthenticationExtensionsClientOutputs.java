package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class AuthenticationExtensionsClientOutputs extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticationExtensionsClientOutputs> CREATOR = new com.google.android.gms.common.moduleinstall.a(17);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UvmEntries f20957a;
    public final zzf b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AuthenticationExtensionsCredPropsOutputs f20958c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final zzh f20959d;

    public AuthenticationExtensionsClientOutputs(UvmEntries uvmEntries, zzf zzfVar, AuthenticationExtensionsCredPropsOutputs authenticationExtensionsCredPropsOutputs, zzh zzhVar) {
        this.f20957a = uvmEntries;
        this.b = zzfVar;
        this.f20958c = authenticationExtensionsCredPropsOutputs;
        this.f20959d = zzhVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AuthenticationExtensionsClientOutputs)) {
            return false;
        }
        AuthenticationExtensionsClientOutputs authenticationExtensionsClientOutputs = (AuthenticationExtensionsClientOutputs) obj;
        return j.t(this.f20957a, authenticationExtensionsClientOutputs.f20957a) && j.t(this.b, authenticationExtensionsClientOutputs.b) && j.t(this.f20958c, authenticationExtensionsClientOutputs.f20958c) && j.t(this.f20959d, authenticationExtensionsClientOutputs.f20959d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20957a, this.b, this.f20958c, this.f20959d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 1, this.f20957a, i2, false);
        x.X0(parcel, 2, this.b, i2, false);
        x.X0(parcel, 3, this.f20958c, i2, false);
        x.X0(parcel, 4, this.f20959d, i2, false);
        x.f1(iE1, parcel);
    }
}
