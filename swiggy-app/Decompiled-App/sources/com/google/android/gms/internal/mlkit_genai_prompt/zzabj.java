package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
final class zzabj implements ObjectEncoder {
    static final zzabj zza = new zzabj();
    private static final FieldDescriptor zzb = com.airbnb.lottie.compose.a.g(1, FieldDescriptor.builder("featureVersion"));
    private static final FieldDescriptor zzc = com.airbnb.lottie.compose.a.g(2, FieldDescriptor.builder(CLConstants.FIELD_ERROR_CODE));
    private static final FieldDescriptor zzd = com.airbnb.lottie.compose.a.g(3, FieldDescriptor.builder("isColdCall"));
    private static final FieldDescriptor zze = com.airbnb.lottie.compose.a.g(4, FieldDescriptor.builder("inputSize"));
    private static final FieldDescriptor zzf = com.airbnb.lottie.compose.a.g(5, FieldDescriptor.builder("outputSize"));
    private static final FieldDescriptor zzg = com.airbnb.lottie.compose.a.g(6, FieldDescriptor.builder("latencyMs"));
    private static final FieldDescriptor zzh = com.airbnb.lottie.compose.a.g(7, FieldDescriptor.builder("firstTokenLatencyMs"));

    private zzabj() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzajf zzajfVar = (zzajf) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzajfVar.zzc());
        objectEncoderContext2.add(zzc, zzajfVar.zza());
        objectEncoderContext2.add(zzd, zzajfVar.zzb());
        objectEncoderContext2.add(zze, zzajfVar.zzd());
        objectEncoderContext2.add(zzf, zzajfVar.zze());
        objectEncoderContext2.add(zzg, zzajfVar.zzg());
        objectEncoderContext2.add(zzh, zzajfVar.zzf());
    }
}
