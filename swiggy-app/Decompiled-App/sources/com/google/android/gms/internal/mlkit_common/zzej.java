package com.google.android.gms.internal.mlkit_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzej implements ObjectEncoder {
    static final zzej zza = new zzej();

    static {
        a.m(4, k.d(3, k.d(2, k.d(1, FieldDescriptor.builder(CLConstants.FIELD_ERROR_CODE), "isColdCall"), "imageInfo"), "subjectSegmenterOptions"));
    }

    private zzej() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
