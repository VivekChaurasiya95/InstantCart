package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class PublicKeyCredentialUserEntity extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialUserEntity> CREATOR = new com.google.android.gms.common.moduleinstall.a(14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f21015a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21016c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21017d;

    public PublicKeyCredentialUserEntity(String str, String str2, String str3, byte[] bArr) {
        c0.i(bArr);
        this.f21015a = bArr;
        c0.i(str);
        this.b = str;
        this.f21016c = str2;
        c0.i(str3);
        this.f21017d = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialUserEntity)) {
            return false;
        }
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = (PublicKeyCredentialUserEntity) obj;
        return Arrays.equals(this.f21015a, publicKeyCredentialUserEntity.f21015a) && j.t(this.b, publicKeyCredentialUserEntity.b) && j.t(this.f21016c, publicKeyCredentialUserEntity.f21016c) && j.t(this.f21017d, publicKeyCredentialUserEntity.f21017d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21015a, this.b, this.f21016c, this.f21017d});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.P0(parcel, 2, this.f21015a, false);
        x.Y0(parcel, 3, this.b, false);
        x.Y0(parcel, 4, this.f21016c, false);
        x.Y0(parcel, 5, this.f21017d, false);
        x.f1(iE1, parcel);
    }
}
