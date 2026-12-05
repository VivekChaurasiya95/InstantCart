package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzgg implements ObjectEncoder {
    static final zzgg zza = new zzgg();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("inferenceCommonLogEvent"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("smartReplies"));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("resultStatus"));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder("suggestionsCount"));
    private static final FieldDescriptor zzf = k.e(5, FieldDescriptor.builder("blacklistErrorCode"));

    private zzgg() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
