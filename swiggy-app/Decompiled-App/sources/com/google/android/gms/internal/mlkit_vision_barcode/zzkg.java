package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzkg implements ObjectEncoder {
    static final zzkg zza = new zzkg();
    private static final FieldDescriptor zzb = a.A(1, FieldDescriptor.builder("imageFormat"));
    private static final FieldDescriptor zzc = a.A(2, FieldDescriptor.builder("originalImageSize"));
    private static final FieldDescriptor zzd = a.A(3, FieldDescriptor.builder("compressedImageSize"));
    private static final FieldDescriptor zze = a.A(4, FieldDescriptor.builder("isOdmlImage"));

    private zzkg() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzqk zzqkVar = (zzqk) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzqkVar.zza());
        objectEncoderContext2.add(zzc, zzqkVar.zzb());
        objectEncoderContext2.add(zzd, (Object) null);
        objectEncoderContext2.add(zze, (Object) null);
    }
}
