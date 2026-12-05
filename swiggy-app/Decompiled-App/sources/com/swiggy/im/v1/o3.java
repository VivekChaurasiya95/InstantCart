package com.swiggy.im.v1;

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
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes5.dex */
public final class o3 extends ProtoAdapter {
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0032. Please report as an issue. */
    @Override // com.squareup.wire.ProtoAdapter
    public final Object decode(ProtoReader protoReader) throws IOException {
        String strDecode;
        ArrayList arrayList = new ArrayList();
        long jBeginMessage = protoReader.beginMessage();
        String str = "";
        String strDecode2 = str;
        String strDecode3 = strDecode2;
        int iIntValue = 0;
        boolean zBooleanValue = false;
        boolean zBooleanValue2 = false;
        boolean zBooleanValue3 = false;
        boolean zBooleanValue4 = false;
        boolean zBooleanValue5 = false;
        PodDetails podDetailsDecode = null;
        DiscountInfo discountInfoDecode = null;
        CartConstraints cartConstraintsDecode = null;
        FeatureFlags featureFlagsDecode = null;
        PrintDetails printDetailsDecode = null;
        ThemeConfig themeConfigDecode = null;
        UserPassDetails userPassDetailsDecode = null;
        String strDecode4 = strDecode3;
        String strDecode5 = strDecode4;
        while (true) {
            int iNextTag = protoReader.nextTag();
            String str2 = strDecode4;
            if (iNextTag == -1) {
                return new PageConfigs(str, str2, iIntValue, podDetailsDecode, arrayList, discountInfoDecode, zBooleanValue, strDecode5, zBooleanValue2, zBooleanValue3, cartConstraintsDecode, featureFlagsDecode, printDetailsDecode, strDecode2, themeConfigDecode, strDecode3, userPassDetailsDecode, zBooleanValue4, zBooleanValue5, protoReader.endMessageAndGetUnknownFields(jBeginMessage));
            }
            switch (iNextTag) {
                case 1:
                    strDecode = ProtoAdapter.STRING.decode(protoReader);
                    strDecode4 = str2;
                    break;
                case 2:
                    strDecode4 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode = str;
                    break;
                case 3:
                    iIntValue = ProtoAdapter.UINT32.decode(protoReader).intValue();
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 4:
                    podDetailsDecode = PodDetails.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 5:
                    arrayList.add(PodDetails.ADAPTER.decode(protoReader));
                    strDecode = str;
                    strDecode4 = str2;
                    break;
                case 6:
                    discountInfoDecode = DiscountInfo.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 7:
                    zBooleanValue = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 8:
                    strDecode5 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 9:
                    zBooleanValue2 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 10:
                    zBooleanValue3 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 11:
                    cartConstraintsDecode = CartConstraints.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 12:
                    featureFlagsDecode = FeatureFlags.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 13:
                    printDetailsDecode = PrintDetails.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 14:
                    strDecode2 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 15:
                    themeConfigDecode = ThemeConfig.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 16:
                    strDecode3 = ProtoAdapter.STRING.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 17:
                    userPassDetailsDecode = UserPassDetails.ADAPTER.decode(protoReader);
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case 18:
                    zBooleanValue4 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                    zBooleanValue5 = ProtoAdapter.BOOL.decode(protoReader).booleanValue();
                    strDecode4 = str2;
                    strDecode = str;
                    break;
                default:
                    protoReader.readUnknownField(iNextTag);
                    strDecode = str;
                    strDecode4 = str2;
                    break;
            }
            str = strDecode;
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ProtoWriter protoWriter, Object obj) throws IOException {
        PageConfigs pageConfigs = (PageConfigs) obj;
        if (!Intrinsics.e(pageConfigs.getServiceability_status(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, pageConfigs.getServiceability_status());
        }
        if (!Intrinsics.e(pageConfigs.getServiceability_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, pageConfigs.getServiceability_type());
        }
        if (pageConfigs.getLayout_id() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 3, Integer.valueOf(pageConfigs.getLayout_id()));
        }
        if (pageConfigs.getPod_details() != null) {
            PodDetails.ADAPTER.encodeWithTag(protoWriter, 4, pageConfigs.getPod_details());
        }
        PodDetails.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, pageConfigs.getPod_details_list());
        if (pageConfigs.getDiscount_info() != null) {
            DiscountInfo.ADAPTER.encodeWithTag(protoWriter, 6, pageConfigs.getDiscount_info());
        }
        if (pageConfigs.getShow_im_launcher_dialog()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 7, Boolean.valueOf(pageConfigs.getShow_im_launcher_dialog()));
        }
        if (!Intrinsics.e(pageConfigs.getMeta_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, pageConfigs.getMeta_info());
        }
        if (pageConfigs.getShow_ai_search_results()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(pageConfigs.getShow_ai_search_results()));
        }
        if (pageConfigs.getContextual_discovery_widget_shown_on_srp()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 10, Boolean.valueOf(pageConfigs.getContextual_discovery_widget_shown_on_srp()));
        }
        if (pageConfigs.getCart_constraints() != null) {
            CartConstraints.ADAPTER.encodeWithTag(protoWriter, 11, pageConfigs.getCart_constraints());
        }
        if (pageConfigs.getFeature_flags() != null) {
            FeatureFlags.ADAPTER.encodeWithTag(protoWriter, 12, pageConfigs.getFeature_flags());
        }
        if (pageConfigs.getPrint_details() != null) {
            PrintDetails.ADAPTER.encodeWithTag(protoWriter, 13, pageConfigs.getPrint_details());
        }
        if (!Intrinsics.e(pageConfigs.getEncoded_loyalty_ctx(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 14, pageConfigs.getEncoded_loyalty_ctx());
        }
        if (pageConfigs.getTheme_config() != null) {
            ThemeConfig.ADAPTER.encodeWithTag(protoWriter, 15, pageConfigs.getTheme_config());
        }
        if (!Intrinsics.e(pageConfigs.getWidget_pagination_state(), "")) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 16, pageConfigs.getWidget_pagination_state());
        }
        if (pageConfigs.getUser_pass_details() != null) {
            UserPassDetails.ADAPTER.encodeWithTag(protoWriter, 17, pageConfigs.getUser_pass_details());
        }
        if (pageConfigs.getEligible_for_tobacco_half_card()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 18, Boolean.valueOf(pageConfigs.getEligible_for_tobacco_half_card()));
        }
        if (pageConfigs.getAi_search_eligible()) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 19, Boolean.valueOf(pageConfigs.getAi_search_eligible()));
        }
        protoWriter.writeBytes(pageConfigs.unknownFields());
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final int encodedSize(Object obj) {
        PageConfigs pageConfigs = (PageConfigs) obj;
        int iE = pageConfigs.unknownFields().e();
        if (!Intrinsics.e(pageConfigs.getServiceability_status(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(1, pageConfigs.getServiceability_status());
        }
        if (!Intrinsics.e(pageConfigs.getServiceability_type(), "")) {
            iE += ProtoAdapter.STRING.encodedSizeWithTag(2, pageConfigs.getServiceability_type());
        }
        if (pageConfigs.getLayout_id() != 0) {
            iE += ProtoAdapter.UINT32.encodedSizeWithTag(3, Integer.valueOf(pageConfigs.getLayout_id()));
        }
        if (pageConfigs.getPod_details() != null) {
            iE += PodDetails.ADAPTER.encodedSizeWithTag(4, pageConfigs.getPod_details());
        }
        int iEncodedSizeWithTag = PodDetails.ADAPTER.asRepeated().encodedSizeWithTag(5, pageConfigs.getPod_details_list()) + iE;
        if (pageConfigs.getDiscount_info() != null) {
            iEncodedSizeWithTag += DiscountInfo.ADAPTER.encodedSizeWithTag(6, pageConfigs.getDiscount_info());
        }
        if (pageConfigs.getShow_im_launcher_dialog()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(7, Boolean.valueOf(pageConfigs.getShow_im_launcher_dialog()));
        }
        if (!Intrinsics.e(pageConfigs.getMeta_info(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(8, pageConfigs.getMeta_info());
        }
        if (pageConfigs.getShow_ai_search_results()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(pageConfigs.getShow_ai_search_results()));
        }
        if (pageConfigs.getContextual_discovery_widget_shown_on_srp()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(10, Boolean.valueOf(pageConfigs.getContextual_discovery_widget_shown_on_srp()));
        }
        if (pageConfigs.getCart_constraints() != null) {
            iEncodedSizeWithTag += CartConstraints.ADAPTER.encodedSizeWithTag(11, pageConfigs.getCart_constraints());
        }
        if (pageConfigs.getFeature_flags() != null) {
            iEncodedSizeWithTag += FeatureFlags.ADAPTER.encodedSizeWithTag(12, pageConfigs.getFeature_flags());
        }
        if (pageConfigs.getPrint_details() != null) {
            iEncodedSizeWithTag += PrintDetails.ADAPTER.encodedSizeWithTag(13, pageConfigs.getPrint_details());
        }
        if (!Intrinsics.e(pageConfigs.getEncoded_loyalty_ctx(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(14, pageConfigs.getEncoded_loyalty_ctx());
        }
        if (pageConfigs.getTheme_config() != null) {
            iEncodedSizeWithTag += ThemeConfig.ADAPTER.encodedSizeWithTag(15, pageConfigs.getTheme_config());
        }
        if (!Intrinsics.e(pageConfigs.getWidget_pagination_state(), "")) {
            iEncodedSizeWithTag += ProtoAdapter.STRING.encodedSizeWithTag(16, pageConfigs.getWidget_pagination_state());
        }
        if (pageConfigs.getUser_pass_details() != null) {
            iEncodedSizeWithTag += UserPassDetails.ADAPTER.encodedSizeWithTag(17, pageConfigs.getUser_pass_details());
        }
        if (pageConfigs.getEligible_for_tobacco_half_card()) {
            iEncodedSizeWithTag += ProtoAdapter.BOOL.encodedSizeWithTag(18, Boolean.valueOf(pageConfigs.getEligible_for_tobacco_half_card()));
        }
        return pageConfigs.getAi_search_eligible() ? ProtoAdapter.BOOL.encodedSizeWithTag(19, Boolean.valueOf(pageConfigs.getAi_search_eligible())) + iEncodedSizeWithTag : iEncodedSizeWithTag;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final Object redact(Object obj) {
        PageConfigs pageConfigs = (PageConfigs) obj;
        PodDetails pod_details = pageConfigs.getPod_details();
        PodDetails podDetailsRedact = pod_details != null ? PodDetails.ADAPTER.redact(pod_details) : null;
        List listM256redactElements = Internal.m256redactElements(pageConfigs.getPod_details_list(), PodDetails.ADAPTER);
        DiscountInfo discount_info = pageConfigs.getDiscount_info();
        DiscountInfo discountInfoRedact = discount_info != null ? DiscountInfo.ADAPTER.redact(discount_info) : null;
        CartConstraints cart_constraints = pageConfigs.getCart_constraints();
        CartConstraints cartConstraintsRedact = cart_constraints != null ? CartConstraints.ADAPTER.redact(cart_constraints) : null;
        FeatureFlags feature_flags = pageConfigs.getFeature_flags();
        FeatureFlags featureFlagsRedact = feature_flags != null ? FeatureFlags.ADAPTER.redact(feature_flags) : null;
        PrintDetails print_details = pageConfigs.getPrint_details();
        PrintDetails printDetailsRedact = print_details != null ? PrintDetails.ADAPTER.redact(print_details) : null;
        ThemeConfig theme_config = pageConfigs.getTheme_config();
        ThemeConfig themeConfigRedact = theme_config != null ? ThemeConfig.ADAPTER.redact(theme_config) : null;
        UserPassDetails user_pass_details = pageConfigs.getUser_pass_details();
        return PageConfigs.a(pageConfigs, podDetailsRedact, listM256redactElements, discountInfoRedact, cartConstraintsRedact, featureFlagsRedact, printDetailsRedact, themeConfigRedact, user_pass_details != null ? UserPassDetails.ADAPTER.redact(user_pass_details) : null, ByteString.f88811d);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public final void encode(ReverseProtoWriter reverseProtoWriter, Object obj) throws IOException {
        PageConfigs pageConfigs = (PageConfigs) obj;
        reverseProtoWriter.writeBytes(pageConfigs.unknownFields());
        if (pageConfigs.getAi_search_eligible()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 19, Boolean.valueOf(pageConfigs.getAi_search_eligible()));
        }
        if (pageConfigs.getEligible_for_tobacco_half_card()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 18, Boolean.valueOf(pageConfigs.getEligible_for_tobacco_half_card()));
        }
        if (pageConfigs.getUser_pass_details() != null) {
            UserPassDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 17, pageConfigs.getUser_pass_details());
        }
        if (!Intrinsics.e(pageConfigs.getWidget_pagination_state(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 16, pageConfigs.getWidget_pagination_state());
        }
        if (pageConfigs.getTheme_config() != null) {
            ThemeConfig.ADAPTER.encodeWithTag(reverseProtoWriter, 15, pageConfigs.getTheme_config());
        }
        if (!Intrinsics.e(pageConfigs.getEncoded_loyalty_ctx(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 14, pageConfigs.getEncoded_loyalty_ctx());
        }
        if (pageConfigs.getPrint_details() != null) {
            PrintDetails.ADAPTER.encodeWithTag(reverseProtoWriter, 13, pageConfigs.getPrint_details());
        }
        if (pageConfigs.getFeature_flags() != null) {
            FeatureFlags.ADAPTER.encodeWithTag(reverseProtoWriter, 12, pageConfigs.getFeature_flags());
        }
        if (pageConfigs.getCart_constraints() != null) {
            CartConstraints.ADAPTER.encodeWithTag(reverseProtoWriter, 11, pageConfigs.getCart_constraints());
        }
        if (pageConfigs.getContextual_discovery_widget_shown_on_srp()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 10, Boolean.valueOf(pageConfigs.getContextual_discovery_widget_shown_on_srp()));
        }
        if (pageConfigs.getShow_ai_search_results()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 9, Boolean.valueOf(pageConfigs.getShow_ai_search_results()));
        }
        if (!Intrinsics.e(pageConfigs.getMeta_info(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 8, pageConfigs.getMeta_info());
        }
        if (pageConfigs.getShow_im_launcher_dialog()) {
            ProtoAdapter.BOOL.encodeWithTag(reverseProtoWriter, 7, Boolean.valueOf(pageConfigs.getShow_im_launcher_dialog()));
        }
        if (pageConfigs.getDiscount_info() != null) {
            DiscountInfo.ADAPTER.encodeWithTag(reverseProtoWriter, 6, pageConfigs.getDiscount_info());
        }
        ProtoAdapter<PodDetails> protoAdapter = PodDetails.ADAPTER;
        protoAdapter.asRepeated().encodeWithTag(reverseProtoWriter, 5, pageConfigs.getPod_details_list());
        if (pageConfigs.getPod_details() != null) {
            protoAdapter.encodeWithTag(reverseProtoWriter, 4, pageConfigs.getPod_details());
        }
        if (pageConfigs.getLayout_id() != 0) {
            ProtoAdapter.UINT32.encodeWithTag(reverseProtoWriter, 3, Integer.valueOf(pageConfigs.getLayout_id()));
        }
        if (!Intrinsics.e(pageConfigs.getServiceability_type(), "")) {
            ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 2, pageConfigs.getServiceability_type());
        }
        if (Intrinsics.e(pageConfigs.getServiceability_status(), "")) {
            return;
        }
        ProtoAdapter.STRING.encodeWithTag(reverseProtoWriter, 1, pageConfigs.getServiceability_status());
    }
}
