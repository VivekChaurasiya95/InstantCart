package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.l;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.gson.internal.c;
import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
@Deprecated
public class ChannelIdValue extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ChannelIdValue> CREATOR = new com.google.android.gms.common.moduleinstall.a(25);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ChannelIdValueType f21035a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21036c;

    public enum ChannelIdValueType implements Parcelable {
        ABSENT(0),
        STRING(1),
        OBJECT(2);


        @NonNull
        public static final Parcelable.Creator<ChannelIdValueType> CREATOR = new a();
        private final int zzb;

        ChannelIdValueType(int i2) {
            this.zzb = i2;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i2) {
            parcel.writeInt(this.zzb);
        }
    }

    public static class UnsupportedChannelIdValueTypeException extends Exception {
    }

    static {
        new ChannelIdValue();
        new ChannelIdValue("unavailable");
        new ChannelIdValue("unused");
    }

    public ChannelIdValue(int i2, String str, String str2) {
        try {
            this.f21035a = a(i2);
            this.b = str;
            this.f21036c = str2;
        } catch (UnsupportedChannelIdValueTypeException e2) {
            c.q(e2);
            throw null;
        }
    }

    public static ChannelIdValueType a(int i2) throws UnsupportedChannelIdValueTypeException {
        for (ChannelIdValueType channelIdValueType : ChannelIdValueType.values()) {
            if (i2 == channelIdValueType.zzb) {
                return channelIdValueType;
            }
        }
        throw new UnsupportedChannelIdValueTypeException(l.j(i2, "ChannelIdValueType ", " not supported"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChannelIdValue)) {
            return false;
        }
        ChannelIdValue channelIdValue = (ChannelIdValue) obj;
        ChannelIdValueType channelIdValueType = channelIdValue.f21035a;
        ChannelIdValueType channelIdValueType2 = this.f21035a;
        if (!channelIdValueType2.equals(channelIdValueType)) {
            return false;
        }
        int iOrdinal = channelIdValueType2.ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 1) {
            return this.b.equals(channelIdValue.b);
        }
        if (iOrdinal != 2) {
            return false;
        }
        return this.f21036c.equals(channelIdValue.f21036c);
    }

    public final int hashCode() {
        int i2;
        int iHashCode;
        ChannelIdValueType channelIdValueType = this.f21035a;
        int iHashCode2 = channelIdValueType.hashCode() + 31;
        int iOrdinal = channelIdValueType.ordinal();
        if (iOrdinal == 1) {
            i2 = iHashCode2 * 31;
            iHashCode = this.b.hashCode();
        } else {
            if (iOrdinal != 2) {
                return iHashCode2;
            }
            i2 = iHashCode2 * 31;
            iHashCode = this.f21036c.hashCode();
        }
        return iHashCode + i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        int i3 = this.f21035a.zzb;
        x.d1(parcel, 2, 4);
        parcel.writeInt(i3);
        x.Y0(parcel, 3, this.b, false);
        x.Y0(parcel, 4, this.f21036c, false);
        x.f1(iE1, parcel);
    }

    public ChannelIdValue() {
        this.f21035a = ChannelIdValueType.ABSENT;
        this.f21036c = null;
        this.b = null;
    }

    public ChannelIdValue(String str) {
        this.b = str;
        this.f21035a = ChannelIdValueType.STRING;
        this.f21036c = null;
    }
}
