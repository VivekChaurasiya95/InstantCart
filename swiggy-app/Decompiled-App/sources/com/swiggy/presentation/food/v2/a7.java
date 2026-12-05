package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        WidgetType.WIDGET_TYPE_INVALID widget_type_invalid = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        int iIntValue = 0;
        WidgetType widgetTypeDecode = widget_type_invalid;
        CrossSellTable crossSellTableDecode = null;
        TextInfo textInfoDecode2 = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MenuCrossSell(crossSellTableDecode, strDecode, textInfoDecode2, textInfoDecode, strDecode2, iIntValue, widgetTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    crossSellTableDecode = CrossSellTable.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 7:
                    try {
                        widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MenuCrossSell menuCrossSell = (MenuCrossSell) obj;
        if (menuCrossSell.getCross_sell() != null) {
            CrossSellTable.ADAPTER.encodeWithTag(protoWriter, 1, menuCrossSell.getCross_sell());
        }
        if (!Intrinsics.e(menuCrossSell.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, menuCrossSell.getTitle());
        }
        if (menuCrossSell.getTitle_v2() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 3, menuCrossSell.getTitle_v2());
        }
        if (menuCrossSell.getDescription_v2() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 4, menuCrossSell.getDescription_v2());
        }
        if (!Intrinsics.e(menuCrossSell.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, menuCrossSell.getImage_url());
        }
        if (menuCrossSell.getFrequency_capping() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(menuCrossSell.getFrequency_capping()));
        }
        if (!Intrinsics.e(menuCrossSell.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 7, menuCrossSell.getWidget_type());
        }
        protoWriter.writeBytes(menuCrossSell.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MenuCrossSell menuCrossSell = (MenuCrossSell) obj;
        int iE = menuCrossSell.unknownFields().e();
        if (menuCrossSell.getCross_sell() != null) {
            iE += CrossSellTable.ADAPTER.encodedSizeWithTag(1, menuCrossSell.getCross_sell());
        }
        if (!Intrinsics.e(menuCrossSell.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, menuCrossSell.getTitle());
        }
        if (menuCrossSell.getTitle_v2() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(3, menuCrossSell.getTitle_v2());
        }
        if (menuCrossSell.getDescription_v2() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(4, menuCrossSell.getDescription_v2());
        }
        if (!Intrinsics.e(menuCrossSell.getImage_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, menuCrossSell.getImage_url());
        }
        if (menuCrossSell.getFrequency_capping() != 0) {
            iE += ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(menuCrossSell.getFrequency_capping()));
        }
        return !Intrinsics.e(menuCrossSell.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE) ? WidgetType.ADAPTER.encodedSizeWithTag(7, menuCrossSell.getWidget_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MenuCrossSell menuCrossSell = (MenuCrossSell) obj;
        CrossSellTable cross_sell = menuCrossSell.getCross_sell();
        CrossSellTable crossSellTableRedact = cross_sell != null ? CrossSellTable.ADAPTER.redact(cross_sell) : null;
        TextInfo title_v2 = menuCrossSell.getTitle_v2();
        TextInfo textInfoRedact = title_v2 != null ? TextInfo.ADAPTER.redact(title_v2) : null;
        TextInfo description_v2 = menuCrossSell.getDescription_v2();
        return MenuCrossSell.a(menuCrossSell, crossSellTableRedact, textInfoRedact, description_v2 != null ? TextInfo.ADAPTER.redact(description_v2) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MenuCrossSell menuCrossSell = (MenuCrossSell) obj;
        reverseProtoWriter.writeBytes(menuCrossSell.unknownFields());
        if (!Intrinsics.e(menuCrossSell.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, menuCrossSell.getWidget_type());
        }
        if (menuCrossSell.getFrequency_capping() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 6, Integer.valueOf(menuCrossSell.getFrequency_capping()));
        }
        if (!Intrinsics.e(menuCrossSell.getImage_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, menuCrossSell.getImage_url());
        }
        if (menuCrossSell.getDescription_v2() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 4, menuCrossSell.getDescription_v2());
        }
        if (menuCrossSell.getTitle_v2() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, menuCrossSell.getTitle_v2());
        }
        if (!Intrinsics.e(menuCrossSell.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, menuCrossSell.getTitle());
        }
        if (menuCrossSell.getCross_sell() != null) {
            CrossSellTable.ADAPTER.encodeWithTag(reverseProtoWriter, 1, menuCrossSell.getCross_sell());
        }
    }
}
