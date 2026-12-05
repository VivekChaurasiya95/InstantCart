package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzabc implements ObjectEncoder {
    static final zzabc zza = new zzabc();
    private static final FieldDescriptor zzb = com.airbnb.lottie.compose.a.g(1, FieldDescriptor.builder("options"));

    private zzabc() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        objectEncoderContext.add(zzb, ((zzaip) obj).zza());
    }
}
