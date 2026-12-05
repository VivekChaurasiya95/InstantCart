package com.google.android.gms.internal.mlkit_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzgn implements ObjectEncoder {
    static final zzgn zza = new zzgn();

    static {
        a.m(4, k.d(3, k.d(2, k.d(1, FieldDescriptor.builder("cameraId"), "physicalCameraIds"), AnalyticsAttribute.DEVICE_MODEL_ATTRIBUTE), "enableMlDenoiser"));
    }

    private zzgn() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
