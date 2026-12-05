package com.swiggy.im.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        TopPicksCard.ViewType viewTypeDecode = TopPicksCard.ViewType.VIEW_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new TopPicksCard(arrayList, itemStyleDecode, viewTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(TopPicksCard.TopPicksInfoCard.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    viewTypeDecode = TopPicksCard.ViewType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        TopPicksCard topPicksCard = (TopPicksCard) obj;
        TopPicksCard.TopPicksInfoCard.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, topPicksCard.getCards());
        if (topPicksCard.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 2, topPicksCard.getStyle());
        }
        if (!Intrinsics.e(topPicksCard.getView_type(), TopPicksCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            TopPicksCard.ViewType.ADAPTER.encodeWithTag(protoWriter, 3, topPicksCard.getView_type());
        }
        protoWriter.writeBytes(topPicksCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        TopPicksCard topPicksCard = (TopPicksCard) obj;
        int iEncodedSizeWithTag = TopPicksCard.TopPicksInfoCard.ADAPTER.asRepeated().encodedSizeWithTag(1, topPicksCard.getCards()) + topPicksCard.unknownFields().e();
        if (topPicksCard.getStyle() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(2, topPicksCard.getStyle());
        }
        return !Intrinsics.e(topPicksCard.getView_type(), TopPicksCard.ViewType.VIEW_TYPE_INVALID.INSTANCE) ? TopPicksCard.ViewType.ADAPTER.encodedSizeWithTag(3, topPicksCard.getView_type()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        TopPicksCard topPicksCard = (TopPicksCard) obj;
        List listM256redactElements = Internal.m256redactElements(topPicksCard.getCards(), TopPicksCard.TopPicksInfoCard.ADAPTER);
        ImageInfoLayoutCard.ItemStyle style = topPicksCard.getStyle();
        return TopPicksCard.a(topPicksCard, listM256redactElements, style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        TopPicksCard topPicksCard = (TopPicksCard) obj;
        reverseProtoWriter.writeBytes(topPicksCard.unknownFields());
        if (!Intrinsics.e(topPicksCard.getView_type(), TopPicksCard.ViewType.VIEW_TYPE_INVALID.INSTANCE)) {
            TopPicksCard.ViewType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, topPicksCard.getView_type());
        }
        if (topPicksCard.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, topPicksCard.getStyle());
        }
        TopPicksCard.TopPicksInfoCard.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, topPicksCard.getCards());
    }
}
