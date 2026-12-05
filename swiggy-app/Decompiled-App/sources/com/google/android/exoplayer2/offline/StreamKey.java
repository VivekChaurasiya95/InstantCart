package com.google.android.exoplayer2.offline;

import android.os.Parcel;
import android.os.Parcelable;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new b(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18097a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18098c;

    public StreamKey(Parcel parcel) {
        this.f18097a = parcel.readInt();
        this.b = parcel.readInt();
        this.f18098c = parcel.readInt();
    }

    @Override // java.lang.Comparable
    public final int compareTo(StreamKey streamKey) {
        StreamKey streamKey2 = streamKey;
        int i2 = this.f18097a - streamKey2.f18097a;
        return (i2 == 0 && (i2 = this.b - streamKey2.b) == 0) ? this.f18098c - streamKey2.f18098c : i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StreamKey.class == obj.getClass()) {
            StreamKey streamKey = (StreamKey) obj;
            if (this.f18097a == streamKey.f18097a && this.b == streamKey.b && this.f18098c == streamKey.f18098c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((this.f18097a * 31) + this.b) * 31) + this.f18098c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(35);
        sb.append(this.f18097a);
        sb.append(CLConstants.DOT_SALT_DELIMETER);
        sb.append(this.b);
        sb.append(CLConstants.DOT_SALT_DELIMETER);
        sb.append(this.f18098c);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f18097a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.f18098c);
    }

    public StreamKey() {
        this.f18097a = -1;
        this.b = -1;
        this.f18098c = -1;
    }
}
