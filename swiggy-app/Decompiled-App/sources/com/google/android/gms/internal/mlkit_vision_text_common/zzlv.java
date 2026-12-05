package com.google.android.gms.internal.mlkit_vision_text_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzlv implements ObjectEncoder {
    static final zzlv zza = new zzlv();

    static {
        a.D(2, k.D(1, FieldDescriptor.builder(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR), "y"));
    }

    private zzlv() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
