package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.facebook.appevents.j;
import com.facebook.internal.x;
import com.google.android.exoplayer2.offline.b;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class TokenData extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<TokenData> CREATOR = new b(23);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20338a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f20339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20340d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f20341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final List f20342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f20343g;

    public TokenData(int i2, String str, Long l2, boolean z, boolean z2, ArrayList arrayList, String str2) {
        this.f20338a = i2;
        c0.f(str);
        this.b = str;
        this.f20339c = l2;
        this.f20340d = z;
        this.f20341e = z2;
        this.f20342f = arrayList;
        this.f20343g = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TokenData)) {
            return false;
        }
        TokenData tokenData = (TokenData) obj;
        return TextUtils.equals(this.b, tokenData.b) && j.t(this.f20339c, tokenData.f20339c) && this.f20340d == tokenData.f20340d && this.f20341e == tokenData.f20341e && j.t(this.f20342f, tokenData.f20342f) && j.t(this.f20343g, tokenData.f20343g);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.f20339c, Boolean.valueOf(this.f20340d), Boolean.valueOf(this.f20341e), this.f20342f, this.f20343g});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20338a);
        x.Y0(parcel, 2, this.b, false);
        x.W0(parcel, 3, this.f20339c);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20340d ? 1 : 0);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20341e ? 1 : 0);
        x.a1(parcel, 6, this.f20342f);
        x.Y0(parcel, 7, this.f20343g, false);
        x.f1(iE1, parcel);
    }
}
