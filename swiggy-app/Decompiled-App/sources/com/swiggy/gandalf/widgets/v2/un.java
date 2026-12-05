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
public final class un extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        SurgeWidget.SurgeVariant.SURGE_VARIANT_INVALID surge_variant_invalid = SurgeWidget.SurgeVariant.SURGE_VARIANT_INVALID.INSTANCE;
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        SurgeWidget.BackgroundLottie backgroundLottieDecode = null;
        SurgeWidget.SurgeVariant surgeVariantDecode = surge_variant_invalid;
        String strDecode4 = strDecode3;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new SurgeWidget(strDecode4, strDecode, strDecode2, strDecode3, backgroundLottieDecode, surgeVariantDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    backgroundLottieDecode = SurgeWidget.BackgroundLottie.ADAPTER.decode(protoReader);
                    break;
                case 6:
                    try {
                        surgeVariantDecode = SurgeWidget.SurgeVariant.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                    }
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        SurgeWidget surgeWidget = (SurgeWidget) obj;
        if (!Intrinsics.e(surgeWidget.getIcon_url(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, surgeWidget.getIcon_url());
        }
        if (!Intrinsics.e(surgeWidget.getHeader_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, surgeWidget.getHeader_text());
        }
        if (!Intrinsics.e(surgeWidget.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, surgeWidget.getSub_text());
        }
        if (!Intrinsics.e(surgeWidget.getSurge_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, surgeWidget.getSurge_type());
        }
        if (surgeWidget.getLottie() != null) {
            SurgeWidget.BackgroundLottie.ADAPTER.encodeWithTag(protoWriter, 5, surgeWidget.getLottie());
        }
        if (!Intrinsics.e(surgeWidget.getVariant(), SurgeWidget.SurgeVariant.SURGE_VARIANT_INVALID.INSTANCE)) {
            SurgeWidget.SurgeVariant.ADAPTER.encodeWithTag(protoWriter, 6, surgeWidget.getVariant());
        }
        protoWriter.writeBytes(surgeWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        SurgeWidget surgeWidget = (SurgeWidget) obj;
        int iE = surgeWidget.unknownFields().e();
        if (!Intrinsics.e(surgeWidget.getIcon_url(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, surgeWidget.getIcon_url());
        }
        if (!Intrinsics.e(surgeWidget.getHeader_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, surgeWidget.getHeader_text());
        }
        if (!Intrinsics.e(surgeWidget.getSub_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, surgeWidget.getSub_text());
        }
        if (!Intrinsics.e(surgeWidget.getSurge_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, surgeWidget.getSurge_type());
        }
        if (surgeWidget.getLottie() != null) {
            iE += SurgeWidget.BackgroundLottie.ADAPTER.encodedSizeWithTag(5, surgeWidget.getLottie());
        }
        return !Intrinsics.e(surgeWidget.getVariant(), SurgeWidget.SurgeVariant.SURGE_VARIANT_INVALID.INSTANCE) ? SurgeWidget.SurgeVariant.ADAPTER.encodedSizeWithTag(6, surgeWidget.getVariant()) + iE : iE;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        SurgeWidget surgeWidget = (SurgeWidget) obj;
        SurgeWidget.BackgroundLottie lottie = surgeWidget.getLottie();
        return SurgeWidget.a(surgeWidget, lottie != null ? SurgeWidget.BackgroundLottie.ADAPTER.redact(lottie) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        SurgeWidget surgeWidget = (SurgeWidget) obj;
        reverseProtoWriter.writeBytes(surgeWidget.unknownFields());
        if (!Intrinsics.e(surgeWidget.getVariant(), SurgeWidget.SurgeVariant.SURGE_VARIANT_INVALID.INSTANCE)) {
            SurgeWidget.SurgeVariant.ADAPTER.encodeWithTag(reverseProtoWriter, 6, surgeWidget.getVariant());
        }
        if (surgeWidget.getLottie() != null) {
            SurgeWidget.BackgroundLottie.ADAPTER.encodeWithTag(reverseProtoWriter, 5, surgeWidget.getLottie());
        }
        if (!Intrinsics.e(surgeWidget.getSurge_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, surgeWidget.getSurge_type());
        }
        if (!Intrinsics.e(surgeWidget.getSub_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, surgeWidget.getSub_text());
        }
        if (!Intrinsics.e(surgeWidget.getHeader_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, surgeWidget.getHeader_text());
        }
        if (Intrinsics.e(surgeWidget.getIcon_url(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, surgeWidget.getIcon_url());
    }
}
