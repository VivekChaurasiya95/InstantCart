package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.payu.threeDS2.constants.LoggingConstants;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzev implements ObjectEncoder {
    static final zzev zza = new zzev();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("name"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("type"));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder(LoggingConstants.VERSION_KEY));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder("featureLevel"));

    private zzev() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
