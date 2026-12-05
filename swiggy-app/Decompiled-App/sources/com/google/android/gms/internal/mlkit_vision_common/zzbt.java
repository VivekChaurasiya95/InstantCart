package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzbt implements ObjectEncoder {
    static final zzbt zza = new zzbt();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("durationMs"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("handledErrors"));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("partiallyHandledErrors"));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder("unhandledErrors"));
    private static final FieldDescriptor zzf = k.e(5, FieldDescriptor.builder("modelNamespace"));
    private static final FieldDescriptor zzg = k.e(6, FieldDescriptor.builder("delegateFilter"));
    private static final FieldDescriptor zzh = k.e(7, FieldDescriptor.builder("httpResponseCode"));

    private zzbt() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
