package com.swiggy.presentation.dinersone.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Dimension;
import com.swiggy.gandalf.widgets.v2.Margin;
import com.swiggy.gandalf.widgets.v2.TextInfo;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001,Bo\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001f\u001a\u0004\b \u0010!R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b%\u0010\u0018R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DynamicBanner;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "Lcom/swiggy/presentation/dinersone/v1/ContentBlock;", "content_block", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "logo", "", "background_asset_id", "footer", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/presentation/dinersone/v1/DynamicBanner$LogoStyle;", "logo_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/presentation/dinersone/v1/ContentBlock;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/presentation/dinersone/v1/LogoCtx;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/presentation/dinersone/v1/DynamicBanner$LogoStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/presentation/dinersone/v1/ContentBlock;", "getContent_block", "()Lcom/swiggy/presentation/dinersone/v1/ContentBlock;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "getLogo", "()Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "Ljava/lang/String;", "getBackground_asset_id", "()Ljava/lang/String;", "getFooter", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/presentation/dinersone/v1/DynamicBanner$LogoStyle;", "getLogo_style", "()Lcom/swiggy/presentation/dinersone/v1/DynamicBanner$LogoStyle;", "LogoStyle", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DynamicBanner extends Message {

    @NotNull
    public static final ProtoAdapter<DynamicBanner> ADAPTER = new q0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(DynamicBanner.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DynamicBanner", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta action;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundAssetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String background_asset_id;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.ContentBlock#ADAPTER", jsonName = "contentBlock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ContentBlock content_block;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final TextInfo footer;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.LogoCtx#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final LogoCtx logo;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DynamicBanner$LogoStyle#ADAPTER", jsonName = "logoStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final LogoStyle logo_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo title;

    public /* synthetic */ DynamicBanner(TextInfo textInfo, ContentBlock contentBlock, Cta cta, LogoCtx logoCtx, String str, TextInfo textInfo2, Analytics analytics, LogoStyle logoStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : contentBlock, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? null : logoCtx, (i2 & 16) != 0 ? "" : str, (i2 & 32) != 0 ? null : textInfo2, (i2 & 64) != 0 ? null : analytics, (i2 & 128) != 0 ? null : logoStyle, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static DynamicBanner a(DynamicBanner dynamicBanner, TextInfo textInfo, ContentBlock contentBlock, Cta cta, LogoCtx logoCtx, TextInfo textInfo2, Analytics analytics, LogoStyle logoStyle, ByteString byteString) {
        String str = dynamicBanner.background_asset_id;
        dynamicBanner.getClass();
        return new DynamicBanner(textInfo, contentBlock, cta, logoCtx, str, textInfo2, analytics, logoStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DynamicBanner)) {
            return false;
        }
        DynamicBanner dynamicBanner = (DynamicBanner) obj;
        return Intrinsics.e(unknownFields(), dynamicBanner.unknownFields()) && Intrinsics.e(this.title, dynamicBanner.title) && Intrinsics.e(this.content_block, dynamicBanner.content_block) && Intrinsics.e(this.action, dynamicBanner.action) && Intrinsics.e(this.logo, dynamicBanner.logo) && Intrinsics.e(this.background_asset_id, dynamicBanner.background_asset_id) && Intrinsics.e(this.footer, dynamicBanner.footer) && Intrinsics.e(this.analytics, dynamicBanner.analytics) && Intrinsics.e(this.logo_style, dynamicBanner.logo_style);
    }

    public final Cta getAction() {
        return this.action;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getBackground_asset_id() {
        return this.background_asset_id;
    }

    public final ContentBlock getContent_block() {
        return this.content_block;
    }

    public final TextInfo getFooter() {
        return this.footer;
    }

    public final LogoCtx getLogo() {
        return this.logo;
    }

    public final LogoStyle getLogo_style() {
        return this.logo_style;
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
        ContentBlock contentBlock = this.content_block;
        int iHashCode3 = (iHashCode2 + (contentBlock != null ? contentBlock.hashCode() : 0)) * 37;
        Cta cta = this.action;
        int iHashCode4 = (iHashCode3 + (cta != null ? cta.hashCode() : 0)) * 37;
        LogoCtx logoCtx = this.logo;
        int iB = defpackage.w.b((iHashCode4 + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37, 37, this.background_asset_id);
        TextInfo textInfo2 = this.footer;
        int iHashCode5 = (iB + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode6 = (iHashCode5 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        LogoStyle logoStyle = this.logo_style;
        int iHashCode7 = iHashCode6 + (logoStyle != null ? logoStyle.hashCode() : 0);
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
        TextInfo textInfo = this.title;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("title=", textInfo, arrayList);
        }
        ContentBlock contentBlock = this.content_block;
        if (contentBlock != null) {
            arrayList.add("content_block=" + contentBlock);
        }
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        LogoCtx logoCtx = this.logo;
        if (logoCtx != null) {
            arrayList.add("logo=" + logoCtx);
        }
        com.google.android.gms.internal.ads.a.v("background_asset_id=", Internal.sanitize(this.background_asset_id), arrayList);
        TextInfo textInfo2 = this.footer;
        if (textInfo2 != null) {
            com.swiggy.gandalf.widgets.v2.h.z("footer=", textInfo2, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        LogoStyle logoStyle = this.logo_style;
        if (logoStyle != null) {
            arrayList.add("logo_style=" + logoStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "DynamicBanner{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B5\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/DynamicBanner$LogoStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", ComposeSessionReplayConstants.CSS.HEIGHT, ComposeSessionReplayConstants.CSS.WIDTH, "Lcom/swiggy/gandalf/widgets/v2/Margin;", "margin", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Dimension;Lcom/swiggy/gandalf/widgets/v2/Margin;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getHeight", "()Lcom/swiggy/gandalf/widgets/v2/Dimension;", "getWidth", "Lcom/swiggy/gandalf/widgets/v2/Margin;", "getMargin", "()Lcom/swiggy/gandalf/widgets/v2/Margin;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class LogoStyle extends Message {

        @NotNull
        public static final ProtoAdapter<LogoStyle> ADAPTER = new r0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LogoStyle.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.DynamicBanner.LogoStyle", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Dimension height;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Margin#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final Margin margin;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Dimension#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Dimension width;

        public /* synthetic */ LogoStyle(Dimension dimension, Dimension dimension2, Margin margin, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : dimension, (i2 & 2) != 0 ? null : dimension2, (i2 & 4) != 0 ? null : margin, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof LogoStyle)) {
                return false;
            }
            LogoStyle logoStyle = (LogoStyle) obj;
            return Intrinsics.e(unknownFields(), logoStyle.unknownFields()) && Intrinsics.e(this.height, logoStyle.height) && Intrinsics.e(this.width, logoStyle.width) && Intrinsics.e(this.margin, logoStyle.margin);
        }

        public final Dimension getHeight() {
            return this.height;
        }

        public final Margin getMargin() {
            return this.margin;
        }

        public final Dimension getWidth() {
            return this.width;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Dimension dimension = this.height;
            int iHashCode2 = (iHashCode + (dimension != null ? dimension.hashCode() : 0)) * 37;
            Dimension dimension2 = this.width;
            int iHashCode3 = (iHashCode2 + (dimension2 != null ? dimension2.hashCode() : 0)) * 37;
            Margin margin = this.margin;
            int iHashCode4 = iHashCode3 + (margin != null ? margin.hashCode() : 0);
            this.hashCode = iHashCode4;
            return iHashCode4;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            Dimension dimension = this.height;
            if (dimension != null) {
                com.swiggy.assure.v1.x0.y("height=", dimension, arrayList);
            }
            Dimension dimension2 = this.width;
            if (dimension2 != null) {
                com.swiggy.assure.v1.x0.y("width=", dimension2, arrayList);
            }
            Margin margin = this.margin;
            if (margin != null) {
                arrayList.add("margin=" + margin);
            }
            return CollectionsKt.b0(arrayList, ", ", "LogoStyle{", "}", null, 56);
        }

        public LogoStyle() {
            this(null, null, null, null, 15, null);
        }

        public LogoStyle(Dimension dimension, Dimension dimension2, Margin margin, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.height = dimension;
            this.width = dimension2;
            this.margin = margin;
        }
    }

    public DynamicBanner() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public DynamicBanner(TextInfo textInfo, ContentBlock contentBlock, Cta cta, LogoCtx logoCtx, @NotNull String str, TextInfo textInfo2, Analytics analytics, LogoStyle logoStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = textInfo;
        this.content_block = contentBlock;
        this.action = cta;
        this.logo = logoCtx;
        this.background_asset_id = str;
        this.footer = textInfo2;
        this.analytics = analytics;
        this.logo_style = logoStyle;
    }
}
