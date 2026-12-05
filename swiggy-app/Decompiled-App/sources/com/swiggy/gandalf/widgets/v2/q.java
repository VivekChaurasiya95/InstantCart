package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        Label labelDecode = null;
        Analytics analyticsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AiSuggestions(strDecode, labelDecode, arrayList, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                labelDecode = Label.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                arrayList.add(AiSuggestionItem.ADAPTER.decode(protoReader));
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AiSuggestions aiSuggestions = (AiSuggestions) obj;
        if (!Intrinsics.e(aiSuggestions.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, aiSuggestions.getId());
        }
        if (aiSuggestions.getHeader_() != null) {
            Label.ADAPTER.encodeWithTag(protoWriter, 2, aiSuggestions.getHeader_());
        }
        AiSuggestionItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, aiSuggestions.getSuggestions());
        if (aiSuggestions.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, aiSuggestions.getAnalytics());
        }
        protoWriter.writeBytes(aiSuggestions.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AiSuggestions aiSuggestions = (AiSuggestions) obj;
        int iE = aiSuggestions.unknownFields().e();
        if (!Intrinsics.e(aiSuggestions.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, aiSuggestions.getId());
        }
        if (aiSuggestions.getHeader_() != null) {
            iE += Label.ADAPTER.encodedSizeWithTag(2, aiSuggestions.getHeader_());
        }
        int iEncodedSizeWithTag = AiSuggestionItem.ADAPTER.asRepeated().encodedSizeWithTag(4, aiSuggestions.getSuggestions()) + iE;
        return aiSuggestions.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, aiSuggestions.getAnalytics()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AiSuggestions aiSuggestions = (AiSuggestions) obj;
        Label header_ = aiSuggestions.getHeader_();
        Label labelRedact = header_ != null ? Label.ADAPTER.redact(header_) : null;
        List listM256redactElements = Internal.m256redactElements(aiSuggestions.getSuggestions(), AiSuggestionItem.ADAPTER);
        Analytics analytics = aiSuggestions.getAnalytics();
        return AiSuggestions.a(aiSuggestions, labelRedact, listM256redactElements, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AiSuggestions aiSuggestions = (AiSuggestions) obj;
        reverseProtoWriter.writeBytes(aiSuggestions.unknownFields());
        if (aiSuggestions.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, aiSuggestions.getAnalytics());
        }
        AiSuggestionItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, aiSuggestions.getSuggestions());
        if (aiSuggestions.getHeader_() != null) {
            Label.ADAPTER.encodeWithTag(reverseProtoWriter, 2, aiSuggestions.getHeader_());
        }
        if (Intrinsics.e(aiSuggestions.getId(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, aiSuggestions.getId());
    }
}
