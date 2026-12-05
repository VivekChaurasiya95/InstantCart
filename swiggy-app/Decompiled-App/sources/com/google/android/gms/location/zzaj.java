package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.c0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.w;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaj extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzaj> CREATOR = new com.google.android.gms.identity.intents.model.b(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f21157a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21158c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21159d;

    public zzaj(int i2, int i3, int i4, int i5) {
        c0.l(i2 >= 0 && i2 <= 23, "Start hour must be in range [0, 23].");
        c0.l(i3 >= 0 && i3 <= 59, "Start minute must be in range [0, 59].");
        c0.l(i4 >= 0 && i4 <= 23, "End hour must be in range [0, 23].");
        c0.l(i5 >= 0 && i5 <= 59, "End minute must be in range [0, 59].");
        c0.l(((i2 + i3) + i4) + i5 > 0, "Parameters can't be all 0.");
        this.f21157a = i2;
        this.b = i3;
        this.f21158c = i4;
        this.f21159d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaj)) {
            return false;
        }
        zzaj zzajVar = (zzaj) obj;
        return this.f21157a == zzajVar.f21157a && this.b == zzajVar.b && this.f21158c == zzajVar.f21158c && this.f21159d == zzajVar.f21159d;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21157a), Integer.valueOf(this.b), Integer.valueOf(this.f21158c), Integer.valueOf(this.f21159d)});
    }

    public final String toString() {
        return androidx.compose.ui.unit.a.h(this.f21158c, this.f21159d, ", endMinute=", "]", w.u("UserPreferredSleepWindow [startHour=", ", startMinute=", this.f21157a, this.b, ", endHour="));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        c0.i(parcel);
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f21157a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f21158c);
        x.d1(parcel, 4, 4);
        parcel.writeInt(this.f21159d);
        x.f1(iE1, parcel);
    }
}
