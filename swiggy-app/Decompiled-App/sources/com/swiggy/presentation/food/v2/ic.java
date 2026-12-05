package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.InfoStyle;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class ic extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = "";
        InfoStyle infoStyleDecode = null;
        InfoStyle infoStyleDecode2 = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidgetOfferPresentationV2(strDecode, strDecode3, strDecode2, infoStyleDecode, arrayList, infoStyleDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    infoStyleDecode = InfoStyle.ADAPTER.decode(protoReader);
                    break;
                case 5:
                    arrayList.add(StackedWidgetLogoCtx.ADAPTER.decode(protoReader));
                    break;
                case 6:
                    infoStyleDecode2 = InfoStyle.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2 = (StackedWidgetOfferPresentationV2) obj;
        if (!Intrinsics.e(stackedWidgetOfferPresentationV2.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, stackedWidgetOfferPresentationV2.getTitle());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentationV2.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stackedWidgetOfferPresentationV2.getSubtitle());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentationV2.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, stackedWidgetOfferPresentationV2.getSubtext());
        }
        if (stackedWidgetOfferPresentationV2.getStyle() != null) {
            InfoStyle.ADAPTER.encodeWithTag(protoWriter, 4, stackedWidgetOfferPresentationV2.getStyle());
        }
        StackedWidgetLogoCtx.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, stackedWidgetOfferPresentationV2.getOffer_logos());
        if (stackedWidgetOfferPresentationV2.getSubtext_style() != null) {
            InfoStyle.ADAPTER.encodeWithTag(protoWriter, 6, stackedWidgetOfferPresentationV2.getSubtext_style());
        }
        protoWriter.writeBytes(stackedWidgetOfferPresentationV2.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2 = (StackedWidgetOfferPresentationV2) obj;
        int iE = stackedWidgetOfferPresentationV2.unknownFields().e();
        if (!Intrinsics.e(stackedWidgetOfferPresentationV2.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, stackedWidgetOfferPresentationV2.getTitle());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentationV2.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, stackedWidgetOfferPresentationV2.getSubtitle());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentationV2.getSubtext(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, stackedWidgetOfferPresentationV2.getSubtext());
        }
        if (stackedWidgetOfferPresentationV2.getStyle() != null) {
            iE += InfoStyle.ADAPTER.encodedSizeWithTag(4, stackedWidgetOfferPresentationV2.getStyle());
        }
        int iEncodedSizeWithTag = StackedWidgetLogoCtx.ADAPTER.asRepeated().encodedSizeWithTag(5, stackedWidgetOfferPresentationV2.getOffer_logos()) + iE;
        return stackedWidgetOfferPresentationV2.getSubtext_style() != null ? InfoStyle.ADAPTER.encodedSizeWithTag(6, stackedWidgetOfferPresentationV2.getSubtext_style()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2 = (StackedWidgetOfferPresentationV2) obj;
        InfoStyle style = stackedWidgetOfferPresentationV2.getStyle();
        InfoStyle infoStyleRedact = style != null ? InfoStyle.ADAPTER.redact(style) : null;
        List listM256redactElements = Internal.m256redactElements(stackedWidgetOfferPresentationV2.getOffer_logos(), StackedWidgetLogoCtx.ADAPTER);
        InfoStyle subtext_style = stackedWidgetOfferPresentationV2.getSubtext_style();
        return StackedWidgetOfferPresentationV2.a(stackedWidgetOfferPresentationV2, infoStyleRedact, listM256redactElements, subtext_style != null ? InfoStyle.ADAPTER.redact(subtext_style) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2 = (StackedWidgetOfferPresentationV2) obj;
        reverseProtoWriter.writeBytes(stackedWidgetOfferPresentationV2.unknownFields());
        if (stackedWidgetOfferPresentationV2.getSubtext_style() != null) {
            InfoStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 6, stackedWidgetOfferPresentationV2.getSubtext_style());
        }
        StackedWidgetLogoCtx.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 5, stackedWidgetOfferPresentationV2.getOffer_logos());
        if (stackedWidgetOfferPresentationV2.getStyle() != null) {
            InfoStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 4, stackedWidgetOfferPresentationV2.getStyle());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentationV2.getSubtext(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, stackedWidgetOfferPresentationV2.getSubtext());
        }
        if (!Intrinsics.e(stackedWidgetOfferPresentationV2.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, stackedWidgetOfferPresentationV2.getSubtitle());
        }
        if (Intrinsics.e(stackedWidgetOfferPresentationV2.getTitle(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, stackedWidgetOfferPresentationV2.getTitle());
    }
}
