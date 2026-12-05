package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzht implements ObjectEncoder {
    static final zzht zza = new zzht();
    private static final FieldDescriptor zzb = a.C(1, FieldDescriptor.builder("maxMs"));
    private static final FieldDescriptor zzc = a.C(2, FieldDescriptor.builder("minMs"));
    private static final FieldDescriptor zzd = a.C(3, FieldDescriptor.builder("avgMs"));
    private static final FieldDescriptor zze = a.C(4, FieldDescriptor.builder("firstQuartileMs"));
    private static final FieldDescriptor zzf = a.C(5, FieldDescriptor.builder("medianMs"));
    private static final FieldDescriptor zzg = a.C(6, FieldDescriptor.builder("thirdQuartileMs"));

    private zzht() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zznw zznwVar = (zznw) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zznwVar.zzc());
        objectEncoderContext2.add(zzc, zznwVar.zze());
        objectEncoderContext2.add(zzd, zznwVar.zza());
        objectEncoderContext2.add(zze, zznwVar.zzb());
        objectEncoderContext2.add(zzf, zznwVar.zzd());
        objectEncoderContext2.add(zzg, zznwVar.zzf());
    }
}
