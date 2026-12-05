package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityRecognitionResult extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityRecognitionResult> CREATOR = new com.google.android.gms.identity.intents.model.b(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f21079a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f21080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f21081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Bundle f21082e;

    public static boolean a(Bundle bundle, Bundle bundle2) {
        int length;
        if (bundle == null) {
            return bundle2 == null;
        }
        if (bundle2 == null || bundle.size() != bundle2.size()) {
            return false;
        }
        for (String str : bundle.keySet()) {
            if (!bundle2.containsKey(str)) {
                return false;
            }
            Object obj = bundle.get(str);
            Object obj2 = bundle2.get(str);
            if (obj == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (obj instanceof Bundle) {
                if (!a(bundle.getBundle(str), bundle2.getBundle(str))) {
                    return false;
                }
            } else {
                if (obj.getClass().isArray()) {
                    if (obj2 != null && obj2.getClass().isArray() && (length = Array.getLength(obj)) == Array.getLength(obj2)) {
                        for (int i2 = 0; i2 < length; i2++) {
                            if (com.facebook.appevents.j.t(Array.get(obj, i2), Array.get(obj2, i2))) {
                            }
                        }
                    }
                    return false;
                }
                if (!obj.equals(obj2)) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ActivityRecognitionResult activityRecognitionResult = (ActivityRecognitionResult) obj;
        return this.b == activityRecognitionResult.b && this.f21080c == activityRecognitionResult.f21080c && this.f21081d == activityRecognitionResult.f21081d && com.facebook.appevents.j.t(this.f21079a, activityRecognitionResult.f21079a) && a(this.f21082e, activityRecognitionResult.f21082e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.b), Long.valueOf(this.f21080c), Integer.valueOf(this.f21081d), this.f21079a, this.f21082e});
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f21079a);
        return androidx.compose.ui.unit.a.k(this.f21080c, ", elapsedRealtimeMillis=", "]", androidx.compose.ui.unit.a.o(this.b, "ActivityRecognitionResult [probableActivities=", strValueOf, ", timeMillis="));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.c1(parcel, 1, this.f21079a, false);
        long j2 = this.b;
        x.d1(parcel, 2, 8);
        parcel.writeLong(j2);
        long j3 = this.f21080c;
        x.d1(parcel, 3, 8);
        parcel.writeLong(j3);
        int i3 = this.f21081d;
        x.d1(parcel, 4, 4);
        parcel.writeInt(i3);
        x.O0(parcel, 5, this.f21082e, false);
        x.f1(iE1, parcel);
    }
}
