package com.swiggy.sf.foundation.gateway.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        long jBeginMessage = protoReader.beginMessage();
        boolean zBooleanValue = false;
        String strDecode = "";
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new ConsentPageDetails(zBooleanValue, strDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
            } else if (iNextTag != 2) {
                protoReader.readUnknownField(iNextTag);
            } else {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        ConsentPageDetails consentPageDetails = (ConsentPageDetails) obj;
        if (consentPageDetails.getConsent_provided()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(consentPageDetails.getConsent_provided()));
        }
        if (!Intrinsics.e(consentPageDetails.getAsset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, consentPageDetails.getAsset_id());
        }
        protoWriter.writeBytes(consentPageDetails.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        ConsentPageDetails consentPageDetails = (ConsentPageDetails) obj;
        int iE = consentPageDetails.unknownFields().e();
        if (consentPageDetails.getConsent_provided()) {
            iE += ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(consentPageDetails.getConsent_provided()));
        }
        return !Intrinsics.e(consentPageDetails.getAsset_id(), "") ? ProtoAdapter.STRING.encodedSizeWithTag(2, consentPageDetails.getAsset_id()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        return ConsentPageDetails.a((ConsentPageDetails) obj, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        ConsentPageDetails consentPageDetails = (ConsentPageDetails) obj;
        reverseProtoWriter.writeBytes(consentPageDetails.unknownFields());
        if (!Intrinsics.e(consentPageDetails.getAsset_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, consentPageDetails.getAsset_id());
        }
        if (consentPageDetails.getConsent_provided()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 1, Boolean.valueOf(consentPageDetails.getConsent_provided()));
        }
    }
}
