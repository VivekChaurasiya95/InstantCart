package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzct implements ObjectEncoder {
    static final zzct zza = new zzct();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder(CLConstants.FIELD_ERROR_CODE));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("hasResult"));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("isColdCall"));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder("imageInfo"));
    private static final FieldDescriptor zzf = k.e(5, FieldDescriptor.builder("recognizerOptions"));

    private zzct() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
