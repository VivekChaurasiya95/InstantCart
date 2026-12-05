package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bc\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u000e\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0017\u001a\u0004\b&\u0010\u0019¨\u0006'"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BalanceSummaryWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "header_text", "Lcom/swiggy/gandalf/widgets/v2/ContentBlockV2;", "content_block", "Lcom/swiggy/gandalf/widgets/v2/Header$CollapseConfig;", "collapse_config", "Lcom/swiggy/gandalf/widgets/v2/ExtendedContentBlock;", "info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, "footer", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/ContentBlockV2;Lcom/swiggy/gandalf/widgets/v2/Header$CollapseConfig;Lcom/swiggy/gandalf/widgets/v2/ExtendedContentBlock;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ContentBlockV2;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getHeader_text", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/gandalf/widgets/v2/ContentBlockV2;", "getContent_block", "()Lcom/swiggy/gandalf/widgets/v2/ContentBlockV2;", "Lcom/swiggy/gandalf/widgets/v2/Header$CollapseConfig;", "getCollapse_config", "()Lcom/swiggy/gandalf/widgets/v2/Header$CollapseConfig;", "Lcom/swiggy/gandalf/widgets/v2/ExtendedContentBlock;", "getInfo", "()Lcom/swiggy/gandalf/widgets/v2/ExtendedContentBlock;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "getFooter", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BalanceSummaryWidget extends Message {

    @NotNull
    public static final ProtoAdapter<BalanceSummaryWidget> ADAPTER = new p0(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BalanceSummaryWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BalanceSummaryWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/balance_summary_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header$CollapseConfig#ADAPTER", jsonName = "collapseConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Header.CollapseConfig collapse_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContentBlockV2#ADAPTER", jsonName = "contentBlock", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final ContentBlockV2 content_block;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContentBlockV2#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final ContentBlockV2 footer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "headerText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo header_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ExtendedContentBlock#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final ExtendedContentBlock info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String widget_id;

    public /* synthetic */ BalanceSummaryWidget(TextInfo textInfo, ContentBlockV2 contentBlockV2, Header.CollapseConfig collapseConfig, ExtendedContentBlock extendedContentBlock, Analytics analytics, String str, ContentBlockV2 contentBlockV3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : contentBlockV2, (i2 & 4) != 0 ? null : collapseConfig, (i2 & 8) != 0 ? null : extendedContentBlock, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? "" : str, (i2 & 64) != 0 ? null : contentBlockV3, (i2 & 128) != 0 ? ByteString.f88811d : byteString);
    }

    public static BalanceSummaryWidget a(BalanceSummaryWidget balanceSummaryWidget, TextInfo textInfo, ContentBlockV2 contentBlockV2, Header.CollapseConfig collapseConfig, ExtendedContentBlock extendedContentBlock, Analytics analytics, ContentBlockV2 contentBlockV3, ByteString byteString) {
        String str = balanceSummaryWidget.widget_id;
        balanceSummaryWidget.getClass();
        return new BalanceSummaryWidget(textInfo, contentBlockV2, collapseConfig, extendedContentBlock, analytics, str, contentBlockV3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BalanceSummaryWidget)) {
            return false;
        }
        BalanceSummaryWidget balanceSummaryWidget = (BalanceSummaryWidget) obj;
        return Intrinsics.e(unknownFields(), balanceSummaryWidget.unknownFields()) && Intrinsics.e(this.header_text, balanceSummaryWidget.header_text) && Intrinsics.e(this.content_block, balanceSummaryWidget.content_block) && Intrinsics.e(this.collapse_config, balanceSummaryWidget.collapse_config) && Intrinsics.e(this.info, balanceSummaryWidget.info) && Intrinsics.e(this.analytics, balanceSummaryWidget.analytics) && Intrinsics.e(this.widget_id, balanceSummaryWidget.widget_id) && Intrinsics.e(this.footer, balanceSummaryWidget.footer);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Header.CollapseConfig getCollapse_config() {
        return this.collapse_config;
    }

    public final ContentBlockV2 getContent_block() {
        return this.content_block;
    }

    public final ContentBlockV2 getFooter() {
        return this.footer;
    }

    public final TextInfo getHeader_text() {
        return this.header_text;
    }

    public final ExtendedContentBlock getInfo() {
        return this.info;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.header_text;
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        ContentBlockV2 contentBlockV2 = this.content_block;
        int iHashCode3 = (iHashCode2 + (contentBlockV2 != null ? contentBlockV2.hashCode() : 0)) * 37;
        Header.CollapseConfig collapseConfig = this.collapse_config;
        int iHashCode4 = (iHashCode3 + (collapseConfig != null ? collapseConfig.hashCode() : 0)) * 37;
        ExtendedContentBlock extendedContentBlock = this.info;
        int iHashCode5 = (iHashCode4 + (extendedContentBlock != null ? extendedContentBlock.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iB = defpackage.w.b((iHashCode5 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.widget_id);
        ContentBlockV2 contentBlockV3 = this.footer;
        int iHashCode6 = iB + (contentBlockV3 != null ? contentBlockV3.hashCode() : 0);
        this.hashCode = iHashCode6;
        return iHashCode6;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        TextInfo textInfo = this.header_text;
        if (textInfo != null) {
            h.z("header_text=", textInfo, arrayList);
        }
        ContentBlockV2 contentBlockV2 = this.content_block;
        if (contentBlockV2 != null) {
            arrayList.add("content_block=" + contentBlockV2);
        }
        Header.CollapseConfig collapseConfig = this.collapse_config;
        if (collapseConfig != null) {
            arrayList.add("collapse_config=" + collapseConfig);
        }
        ExtendedContentBlock extendedContentBlock = this.info;
        if (extendedContentBlock != null) {
            arrayList.add("info=" + extendedContentBlock);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        ContentBlockV2 contentBlockV3 = this.footer;
        if (contentBlockV3 != null) {
            arrayList.add("footer=" + contentBlockV3);
        }
        return CollectionsKt.b0(arrayList, ", ", "BalanceSummaryWidget{", "}", null, 56);
    }

    public BalanceSummaryWidget() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public BalanceSummaryWidget(TextInfo textInfo, ContentBlockV2 contentBlockV2, Header.CollapseConfig collapseConfig, ExtendedContentBlock extendedContentBlock, Analytics analytics, @NotNull String str, ContentBlockV2 contentBlockV3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_text = textInfo;
        this.content_block = contentBlockV2;
        this.collapse_config = collapseConfig;
        this.info = extendedContentBlock;
        this.analytics = analytics;
        this.widget_id = str;
        this.footer = contentBlockV3;
    }
}
