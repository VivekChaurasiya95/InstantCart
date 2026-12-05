package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzdl implements ObjectEncoder {
    static final zzdl zza = new zzdl();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("callingSource"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("supportedFormats"));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("durationMs"));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder(CLConstants.FIELD_ERROR_CODE));

    private zzdl() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
