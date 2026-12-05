package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        SectionInfo sectionInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new HalfCardPopUpInfo(sectionInfoDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                sectionInfoDecode = SectionInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(SectionInfo.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        HalfCardPopUpInfo halfCardPopUpInfo = (HalfCardPopUpInfo) obj;
        if (halfCardPopUpInfo.getHalf_card_popup_header() != null) {
            SectionInfo.ADAPTER.encodeWithTag(protoWriter, 1, halfCardPopUpInfo.getHalf_card_popup_header());
        }
        SectionInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, halfCardPopUpInfo.getHalf_card_popup_description());
        protoWriter.writeBytes(halfCardPopUpInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        HalfCardPopUpInfo halfCardPopUpInfo = (HalfCardPopUpInfo) obj;
        int iE = halfCardPopUpInfo.unknownFields().e();
        if (halfCardPopUpInfo.getHalf_card_popup_header() != null) {
            iE += SectionInfo.ADAPTER.encodedSizeWithTag(1, halfCardPopUpInfo.getHalf_card_popup_header());
        }
        return SectionInfo.ADAPTER.asRepeated().encodedSizeWithTag(2, halfCardPopUpInfo.getHalf_card_popup_description()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        HalfCardPopUpInfo halfCardPopUpInfo = (HalfCardPopUpInfo) obj;
        SectionInfo half_card_popup_header = halfCardPopUpInfo.getHalf_card_popup_header();
        return new HalfCardPopUpInfo(half_card_popup_header != null ? SectionInfo.ADAPTER.redact(half_card_popup_header) : null, Internal.m256redactElements(halfCardPopUpInfo.getHalf_card_popup_description(), SectionInfo.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        HalfCardPopUpInfo halfCardPopUpInfo = (HalfCardPopUpInfo) obj;
        reverseProtoWriter.writeBytes(halfCardPopUpInfo.unknownFields());
        ProtoAdapter<SectionInfo> protoAdapter = SectionInfo.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 2, halfCardPopUpInfo.getHalf_card_popup_description());
        if (halfCardPopUpInfo.getHalf_card_popup_header() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 1, halfCardPopUpInfo.getHalf_card_popup_header());
        }
    }
}
