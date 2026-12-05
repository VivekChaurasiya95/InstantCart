package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzabb implements ObjectEncoder {
    static final zzabb zza = new zzabb();
    private static final FieldDescriptor zzb = com.airbnb.lottie.compose.a.g(1, FieldDescriptor.builder("options"));
    private static final FieldDescriptor zzc = com.airbnb.lottie.compose.a.g(2, FieldDescriptor.builder("sapiInferenceCommonEvent"));
    private static final FieldDescriptor zzd = com.airbnb.lottie.compose.a.g(3, FieldDescriptor.builder("totalTokens"));

    private zzabb() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzaim zzaimVar = (zzaim) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzaimVar.zza());
        objectEncoderContext2.add(zzc, zzaimVar.zzb());
        objectEncoderContext2.add(zzd, zzaimVar.zzc());
    }
}
