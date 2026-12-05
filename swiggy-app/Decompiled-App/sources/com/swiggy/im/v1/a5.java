package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.Analytics;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StateProperties(strDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StateProperties stateProperties = (StateProperties) obj;
        if (!Intrinsics.e(stateProperties.getAsset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stateProperties.getAsset_id());
        }
        if (stateProperties.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, stateProperties.getAnalytics());
        }
        protoWriter.writeBytes(stateProperties.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StateProperties stateProperties = (StateProperties) obj;
        int iE = stateProperties.unknownFields().e();
        if (!Intrinsics.e(stateProperties.getAsset_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stateProperties.getAsset_id());
        }
        return stateProperties.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(2, stateProperties.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StateProperties stateProperties = (StateProperties) obj;
        Analytics analytics = stateProperties.getAnalytics();
        return StateProperties.a(stateProperties, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StateProperties stateProperties = (StateProperties) obj;
        reverseProtoWriter.writeBytes(stateProperties.unknownFields());
        if (stateProperties.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, stateProperties.getAnalytics());
        }
        if (Intrinsics.e(stateProperties.getAsset_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stateProperties.getAsset_id());
    }
}
