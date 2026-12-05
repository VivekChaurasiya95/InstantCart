package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0016\u0017B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails;", "additional_info_details", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoType;", "type", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails;Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoType;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails;", "getAdditional_info_details", "()Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoType;", "getType", "()Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoType;", "AdditionalInfoDetails", "AdditionalInfoType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AdditionalInfo extends Message {

    @NotNull
    public static final ProtoAdapter<AdditionalInfo> ADAPTER = new l(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AdditionalInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.AdditionalInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/additional_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AdditionalInfo$AdditionalInfoDetails#ADAPTER", jsonName = "additionalInfoDetails", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final AdditionalInfoDetails additional_info_details;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AdditionalInfo$AdditionalInfoType#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final AdditionalInfoType type;

    public /* synthetic */ AdditionalInfo(Cta cta, AdditionalInfoDetails additionalInfoDetails, AdditionalInfoType additionalInfoType, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cta, (i2 & 2) != 0 ? null : additionalInfoDetails, (i2 & 4) != 0 ? AdditionalInfoType.ADDITIONAL_INFO_TYPE_INVALID.INSTANCE : additionalInfoType, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static AdditionalInfo a(AdditionalInfo additionalInfo, Cta cta, AdditionalInfoDetails additionalInfoDetails, ByteString byteString) {
        AdditionalInfoType additionalInfoType = additionalInfo.type;
        additionalInfo.getClass();
        return new AdditionalInfo(cta, additionalInfoDetails, additionalInfoType, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AdditionalInfo)) {
            return false;
        }
        AdditionalInfo additionalInfo = (AdditionalInfo) obj;
        return Intrinsics.e(unknownFields(), additionalInfo.unknownFields()) && Intrinsics.e(this.cta, additionalInfo.cta) && Intrinsics.e(this.additional_info_details, additionalInfo.additional_info_details) && Intrinsics.e(this.type, additionalInfo.type);
    }

    public final AdditionalInfoDetails getAdditional_info_details() {
        return this.additional_info_details;
    }

    public final Cta getCta() {
        return this.cta;
    }

    @NotNull
    public final AdditionalInfoType getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Cta cta = this.cta;
        int iHashCode2 = (iHashCode + (cta != null ? cta.hashCode() : 0)) * 37;
        AdditionalInfoDetails additionalInfoDetails = this.additional_info_details;
        int iHashCode3 = this.type.hashCode() + ((iHashCode2 + (additionalInfoDetails != null ? additionalInfoDetails.hashCode() : 0)) * 37);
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
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        AdditionalInfoDetails additionalInfoDetails = this.additional_info_details;
        if (additionalInfoDetails != null) {
            arrayList.add("additional_info_details=" + additionalInfoDetails);
        }
        arrayList.add("type=" + this.type);
        return CollectionsKt.b0(arrayList, ", ", "AdditionalInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001#B[\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "subtitle", "", "Lcom/swiggy/gandalf/widgets/v2/ExtendedContentBlock;", "content_block_list", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType;", "display_type", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", CollectionLinkProcessor.THEME, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtitle", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType;", "getDisplay_type", "()Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getTheme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/util/List;", "getContent_block_list", "()Ljava/util/List;", "DisplayType", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class AdditionalInfoDetails extends Message {

        @NotNull
        public static final ProtoAdapter<AdditionalInfoDetails> ADAPTER = new i(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AdditionalInfoDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.AdditionalInfo.AdditionalInfoDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/additional_info.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final Analytics analytics;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ExtendedContentBlock#ADAPTER", jsonName = "contentBlockList", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
        @NotNull
        private final List<ExtendedContentBlock> content_block_list;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AdditionalInfo$AdditionalInfoDetails$DisplayType#ADAPTER", jsonName = "displayType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final DisplayType display_type;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final TextInfo subtitle;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Layout.Theme theme;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final TextInfo title;

        public AdditionalInfoDetails(TextInfo textInfo, TextInfo textInfo2, List list, DisplayType displayType, Layout.Theme theme, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textInfo2, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? DisplayType.DISPLAY_TYPE_INVALID.INSTANCE : displayType, (i2 & 16) != 0 ? null : theme, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static AdditionalInfoDetails a(AdditionalInfoDetails additionalInfoDetails, TextInfo textInfo, TextInfo textInfo2, List list, Layout.Theme theme, Analytics analytics, ByteString byteString) {
            DisplayType displayType = additionalInfoDetails.display_type;
            additionalInfoDetails.getClass();
            return new AdditionalInfoDetails(textInfo, textInfo2, list, displayType, theme, analytics, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof AdditionalInfoDetails)) {
                return false;
            }
            AdditionalInfoDetails additionalInfoDetails = (AdditionalInfoDetails) obj;
            return Intrinsics.e(unknownFields(), additionalInfoDetails.unknownFields()) && Intrinsics.e(this.title, additionalInfoDetails.title) && Intrinsics.e(this.subtitle, additionalInfoDetails.subtitle) && Intrinsics.e(this.content_block_list, additionalInfoDetails.content_block_list) && Intrinsics.e(this.display_type, additionalInfoDetails.display_type) && Intrinsics.e(this.theme, additionalInfoDetails.theme) && Intrinsics.e(this.analytics, additionalInfoDetails.analytics);
        }

        public final Analytics getAnalytics() {
            return this.analytics;
        }

        @NotNull
        public final List<ExtendedContentBlock> getContent_block_list() {
            return this.content_block_list;
        }

        @NotNull
        public final DisplayType getDisplay_type() {
            return this.display_type;
        }

        public final TextInfo getSubtitle() {
            return this.subtitle;
        }

        public final Layout.Theme getTheme() {
            return this.theme;
        }

        public final TextInfo getTitle() {
            return this.title;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            TextInfo textInfo = this.title;
            int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
            TextInfo textInfo2 = this.subtitle;
            int iHashCode3 = (this.display_type.hashCode() + androidx.camera.camera2.internal.l.d((iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37, 37, this.content_block_list)) * 37;
            Layout.Theme theme = this.theme;
            int iHashCode4 = (iHashCode3 + (theme != null ? theme.hashCode() : 0)) * 37;
            Analytics analytics = this.analytics;
            int iHashCode5 = iHashCode4 + (analytics != null ? analytics.hashCode() : 0);
            this.hashCode = iHashCode5;
            return iHashCode5;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            TextInfo textInfo = this.title;
            if (textInfo != null) {
                h.z("title=", textInfo, arrayList);
            }
            TextInfo textInfo2 = this.subtitle;
            if (textInfo2 != null) {
                h.z("subtitle=", textInfo2, arrayList);
            }
            if (!this.content_block_list.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("content_block_list=", arrayList, this.content_block_list);
            }
            arrayList.add("display_type=" + this.display_type);
            Layout.Theme theme = this.theme;
            if (theme != null) {
                arrayList.add("theme=" + theme);
            }
            Analytics analytics = this.analytics;
            if (analytics != null) {
                com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "AdditionalInfoDetails{", "}", null, 56);
        }

        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DISPLAY_TYPE_INVALID", "DISPLAY_TYPE_FULL_WIDTH_CONTENT", "DISPLAY_TYPE_MX2", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType$DISPLAY_TYPE_FULL_WIDTH_CONTENT;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType$DISPLAY_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType$DISPLAY_TYPE_MX2;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static abstract class DisplayType implements WireEnum {

            @NotNull
            public static final ProtoAdapter<DisplayType> ADAPTER = new j(kotlin.jvm.internal.q.a(DisplayType.class), Syntax.PROTO_3, DISPLAY_TYPE_INVALID.INSTANCE);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f26677a;

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType$DISPLAY_TYPE_FULL_WIDTH_CONTENT;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class DISPLAY_TYPE_FULL_WIDTH_CONTENT extends DisplayType {

                @NotNull
                public static final DISPLAY_TYPE_FULL_WIDTH_CONTENT INSTANCE = new DISPLAY_TYPE_FULL_WIDTH_CONTENT();

                private DISPLAY_TYPE_FULL_WIDTH_CONTENT() {
                    super(1, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof DISPLAY_TYPE_FULL_WIDTH_CONTENT);
                }

                public final int hashCode() {
                    return 1864127279;
                }

                public final String toString() {
                    return "DISPLAY_TYPE_FULL_WIDTH_CONTENT";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType$DISPLAY_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class DISPLAY_TYPE_INVALID extends DisplayType {

                @NotNull
                public static final DISPLAY_TYPE_INVALID INSTANCE = new DISPLAY_TYPE_INVALID();

                private DISPLAY_TYPE_INVALID() {
                    super(0, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof DISPLAY_TYPE_INVALID);
                }

                public final int hashCode() {
                    return 1375675672;
                }

                public final String toString() {
                    return "DISPLAY_TYPE_INVALID";
                }
            }

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType$DISPLAY_TYPE_MX2;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class DISPLAY_TYPE_MX2 extends DisplayType {

                @NotNull
                public static final DISPLAY_TYPE_MX2 INSTANCE = new DISPLAY_TYPE_MX2();

                private DISPLAY_TYPE_MX2() {
                    super(2, null);
                }

                public final boolean equals(Object obj) {
                    return this == obj || (obj instanceof DISPLAY_TYPE_MX2);
                }

                public final int hashCode() {
                    return 1293196200;
                }

                public final String toString() {
                    return "DISPLAY_TYPE_MX2";
                }
            }

            @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoDetails$DisplayType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            public static final /* data */ class Unrecognized extends DisplayType {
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

                @Override // com.swiggy.gandalf.widgets.v2.AdditionalInfo.AdditionalInfoDetails.DisplayType, com.squareup.wire.WireEnum
                /* JADX INFO: renamed from: getValue, reason: from getter */
                public final int getF26769a() {
                    return this.b;
                }

                public final int hashCode() {
                    return Integer.hashCode(this.b);
                }

                public final String toString() {
                    return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
                }
            }

            private DisplayType(int i2) {
                this.f26677a = i2;
            }

            @NotNull
            public static final DisplayType fromValue(int i2) {
                if (i2 == 0) {
                    return DISPLAY_TYPE_INVALID.INSTANCE;
                }
                if (i2 != 1) {
                    return i2 != 2 ? new Unrecognized(i2) : DISPLAY_TYPE_MX2.INSTANCE;
                }
                return DISPLAY_TYPE_FULL_WIDTH_CONTENT.INSTANCE;
            }

            @Override // com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public int getF26769a() {
                return this.f26677a;
            }

            public /* synthetic */ DisplayType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i2);
            }
        }

        public AdditionalInfoDetails() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public AdditionalInfoDetails(TextInfo textInfo, TextInfo textInfo2, @NotNull List<ExtendedContentBlock> list, @NotNull DisplayType displayType, Layout.Theme theme, Analytics analytics, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = textInfo;
            this.subtitle = textInfo2;
            this.display_type = displayType;
            this.theme = theme;
            this.analytics = analytics;
            this.content_block_list = Internal.immutableCopyOf("content_block_list", list);
        }
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ADDITIONAL_INFO_TYPE_INVALID", "ADDITIONAL_INFO_TYPE_BOTTOM_SHEET", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoType$ADDITIONAL_INFO_TYPE_BOTTOM_SHEET;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoType$ADDITIONAL_INFO_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class AdditionalInfoType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<AdditionalInfoType> ADAPTER = new k(kotlin.jvm.internal.q.a(AdditionalInfoType.class), Syntax.PROTO_3, ADDITIONAL_INFO_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26678a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoType$ADDITIONAL_INFO_TYPE_BOTTOM_SHEET;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ADDITIONAL_INFO_TYPE_BOTTOM_SHEET extends AdditionalInfoType {

            @NotNull
            public static final ADDITIONAL_INFO_TYPE_BOTTOM_SHEET INSTANCE = new ADDITIONAL_INFO_TYPE_BOTTOM_SHEET();

            private ADDITIONAL_INFO_TYPE_BOTTOM_SHEET() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ADDITIONAL_INFO_TYPE_BOTTOM_SHEET);
            }

            public final int hashCode() {
                return 1668464334;
            }

            public final String toString() {
                return "ADDITIONAL_INFO_TYPE_BOTTOM_SHEET";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoType$ADDITIONAL_INFO_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class ADDITIONAL_INFO_TYPE_INVALID extends AdditionalInfoType {

            @NotNull
            public static final ADDITIONAL_INFO_TYPE_INVALID INSTANCE = new ADDITIONAL_INFO_TYPE_INVALID();

            private ADDITIONAL_INFO_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof ADDITIONAL_INFO_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1282338644;
            }

            public final String toString() {
                return "ADDITIONAL_INFO_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo$AdditionalInfoType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends AdditionalInfoType {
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

            @Override // com.swiggy.gandalf.widgets.v2.AdditionalInfo.AdditionalInfoType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26769a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private AdditionalInfoType(int i2) {
            this.f26678a = i2;
        }

        @NotNull
        public static final AdditionalInfoType fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : ADDITIONAL_INFO_TYPE_BOTTOM_SHEET.INSTANCE;
            }
            return ADDITIONAL_INFO_TYPE_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26769a() {
            return this.f26678a;
        }

        public /* synthetic */ AdditionalInfoType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public AdditionalInfo() {
        this(null, null, null, null, 15, null);
    }

    public AdditionalInfo(Cta cta, AdditionalInfoDetails additionalInfoDetails, @NotNull AdditionalInfoType additionalInfoType, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.cta = cta;
        this.additional_info_details = additionalInfoDetails;
        this.type = additionalInfoType;
    }
}
