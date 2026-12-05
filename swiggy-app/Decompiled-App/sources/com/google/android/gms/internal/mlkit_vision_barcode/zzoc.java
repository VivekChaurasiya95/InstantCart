package com.google.android.gms.internal.mlkit_vision_barcode;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzoc implements ObjectEncoder {
    static final zzoc zza = new zzoc();

    static {
        a.B(2, k.C(1, FieldDescriptor.builder(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR), "y"));
    }

    private zzoc() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
