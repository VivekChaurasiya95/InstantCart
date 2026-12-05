package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.k;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzpa extends SuspendLambda implements Function2 {
    final /* synthetic */ zzpb zza;
    final /* synthetic */ Context zzb;
    final /* synthetic */ Map zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzpa(zzpb zzpbVar, Context context, Map map, d dVar) {
        super(2, dVar);
        this.zza = zzpbVar;
        this.zzb = context;
        this.zzc = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new zzpa(this.zza, this.zzb, this.zzc, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzpa) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        File fileZzb = zzpb.zzb(this.zza, this.zzb);
        JSONArray jSONArray = new JSONArray();
        for (Map.Entry entry : this.zzc.entrySet()) {
            String str = (String) entry.getKey();
            zzpd zzpdVar = (zzpd) entry.getValue();
            if (Intrinsics.e(str, zzpdVar.zza())) {
                jSONArray.put(zzpdVar.zzc());
            } else {
                LogInstrumentation.w("CacheFileManager", androidx.camera.camera2.internal.l.q("IDs in key (", str, ") and value (", zzpdVar.zza(), ") do not match. Ignored."));
            }
        }
        try {
            String string = JSONArrayInstrumentation.toString(jSONArray);
            string.getClass();
            k.b(fileZzb, string);
            return Unit.f87273a;
        } catch (IOException e2) {
            LogInstrumentation.e("CacheFileManager", "Failed to write cache index file.", e2);
            throw e2;
        }
    }
}
