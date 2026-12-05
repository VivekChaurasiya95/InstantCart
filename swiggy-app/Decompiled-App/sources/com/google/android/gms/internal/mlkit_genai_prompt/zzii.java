package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import com.google.android.gms.ads.y;

/* JADX INFO: loaded from: classes4.dex */
final class zzii extends zzio {
    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzio
    public final int zza(Context context, zzin zzinVar, boolean z) {
        return (zzinVar.zza.getAuthority().lastIndexOf(64) < 0 || y.o(context, "android.permission.INTERACT_ACROSS_USERS") != 0) ? 3 : 2;
    }
}
