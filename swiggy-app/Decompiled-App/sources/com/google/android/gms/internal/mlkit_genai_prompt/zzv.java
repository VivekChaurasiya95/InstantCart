package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.internal.x;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class zzv extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzv> CREATOR = new zzw();
    private final zzki zza;

    public zzv(List list) {
        this.zza = zzki.zzk(list);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        zzki zzkiVar = this.zza;
        int iE1 = x.e1(20293, parcel);
        x.c1(parcel, 1, zzkiVar, false);
        x.f1(iE1, parcel);
    }

    public final zzki zza() {
        return this.zza;
    }
}
