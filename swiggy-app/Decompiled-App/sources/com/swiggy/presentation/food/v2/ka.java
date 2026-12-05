package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ka extends ProtoAdapter {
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
                return new RestaurantLicenseInfo(strDecode, strDecode2, arrayList, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(ProtoAdapter.STRING.decode(protoReader));
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantLicenseInfo restaurantLicenseInfo = (RestaurantLicenseInfo) obj;
        if (!Intrinsics.e(restaurantLicenseInfo.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, restaurantLicenseInfo.getType());
        }
        if (!Intrinsics.e(restaurantLicenseInfo.getImage_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantLicenseInfo.getImage_id());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, restaurantLicenseInfo.getText());
        if (!Intrinsics.e(restaurantLicenseInfo.getDisclaimer(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 4, restaurantLicenseInfo.getDisclaimer());
        }
        protoWriter.writeBytes(restaurantLicenseInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantLicenseInfo restaurantLicenseInfo = (RestaurantLicenseInfo) obj;
        int iE = restaurantLicenseInfo.unknownFields().e();
        if (!Intrinsics.e(restaurantLicenseInfo.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, restaurantLicenseInfo.getType());
        }
        if (!Intrinsics.e(restaurantLicenseInfo.getImage_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantLicenseInfo.getImage_id());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(3, restaurantLicenseInfo.getText()) + iE;
        return !Intrinsics.e(restaurantLicenseInfo.getDisclaimer(), "") ? protoAdapter.encodedSizeWithTag(4, restaurantLicenseInfo.getDisclaimer()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return RestaurantLicenseInfo.a((RestaurantLicenseInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantLicenseInfo restaurantLicenseInfo = (RestaurantLicenseInfo) obj;
        reverseProtoWriter.writeBytes(restaurantLicenseInfo.unknownFields());
        if (!Intrinsics.e(restaurantLicenseInfo.getDisclaimer(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, restaurantLicenseInfo.getDisclaimer());
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 3, restaurantLicenseInfo.getText());
        if (!Intrinsics.e(restaurantLicenseInfo.getImage_id(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, restaurantLicenseInfo.getImage_id());
        }
        if (Intrinsics.e(restaurantLicenseInfo.getType(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, restaurantLicenseInfo.getType());
    }
}
