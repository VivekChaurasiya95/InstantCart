package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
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
public final class f7 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ImageSize imageSizeDecode = ImageSize.IMAGE_SIZE_INVALID.INSTANCE;
        WidgetType widgetTypeDecode = WidgetType.WIDGET_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        while (true) {
            WidgetType widgetType = widgetTypeDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new MenuReorder(strDecode, strDecode2, arrayList, imageSizeDecode, strDecode3, widgetType, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                switch (iNextTag) {
                    case 1:
                        strDecode = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        arrayList.add(Dish.ADAPTER.decode(protoReader));
                        break;
                    case 4:
                        try {
                            imageSizeDecode = ImageSize.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                        break;
                    case 5:
                        strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        try {
                            widgetTypeDecode = WidgetType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e3) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e3.value));
                        }
                        break;
                    default:
                        protoReader.readUnknownField(iNextTag);
                        break;
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MenuReorder menuReorder = (MenuReorder) obj;
        if (!Intrinsics.e(menuReorder.getName(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, menuReorder.getName());
        }
        if (!Intrinsics.e(menuReorder.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, menuReorder.getSubtitle());
        }
        Dish.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, menuReorder.getDishes());
        if (!Intrinsics.e(menuReorder.getImage_size(), ImageSize.IMAGE_SIZE_INVALID.INSTANCE)) {
            ImageSize.ADAPTER.encodeWithTag(protoWriter, 4, menuReorder.getImage_size());
        }
        if (!Intrinsics.e(menuReorder.getScroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, menuReorder.getScroll_identifier());
        }
        if (!Intrinsics.e(menuReorder.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(protoWriter, 6, menuReorder.getWidget_type());
        }
        protoWriter.writeBytes(menuReorder.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MenuReorder menuReorder = (MenuReorder) obj;
        int iE = menuReorder.unknownFields().e();
        if (!Intrinsics.e(menuReorder.getName(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, menuReorder.getName());
        }
        if (!Intrinsics.e(menuReorder.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, menuReorder.getSubtitle());
        }
        int iEncodedSizeWithTag = Dish.ADAPTER.asRepeated().encodedSizeWithTag(3, menuReorder.getDishes()) + iE;
        if (!Intrinsics.e(menuReorder.getImage_size(), ImageSize.IMAGE_SIZE_INVALID.INSTANCE)) {
            iEncodedSizeWithTag += ImageSize.ADAPTER.encodedSizeWithTag(4, menuReorder.getImage_size());
        }
        if (!Intrinsics.e(menuReorder.getScroll_identifier(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(5, menuReorder.getScroll_identifier());
        }
        return !Intrinsics.e(menuReorder.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE) ? WidgetType.ADAPTER.encodedSizeWithTag(6, menuReorder.getWidget_type()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MenuReorder menuReorder = (MenuReorder) obj;
        return MenuReorder.a(menuReorder, Internal.m256redactElements(menuReorder.getDishes(), Dish.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MenuReorder menuReorder = (MenuReorder) obj;
        reverseProtoWriter.writeBytes(menuReorder.unknownFields());
        if (!Intrinsics.e(menuReorder.getWidget_type(), WidgetType.WIDGET_TYPE_INVALID.INSTANCE)) {
            WidgetType.ADAPTER.encodeWithTag(reverseProtoWriter, 6, menuReorder.getWidget_type());
        }
        if (!Intrinsics.e(menuReorder.getScroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, menuReorder.getScroll_identifier());
        }
        if (!Intrinsics.e(menuReorder.getImage_size(), ImageSize.IMAGE_SIZE_INVALID.INSTANCE)) {
            ImageSize.ADAPTER.encodeWithTag(reverseProtoWriter, 4, menuReorder.getImage_size());
        }
        Dish.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, menuReorder.getDishes());
        if (!Intrinsics.e(menuReorder.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, menuReorder.getSubtitle());
        }
        if (Intrinsics.e(menuReorder.getName(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, menuReorder.getName());
    }
}
