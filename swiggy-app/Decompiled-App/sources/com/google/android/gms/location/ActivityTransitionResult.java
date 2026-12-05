package com.google.android.gms.location;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ActivityTransitionResult extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ActivityTransitionResult> CREATOR = new com.google.android.gms.identity.intents.model.b(7);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f21090a;
    public final Bundle b;

    public ActivityTransitionResult(ArrayList arrayList, Bundle bundle) {
        this.b = null;
        c0.j(arrayList, "transitionEvents list can't be null.");
        if (!arrayList.isEmpty()) {
            for (int i2 = 1; i2 < arrayList.size(); i2++) {
                c0.a(((ActivityTransitionEvent) arrayList.get(i2)).f21085c >= ((ActivityTransitionEvent) arrayList.get(i2 + (-1))).f21085c);
            }
        }
        this.f21090a = Collections.unmodifiableList(arrayList);
        this.b = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f21090a.equals(((ActivityTransitionResult) obj).f21090a);
    }

    public final int hashCode() {
        return this.f21090a.hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        c0.i(parcel);
        int iE1 = x.e1(20293, parcel);
        x.c1(parcel, 1, this.f21090a, false);
        x.O0(parcel, 2, this.b, false);
        x.f1(iE1, parcel);
    }
}
