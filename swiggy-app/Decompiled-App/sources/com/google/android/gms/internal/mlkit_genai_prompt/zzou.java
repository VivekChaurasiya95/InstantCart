package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.io.IOException;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.k;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzou extends SuspendLambda implements Function2 {
    final /* synthetic */ zzpb zza;
    final /* synthetic */ Context zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzou(zzpb zzpbVar, Context context, d dVar) {
        super(2, dVar);
        this.zza = zzpbVar;
        this.zzb = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new zzou(this.zza, this.zzb, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzou) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        l.b(obj);
        zzpb zzpbVar = this.zza;
        File fileZzb = zzpb.zzb(zzpbVar, this.zzb);
        if (!fileZzb.exists()) {
            return p0.c();
        }
        try {
            String strA = k.a(fileZzb);
            return !StringsKt.T(strA) ? zzpb.zzq(zzpbVar, new JSONArray(strA)) : p0.c();
        } catch (IOException e2) {
            LogInstrumentation.e("CacheFileManager", "Failed to read cache index file.", e2);
            return p0.c();
        } catch (JSONException e3) {
            LogInstrumentation.e("CacheFileManager", "Cache index file is corrupted.", e3);
            fileZzb.delete();
            return p0.c();
        }
    }
}
