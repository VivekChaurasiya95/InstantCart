package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzaaz implements ObjectEncoder {
    static final zzaaz zza = new zzaaz();
    private static final FieldDescriptor zzb = com.airbnb.lottie.compose.a.g(1, FieldDescriptor.builder("modality"));
    private static final FieldDescriptor zzc = com.airbnb.lottie.compose.a.g(2, FieldDescriptor.builder("size"));
    private static final FieldDescriptor zzd = com.airbnb.lottie.compose.a.g(3, FieldDescriptor.builder("textInfo"));

    private zzaaz() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzaig zzaigVar = (zzaig) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzaigVar.zza());
        objectEncoderContext2.add(zzc, zzaigVar.zzc());
        objectEncoderContext2.add(zzd, zzaigVar.zzb());
    }
}
