package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y5 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Restaurant restaurantDecode = null;
        MarkerComms markerCommsDecode = null;
        ItemsSection itemsSectionDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ItemCollection(restaurantDecode, arrayList, markerCommsDecode, itemsSectionDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                restaurantDecode = Restaurant.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                arrayList.add(Dish.ADAPTER.decode(protoReader));
            } else if (iNextTag == 3) {
                markerCommsDecode = MarkerComms.ADAPTER.decode(protoReader);
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                itemsSectionDecode = ItemsSection.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ItemCollection itemCollection = (ItemCollection) obj;
        if (itemCollection.getRestaurant() != null) {
            Restaurant.ADAPTER.encodeWithTag(protoWriter, 1, itemCollection.getRestaurant());
        }
        Dish.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, itemCollection.getDishes());
        if (itemCollection.getExplanation() != null) {
            MarkerComms.ADAPTER.encodeWithTag(protoWriter, 3, itemCollection.getExplanation());
        }
        if (itemCollection.getUnavailable_dishes() != null) {
            ItemsSection.ADAPTER.encodeWithTag(protoWriter, 4, itemCollection.getUnavailable_dishes());
        }
        protoWriter.writeBytes(itemCollection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ItemCollection itemCollection = (ItemCollection) obj;
        int iE = itemCollection.unknownFields().e();
        if (itemCollection.getRestaurant() != null) {
            iE += Restaurant.ADAPTER.encodedSizeWithTag(1, itemCollection.getRestaurant());
        }
        int iEncodedSizeWithTag = Dish.ADAPTER.asRepeated().encodedSizeWithTag(2, itemCollection.getDishes()) + iE;
        if (itemCollection.getExplanation() != null) {
            iEncodedSizeWithTag += MarkerComms.ADAPTER.encodedSizeWithTag(3, itemCollection.getExplanation());
        }
        return itemCollection.getUnavailable_dishes() != null ? ItemsSection.ADAPTER.encodedSizeWithTag(4, itemCollection.getUnavailable_dishes()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        ItemCollection itemCollection = (ItemCollection) obj;
        Restaurant restaurant = itemCollection.getRestaurant();
        Restaurant restaurantRedact = restaurant != null ? Restaurant.ADAPTER.redact(restaurant) : null;
        List listM256redactElements = Internal.m256redactElements(itemCollection.getDishes(), Dish.ADAPTER);
        MarkerComms explanation = itemCollection.getExplanation();
        MarkerComms markerCommsRedact = explanation != null ? MarkerComms.ADAPTER.redact(explanation) : null;
        ItemsSection unavailable_dishes = itemCollection.getUnavailable_dishes();
        return new ItemCollection(restaurantRedact, listM256redactElements, markerCommsRedact, unavailable_dishes != null ? ItemsSection.ADAPTER.redact(unavailable_dishes) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ItemCollection itemCollection = (ItemCollection) obj;
        reverseProtoWriter.writeBytes(itemCollection.unknownFields());
        if (itemCollection.getUnavailable_dishes() != null) {
            ItemsSection.ADAPTER.encodeWithTag(reverseProtoWriter, 4, itemCollection.getUnavailable_dishes());
        }
        if (itemCollection.getExplanation() != null) {
            MarkerComms.ADAPTER.encodeWithTag(reverseProtoWriter, 3, itemCollection.getExplanation());
        }
        Dish.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, itemCollection.getDishes());
        if (itemCollection.getRestaurant() != null) {
            Restaurant.ADAPTER.encodeWithTag(reverseProtoWriter, 1, itemCollection.getRestaurant());
        }
    }
}
