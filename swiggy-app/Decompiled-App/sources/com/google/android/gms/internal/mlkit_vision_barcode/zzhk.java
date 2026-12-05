package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzhk implements ObjectEncoder {
    static final zzhk zza = new zzhk();
    private static final FieldDescriptor zzb = a.A(1, FieldDescriptor.builder("logEventKey"));
    private static final FieldDescriptor zzc = a.A(2, FieldDescriptor.builder("eventCount"));
    private static final FieldDescriptor zzd = a.A(3, FieldDescriptor.builder("inferenceDurationStats"));

    private zzhk() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzfv zzfvVar = (zzfv) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzfvVar.zza());
        objectEncoderContext2.add(zzc, zzfvVar.zzc());
        objectEncoderContext2.add(zzd, zzfvVar.zzb());
    }
}
