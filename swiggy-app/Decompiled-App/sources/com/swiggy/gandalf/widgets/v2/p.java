package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        Label labelDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AiSuggestionItem(labelDecode, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                labelDecode = Label.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AiSuggestionItem aiSuggestionItem = (AiSuggestionItem) obj;
        if (aiSuggestionItem.getLabel() != null) {
            Label.ADAPTER.encodeWithTag(protoWriter, 1, aiSuggestionItem.getLabel());
        }
        if (aiSuggestionItem.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 2, aiSuggestionItem.getAnalytics());
        }
        protoWriter.writeBytes(aiSuggestionItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AiSuggestionItem aiSuggestionItem = (AiSuggestionItem) obj;
        int iE = aiSuggestionItem.unknownFields().e();
        if (aiSuggestionItem.getLabel() != null) {
            iE += Label.ADAPTER.encodedSizeWithTag(1, aiSuggestionItem.getLabel());
        }
        return aiSuggestionItem.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(2, aiSuggestionItem.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AiSuggestionItem aiSuggestionItem = (AiSuggestionItem) obj;
        Label label = aiSuggestionItem.getLabel();
        Label labelRedact = label != null ? Label.ADAPTER.redact(label) : null;
        Analytics analytics = aiSuggestionItem.getAnalytics();
        return new AiSuggestionItem(labelRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AiSuggestionItem aiSuggestionItem = (AiSuggestionItem) obj;
        reverseProtoWriter.writeBytes(aiSuggestionItem.unknownFields());
        if (aiSuggestionItem.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 2, aiSuggestionItem.getAnalytics());
        }
        if (aiSuggestionItem.getLabel() != null) {
            Label.ADAPTER.encodeWithTag(reverseProtoWriter, 1, aiSuggestionItem.getLabel());
        }
    }
}
