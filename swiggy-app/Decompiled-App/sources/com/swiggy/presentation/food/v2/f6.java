package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class f6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        TextMessage textMessageDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemsSection(textMessageDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textMessageDecode = TextMessage.ADAPTER.decode(protoReader);
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(Dish.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemsSection itemsSection = (ItemsSection) obj;
        if (itemsSection.getTitle() != null) {
            TextMessage.ADAPTER.encodeWithTag(protoWriter, 1, itemsSection.getTitle());
        }
        Dish.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, itemsSection.getDishes());
        protoWriter.writeBytes(itemsSection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemsSection itemsSection = (ItemsSection) obj;
        int iE = itemsSection.unknownFields().e();
        if (itemsSection.getTitle() != null) {
            iE += TextMessage.ADAPTER.encodedSizeWithTag(1, itemsSection.getTitle());
        }
        return Dish.ADAPTER.asRepeated().encodedSizeWithTag(2, itemsSection.getDishes()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemsSection itemsSection = (ItemsSection) obj;
        TextMessage title = itemsSection.getTitle();
        return new ItemsSection(title != null ? TextMessage.ADAPTER.redact(title) : null, Internal.m256redactElements(itemsSection.getDishes(), Dish.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemsSection itemsSection = (ItemsSection) obj;
        reverseProtoWriter.writeBytes(itemsSection.unknownFields());
        Dish.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, itemsSection.getDishes());
        if (itemsSection.getTitle() != null) {
            TextMessage.ADAPTER.encodeWithTag(reverseProtoWriter, 1, itemsSection.getTitle());
        }
    }
}
