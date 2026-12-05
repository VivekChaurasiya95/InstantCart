package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzcz implements ObjectEncoder {
    static final zzcz zza = new zzcz();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("cameraSource"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder(AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("requestedPreviewHeight"));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder("requestedPreviewWidth"));
    private static final FieldDescriptor zzf = k.e(5, FieldDescriptor.builder("actualPreviewHeight"));
    private static final FieldDescriptor zzg = k.e(6, FieldDescriptor.builder("actualPreviewWidth"));

    private zzcz() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
