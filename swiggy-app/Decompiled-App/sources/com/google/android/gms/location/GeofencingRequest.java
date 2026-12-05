package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class GeofencingRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GeofencingRequest> CREATOR = new com.google.android.gms.identity.intents.model.a(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f21100a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f21102d;

    public GeofencingRequest(int i2, String str, String str2, List list) {
        this.f21100a = list;
        this.b = i2;
        this.f21101c = str;
        this.f21102d = str2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GeofencingRequest[geofences=");
        sb.append(this.f21100a);
        sb.append(", initialTrigger=");
        sb.append(this.b);
        sb.append(", tag=");
        sb.append(this.f21101c);
        sb.append(", attributionTag=");
        return androidx.camera.camera2.internal.l.v(sb, this.f21102d, "]");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.c1(parcel, 1, this.f21100a, false);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.Y0(parcel, 3, this.f21101c, false);
        x.Y0(parcel, 4, this.f21102d, false);
        x.f1(iE1, parcel);
    }
}
