package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzds implements ObjectEncoder {
    static final zzds zza = new zzds();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("modelType"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("isSuccessful"));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("modelName"));

    private zzds() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
