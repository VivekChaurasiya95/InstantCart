package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class xa extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ImageInfoLayoutCard.WidgetType widgetTypeDecode = ImageInfoLayoutCard.WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ImageInfoLayoutCard(arrayList, itemStyleDecode, widgetTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(ImageInfoLayoutCard.ImageCardInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    widgetTypeDecode = ImageInfoLayoutCard.WidgetType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ImageInfoLayoutCard imageInfoLayoutCard = (ImageInfoLayoutCard) obj;
        ImageInfoLayoutCard.ImageCardInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, imageInfoLayoutCard.getInfo());
        if (imageInfoLayoutCard.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 3, imageInfoLayoutCard.getStyle());
        }
        if (!Intrinsics.e(imageInfoLayoutCard.getWidget_type(), ImageInfoLayoutCard.WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            ImageInfoLayoutCard.WidgetType.ADAPTER.encodeWithTag(protoWriter, 4, imageInfoLayoutCard.getWidget_type());
        }
        protoWriter.writeBytes(imageInfoLayoutCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ImageInfoLayoutCard imageInfoLayoutCard = (ImageInfoLayoutCard) obj;
        int iEncodedSizeWithTag = ImageInfoLayoutCard.ImageCardInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, imageInfoLayoutCard.getInfo()) + imageInfoLayoutCard.unknownFields().e();
        if (imageInfoLayoutCard.getStyle() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(3, imageInfoLayoutCard.getStyle());
        }
        return !Intrinsics.e(imageInfoLayoutCard.getWidget_type(), ImageInfoLayoutCard.WidgetType.WIDGET_TYPE_INVALID.INSTANCE) ? ImageInfoLayoutCard.WidgetType.ADAPTER.encodedSizeWithTag(4, imageInfoLayoutCard.getWidget_type()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ImageInfoLayoutCard imageInfoLayoutCard = (ImageInfoLayoutCard) obj;
        List listM256redactElements = Internal.m256redactElements(imageInfoLayoutCard.getInfo(), ImageInfoLayoutCard.ImageCardInfo.ADAPTER);
        ImageInfoLayoutCard.ItemStyle style = imageInfoLayoutCard.getStyle();
        return ImageInfoLayoutCard.a(imageInfoLayoutCard, listM256redactElements, style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ImageInfoLayoutCard imageInfoLayoutCard = (ImageInfoLayoutCard) obj;
        reverseProtoWriter.writeBytes(imageInfoLayoutCard.unknownFields());
        if (!Intrinsics.e(imageInfoLayoutCard.getWidget_type(), ImageInfoLayoutCard.WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            ImageInfoLayoutCard.WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 4, imageInfoLayoutCard.getWidget_type());
        }
        if (imageInfoLayoutCard.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, imageInfoLayoutCard.getStyle());
        }
        ImageInfoLayoutCard.ImageCardInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, imageInfoLayoutCard.getInfo());
    }
}
