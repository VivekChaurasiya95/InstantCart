package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzdy implements ObjectEncoder {
    static final zzdy zza = new zzdy();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("maxMs"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("minMs"));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("avgMs"));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder("firstQuartileMs"));
    private static final FieldDescriptor zzf = k.e(5, FieldDescriptor.builder("medianMs"));
    private static final FieldDescriptor zzg = k.e(6, FieldDescriptor.builder("thirdQuartileMs"));

    private zzdy() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
