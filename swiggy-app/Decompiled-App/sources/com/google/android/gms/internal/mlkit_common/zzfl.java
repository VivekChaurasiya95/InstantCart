package com.google.android.gms.internal.mlkit_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyper.constants.LogSubCategory;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzfl implements ObjectEncoder {
    static final zzfl zza = new zzfl();

    static {
        a.m(11, k.d(10, k.d(9, k.d(8, k.d(7, k.d(6, k.d(5, k.d(4, k.d(3, k.d(2, k.d(1, FieldDescriptor.builder("sdkVersion"), AnalyticsAttribute.OS_BUILD_ATTRIBUTE), "brand"), LogSubCategory.Context.DEVICE), "hardware"), "manufacturer"), "model"), "product"), "soc"), "socMetaBuildId"), AnalyticsAttribute.APP_EXIT_FINGERPRINT_ATTRIBUTE));
    }

    private zzfl() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
