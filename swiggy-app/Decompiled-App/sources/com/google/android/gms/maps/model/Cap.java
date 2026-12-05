package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.camera.camera2.internal.l;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public class Cap extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<Cap> CREATOR = new com.google.android.gms.identity.intents.model.a(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21204a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f21205c;

    public Cap(int i2, b bVar, Float f2) {
        boolean z = true;
        boolean z2 = f2 != null && f2.floatValue() > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (i2 == 3) {
            z = bVar != null && z2;
            i2 = 3;
        }
        c0.b(z, "Invalid Cap: type=" + i2 + " bitmapDescriptor=" + bVar + " bitmapRefWidth=" + f2);
        this.f21204a = i2;
        this.b = bVar;
        this.f21205c = f2;
    }

    public final Cap a() {
        int i2 = this.f21204a;
        if (i2 == 0) {
            return new ButtCap();
        }
        if (i2 == 1) {
            return new SquareCap();
        }
        if (i2 == 2) {
            return new RoundCap();
        }
        if (i2 != 3) {
            LogInstrumentation.w("Cap", "Unknown Cap type: " + i2);
            return this;
        }
        b bVar = this.b;
        c0.l(bVar != null, "bitmapDescriptor must not be null");
        Float f2 = this.f21205c;
        c0.l(f2 != null, "bitmapRefWidth must not be null");
        return new CustomCap(bVar, f2.floatValue());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Cap)) {
            return false;
        }
        Cap cap = (Cap) obj;
        return this.f21204a == cap.f21204a && com.facebook.appevents.j.t(this.b, cap.b) && com.facebook.appevents.j.t(this.f21205c, cap.f21205c);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21204a), this.b, this.f21205c});
    }

    public String toString() {
        return l.r(new StringBuilder("[Cap: type="), this.f21204a, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.f21204a);
        b bVar = this.b;
        x.T0(parcel, 3, bVar == null ? null : bVar.f21300a.asBinder());
        x.S0(parcel, 4, this.f21205c);
        x.f1(iE1, parcel);
    }
}
