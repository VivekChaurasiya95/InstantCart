package com.google.android.gms.internal.mlkit_genai_prompt;

import android.os.ParcelFileDescriptor;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zzry {

    @NotNull
    private final String zza;
    private final ParcelFileDescriptor zzb;
    private final ParcelFileDescriptor zzc;

    public /* synthetic */ zzry(String str, ParcelFileDescriptor parcelFileDescriptor, ParcelFileDescriptor parcelFileDescriptor2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        str.getClass();
        this.zza = str;
        this.zzb = (i2 & 2) != 0 ? null : parcelFileDescriptor;
        this.zzc = (i2 & 4) != 0 ? null : parcelFileDescriptor2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzry)) {
            return false;
        }
        zzry zzryVar = (zzry) obj;
        return Intrinsics.e(this.zza, zzryVar.zza) && Intrinsics.e(this.zzb, zzryVar.zzb) && Intrinsics.e(this.zzc, zzryVar.zzc);
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() * 31;
        ParcelFileDescriptor parcelFileDescriptor = this.zzb;
        int iHashCode2 = (iHashCode + (parcelFileDescriptor == null ? 0 : parcelFileDescriptor.hashCode())) * 31;
        ParcelFileDescriptor parcelFileDescriptor2 = this.zzc;
        return iHashCode2 + (parcelFileDescriptor2 != null ? parcelFileDescriptor2.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "PrefixParameters(promptPrefix=" + this.zza + ", fileDescriptorToWrite=" + this.zzb + ", fileDescriptorToRead=" + this.zzc + ")";
    }

    public final ParcelFileDescriptor zza() {
        return this.zzc;
    }

    public final ParcelFileDescriptor zzb() {
        return this.zzb;
    }

    @NotNull
    public final String zzc() {
        return this.zza;
    }
}
