package com.google.android.gms.internal.mlkit_vision_barcode;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.agentdata.HexAttribute;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzlj implements ObjectEncoder {
    static final zzlj zza = new zzlj();

    static {
        a.B(3, k.C(2, k.C(1, FieldDescriptor.builder("status"), "filename"), HexAttribute.HEX_ATTR_LINE_NUMBER));
    }

    private zzlj() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
