package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzof implements ObjectEncoder {
    static final zzof zza = new zzof();
    private static final FieldDescriptor zzb = a.A(1, FieldDescriptor.builder("xMin"));
    private static final FieldDescriptor zzc = a.A(2, FieldDescriptor.builder("yMin"));
    private static final FieldDescriptor zzd = a.A(3, FieldDescriptor.builder("xMax"));
    private static final FieldDescriptor zze = a.A(4, FieldDescriptor.builder("yMax"));
    private static final FieldDescriptor zzf = a.A(5, FieldDescriptor.builder("confidenceScore"));

    private zzof() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzur zzurVar = (zzur) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzurVar.zzc());
        objectEncoderContext2.add(zzc, zzurVar.zze());
        objectEncoderContext2.add(zzd, zzurVar.zzb());
        objectEncoderContext2.add(zze, zzurVar.zzd());
        objectEncoderContext2.add(zzf, zzurVar.zza());
    }
}
