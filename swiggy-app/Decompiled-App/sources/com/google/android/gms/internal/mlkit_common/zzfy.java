package com.google.android.gms.internal.mlkit_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.payu.threeDS2.constants.LoggingConstants;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzfy implements ObjectEncoder {
    static final zzfy zza = new zzfy();

    static {
        a.m(7, k.d(6, k.d(5, k.d(4, k.d(3, k.d(2, k.d(1, FieldDescriptor.builder("renderer"), "vendor"), LoggingConstants.VERSION_KEY), "maxImages"), "maxSsbo"), "workGroupSizes"), CLConstants.FIELD_ERROR_CODE));
    }

    private zzfy() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
