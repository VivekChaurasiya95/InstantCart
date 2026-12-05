package com.google.mlkit.genai.prompt.java;

import androidx.concurrent.futures.j;
import androidx.concurrent.futures.k;
import com.google.mlkit.genai.common.DownloadCallback;
import com.google.mlkit.genai.common.StreamingCallback;
import com.google.mlkit.genai.prompt.GenerateContentRequest;
import com.google.mlkit.genai.prompt.GenerativeModel;
import in.swiggy.android.network.interceptors.v;
import kotlinx.coroutines.a1;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.u1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class zzaf extends GenerativeModelFutures {

    @NotNull
    private final GenerativeModel zza;

    @NotNull
    private final d0 zzb;

    public zzaf(@NotNull GenerativeModel generativeModel) {
        generativeModel.getClass();
        this.zza = generativeModel;
        this.zzb = n.a(new a1(generativeModel.zzf()));
    }

    public static final Object zzb(zzaf zzafVar, j jVar) {
        jVar.getClass();
        final u1 u1VarW = n.w(zzafVar.zzb, null, null, new zzz(jVar, zzafVar, null), 3);
        jVar.a(new Runnable() { // from class: com.google.mlkit.genai.prompt.java.zzo
            @Override // java.lang.Runnable
            public final void run() {
                u1VarW.e(null);
            }
        }, zzafVar.zza.zzf());
        return "checkStatus";
    }

    public static final Object zzc(zzaf zzafVar, GenerateContentRequest generateContentRequest, j jVar) {
        jVar.getClass();
        final u1 u1VarW = n.w(zzafVar.zzb, null, null, new zzaa(jVar, zzafVar, generateContentRequest, null), 3);
        jVar.a(new Runnable() { // from class: com.google.mlkit.genai.prompt.java.zzn
            @Override // java.lang.Runnable
            public final void run() {
                u1VarW.e(null);
            }
        }, zzafVar.zza.zzf());
        return "generateContent";
    }

    public static final Object zzd(zzaf zzafVar, GenerateContentRequest generateContentRequest, StreamingCallback streamingCallback, j jVar) {
        jVar.getClass();
        final u1 u1VarW = n.w(zzafVar.zzb, null, null, new zzab(jVar, zzafVar, generateContentRequest, streamingCallback, null), 3);
        jVar.a(new Runnable() { // from class: com.google.mlkit.genai.prompt.java.zzs
            @Override // java.lang.Runnable
            public final void run() {
                u1VarW.e(null);
            }
        }, zzafVar.zza.zzf());
        return "generateContentStream";
    }

    public static final Object zze(zzaf zzafVar, String str, j jVar) {
        jVar.getClass();
        final u1 u1VarW = n.w(zzafVar.zzb, null, null, new zzac(jVar, zzafVar, str, null), 3);
        jVar.a(new Runnable() { // from class: com.google.mlkit.genai.prompt.java.zzp
            @Override // java.lang.Runnable
            public final void run() {
                u1VarW.e(null);
            }
        }, zzafVar.zza.zzf());
        return "generateContent";
    }

    public static final Object zzf(zzaf zzafVar, String str, StreamingCallback streamingCallback, j jVar) {
        jVar.getClass();
        final u1 u1VarW = n.w(zzafVar.zzb, null, null, new zzad(jVar, zzafVar, str, streamingCallback, null), 3);
        jVar.a(new Runnable() { // from class: com.google.mlkit.genai.prompt.java.zzr
            @Override // java.lang.Runnable
            public final void run() {
                u1VarW.e(null);
            }
        }, zzafVar.zza.zzf());
        return "generateContentStream";
    }

    public static final Object zzg(zzaf zzafVar, j jVar) {
        jVar.getClass();
        final u1 u1VarW = n.w(zzafVar.zzb, null, null, new zzae(jVar, zzafVar, null), 3);
        jVar.a(new Runnable() { // from class: com.google.mlkit.genai.prompt.java.zzy
            @Override // java.lang.Runnable
            public final void run() {
                u1VarW.e(null);
            }
        }, zzafVar.zza.zzf());
        return "getBaseModelName";
    }

    @Override // com.google.mlkit.genai.prompt.java.GenerativeModelFutures
    @NotNull
    public final com.google.common.util.concurrent.j checkStatus() {
        return v.p(new k() { // from class: com.google.mlkit.genai.prompt.java.zzq
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(j jVar) {
                return zzaf.zzb(this.zza, jVar);
            }
        });
    }

    @Override // com.google.mlkit.genai.prompt.java.GenerativeModelFutures
    @NotNull
    public final com.google.common.util.concurrent.j clearImplicitCaches() {
        return this.zza.zza();
    }

    @Override // com.google.mlkit.genai.prompt.java.GenerativeModelFutures
    @NotNull
    public final com.google.common.util.concurrent.j countTokens(@NotNull GenerateContentRequest generateContentRequest) {
        generateContentRequest.getClass();
        return this.zza.zzb(generateContentRequest);
    }

    @Override // com.google.mlkit.genai.prompt.java.GenerativeModelFutures
    @NotNull
    public final com.google.common.util.concurrent.j download(@NotNull DownloadCallback downloadCallback) {
        downloadCallback.getClass();
        return this.zza.zzc(downloadCallback);
    }

    @Override // com.google.mlkit.genai.prompt.java.GenerativeModelFutures
    @NotNull
    public final com.google.common.util.concurrent.j generateContent(@NotNull final GenerateContentRequest generateContentRequest, @NotNull final StreamingCallback streamingCallback) {
        generateContentRequest.getClass();
        streamingCallback.getClass();
        return v.p(new k() { // from class: com.google.mlkit.genai.prompt.java.zzw
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(j jVar) {
                return zzaf.zzd(this.zza, generateContentRequest, streamingCallback, jVar);
            }
        });
    }

    @Override // com.google.mlkit.genai.prompt.java.GenerativeModelFutures
    @NotNull
    public final com.google.common.util.concurrent.j getBaseModelName() {
        return v.p(new k() { // from class: com.google.mlkit.genai.prompt.java.zzu
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(j jVar) {
                return zzaf.zzg(this.zza, jVar);
            }
        });
    }

    @Override // com.google.mlkit.genai.prompt.java.GenerativeModelFutures
    @NotNull
    public final GenerativeModel getGenerativeModel() {
        return this.zza;
    }

    @Override // com.google.mlkit.genai.prompt.java.GenerativeModelFutures
    @NotNull
    public final com.google.common.util.concurrent.j getTokenLimit() {
        return this.zza.zzd();
    }

    @Override // com.google.mlkit.genai.prompt.java.GenerativeModelFutures
    @NotNull
    public final com.google.common.util.concurrent.j warmup() {
        return this.zza.zze();
    }

    @Override // com.google.mlkit.genai.prompt.java.GenerativeModelFutures
    @NotNull
    public final com.google.common.util.concurrent.j generateContent(@NotNull final GenerateContentRequest generateContentRequest) {
        generateContentRequest.getClass();
        return v.p(new k() { // from class: com.google.mlkit.genai.prompt.java.zzt
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(j jVar) {
                return zzaf.zzc(this.zza, generateContentRequest, jVar);
            }
        });
    }

    @Override // com.google.mlkit.genai.prompt.java.GenerativeModelFutures
    @NotNull
    public final com.google.common.util.concurrent.j generateContent(@NotNull final String str) {
        str.getClass();
        return v.p(new k() { // from class: com.google.mlkit.genai.prompt.java.zzx
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(j jVar) {
                return zzaf.zze(this.zza, str, jVar);
            }
        });
    }

    @Override // com.google.mlkit.genai.prompt.java.GenerativeModelFutures
    @NotNull
    public final com.google.common.util.concurrent.j generateContent(@NotNull final String str, @NotNull final StreamingCallback streamingCallback) {
        str.getClass();
        streamingCallback.getClass();
        return v.p(new k() { // from class: com.google.mlkit.genai.prompt.java.zzv
            @Override // androidx.concurrent.futures.k
            public final Object attachCompleter(j jVar) {
                return zzaf.zzf(this.zza, str, streamingCallback, jVar);
            }
        });
    }
}
