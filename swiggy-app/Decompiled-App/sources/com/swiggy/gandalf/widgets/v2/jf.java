package com.swiggy.gandalf.widgets.v2;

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
public final class jf extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        ImageInfoLayoutCard.ItemStyle itemStyleDecode = null;
        MultiTypeCreativeLayout multiTypeCreativeLayoutDecode = null;
        String strDecode = "";
        MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration creativeScrollConfigurationDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MultiTypeCreativeInfoWithStyle(arrayList, itemStyleDecode, creativeScrollConfigurationDecode, arrayList2, multiTypeCreativeLayoutDecode, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    arrayList.add(MultiTypeCreativeInfoWithStyle.MultiTypeCreative.ADAPTER.decode(protoReader));
                    break;
                case 2:
                    itemStyleDecode = ImageInfoLayoutCard.ItemStyle.ADAPTER.decode(protoReader);
                    break;
                case 3:
                    creativeScrollConfigurationDecode = MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    arrayList2.add(Tab.ADAPTER.decode(protoReader));
                    break;
                case 5:
                    multiTypeCreativeLayoutDecode = MultiTypeCreativeLayout.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MultiTypeCreativeInfoWithStyle multiTypeCreativeInfoWithStyle = (MultiTypeCreativeInfoWithStyle) obj;
        MultiTypeCreativeInfoWithStyle.MultiTypeCreative.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, multiTypeCreativeInfoWithStyle.getInfo());
        if (multiTypeCreativeInfoWithStyle.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(protoWriter, 2, multiTypeCreativeInfoWithStyle.getStyle());
        }
        if (multiTypeCreativeInfoWithStyle.getCreative_scroll_config() != null) {
            MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration.ADAPTER.encodeWithTag(protoWriter, 3, multiTypeCreativeInfoWithStyle.getCreative_scroll_config());
        }
        Tab.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, multiTypeCreativeInfoWithStyle.getTabs());
        if (multiTypeCreativeInfoWithStyle.getLayout() != null) {
            MultiTypeCreativeLayout.ADAPTER.encodeWithTag(protoWriter, 5, multiTypeCreativeInfoWithStyle.getLayout());
        }
        if (!Intrinsics.e(multiTypeCreativeInfoWithStyle.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, multiTypeCreativeInfoWithStyle.getId());
        }
        protoWriter.writeBytes(multiTypeCreativeInfoWithStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MultiTypeCreativeInfoWithStyle multiTypeCreativeInfoWithStyle = (MultiTypeCreativeInfoWithStyle) obj;
        int iEncodedSizeWithTag = MultiTypeCreativeInfoWithStyle.MultiTypeCreative.ADAPTER.asRepeated().encodedSizeWithTag(1, multiTypeCreativeInfoWithStyle.getInfo()) + multiTypeCreativeInfoWithStyle.unknownFields().e();
        if (multiTypeCreativeInfoWithStyle.getStyle() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.ItemStyle.ADAPTER.encodedSizeWithTag(2, multiTypeCreativeInfoWithStyle.getStyle());
        }
        if (multiTypeCreativeInfoWithStyle.getCreative_scroll_config() != null) {
            iEncodedSizeWithTag += MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration.ADAPTER.encodedSizeWithTag(3, multiTypeCreativeInfoWithStyle.getCreative_scroll_config());
        }
        int iEncodedSizeWithTag2 = Tab.ADAPTER.asRepeated().encodedSizeWithTag(4, multiTypeCreativeInfoWithStyle.getTabs()) + iEncodedSizeWithTag;
        if (multiTypeCreativeInfoWithStyle.getLayout() != null) {
            iEncodedSizeWithTag2 += MultiTypeCreativeLayout.ADAPTER.encodedSizeWithTag(5, multiTypeCreativeInfoWithStyle.getLayout());
        }
        return !Intrinsics.e(multiTypeCreativeInfoWithStyle.getId(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(6, multiTypeCreativeInfoWithStyle.getId()) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MultiTypeCreativeInfoWithStyle multiTypeCreativeInfoWithStyle = (MultiTypeCreativeInfoWithStyle) obj;
        List listM256redactElements = Internal.m256redactElements(multiTypeCreativeInfoWithStyle.getInfo(), MultiTypeCreativeInfoWithStyle.MultiTypeCreative.ADAPTER);
        ImageInfoLayoutCard.ItemStyle style = multiTypeCreativeInfoWithStyle.getStyle();
        ImageInfoLayoutCard.ItemStyle itemStyleRedact = style != null ? ImageInfoLayoutCard.ItemStyle.ADAPTER.redact(style) : null;
        MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration creative_scroll_config = multiTypeCreativeInfoWithStyle.getCreative_scroll_config();
        MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration creativeScrollConfigurationRedact = creative_scroll_config != null ? MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration.ADAPTER.redact(creative_scroll_config) : null;
        List listM256redactElements2 = Internal.m256redactElements(multiTypeCreativeInfoWithStyle.getTabs(), Tab.ADAPTER);
        MultiTypeCreativeLayout layout = multiTypeCreativeInfoWithStyle.getLayout();
        return MultiTypeCreativeInfoWithStyle.a(multiTypeCreativeInfoWithStyle, listM256redactElements, itemStyleRedact, creativeScrollConfigurationRedact, listM256redactElements2, layout != null ? MultiTypeCreativeLayout.ADAPTER.redact(layout) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MultiTypeCreativeInfoWithStyle multiTypeCreativeInfoWithStyle = (MultiTypeCreativeInfoWithStyle) obj;
        reverseProtoWriter.writeBytes(multiTypeCreativeInfoWithStyle.unknownFields());
        if (!Intrinsics.e(multiTypeCreativeInfoWithStyle.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, multiTypeCreativeInfoWithStyle.getId());
        }
        if (multiTypeCreativeInfoWithStyle.getLayout() != null) {
            MultiTypeCreativeLayout.ADAPTER.encodeWithTag(reverseProtoWriter, 5, multiTypeCreativeInfoWithStyle.getLayout());
        }
        Tab.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, multiTypeCreativeInfoWithStyle.getTabs());
        if (multiTypeCreativeInfoWithStyle.getCreative_scroll_config() != null) {
            MultiTypeCreativeInfoWithStyle.CreativeScrollConfiguration.ADAPTER.encodeWithTag(reverseProtoWriter, 3, multiTypeCreativeInfoWithStyle.getCreative_scroll_config());
        }
        if (multiTypeCreativeInfoWithStyle.getStyle() != null) {
            ImageInfoLayoutCard.ItemStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, multiTypeCreativeInfoWithStyle.getStyle());
        }
        MultiTypeCreativeInfoWithStyle.MultiTypeCreative.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, multiTypeCreativeInfoWithStyle.getInfo());
    }
}
