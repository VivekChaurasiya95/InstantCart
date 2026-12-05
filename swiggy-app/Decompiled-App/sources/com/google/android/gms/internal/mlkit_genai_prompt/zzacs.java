package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.payu.threedsbase.constants.APIConstants;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzacs implements ObjectEncoder {
    static final zzacs zza = new zzacs();

    static {
        a.l(2, com.airbnb.lottie.compose.a.f(1, FieldDescriptor.builder(APIConstants.PAYMENT_API_RESULT), "ok"));
    }

    private zzacs() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
