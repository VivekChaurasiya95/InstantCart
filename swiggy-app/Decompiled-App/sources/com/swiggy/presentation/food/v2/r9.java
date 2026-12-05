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
public final class r9 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Restaurant.DishStyle(arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                arrayList.add(Restaurant.DishStyle.SocialMarkerStyle.ADAPTER.decode(protoReader));
            } else {
                protoReader.readUnknownField(iNextTag);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Restaurant.DishStyle dishStyle = (Restaurant.DishStyle) obj;
        Restaurant.DishStyle.SocialMarkerStyle.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, dishStyle.getSocial_marker_style());
        protoWriter.writeBytes(dishStyle.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Restaurant.DishStyle dishStyle = (Restaurant.DishStyle) obj;
        return Restaurant.DishStyle.SocialMarkerStyle.ADAPTER.asRepeated().encodedSizeWithTag(1, dishStyle.getSocial_marker_style()) + dishStyle.unknownFields().e();
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return new Restaurant.DishStyle(Internal.m256redactElements(((Restaurant.DishStyle) obj).getSocial_marker_style(), Restaurant.DishStyle.SocialMarkerStyle.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Restaurant.DishStyle dishStyle = (Restaurant.DishStyle) obj;
        reverseProtoWriter.writeBytes(dishStyle.unknownFields());
        Restaurant.DishStyle.SocialMarkerStyle.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 1, dishStyle.getSocial_marker_style());
    }
}
