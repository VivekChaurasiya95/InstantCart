package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.coroutines.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class zzpm {

    @NotNull
    public static final zzpl zza = new zzpl(null);
    private static volatile zzpm zzb;

    @NotNull
    private final zzpb zzc;

    public /* synthetic */ zzpm(zzpb zzpbVar, DefaultConstructorMarker defaultConstructorMarker) {
        this.zzc = zzpbVar;
    }

    public static /* synthetic */ Object zzb(zzpm zzpmVar, Context context, zzpn zzpnVar, d dVar) throws Throwable {
        return zzpmVar.zzc.zzt(context, zzpnVar.zza(), dVar);
    }

    public static /* synthetic */ Object zzc(zzpm zzpmVar, Context context, zzpn zzpnVar, d dVar) {
        zzpb zzpbVar = zzpmVar.zzc;
        return n.D(zzpbVar.zzh.getCoroutineContext(), new zzop(zzpnVar, zzpbVar, context, null), dVar);
    }

    public static /* synthetic */ Object zzd(zzpm zzpmVar, Context context, String str, String str2, d dVar) throws Throwable {
        if (StringsKt.T(str)) {
            LogInstrumentation.w("ExplicitCacheManager", "Cache name is blank. Will not open cache for writing.");
            return null;
        }
        if (StringsKt.T(str2)) {
            androidx.compose.ui.unit.a.v("Prompt prefix is blank for cache name: ", str, ". Will not open cache for writing.", "ExplicitCacheManager");
            return null;
        }
        zzpn zzpnVar = new zzpn(str, zzpc.zza(), str2);
        zzpb zzpbVar = zzpmVar.zzc;
        return n.D(zzpbVar.zzh.getCoroutineContext(), new zzor(zzpnVar, zzpbVar, context, null, null), dVar);
    }

    public static /* synthetic */ Object zze(zzpm zzpmVar, Context context, String str, d dVar) {
        return zzpb.zzn(zzpmVar.zzc, context, str, dVar);
    }

    public static /* synthetic */ Object zzf(zzpm zzpmVar, Context context, d dVar) {
        return zzpmVar.zzc.zzw(context, new zzot(null), dVar);
    }
}
