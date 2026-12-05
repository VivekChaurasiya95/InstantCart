package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class el extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SearchBarSuggestions(arrayList, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Suggestion.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SearchBarSuggestions searchBarSuggestions = (SearchBarSuggestions) obj;
        Suggestion.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, searchBarSuggestions.getSuggestions());
        if (!Intrinsics.e(searchBarSuggestions.getSearch_bar_pre_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, searchBarSuggestions.getSearch_bar_pre_text());
        }
        protoWriter.writeBytes(searchBarSuggestions.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SearchBarSuggestions searchBarSuggestions = (SearchBarSuggestions) obj;
        int iEncodedSizeWithTag = Suggestion.ADAPTER.asRepeated().encodedSizeWithTag(1, searchBarSuggestions.getSuggestions()) + searchBarSuggestions.unknownFields().e();
        return !Intrinsics.e(searchBarSuggestions.getSearch_bar_pre_text(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, searchBarSuggestions.getSearch_bar_pre_text()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SearchBarSuggestions searchBarSuggestions = (SearchBarSuggestions) obj;
        return SearchBarSuggestions.a(searchBarSuggestions, Internal.m256redactElements(searchBarSuggestions.getSuggestions(), Suggestion.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SearchBarSuggestions searchBarSuggestions = (SearchBarSuggestions) obj;
        reverseProtoWriter.writeBytes(searchBarSuggestions.unknownFields());
        if (!Intrinsics.e(searchBarSuggestions.getSearch_bar_pre_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, searchBarSuggestions.getSearch_bar_pre_text());
        }
        Suggestion.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, searchBarSuggestions.getSuggestions());
    }
}
