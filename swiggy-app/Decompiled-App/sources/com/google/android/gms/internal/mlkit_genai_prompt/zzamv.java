package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.common.sdkinternal.LazyInstanceMap;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* JADX INFO: loaded from: classes.dex */
final class zzamv extends LazyInstanceMap {
    public /* synthetic */ zzamv(zzamw zzamwVar) {
    }

    @Override // com.google.mlkit.common.sdkinternal.LazyInstanceMap
    public final /* bridge */ /* synthetic */ Object create(Object obj) {
        zzamj zzamjVar = (zzamj) obj;
        MlKitContext mlKitContext = MlKitContext.getInstance();
        return new zzamo(mlKitContext.getApplicationContext(), (SharedPrefManager) mlKitContext.get(SharedPrefManager.class), new zzamk(MlKitContext.getInstance().getApplicationContext(), zzamjVar), zzamjVar.zzb());
    }

    private zzamv() {
        throw null;
    }
}
