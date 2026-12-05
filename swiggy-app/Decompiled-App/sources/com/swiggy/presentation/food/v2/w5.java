package com.swiggy.presentation.food.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.DynamicInfoV2;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ItemCategoryCreative.CreativeType creativeTypeDecode = ItemCategoryCreative.CreativeType.CREATIVE_TYPE_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        com.swiggy.gandalf.widgets.v2.Style styleDecode = null;
        while (true) {
            String str = strDecode;
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag == -1) {
                    return new ItemCategoryCreative(str, styleDecode, creativeTypeDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
                }
                if (iNextTag != 1) {
                    if (iNextTag == 2) {
                        styleDecode = com.swiggy.gandalf.widgets.v2.Style.ADAPTER.decode(protoReader);
                    } else if (iNextTag == 3) {
                        try {
                            creativeTypeDecode = ItemCategoryCreative.CreativeType.ADAPTER.decode(protoReader);
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                    } else if (iNextTag != 4) {
                        protoReader.readUnknownField(iNextTag);
                    } else {
                        arrayList.add(DynamicInfoV2.ADAPTER.decode(protoReader));
                    }
                }
            }
            strDecode = ProtoAdapter.STRING.decode(protoReader);
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCategoryCreative itemCategoryCreative = (ItemCategoryCreative) obj;
        if (!Intrinsics.e(itemCategoryCreative.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, itemCategoryCreative.getCreative_id());
        }
        if (itemCategoryCreative.getStyle() != null) {
            com.swiggy.gandalf.widgets.v2.Style.ADAPTER.encodeWithTag(protoWriter, 2, itemCategoryCreative.getStyle());
        }
        if (!Intrinsics.e(itemCategoryCreative.getCreative_type(), ItemCategoryCreative.CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            ItemCategoryCreative.CreativeType.ADAPTER.encodeWithTag(protoWriter, 3, itemCategoryCreative.getCreative_type());
        }
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, itemCategoryCreative.getDynamic_info_v2());
        protoWriter.writeBytes(itemCategoryCreative.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCategoryCreative itemCategoryCreative = (ItemCategoryCreative) obj;
        int iE = itemCategoryCreative.unknownFields().e();
        if (!Intrinsics.e(itemCategoryCreative.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, itemCategoryCreative.getCreative_id());
        }
        if (itemCategoryCreative.getStyle() != null) {
            iE += com.swiggy.gandalf.widgets.v2.Style.ADAPTER.encodedSizeWithTag(2, itemCategoryCreative.getStyle());
        }
        if (!Intrinsics.e(itemCategoryCreative.getCreative_type(), ItemCategoryCreative.CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            iE += ItemCategoryCreative.CreativeType.ADAPTER.encodedSizeWithTag(3, itemCategoryCreative.getCreative_type());
        }
        return DynamicInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(4, itemCategoryCreative.getDynamic_info_v2()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemCategoryCreative itemCategoryCreative = (ItemCategoryCreative) obj;
        com.swiggy.gandalf.widgets.v2.Style style = itemCategoryCreative.getStyle();
        return ItemCategoryCreative.a(itemCategoryCreative, style != null ? com.swiggy.gandalf.widgets.v2.Style.ADAPTER.redact(style) : null, Internal.m256redactElements(itemCategoryCreative.getDynamic_info_v2(), DynamicInfoV2.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCategoryCreative itemCategoryCreative = (ItemCategoryCreative) obj;
        reverseProtoWriter.writeBytes(itemCategoryCreative.unknownFields());
        DynamicInfoV2.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, itemCategoryCreative.getDynamic_info_v2());
        if (!Intrinsics.e(itemCategoryCreative.getCreative_type(), ItemCategoryCreative.CreativeType.CREATIVE_TYPE_INVALID.INSTANCE)) {
            ItemCategoryCreative.CreativeType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, itemCategoryCreative.getCreative_type());
        }
        if (itemCategoryCreative.getStyle() != null) {
            com.swiggy.gandalf.widgets.v2.Style.ADAPTER.encodeWithTag(reverseProtoWriter, 2, itemCategoryCreative.getStyle());
        }
        if (Intrinsics.e(itemCategoryCreative.getCreative_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, itemCategoryCreative.getCreative_id());
    }
}
