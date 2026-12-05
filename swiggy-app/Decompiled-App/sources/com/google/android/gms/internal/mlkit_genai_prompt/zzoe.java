package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.common.util.concurrent.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class zzoe implements Function1 {
    final /* synthetic */ j zza;

    public zzoe(j jVar) {
        this.zza = jVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        this.zza.cancel(false);
        return Unit.f87273a;
    }
}
