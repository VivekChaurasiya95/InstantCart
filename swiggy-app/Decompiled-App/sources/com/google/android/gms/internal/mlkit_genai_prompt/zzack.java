package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzack implements ObjectEncoder {
    static final zzack zza = new zzack();
    private static final FieldDescriptor zzb = com.airbnb.lottie.compose.a.g(1, FieldDescriptor.builder("appId"));
    private static final FieldDescriptor zzc = com.airbnb.lottie.compose.a.g(2, FieldDescriptor.builder("appVersion"));
    private static final FieldDescriptor zzd = com.airbnb.lottie.compose.a.g(3, FieldDescriptor.builder("firebaseProjectId"));
    private static final FieldDescriptor zze = com.airbnb.lottie.compose.a.g(4, FieldDescriptor.builder("mlSdkVersion"));
    private static final FieldDescriptor zzf = com.airbnb.lottie.compose.a.g(5, FieldDescriptor.builder("tfliteSchemaVersion"));
    private static final FieldDescriptor zzg = com.airbnb.lottie.compose.a.g(6, FieldDescriptor.builder("gcmSenderId"));
    private static final FieldDescriptor zzh = com.airbnb.lottie.compose.a.g(7, FieldDescriptor.builder("apiKey"));
    private static final FieldDescriptor zzi = com.airbnb.lottie.compose.a.g(8, FieldDescriptor.builder("languages"));
    private static final FieldDescriptor zzj = com.airbnb.lottie.compose.a.g(9, FieldDescriptor.builder("mlSdkInstanceId"));
    private static final FieldDescriptor zzk = com.airbnb.lottie.compose.a.g(10, FieldDescriptor.builder("isClearcutClient"));
    private static final FieldDescriptor zzl = com.airbnb.lottie.compose.a.g(11, FieldDescriptor.builder("isStandaloneMlkit"));
    private static final FieldDescriptor zzm = com.airbnb.lottie.compose.a.g(12, FieldDescriptor.builder("isJsonLogging"));
    private static final FieldDescriptor zzn = com.airbnb.lottie.compose.a.g(13, FieldDescriptor.builder("buildLevel"));
    private static final FieldDescriptor zzo = com.airbnb.lottie.compose.a.g(14, FieldDescriptor.builder("optionalModuleVersion"));

    private zzack() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzakk zzakkVar = (zzakk) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzakkVar.zzg());
        objectEncoderContext2.add(zzc, zzakkVar.zzh());
        objectEncoderContext2.add(zzd, (Object) null);
        objectEncoderContext2.add(zze, zzakkVar.zzj());
        objectEncoderContext2.add(zzf, zzakkVar.zzk());
        objectEncoderContext2.add(zzg, (Object) null);
        objectEncoderContext2.add(zzh, (Object) null);
        objectEncoderContext2.add(zzi, zzakkVar.zza());
        objectEncoderContext2.add(zzj, zzakkVar.zzi());
        objectEncoderContext2.add(zzk, zzakkVar.zzb());
        objectEncoderContext2.add(zzl, zzakkVar.zzd());
        objectEncoderContext2.add(zzm, zzakkVar.zzc());
        objectEncoderContext2.add(zzn, zzakkVar.zze());
        objectEncoderContext2.add(zzo, zzakkVar.zzf());
    }
}
