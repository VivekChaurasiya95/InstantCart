package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.gandalf.widgets.v2.Layout;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class u2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        Layout.CornerRadius cornerRadiusDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DiscoverCardLayout(itemStyleDecode, cornerRadiusDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                cornerRadiusDecode = Layout.CornerRadius.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DiscoverCardLayout discoverCardLayout = (DiscoverCardLayout) obj;
        if (discoverCardLayout.getCard_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 1, discoverCardLayout.getCard_style());
        }
        if (discoverCardLayout.getCard_corner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(protoWriter, 2, discoverCardLayout.getCard_corner_radius());
        }
        protoWriter.writeBytes(discoverCardLayout.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DiscoverCardLayout discoverCardLayout = (DiscoverCardLayout) obj;
        int iE = discoverCardLayout.unknownFields().e();
        if (discoverCardLayout.getCard_style() != null) {
            iE += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(1, discoverCardLayout.getCard_style());
        }
        return discoverCardLayout.getCard_corner_radius() != null ? Layout.CornerRadius.ADAPTER.encodedSizeWithTag(2, discoverCardLayout.getCard_corner_radius()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DiscoverCardLayout discoverCardLayout = (DiscoverCardLayout) obj;
        ImageInfoLayoutCard.ItemStyle card_style = discoverCardLayout.getCard_style();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = card_style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(card_style) : null;
        Layout.CornerRadius card_corner_radius = discoverCardLayout.getCard_corner_radius();
        return new DiscoverCardLayout(itemStyleRedact, card_corner_radius != null ? Layout.CornerRadius.ADAPTER.redact(card_corner_radius) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DiscoverCardLayout discoverCardLayout = (DiscoverCardLayout) obj;
        reverseProtoWriter.writeBytes(discoverCardLayout.unknownFields());
        if (discoverCardLayout.getCard_corner_radius() != null) {
            Layout.CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 2, discoverCardLayout.getCard_corner_radius());
        }
        if (discoverCardLayout.getCard_style() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 1, discoverCardLayout.getCard_style());
        }
    }
}
