package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzgu implements ObjectEncoder {
    static final zzgu zza = new zzgu();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("appId"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("appVersion"));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("firebaseProjectId"));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder("mlSdkVersion"));
    private static final FieldDescriptor zzf = k.e(5, FieldDescriptor.builder("tfliteSchemaVersion"));
    private static final FieldDescriptor zzg = k.e(6, FieldDescriptor.builder("gcmSenderId"));
    private static final FieldDescriptor zzh = k.e(7, FieldDescriptor.builder("apiKey"));
    private static final FieldDescriptor zzi = k.e(8, FieldDescriptor.builder("languages"));
    private static final FieldDescriptor zzj = k.e(9, FieldDescriptor.builder("mlSdkInstanceId"));
    private static final FieldDescriptor zzk = k.e(10, FieldDescriptor.builder("isClearcutClient"));
    private static final FieldDescriptor zzl = k.e(11, FieldDescriptor.builder("isStandaloneMlkit"));
    private static final FieldDescriptor zzm = k.e(12, FieldDescriptor.builder("isJsonLogging"));
    private static final FieldDescriptor zzn = k.e(13, FieldDescriptor.builder("buildLevel"));
    private static final FieldDescriptor zzo = k.e(14, FieldDescriptor.builder("optionalModuleVersion"));

    private zzgu() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzla zzlaVar = (zzla) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzlaVar.zzg());
        objectEncoderContext2.add(zzc, zzlaVar.zzh());
        objectEncoderContext2.add(zzd, (Object) null);
        objectEncoderContext2.add(zze, zzlaVar.zzj());
        objectEncoderContext2.add(zzf, zzlaVar.zzk());
        objectEncoderContext2.add(zzg, (Object) null);
        objectEncoderContext2.add(zzh, (Object) null);
        objectEncoderContext2.add(zzi, zzlaVar.zza());
        objectEncoderContext2.add(zzj, zzlaVar.zzi());
        objectEncoderContext2.add(zzk, zzlaVar.zzb());
        objectEncoderContext2.add(zzl, zzlaVar.zzd());
        objectEncoderContext2.add(zzm, zzlaVar.zzc());
        objectEncoderContext2.add(zzn, zzlaVar.zze());
        objectEncoderContext2.add(zzo, zzlaVar.zzf());
    }
}
