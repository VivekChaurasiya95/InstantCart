package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class o4 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        WidgetType.WIDGET_TYPE_INVALID widget_type_invalid = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        FreebieOffer freebieOfferDecode = null;
        Dish dishDecode = null;
        WidgetType widgetTypeDecode = widget_type_invalid;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new FreebieItem(strDecode4, strDecode, strDecode2, strDecode3, freebieOfferDecode, dishDecode, widgetTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    freebieOfferDecode = FreebieOffer.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    dishDecode = Dish.ADAPTER.decode(protoReader);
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
        FreebieItem freebieItem = (FreebieItem) obj;
        if (!Intrinsics.e(freebieItem.getWidget_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, freebieItem.getWidget_id());
        }
        if (!Intrinsics.e(freebieItem.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, freebieItem.getTitle());
        }
        if (!Intrinsics.e(freebieItem.getUnlocked_lottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, freebieItem.getUnlocked_lottie());
        }
        if (!Intrinsics.e(freebieItem.getLocked_lottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, freebieItem.getLocked_lottie());
        }
        if (freebieItem.getOffer() != null) {
            FreebieOffer.ADAPTER.encodeWithTag(protoWriter, 5, freebieItem.getOffer());
        }
        if (freebieItem.getItem() != null) {
            Dish.ADAPTER.encodeWithTag(protoWriter, 6, freebieItem.getItem());
        }
        if (!Intrinsics.e(freebieItem.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 7, freebieItem.getWidget_type());
        }
        protoWriter.writeBytes(freebieItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        FreebieItem freebieItem = (FreebieItem) obj;
        int iE = freebieItem.unknownFields().e();
        if (!Intrinsics.e(freebieItem.getWidget_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, freebieItem.getWidget_id());
        }
        if (!Intrinsics.e(freebieItem.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, freebieItem.getTitle());
        }
        if (!Intrinsics.e(freebieItem.getUnlocked_lottie(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, freebieItem.getUnlocked_lottie());
        }
        if (!Intrinsics.e(freebieItem.getLocked_lottie(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, freebieItem.getLocked_lottie());
        }
        if (freebieItem.getOffer() != null) {
            iE += FreebieOffer.ADAPTER.encodedSizeWithTag(5, freebieItem.getOffer());
        }
        if (freebieItem.getItem() != null) {
            iE += Dish.ADAPTER.encodedSizeWithTag(6, freebieItem.getItem());
        }
        return !Intrinsics.e(freebieItem.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE) ? WidgetType.ADAPTER.encodedSizeWithTag(7, freebieItem.getWidget_type()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        FreebieItem freebieItem = (FreebieItem) obj;
        FreebieOffer offer = freebieItem.getOffer();
        FreebieOffer freebieOfferRedact = offer != null ? FreebieOffer.ADAPTER.redact(offer) : null;
        Dish item = freebieItem.getItem();
        return FreebieItem.a(freebieItem, freebieOfferRedact, item != null ? Dish.ADAPTER.redact(item) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        FreebieItem freebieItem = (FreebieItem) obj;
        reverseProtoWriter.writeBytes(freebieItem.unknownFields());
        if (!Intrinsics.e(freebieItem.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 7, freebieItem.getWidget_type());
        }
        if (freebieItem.getItem() != null) {
            Dish.ADAPTER.encodeWithTag(reverseProtoWriter, 6, freebieItem.getItem());
        }
        if (freebieItem.getOffer() != null) {
            FreebieOffer.ADAPTER.encodeWithTag(reverseProtoWriter, 5, freebieItem.getOffer());
        }
        if (!Intrinsics.e(freebieItem.getLocked_lottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, freebieItem.getLocked_lottie());
        }
        if (!Intrinsics.e(freebieItem.getUnlocked_lottie(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, freebieItem.getUnlocked_lottie());
        }
        if (!Intrinsics.e(freebieItem.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, freebieItem.getTitle());
        }
        if (Intrinsics.e(freebieItem.getWidget_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, freebieItem.getWidget_id());
    }
}
