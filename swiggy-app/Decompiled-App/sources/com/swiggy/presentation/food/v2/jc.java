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
public final class jc extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        StackedWidgetLogoCtx stackedWidgetLogoCtxDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StackedWidgetOffersWrapper(stackedWidgetLogoCtxDecode, strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                stackedWidgetLogoCtxDecode = StackedWidgetLogoCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(StackedWidgetOfferPresentation.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StackedWidgetOffersWrapper stackedWidgetOffersWrapper = (StackedWidgetOffersWrapper) obj;
        if (stackedWidgetOffersWrapper.getLogo() != null) {
            StackedWidgetLogoCtx.ADAPTER.encodeWithTag(protoWriter, 1, stackedWidgetOffersWrapper.getLogo());
        }
        if (!Intrinsics.e(stackedWidgetOffersWrapper.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, stackedWidgetOffersWrapper.getHeader_());
        }
        StackedWidgetOfferPresentation.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, stackedWidgetOffersWrapper.getOffers());
        protoWriter.writeBytes(stackedWidgetOffersWrapper.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StackedWidgetOffersWrapper stackedWidgetOffersWrapper = (StackedWidgetOffersWrapper) obj;
        int iE = stackedWidgetOffersWrapper.unknownFields().e();
        if (stackedWidgetOffersWrapper.getLogo() != null) {
            iE += StackedWidgetLogoCtx.ADAPTER.encodedSizeWithTag(1, stackedWidgetOffersWrapper.getLogo());
        }
        if (!Intrinsics.e(stackedWidgetOffersWrapper.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, stackedWidgetOffersWrapper.getHeader_());
        }
        return StackedWidgetOfferPresentation.ADAPTER.asRepeated().encodedSizeWithTag(3, stackedWidgetOffersWrapper.getOffers()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StackedWidgetOffersWrapper stackedWidgetOffersWrapper = (StackedWidgetOffersWrapper) obj;
        StackedWidgetLogoCtx logo = stackedWidgetOffersWrapper.getLogo();
        return StackedWidgetOffersWrapper.a(stackedWidgetOffersWrapper, logo != null ? StackedWidgetLogoCtx.ADAPTER.redact(logo) : null, Internal.m256redactElements(stackedWidgetOffersWrapper.getOffers(), StackedWidgetOfferPresentation.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StackedWidgetOffersWrapper stackedWidgetOffersWrapper = (StackedWidgetOffersWrapper) obj;
        reverseProtoWriter.writeBytes(stackedWidgetOffersWrapper.unknownFields());
        StackedWidgetOfferPresentation.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, stackedWidgetOffersWrapper.getOffers());
        if (!Intrinsics.e(stackedWidgetOffersWrapper.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, stackedWidgetOffersWrapper.getHeader_());
        }
        if (stackedWidgetOffersWrapper.getLogo() != null) {
            StackedWidgetLogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, stackedWidgetOffersWrapper.getLogo());
        }
    }
}
