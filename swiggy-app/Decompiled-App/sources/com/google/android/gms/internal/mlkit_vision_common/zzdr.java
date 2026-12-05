package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzdr implements ObjectEncoder {
    static final zzdr zza = new zzdr();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("remoteModelOptions"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("localModelOptions"));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("errorCodes"));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder("modelInitializationMs"));
    private static final FieldDescriptor zzf = k.e(5, FieldDescriptor.builder("isNnApiEnabled"));

    private zzdr() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
