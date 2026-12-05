package com.google.android.exoplayer2.source.hls;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class HlsTrackMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<HlsTrackMetadataEntry> CREATOR = new com.google.android.exoplayer2.offline.b(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18429a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f18430c;

    public HlsTrackMetadataEntry(Parcel parcel) {
        this.f18429a = parcel.readString();
        this.b = parcel.readString();
        int i2 = parcel.readInt();
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add((VariantInfo) parcel.readParcelable(VariantInfo.class.getClassLoader()));
        }
        this.f18430c = Collections.unmodifiableList(arrayList);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && HlsTrackMetadataEntry.class == obj.getClass()) {
            HlsTrackMetadataEntry hlsTrackMetadataEntry = (HlsTrackMetadataEntry) obj;
            if (TextUtils.equals(this.f18429a, hlsTrackMetadataEntry.f18429a) && TextUtils.equals(this.b, hlsTrackMetadataEntry.b) && this.f18430c.equals(hlsTrackMetadataEntry.f18430c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f18429a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.b;
        return this.f18430c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String string;
        String str = this.f18429a;
        if (str != null) {
            int iB = com.appsflyer.internal.k.b(5, str);
            String str2 = this.b;
            StringBuilder sb = new StringBuilder(com.appsflyer.internal.k.b(iB, str2));
            sb.append(" [");
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            sb.append("]");
            string = sb.toString();
        } else {
            string = "";
        }
        return string.length() != 0 ? "HlsTrackMetadataEntry".concat(string) : new String("HlsTrackMetadataEntry");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeString(this.f18429a);
        parcel.writeString(this.b);
        List list = this.f18430c;
        int size = list.size();
        parcel.writeInt(size);
        for (int i3 = 0; i3 < size; i3++) {
            parcel.writeParcelable((Parcelable) list.get(i3), 0);
        }
    }

    public static final class VariantInfo implements Parcelable {
        public static final Parcelable.Creator<VariantInfo> CREATOR = new s();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f18431a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f18432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f18433d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f18434e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f18435f;

        public VariantInfo(Parcel parcel) {
            this.f18431a = parcel.readInt();
            this.b = parcel.readInt();
            this.f18432c = parcel.readString();
            this.f18433d = parcel.readString();
            this.f18434e = parcel.readString();
            this.f18435f = parcel.readString();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && VariantInfo.class == obj.getClass()) {
                VariantInfo variantInfo = (VariantInfo) obj;
                if (this.f18431a == variantInfo.f18431a && this.b == variantInfo.b && TextUtils.equals(this.f18432c, variantInfo.f18432c) && TextUtils.equals(this.f18433d, variantInfo.f18433d) && TextUtils.equals(this.f18434e, variantInfo.f18434e) && TextUtils.equals(this.f18435f, variantInfo.f18435f)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i2 = ((this.f18431a * 31) + this.b) * 31;
            String str = this.f18432c;
            int iHashCode = (i2 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f18433d;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f18434e;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f18435f;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeInt(this.f18431a);
            parcel.writeInt(this.b);
            parcel.writeString(this.f18432c);
            parcel.writeString(this.f18433d);
            parcel.writeString(this.f18434e);
            parcel.writeString(this.f18435f);
        }

        public VariantInfo(String str, String str2, int i2, int i3, String str3, String str4) {
            this.f18431a = i2;
            this.b = i3;
            this.f18432c = str;
            this.f18433d = str2;
            this.f18434e = str3;
            this.f18435f = str4;
        }
    }

    public HlsTrackMetadataEntry(String str, String str2, List list) {
        this.f18429a = str;
        this.b = str2;
        this.f18430c = Collections.unmodifiableList(new ArrayList(list));
    }
}
