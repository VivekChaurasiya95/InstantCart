package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

/* JADX INFO: loaded from: classes4.dex */
public class ModuleInstallResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallResponse> CREATOR = new a(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20829a;
    public final boolean b;

    public ModuleInstallResponse(int i2, boolean z) {
        this.f20829a = i2;
        this.b = z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20829a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        x.f1(iE1, parcel);
    }
}
