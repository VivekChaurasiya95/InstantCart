package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class tk extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Cta ctaDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RiveEventAction(strDecode, ctaDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RiveEventAction riveEventAction = (RiveEventAction) obj;
        if (!Intrinsics.e(riveEventAction.getKey(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, riveEventAction.getKey());
        }
        if (riveEventAction.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, riveEventAction.getAction());
        }
        if (riveEventAction.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 3, riveEventAction.getAnalytics());
        }
        protoWriter.writeBytes(riveEventAction.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RiveEventAction riveEventAction = (RiveEventAction) obj;
        int iE = riveEventAction.unknownFields().e();
        if (!Intrinsics.e(riveEventAction.getKey(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, riveEventAction.getKey());
        }
        if (riveEventAction.getAction() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(2, riveEventAction.getAction());
        }
        return riveEventAction.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(3, riveEventAction.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RiveEventAction riveEventAction = (RiveEventAction) obj;
        Cta action = riveEventAction.getAction();
        Cta ctaRedact = action != null ? Cta.ADAPTER.redact(action) : null;
        Analytics analytics = riveEventAction.getAnalytics();
        return RiveEventAction.a(riveEventAction, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RiveEventAction riveEventAction = (RiveEventAction) obj;
        reverseProtoWriter.writeBytes(riveEventAction.unknownFields());
        if (riveEventAction.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 3, riveEventAction.getAnalytics());
        }
        if (riveEventAction.getAction() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, riveEventAction.getAction());
        }
        if (Intrinsics.e(riveEventAction.getKey(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, riveEventAction.getKey());
    }
}
