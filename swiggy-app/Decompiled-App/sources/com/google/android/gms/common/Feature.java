package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.payu.threeDS2.constants.LoggingConstants;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Feature extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Feature> CREATOR = new androidx.databinding.o(18);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20572a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f20573c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f20574d;

    public Feature(int i2, long j2, String str, boolean z) {
        this.f20572a = str;
        this.b = i2;
        this.f20573c = j2;
        this.f20574d = z;
    }

    public final long a() {
        long j2 = this.f20573c;
        return j2 == -1 ? this.b : j2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Feature) {
            Feature feature = (Feature) obj;
            if (com.facebook.appevents.j.t(this.f20572a, feature.f20572a) && a() == feature.a() && this.f20574d == feature.f20574d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20572a, Long.valueOf(a()), Boolean.valueOf(this.f20574d)});
    }

    public final String toString() {
        in.swiggy.android.mndutils.m mVar = new in.swiggy.android.mndutils.m(this);
        mVar.l(this.f20572a, "name");
        mVar.l(Long.valueOf(a()), LoggingConstants.VERSION_KEY);
        mVar.l(Boolean.valueOf(this.f20574d), "is_fully_rolled_out");
        return mVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.Y0(parcel, 1, this.f20572a, false);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        long jA = a();
        x.d1(parcel, 3, 8);
        parcel.writeLong(jA);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f20574d ? 1 : 0);
        x.f1(iE1, parcel);
    }

    public Feature(String str, long j2) {
        this(-1, j2, str, false);
    }
}
