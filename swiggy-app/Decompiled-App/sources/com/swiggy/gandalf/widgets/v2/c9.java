package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Style styleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new GlobalAutoSuggestionList(arrayList, styleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(GlobalAutoSuggestion.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                styleDecode = Style.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        GlobalAutoSuggestionList globalAutoSuggestionList = (GlobalAutoSuggestionList) obj;
        GlobalAutoSuggestion.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, globalAutoSuggestionList.getSuggestion_list());
        if (globalAutoSuggestionList.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(protoWriter, 2, globalAutoSuggestionList.getStyle());
        }
        protoWriter.writeBytes(globalAutoSuggestionList.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        GlobalAutoSuggestionList globalAutoSuggestionList = (GlobalAutoSuggestionList) obj;
        int iEncodedSizeWithTag = GlobalAutoSuggestion.ADAPTER.asRepeated().encodedSizeWithTag(1, globalAutoSuggestionList.getSuggestion_list()) + globalAutoSuggestionList.unknownFields().e();
        return globalAutoSuggestionList.getStyle() != null ? Style.ADAPTER.encodedSizeWithTag(2, globalAutoSuggestionList.getStyle()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        GlobalAutoSuggestionList globalAutoSuggestionList = (GlobalAutoSuggestionList) obj;
        List listM256redactElements = Internal.m256redactElements(globalAutoSuggestionList.getSuggestion_list(), GlobalAutoSuggestion.ADAPTER);
        Style style = globalAutoSuggestionList.getStyle();
        return new GlobalAutoSuggestionList(listM256redactElements, style != null ? Style.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        GlobalAutoSuggestionList globalAutoSuggestionList = (GlobalAutoSuggestionList) obj;
        reverseProtoWriter.writeBytes(globalAutoSuggestionList.unknownFields());
        if (globalAutoSuggestionList.getStyle() != null) {
            Style.ADAPTER.encodeWithTag(reverseProtoWriter, 2, globalAutoSuggestionList.getStyle());
        }
        GlobalAutoSuggestion.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, globalAutoSuggestionList.getSuggestion_list());
    }
}
