package com.google.android.gms.internal.mlkit_vision_barcode;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.payu.threeDS2.constants.LoggingConstants;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzlc implements ObjectEncoder {
    static final zzlc zza = new zzlc();

    static {
        a.B(4, k.C(3, k.C(2, k.C(1, FieldDescriptor.builder("name"), "type"), LoggingConstants.VERSION_KEY), "featureLevel"));
    }

    private zzlc() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
