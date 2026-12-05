package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class PublicKeyCredentialRequestOptions extends RequestOptions {

    @NonNull
    public static final Parcelable.Creator<PublicKeyCredentialRequestOptions> CREATOR = new com.google.android.gms.common.moduleinstall.a(13);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f21005a;
    public final Double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f21007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f21008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TokenBinding f21009f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final zzay f21010g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AuthenticationExtensions f21011h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f21012i;

    public PublicKeyCredentialRequestOptions(byte[] bArr, Double d2, String str, ArrayList arrayList, Integer num, TokenBinding tokenBinding, String str2, AuthenticationExtensions authenticationExtensions, Long l2) {
        c0.i(bArr);
        this.f21005a = bArr;
        this.b = d2;
        c0.i(str);
        this.f21006c = str;
        this.f21007d = arrayList;
        this.f21008e = num;
        this.f21009f = tokenBinding;
        this.f21012i = l2;
        if (str2 != null) {
            try {
                this.f21010g = zzay.zza(str2);
            } catch (zzax e2) {
                com.google.gson.internal.c.q(e2);
                throw null;
            }
        } else {
            this.f21010g = null;
        }
        this.f21011h = authenticationExtensions;
    }

    public final boolean equals(Object obj) {
        List list;
        if (!(obj instanceof PublicKeyCredentialRequestOptions)) {
            return false;
        }
        PublicKeyCredentialRequestOptions publicKeyCredentialRequestOptions = (PublicKeyCredentialRequestOptions) obj;
        List list2 = publicKeyCredentialRequestOptions.f21007d;
        return Arrays.equals(this.f21005a, publicKeyCredentialRequestOptions.f21005a) && j.t(this.b, publicKeyCredentialRequestOptions.b) && j.t(this.f21006c, publicKeyCredentialRequestOptions.f21006c) && (((list = this.f21007d) == null && list2 == null) || (list != null && list2 != null && list.containsAll(list2) && list2.containsAll(list))) && j.t(this.f21008e, publicKeyCredentialRequestOptions.f21008e) && j.t(this.f21009f, publicKeyCredentialRequestOptions.f21009f) && j.t(this.f21010g, publicKeyCredentialRequestOptions.f21010g) && j.t(this.f21011h, publicKeyCredentialRequestOptions.f21011h) && j.t(this.f21012i, publicKeyCredentialRequestOptions.f21012i);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(Arrays.hashCode(this.f21005a)), this.b, this.f21006c, this.f21007d, this.f21008e, this.f21009f, this.f21010g, this.f21011h, this.f21012i});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.P0(parcel, 2, this.f21005a, false);
        x.R0(parcel, 3, this.b);
        x.Y0(parcel, 4, this.f21006c, false);
        x.c1(parcel, 5, this.f21007d, false);
        x.V0(parcel, 6, this.f21008e);
        x.X0(parcel, 7, this.f21009f, i2, false);
        zzay zzayVar = this.f21010g;
        x.Y0(parcel, 8, zzayVar == null ? null : zzayVar.toString(), false);
        x.X0(parcel, 9, this.f21011h, i2, false);
        x.W0(parcel, 10, this.f21012i);
        x.f1(iE1, parcel);
    }
}
