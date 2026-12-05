package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.payu.threedsbase.constants.APIConstants;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzhc implements ObjectEncoder {
    static final zzhc zza = new zzhc();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder(APIConstants.PAYMENT_API_RESULT));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder("ok"));

    private zzhc() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
