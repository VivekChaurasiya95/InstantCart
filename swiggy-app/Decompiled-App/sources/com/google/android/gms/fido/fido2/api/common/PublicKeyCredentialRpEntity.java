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
public class PublicKeyCredentialRpEntity extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialRpEntity> CREATOR = new com.google.android.gms.common.moduleinstall.b(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f21013a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21014c;

    public PublicKeyCredentialRpEntity(String str, String str2, String str3) {
        c0.i(str);
        this.f21013a = str;
        c0.i(str2);
        this.b = str2;
        this.f21014c = str3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialRpEntity)) {
            return false;
        }
        PublicKeyCredentialRpEntity publicKeyCredentialRpEntity = (PublicKeyCredentialRpEntity) obj;
        return j.t(this.f21013a, publicKeyCredentialRpEntity.f21013a) && j.t(this.b, publicKeyCredentialRpEntity.b) && j.t(this.f21014c, publicKeyCredentialRpEntity.f21014c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21013a, this.b, this.f21014c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 2, this.f21013a, false);
        x.Y0(parcel, 3, this.b, false);
        x.Y0(parcel, 4, this.f21014c, false);
        x.f1(iE1, parcel);
    }
}
