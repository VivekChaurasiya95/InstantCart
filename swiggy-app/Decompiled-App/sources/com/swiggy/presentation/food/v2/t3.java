package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.ReverseProtoWriter;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class t3 extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        LogoCtx logoCtxDecode = null;
        String strDecode = "";
        String strDecode2 = strDecode;
        int iIntValue = 0;
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoDecode = null;
        String strDecode3 = strDecode2;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new EgregiousCartComms(logoCtxDecode, strDecode3, strDecode, arrayList, iIntValue, strDecode2, lotteCardInfoDecode, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    logoCtxDecode = LogoCtx.ADAPTER.decode(protoReader);
                    break;
                case 2:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    arrayList.add(ButtonInfo.ADAPTER.decode(protoReader));
                    break;
                case 5:
                    iIntValue = ProtoAdapter.INT32.decode(protoReader).intValue();
                    break;
                case 6:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 7:
                    lotteCardInfoDecode = LotteInfoLayoutCard.LotteCardInfo.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        EgregiousCartComms egregiousCartComms = (EgregiousCartComms) obj;
        if (egregiousCartComms.getLogo_ctx() != null) {
            LogoCtx.ADAPTER.encodeWithTag(protoWriter, 1, egregiousCartComms.getLogo_ctx());
        }
        if (!Intrinsics.e(egregiousCartComms.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, egregiousCartComms.getTitle());
        }
        if (!Intrinsics.e(egregiousCartComms.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, egregiousCartComms.getDescription());
        }
        ButtonInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, egregiousCartComms.getButton_info());
        if (egregiousCartComms.getSnooze_till_days() != 0) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(egregiousCartComms.getSnooze_till_days()));
        }
        if (!Intrinsics.e(egregiousCartComms.getSnooze_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, egregiousCartComms.getSnooze_message());
        }
        if (egregiousCartComms.getLotte() != null) {
            LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(protoWriter, 7, egregiousCartComms.getLotte());
        }
        protoWriter.writeBytes(egregiousCartComms.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        EgregiousCartComms egregiousCartComms = (EgregiousCartComms) obj;
        int iE = egregiousCartComms.unknownFields().e();
        if (egregiousCartComms.getLogo_ctx() != null) {
            iE += LogoCtx.ADAPTER.encodedSizeWithTag(1, egregiousCartComms.getLogo_ctx());
        }
        if (!Intrinsics.e(egregiousCartComms.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, egregiousCartComms.getTitle());
        }
        if (!Intrinsics.e(egregiousCartComms.getDescription(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, egregiousCartComms.getDescription());
        }
        int iEncodedSizeWithTag = ButtonInfo.ADAPTER.asRepeated().encodedSizeWithTag(4, egregiousCartComms.getButton_info()) + iE;
        if (egregiousCartComms.getSnooze_till_days() != 0) {
            iEncodedSizeWithTag += ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(egregiousCartComms.getSnooze_till_days()));
        }
        if (!Intrinsics.e(egregiousCartComms.getSnooze_message(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(6, egregiousCartComms.getSnooze_message());
        }
        return egregiousCartComms.getLotte() != null ? LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodedSizeWithTag(7, egregiousCartComms.getLotte()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        EgregiousCartComms egregiousCartComms = (EgregiousCartComms) obj;
        LogoCtx logo_ctx = egregiousCartComms.getLogo_ctx();
        LogoCtx logoCtxRedact = logo_ctx != null ? LogoCtx.ADAPTER.redact(logo_ctx) : null;
        List listM256redactElements = Internal.m256redactElements(egregiousCartComms.getButton_info(), ButtonInfo.ADAPTER);
        LotteInfoLayoutCard.LotteCardInfo lotte = egregiousCartComms.getLotte();
        return EgregiousCartComms.a(egregiousCartComms, logoCtxRedact, listM256redactElements, lotte != null ? LotteInfoLayoutCard.LotteCardInfo.ADAPTER.redact(lotte) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        EgregiousCartComms egregiousCartComms = (EgregiousCartComms) obj;
        reverseProtoWriter.writeBytes(egregiousCartComms.unknownFields());
        if (egregiousCartComms.getLotte() != null) {
            LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 7, egregiousCartComms.getLotte());
        }
        if (!Intrinsics.e(egregiousCartComms.getSnooze_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 6, egregiousCartComms.getSnooze_message());
        }
        if (egregiousCartComms.getSnooze_till_days() != 0) {
            ProtoAdapter.INT32.encodeWithTag(reverseProtoWriter, 5, Integer.valueOf(egregiousCartComms.getSnooze_till_days()));
        }
        ButtonInfo.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 4, egregiousCartComms.getButton_info());
        if (!Intrinsics.e(egregiousCartComms.getDescription(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, egregiousCartComms.getDescription());
        }
        if (!Intrinsics.e(egregiousCartComms.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, egregiousCartComms.getTitle());
        }
        if (egregiousCartComms.getLogo_ctx() != null) {
            LogoCtx.ADAPTER.encodeWithTag(reverseProtoWriter, 1, egregiousCartComms.getLogo_ctx());
        }
    }
}
