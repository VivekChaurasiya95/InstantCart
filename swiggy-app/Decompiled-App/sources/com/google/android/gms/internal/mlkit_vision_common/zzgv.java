package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzgv implements ObjectEncoder {
    static final zzgv zza = new zzgv();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder(CLConstants.FIELD_ERROR_CODE));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("textDetectionOptions"));

    private zzgv() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
