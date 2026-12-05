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
public final class k3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DishStyle(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(DishStyle.SocialMarkerStyle.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DishStyle dishStyle = (DishStyle) obj;
        DishStyle.SocialMarkerStyle.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, dishStyle.getSocial_marker_style());
        protoWriter.writeBytes(dishStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DishStyle dishStyle = (DishStyle) obj;
        return DishStyle.SocialMarkerStyle.ADAPTER.asRepeated().encodedSizeWithTag(1, dishStyle.getSocial_marker_style()) + dishStyle.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new DishStyle(Internal.m256redactElements(((DishStyle) obj).getSocial_marker_style(), DishStyle.SocialMarkerStyle.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DishStyle dishStyle = (DishStyle) obj;
        reverseProtoWriter.writeBytes(dishStyle.unknownFields());
        DishStyle.SocialMarkerStyle.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, dishStyle.getSocial_marker_style());
    }
}
