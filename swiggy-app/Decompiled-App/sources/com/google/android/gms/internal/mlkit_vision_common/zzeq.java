package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzeq implements ObjectEncoder {
    static final zzeq zza = new zzeq();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("name"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder(LoggingConstants.VERSION_KEY));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("source"));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder("uri"));
    private static final FieldDescriptor zzf = k.e(5, FieldDescriptor.builder(PayU3DS2Constants.HASH));
    private static final FieldDescriptor zzg = k.e(6, FieldDescriptor.builder("modelType"));
    private static final FieldDescriptor zzh = k.e(7, FieldDescriptor.builder("size"));
    private static final FieldDescriptor zzi = k.e(8, FieldDescriptor.builder("hasLabelMap"));
    private static final FieldDescriptor zzj = k.e(9, FieldDescriptor.builder("isManifestModel"));

    private zzeq() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
