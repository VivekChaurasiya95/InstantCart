package com.google.android.gms.internal.mlkit_vision_barcode;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzkr implements ObjectEncoder {
    static final zzkr zza = new zzkr();

    static {
        a.B(5, k.C(4, k.C(3, k.C(2, k.C(1, FieldDescriptor.builder("options"), "latencyMs"), "burstCount"), "estimatedCaptureLatencyMs"), CLConstants.FIELD_ERROR_CODE));
    }

    private zzkr() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
