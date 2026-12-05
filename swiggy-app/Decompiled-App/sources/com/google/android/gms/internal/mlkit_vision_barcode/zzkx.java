package com.google.android.gms.internal.mlkit_vision_barcode;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threeDS2.constants.PayU3DS2Constants;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzkx implements ObjectEncoder {
    static final zzkx zza = new zzkx();

    static {
        a.B(9, k.C(8, k.C(7, k.C(6, k.C(5, k.C(4, k.C(3, k.C(2, k.C(1, FieldDescriptor.builder("name"), LoggingConstants.VERSION_KEY), "source"), "uri"), PayU3DS2Constants.HASH), "modelType"), "size"), "hasLabelMap"), "isManifestModel"));
    }

    private zzkx() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
