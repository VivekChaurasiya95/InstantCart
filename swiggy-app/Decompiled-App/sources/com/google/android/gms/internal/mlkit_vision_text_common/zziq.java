package com.google.android.gms.internal.mlkit_vision_text_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zziq implements ObjectEncoder {
    static final zziq zza = new zziq();

    static {
        a.D(9, k.D(8, k.D(7, k.D(6, k.D(5, k.D(4, k.D(3, k.D(2, k.D(1, FieldDescriptor.builder("name"), LoggingConstants.VERSION_KEY), "source"), "uri"), PayU3DS2Constants.HASH), "modelType"), "size"), "hasLabelMap"), "isManifestModel"));
    }

    private zziq() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
