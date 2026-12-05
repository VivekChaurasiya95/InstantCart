package com.swiggy.presentation.dinersone.v1;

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
public final class f2 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        LogoCtx logoCtxDecode = null;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new OffersWrapper(logoCtxDecode, strDecode, arrayList, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                arrayList.add(OfferPresentation.ADAPTER.decode(protoReader));
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        OffersWrapper offersWrapper = (OffersWrapper) obj;
        if (offersWrapper.getLogo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 1, offersWrapper.getLogo());
        }
        if (!Intrinsics.e(offersWrapper.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, offersWrapper.getHeader_());
        }
        OfferPresentation.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, offersWrapper.getOffers());
        protoWriter.writeBytes(offersWrapper.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        OffersWrapper offersWrapper = (OffersWrapper) obj;
        int iE = offersWrapper.unknownFields().e();
        if (offersWrapper.getLogo() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(1, offersWrapper.getLogo());
        }
        if (!Intrinsics.e(offersWrapper.getHeader_(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, offersWrapper.getHeader_());
        }
        return OfferPresentation.ADAPTER.asRepeated().encodedSizeWithTag(3, offersWrapper.getOffers()) + iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        OffersWrapper offersWrapper = (OffersWrapper) obj;
        LogoCtx logo = offersWrapper.getLogo();
        return OffersWrapper.a(offersWrapper, logo != null ? LogoCtx.ADAPTER.redact(logo) : null, Internal.m256redactElements(offersWrapper.getOffers(), OfferPresentation.ADAPTER), ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        OffersWrapper offersWrapper = (OffersWrapper) obj;
        reverseProtoWriter.writeBytes(offersWrapper.unknownFields());
        OfferPresentation.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, offersWrapper.getOffers());
        if (!Intrinsics.e(offersWrapper.getHeader_(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, offersWrapper.getHeader_());
        }
        if (offersWrapper.getLogo() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, offersWrapper.getLogo());
        }
    }
}
