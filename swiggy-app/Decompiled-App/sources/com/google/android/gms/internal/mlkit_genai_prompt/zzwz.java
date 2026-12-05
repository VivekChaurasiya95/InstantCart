package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.payu.threeDS2.constants.LoggingConstants;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
final class zzwz implements ObjectEncoder {
    static final zzwz zza = new zzwz();

    static {
        a.l(7, com.airbnb.lottie.compose.a.f(6, com.airbnb.lottie.compose.a.f(5, com.airbnb.lottie.compose.a.f(4, com.airbnb.lottie.compose.a.f(3, com.airbnb.lottie.compose.a.f(2, com.airbnb.lottie.compose.a.f(1, FieldDescriptor.builder("renderer"), "vendor"), LoggingConstants.VERSION_KEY), "maxImages"), "maxSsbo"), "workGroupSizes"), CLConstants.FIELD_ERROR_CODE));
    }

    private zzwz() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
