package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class il extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        Analytics analyticsDecode = null;
        Cta ctaDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SearchSuggestionTooltip(strDecode, strDecode3, strDecode2, analyticsDecode, ctaDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 4) {
                analyticsDecode = Analytics.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SearchSuggestionTooltip searchSuggestionTooltip = (SearchSuggestionTooltip) obj;
        if (!Intrinsics.e(searchSuggestionTooltip.getText(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, searchSuggestionTooltip.getText());
        }
        if (!Intrinsics.e(searchSuggestionTooltip.getTex_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, searchSuggestionTooltip.getTex_color());
        }
        if (!Intrinsics.e(searchSuggestionTooltip.getText_font_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, searchSuggestionTooltip.getText_font_name());
        }
        if (searchSuggestionTooltip.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 4, searchSuggestionTooltip.getAnalytics());
        }
        if (searchSuggestionTooltip.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 5, searchSuggestionTooltip.getCta());
        }
        protoWriter.writeBytes(searchSuggestionTooltip.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SearchSuggestionTooltip searchSuggestionTooltip = (SearchSuggestionTooltip) obj;
        int iE = searchSuggestionTooltip.unknownFields().e();
        if (!Intrinsics.e(searchSuggestionTooltip.getText(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, searchSuggestionTooltip.getText());
        }
        if (!Intrinsics.e(searchSuggestionTooltip.getTex_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, searchSuggestionTooltip.getTex_color());
        }
        if (!Intrinsics.e(searchSuggestionTooltip.getText_font_name(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, searchSuggestionTooltip.getText_font_name());
        }
        if (searchSuggestionTooltip.getAnalytics() != null) {
            iE += Analytics.ADAPTER.encodedSizeWithTag(4, searchSuggestionTooltip.getAnalytics());
        }
        return searchSuggestionTooltip.getCta() != null ? Cta.ADAPTER.encodedSizeWithTag(5, searchSuggestionTooltip.getCta()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SearchSuggestionTooltip searchSuggestionTooltip = (SearchSuggestionTooltip) obj;
        Analytics analytics = searchSuggestionTooltip.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        Cta cta = searchSuggestionTooltip.getCta();
        return SearchSuggestionTooltip.a(searchSuggestionTooltip, analyticsRedact, cta != null ? Cta.ADAPTER.redact(cta) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SearchSuggestionTooltip searchSuggestionTooltip = (SearchSuggestionTooltip) obj;
        reverseProtoWriter.writeBytes(searchSuggestionTooltip.unknownFields());
        if (searchSuggestionTooltip.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 5, searchSuggestionTooltip.getCta());
        }
        if (searchSuggestionTooltip.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 4, searchSuggestionTooltip.getAnalytics());
        }
        if (!Intrinsics.e(searchSuggestionTooltip.getText_font_name(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, searchSuggestionTooltip.getText_font_name());
        }
        if (!Intrinsics.e(searchSuggestionTooltip.getTex_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, searchSuggestionTooltip.getTex_color());
        }
        if (Intrinsics.e(searchSuggestionTooltip.getText(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, searchSuggestionTooltip.getText());
    }
}
