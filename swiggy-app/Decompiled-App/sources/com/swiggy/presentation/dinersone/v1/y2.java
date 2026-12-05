package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        TextInfo textInfoDecode = null;
        TextInfo textInfoDecode2 = null;
        RestaurantInfo.Background backgroundDecode = null;
        RestaurantInfo.Distance distanceDecode = null;
        LocationInfo locationInfoDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantInfo(textInfoDecode, textInfoDecode2, backgroundDecode, distanceDecode, locationInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                textInfoDecode = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                textInfoDecode2 = TextInfo.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                backgroundDecode = RestaurantInfo.Background.ADAPTER.decode(protoReader);
            } else if (iNextTag == 4) {
                distanceDecode = RestaurantInfo.Distance.ADAPTER.decode(protoReader);
            } else if (iNextTag != 5) {
                protoReader.readUnknownField(iNextTag);
            } else {
                locationInfoDecode = LocationInfo.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantInfo restaurantInfo = (RestaurantInfo) obj;
        if (restaurantInfo.getName() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 1, restaurantInfo.getName());
        }
        if (restaurantInfo.getLocation() != null) {
            TextInfo.ADAPTER.encodeWithTag(protoWriter, 2, restaurantInfo.getLocation());
        }
        if (restaurantInfo.getBackground() != null) {
            RestaurantInfo.Background.ADAPTER.encodeWithTag(protoWriter, 3, restaurantInfo.getBackground());
        }
        if (restaurantInfo.getDistance() != null) {
            RestaurantInfo.Distance.ADAPTER.encodeWithTag(protoWriter, 4, restaurantInfo.getDistance());
        }
        if (restaurantInfo.getLocation_info() != null) {
            LocationInfo.ADAPTER.encodeWithTag(protoWriter, 5, restaurantInfo.getLocation_info());
        }
        protoWriter.writeBytes(restaurantInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantInfo restaurantInfo = (RestaurantInfo) obj;
        int iE = restaurantInfo.unknownFields().e();
        if (restaurantInfo.getName() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(1, restaurantInfo.getName());
        }
        if (restaurantInfo.getLocation() != null) {
            iE += TextInfo.ADAPTER.encodedSizeWithTag(2, restaurantInfo.getLocation());
        }
        if (restaurantInfo.getBackground() != null) {
            iE += RestaurantInfo.Background.ADAPTER.encodedSizeWithTag(3, restaurantInfo.getBackground());
        }
        if (restaurantInfo.getDistance() != null) {
            iE += RestaurantInfo.Distance.ADAPTER.encodedSizeWithTag(4, restaurantInfo.getDistance());
        }
        return restaurantInfo.getLocation_info() != null ? LocationInfo.ADAPTER.encodedSizeWithTag(5, restaurantInfo.getLocation_info()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantInfo restaurantInfo = (RestaurantInfo) obj;
        TextInfo name = restaurantInfo.getName();
        TextInfo textInfoRedact = name != null ? TextInfo.ADAPTER.redact(name) : null;
        TextInfo location = restaurantInfo.getLocation();
        TextInfo textInfoRedact2 = location != null ? TextInfo.ADAPTER.redact(location) : null;
        RestaurantInfo.Background background = restaurantInfo.getBackground();
        RestaurantInfo.Background backgroundRedact = background != null ? RestaurantInfo.Background.ADAPTER.redact(background) : null;
        RestaurantInfo.Distance distance = restaurantInfo.getDistance();
        RestaurantInfo.Distance distanceRedact = distance != null ? RestaurantInfo.Distance.ADAPTER.redact(distance) : null;
        LocationInfo location_info = restaurantInfo.getLocation_info();
        return new RestaurantInfo(textInfoRedact, textInfoRedact2, backgroundRedact, distanceRedact, location_info != null ? LocationInfo.ADAPTER.redact(location_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantInfo restaurantInfo = (RestaurantInfo) obj;
        reverseProtoWriter.writeBytes(restaurantInfo.unknownFields());
        if (restaurantInfo.getLocation_info() != null) {
            LocationInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 5, restaurantInfo.getLocation_info());
        }
        if (restaurantInfo.getDistance() != null) {
            RestaurantInfo.Distance.ADAPTER.encodeWithTag(reverseProtoWriter, 4, restaurantInfo.getDistance());
        }
        if (restaurantInfo.getBackground() != null) {
            RestaurantInfo.Background.ADAPTER.encodeWithTag(reverseProtoWriter, 3, restaurantInfo.getBackground());
        }
        if (restaurantInfo.getLocation() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 2, restaurantInfo.getLocation());
        }
        if (restaurantInfo.getName() != null) {
            TextInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 1, restaurantInfo.getName());
        }
    }
}
