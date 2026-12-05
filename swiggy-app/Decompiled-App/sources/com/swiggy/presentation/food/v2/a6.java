package com.swiggy.presentation.food.v2;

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
public final class a6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCrossSell(arrayList, strDecode, strDecode2, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(MenuItem.ADAPTER.decode(protoReader));
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCrossSell itemCrossSell = (ItemCrossSell) obj;
        MenuItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, itemCrossSell.getItem());
        if (!Intrinsics.e(itemCrossSell.getCross_sell_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, itemCrossSell.getCross_sell_title());
        }
        if (!Intrinsics.e(itemCrossSell.getCross_sell_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, itemCrossSell.getCross_sell_message());
        }
        if (!Intrinsics.e(itemCrossSell.getCross_sell_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, itemCrossSell.getCross_sell_type());
        }
        protoWriter.writeBytes(itemCrossSell.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCrossSell itemCrossSell = (ItemCrossSell) obj;
        int iEncodedSizeWithTag = MenuItem.ADAPTER.asRepeated().encodedSizeWithTag(1, itemCrossSell.getItem()) + itemCrossSell.unknownFields().e();
        if (!Intrinsics.e(itemCrossSell.getCross_sell_title(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(2, itemCrossSell.getCross_sell_title());
        }
        if (!Intrinsics.e(itemCrossSell.getCross_sell_message(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(3, itemCrossSell.getCross_sell_message());
        }
        return !Intrinsics.e(itemCrossSell.getCross_sell_type(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, itemCrossSell.getCross_sell_type()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemCrossSell itemCrossSell = (ItemCrossSell) obj;
        return ItemCrossSell.a(itemCrossSell, Internal.m256redactElements(itemCrossSell.getItem(), MenuItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCrossSell itemCrossSell = (ItemCrossSell) obj;
        reverseProtoWriter.writeBytes(itemCrossSell.unknownFields());
        if (!Intrinsics.e(itemCrossSell.getCross_sell_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, itemCrossSell.getCross_sell_type());
        }
        if (!Intrinsics.e(itemCrossSell.getCross_sell_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, itemCrossSell.getCross_sell_message());
        }
        if (!Intrinsics.e(itemCrossSell.getCross_sell_title(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, itemCrossSell.getCross_sell_title());
        }
        MenuItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, itemCrossSell.getItem());
    }
}
