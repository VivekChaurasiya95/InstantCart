package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.common.DownloadCallback;
import com.google.mlkit.genai.common.GenAiException;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.e;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.s;
import kotlinx.coroutines.t;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Instrumented
public final class zzpx {

    @NotNull
    private final zzamc zza;

    @NotNull
    private final List zzb;

    @NotNull
    private final Map zzc;

    public zzpx(@NotNull zzamc zzamcVar, @NotNull List list) {
        zzamcVar.getClass();
        list.getClass();
        this.zza = zzamcVar;
        this.zzb = list;
        this.zzc = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0084  */
    /* JADX WARN: Code duplicated, block: B:27:0x0098  */
    /* JADX WARN: Code duplicated, block: B:28:0x009b  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0098 -> B:32:0x00b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ad -> B:31:0x00ae). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static java.lang.Object zzc(com.google.android.gms.internal.mlkit_genai_prompt.zzpx r10, kotlin.coroutines.d r11) {
        /*
            Method dump skipped, instruction units count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.mlkit_genai_prompt.zzpx.zzc(com.google.android.gms.internal.mlkit_genai_prompt.zzpx, kotlin.coroutines.d):java.lang.Object");
    }

    public static Object zzd(zzpx zzpxVar, DownloadCallback downloadCallback, d dVar) throws Throwable {
        Object objK = n.k(new zzpu(zzpxVar, downloadCallback, null), dVar);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object zzj(zzamc zzamcVar, DownloadCallback downloadCallback, boolean z, s sVar, Function0 function0, d dVar) {
        zzpv zzpvVar;
        Function0 function1;
        zzamc zzamcVar2;
        DownloadCallback downloadCallback2;
        s sVar2;
        Function0 function2;
        if (dVar instanceof zzpv) {
            zzpvVar = (zzpv) dVar;
            int i2 = zzpvVar.zzg;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zzpvVar.zzg = i2 - Integer.MIN_VALUE;
            } else {
                zzpvVar = new zzpv(this, dVar);
            }
        } else {
            zzpvVar = new zzpv(this, dVar);
        }
        zzpv zzpvVar2 = zzpvVar;
        Object obj = zzpvVar2.zze;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = zzpvVar2.zzg;
        if (i3 == 0) {
            l.b(obj);
            try {
                function1 = function0;
                try {
                    DownloadCallback zzpwVar = new zzpw(z, downloadCallback, sVar, this, zzamcVar, function1);
                    zzpvVar2.zza = zzamcVar;
                    zzpvVar2.zzb = downloadCallback;
                    zzpvVar2.zzc = sVar;
                    function1 = function0;
                    zzpvVar2.zzd = function1;
                    zzpvVar2.zzg = 1;
                    if (zzamcVar.zzA(zzpwVar, zzpvVar2) == obj2) {
                        return obj2;
                    }
                } catch (GenAiException e2) {
                    e = e2;
                    zzamcVar2 = zzamcVar;
                    downloadCallback2 = downloadCallback;
                    sVar2 = sVar;
                    function2 = function1;
                    zzk(zzamcVar2, e, downloadCallback2);
                    if (sVar2 != null) {
                        ((t) sVar2).i0(e);
                    }
                    function2.invoke();
                }
            } catch (GenAiException e3) {
                e = e3;
                function1 = function0;
            }
        } else {
            if (i3 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            function2 = (Function0) zzpvVar2.zzd;
            s sVar3 = (s) zzpvVar2.zzc;
            DownloadCallback downloadCallback3 = (DownloadCallback) zzpvVar2.zzb;
            zzamcVar2 = (zzamc) zzpvVar2.zza;
            try {
                l.b(obj);
            } catch (GenAiException e4) {
                e = e4;
                sVar2 = sVar3;
                downloadCallback2 = downloadCallback3;
                zzk(zzamcVar2, e, downloadCallback2);
                if (sVar2 != null) {
                    ((t) sVar2).i0(e);
                }
                function2.invoke();
            }
        }
        return Unit.f87273a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzk(zzamc zzamcVar, GenAiException genAiException, DownloadCallback downloadCallback) {
        this.zzc.put(zzamcVar, Boolean.TRUE);
        Objects.toString(zzamcVar);
        LogInstrumentation.w("DownloadManager", "Failed to download feature: ".concat(String.valueOf(zzamcVar)), genAiException);
        if (Intrinsics.e(zzamcVar, this.zza)) {
            downloadCallback.onDownloadFailed(genAiException);
        }
    }

    public final boolean zzi(@NotNull zzamc zzamcVar) {
        zzamcVar.getClass();
        return Intrinsics.e(this.zzc.get(zzamcVar), Boolean.TRUE);
    }
}
