package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzaax implements ObjectEncoder {
    static final zzaax zza = new zzaax();

    static {
        a.l(2, com.airbnb.lottie.compose.a.f(1, FieldDescriptor.builder(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR), "y"));
    }

    private zzaax() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
