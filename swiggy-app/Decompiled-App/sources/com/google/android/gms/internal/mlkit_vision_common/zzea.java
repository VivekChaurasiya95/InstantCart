package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzea implements ObjectEncoder {
    static final zzea zza = new zzea();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("landmarkMode"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("classificationMode"));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("performanceMode"));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder("contourMode"));
    private static final FieldDescriptor zzf = k.e(5, FieldDescriptor.builder("isTrackingEnabled"));
    private static final FieldDescriptor zzg = k.e(6, FieldDescriptor.builder("minFaceSize"));

    private zzea() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
