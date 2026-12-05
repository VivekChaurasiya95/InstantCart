package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzgj implements ObjectEncoder {
    static final zzgj zza = new zzgj();
    private static final FieldDescriptor zzb = a.C(1, FieldDescriptor.builder("logEventKey"));
    private static final FieldDescriptor zzc = a.C(2, FieldDescriptor.builder("eventCount"));
    private static final FieldDescriptor zzd = a.C(3, FieldDescriptor.builder("inferenceDurationStats"));

    private zzgj() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzeu zzeuVar = (zzeu) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzeuVar.zza());
        objectEncoderContext2.add(zzc, zzeuVar.zzc());
        objectEncoderContext2.add(zzd, zzeuVar.zzb());
    }
}
