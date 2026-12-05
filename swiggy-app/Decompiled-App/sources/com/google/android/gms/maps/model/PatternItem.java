package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public class PatternItem extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PatternItem> CREATOR = new com.google.android.gms.identity.intents.model.b(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21248a;
    public final Float b;

    public PatternItem(int i2, Float f2) {
        boolean z = true;
        if (i2 != 1 && (f2 == null || f2.floatValue() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) {
            z = false;
        }
        c0.b(z, "Invalid PatternItem: type=" + i2 + " length=" + f2);
        this.f21248a = i2;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PatternItem)) {
            return false;
        }
        PatternItem patternItem = (PatternItem) obj;
        return this.f21248a == patternItem.f21248a && com.facebook.appevents.j.t(this.b, patternItem.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21248a), this.b});
    }

    public String toString() {
        return "[PatternItem: type=" + this.f21248a + " length=" + this.b + "]";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.f21248a);
        x.S0(parcel, 3, this.b);
        x.f1(iE1, parcel);
    }
}
