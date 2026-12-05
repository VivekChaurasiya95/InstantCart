package com.google.mlkit.genai.prompt.java;

import androidx.concurrent.futures.j;
import androidx.concurrent.futures.k;
import com.google.mlkit.genai.prompt.Caches;
import com.google.mlkit.genai.prompt.CreateCachedContextRequest;
import com.google.mlkit.genai.prompt.GenerativeModel;
import in.swiggy.android.network.interceptors.v;
import java.util.concurrent.ExecutorService;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
public final class zzm extends CachesFutures {

    @NotNull
    private final GenerativeModel zza;

    @NotNull
    private final Caches zzb;

    @NotNull
    private final d0 zzc;

    @NotNull
    private final ExecutorService zzd;

    public zzm(@NotNull GenerativeModel generativeModel) {
        generativeModel.getClass();
        this.zza = generativeModel;
        this.zzb = generativeModel.getCaches();
        this.zzc = n.a(new a1(generativeModel.zzf()));
        this.zzd = generativeModel.zzf();
    }

    public static final Object zzb(zzm zzmVar, CreateCachedContextRequest createCachedContextRequest, j jVar) {
        jVar.getClass();
        final u1 u1VarW = n.w(zzmVar.zzc, null, null, new zzi(jVar, zzmVar, createCachedContextRequest, null), 3);
        jVar.a(new Runnable() { // from class: com.google.mlkit.genai.prompt.java.zzc
            @Override // java.lang.Runnable
            public final void run() {
                u1VarW.e(null);
            }
        }, zzmVar.zzd);
        return CLConstants.CRED_SUB_TYPE_MANDATE_CREATE;
    }

    public static final Object zzc(zzm zzmVar, String str, j jVar) {
        jVar.getClass();
        final u1 u1VarW = n.w(zzmVar.zzc, null, null, new zzj(jVar, zzmVar, str, null), 3);
        jVar.a(new Runnable() { // from class: com.google.mlkit.genai.prompt.java.zzg
            @Override // java.lang.Runnable
            public final void run() {
                u1VarW.e(null);
            }
        }, zzmVar.zzd);
        return "delete";
    }

    public static final Object zzd(zzm zzmVar, String str, j jVar) {
        jVar.getClass();
        final u1 u1VarW = n.w(zzmVar.zzc, null, null, new zzk(jVar, zzmVar, str, null), 3);
        jVar.a(new Runnable() { // from class: com.google.mlkit.genai.prompt.java.zzf
            @Override // java.lang.Runnable
            public final void run() {
                u1VarW.e(null);
            }
        }, zzmVar.zzd);
        return "get";
    }

    public static final Object zze(zzm zzmVar, j jVar) {
        jVar.getClass();
        final u1 u1VarW = n.w(zzmVar.zzc, null, null, new zzl(jVar, zzmVar, null), 3);
        jVar.a(new Runnable() { // from class: com.google.mlkit.genai.prompt.java.zzh
            @Override // java.lang.Runnable
            public final void run() {
                u1VarW.e(null);
            }
        }, zzmVar.zzd);
        return "list";
    }

    @Override // com.google.mlkit.genai.prompt.java.CachesFutures
    @NotNull
    public final com.google.common.util.concurrent.j create(@NotNull final CreateCachedContextRequest createCachedContextRequest) {
        createCachedContextRequest.getClass();
        return v.p(new k() { // from class: com.google.mlkit.genai.prompt.java.zza
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(j jVar) {
                return zzm.zzb(this.zza, createCachedContextRequest, jVar);
            }
        });
    }

    @Override // com.google.mlkit.genai.prompt.java.CachesFutures
    @NotNull
    public final com.google.common.util.concurrent.j delete(@NotNull final String str) {
        str.getClass();
        return v.p(new k() { // from class: com.google.mlkit.genai.prompt.java.zze
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(j jVar) {
                return zzm.zzc(this.zza, str, jVar);
            }
        });
    }

    @Override // com.google.mlkit.genai.prompt.java.CachesFutures
    @NotNull
    public final com.google.common.util.concurrent.j get(@NotNull final String str) {
        str.getClass();
        return v.p(new k() { // from class: com.google.mlkit.genai.prompt.java.zzb
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(j jVar) {
                return zzm.zzd(this.zza, str, jVar);
            }
        });
    }

    @Override // com.google.mlkit.genai.prompt.java.CachesFutures
    @NotNull
    public final com.google.common.util.concurrent.j list() {
        return v.p(new k() { // from class: com.google.mlkit.genai.prompt.java.zzd
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(j jVar) {
                return zzm.zze(this.zza, jVar);
            }
        });
    }
}
