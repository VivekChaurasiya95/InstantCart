package com.google.android.gms.internal.gtm;

import com.google.android.gms.internal.gtm.zztk;
import com.google.android.gms.internal.gtm.zztl;
import com.google.gson.internal.c;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class zztk<MessageType extends zztl<MessageType, BuilderType>, BuilderType extends zztk<MessageType, BuilderType>> implements zzzf {
    @Override // 
    public abstract zztk zzv();

    public abstract zztk zzw(zztl zztlVar);

    @Override // com.google.android.gms.internal.gtm.zzzf
    public final /* bridge */ /* synthetic */ zzzf zzx(zzzg zzzgVar) {
        if (zzax().getClass().isInstance(zzzgVar)) {
            return zzw((zztl) zzzgVar);
        }
        c.t("mergeFrom(MessageLite) can only merge messages of the same type.");
        return null;
    }

    @Override // com.google.android.gms.internal.gtm.zzzf
    public /* bridge */ /* synthetic */ zzzf zzy(zzuj zzujVar, zzxf zzxfVar) throws IOException {
        throw null;
    }
}
