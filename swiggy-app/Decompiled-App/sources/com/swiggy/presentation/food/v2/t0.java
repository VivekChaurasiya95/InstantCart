package com.swiggy.presentation.food.v2;

import com.google.type.Money;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t0 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Restaurant restaurantDecode = null;
        ImageInfoLayoutCard.Accessibility accessibilityDecode = null;
        Money moneyDecode = null;
        int iIntValue = 0;
        MarkerComms markerCommsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new Cart(restaurantDecode, arrayList, markerCommsDecode, accessibilityDecode, iIntValue, moneyDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    restaurantDecode = Restaurant.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    arrayList.add(Dish.ADAPTER.decode(protoReader));
                    break;
                case 3:
                    markerCommsDecode = MarkerComms.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    accessibilityDecode = ImageInfoLayoutCard.Accessibility.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 6:
                    moneyDecode = Money.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        Cart cart = (Cart) obj;
        if (cart.getRestaurant() != null) {
            Restaurant.ADAPTER.encodeWithTag(protoWriter, 1, cart.getRestaurant());
        }
        Dish.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, cart.getDishes());
        if (cart.getExplanation() != null) {
            MarkerComms.ADAPTER.encodeWithTag(protoWriter, 3, cart.getExplanation());
        }
        if (cart.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(protoWriter, 4, cart.getAccessibility());
        }
        if (cart.getItems_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(cart.getItems_count()));
        }
        if (cart.getItems_total_price() != null) {
            Money.ADAPTER.encodeWithTag(protoWriter, 6, cart.getItems_total_price());
        }
        protoWriter.writeBytes(cart.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        Cart cart = (Cart) obj;
        int iE = cart.unknownFields().e();
        if (cart.getRestaurant() != null) {
            iE += Restaurant.ADAPTER.encodedSizeWithTag(1, cart.getRestaurant());
        }
        int iEncodedSizeWithTag = Dish.ADAPTER.asRepeated().encodedSizeWithTag(2, cart.getDishes()) + iE;
        if (cart.getExplanation() != null) {
            iEncodedSizeWithTag += MarkerComms.ADAPTER.encodedSizeWithTag(3, cart.getExplanation());
        }
        if (cart.getAccessibility() != null) {
            iEncodedSizeWithTag += ImageInfoLayoutCard.Accessibility.ADAPTER.encodedSizeWithTag(4, cart.getAccessibility());
        }
        if (cart.getItems_count() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(cart.getItems_count()));
        }
        return cart.getItems_total_price() != null ? Money.ADAPTER.encodedSizeWithTag(6, cart.getItems_total_price()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        Cart cart = (Cart) obj;
        Restaurant restaurant = cart.getRestaurant();
        Restaurant restaurantRedact = restaurant != null ? Restaurant.ADAPTER.redact(restaurant) : null;
        List listM256redactElements = Internal.m256redactElements(cart.getDishes(), Dish.ADAPTER);
        MarkerComms explanation = cart.getExplanation();
        MarkerComms markerCommsRedact = explanation != null ? MarkerComms.ADAPTER.redact(explanation) : null;
        ImageInfoLayoutCard.Accessibility accessibility = cart.getAccessibility();
        ImageInfoLayoutCard.Accessibility accessibilityRedact = accessibility != null ? ImageInfoLayoutCard.Accessibility.ADAPTER.redact(accessibility) : null;
        Money items_total_price = cart.getItems_total_price();
        return Cart.a(cart, restaurantRedact, listM256redactElements, markerCommsRedact, accessibilityRedact, items_total_price != null ? Money.ADAPTER.redact(items_total_price) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        Cart cart = (Cart) obj;
        reverseProtoWriter.writeBytes(cart.unknownFields());
        if (cart.getItems_total_price() != null) {
            Money.ADAPTER.encodeWithTag(reverseProtoWriter, 6, cart.getItems_total_price());
        }
        if (cart.getItems_count() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(cart.getItems_count()));
        }
        if (cart.getAccessibility() != null) {
            ImageInfoLayoutCard.Accessibility.ADAPTER.encodeWithTag(reverseProtoWriter, 4, cart.getAccessibility());
        }
        if (cart.getExplanation() != null) {
            MarkerComms.ADAPTER.encodeWithTag(reverseProtoWriter, 3, cart.getExplanation());
        }
        Dish.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 2, cart.getDishes());
        if (cart.getRestaurant() != null) {
            Restaurant.ADAPTER.encodeWithTag(reverseProtoWriter, 1, cart.getRestaurant());
        }
    }
}
