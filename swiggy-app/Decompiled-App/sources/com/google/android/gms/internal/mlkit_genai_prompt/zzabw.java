package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzabw implements ObjectEncoder {
    static final zzabw zza = new zzabw();
    private static final FieldDescriptor zzb = com.airbnb.lottie.compose.a.g(1, FieldDescriptor.builder("totalCharLength"));
    private static final FieldDescriptor zzc = com.airbnb.lottie.compose.a.g(2, FieldDescriptor.builder("prefixCharLength"));

    private zzabw() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzaju zzajuVar = (zzaju) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzajuVar.zzb());
        objectEncoderContext2.add(zzc, zzajuVar.zza());
    }
}
