package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzmg implements ObjectEncoder {
    static final zzmg zza = new zzmg();
    private static final FieldDescriptor zzb = a.C(1, FieldDescriptor.builder("appId"));
    private static final FieldDescriptor zzc = a.C(2, FieldDescriptor.builder("appVersion"));
    private static final FieldDescriptor zzd = a.C(3, FieldDescriptor.builder("firebaseProjectId"));
    private static final FieldDescriptor zze = a.C(4, FieldDescriptor.builder("mlSdkVersion"));
    private static final FieldDescriptor zzf = a.C(5, FieldDescriptor.builder("tfliteSchemaVersion"));
    private static final FieldDescriptor zzg = a.C(6, FieldDescriptor.builder("gcmSenderId"));
    private static final FieldDescriptor zzh = a.C(7, FieldDescriptor.builder("apiKey"));
    private static final FieldDescriptor zzi = a.C(8, FieldDescriptor.builder("languages"));
    private static final FieldDescriptor zzj = a.C(9, FieldDescriptor.builder("mlSdkInstanceId"));
    private static final FieldDescriptor zzk = a.C(10, FieldDescriptor.builder("isClearcutClient"));
    private static final FieldDescriptor zzl = a.C(11, FieldDescriptor.builder("isStandaloneMlkit"));
    private static final FieldDescriptor zzm = a.C(12, FieldDescriptor.builder("isJsonLogging"));
    private static final FieldDescriptor zzn = a.C(13, FieldDescriptor.builder("buildLevel"));
    private static final FieldDescriptor zzo = a.C(14, FieldDescriptor.builder("optionalModuleVersion"));

    private zzmg() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzst zzstVar = (zzst) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzstVar.zzg());
        objectEncoderContext2.add(zzc, zzstVar.zzh());
        objectEncoderContext2.add(zzd, (Object) null);
        objectEncoderContext2.add(zze, zzstVar.zzj());
        objectEncoderContext2.add(zzf, zzstVar.zzk());
        objectEncoderContext2.add(zzg, (Object) null);
        objectEncoderContext2.add(zzh, (Object) null);
        objectEncoderContext2.add(zzi, zzstVar.zza());
        objectEncoderContext2.add(zzj, zzstVar.zzi());
        objectEncoderContext2.add(zzk, zzstVar.zzb());
        objectEncoderContext2.add(zzl, zzstVar.zzd());
        objectEncoderContext2.add(zzm, zzstVar.zzc());
        objectEncoderContext2.add(zzn, zzstVar.zze());
        objectEncoderContext2.add(zzo, zzstVar.zzf());
    }
}
