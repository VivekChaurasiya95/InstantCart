package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class y6 extends ProtoAdapter {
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
        String strDecode8 = strDecode7;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new MenuCarouselInfo(strDecode, strDecode2, strDecode3, strDecode4, strDecode5, strDecode6, strDecode7, strDecode8, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 8:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MenuCarouselInfo menuCarouselInfo = (MenuCarouselInfo) obj;
        if (!Intrinsics.e(menuCarouselInfo.getBanner_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, menuCarouselInfo.getBanner_id());
        }
        if (!Intrinsics.e(menuCarouselInfo.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, menuCarouselInfo.getCreative_id());
        }
        if (!Intrinsics.e(menuCarouselInfo.getCreative_thumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, menuCarouselInfo.getCreative_thumbnail());
        }
        if (!Intrinsics.e(menuCarouselInfo.getLink_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, menuCarouselInfo.getLink_type());
        }
        if (!Intrinsics.e(menuCarouselInfo.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, menuCarouselInfo.getLink());
        }
        if (!Intrinsics.e(menuCarouselInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, menuCarouselInfo.getTitle());
        }
        if (!Intrinsics.e(menuCarouselInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, menuCarouselInfo.getDescription());
        }
        if (!Intrinsics.e(menuCarouselInfo.getFont_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, menuCarouselInfo.getFont_color());
        }
        protoWriter.writeBytes(menuCarouselInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MenuCarouselInfo menuCarouselInfo = (MenuCarouselInfo) obj;
        int iE = menuCarouselInfo.unknownFields().e();
        if (!Intrinsics.e(menuCarouselInfo.getBanner_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, menuCarouselInfo.getBanner_id());
        }
        if (!Intrinsics.e(menuCarouselInfo.getCreative_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, menuCarouselInfo.getCreative_id());
        }
        if (!Intrinsics.e(menuCarouselInfo.getCreative_thumbnail(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, menuCarouselInfo.getCreative_thumbnail());
        }
        if (!Intrinsics.e(menuCarouselInfo.getLink_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, menuCarouselInfo.getLink_type());
        }
        if (!Intrinsics.e(menuCarouselInfo.getLink(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, menuCarouselInfo.getLink());
        }
        if (!Intrinsics.e(menuCarouselInfo.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, menuCarouselInfo.getTitle());
        }
        if (!Intrinsics.e(menuCarouselInfo.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(7, menuCarouselInfo.getDescription());
        }
        return !Intrinsics.e(menuCarouselInfo.getFont_color(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(8, menuCarouselInfo.getFont_color()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return MenuCarouselInfo.a((MenuCarouselInfo) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MenuCarouselInfo menuCarouselInfo = (MenuCarouselInfo) obj;
        reverseProtoWriter.writeBytes(menuCarouselInfo.unknownFields());
        if (!Intrinsics.e(menuCarouselInfo.getFont_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, menuCarouselInfo.getFont_color());
        }
        if (!Intrinsics.e(menuCarouselInfo.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 7, menuCarouselInfo.getDescription());
        }
        if (!Intrinsics.e(menuCarouselInfo.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, menuCarouselInfo.getTitle());
        }
        if (!Intrinsics.e(menuCarouselInfo.getLink(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, menuCarouselInfo.getLink());
        }
        if (!Intrinsics.e(menuCarouselInfo.getLink_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, menuCarouselInfo.getLink_type());
        }
        if (!Intrinsics.e(menuCarouselInfo.getCreative_thumbnail(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, menuCarouselInfo.getCreative_thumbnail());
        }
        if (!Intrinsics.e(menuCarouselInfo.getCreative_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, menuCarouselInfo.getCreative_id());
        }
        if (Intrinsics.e(menuCarouselInfo.getBanner_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, menuCarouselInfo.getBanner_id());
    }
}
