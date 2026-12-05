package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.payu.threedsbase.constants.APIConstants;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzyf implements ObjectEncoder {
    static final zzyf zza = new zzyf();

    static {
        a.l(3, com.airbnb.lottie.compose.a.f(2, com.airbnb.lottie.compose.a.f(1, FieldDescriptor.builder("request"), APIConstants.PAYMENT_API_RESULT), "durationMs"));
    }

    private zzyf() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
