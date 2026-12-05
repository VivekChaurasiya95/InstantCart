package com.google.android.exoplayer2.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.camera.camera2.internal.l;
import androidx.databinding.r;
import com.appsflyer.internal.k;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.x;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class EventMessage implements Metadata.Entry {
    public static final Parcelable.Creator<EventMessage> CREATOR;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final o0 f17958g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final o0 f17959h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17960a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f17963e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17964f;

    static {
        n0 n0Var = new n0();
        n0Var.f18067k = "application/id3";
        f17958g = new o0(n0Var);
        n0 n0Var2 = new n0();
        n0Var2.f18067k = "application/x-scte35";
        f17959h = new o0(n0Var2);
        CREATOR = new r(17);
    }

    public EventMessage(Parcel parcel) {
        String string = parcel.readString();
        int i2 = x.f19759a;
        this.f17960a = string;
        this.b = parcel.readString();
        this.f17961c = parcel.readLong();
        this.f17962d = parcel.readLong();
        this.f17963e = parcel.createByteArray();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && EventMessage.class == obj.getClass()) {
            EventMessage eventMessage = (EventMessage) obj;
            if (this.f17961c == eventMessage.f17961c && this.f17962d == eventMessage.f17962d && x.a(this.f17960a, eventMessage.f17960a) && x.a(this.b, eventMessage.b) && Arrays.equals(this.f17963e, eventMessage.f17963e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.f17964f == 0) {
            String str = this.f17960a;
            int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.b;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            long j2 = this.f17961c;
            int i2 = (iHashCode2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.f17962d;
            this.f17964f = Arrays.hashCode(this.f17963e) + ((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31);
        }
        return this.f17964f;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public final byte[] q1() {
        if (r() != null) {
            return this.f17963e;
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    public final o0 r() {
        String str = this.f17960a;
        str.getClass();
        switch (str) {
            case "urn:scte:scte35:2014:bin":
                return f17959h;
            case "https://aomedia.org/emsg/ID3":
            case "https://developer.apple.com/streaming/emsg-id3":
                return f17958g;
            default:
                return null;
        }
    }

    public final String toString() {
        String str = this.f17960a;
        int iB = k.b(79, str);
        String str2 = this.b;
        StringBuilder sb = new StringBuilder(k.b(iB, str2));
        sb.append("EMSG: scheme=");
        sb.append(str);
        sb.append(", id=");
        sb.append(this.f17962d);
        l.C(this.f17961c, ", durationMs=", ", value=", sb);
        sb.append(str2);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f17960a);
        parcel.writeString(this.b);
        parcel.writeLong(this.f17961c);
        parcel.writeLong(this.f17962d);
        parcel.writeByteArray(this.f17963e);
    }

    public EventMessage(String str, String str2, long j2, long j3, byte[] bArr) {
        this.f17960a = str;
        this.b = str2;
        this.f17961c = j2;
        this.f17962d = j3;
        this.f17963e = bArr;
    }
}
