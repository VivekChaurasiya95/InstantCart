package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.BorderStyle;
import com.swiggy.gandalf.widgets.v2.Footer;
import com.swiggy.gandalf.widgets.v2.GradientStyle;
import com.swiggy.gandalf.widgets.v2.Header;
import com.swiggy.gandalf.widgets.v2.Padding;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b%\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001<B\u0089\u0001\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00100\u001a\u0004\b1\u00102R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00103\u001a\u0004\b4\u00105R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00106\u001a\u0004\b7\u00108R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b:\u0010;¨\u0006="}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/presentation/dinersone/v1/DayWiseOfferInfo;", "day_wise_offer_info", "", "auto_scroll_identifier", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "gradient_style", "Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "header_style", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "border_style", "Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType;", "type", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "scroll_anchor", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "footer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/GradientStyle;Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/BorderStyle;Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType;Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;Lcom/swiggy/gandalf/widgets/v2/Footer;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Ljava/lang/String;", "getAuto_scroll_identifier", "()Ljava/lang/String;", "getAuto_scroll_identifier$annotations", "()V", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "getGradient_style", "()Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "getHeader_style", "()Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "getBorder_style", "()Lcom/swiggy/gandalf/widgets/v2/BorderStyle;", "Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType;", "getType", "()Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "getScroll_anchor", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "getFooter", "()Lcom/swiggy/gandalf/widgets/v2/Footer;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getDay_wise_offer_info", "()Ljava/util/List;", "DealAndOfferInfoType", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DealAndOfferInfo extends Message {

    @NotNull
    public static final ProtoAdapter<DealAndOfferInfo> ADAPTER = new t(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DealAndOfferInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DealAndOfferInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/offers_section.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "autoScrollIdentifier", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String auto_scroll_identifier;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BorderStyle#ADAPTER", jsonName = "borderStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final BorderStyle border_style;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DayWiseOfferInfo#ADAPTER", jsonName = "dayWiseOfferInfo", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<DayWiseOfferInfo> day_wise_offer_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Footer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Footer footer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientStyle#ADAPTER", jsonName = "gradientStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final GradientStyle gradient_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header$HeaderStyle#ADAPTER", jsonName = "headerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Header.HeaderStyle header_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Padding padding;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchor#ADAPTER", jsonName = "scrollAnchor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final ScrollAnchor scroll_anchor;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DealAndOfferInfo$DealAndOfferInfoType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final DealAndOfferInfoType type;

    public DealAndOfferInfo(List list, String str, GradientStyle gradientStyle, Header.HeaderStyle headerStyle, Padding padding, BorderStyle borderStyle, DealAndOfferInfoType dealAndOfferInfoType, ScrollAnchor scrollAnchor, Footer footer, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : gradientStyle, (i2 & 8) != 0 ? null : headerStyle, (i2 & 16) != 0 ? null : padding, (i2 & 32) != 0 ? null : borderStyle, (i2 & 64) != 0 ? DealAndOfferInfoType.DEAL_AND_OFFER_INFO_TYPE_INVALID.INSTANCE : dealAndOfferInfoType, (i2 & 128) != 0 ? null : scrollAnchor, (i2 & 256) != 0 ? null : footer, (i2 & 512) != 0 ? null : analytics, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static DealAndOfferInfo a(DealAndOfferInfo dealAndOfferInfo, List list, GradientStyle gradientStyle, Header.HeaderStyle headerStyle, Padding padding, BorderStyle borderStyle, ScrollAnchor scrollAnchor, Footer footer, Analytics analytics, ByteString byteString) {
        String str = dealAndOfferInfo.auto_scroll_identifier;
        DealAndOfferInfoType dealAndOfferInfoType = dealAndOfferInfo.type;
        dealAndOfferInfo.getClass();
        return new DealAndOfferInfo(list, str, gradientStyle, headerStyle, padding, borderStyle, dealAndOfferInfoType, scrollAnchor, footer, analytics, byteString);
    }

    @kotlin.d
    public static /* synthetic */ void getAuto_scroll_identifier$annotations() {
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DealAndOfferInfo)) {
            return false;
        }
        DealAndOfferInfo dealAndOfferInfo = (DealAndOfferInfo) obj;
        return Intrinsics.e(unknownFields(), dealAndOfferInfo.unknownFields()) && Intrinsics.e(this.day_wise_offer_info, dealAndOfferInfo.day_wise_offer_info) && Intrinsics.e(this.auto_scroll_identifier, dealAndOfferInfo.auto_scroll_identifier) && Intrinsics.e(this.gradient_style, dealAndOfferInfo.gradient_style) && Intrinsics.e(this.header_style, dealAndOfferInfo.header_style) && Intrinsics.e(this.padding, dealAndOfferInfo.padding) && Intrinsics.e(this.border_style, dealAndOfferInfo.border_style) && Intrinsics.e(this.type, dealAndOfferInfo.type) && Intrinsics.e(this.scroll_anchor, dealAndOfferInfo.scroll_anchor) && Intrinsics.e(this.footer, dealAndOfferInfo.footer) && Intrinsics.e(this.analytics, dealAndOfferInfo.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getAuto_scroll_identifier() {
        return this.auto_scroll_identifier;
    }

    public final BorderStyle getBorder_style() {
        return this.border_style;
    }

    @NotNull
    public final List<DayWiseOfferInfo> getDay_wise_offer_info() {
        return this.day_wise_offer_info;
    }

    public final Footer getFooter() {
        return this.footer;
    }

    public final GradientStyle getGradient_style() {
        return this.gradient_style;
    }

    public final Header.HeaderStyle getHeader_style() {
        return this.header_style;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    public final ScrollAnchor getScroll_anchor() {
        return this.scroll_anchor;
    }

    @NotNull
    public final DealAndOfferInfoType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.day_wise_offer_info), 37, this.auto_scroll_identifier);
        GradientStyle gradientStyle = this.gradient_style;
        int iHashCode = (iB + (gradientStyle != null ? gradientStyle.hashCode() : 0)) * 37;
        Header.HeaderStyle headerStyle = this.header_style;
        int iHashCode2 = (iHashCode + (headerStyle != null ? headerStyle.hashCode() : 0)) * 37;
        Padding padding = this.padding;
        int iHashCode3 = (iHashCode2 + (padding != null ? padding.hashCode() : 0)) * 37;
        BorderStyle borderStyle = this.border_style;
        int iHashCode4 = (this.type.hashCode() + ((iHashCode3 + (borderStyle != null ? borderStyle.hashCode() : 0)) * 37)) * 37;
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        int iHashCode5 = (iHashCode4 + (scrollAnchor != null ? scrollAnchor.hashCode() : 0)) * 37;
        Footer footer = this.footer;
        int iHashCode6 = (iHashCode5 + (footer != null ? footer.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode7 = iHashCode6 + (analytics != null ? analytics.hashCode() : 0);
        this.hashCode = iHashCode7;
        return iHashCode7;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        if (!this.day_wise_offer_info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("day_wise_offer_info=", arrayList, this.day_wise_offer_info);
        }
        com.google.android.gms.internal.ads.a.v("auto_scroll_identifier=", Internal.sanitize(this.auto_scroll_identifier), arrayList);
        GradientStyle gradientStyle = this.gradient_style;
        if (gradientStyle != null) {
            arrayList.add("gradient_style=" + gradientStyle);
        }
        Header.HeaderStyle headerStyle = this.header_style;
        if (headerStyle != null) {
            arrayList.add("header_style=" + headerStyle);
        }
        Padding padding = this.padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
        }
        BorderStyle borderStyle = this.border_style;
        if (borderStyle != null) {
            arrayList.add("border_style=" + borderStyle);
        }
        arrayList.add("type=" + this.type);
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        if (scrollAnchor != null) {
            arrayList.add("scroll_anchor=" + scrollAnchor);
        }
        Footer footer = this.footer;
        if (footer != null) {
            arrayList.add("footer=" + footer);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "DealAndOfferInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DEAL_AND_OFFER_INFO_TYPE_INVALID", "DEAL_AND_OFFER_INFO_TYPE_PILL_TAB", "DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2", "Unrecognized", "Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType$DEAL_AND_OFFER_INFO_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType$DEAL_AND_OFFER_INFO_TYPE_PILL_TAB;", "Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType$DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2;", "Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class DealAndOfferInfoType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<DealAndOfferInfoType> ADAPTER = new u(kotlin.jvm.internal.q.a(DealAndOfferInfoType.class), Syntax.PROTO_3, DEAL_AND_OFFER_INFO_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27047a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType$DEAL_AND_OFFER_INFO_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DEAL_AND_OFFER_INFO_TYPE_INVALID extends DealAndOfferInfoType {

            @NotNull
            public static final DEAL_AND_OFFER_INFO_TYPE_INVALID INSTANCE = new DEAL_AND_OFFER_INFO_TYPE_INVALID();

            private DEAL_AND_OFFER_INFO_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DEAL_AND_OFFER_INFO_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1902309650;
            }

            public final String toString() {
                return "DEAL_AND_OFFER_INFO_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType$DEAL_AND_OFFER_INFO_TYPE_PILL_TAB;", "Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DEAL_AND_OFFER_INFO_TYPE_PILL_TAB extends DealAndOfferInfoType {

            @NotNull
            public static final DEAL_AND_OFFER_INFO_TYPE_PILL_TAB INSTANCE = new DEAL_AND_OFFER_INFO_TYPE_PILL_TAB();

            private DEAL_AND_OFFER_INFO_TYPE_PILL_TAB() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DEAL_AND_OFFER_INFO_TYPE_PILL_TAB);
            }

            public final int hashCode() {
                return 2033687444;
            }

            public final String toString() {
                return "DEAL_AND_OFFER_INFO_TYPE_PILL_TAB";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType$DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2;", "Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2 extends DealAndOfferInfoType {

            @NotNull
            public static final DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2 INSTANCE = new DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2();

            private DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2);
            }

            public final int hashCode() {
                return 774060839;
            }

            public final String toString() {
                return "DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/DealAndOfferInfo$DealAndOfferInfoType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends DealAndOfferInfoType {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.presentation.dinersone.v1.DealAndOfferInfo.DealAndOfferInfoType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26865a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private DealAndOfferInfoType(int i2) {
            this.f27047a = i2;
        }

        @NotNull
        public static final DealAndOfferInfoType fromValue(int i2) {
            if (i2 == 0) {
                return DEAL_AND_OFFER_INFO_TYPE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : DEAL_AND_OFFER_INFO_TYPE_PILL_TAB_V2.INSTANCE;
            }
            return DEAL_AND_OFFER_INFO_TYPE_PILL_TAB.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26865a() {
            return this.f27047a;
        }

        public /* synthetic */ DealAndOfferInfoType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public DealAndOfferInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public DealAndOfferInfo(@NotNull List<DayWiseOfferInfo> list, @NotNull String str, GradientStyle gradientStyle, Header.HeaderStyle headerStyle, Padding padding, BorderStyle borderStyle, @NotNull DealAndOfferInfoType dealAndOfferInfoType, ScrollAnchor scrollAnchor, Footer footer, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.auto_scroll_identifier = str;
        this.gradient_style = gradientStyle;
        this.header_style = headerStyle;
        this.padding = padding;
        this.border_style = borderStyle;
        this.type = dealAndOfferInfoType;
        this.scroll_anchor = scrollAnchor;
        this.footer = footer;
        this.analytics = analytics;
        this.day_wise_offer_info = Internal.immutableCopyOf("day_wise_offer_info", list);
    }
}
