package com.swiggy.storefront.checkout.foodbl.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        CartOrderabilityParameters cartOrderabilityParametersDecode = null;
        Presentation presentationDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new DiscoverCartOrderabilityResponse(zBooleanValue, cartOrderabilityParametersDecode, presentationDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag == 2) {
                cartOrderabilityParametersDecode = CartOrderabilityParameters.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                presentationDecode = Presentation.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        DiscoverCartOrderabilityResponse discoverCartOrderabilityResponse = (DiscoverCartOrderabilityResponse) obj;
        if (discoverCartOrderabilityResponse.getApplicable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(discoverCartOrderabilityResponse.getApplicable()));
        }
        if (discoverCartOrderabilityResponse.getParameters() != null) {
            CartOrderabilityParameters.ADAPTER.encodeWithTag(protoWriter, 2, discoverCartOrderabilityResponse.getParameters());
        }
        if (discoverCartOrderabilityResponse.getPresentation() != null) {
            Presentation.ADAPTER.encodeWithTag(protoWriter, 3, discoverCartOrderabilityResponse.getPresentation());
        }
        protoWriter.writeBytes(discoverCartOrderabilityResponse.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        DiscoverCartOrderabilityResponse discoverCartOrderabilityResponse = (DiscoverCartOrderabilityResponse) obj;
        int iE = discoverCartOrderabilityResponse.unknownFields().e();
        if (discoverCartOrderabilityResponse.getApplicable()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(discoverCartOrderabilityResponse.getApplicable()));
        }
        if (discoverCartOrderabilityResponse.getParameters() != null) {
            iE += CartOrderabilityParameters.ADAPTER.encodedSizeWithTag(2, discoverCartOrderabilityResponse.getParameters());
        }
        return discoverCartOrderabilityResponse.getPresentation() != null ? Presentation.ADAPTER.encodedSizeWithTag(3, discoverCartOrderabilityResponse.getPresentation()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        DiscoverCartOrderabilityResponse discoverCartOrderabilityResponse = (DiscoverCartOrderabilityResponse) obj;
        CartOrderabilityParameters parameters = discoverCartOrderabilityResponse.getParameters();
        CartOrderabilityParameters cartOrderabilityParametersRedact = parameters != null ? CartOrderabilityParameters.ADAPTER.redact(parameters) : null;
        Presentation presentation = discoverCartOrderabilityResponse.getPresentation();
        return DiscoverCartOrderabilityResponse.a(discoverCartOrderabilityResponse, cartOrderabilityParametersRedact, presentation != null ? Presentation.ADAPTER.redact(presentation) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        DiscoverCartOrderabilityResponse discoverCartOrderabilityResponse = (DiscoverCartOrderabilityResponse) obj;
        reverseProtoWriter.writeBytes(discoverCartOrderabilityResponse.unknownFields());
        if (discoverCartOrderabilityResponse.getPresentation() != null) {
            Presentation.ADAPTER.encodeWithTag(reverseProtoWriter, 3, discoverCartOrderabilityResponse.getPresentation());
        }
        if (discoverCartOrderabilityResponse.getParameters() != null) {
            CartOrderabilityParameters.ADAPTER.encodeWithTag(reverseProtoWriter, 2, discoverCartOrderabilityResponse.getParameters());
        }
        if (discoverCartOrderabilityResponse.getApplicable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(discoverCartOrderabilityResponse.getApplicable()));
        }
    }
}
