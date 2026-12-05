package com.google.android.exoplayer2.drm;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.r;
import com.google.android.exoplayer2.util.x;
import defpackage.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class DrmInitData implements Comparator<SchemeData>, Parcelable {
    public static final Parcelable.Creator<DrmInitData> CREATOR = new r(16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SchemeData[] f17167a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f17168c;

    public DrmInitData(Parcel parcel) {
        this.f17168c = parcel.readString();
        SchemeData[] schemeDataArr = (SchemeData[]) parcel.createTypedArray(SchemeData.CREATOR);
        int i2 = x.f19759a;
        this.f17167a = schemeDataArr;
        int length = schemeDataArr.length;
    }

    public final DrmInitData a(String str) {
        return x.a(this.f17168c, str) ? this : new DrmInitData(str, false, this.f17167a);
    }

    @Override // java.util.Comparator
    public final int compare(SchemeData schemeData, SchemeData schemeData2) {
        SchemeData schemeData3 = schemeData;
        SchemeData schemeData4 = schemeData2;
        UUID uuid = com.google.android.exoplayer2.h.f17823a;
        if (uuid.equals(schemeData3.b)) {
            return uuid.equals(schemeData4.b) ? 0 : 1;
        }
        return schemeData3.b.compareTo(schemeData4.b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && DrmInitData.class == obj.getClass()) {
            DrmInitData drmInitData = (DrmInitData) obj;
            if (x.a(this.f17168c, drmInitData.f17168c) && Arrays.equals(this.f17167a, drmInitData.f17167a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.b == 0) {
            String str = this.f17168c;
            this.b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.f17167a);
        }
        return this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f17168c);
        parcel.writeTypedArray(this.f17167a, 0);
    }

    public DrmInitData(SchemeData... schemeDataArr) {
        this(null, true, schemeDataArr);
    }

    public DrmInitData(String str, boolean z, SchemeData... schemeDataArr) {
        this.f17168c = str;
        schemeDataArr = z ? (SchemeData[]) schemeDataArr.clone() : schemeDataArr;
        this.f17167a = schemeDataArr;
        int length = schemeDataArr.length;
        Arrays.sort(schemeDataArr, this);
    }

    public DrmInitData(String str, ArrayList arrayList) {
        this(str, false, (SchemeData[]) arrayList.toArray(new SchemeData[0]));
    }

    public static final class SchemeData implements Parcelable {
        public static final Parcelable.Creator<SchemeData> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f17169a;
        public final UUID b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f17170c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f17171d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f17172e;

        public SchemeData(Parcel parcel) {
            this.b = new UUID(parcel.readLong(), parcel.readLong());
            this.f17170c = parcel.readString();
            String string = parcel.readString();
            int i2 = x.f19759a;
            this.f17171d = string;
            this.f17172e = parcel.createByteArray();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof SchemeData)) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            SchemeData schemeData = (SchemeData) obj;
            return x.a(this.f17170c, schemeData.f17170c) && x.a(this.f17171d, schemeData.f17171d) && x.a(this.b, schemeData.b) && Arrays.equals(this.f17172e, schemeData.f17172e);
        }

        public final int hashCode() {
            if (this.f17169a == 0) {
                int iHashCode = this.b.hashCode() * 31;
                String str = this.f17170c;
                this.f17169a = Arrays.hashCode(this.f17172e) + w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f17171d);
            }
            return this.f17169a;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            UUID uuid = this.b;
            parcel.writeLong(uuid.getMostSignificantBits());
            parcel.writeLong(uuid.getLeastSignificantBits());
            parcel.writeString(this.f17170c);
            parcel.writeString(this.f17171d);
            parcel.writeByteArray(this.f17172e);
        }

        public SchemeData(UUID uuid, String str, String str2, byte[] bArr) {
            uuid.getClass();
            this.b = uuid;
            this.f17170c = str;
            str2.getClass();
            this.f17171d = str2;
            this.f17172e = bArr;
        }
    }
}
