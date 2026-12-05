package com.google.android.gms.internal.mlkit_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.payu.threedsbase.constants.APIConstants;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzkp implements ObjectEncoder {
    static final zzkp zza = new zzkp();

    static {
        a.m(2, k.d(1, FieldDescriptor.builder(APIConstants.PAYMENT_API_RESULT), "ok"));
    }

    private zzkp() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
