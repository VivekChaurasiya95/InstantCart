package com.google.android.gms.internal.mlkit_vision_text_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzim implements ObjectEncoder {
    static final zzim zza = new zzim();

    static {
        a.D(4, k.D(3, k.D(2, k.D(1, FieldDescriptor.builder("cameraId"), "physicalCameraIds"), AnalyticsAttribute.DEVICE_MODEL_ATTRIBUTE), "enableMlDenoiser"));
    }

    private zzim() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
