package com.google.android.gms.internal.mlkit_vision_text_common;

import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzgk implements ObjectEncoder {
    static final zzgk zza = new zzgk();
    private static final FieldDescriptor zzb = a.C(1, FieldDescriptor.builder(CLConstants.FIELD_ERROR_CODE));
    private static final FieldDescriptor zzc = a.C(2, FieldDescriptor.builder("hasResult"));
    private static final FieldDescriptor zzd = a.C(3, FieldDescriptor.builder("isColdCall"));
    private static final FieldDescriptor zze = a.C(4, FieldDescriptor.builder("imageInfo"));
    private static final FieldDescriptor zzf = a.C(5, FieldDescriptor.builder("recognizerOptions"));

    private zzgk() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzes zzesVar = (zzes) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzesVar.zza());
        objectEncoderContext2.add(zzc, (Object) null);
        objectEncoderContext2.add(zzd, zzesVar.zzc());
        objectEncoderContext2.add(zze, (Object) null);
        objectEncoderContext2.add(zzf, zzesVar.zzb());
    }
}
