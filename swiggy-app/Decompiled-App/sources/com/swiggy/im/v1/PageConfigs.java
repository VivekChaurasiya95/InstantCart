package com.swiggy.im.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b-\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bã\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u000e\u0012\b\b\u0002\u0010 \u001a\u00020\u000e\u0012\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010'R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010+R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010.R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010%\u001a\u0004\b5\u0010'R\u001a\u0010\u0011\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00102\u001a\u0004\b6\u00104R\u001a\u0010\u0012\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00102\u001a\u0004\b7\u00104R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u00108\u001a\u0004\b9\u0010:R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010;\u001a\u0004\b<\u0010=R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\bA\u0010'R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010B\u001a\u0004\bC\u0010DR\u001a\u0010\u001c\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010%\u001a\u0004\bE\u0010'R\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010\u001f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u00102\u001a\u0004\bI\u00104R\u001a\u0010 \u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u00102\u001a\u0004\bJ\u00104R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010K\u001a\u0004\bL\u0010M¨\u0006N"}, d2 = {"Lcom/swiggy/im/v1/PageConfigs;", "Lcom/squareup/wire/Message;", "", "", "serviceability_status", "serviceability_type", "", "layout_id", "Lcom/swiggy/im/v1/PodDetails;", "pod_details", "", "pod_details_list", "Lcom/swiggy/im/v1/DiscountInfo;", "discount_info", "", "show_im_launcher_dialog", "meta_info", "show_ai_search_results", "contextual_discovery_widget_shown_on_srp", "Lcom/swiggy/im/v1/CartConstraints;", "cart_constraints", "Lcom/swiggy/im/v1/FeatureFlags;", "feature_flags", "Lcom/swiggy/im/v1/PrintDetails;", "print_details", "encoded_loyalty_ctx", "Lcom/swiggy/im/v1/ThemeConfig;", "theme_config", "widget_pagination_state", "Lcom/swiggy/im/v1/UserPassDetails;", "user_pass_details", "eligible_for_tobacco_half_card", "ai_search_eligible", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/swiggy/im/v1/PodDetails;Ljava/util/List;Lcom/swiggy/im/v1/DiscountInfo;ZLjava/lang/String;ZZLcom/swiggy/im/v1/CartConstraints;Lcom/swiggy/im/v1/FeatureFlags;Lcom/swiggy/im/v1/PrintDetails;Ljava/lang/String;Lcom/swiggy/im/v1/ThemeConfig;Ljava/lang/String;Lcom/swiggy/im/v1/UserPassDetails;ZZLokio/ByteString;)V", "Ljava/lang/String;", "getServiceability_status", "()Ljava/lang/String;", "getServiceability_type", "I", "getLayout_id", "()I", "Lcom/swiggy/im/v1/PodDetails;", "getPod_details", "()Lcom/swiggy/im/v1/PodDetails;", "Lcom/swiggy/im/v1/DiscountInfo;", "getDiscount_info", "()Lcom/swiggy/im/v1/DiscountInfo;", "Z", "getShow_im_launcher_dialog", "()Z", "getMeta_info", "getShow_ai_search_results", "getContextual_discovery_widget_shown_on_srp", "Lcom/swiggy/im/v1/CartConstraints;", "getCart_constraints", "()Lcom/swiggy/im/v1/CartConstraints;", "Lcom/swiggy/im/v1/FeatureFlags;", "getFeature_flags", "()Lcom/swiggy/im/v1/FeatureFlags;", "Lcom/swiggy/im/v1/PrintDetails;", "getPrint_details", "()Lcom/swiggy/im/v1/PrintDetails;", "getEncoded_loyalty_ctx", "Lcom/swiggy/im/v1/ThemeConfig;", "getTheme_config", "()Lcom/swiggy/im/v1/ThemeConfig;", "getWidget_pagination_state", "Lcom/swiggy/im/v1/UserPassDetails;", "getUser_pass_details", "()Lcom/swiggy/im/v1/UserPassDetails;", "getEligible_for_tobacco_half_card", "getAi_search_eligible", "Ljava/util/List;", "getPod_details_list", "()Ljava/util/List;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PageConfigs extends Message {

    @NotNull
    public static final ProtoAdapter<PageConfigs> ADAPTER = new o3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PageConfigs.class), "type.googleapis.com/swiggy.im.v1.PageConfigs", Syntax.PROTO_3, null, "swiggy/im/v1/page_configs.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "aiSearchEligible", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    private final boolean ai_search_eligible;

    @WireField(adapter = "com.swiggy.im.v1.CartConstraints#ADAPTER", jsonName = "cartConstraints", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final CartConstraints cart_constraints;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "contextualDiscoveryWidgetShownOnSrp", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final boolean contextual_discovery_widget_shown_on_srp;

    @WireField(adapter = "com.swiggy.im.v1.DiscountInfo#ADAPTER", jsonName = "discountInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final DiscountInfo discount_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "eligibleForTobaccoHalfCard", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    private final boolean eligible_for_tobacco_half_card;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "encodedLoyaltyCtx", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    @NotNull
    private final String encoded_loyalty_ctx;

    @WireField(adapter = "com.swiggy.im.v1.FeatureFlags#ADAPTER", jsonName = "featureFlags", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final FeatureFlags feature_flags;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", jsonName = "layoutId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int layout_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "metaInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String meta_info;

    @WireField(adapter = "com.swiggy.im.v1.PodDetails#ADAPTER", jsonName = "podDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final PodDetails pod_details;

    @WireField(adapter = "com.swiggy.im.v1.PodDetails#ADAPTER", jsonName = "podDetailsList", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<PodDetails> pod_details_list;

    @WireField(adapter = "com.swiggy.im.v1.PrintDetails#ADAPTER", jsonName = "printDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final PrintDetails print_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "serviceabilityStatus", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String serviceability_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "serviceabilityType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String serviceability_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showAiSearchResults", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final boolean show_ai_search_results;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showImLauncherDialog", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final boolean show_im_launcher_dialog;

    @WireField(adapter = "com.swiggy.im.v1.ThemeConfig#ADAPTER", jsonName = "themeConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    private final ThemeConfig theme_config;

    @WireField(adapter = "com.swiggy.im.v1.UserPassDetails#ADAPTER", jsonName = "userPassDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    private final UserPassDetails user_pass_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetPaginationState", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    @NotNull
    private final String widget_pagination_state;

    public PageConfigs(String str, String str2, int i2, PodDetails podDetails, List list, DiscountInfo discountInfo, boolean z, String str3, boolean z2, boolean z3, CartConstraints cartConstraints, FeatureFlags featureFlags, PrintDetails printDetails, String str4, ThemeConfig themeConfig, String str5, UserPassDetails userPassDetails, boolean z4, boolean z5, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : podDetails, (i3 & 16) != 0 ? EmptyList.f87280a : list, (i3 & 32) != 0 ? null : discountInfo, (i3 & 64) != 0 ? false : z, (i3 & 128) != 0 ? "" : str3, (i3 & 256) != 0 ? false : z2, (i3 & 512) != 0 ? false : z3, (i3 & 1024) != 0 ? null : cartConstraints, (i3 & Barcode.FORMAT_PDF417) != 0 ? null : featureFlags, (i3 & 4096) != 0 ? null : printDetails, (i3 & 8192) != 0 ? "" : str4, (i3 & 16384) != 0 ? null : themeConfig, (i3 & MessageValidator.MAX_MESSAGE_LEN) == 0 ? str5 : "", (i3 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? null : userPassDetails, (i3 & 131072) != 0 ? false : z4, (i3 & 262144) != 0 ? false : z5, (i3 & 524288) != 0 ? ByteString.f88811d : byteString);
    }

    public static PageConfigs a(PageConfigs pageConfigs, PodDetails podDetails, List list, DiscountInfo discountInfo, CartConstraints cartConstraints, FeatureFlags featureFlags, PrintDetails printDetails, ThemeConfig themeConfig, UserPassDetails userPassDetails, ByteString byteString) {
        String str = pageConfigs.serviceability_status;
        String str2 = pageConfigs.serviceability_type;
        int i2 = pageConfigs.layout_id;
        boolean z = pageConfigs.show_im_launcher_dialog;
        String str3 = pageConfigs.meta_info;
        boolean z2 = pageConfigs.show_ai_search_results;
        boolean z3 = pageConfigs.contextual_discovery_widget_shown_on_srp;
        String str4 = pageConfigs.encoded_loyalty_ctx;
        String str5 = pageConfigs.widget_pagination_state;
        boolean z4 = pageConfigs.eligible_for_tobacco_half_card;
        boolean z5 = pageConfigs.ai_search_eligible;
        pageConfigs.getClass();
        return new PageConfigs(str, str2, i2, podDetails, list, discountInfo, z, str3, z2, z3, cartConstraints, featureFlags, printDetails, str4, themeConfig, str5, userPassDetails, z4, z5, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PageConfigs)) {
            return false;
        }
        PageConfigs pageConfigs = (PageConfigs) obj;
        return Intrinsics.e(unknownFields(), pageConfigs.unknownFields()) && Intrinsics.e(this.serviceability_status, pageConfigs.serviceability_status) && Intrinsics.e(this.serviceability_type, pageConfigs.serviceability_type) && this.layout_id == pageConfigs.layout_id && Intrinsics.e(this.pod_details, pageConfigs.pod_details) && Intrinsics.e(this.pod_details_list, pageConfigs.pod_details_list) && Intrinsics.e(this.discount_info, pageConfigs.discount_info) && this.show_im_launcher_dialog == pageConfigs.show_im_launcher_dialog && Intrinsics.e(this.meta_info, pageConfigs.meta_info) && this.show_ai_search_results == pageConfigs.show_ai_search_results && this.contextual_discovery_widget_shown_on_srp == pageConfigs.contextual_discovery_widget_shown_on_srp && Intrinsics.e(this.cart_constraints, pageConfigs.cart_constraints) && Intrinsics.e(this.feature_flags, pageConfigs.feature_flags) && Intrinsics.e(this.print_details, pageConfigs.print_details) && Intrinsics.e(this.encoded_loyalty_ctx, pageConfigs.encoded_loyalty_ctx) && Intrinsics.e(this.theme_config, pageConfigs.theme_config) && Intrinsics.e(this.widget_pagination_state, pageConfigs.widget_pagination_state) && Intrinsics.e(this.user_pass_details, pageConfigs.user_pass_details) && this.eligible_for_tobacco_half_card == pageConfigs.eligible_for_tobacco_half_card && this.ai_search_eligible == pageConfigs.ai_search_eligible;
    }

    public final boolean getAi_search_eligible() {
        return this.ai_search_eligible;
    }

    public final CartConstraints getCart_constraints() {
        return this.cart_constraints;
    }

    public final boolean getContextual_discovery_widget_shown_on_srp() {
        return this.contextual_discovery_widget_shown_on_srp;
    }

    public final DiscountInfo getDiscount_info() {
        return this.discount_info;
    }

    public final boolean getEligible_for_tobacco_half_card() {
        return this.eligible_for_tobacco_half_card;
    }

    @NotNull
    public final String getEncoded_loyalty_ctx() {
        return this.encoded_loyalty_ctx;
    }

    public final FeatureFlags getFeature_flags() {
        return this.feature_flags;
    }

    public final int getLayout_id() {
        return this.layout_id;
    }

    @NotNull
    public final String getMeta_info() {
        return this.meta_info;
    }

    public final PodDetails getPod_details() {
        return this.pod_details;
    }

    @NotNull
    public final List<PodDetails> getPod_details_list() {
        return this.pod_details_list;
    }

    public final PrintDetails getPrint_details() {
        return this.print_details;
    }

    @NotNull
    public final String getServiceability_status() {
        return this.serviceability_status;
    }

    @NotNull
    public final String getServiceability_type() {
        return this.serviceability_type;
    }

    public final boolean getShow_ai_search_results() {
        return this.show_ai_search_results;
    }

    public final boolean getShow_im_launcher_dialog() {
        return this.show_im_launcher_dialog;
    }

    public final ThemeConfig getTheme_config() {
        return this.theme_config;
    }

    public final UserPassDetails getUser_pass_details() {
        return this.user_pass_details;
    }

    @NotNull
    public final String getWidget_pagination_state() {
        return this.widget_pagination_state;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = androidx.camera.camera2.internal.l.b(this.layout_id, defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.serviceability_status), 37, this.serviceability_type), 37);
        PodDetails podDetails = this.pod_details;
        int iD = androidx.camera.camera2.internal.l.d((iB + (podDetails != null ? podDetails.hashCode() : 0)) * 37, 37, this.pod_details_list);
        DiscountInfo discountInfo = this.discount_info;
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.b(defpackage.w.c((iD + (discountInfo != null ? discountInfo.hashCode() : 0)) * 37, 37, this.show_im_launcher_dialog), 37, this.meta_info), 37, this.show_ai_search_results), 37, this.contextual_discovery_widget_shown_on_srp);
        CartConstraints cartConstraints = this.cart_constraints;
        int iHashCode = (iC + (cartConstraints != null ? cartConstraints.hashCode() : 0)) * 37;
        FeatureFlags featureFlags = this.feature_flags;
        int iHashCode2 = (iHashCode + (featureFlags != null ? featureFlags.hashCode() : 0)) * 37;
        PrintDetails printDetails = this.print_details;
        int iB2 = defpackage.w.b((iHashCode2 + (printDetails != null ? printDetails.hashCode() : 0)) * 37, 37, this.encoded_loyalty_ctx);
        ThemeConfig themeConfig = this.theme_config;
        int iB3 = defpackage.w.b((iB2 + (themeConfig != null ? themeConfig.hashCode() : 0)) * 37, 37, this.widget_pagination_state);
        UserPassDetails userPassDetails = this.user_pass_details;
        int iHashCode3 = Boolean.hashCode(this.ai_search_eligible) + defpackage.w.c((iB3 + (userPassDetails != null ? userPassDetails.hashCode() : 0)) * 37, 37, this.eligible_for_tobacco_half_card);
        this.hashCode = iHashCode3;
        return iHashCode3;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("serviceability_status=", Internal.sanitize(this.serviceability_status), arrayList);
        com.google.android.gms.internal.ads.a.v("serviceability_type=", Internal.sanitize(this.serviceability_type), arrayList);
        com.appsflyer.internal.k.q(this.layout_id, "layout_id=", arrayList);
        PodDetails podDetails = this.pod_details;
        if (podDetails != null) {
            arrayList.add("pod_details=" + podDetails);
        }
        if (!this.pod_details_list.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("pod_details_list=", arrayList, this.pod_details_list);
        }
        DiscountInfo discountInfo = this.discount_info;
        if (discountInfo != null) {
            arrayList.add("discount_info=" + discountInfo);
        }
        com.appsflyer.internal.k.y("show_im_launcher_dialog=", arrayList, this.show_im_launcher_dialog);
        com.google.android.gms.internal.ads.a.v("meta_info=", Internal.sanitize(this.meta_info), arrayList);
        com.appsflyer.internal.k.y("show_ai_search_results=", arrayList, this.show_ai_search_results);
        com.appsflyer.internal.k.y("contextual_discovery_widget_shown_on_srp=", arrayList, this.contextual_discovery_widget_shown_on_srp);
        CartConstraints cartConstraints = this.cart_constraints;
        if (cartConstraints != null) {
            arrayList.add("cart_constraints=" + cartConstraints);
        }
        FeatureFlags featureFlags = this.feature_flags;
        if (featureFlags != null) {
            arrayList.add("feature_flags=" + featureFlags);
        }
        PrintDetails printDetails = this.print_details;
        if (printDetails != null) {
            arrayList.add("print_details=" + printDetails);
        }
        com.google.android.gms.internal.ads.a.v("encoded_loyalty_ctx=", Internal.sanitize(this.encoded_loyalty_ctx), arrayList);
        ThemeConfig themeConfig = this.theme_config;
        if (themeConfig != null) {
            arrayList.add("theme_config=" + themeConfig);
        }
        com.google.android.gms.internal.ads.a.v("widget_pagination_state=", Internal.sanitize(this.widget_pagination_state), arrayList);
        UserPassDetails userPassDetails = this.user_pass_details;
        if (userPassDetails != null) {
            arrayList.add("user_pass_details=" + userPassDetails);
        }
        com.appsflyer.internal.k.y("eligible_for_tobacco_half_card=", arrayList, this.eligible_for_tobacco_half_card);
        com.appsflyer.internal.k.y("ai_search_eligible=", arrayList, this.ai_search_eligible);
        return CollectionsKt.b0(arrayList, ", ", "PageConfigs{", "}", null, 56);
    }

    public PageConfigs() {
        this(null, null, 0, null, null, null, false, null, false, false, null, null, null, null, null, null, null, false, false, null, 1048575, null);
    }

    public PageConfigs(@NotNull String str, @NotNull String str2, int i2, PodDetails podDetails, @NotNull List<PodDetails> list, DiscountInfo discountInfo, boolean z, @NotNull String str3, boolean z2, boolean z3, CartConstraints cartConstraints, FeatureFlags featureFlags, PrintDetails printDetails, @NotNull String str4, ThemeConfig themeConfig, @NotNull String str5, UserPassDetails userPassDetails, boolean z4, boolean z5, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.serviceability_status = str;
        this.serviceability_type = str2;
        this.layout_id = i2;
        this.pod_details = podDetails;
        this.discount_info = discountInfo;
        this.show_im_launcher_dialog = z;
        this.meta_info = str3;
        this.show_ai_search_results = z2;
        this.contextual_discovery_widget_shown_on_srp = z3;
        this.cart_constraints = cartConstraints;
        this.feature_flags = featureFlags;
        this.print_details = printDetails;
        this.encoded_loyalty_ctx = str4;
        this.theme_config = themeConfig;
        this.widget_pagination_state = str5;
        this.user_pass_details = userPassDetails;
        this.eligible_for_tobacco_half_card = z4;
        this.ai_search_eligible = z5;
        this.pod_details_list = Internal.immutableCopyOf("pod_details_list", list);
    }
}
