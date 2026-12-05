package com.google.android.exoplayer2.offline;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.appsflyer.internal.k;
import com.google.android.exoplayer2.util.x;
import com.google.android.gms.maps.model.j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class DownloadRequest implements Parcelable {
    public static final Parcelable.Creator<DownloadRequest> CREATOR = new j(29);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18091a;
    public final Uri b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f18093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f18094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f18095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f18096g;

    public static class UnsupportedRequestException extends IOException {
    }

    public DownloadRequest(Parcel parcel) {
        String string = parcel.readString();
        int i2 = x.f19759a;
        this.f18091a = string;
        this.b = Uri.parse(parcel.readString());
        this.f18092c = parcel.readString();
        int i3 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i3);
        for (int i4 = 0; i4 < i3; i4++) {
            arrayList.add((StreamKey) parcel.readParcelable(StreamKey.class.getClassLoader()));
        }
        this.f18093d = Collections.unmodifiableList(arrayList);
        this.f18094e = parcel.createByteArray();
        this.f18095f = parcel.readString();
        this.f18096g = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) obj;
        return this.f18091a.equals(downloadRequest.f18091a) && this.b.equals(downloadRequest.b) && x.a(this.f18092c, downloadRequest.f18092c) && this.f18093d.equals(downloadRequest.f18093d) && Arrays.equals(this.f18094e, downloadRequest.f18094e) && x.a(this.f18095f, downloadRequest.f18095f) && Arrays.equals(this.f18096g, downloadRequest.f18096g);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f18091a.hashCode() * 961)) * 31;
        String str = this.f18092c;
        int iHashCode2 = (Arrays.hashCode(this.f18094e) + ((this.f18093d.hashCode() + ((iHashCode + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31;
        String str2 = this.f18095f;
        return Arrays.hashCode(this.f18096g) + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.f18092c;
        int iB = k.b(1, str);
        String str2 = this.f18091a;
        StringBuilder sb = new StringBuilder(k.b(iB, str2));
        sb.append(str);
        sb.append(":");
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f18091a);
        parcel.writeString(this.b.toString());
        parcel.writeString(this.f18092c);
        List list = this.f18093d;
        parcel.writeInt(list.size());
        for (int i3 = 0; i3 < list.size(); i3++) {
            parcel.writeParcelable((Parcelable) list.get(i3), 0);
        }
        parcel.writeByteArray(this.f18094e);
        parcel.writeString(this.f18095f);
        parcel.writeByteArray(this.f18096g);
    }
}
