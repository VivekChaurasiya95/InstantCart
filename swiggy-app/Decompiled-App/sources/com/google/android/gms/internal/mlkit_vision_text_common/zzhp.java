package com.google.android.gms.internal.mlkit_vision_text_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.agentdata.HexAttribute;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzhp implements ObjectEncoder {
    static final zzhp zza = new zzhp();

    static {
        a.D(11, k.D(10, k.D(9, k.D(8, k.D(7, k.D(6, k.D(5, k.D(4, k.D(3, k.D(2, k.D(1, FieldDescriptor.builder("screenName"), "sessionId"), HexAttribute.HEX_ATTR_TIMESTAMP_MS), "options"), "elementName"), "isAutoCaptureMode"), "pageIndex"), "appliedToAllPages"), CLConstants.FIELD_ERROR_CODE), "callerAppId"), "cleanUpStrokeSize"));
    }

    private zzhp() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
