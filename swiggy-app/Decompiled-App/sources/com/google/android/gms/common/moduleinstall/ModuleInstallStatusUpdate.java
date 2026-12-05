package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.gson.internal.c;

/* JADX INFO: loaded from: classes4.dex */
public class ModuleInstallStatusUpdate extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallStatusUpdate> CREATOR = new b(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f20830a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Long f20831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Long f20832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f20833e;

    public ModuleInstallStatusUpdate(int i2, int i3, Long l2, Long l3, int i4) {
        this.f20830a = i2;
        this.b = i3;
        this.f20831c = l2;
        this.f20832d = l3;
        this.f20833e = i4;
        if (l2 == null || l3 == null || l3.longValue() == 0 || l3.longValue() != 0) {
            return;
        }
        c.t("Given Long is zero");
        throw null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iE1 = x.e1(20293, parcel);
        x.d1(parcel, 1, 4);
        parcel.writeInt(this.f20830a);
        x.d1(parcel, 2, 4);
        parcel.writeInt(this.b);
        x.W0(parcel, 3, this.f20831c);
        x.W0(parcel, 4, this.f20832d);
        x.d1(parcel, 5, 4);
        parcel.writeInt(this.f20833e);
        x.f1(iE1, parcel);
    }
}
