package com.amazon.identity.auth.device.dataobject;

import android.content.ContentValues;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.lazy.layout.v0;
import defpackage.w;
import f.i;

/* JADX INFO: loaded from: classes3.dex */
public class RequestedScope extends AbstractDataObject implements Parcelable {
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f14814c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f14815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f14816e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f14817f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f14813g = {"rowid", "Scope", "AppId", "DirectedId", "AtzAccessTokenId", "AtzRefreshTokenId"};
    public static final Parcelable.Creator<RequestedScope> CREATOR = new a();

    public class a implements Parcelable.Creator<RequestedScope> {
        @Override // android.os.Parcelable.Creator
        public final RequestedScope createFromParcel(Parcel parcel) {
            RequestedScope requestedScope = new RequestedScope();
            requestedScope.f14816e = -1L;
            requestedScope.f14817f = -1L;
            requestedScope.f14793a = parcel.readLong();
            requestedScope.b = parcel.readString();
            requestedScope.f14814c = parcel.readString();
            requestedScope.f14815d = parcel.readString();
            requestedScope.f14816e = parcel.readLong();
            requestedScope.f14817f = parcel.readLong();
            return requestedScope;
        }

        @Override // android.os.Parcelable.Creator
        public final RequestedScope[] newArray(int i2) {
            return new RequestedScope[i2];
        }
    }

    public RequestedScope(String str, String str2, String str3) {
        this.b = str;
        this.f14814c = str2;
        this.f14815d = str3;
    }

    @Override // com.amazon.identity.auth.device.dataobject.AbstractDataObject
    public final v0 c(Context context) {
        return i.J(context);
    }

    public final Object clone() {
        long j2 = this.f14793a;
        String str = this.b;
        String str2 = this.f14814c;
        String str3 = this.f14815d;
        long j3 = this.f14816e;
        long j4 = this.f14817f;
        RequestedScope requestedScope = new RequestedScope(str, str2, str3);
        requestedScope.f14816e = j3;
        requestedScope.f14817f = j4;
        requestedScope.f14793a = j2;
        return requestedScope;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.amazon.identity.auth.device.dataobject.AbstractDataObject
    public final ContentValues e(Context context) {
        ContentValues contentValues = new ContentValues();
        String[] strArr = f14813g;
        contentValues.put(strArr[1], this.b);
        contentValues.put(strArr[2], this.f14814c);
        contentValues.put(strArr[3], this.f14815d);
        contentValues.put(strArr[4], Long.valueOf(this.f14816e));
        contentValues.put(strArr[5], Long.valueOf(this.f14817f));
        return contentValues;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof RequestedScope) {
            try {
                RequestedScope requestedScope = (RequestedScope) obj;
                return this.b.equals(requestedScope.b) && this.f14814c.equals(requestedScope.f14814c) && this.f14815d.equals(requestedScope.f14815d) && this.f14816e == requestedScope.f14816e && this.f14817f == requestedScope.f14817f;
            } catch (NullPointerException e2) {
                e2.toString();
            }
        }
        return false;
    }

    @Override // com.amazon.identity.auth.device.dataobject.AbstractDataObject
    public final String toString() {
        StringBuilder sb = new StringBuilder("{ rowid=");
        sb.append(this.f14793a);
        sb.append(", scope=");
        sb.append(this.b);
        sb.append(", appFamilyId=");
        sb.append(this.f14814c);
        sb.append(", directedId=<obscured>, atzAccessTokenId=");
        sb.append(this.f14816e);
        sb.append(", atzRefreshTokenId=");
        return w.i(this.f14817f, " }", sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeLong(this.f14793a);
        parcel.writeString(this.b);
        parcel.writeString(this.f14814c);
        parcel.writeString(this.f14815d);
        parcel.writeLong(this.f14816e);
        parcel.writeLong(this.f14817f);
    }

    public RequestedScope() {
    }
}
