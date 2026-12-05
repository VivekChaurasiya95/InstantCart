package com.google.android.gms.internal.mlkit_vision_barcode;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyper.constants.LogSubCategory;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzjr implements ObjectEncoder {
    static final zzjr zza = new zzjr();

    static {
        a.B(11, k.C(10, k.C(9, k.C(8, k.C(7, k.C(6, k.C(5, k.C(4, k.C(3, k.C(2, k.C(1, FieldDescriptor.builder("sdkVersion"), AnalyticsAttribute.OS_BUILD_ATTRIBUTE), "brand"), LogSubCategory.Context.DEVICE), "hardware"), "manufacturer"), "model"), "product"), "soc"), "socMetaBuildId"), AnalyticsAttribute.APP_EXIT_FINGERPRINT_ATTRIBUTE));
    }

    private zzjr() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
