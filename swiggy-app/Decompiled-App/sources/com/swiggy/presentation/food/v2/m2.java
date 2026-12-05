package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.TextContentWidget$ContentBlock;
import java.io.IOException;
import java.util.ArrayList;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class m2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DineoutRestaurantInfo.Content(arrayList, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(TextContentWidget$ContentBlock.ADAPTER.decode(protoReader));
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DineoutRestaurantInfo.Content content = (DineoutRestaurantInfo.Content) obj;
        TextContentWidget$ContentBlock.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, content.getInfo_list());
        if (content.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(content.getShow_separator()));
        }
        protoWriter.writeBytes(content.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DineoutRestaurantInfo.Content content = (DineoutRestaurantInfo.Content) obj;
        int iEncodedSizeWithTag = TextContentWidget$ContentBlock.ADAPTER.asRepeated().encodedSizeWithTag(1, content.getInfo_list()) + content.unknownFields().e();
        return content.getShow_separator() ? ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(content.getShow_separator())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DineoutRestaurantInfo.Content content = (DineoutRestaurantInfo.Content) obj;
        return DineoutRestaurantInfo.Content.a(content, Internal.m256redactElements(content.getInfo_list(), TextContentWidget$ContentBlock.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DineoutRestaurantInfo.Content content = (DineoutRestaurantInfo.Content) obj;
        reverseProtoWriter.writeBytes(content.unknownFields());
        if (content.getShow_separator()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(content.getShow_separator()));
        }
        TextContentWidget$ContentBlock.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, content.getInfo_list());
    }
}
