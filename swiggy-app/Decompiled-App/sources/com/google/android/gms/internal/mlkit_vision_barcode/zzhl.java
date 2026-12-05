package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzhl implements ObjectEncoder {
    static final zzhl zza = new zzhl();
    private static final FieldDescriptor zzb = a.A(1, FieldDescriptor.builder(CLConstants.FIELD_ERROR_CODE));
    private static final FieldDescriptor zzc = a.A(2, FieldDescriptor.builder("hasResult"));
    private static final FieldDescriptor zzd = a.A(3, FieldDescriptor.builder("isColdCall"));
    private static final FieldDescriptor zze = a.A(4, FieldDescriptor.builder("imageInfo"));
    private static final FieldDescriptor zzf = a.A(5, FieldDescriptor.builder("options"));
    private static final FieldDescriptor zzg = a.A(6, FieldDescriptor.builder("detectedBarcodeFormats"));
    private static final FieldDescriptor zzh = a.A(7, FieldDescriptor.builder("detectedBarcodeValueTypes"));

    private zzhl() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzft zzftVar = (zzft) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzftVar.zzc());
        objectEncoderContext2.add(zzc, (Object) null);
        objectEncoderContext2.add(zzd, zzftVar.zze());
        objectEncoderContext2.add(zze, (Object) null);
        objectEncoderContext2.add(zzf, zzftVar.zzd());
        objectEncoderContext2.add(zzg, zzftVar.zza());
        objectEncoderContext2.add(zzh, zzftVar.zzb());
    }
}
