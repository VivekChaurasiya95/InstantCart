package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyper.constants.LogSubCategory;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzdt implements ObjectEncoder {
    static final zzdt zza = new zzdt();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("sdkVersion"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder(AnalyticsAttribute.OS_BUILD_ATTRIBUTE));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("brand"));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder(LogSubCategory.Context.DEVICE));
    private static final FieldDescriptor zzf = k.e(5, FieldDescriptor.builder("hardware"));
    private static final FieldDescriptor zzg = k.e(6, FieldDescriptor.builder("manufacturer"));
    private static final FieldDescriptor zzh = k.e(7, FieldDescriptor.builder("model"));
    private static final FieldDescriptor zzi = k.e(8, FieldDescriptor.builder("product"));
    private static final FieldDescriptor zzj = k.e(9, FieldDescriptor.builder("soc"));
    private static final FieldDescriptor zzk = k.e(10, FieldDescriptor.builder("socMetaBuildId"));

    private zzdt() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
