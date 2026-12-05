package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzxs implements ObjectEncoder {
    static final zzxs zza = new zzxs();

    static {
        a.l(9, com.airbnb.lottie.compose.a.f(8, com.airbnb.lottie.compose.a.f(7, com.airbnb.lottie.compose.a.f(6, com.airbnb.lottie.compose.a.f(5, com.airbnb.lottie.compose.a.f(4, com.airbnb.lottie.compose.a.f(3, com.airbnb.lottie.compose.a.f(2, com.airbnb.lottie.compose.a.f(1, FieldDescriptor.builder("name"), LoggingConstants.VERSION_KEY), "source"), "uri"), PayU3DS2Constants.HASH), "modelType"), "size"), "hasLabelMap"), "isManifestModel"));
    }

    private zzxs() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
