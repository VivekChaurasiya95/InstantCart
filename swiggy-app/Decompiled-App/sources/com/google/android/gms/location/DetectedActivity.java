package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class DetectedActivity extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<DetectedActivity> CREATOR = new com.google.android.gms.identity.intents.model.b(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21099a;
    public int b;

    public final boolean equals(Object obj) {
        if (obj instanceof DetectedActivity) {
            DetectedActivity detectedActivity = (DetectedActivity) obj;
            if (this.f21099a == detectedActivity.f21099a && this.b == detectedActivity.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21099a), Integer.valueOf(this.b)});
    }

    public final String toString() {
        String string;
        int i2 = this.f21099a;
        if (i2 > 22 || i2 < 0) {
            i2 = 4;
        }
        if (i2 == 0) {
            string = "IN_VEHICLE";
        } else if (i2 == 1) {
            string = "ON_BICYCLE";
        } else if (i2 == 2) {
            string = "ON_FOOT";
        } else if (i2 == 3) {
            string = "STILL";
        } else if (i2 == 4) {
            string = "UNKNOWN";
        } else if (i2 == 5) {
            string = "TILTING";
        } else if (i2 == 7) {
            string = "WALKING";
        } else if (i2 == 8) {
            string = "RUNNING";
        } else if (i2 != 16) {
            string = i2 != 17 ? Integer.toString(i2) : "IN_RAIL_VEHICLE";
        } else {
            string = "IN_ROAD_VEHICLE";
        }
        return androidx.compose.ui.unit.a.j(this.b, "DetectedActivity [type=", string, ", confidence=", "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        c0.i(parcel);
        int iE1 = x.e1(20293, parcel);
        int i3 = this.f21099a;
        x.d1(parcel, 1, 4);
        parcel.writeInt(i3);
        int i4 = this.b;
        x.d1(parcel, 2, 4);
        parcel.writeInt(i4);
        x.f1(iE1, parcel);
    }
}
