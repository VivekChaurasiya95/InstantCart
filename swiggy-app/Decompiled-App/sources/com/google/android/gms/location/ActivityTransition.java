package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.w;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTransition extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransition> CREATOR = new com.google.android.gms.identity.intents.model.a(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21083a;
    public final int b;

    public ActivityTransition(int i2, int i3) {
        this.f21083a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActivityTransition)) {
            return false;
        }
        ActivityTransition activityTransition = (ActivityTransition) obj;
        return this.f21083a == activityTransition.f21083a && this.b == activityTransition.b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21083a), Integer.valueOf(this.b)});
    }

    public final String toString() {
        return w.l("ActivityTransition [mActivityType=", ", mTransitionType=", this.f21083a, this.b, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        c0.i(parcel);
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f21083a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.f1(iE1, parcel);
    }
}
