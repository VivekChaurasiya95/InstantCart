package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ni extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        BusinessLine businessLineDecode = BusinessLine.BUSINESS_LINE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        int iIntValue = 0;
        while (true) {
            String str = strDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new PreSearchSuggestions(str, arrayList, businessLineDecode, iIntValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag != 1) {
                    if (iNextTag == 2) {
                        arrayList.add(Suggestions.ADAPTER.decode(protoReader));
                    } else if (iNextTag == 3) {
                        try {
                            businessLineDecode = BusinessLine.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                    } else if (iNextTag != 4) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    }
                }
            }
            strDecode = ProtoAdapter.STRING.decode(protoReader);
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PreSearchSuggestions preSearchSuggestions = (PreSearchSuggestions) obj;
        if (!Intrinsics.e(preSearchSuggestions.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, preSearchSuggestions.getTitle());
        }
        Suggestions.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, preSearchSuggestions.getSuggestions());
        if (!Intrinsics.e(preSearchSuggestions.getBusiness_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            BusinessLine.ADAPTER.encodeWithTag(protoWriter, 3, preSearchSuggestions.getBusiness_line());
        }
        if (preSearchSuggestions.getSuggestion_text_truncate_limit() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(preSearchSuggestions.getSuggestion_text_truncate_limit()));
        }
        protoWriter.writeBytes(preSearchSuggestions.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PreSearchSuggestions preSearchSuggestions = (PreSearchSuggestions) obj;
        int iE = preSearchSuggestions.unknownFields().e();
        if (!Intrinsics.e(preSearchSuggestions.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, preSearchSuggestions.getTitle());
        }
        int iEncodedSizeWithTag = Suggestions.ADAPTER.asRepeated().encodedSizeWithTag(2, preSearchSuggestions.getSuggestions()) + iE;
        if (!Intrinsics.e(preSearchSuggestions.getBusiness_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += BusinessLine.ADAPTER.encodedSizeWithTag(3, preSearchSuggestions.getBusiness_line());
        }
        return preSearchSuggestions.getSuggestion_text_truncate_limit() != 0 ? ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(preSearchSuggestions.getSuggestion_text_truncate_limit())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PreSearchSuggestions preSearchSuggestions = (PreSearchSuggestions) obj;
        return PreSearchSuggestions.a(preSearchSuggestions, Internal.m256redactElements(preSearchSuggestions.getSuggestions(), Suggestions.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PreSearchSuggestions preSearchSuggestions = (PreSearchSuggestions) obj;
        reverseProtoWriter.writeBytes(preSearchSuggestions.unknownFields());
        if (preSearchSuggestions.getSuggestion_text_truncate_limit() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 4, Integer.valueOf(preSearchSuggestions.getSuggestion_text_truncate_limit()));
        }
        if (!Intrinsics.e(preSearchSuggestions.getBusiness_line(), BusinessLine.BUSINESS_LINE_INVALID.INSTANCE)) {
            BusinessLine.ADAPTER.encodeWithTag(reverseProtoWriter, 3, preSearchSuggestions.getBusiness_line());
        }
        Suggestions.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, preSearchSuggestions.getSuggestions());
        if (Intrinsics.e(preSearchSuggestions.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, preSearchSuggestions.getTitle());
    }
}
