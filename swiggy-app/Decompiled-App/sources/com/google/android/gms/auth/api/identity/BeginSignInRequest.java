package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class BeginSignInRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<BeginSignInRequest> CREATOR = new d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PasswordRequestOptions f20395a;
    public final GoogleIdTokenRequestOptions b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f20396c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20397d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20398e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final PasskeysRequestOptions f20399f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PasskeyJsonRequestOptions f20400g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f20401h;

    @Deprecated
    public static final class GoogleIdTokenRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<GoogleIdTokenRequestOptions> CREATOR = new f();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f20402a;
        public final String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20403c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f20404d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f20405e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ArrayList f20406f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f20407g;

        public GoogleIdTokenRequestOptions(boolean z, String str, String str2, boolean z2, String str3, ArrayList arrayList, boolean z3) {
            boolean z4 = true;
            if (z2 && z3) {
                z4 = false;
            }
            c0.b(z4, "filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.");
            this.f20402a = z;
            if (z) {
                c0.j(str, "serverClientId must be provided if Google ID tokens are requested");
            }
            this.b = str;
            this.f20403c = str2;
            this.f20404d = z2;
            ArrayList arrayList2 = null;
            if (arrayList != null && !arrayList.isEmpty()) {
                arrayList2 = new ArrayList(arrayList);
                Collections.sort(arrayList2);
            }
            this.f20406f = arrayList2;
            this.f20405e = str3;
            this.f20407g = z3;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof GoogleIdTokenRequestOptions)) {
                return false;
            }
            GoogleIdTokenRequestOptions googleIdTokenRequestOptions = (GoogleIdTokenRequestOptions) obj;
            return this.f20402a == googleIdTokenRequestOptions.f20402a && com.facebook.appevents.j.t(this.b, googleIdTokenRequestOptions.b) && com.facebook.appevents.j.t(this.f20403c, googleIdTokenRequestOptions.f20403c) && this.f20404d == googleIdTokenRequestOptions.f20404d && com.facebook.appevents.j.t(this.f20405e, googleIdTokenRequestOptions.f20405e) && com.facebook.appevents.j.t(this.f20406f, googleIdTokenRequestOptions.f20406f) && this.f20407g == googleIdTokenRequestOptions.f20407g;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f20402a), this.b, this.f20403c, Boolean.valueOf(this.f20404d), this.f20405e, this.f20406f, Boolean.valueOf(this.f20407g)});
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            int iE1 = x.e1(20293, parcel);
            x.d1(parcel, 1, 4);
            parcel.writeInt(this.f20402a ? 1 : 0);
            x.Y0(parcel, 2, this.b, false);
            x.Y0(parcel, 3, this.f20403c, false);
            x.d1(parcel, 4, 4);
            parcel.writeInt(this.f20404d ? 1 : 0);
            x.Y0(parcel, 5, this.f20405e, false);
            x.a1(parcel, 6, this.f20406f);
            x.d1(parcel, 7, 4);
            parcel.writeInt(this.f20407g ? 1 : 0);
            x.f1(iE1, parcel);
        }
    }

    @Deprecated
    public static final class PasskeyJsonRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasskeyJsonRequestOptions> CREATOR = new g();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f20408a;
        public final String b;

        public PasskeyJsonRequestOptions(boolean z, String str) {
            if (z) {
                c0.i(str);
            }
            this.f20408a = z;
            this.b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PasskeyJsonRequestOptions)) {
                return false;
            }
            PasskeyJsonRequestOptions passkeyJsonRequestOptions = (PasskeyJsonRequestOptions) obj;
            return this.f20408a == passkeyJsonRequestOptions.f20408a && com.facebook.appevents.j.t(this.b, passkeyJsonRequestOptions.b);
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f20408a), this.b});
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            int iE1 = x.e1(20293, parcel);
            x.d1(parcel, 1, 4);
            parcel.writeInt(this.f20408a ? 1 : 0);
            x.Y0(parcel, 2, this.b, false);
            x.f1(iE1, parcel);
        }
    }

    @Deprecated
    public static final class PasskeysRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasskeysRequestOptions> CREATOR = new h();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f20409a;
        public final byte[] b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f20410c;

        public PasskeysRequestOptions(String str, boolean z, byte[] bArr) {
            if (z) {
                c0.i(bArr);
                c0.i(str);
            }
            this.f20409a = z;
            this.b = bArr;
            this.f20410c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PasskeysRequestOptions)) {
                return false;
            }
            PasskeysRequestOptions passkeysRequestOptions = (PasskeysRequestOptions) obj;
            return this.f20409a == passkeysRequestOptions.f20409a && Arrays.equals(this.b, passkeysRequestOptions.b) && Objects.equals(this.f20410c, passkeysRequestOptions.f20410c);
        }

        public final int hashCode() {
            return Arrays.hashCode(this.b) + (Objects.hash(Boolean.valueOf(this.f20409a), this.f20410c) * 31);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            int iE1 = x.e1(20293, parcel);
            x.d1(parcel, 1, 4);
            parcel.writeInt(this.f20409a ? 1 : 0);
            x.P0(parcel, 2, this.b, false);
            x.Y0(parcel, 3, this.f20410c, false);
            x.f1(iE1, parcel);
        }
    }

    @Deprecated
    public static final class PasswordRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasswordRequestOptions> CREATOR = new i();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f20411a;

        public PasswordRequestOptions(boolean z) {
            this.f20411a = z;
        }

        public final boolean equals(Object obj) {
            return (obj instanceof PasswordRequestOptions) && this.f20411a == ((PasswordRequestOptions) obj).f20411a;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f20411a)});
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            int iE1 = x.e1(20293, parcel);
            x.d1(parcel, 1, 4);
            parcel.writeInt(this.f20411a ? 1 : 0);
            x.f1(iE1, parcel);
        }
    }

    public BeginSignInRequest(PasswordRequestOptions passwordRequestOptions, GoogleIdTokenRequestOptions googleIdTokenRequestOptions, String str, boolean z, int i2, PasskeysRequestOptions passkeysRequestOptions, PasskeyJsonRequestOptions passkeyJsonRequestOptions, boolean z2) {
        c0.i(passwordRequestOptions);
        this.f20395a = passwordRequestOptions;
        c0.i(googleIdTokenRequestOptions);
        this.b = googleIdTokenRequestOptions;
        this.f20396c = str;
        this.f20397d = z;
        this.f20398e = i2;
        this.f20399f = passkeysRequestOptions == null ? new PasskeysRequestOptions(null, false, null) : passkeysRequestOptions;
        this.f20400g = passkeyJsonRequestOptions == null ? new PasskeyJsonRequestOptions(false, null) : passkeyJsonRequestOptions;
        this.f20401h = z2;
    }

    public static b a(BeginSignInRequest beginSignInRequest) {
        b bVar = new b();
        bVar.f20444a = new PasswordRequestOptions(false);
        bVar.b = new GoogleIdTokenRequestOptions(false, null, null, true, null, null, false);
        bVar.f20445c = new PasskeysRequestOptions(null, false, null);
        bVar.f20446d = new PasskeyJsonRequestOptions(false, null);
        GoogleIdTokenRequestOptions googleIdTokenRequestOptions = beginSignInRequest.b;
        c0.i(googleIdTokenRequestOptions);
        bVar.b = googleIdTokenRequestOptions;
        PasswordRequestOptions passwordRequestOptions = beginSignInRequest.f20395a;
        c0.i(passwordRequestOptions);
        bVar.f20444a = passwordRequestOptions;
        PasskeysRequestOptions passkeysRequestOptions = beginSignInRequest.f20399f;
        c0.i(passkeysRequestOptions);
        bVar.f20445c = passkeysRequestOptions;
        PasskeyJsonRequestOptions passkeyJsonRequestOptions = beginSignInRequest.f20400g;
        c0.i(passkeyJsonRequestOptions);
        bVar.f20446d = passkeyJsonRequestOptions;
        bVar.f20448f = beginSignInRequest.f20397d;
        bVar.f20449g = beginSignInRequest.f20398e;
        bVar.f20450h = beginSignInRequest.f20401h;
        String str = beginSignInRequest.f20396c;
        if (str != null) {
            bVar.f20447e = str;
        }
        return bVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof BeginSignInRequest)) {
            return false;
        }
        BeginSignInRequest beginSignInRequest = (BeginSignInRequest) obj;
        return com.facebook.appevents.j.t(this.f20395a, beginSignInRequest.f20395a) && com.facebook.appevents.j.t(this.b, beginSignInRequest.b) && com.facebook.appevents.j.t(this.f20399f, beginSignInRequest.f20399f) && com.facebook.appevents.j.t(this.f20400g, beginSignInRequest.f20400g) && com.facebook.appevents.j.t(this.f20396c, beginSignInRequest.f20396c) && this.f20397d == beginSignInRequest.f20397d && this.f20398e == beginSignInRequest.f20398e && this.f20401h == beginSignInRequest.f20401h;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20395a, this.b, this.f20399f, this.f20400g, this.f20396c, Boolean.valueOf(this.f20397d), Integer.valueOf(this.f20398e), Boolean.valueOf(this.f20401h)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.X0(parcel, 1, this.f20395a, i2, false);
        x.X0(parcel, 2, this.b, i2, false);
        x.Y0(parcel, 3, this.f20396c, false);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20397d ? 1 : 0);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20398e);
        x.X0(parcel, 6, this.f20399f, i2, false);
        x.X0(parcel, 7, this.f20400g, i2, false);
        x.d1(parcel, 8, 4);
        parcel.writeInt(this.f20401h ? 1 : 0);
        x.f1(iE1, parcel);
    }
}
