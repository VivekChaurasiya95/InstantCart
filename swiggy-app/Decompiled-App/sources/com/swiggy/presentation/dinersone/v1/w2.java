package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.InfoStyle;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class w2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        LogoCtx logoCtxDecode = null;
        String strDecode = "";
        InfoStyle infoStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new RestaurantHighlightsV2(logoCtxDecode, strDecode, infoStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                infoStyleDecode = InfoStyle.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        RestaurantHighlightsV2 restaurantHighlightsV2 = (RestaurantHighlightsV2) obj;
        if (restaurantHighlightsV2.getLogo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 1, restaurantHighlightsV2.getLogo());
        }
        if (!Intrinsics.e(restaurantHighlightsV2.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, restaurantHighlightsV2.getTitle());
        }
        if (restaurantHighlightsV2.getStyle() != null) {
            InfoStyle.ADAPTER.encodeWithTag(protoWriter, 3, restaurantHighlightsV2.getStyle());
        }
        protoWriter.writeBytes(restaurantHighlightsV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        RestaurantHighlightsV2 restaurantHighlightsV2 = (RestaurantHighlightsV2) obj;
        int iE = restaurantHighlightsV2.unknownFields().e();
        if (restaurantHighlightsV2.getLogo() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(1, restaurantHighlightsV2.getLogo());
        }
        if (!Intrinsics.e(restaurantHighlightsV2.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, restaurantHighlightsV2.getTitle());
        }
        return restaurantHighlightsV2.getStyle() != null ? InfoStyle.ADAPTER.encodedSizeWithTag(3, restaurantHighlightsV2.getStyle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        RestaurantHighlightsV2 restaurantHighlightsV2 = (RestaurantHighlightsV2) obj;
        LogoCtx logo = restaurantHighlightsV2.getLogo();
        LogoCtx logoCtxRedact = logo != null ? LogoCtx.ADAPTER.redact(logo) : null;
        InfoStyle style = restaurantHighlightsV2.getStyle();
        return RestaurantHighlightsV2.a(restaurantHighlightsV2, logoCtxRedact, style != null ? InfoStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        RestaurantHighlightsV2 restaurantHighlightsV2 = (RestaurantHighlightsV2) obj;
        reverseProtoWriter.writeBytes(restaurantHighlightsV2.unknownFields());
        if (restaurantHighlightsV2.getStyle() != null) {
            InfoStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, restaurantHighlightsV2.getStyle());
        }
        if (!Intrinsics.e(restaurantHighlightsV2.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, restaurantHighlightsV2.getTitle());
        }
        if (restaurantHighlightsV2.getLogo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, restaurantHighlightsV2.getLogo());
        }
    }
}
