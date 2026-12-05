package com.google.android.gms.internal.time;

import org.apache.commons.io.FilenameUtils;

/* JADX INFO: loaded from: classes4.dex */
public final class zzeo {
    public static /* synthetic */ boolean zza(int i2, zzdh zzdhVar, StringBuilder sb) {
        if (i2 - 1 != 0 || zzdhVar == zzdh.zza) {
            return false;
        }
        sb.append(zzdhVar.zza());
        sb.append(FilenameUtils.EXTENSION_SEPARATOR);
        sb.append(zzdhVar.zzb());
        sb.append(":0");
        return true;
    }
}
