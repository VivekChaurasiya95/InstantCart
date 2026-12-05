package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyper.constants.LogSubCategory;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzwg implements ObjectEncoder {
    static final zzwg zza = new zzwg();

    static {
        a.l(11, com.airbnb.lottie.compose.a.f(10, com.airbnb.lottie.compose.a.f(9, com.airbnb.lottie.compose.a.f(8, com.airbnb.lottie.compose.a.f(7, com.airbnb.lottie.compose.a.f(6, com.airbnb.lottie.compose.a.f(5, com.airbnb.lottie.compose.a.f(4, com.airbnb.lottie.compose.a.f(3, com.airbnb.lottie.compose.a.f(2, com.airbnb.lottie.compose.a.f(1, FieldDescriptor.builder("sdkVersion"), AnalyticsAttribute.OS_BUILD_ATTRIBUTE), "brand"), LogSubCategory.Context.DEVICE), "hardware"), "manufacturer"), "model"), "product"), "soc"), "socMetaBuildId"), AnalyticsAttribute.APP_EXIT_FINGERPRINT_ATTRIBUTE));
    }

    private zzwg() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
