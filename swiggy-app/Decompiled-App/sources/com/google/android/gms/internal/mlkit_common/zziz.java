package com.google.android.gms.internal.mlkit_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zziz implements ObjectEncoder {
    static final zziz zza = new zziz();

    static {
        a.m(5, k.d(4, k.d(3, k.d(2, k.d(1, FieldDescriptor.builder("detectorOptions"), CLConstants.FIELD_ERROR_CODE), "totalInitializationMs"), "loggingInitializationMs"), "otherErrors"));
    }

    private zziz() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
