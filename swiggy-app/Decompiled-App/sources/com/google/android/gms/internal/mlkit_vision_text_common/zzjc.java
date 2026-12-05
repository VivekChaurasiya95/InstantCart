package com.google.android.gms.internal.mlkit_vision_text_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.agentdata.HexAttribute;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzjc implements ObjectEncoder {
    static final zzjc zza = new zzjc();

    static {
        a.D(3, k.D(2, k.D(1, FieldDescriptor.builder("status"), "filename"), HexAttribute.HEX_ATTR_LINE_NUMBER));
    }

    private zzjc() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
