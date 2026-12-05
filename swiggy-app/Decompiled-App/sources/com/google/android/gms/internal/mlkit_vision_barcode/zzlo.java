package com.google.android.gms.internal.mlkit_vision_barcode;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzlo implements ObjectEncoder {
    static final zzlo zza = new zzlo();

    static {
        a.B(6, k.C(5, k.C(4, k.C(3, k.C(2, k.C(1, FieldDescriptor.builder("totalStrokeCount"), "totalPointCount"), "addedStrokeCount"), "addedPointCount"), "removedStrokeCount"), "removedPointCount"));
    }

    private zzlo() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
