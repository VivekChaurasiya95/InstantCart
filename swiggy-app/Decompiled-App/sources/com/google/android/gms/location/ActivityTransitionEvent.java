package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTransitionEvent extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionEvent> CREATOR = new com.google.android.gms.identity.intents.model.b(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21084a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f21085c;

    public ActivityTransitionEvent(int i2, int i3, long j2) {
        boolean z = false;
        if (i3 >= 0 && i3 <= 1) {
            z = true;
        }
        c0.b(z, "Transition type " + i3 + " is not valid.");
        this.f21084a = i2;
        this.b = i3;
        this.f21085c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransitionEvent)) {
            return false;
        }
        ActivityTransitionEvent activityTransitionEvent = (ActivityTransitionEvent) obj;
        return this.f21084a == activityTransitionEvent.f21084a && this.b == activityTransitionEvent.b && this.f21085c == activityTransitionEvent.f21085c;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21084a), Integer.valueOf(this.b), Long.valueOf(this.f21085c)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ActivityType " + this.f21084a);
        sb.append(" ");
        sb.append("TransitionType " + this.b);
        sb.append(" ");
        sb.append("ElapsedRealTimeNanos " + this.f21085c);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        c0.i(parcel);
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f21084a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.d1(parcel, 3, 8);
        parcel.writeLong(this.f21085c);
        x.f1(iE1, parcel);
    }
}
