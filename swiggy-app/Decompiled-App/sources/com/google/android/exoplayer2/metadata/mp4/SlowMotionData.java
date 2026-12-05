package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.c;
import com.google.android.exoplayer2.util.x;
import defpackage.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class SlowMotionData implements Metadata.Entry {
    public static final Parcelable.Creator<SlowMotionData> CREATOR = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f18021a;

    public static final class Segment implements Parcelable {
        public static final Parcelable.Creator<Segment> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f18022a;
        public final long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f18023c;

        public Segment(int i2, long j2, long j3) {
            c.e(j2 < j3);
            this.f18022a = j2;
            this.b = j3;
            this.f18023c = i2;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && Segment.class == obj.getClass()) {
                Segment segment = (Segment) obj;
                if (this.f18022a == segment.f18022a && this.b == segment.b && this.f18023c == segment.f18023c) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Long.valueOf(this.f18022a), Long.valueOf(this.b), Integer.valueOf(this.f18023c)});
        }

        public final String toString() {
            int i2 = x.f19759a;
            Locale locale = Locale.US;
            StringBuilder sbS = w.s(this.f18022a, "Segment: startTimeMs=", ", endTimeMs=");
            sbS.append(this.b);
            sbS.append(", speedDivisor=");
            sbS.append(this.f18023c);
            return sbS.toString();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i2) {
            parcel.writeLong(this.f18022a);
            parcel.writeLong(this.b);
            parcel.writeInt(this.f18023c);
        }
    }

    public SlowMotionData(ArrayList arrayList) {
        this.f18021a = arrayList;
        boolean z = false;
        if (!arrayList.isEmpty()) {
            long j2 = ((Segment) arrayList.get(0)).b;
            for (int i2 = 1; i2 < arrayList.size(); i2++) {
                if (((Segment) arrayList.get(i2)).f18022a < j2) {
                    z = true;
                    break;
                }
                j2 = ((Segment) arrayList.get(i2)).b;
            }
        }
        c.e(!z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SlowMotionData.class != obj.getClass()) {
            return false;
        }
        return this.f18021a.equals(((SlowMotionData) obj).f18021a);
    }

    public final int hashCode() {
        return this.f18021a.hashCode();
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f18021a);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 21);
        sb.append("SlowMotion: segments=");
        sb.append(strValueOf);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        parcel.writeList(this.f18021a);
    }
}
