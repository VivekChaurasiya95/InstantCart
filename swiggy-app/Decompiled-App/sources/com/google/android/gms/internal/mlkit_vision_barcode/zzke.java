package com.google.android.gms.internal.mlkit_vision_barcode;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.payu.threeDS2.constants.LoggingConstants;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzke implements ObjectEncoder {
    static final zzke zza = new zzke();

    static {
        a.B(7, k.C(6, k.C(5, k.C(4, k.C(3, k.C(2, k.C(1, FieldDescriptor.builder("renderer"), "vendor"), LoggingConstants.VERSION_KEY), "maxImages"), "maxSsbo"), "workGroupSizes"), CLConstants.FIELD_ERROR_CODE));
    }

    private zzke() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
