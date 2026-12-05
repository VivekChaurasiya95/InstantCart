package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzgo implements ObjectEncoder {
    static final zzgo zza = new zzgo();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("pipelineNamespace"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("name"));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("clientLibraryName"));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder("clientLibraryVersion"));
    private static final FieldDescriptor zzf = k.e(5, FieldDescriptor.builder("minClientLibraryVersion"));
    private static final FieldDescriptor zzg = k.e(6, FieldDescriptor.builder("maxClientLibraryVersion"));
    private static final FieldDescriptor zzh = k.e(7, FieldDescriptor.builder("sourceProduct"));

    private zzgo() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
