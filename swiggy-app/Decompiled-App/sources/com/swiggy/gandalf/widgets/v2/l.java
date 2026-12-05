package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        AdditionalInfo.AdditionalInfoType additionalInfoTypeDecode = AdditionalInfo.AdditionalInfoType.ADDITIONAL_INFO_TYPE_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        Cta ctaDecode = null;
        AdditionalInfo.AdditionalInfoDetails additionalInfoDetailsDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new AdditionalInfo(ctaDecode, additionalInfoDetailsDecode, additionalInfoTypeDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                ctaDecode = Cta.ADAPTER.decode(protoReader);
            } else if (iNextTag == 2) {
                additionalInfoDetailsDecode = AdditionalInfo.AdditionalInfoDetails.ADAPTER.decode(protoReader);
            } else if (iNextTag != 3) {
                protoReader.readUnknownField(iNextTag);
            } else {
                try {
                    additionalInfoTypeDecode = AdditionalInfo.AdditionalInfoType.ADAPTER.decode(protoReader);
                } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                    protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                }
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        AdditionalInfo additionalInfo = (AdditionalInfo) obj;
        if (additionalInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(protoWriter, 1, additionalInfo.getCta());
        }
        if (additionalInfo.getAdditional_info_details() != null) {
            AdditionalInfo.AdditionalInfoDetails.ADAPTER.encodeWithTag(protoWriter, 2, additionalInfo.getAdditional_info_details());
        }
        if (!Intrinsics.e(additionalInfo.getType(), AdditionalInfo.AdditionalInfoType.ADDITIONAL_INFO_TYPE_INVALID.INSTANCE)) {
            AdditionalInfo.AdditionalInfoType.ADAPTER.encodeWithTag(protoWriter, 3, additionalInfo.getType());
        }
        protoWriter.writeBytes(additionalInfo.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        AdditionalInfo additionalInfo = (AdditionalInfo) obj;
        int iE = additionalInfo.unknownFields().e();
        if (additionalInfo.getCta() != null) {
            iE += Cta.ADAPTER.encodedSizeWithTag(1, additionalInfo.getCta());
        }
        if (additionalInfo.getAdditional_info_details() != null) {
            iE += AdditionalInfo.AdditionalInfoDetails.ADAPTER.encodedSizeWithTag(2, additionalInfo.getAdditional_info_details());
        }
        return !Intrinsics.e(additionalInfo.getType(), AdditionalInfo.AdditionalInfoType.ADDITIONAL_INFO_TYPE_INVALID.INSTANCE) ? AdditionalInfo.AdditionalInfoType.ADAPTER.encodedSizeWithTag(3, additionalInfo.getType()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        AdditionalInfo additionalInfo = (AdditionalInfo) obj;
        Cta cta = additionalInfo.getCta();
        Cta ctaRedact = cta != null ? Cta.ADAPTER.redact(cta) : null;
        AdditionalInfo.AdditionalInfoDetails additional_info_details = additionalInfo.getAdditional_info_details();
        return AdditionalInfo.a(additionalInfo, ctaRedact, additional_info_details != null ? AdditionalInfo.AdditionalInfoDetails.ADAPTER.redact(additional_info_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        AdditionalInfo additionalInfo = (AdditionalInfo) obj;
        reverseProtoWriter.writeBytes(additionalInfo.unknownFields());
        if (!Intrinsics.e(additionalInfo.getType(), AdditionalInfo.AdditionalInfoType.ADDITIONAL_INFO_TYPE_INVALID.INSTANCE)) {
            AdditionalInfo.AdditionalInfoType.ADAPTER.encodeWithTag(reverseProtoWriter, 3, additionalInfo.getType());
        }
        if (additionalInfo.getAdditional_info_details() != null) {
            AdditionalInfo.AdditionalInfoDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 2, additionalInfo.getAdditional_info_details());
        }
        if (additionalInfo.getCta() != null) {
            Cta.ADAPTER.encodeWithTag(reverseProtoWriter, 1, additionalInfo.getCta());
        }
    }
}
