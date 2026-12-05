package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzabd implements ObjectEncoder {
    static final zzabd zza = new zzabd();
    private static final FieldDescriptor zzb = com.airbnb.lottie.compose.a.g(1, FieldDescriptor.builder("options"));
    private static final FieldDescriptor zzc = com.airbnb.lottie.compose.a.g(2, FieldDescriptor.builder("request"));
    private static final FieldDescriptor zzd = com.airbnb.lottie.compose.a.g(3, FieldDescriptor.builder("sapiInferenceCommonEvent"));

    private zzabd() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzais zzaisVar = (zzais) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzaisVar.zzb());
        objectEncoderContext2.add(zzc, zzaisVar.zza());
        objectEncoderContext2.add(zzd, zzaisVar.zzc());
    }
}
