package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class im extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StatusCard.ChestOfDrawerCard(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(StatusCard.ChestOfDrawerItem.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StatusCard.ChestOfDrawerCard chestOfDrawerCard = (StatusCard.ChestOfDrawerCard) obj;
        StatusCard.ChestOfDrawerItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, chestOfDrawerCard.getChest_of_drawer_items());
        protoWriter.writeBytes(chestOfDrawerCard.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard.ChestOfDrawerCard chestOfDrawerCard = (StatusCard.ChestOfDrawerCard) obj;
        return StatusCard.ChestOfDrawerItem.ADAPTER.asRepeated().encodedSizeWithTag(1, chestOfDrawerCard.getChest_of_drawer_items()) + chestOfDrawerCard.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new StatusCard.ChestOfDrawerCard(Internal.m256redactElements(((StatusCard.ChestOfDrawerCard) obj).getChest_of_drawer_items(), StatusCard.ChestOfDrawerItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard.ChestOfDrawerCard chestOfDrawerCard = (StatusCard.ChestOfDrawerCard) obj;
        reverseProtoWriter.writeBytes(chestOfDrawerCard.unknownFields());
        StatusCard.ChestOfDrawerItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, chestOfDrawerCard.getChest_of_drawer_items());
    }
}
