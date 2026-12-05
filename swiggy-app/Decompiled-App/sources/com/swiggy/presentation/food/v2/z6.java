package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class z6 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        String strDecode7 = strDecode6;
        MenuCarouselInfo menuCarouselInfoDecode = null;
        Dish dishDecode = null;
        String strDecode8 = strDecode7;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MenuCarouselItem(strDecode, strDecode8, menuCarouselInfoDecode, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, strDecode7, dishDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    menuCarouselInfoDecode = MenuCarouselInfo.ADAPTER.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 9:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 10:
                    dishDecode = Dish.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MenuCarouselItem menuCarouselItem = (MenuCarouselItem) obj;
        if (!Intrinsics.e(menuCarouselItem.getType(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, menuCarouselItem.getType());
        }
        if (!Intrinsics.e(menuCarouselItem.getSubtype(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, menuCarouselItem.getSubtype());
        }
        if (menuCarouselItem.getInfo() != null) {
            MenuCarouselInfo.ADAPTER.encodeWithTag(protoWriter, 3, menuCarouselItem.getInfo());
        }
        if (!Intrinsics.e(menuCarouselItem.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, menuCarouselItem.getBanner_id());
        }
        if (!Intrinsics.e(menuCarouselItem.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, menuCarouselItem.getCreative_id());
        }
        if (!Intrinsics.e(menuCarouselItem.getCreative_thumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, menuCarouselItem.getCreative_thumbnail());
        }
        if (!Intrinsics.e(menuCarouselItem.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, menuCarouselItem.getTitle());
        }
        if (!Intrinsics.e(menuCarouselItem.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, menuCarouselItem.getDescription());
        }
        if (!Intrinsics.e(menuCarouselItem.getFont_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, menuCarouselItem.getFont_color());
        }
        if (menuCarouselItem.getDish() != null) {
            Dish.ADAPTER.encodeWithTag(protoWriter, 10, menuCarouselItem.getDish());
        }
        protoWriter.writeBytes(menuCarouselItem.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MenuCarouselItem menuCarouselItem = (MenuCarouselItem) obj;
        int iE = menuCarouselItem.unknownFields().e();
        if (!Intrinsics.e(menuCarouselItem.getType(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, menuCarouselItem.getType());
        }
        if (!Intrinsics.e(menuCarouselItem.getSubtype(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, menuCarouselItem.getSubtype());
        }
        if (menuCarouselItem.getInfo() != null) {
            iE += MenuCarouselInfo.ADAPTER.encodedSizeWithTag(3, menuCarouselItem.getInfo());
        }
        if (!Intrinsics.e(menuCarouselItem.getBanner_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, menuCarouselItem.getBanner_id());
        }
        if (!Intrinsics.e(menuCarouselItem.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, menuCarouselItem.getCreative_id());
        }
        if (!Intrinsics.e(menuCarouselItem.getCreative_thumbnail(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, menuCarouselItem.getCreative_thumbnail());
        }
        if (!Intrinsics.e(menuCarouselItem.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, menuCarouselItem.getTitle());
        }
        if (!Intrinsics.e(menuCarouselItem.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(8, menuCarouselItem.getDescription());
        }
        if (!Intrinsics.e(menuCarouselItem.getFont_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(9, menuCarouselItem.getFont_color());
        }
        return menuCarouselItem.getDish() != null ? Dish.ADAPTER.encodedSizeWithTag(10, menuCarouselItem.getDish()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MenuCarouselItem menuCarouselItem = (MenuCarouselItem) obj;
        MenuCarouselInfo info = menuCarouselItem.getInfo();
        MenuCarouselInfo menuCarouselInfoRedact = info != null ? MenuCarouselInfo.ADAPTER.redact(info) : null;
        Dish dish = menuCarouselItem.getDish();
        return MenuCarouselItem.a(menuCarouselItem, menuCarouselInfoRedact, dish != null ? Dish.ADAPTER.redact(dish) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MenuCarouselItem menuCarouselItem = (MenuCarouselItem) obj;
        reverseProtoWriter.writeBytes(menuCarouselItem.unknownFields());
        if (menuCarouselItem.getDish() != null) {
            Dish.ADAPTER.encodeWithTag(reverseProtoWriter, 10, menuCarouselItem.getDish());
        }
        if (!Intrinsics.e(menuCarouselItem.getFont_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 9, menuCarouselItem.getFont_color());
        }
        if (!Intrinsics.e(menuCarouselItem.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, menuCarouselItem.getDescription());
        }
        if (!Intrinsics.e(menuCarouselItem.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, menuCarouselItem.getTitle());
        }
        if (!Intrinsics.e(menuCarouselItem.getCreative_thumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, menuCarouselItem.getCreative_thumbnail());
        }
        if (!Intrinsics.e(menuCarouselItem.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, menuCarouselItem.getCreative_id());
        }
        if (!Intrinsics.e(menuCarouselItem.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, menuCarouselItem.getBanner_id());
        }
        if (menuCarouselItem.getInfo() != null) {
            MenuCarouselInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 3, menuCarouselItem.getInfo());
        }
        if (!Intrinsics.e(menuCarouselItem.getSubtype(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, menuCarouselItem.getSubtype());
        }
        if (Intrinsics.e(menuCarouselItem.getType(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, menuCarouselItem.getType());
    }
}
