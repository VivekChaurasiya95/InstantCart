package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.fido.zzau;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PublicKeyCredentialDescriptor extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialDescriptor> CREATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PublicKeyCredentialType f21002a;
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f21003c;

    public static class UnsupportedPubKeyCredDescriptorException extends Exception {
    }

    static {
        zzau.zzi(com.google.android.gms.internal.fido.zzh.zza, com.google.android.gms.internal.fido.zzh.zzb);
        CREATOR = new com.google.android.gms.common.moduleinstall.a(12);
    }

    public PublicKeyCredentialDescriptor(String str, byte[] bArr, ArrayList arrayList) {
        c0.i(str);
        try {
            this.f21002a = PublicKeyCredentialType.fromString(str);
            c0.i(bArr);
            this.b = bArr;
            this.f21003c = arrayList;
        } catch (PublicKeyCredentialType.UnsupportedPublicKeyCredTypeException e2) {
            com.google.gson.internal.c.q(e2);
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof PublicKeyCredentialDescriptor)) {
            return false;
        }
        PublicKeyCredentialDescriptor publicKeyCredentialDescriptor = (PublicKeyCredentialDescriptor) obj;
        List list = publicKeyCredentialDescriptor.f21003c;
        if (!this.f21002a.equals(publicKeyCredentialDescriptor.f21002a) || !Arrays.equals(this.b, publicKeyCredentialDescriptor.b)) {
            return false;
        }
        List list2 = this.f21003c;
        if (list2 == null && list == null) {
            return true;
        }
        return list2 != null && list != null && list2.containsAll(list) && list.containsAll(list2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f21002a, Integer.valueOf(Arrays.hashCode(this.b)), this.f21003c});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 2, this.f21002a.toString(), false);
        x.P0(parcel, 3, this.b, false);
        x.c1(parcel, 4, this.f21003c, false);
        x.f1(iE1, parcel);
    }
}
