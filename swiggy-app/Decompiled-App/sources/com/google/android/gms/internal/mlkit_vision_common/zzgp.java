package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzgp implements ObjectEncoder {
    static final zzgp zza = new zzgp();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("deviceInfo"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("nnapiInfo"));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("gpuInfo"));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder("pipelineIdentifier"));
    private static final FieldDescriptor zzf = k.e(5, FieldDescriptor.builder("acceptedConfigurations"));
    private static final FieldDescriptor zzg = k.e(6, FieldDescriptor.builder("action"));
    private static final FieldDescriptor zzh = k.e(7, FieldDescriptor.builder("status"));
    private static final FieldDescriptor zzi = k.e(8, FieldDescriptor.builder("customErrors"));
    private static final FieldDescriptor zzj = k.e(9, FieldDescriptor.builder("benchmarkStatus"));
    private static final FieldDescriptor zzk = k.e(10, FieldDescriptor.builder("validationTestResult"));
    private static final FieldDescriptor zzl = k.e(11, FieldDescriptor.builder("timestampUs"));
    private static final FieldDescriptor zzm = k.e(12, FieldDescriptor.builder("elapsedUs"));

    private zzgp() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
