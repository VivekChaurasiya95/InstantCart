package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class wd extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        LotteInfoLayoutCard.LotteStyle lotteStyleDecode = null;
        ViewConfig viewConfigDecode = null;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new LottieConfig(strDecode, lotteStyleDecode, arrayList, viewConfigDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            if (iNextTag == 1) {
                strDecode = ProtoAdapter.STRING.decode(protoReader);
            } else if (iNextTag == 2) {
                lotteStyleDecode = LotteInfoLayoutCard.LotteStyle.ADAPTER.decode(protoReader);
            } else if (iNextTag == 3) {
                arrayList.add(DynamicInfo.ADAPTER.decode(protoReader));
            } else if (iNextTag != 4) {
                protoReader.readUnknownField(iNextTag);
            } else {
                viewConfigDecode = ViewConfig.ADAPTER.decode(protoReader);
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        LottieConfig lottieConfig = (LottieConfig) obj;
        if (!Intrinsics.e(lottieConfig.getUrl(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, lottieConfig.getUrl());
        }
        if (lottieConfig.getLottie_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(protoWriter, 2, lottieConfig.getLottie_style());
        }
        DynamicInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, lottieConfig.getDynamic_text());
        if (lottieConfig.getView_config() != null) {
            ViewConfig.ADAPTER.encodeWithTag(protoWriter, 4, lottieConfig.getView_config());
        }
        protoWriter.writeBytes(lottieConfig.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        LottieConfig lottieConfig = (LottieConfig) obj;
        int iE = lottieConfig.unknownFields().e();
        if (!Intrinsics.e(lottieConfig.getUrl(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, lottieConfig.getUrl());
        }
        if (lottieConfig.getLottie_style() != null) {
            iE += LotteInfoLayoutCard.LotteStyle.ADAPTER.encodedSizeWithTag(2, lottieConfig.getLottie_style());
        }
        int iEncodedSizeWithTag = DynamicInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, lottieConfig.getDynamic_text()) + iE;
        return lottieConfig.getView_config() != null ? ViewConfig.ADAPTER.encodedSizeWithTag(4, lottieConfig.getView_config()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        LottieConfig lottieConfig = (LottieConfig) obj;
        LotteInfoLayoutCard.LotteStyle lottie_style = lottieConfig.getLottie_style();
        LotteInfoLayoutCard.LotteStyle lotteStyleRedact = lottie_style != null ? LotteInfoLayoutCard.LotteStyle.ADAPTER.redact(lottie_style) : null;
        List listM256redactElements = Internal.m256redactElements(lottieConfig.getDynamic_text(), DynamicInfo.ADAPTER);
        ViewConfig view_config = lottieConfig.getView_config();
        return LottieConfig.a(lottieConfig, lotteStyleRedact, listM256redactElements, view_config != null ? ViewConfig.ADAPTER.redact(view_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        LottieConfig lottieConfig = (LottieConfig) obj;
        reverseProtoWriter.writeBytes(lottieConfig.unknownFields());
        if (lottieConfig.getView_config() != null) {
            ViewConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 4, lottieConfig.getView_config());
        }
        DynamicInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 3, lottieConfig.getDynamic_text());
        if (lottieConfig.getLottie_style() != null) {
            LotteInfoLayoutCard.LotteStyle.ADAPTER.encodeWithTag(reverseProtoWriter, 2, lottieConfig.getLottie_style());
        }
        if (Intrinsics.e(lottieConfig.getUrl(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, lottieConfig.getUrl());
    }
}
