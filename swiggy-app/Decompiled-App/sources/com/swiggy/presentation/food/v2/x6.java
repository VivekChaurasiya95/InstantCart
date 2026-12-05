package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class x6 extends ProtoAdapter {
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
                return new MenuCarousel(strDecode, strDecode2, arrayList, strDecode3, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode2 = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(MenuCarouselItem.ADAPTER.decode(protoReader));
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode3 = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        MenuCarousel menuCarousel = (MenuCarousel) obj;
        if (!Intrinsics.e(menuCarousel.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, menuCarousel.getTitle());
        }
        if (!Intrinsics.e(menuCarousel.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, menuCarousel.getSubtitle());
        }
        MenuCarouselItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, menuCarousel.getCarousel());
        if (!Intrinsics.e(menuCarousel.getScroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, menuCarousel.getScroll_identifier());
        }
        protoWriter.writeBytes(menuCarousel.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        MenuCarousel menuCarousel = (MenuCarousel) obj;
        int iE = menuCarousel.unknownFields().e();
        if (!Intrinsics.e(menuCarousel.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, menuCarousel.getTitle());
        }
        if (!Intrinsics.e(menuCarousel.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, menuCarousel.getSubtitle());
        }
        int iEncodedSizeWithTag = MenuCarouselItem.ADAPTER.asRepeated().encodedSizeWithTag(3, menuCarousel.getCarousel()) + iE;
        return !Intrinsics.e(menuCarousel.getScroll_identifier(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(4, menuCarousel.getScroll_identifier()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        MenuCarousel menuCarousel = (MenuCarousel) obj;
        return MenuCarousel.a(menuCarousel, Internal.m256redactElements(menuCarousel.getCarousel(), MenuCarouselItem.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        MenuCarousel menuCarousel = (MenuCarousel) obj;
        reverseProtoWriter.writeBytes(menuCarousel.unknownFields());
        if (!Intrinsics.e(menuCarousel.getScroll_identifier(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, menuCarousel.getScroll_identifier());
        }
        MenuCarouselItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, menuCarousel.getCarousel());
        if (!Intrinsics.e(menuCarousel.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, menuCarousel.getSubtitle());
        }
        if (Intrinsics.e(menuCarousel.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, menuCarousel.getTitle());
    }
}
