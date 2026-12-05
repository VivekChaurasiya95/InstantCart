package com.google.android.gms.internal.mlkit_vision_text_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyper.constants.LogSubCategory;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzhk implements ObjectEncoder {
    static final zzhk zza = new zzhk();

    static {
        a.D(11, k.D(10, k.D(9, k.D(8, k.D(7, k.D(6, k.D(5, k.D(4, k.D(3, k.D(2, k.D(1, FieldDescriptor.builder("sdkVersion"), AnalyticsAttribute.OS_BUILD_ATTRIBUTE), "brand"), LogSubCategory.Context.DEVICE), "hardware"), "manufacturer"), "model"), "product"), "soc"), "socMetaBuildId"), AnalyticsAttribute.APP_EXIT_FINGERPRINT_ATTRIBUTE));
    }

    private zzhk() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
