package com.google.android.gms.internal.mlkit_vision_barcode;

import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzoe implements ObjectEncoder {
    static final zzoe zza = new zzoe();
    private static final FieldDescriptor zzb = a.A(1, FieldDescriptor.builder(AnalyticsAttribute.APP_NAME_ATTRIBUTE));
    private static final FieldDescriptor zzc = a.A(2, FieldDescriptor.builder("sessionId"));
    private static final FieldDescriptor zzd = a.A(3, FieldDescriptor.builder("startZoomLevel"));
    private static final FieldDescriptor zze = a.A(4, FieldDescriptor.builder("endZoomLevel"));
    private static final FieldDescriptor zzf = a.A(5, FieldDescriptor.builder("durationMs"));
    private static final FieldDescriptor zzg = a.A(6, FieldDescriptor.builder("predictedArea"));

    private zzoe() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        zzut zzutVar = (zzut) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(zzb, zzutVar.zze());
        objectEncoderContext2.add(zzc, zzutVar.zzf());
        objectEncoderContext2.add(zzd, zzutVar.zzc());
        objectEncoderContext2.add(zze, zzutVar.zzb());
        objectEncoderContext2.add(zzf, zzutVar.zzd());
        objectEncoderContext2.add(zzg, zzutVar.zza());
    }
}
