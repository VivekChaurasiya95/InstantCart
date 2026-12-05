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
public final class uf extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x002e. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        String strDecode6 = strDecode5;
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoDecode = null;
        String strDecode7 = null;
        SuperButton superButtonDecode = null;
        SuperButton superButtonDecode2 = null;
        Padding paddingDecode = null;
        Analytics analyticsDecode = null;
        BorderAnimationConfig borderAnimationConfigDecode = null;
        boolean zBooleanValue = false;
        String strDecode8 = strDecode6;
        String strDecode9 = strDecode8;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode8;
            if (iNextTag == -1) {
                return new NBAWidget(str, str2, strDecode9, strDecode2, strDecode3, strDecode4, arrayList, lotteCardInfoDecode, strDecode7, superButtonDecode, superButtonDecode2, strDecode5, strDecode6, paddingDecode, analyticsDecode, borderAnimationConfigDecode, zBooleanValue, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    break;
                case 2:
                    strDecode8 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 3:
                    strDecode9 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 4:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 5:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 6:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 7:
                    arrayList.add(NBAWidget.DishItem.ADAPTER.decode(protoReader));
                    strDecode = str;
                    strDecode8 = str2;
                    break;
                case 8:
                    lotteCardInfoDecode = LotteInfoLayoutCard.LotteCardInfo.ADAPTER.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 9:
                    strDecode7 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 10:
                    superButtonDecode = SuperButton.ADAPTER.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 11:
                    superButtonDecode2 = SuperButton.ADAPTER.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 12:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 13:
                    paddingDecode = Padding.ADAPTER.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 14:
                    analyticsDecode = Analytics.ADAPTER.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 15:
                    borderAnimationConfigDecode = BorderAnimationConfig.ADAPTER.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 16:
                    strDecode6 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                case 17:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode8 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode8 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        NBAWidget nBAWidget = (NBAWidget) obj;
        if (!Intrinsics.e(nBAWidget.getId(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, nBAWidget.getId());
        }
        if (!Intrinsics.e(nBAWidget.getBg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, nBAWidget.getBg_color());
        }
        if (!Intrinsics.e(nBAWidget.getTitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, nBAWidget.getTitle());
        }
        if (!Intrinsics.e(nBAWidget.getTitle_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, nBAWidget.getTitle_text_color());
        }
        if (!Intrinsics.e(nBAWidget.getSubtitle(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, nBAWidget.getSubtitle());
        }
        if (!Intrinsics.e(nBAWidget.getSubtitle_text_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, nBAWidget.getSubtitle_text_color());
        }
        NBAWidget.DishItem.ADAPTER.asRepeated().encodeWithTag(protoWriter, 7, nBAWidget.getItems());
        if (nBAWidget.getPrimary_button() != null) {
            SuperButton.ADAPTER.encodeWithTag(protoWriter, 10, nBAWidget.getPrimary_button());
        }
        if (nBAWidget.getSecondary_button() != null) {
            SuperButton.ADAPTER.encodeWithTag(protoWriter, 11, nBAWidget.getSecondary_button());
        }
        if (!Intrinsics.e(nBAWidget.getOtp(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 12, nBAWidget.getOtp());
        }
        if (!Intrinsics.e(nBAWidget.getOtp_bg_color(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, nBAWidget.getOtp_bg_color());
        }
        if (nBAWidget.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(protoWriter, 13, nBAWidget.getWidget_padding());
        }
        if (nBAWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(protoWriter, 14, nBAWidget.getAnalytics());
        }
        if (nBAWidget.getBorder_animation_config() != null) {
            BorderAnimationConfig.ADAPTER.encodeWithTag(protoWriter, 15, nBAWidget.getBorder_animation_config());
        }
        if (nBAWidget.getShakeable()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 17, Boolean.valueOf(nBAWidget.getShakeable()));
        }
        LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(protoWriter, 8, nBAWidget.getLottie_info());
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, nBAWidget.getImage_id());
        protoWriter.writeBytes(nBAWidget.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        NBAWidget nBAWidget = (NBAWidget) obj;
        int iE = nBAWidget.unknownFields().e();
        if (!Intrinsics.e(nBAWidget.getId(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, nBAWidget.getId());
        }
        if (!Intrinsics.e(nBAWidget.getBg_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, nBAWidget.getBg_color());
        }
        if (!Intrinsics.e(nBAWidget.getTitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(3, nBAWidget.getTitle());
        }
        if (!Intrinsics.e(nBAWidget.getTitle_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(4, nBAWidget.getTitle_text_color());
        }
        if (!Intrinsics.e(nBAWidget.getSubtitle(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(5, nBAWidget.getSubtitle());
        }
        if (!Intrinsics.e(nBAWidget.getSubtitle_text_color(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(6, nBAWidget.getSubtitle_text_color());
        }
        int iEncodedSizeWithTag = LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodedSizeWithTag(8, nBAWidget.getLottie_info()) + NBAWidget.DishItem.ADAPTER.asRepeated().encodedSizeWithTag(7, nBAWidget.getItems()) + iE;
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag2 = protoAdapter.encodedSizeWithTag(9, nBAWidget.getImage_id()) + iEncodedSizeWithTag;
        if (nBAWidget.getPrimary_button() != null) {
            iEncodedSizeWithTag2 += SuperButton.ADAPTER.encodedSizeWithTag(10, nBAWidget.getPrimary_button());
        }
        if (nBAWidget.getSecondary_button() != null) {
            iEncodedSizeWithTag2 += SuperButton.ADAPTER.encodedSizeWithTag(11, nBAWidget.getSecondary_button());
        }
        if (!Intrinsics.e(nBAWidget.getOtp(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(12, nBAWidget.getOtp());
        }
        if (!Intrinsics.e(nBAWidget.getOtp_bg_color(), "")) {
            iEncodedSizeWithTag2 += protoAdapter.encodedSizeWithTag(16, nBAWidget.getOtp_bg_color());
        }
        if (nBAWidget.getWidget_padding() != null) {
            iEncodedSizeWithTag2 += Padding.ADAPTER.encodedSizeWithTag(13, nBAWidget.getWidget_padding());
        }
        if (nBAWidget.getAnalytics() != null) {
            iEncodedSizeWithTag2 += Analytics.ADAPTER.encodedSizeWithTag(14, nBAWidget.getAnalytics());
        }
        if (nBAWidget.getBorder_animation_config() != null) {
            iEncodedSizeWithTag2 += BorderAnimationConfig.ADAPTER.encodedSizeWithTag(15, nBAWidget.getBorder_animation_config());
        }
        return nBAWidget.getShakeable() ? ProtoAdapter.BOOL.encodedSizeWithTag(17, Boolean.valueOf(nBAWidget.getShakeable())) + iEncodedSizeWithTag2 : iEncodedSizeWithTag2;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        NBAWidget nBAWidget = (NBAWidget) obj;
        List listM256redactElements = Internal.m256redactElements(nBAWidget.getItems(), NBAWidget.DishItem.ADAPTER);
        LotteInfoLayoutCard.LotteCardInfo lottie_info = nBAWidget.getLottie_info();
        LotteInfoLayoutCard.LotteCardInfo lotteCardInfoRedact = lottie_info != null ? LotteInfoLayoutCard.LotteCardInfo.ADAPTER.redact(lottie_info) : null;
        SuperButton primary_button = nBAWidget.getPrimary_button();
        SuperButton superButtonRedact = primary_button != null ? SuperButton.ADAPTER.redact(primary_button) : null;
        SuperButton secondary_button = nBAWidget.getSecondary_button();
        SuperButton superButtonRedact2 = secondary_button != null ? SuperButton.ADAPTER.redact(secondary_button) : null;
        Padding widget_padding = nBAWidget.getWidget_padding();
        Padding paddingRedact = widget_padding != null ? Padding.ADAPTER.redact(widget_padding) : null;
        Analytics analytics = nBAWidget.getAnalytics();
        Analytics analyticsRedact = analytics != null ? Analytics.ADAPTER.redact(analytics) : null;
        BorderAnimationConfig border_animation_config = nBAWidget.getBorder_animation_config();
        return NBAWidget.a(nBAWidget, listM256redactElements, lotteCardInfoRedact, superButtonRedact, superButtonRedact2, paddingRedact, analyticsRedact, border_animation_config != null ? BorderAnimationConfig.ADAPTER.redact(border_animation_config) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        NBAWidget nBAWidget = (NBAWidget) obj;
        reverseProtoWriter.writeBytes(nBAWidget.unknownFields());
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(reverseProtoWriter, 9, nBAWidget.getImage_id());
        LotteInfoLayoutCard.LotteCardInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 8, nBAWidget.getLottie_info());
        if (nBAWidget.getShakeable()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 17, Boolean.valueOf(nBAWidget.getShakeable()));
        }
        if (nBAWidget.getBorder_animation_config() != null) {
            BorderAnimationConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 15, nBAWidget.getBorder_animation_config());
        }
        if (nBAWidget.getAnalytics() != null) {
            Analytics.ADAPTER.encodeWithTag(reverseProtoWriter, 14, nBAWidget.getAnalytics());
        }
        if (nBAWidget.getWidget_padding() != null) {
            Padding.ADAPTER.encodeWithTag(reverseProtoWriter, 13, nBAWidget.getWidget_padding());
        }
        if (!Intrinsics.e(nBAWidget.getOtp_bg_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 16, nBAWidget.getOtp_bg_color());
        }
        if (!Intrinsics.e(nBAWidget.getOtp(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 12, nBAWidget.getOtp());
        }
        if (nBAWidget.getSecondary_button() != null) {
            SuperButton.ADAPTER.encodeWithTag(reverseProtoWriter, 11, nBAWidget.getSecondary_button());
        }
        if (nBAWidget.getPrimary_button() != null) {
            SuperButton.ADAPTER.encodeWithTag(reverseProtoWriter, 10, nBAWidget.getPrimary_button());
        }
        NBAWidget.DishItem.ADAPTER.asRepeated().encodeWithTag(reverseProtoWriter, 7, nBAWidget.getItems());
        if (!Intrinsics.e(nBAWidget.getSubtitle_text_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 6, nBAWidget.getSubtitle_text_color());
        }
        if (!Intrinsics.e(nBAWidget.getSubtitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 5, nBAWidget.getSubtitle());
        }
        if (!Intrinsics.e(nBAWidget.getTitle_text_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, nBAWidget.getTitle_text_color());
        }
        if (!Intrinsics.e(nBAWidget.getTitle(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 3, nBAWidget.getTitle());
        }
        if (!Intrinsics.e(nBAWidget.getBg_color(), "")) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 2, nBAWidget.getBg_color());
        }
        if (Intrinsics.e(nBAWidget.getId(), "")) {
            return;
        }
        protoAdapter.encodeWithTag(reverseProtoWriter, 1, nBAWidget.getId());
    }
}
