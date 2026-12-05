package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ob extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        Analytics analyticsDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        Cta ctaDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new InlineSuggestion(textInfoDecode, ctaDecode, strDecode, strDecode2, analyticsDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        InlineSuggestion inlineSuggestion = (InlineSuggestion) obj;
        if (inlineSuggestion.getSuggestion_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, inlineSuggestion.getSuggestion_text());
        }
        if (inlineSuggestion.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 2, inlineSuggestion.getCta());
        }
        if (!Intrinsics.e(inlineSuggestion.getPrefix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, inlineSuggestion.getPrefix_icon());
        }
        if (!Intrinsics.e(inlineSuggestion.getSuffix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, inlineSuggestion.getSuffix_icon());
        }
        if (inlineSuggestion.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 5, inlineSuggestion.getAnalytics());
        }
        protoWriter.writeBytes(inlineSuggestion.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        InlineSuggestion inlineSuggestion = (InlineSuggestion) obj;
        int iE = inlineSuggestion.unknownFields().e();
        if (inlineSuggestion.getSuggestion_text() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, inlineSuggestion.getSuggestion_text());
        }
        if (inlineSuggestion.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(2, inlineSuggestion.getCta());
        }
        if (!Intrinsics.e(inlineSuggestion.getPrefix_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, inlineSuggestion.getPrefix_icon());
        }
        if (!Intrinsics.e(inlineSuggestion.getSuffix_icon(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, inlineSuggestion.getSuffix_icon());
        }
        return inlineSuggestion.getAnalytics() != null ? Analytics.ADAPTER.encodedSizeWithTag(5, inlineSuggestion.getAnalytics()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        InlineSuggestion inlineSuggestion = (InlineSuggestion) obj;
        TextInfo suggestion_text = inlineSuggestion.getSuggestion_text();
        TextInfo textInfoRedact = suggestion_text != null ? TextInfo.ADAPTER.redact(suggestion_text) : null;
        Cta cta = inlineSuggestion.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        Analytics analytics = inlineSuggestion.getAnalytics();
        return InlineSuggestion.a(inlineSuggestion, textInfoRedact, ctaRedact, analytics != null ? Analytics.ADAPTER.redact(analytics) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        InlineSuggestion inlineSuggestion = (InlineSuggestion) obj;
        reverseProtoWriter.writeBytes(inlineSuggestion.unknownFields());
        if (inlineSuggestion.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 5, inlineSuggestion.getAnalytics());
        }
        if (!Intrinsics.e(inlineSuggestion.getSuffix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, inlineSuggestion.getSuffix_icon());
        }
        if (!Intrinsics.e(inlineSuggestion.getPrefix_icon(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, inlineSuggestion.getPrefix_icon());
        }
        if (inlineSuggestion.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 2, inlineSuggestion.getCta());
        }
        if (inlineSuggestion.getSuggestion_text() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, inlineSuggestion.getSuggestion_text());
        }
    }
}
