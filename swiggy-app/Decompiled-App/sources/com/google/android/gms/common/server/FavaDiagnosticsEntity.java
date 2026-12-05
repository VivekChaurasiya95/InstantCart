package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.moduleinstall.b;

/* JADX INFO: loaded from: classes4.dex */
public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new b(5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20849a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f20850c;

    public FavaDiagnosticsEntity(int i2, String str, int i3) {
        this.f20849a = i2;
        this.b = str;
        this.f20850c = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20849a);
        x.Y0(parcel, 2, this.b, false);
        x.d1(parcel, 3, 4);
        parcel.writeInt(this.f20850c);
        x.f1(iE1, parcel);
    }
}
