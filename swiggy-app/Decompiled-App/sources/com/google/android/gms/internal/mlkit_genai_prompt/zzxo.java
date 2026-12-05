package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzxo implements ObjectEncoder {
    static final zzxo zza = new zzxo();

    static {
        a.l(4, com.airbnb.lottie.compose.a.f(3, com.airbnb.lottie.compose.a.f(2, com.airbnb.lottie.compose.a.f(1, FieldDescriptor.builder("cameraId"), "physicalCameraIds"), AnalyticsAttribute.DEVICE_MODEL_ATTRIBUTE), "enableMlDenoiser"));
    }

    private zzxo() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
