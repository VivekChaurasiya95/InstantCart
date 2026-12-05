package com.google.android.gms.internal.mlkit_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzep implements ObjectEncoder {
    static final zzep zza = new zzep();

    static {
        a.m(4, k.d(3, k.d(2, k.d(1, FieldDescriptor.builder("durationMs"), "detectorOptions"), AnalyticsAttribute.EVENT_TYPE_ATTRIBUTE), CLConstants.FIELD_ERROR_CODE));
    }

    private zzep() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
