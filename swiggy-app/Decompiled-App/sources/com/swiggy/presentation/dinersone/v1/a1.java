package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class a1 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        Outlets outletsDecode = null;
        boolean zBooleanValue = false;
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        LogoCtx logoCtxDecode = null;
        boolean zBooleanValue2 = false;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EntityShortInfo.RestaurantEntityAttributes(outletsDecode, zBooleanValue2, arrayList, strDecode, strDecode2, strDecode3, zBooleanValue, logoCtxDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    outletsDecode = Outlets.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 3:
                    arrayList.add(ProtoAdapter.STRING.decode(protoReader));
                    break;
                case 4:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 8:
                    logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EntityShortInfo.RestaurantEntityAttributes restaurantEntityAttributes = (EntityShortInfo.RestaurantEntityAttributes) obj;
        reverseProtoWriter.writeBytes(restaurantEntityAttributes.unknownFields());
        if (restaurantEntityAttributes.getLogo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 8, restaurantEntityAttributes.getLogo());
        }
        if (restaurantEntityAttributes.getDigital_menu_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(restaurantEntityAttributes.getDigital_menu_enabled()));
        }
        if (!Intrinsics.e(restaurantEntityAttributes.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, restaurantEntityAttributes.getType());
        }
        if (!Intrinsics.e(restaurantEntityAttributes.getAbout(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, restaurantEntityAttributes.getAbout());
        }
        if (!Intrinsics.e(restaurantEntityAttributes.getCost_for_two(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, restaurantEntityAttributes.getCost_for_two());
        }
        ProtoAdapter.STRING.asRepeated().encodeWithTag(reverseProtoWriter, 3, restaurantEntityAttributes.getCuisines());
        if (restaurantEntityAttributes.getIs_pure_veg()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 2, Boolean.valueOf(restaurantEntityAttributes.getIs_pure_veg()));
        }
        if (restaurantEntityAttributes.getOutlets() != null) {
            Outlets.ADAPTER.encodeWithTag(reverseProtoWriter, 1, restaurantEntityAttributes.getOutlets());
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EntityShortInfo.RestaurantEntityAttributes restaurantEntityAttributes = (EntityShortInfo.RestaurantEntityAttributes) obj;
        int iE = restaurantEntityAttributes.unknownFields().e();
        if (restaurantEntityAttributes.getOutlets() != null) {
            iE += Outlets.ADAPTER.encodedSizeWithTag(1, restaurantEntityAttributes.getOutlets());
        }
        if (restaurantEntityAttributes.getIs_pure_veg()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(restaurantEntityAttributes.getIs_pure_veg()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(3, restaurantEntityAttributes.getCuisines()) + iE;
        if (!Intrinsics.e(restaurantEntityAttributes.getCost_for_two(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(4, restaurantEntityAttributes.getCost_for_two());
        }
        if (!Intrinsics.e(restaurantEntityAttributes.getAbout(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(5, restaurantEntityAttributes.getAbout());
        }
        if (!Intrinsics.e(restaurantEntityAttributes.getType(), "")) {
            iEncodedSizeWithTag += protoAdapter.encodedSizeWithTag(6, restaurantEntityAttributes.getType());
        }
        if (restaurantEntityAttributes.getDigital_menu_enabled()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(restaurantEntityAttributes.getDigital_menu_enabled()));
        }
        return restaurantEntityAttributes.getLogo() != null ? LogoCtx.ADAPTER.encodedSizeWithTag(8, restaurantEntityAttributes.getLogo()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EntityShortInfo.RestaurantEntityAttributes restaurantEntityAttributes = (EntityShortInfo.RestaurantEntityAttributes) obj;
        Outlets outlets = restaurantEntityAttributes.getOutlets();
        Outlets outletsRedact = outlets != null ? Outlets.ADAPTER.redact(outlets) : null;
        LogoCtx logo = restaurantEntityAttributes.getLogo();
        return EntityShortInfo.RestaurantEntityAttributes.a(restaurantEntityAttributes, outletsRedact, logo != null ? LogoCtx.ADAPTER.redact(logo) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EntityShortInfo.RestaurantEntityAttributes restaurantEntityAttributes = (EntityShortInfo.RestaurantEntityAttributes) obj;
        if (restaurantEntityAttributes.getOutlets() != null) {
            Outlets.ADAPTER.encodeWithTag(protoWriter, 1, restaurantEntityAttributes.getOutlets());
        }
        if (restaurantEntityAttributes.getIs_pure_veg()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(restaurantEntityAttributes.getIs_pure_veg()));
        }
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, restaurantEntityAttributes.getCuisines());
        if (!Intrinsics.e(restaurantEntityAttributes.getCost_for_two(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 4, restaurantEntityAttributes.getCost_for_two());
        }
        if (!Intrinsics.e(restaurantEntityAttributes.getAbout(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 5, restaurantEntityAttributes.getAbout());
        }
        if (!Intrinsics.e(restaurantEntityAttributes.getType(), "")) {
            protoAdapter.encodeWithTag(protoWriter, 6, restaurantEntityAttributes.getType());
        }
        if (restaurantEntityAttributes.getDigital_menu_enabled()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(restaurantEntityAttributes.getDigital_menu_enabled()));
        }
        if (restaurantEntityAttributes.getLogo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 8, restaurantEntityAttributes.getLogo());
        }
        protoWriter.writeBytes(restaurantEntityAttributes.unknownFields());
    }
}
