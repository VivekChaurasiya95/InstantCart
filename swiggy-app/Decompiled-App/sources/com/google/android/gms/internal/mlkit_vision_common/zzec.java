package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.payu.threeDS2.constants.LoggingConstants;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzec implements ObjectEncoder {
    static final zzec zza = new zzec();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("renderer"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("vendor"));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder(LoggingConstants.VERSION_KEY));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder("maxImages"));
    private static final FieldDescriptor zzf = k.e(5, FieldDescriptor.builder("maxSsbo"));
    private static final FieldDescriptor zzg = k.e(6, FieldDescriptor.builder("workGroupSizes"));
    private static final FieldDescriptor zzh = k.e(7, FieldDescriptor.builder(CLConstants.FIELD_ERROR_CODE));

    private zzec() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
