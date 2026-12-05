package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.swiggy.gandalf.widgets.v2.InfoStyle;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class kc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        StackedWidgetLogoCtx stackedWidgetLogoCtxDecode = null;
        String strDecode = "";
        InfoStyle infoStyleDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidgetRestaurantHighlightsV2(stackedWidgetLogoCtxDecode, strDecode, infoStyleDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stackedWidgetLogoCtxDecode = StackedWidgetLogoCtx.ADAPTER.decode(protoReader);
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
        StackedWidgetRestaurantHighlightsV2 stackedWidgetRestaurantHighlightsV2 = (StackedWidgetRestaurantHighlightsV2) obj;
        if (stackedWidgetRestaurantHighlightsV2.getLogo() != null) {
            StackedWidgetLogoCtx.ADAPTER.encodeWithTag(protoWriter, 1, stackedWidgetRestaurantHighlightsV2.getLogo());
        }
        if (!Intrinsics.e(stackedWidgetRestaurantHighlightsV2.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stackedWidgetRestaurantHighlightsV2.getTitle());
        }
        if (stackedWidgetRestaurantHighlightsV2.getStyle() != null) {
            InfoStyle.ADAPTER.encodeWithTag(protoWriter, 3, stackedWidgetRestaurantHighlightsV2.getStyle());
        }
        protoWriter.writeBytes(stackedWidgetRestaurantHighlightsV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetRestaurantHighlightsV2 stackedWidgetRestaurantHighlightsV2 = (StackedWidgetRestaurantHighlightsV2) obj;
        int iE = stackedWidgetRestaurantHighlightsV2.unknownFields().e();
        if (stackedWidgetRestaurantHighlightsV2.getLogo() != null) {
            iE += StackedWidgetLogoCtx.ADAPTER.encodedSizeWithTag(1, stackedWidgetRestaurantHighlightsV2.getLogo());
        }
        if (!Intrinsics.e(stackedWidgetRestaurantHighlightsV2.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, stackedWidgetRestaurantHighlightsV2.getTitle());
        }
        return stackedWidgetRestaurantHighlightsV2.getStyle() != null ? InfoStyle.ADAPTER.encodedSizeWithTag(3, stackedWidgetRestaurantHighlightsV2.getStyle()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidgetRestaurantHighlightsV2 stackedWidgetRestaurantHighlightsV2 = (StackedWidgetRestaurantHighlightsV2) obj;
        StackedWidgetLogoCtx logo = stackedWidgetRestaurantHighlightsV2.getLogo();
        StackedWidgetLogoCtx stackedWidgetLogoCtxRedact = logo != null ? StackedWidgetLogoCtx.ADAPTER.redact(logo) : null;
        InfoStyle style = stackedWidgetRestaurantHighlightsV2.getStyle();
        return StackedWidgetRestaurantHighlightsV2.a(stackedWidgetRestaurantHighlightsV2, stackedWidgetLogoCtxRedact, style != null ? InfoStyle.ADAPTER.redact(style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetRestaurantHighlightsV2 stackedWidgetRestaurantHighlightsV2 = (StackedWidgetRestaurantHighlightsV2) obj;
        reverseProtoWriter.writeBytes(stackedWidgetRestaurantHighlightsV2.unknownFields());
        if (stackedWidgetRestaurantHighlightsV2.getStyle() != null) {
            InfoStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 3, stackedWidgetRestaurantHighlightsV2.getStyle());
        }
        if (!Intrinsics.e(stackedWidgetRestaurantHighlightsV2.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, stackedWidgetRestaurantHighlightsV2.getTitle());
        }
        if (stackedWidgetRestaurantHighlightsV2.getLogo() != null) {
            StackedWidgetLogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, stackedWidgetRestaurantHighlightsV2.getLogo());
        }
    }
}
