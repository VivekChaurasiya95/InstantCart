package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzabe implements ObjectEncoder {
    static final zzabe zza = new zzabe();
    private static final FieldDescriptor zzb = com.airbnb.lottie.compose.a.g(1, FieldDescriptor.builder("temperature"));
    private static final FieldDescriptor zzc = com.airbnb.lottie.compose.a.g(2, FieldDescriptor.builder("seed"));
    private static final FieldDescriptor zzd = com.airbnb.lottie.compose.a.g(3, FieldDescriptor.builder("topK"));
    private static final FieldDescriptor zze = com.airbnb.lottie.compose.a.g(4, FieldDescriptor.builder("candidateCount"));
    private static final FieldDescriptor zzf = com.airbnb.lottie.compose.a.g(5, FieldDescriptor.builder("maxOutputTokens"));
    private static final FieldDescriptor zzg = com.airbnb.lottie.compose.a.g(6, FieldDescriptor.builder("contentInfo"));

    private zzabe() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzaiv zzaivVar = (zzaiv) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzaivVar.zzb());
        objectEncoderContext2.add(zzc, zzaivVar.zze());
        objectEncoderContext2.add(zzd, zzaivVar.zzf());
        objectEncoderContext2.add(zze, zzaivVar.zzc());
        objectEncoderContext2.add(zzf, zzaivVar.zzd());
        objectEncoderContext2.add(zzg, zzaivVar.zza());
    }
}
