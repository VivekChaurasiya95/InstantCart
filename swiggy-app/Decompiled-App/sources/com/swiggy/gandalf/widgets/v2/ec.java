package com.swiggy.gandalf.widgets.v2;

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
public final class ec extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        ItemBanner.ItemScrollConfig itemScrollConfigDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemBanner(itemScrollConfigDecode, strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                itemScrollConfigDecode = ItemBanner.ItemScrollConfig.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(ItemBanner.Item.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemBanner itemBanner = (ItemBanner) obj;
        if (itemBanner.getScroll_config() != null) {
            ItemBanner.ItemScrollConfig.ADAPTER.encodeWithTag(protoWriter, 1, itemBanner.getScroll_config());
        }
        if (!Intrinsics.e(itemBanner.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, itemBanner.getText_color());
        }
        ItemBanner.Item.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, itemBanner.getItems());
        protoWriter.writeBytes(itemBanner.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemBanner itemBanner = (ItemBanner) obj;
        int iE = itemBanner.unknownFields().e();
        if (itemBanner.getScroll_config() != null) {
            iE += ItemBanner.ItemScrollConfig.ADAPTER.encodedSizeWithTag(1, itemBanner.getScroll_config());
        }
        if (!Intrinsics.e(itemBanner.getText_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, itemBanner.getText_color());
        }
        return ItemBanner.Item.ADAPTER.asRepeated().encodedSizeWithTag(3, itemBanner.getItems()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemBanner itemBanner = (ItemBanner) obj;
        ItemBanner.ItemScrollConfig scroll_config = itemBanner.getScroll_config();
        return ItemBanner.a(itemBanner, scroll_config != null ? ItemBanner.ItemScrollConfig.ADAPTER.redact(scroll_config) : null, Internal.m256redactElements(itemBanner.getItems(), ItemBanner.Item.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemBanner itemBanner = (ItemBanner) obj;
        reverseProtoWriter.writeBytes(itemBanner.unknownFields());
        ItemBanner.Item.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, itemBanner.getItems());
        if (!Intrinsics.e(itemBanner.getText_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, itemBanner.getText_color());
        }
        if (itemBanner.getScroll_config() != null) {
            ItemBanner.ItemScrollConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 1, itemBanner.getScroll_config());
        }
    }
}
