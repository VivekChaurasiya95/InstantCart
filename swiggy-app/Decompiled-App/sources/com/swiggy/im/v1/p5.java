package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.CornerRadius;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class p5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        ItemStyle itemStyleDecode = null;
        CornerRadius cornerRadiusDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ThemeSelector(itemStyleDecode, cornerRadiusDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                itemStyleDecode = ItemStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                cornerRadiusDecode = CornerRadius.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(GiftCardTheme.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ThemeSelector themeSelector = (ThemeSelector) obj;
        if (themeSelector.getItem_style() != null) {
            ItemStyle.ADAPTER.encodeWithTag(protoWriter, 1, themeSelector.getItem_style());
        }
        if (themeSelector.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(protoWriter, 2, themeSelector.getCorner_radius());
        }
        GiftCardTheme.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, themeSelector.getThemes());
        protoWriter.writeBytes(themeSelector.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ThemeSelector themeSelector = (ThemeSelector) obj;
        int iE = themeSelector.unknownFields().e();
        if (themeSelector.getItem_style() != null) {
            iE += ItemStyle.ADAPTER.encodedSizeWithTag(1, themeSelector.getItem_style());
        }
        if (themeSelector.getCorner_radius() != null) {
            iE += CornerRadius.ADAPTER.encodedSizeWithTag(2, themeSelector.getCorner_radius());
        }
        return GiftCardTheme.ADAPTER.asRepeated().encodedSizeWithTag(3, themeSelector.getThemes()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ThemeSelector themeSelector = (ThemeSelector) obj;
        ItemStyle item_style = themeSelector.getItem_style();
        ItemStyle itemStyleRedact = item_style != null ? ItemStyle.ADAPTER.redact(item_style) : null;
        CornerRadius corner_radius = themeSelector.getCorner_radius();
        return new ThemeSelector(itemStyleRedact, corner_radius != null ? CornerRadius.ADAPTER.redact(corner_radius) : null, Internal.m256redactElements(themeSelector.getThemes(), GiftCardTheme.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ThemeSelector themeSelector = (ThemeSelector) obj;
        reverseProtoWriter.writeBytes(themeSelector.unknownFields());
        GiftCardTheme.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, themeSelector.getThemes());
        if (themeSelector.getCorner_radius() != null) {
            CornerRadius.ADAPTER.encodeWithTag(reverseProtoWriter, 2, themeSelector.getCorner_radius());
        }
        if (themeSelector.getItem_style() != null) {
            ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 1, themeSelector.getItem_style());
        }
    }
}
