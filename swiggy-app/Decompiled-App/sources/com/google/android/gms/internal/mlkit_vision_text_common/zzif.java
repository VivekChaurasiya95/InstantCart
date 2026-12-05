package com.google.android.gms.internal.mlkit_vision_text_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzif implements ObjectEncoder {
    static final zzif zza = new zzif();

    static {
        a.D(7, k.D(6, k.D(5, k.D(4, k.D(3, k.D(2, k.D(1, FieldDescriptor.builder("durationMs"), "imageSource"), "imageFormat"), "imageByteSize"), "imageWidth"), "imageHeight"), "rotationDegrees"));
    }

    private zzif() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
