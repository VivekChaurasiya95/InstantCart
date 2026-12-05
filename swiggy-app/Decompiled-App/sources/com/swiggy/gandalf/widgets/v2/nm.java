package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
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
public final class nm extends ProtoAdapter {
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        StatusCard.CoreSection.BodyLayout.BODY_LAYOUT_INVALID body_layout_invalid = StatusCard.CoreSection.BodyLayout.BODY_LAYOUT_INVALID.INSTANCE;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String strDecode = "";
        String strDecode2 = strDecode;
        String strDecode3 = strDecode2;
        boolean zBooleanValue = false;
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoDecode = null;
        StatusCard.RatingDetails ratingDetailsDecode = null;
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoDecode2 = null;
        StatusCard.CoreSection.BodyLayout bodyLayoutDecode = body_layout_invalid;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                return new StatusCard.CoreSection(strDecode4, strDecode5, strDecode, strDecode2, strDecode3, bodyLayoutDecode, arrayList, zBooleanValue, lotteCardInfoDecode, ratingDetailsDecode, lotteCardInfoDecode2, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 2:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 3:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    break;
                case 6:
                    try {
                        bodyLayoutDecode = StatusCard.CoreSection.BodyLayout.ADAPTER.decode(protoReader);
                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                        protoReader.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        bodyLayoutDecode = bodyLayoutDecode;
                        strDecode4 = strDecode4;
                        strDecode5 = strDecode5;
                    }
                    break;
                case 7:
                    arrayList.add(StatusCard.BodyMessage.ADAPTER.decode(protoReader));
                    bodyLayoutDecode = bodyLayoutDecode;
                    strDecode4 = strDecode4;
                    strDecode5 = strDecode5;
                    break;
                case 8:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    break;
                case 9:
                    lotteCardInfoDecode = LotteInfoLayoutCard.LotteCardInfo.ADAPTER.decode(protoReader);
                    break;
                case 10:
                    ratingDetailsDecode = StatusCard.RatingDetails.ADAPTER.decode(protoReader);
                    break;
                case 11:
                    lotteCardInfoDecode2 = LotteInfoLayoutCard.LotteCardInfo.ADAPTER.decode(protoReader);
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    bodyLayoutDecode = bodyLayoutDecode;
                    strDecode4 = strDecode4;
                    strDecode5 = strDecode5;
                    break;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        StatusCard.CoreSection coreSection = (StatusCard.CoreSection) obj;
        if (!Intrinsics.e(coreSection.getStatus_start_icon_id(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, coreSection.getStatus_start_icon_id());
        }
        if (!Intrinsics.e(coreSection.getStatus_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, coreSection.getStatus_text());
        }
        if (!Intrinsics.e(coreSection.getStatus_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, coreSection.getStatus_colour());
        }
        if (!Intrinsics.e(coreSection.getTitle_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, coreSection.getTitle_message());
        }
        if (!Intrinsics.e(coreSection.getTitle_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, coreSection.getTitle_colour());
        }
        if (!Intrinsics.e(coreSection.getBody_layout(), StatusCard.CoreSection.BodyLayout.BODY_LAYOUT_INVALID.INSTANCE)) {
            StatusCard.CoreSection.BodyLayout.ADAPTER.encodeWithTag(protoWriter, 6, coreSection.getBody_layout());
        }
        StatusCard.BodyMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, coreSection.getMessages());
        if (coreSection.getShow_ratings()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 8, Boolean.valueOf(coreSection.getShow_ratings()));
        }
        if (coreSection.getLottie_info() != null) {
            LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(protoWriter, 9, coreSection.getLottie_info());
        }
        if (coreSection.getRating_details() != null) {
            StatusCard.RatingDetails.ADAPTER.encodeWithTag(protoWriter, 10, coreSection.getRating_details());
        }
        if (coreSection.getCollapsed_state_lottie_info() != null) {
            LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(protoWriter, 11, coreSection.getCollapsed_state_lottie_info());
        }
        protoWriter.writeBytes(coreSection.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        StatusCard.CoreSection coreSection = (StatusCard.CoreSection) obj;
        int iE = coreSection.unknownFields().e();
        if (!Intrinsics.e(coreSection.getStatus_start_icon_id(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, coreSection.getStatus_start_icon_id());
        }
        if (!Intrinsics.e(coreSection.getStatus_text(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, coreSection.getStatus_text());
        }
        if (!Intrinsics.e(coreSection.getStatus_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, coreSection.getStatus_colour());
        }
        if (!Intrinsics.e(coreSection.getTitle_message(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, coreSection.getTitle_message());
        }
        if (!Intrinsics.e(coreSection.getTitle_colour(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, coreSection.getTitle_colour());
        }
        if (!Intrinsics.e(coreSection.getBody_layout(), StatusCard.CoreSection.BodyLayout.BODY_LAYOUT_INVALID.INSTANCE)) {
            iE += StatusCard.CoreSection.BodyLayout.ADAPTER.encodedSizeWithTag(6, coreSection.getBody_layout());
        }
        int iEncodedSizeWithTag = StatusCard.BodyMessage.ADAPTER.asRepeated().encodedSizeWithTag(7, coreSection.getMessages()) + iE;
        if (coreSection.getShow_ratings()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(8, Boolean.valueOf(coreSection.getShow_ratings()));
        }
        if (coreSection.getLottie_info() != null) {
            iEncodedSizeWithTag += LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodedSizeWithTag(9, coreSection.getLottie_info());
        }
        if (coreSection.getRating_details() != null) {
            iEncodedSizeWithTag += StatusCard.RatingDetails.ADAPTER.encodedSizeWithTag(10, coreSection.getRating_details());
        }
        return coreSection.getCollapsed_state_lottie_info() != null ? LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodedSizeWithTag(11, coreSection.getCollapsed_state_lottie_info()) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        StatusCard.CoreSection coreSection = (StatusCard.CoreSection) obj;
        List listM256redactElements = Internal.m256redactElements(coreSection.getMessages(), StatusCard.BodyMessage.ADAPTER);
        LotteInfoLayoutCard.LotteCardInfo lottie_info = coreSection.getLottie_info();
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoRedact = lottie_info != null ? LotteInfoLayoutCard.LotteCardInfo.ADAPTER.redact(lottie_info) : null;
        StatusCard.RatingDetails rating_details = coreSection.getRating_details();
        StatusCard.RatingDetails ratingDetailsRedact = rating_details != null ? StatusCard.RatingDetails.ADAPTER.redact(rating_details) : null;
        LotteInfoLayoutCard.LotteCardInfo collapsed_state_lottie_info = coreSection.getCollapsed_state_lottie_info();
        return StatusCard.CoreSection.a(coreSection, listM256redactElements, lotteCardInfoRedact, ratingDetailsRedact, collapsed_state_lottie_info != null ? LotteInfoLayoutCard.LotteCardInfo.ADAPTER.redact(collapsed_state_lottie_info) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        StatusCard.CoreSection coreSection = (StatusCard.CoreSection) obj;
        reverseProtoWriter.writeBytes(coreSection.unknownFields());
        if (coreSection.getCollapsed_state_lottie_info() != null) {
            LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 11, coreSection.getCollapsed_state_lottie_info());
        }
        if (coreSection.getRating_details() != null) {
            StatusCard.RatingDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 10, coreSection.getRating_details());
        }
        if (coreSection.getLottie_info() != null) {
            LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 9, coreSection.getLottie_info());
        }
        if (coreSection.getShow_ratings()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 8, Boolean.valueOf(coreSection.getShow_ratings()));
        }
        StatusCard.BodyMessage.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 7, coreSection.getMessages());
        if (!Intrinsics.e(coreSection.getBody_layout(), StatusCard.CoreSection.BodyLayout.BODY_LAYOUT_INVALID.INSTANCE)) {
            StatusCard.CoreSection.BodyLayout.ADAPTER.encodeWithTag(reverseProtoWriter, 6, coreSection.getBody_layout());
        }
        if (!Intrinsics.e(coreSection.getTitle_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 5, coreSection.getTitle_colour());
        }
        if (!Intrinsics.e(coreSection.getTitle_message(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 4, coreSection.getTitle_message());
        }
        if (!Intrinsics.e(coreSection.getStatus_colour(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 3, coreSection.getStatus_colour());
        }
        if (!Intrinsics.e(coreSection.getStatus_text(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, coreSection.getStatus_text());
        }
        if (Intrinsics.e(coreSection.getStatus_start_icon_id(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, coreSection.getStatus_start_icon_id());
    }
}
