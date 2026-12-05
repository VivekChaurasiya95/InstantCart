package com.google.android.gms.internal.mlkit_vision_text_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzky implements ObjectEncoder {
    static final zzky zza = new zzky();

    static {
        a.D(5, k.D(4, k.D(3, k.D(2, k.D(1, FieldDescriptor.builder("detectorOptions"), CLConstants.FIELD_ERROR_CODE), "totalInitializationMs"), "loggingInitializationMs"), "otherErrors"));
    }

    private zzky() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
