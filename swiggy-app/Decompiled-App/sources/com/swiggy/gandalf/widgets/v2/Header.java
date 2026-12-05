package com.swiggy.gandalf.widgets.v2;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b,\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0003JKLBý\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0015\u001a\u00020\f\u0012\b\b\u0002\u0010\u0016\u001a\u00020\f\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0018\u001a\u00020\f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\b\b\u0002\u0010 \u001a\u00020\u0003\u0012\b\b\u0002\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b(\u0010'R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b,\u0010'R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b0\u0010'R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010%\u001a\u0004\b4\u0010'R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00105\u001a\u0004\b6\u00107R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u00108\u001a\u0004\b9\u0010:R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010)\u001a\u0004\b;\u0010+R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010)\u001a\u0004\b<\u0010+R\u001a\u0010\u0015\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00101\u001a\u0004\b\u0015\u00103R\u001a\u0010\u0016\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00101\u001a\u0004\b=\u00103R\u001a\u0010\u0017\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010%\u001a\u0004\b>\u0010'R\u001a\u0010\u0018\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00101\u001a\u0004\b?\u00103R\u001a\u0010\u0019\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010%\u001a\u0004\b@\u0010'R\u001a\u0010\u001a\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\bA\u0010'R\u001a\u0010\u001b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\bB\u0010'R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010C\u001a\u0004\bD\u0010ER\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001f\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010 \u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010%\u001a\u0004\bI\u0010'¨\u0006M"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "subtitle", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "image_id", "Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "header_styling", "leading_text", "", "visibility", "tooltip", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/Header$CollapseConfig;", "collapse_config", "secondary_action", "share_cta", "is_back_navigation", "chevron_hidden", "subtitle_prefix_icon", "hide_header", "subtitle_v2", "header_icon_size", "header_icon_id", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "media_config", "Lcom/swiggy/gandalf/widgets/v2/Header$SectionIntro;", "section_intro", "subtitle_suffix_icon", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;Ljava/lang/String;ZLjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Header$CollapseConfig;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Cta;ZZLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/MediaConfig;Lcom/swiggy/gandalf/widgets/v2/Header$SectionIntro;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getImage_id", "Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "getHeader_styling", "()Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "getLeading_text", "Z", "getVisibility", "()Z", "getTooltip", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Header$CollapseConfig;", "getCollapse_config", "()Lcom/swiggy/gandalf/widgets/v2/Header$CollapseConfig;", "getSecondary_action", "getShare_cta", "getChevron_hidden", "getSubtitle_prefix_icon", "getHide_header", "getSubtitle_v2", "getHeader_icon_size", "getHeader_icon_id", "Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "getMedia_config", "()Lcom/swiggy/gandalf/widgets/v2/MediaConfig;", "Lcom/swiggy/gandalf/widgets/v2/Header$SectionIntro;", "getSection_intro", "()Lcom/swiggy/gandalf/widgets/v2/Header$SectionIntro;", "getSubtitle_suffix_icon", "HeaderStyle", "CollapseConfig", "SectionIntro", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Header extends Message {

    @NotNull
    public static final ProtoAdapter<Header> ADAPTER = new y9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Header.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Header", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Cta action;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "chevronHidden", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 13, tag = 14)
    private final boolean chevron_hidden;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header$CollapseConfig#ADAPTER", jsonName = "collapseConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    private final CollapseConfig collapse_config;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerIconId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 18, tag = Argon2Parameters.ARGON2_VERSION_13)
    @NotNull
    private final String header_icon_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "headerIconSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 17, tag = 18)
    @NotNull
    private final String header_icon_size;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header$HeaderStyle#ADAPTER", jsonName = "headerStyling", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final HeaderStyle header_styling;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hideHeader", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 15, tag = 16)
    private final boolean hide_header;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isBackNavigation", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final boolean is_back_navigation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "leadingText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String leading_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MediaConfig#ADAPTER", jsonName = "mediaConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = Argon2Parameters.ARGON2_VERSION_13, tag = 20)
    private final MediaConfig media_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "secondaryAction", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    private final Cta secondary_action;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header$SectionIntro#ADAPTER", jsonName = "sectionIntro", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 20, tag = 21)
    private final SectionIntro section_intro;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "shareCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    private final Cta share_cta;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtitlePrefixIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 14, tag = 15)
    @NotNull
    private final String subtitle_prefix_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtitleSuffixIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 21, tag = 22)
    @NotNull
    private final String subtitle_suffix_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtitleV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 16, tag = 17)
    @NotNull
    private final String subtitle_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    @NotNull
    private final String tooltip;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final boolean visibility;

    public /* synthetic */ Header(String str, String str2, Cta cta, String str3, HeaderStyle headerStyle, String str4, boolean z, String str5, Analytics analytics, CollapseConfig collapseConfig, Cta cta2, Cta cta3, boolean z2, boolean z3, String str6, boolean z4, String str7, String str8, String str9, MediaConfig mediaConfig, SectionIntro sectionIntro, String str10, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : cta, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : headerStyle, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? false : z, (i2 & 128) != 0 ? "" : str5, (i2 & 256) != 0 ? null : analytics, (i2 & 512) != 0 ? null : collapseConfig, (i2 & 1024) != 0 ? null : cta2, (i2 & Barcode.FORMAT_PDF417) != 0 ? null : cta3, (i2 & 4096) != 0 ? false : z2, (i2 & 8192) != 0 ? false : z3, (i2 & 16384) != 0 ? "" : str6, (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? false : z4, (i2 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? "" : str7, (i2 & 131072) != 0 ? "" : str8, (i2 & 262144) != 0 ? "" : str9, (i2 & 524288) != 0 ? null : mediaConfig, (i2 & 1048576) != 0 ? null : sectionIntro, (i2 & 2097152) == 0 ? str10 : "", (i2 & 4194304) != 0 ? ByteString.f88811d : byteString);
    }

    public static Header a(Header header, Cta cta, HeaderStyle headerStyle, Analytics analytics, CollapseConfig collapseConfig, Cta cta2, Cta cta3, MediaConfig mediaConfig, SectionIntro sectionIntro, ByteString byteString) {
        String str = header.title;
        String str2 = header.subtitle;
        String str3 = header.image_id;
        String str4 = header.leading_text;
        boolean z = header.visibility;
        String str5 = header.tooltip;
        boolean z2 = header.is_back_navigation;
        boolean z3 = header.chevron_hidden;
        String str6 = header.subtitle_prefix_icon;
        boolean z4 = header.hide_header;
        String str7 = header.subtitle_v2;
        String str8 = header.header_icon_size;
        String str9 = header.header_icon_id;
        String str10 = header.subtitle_suffix_icon;
        header.getClass();
        return new Header(str, str2, cta, str3, headerStyle, str4, z, str5, analytics, collapseConfig, cta2, cta3, z2, z3, str6, z4, str7, str8, str9, mediaConfig, sectionIntro, str10, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Header)) {
            return false;
        }
        Header header = (Header) obj;
        return Intrinsics.e(unknownFields(), header.unknownFields()) && Intrinsics.e(this.title, header.title) && Intrinsics.e(this.subtitle, header.subtitle) && Intrinsics.e(this.action, header.action) && Intrinsics.e(this.image_id, header.image_id) && Intrinsics.e(this.header_styling, header.header_styling) && Intrinsics.e(this.leading_text, header.leading_text) && this.visibility == header.visibility && Intrinsics.e(this.tooltip, header.tooltip) && Intrinsics.e(this.analytics, header.analytics) && Intrinsics.e(this.collapse_config, header.collapse_config) && Intrinsics.e(this.secondary_action, header.secondary_action) && Intrinsics.e(this.share_cta, header.share_cta) && this.is_back_navigation == header.is_back_navigation && this.chevron_hidden == header.chevron_hidden && Intrinsics.e(this.subtitle_prefix_icon, header.subtitle_prefix_icon) && this.hide_header == header.hide_header && Intrinsics.e(this.subtitle_v2, header.subtitle_v2) && Intrinsics.e(this.header_icon_size, header.header_icon_size) && Intrinsics.e(this.header_icon_id, header.header_icon_id) && Intrinsics.e(this.media_config, header.media_config) && Intrinsics.e(this.section_intro, header.section_intro) && Intrinsics.e(this.subtitle_suffix_icon, header.subtitle_suffix_icon);
    }

    public final Cta getAction() {
        return this.action;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final boolean getChevron_hidden() {
        return this.chevron_hidden;
    }

    public final CollapseConfig getCollapse_config() {
        return this.collapse_config;
    }

    @NotNull
    public final String getHeader_icon_id() {
        return this.header_icon_id;
    }

    @NotNull
    public final String getHeader_icon_size() {
        return this.header_icon_size;
    }

    public final HeaderStyle getHeader_styling() {
        return this.header_styling;
    }

    public final boolean getHide_header() {
        return this.hide_header;
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    @NotNull
    public final String getLeading_text() {
        return this.leading_text;
    }

    public final MediaConfig getMedia_config() {
        return this.media_config;
    }

    public final Cta getSecondary_action() {
        return this.secondary_action;
    }

    public final SectionIntro getSection_intro() {
        return this.section_intro;
    }

    public final Cta getShare_cta() {
        return this.share_cta;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    public final String getSubtitle_prefix_icon() {
        return this.subtitle_prefix_icon;
    }

    @NotNull
    public final String getSubtitle_suffix_icon() {
        return this.subtitle_suffix_icon;
    }

    @NotNull
    public final String getSubtitle_v2() {
        return this.subtitle_v2;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getTooltip() {
        return this.tooltip;
    }

    public final boolean getVisibility() {
        return this.visibility;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.subtitle);
        Cta cta = this.action;
        int iB2 = defpackage.w.b((iB + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.image_id);
        HeaderStyle headerStyle = this.header_styling;
        int iB3 = defpackage.w.b(defpackage.w.c(defpackage.w.b((iB2 + (headerStyle != null ? headerStyle.hashCode() : 0)) * 37, 37, this.leading_text), 37, this.visibility), 37, this.tooltip);
        Analytics analytics = this.analytics;
        int iHashCode = (iB3 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        CollapseConfig collapseConfig = this.collapse_config;
        int iHashCode2 = (iHashCode + (collapseConfig != null ? collapseConfig.hashCode() : 0)) * 37;
        Cta cta2 = this.secondary_action;
        int iHashCode3 = (iHashCode2 + (cta2 != null ? cta2.hashCode() : 0)) * 37;
        Cta cta3 = this.share_cta;
        int iB4 = defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.c(defpackage.w.b(defpackage.w.c(defpackage.w.c((iHashCode3 + (cta3 != null ? cta3.hashCode() : 0)) * 37, 37, this.is_back_navigation), 37, this.chevron_hidden), 37, this.subtitle_prefix_icon), 37, this.hide_header), 37, this.subtitle_v2), 37, this.header_icon_size), 37, this.header_icon_id);
        MediaConfig mediaConfig = this.media_config;
        int iHashCode4 = (iB4 + (mediaConfig != null ? mediaConfig.hashCode() : 0)) * 37;
        SectionIntro sectionIntro = this.section_intro;
        int iHashCode5 = this.subtitle_suffix_icon.hashCode() + ((iHashCode4 + (sectionIntro != null ? sectionIntro.hashCode() : 0)) * 37);
        this.hashCode = iHashCode5;
        return iHashCode5;
    }

    /* JADX INFO: renamed from: is_back_navigation, reason: from getter */
    public final boolean getIs_back_navigation() {
        return this.is_back_navigation;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        com.google.android.gms.internal.ads.a.v("subtitle=", Internal.sanitize(this.subtitle), arrayList);
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        HeaderStyle headerStyle = this.header_styling;
        if (headerStyle != null) {
            arrayList.add("header_styling=" + headerStyle);
        }
        com.google.android.gms.internal.ads.a.v("leading_text=", Internal.sanitize(this.leading_text), arrayList);
        com.appsflyer.internal.k.y("visibility=", arrayList, this.visibility);
        com.google.android.gms.internal.ads.a.v("tooltip=", Internal.sanitize(this.tooltip), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        CollapseConfig collapseConfig = this.collapse_config;
        if (collapseConfig != null) {
            arrayList.add("collapse_config=" + collapseConfig);
        }
        Cta cta2 = this.secondary_action;
        if (cta2 != null) {
            com.appsflyer.internal.k.u("secondary_action=", cta2, arrayList);
        }
        Cta cta3 = this.share_cta;
        if (cta3 != null) {
            com.appsflyer.internal.k.u("share_cta=", cta3, arrayList);
        }
        com.appsflyer.internal.k.y("is_back_navigation=", arrayList, this.is_back_navigation);
        com.appsflyer.internal.k.y("chevron_hidden=", arrayList, this.chevron_hidden);
        com.google.android.gms.internal.ads.a.v("subtitle_prefix_icon=", Internal.sanitize(this.subtitle_prefix_icon), arrayList);
        com.appsflyer.internal.k.y("hide_header=", arrayList, this.hide_header);
        com.google.android.gms.internal.ads.a.v("subtitle_v2=", Internal.sanitize(this.subtitle_v2), arrayList);
        com.google.android.gms.internal.ads.a.v("header_icon_size=", Internal.sanitize(this.header_icon_size), arrayList);
        com.google.android.gms.internal.ads.a.v("header_icon_id=", Internal.sanitize(this.header_icon_id), arrayList);
        MediaConfig mediaConfig = this.media_config;
        if (mediaConfig != null) {
            arrayList.add("media_config=" + mediaConfig);
        }
        SectionIntro sectionIntro = this.section_intro;
        if (sectionIntro != null) {
            arrayList.add("section_intro=" + sectionIntro);
        }
        com.google.android.gms.internal.ads.a.v("subtitle_suffix_icon=", Internal.sanitize(this.subtitle_suffix_icon), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "Header{", "}", null, 56);
    }

    public Header() {
        this(null, null, null, null, null, null, false, null, null, null, null, null, false, false, null, false, null, null, null, null, null, null, null, 8388607, null);
    }

    public Header(@NotNull String str, @NotNull String str2, Cta cta, @NotNull String str3, HeaderStyle headerStyle, @NotNull String str4, boolean z, @NotNull String str5, Analytics analytics, CollapseConfig collapseConfig, Cta cta2, Cta cta3, boolean z2, boolean z3, @NotNull String str6, boolean z4, @NotNull String str7, @NotNull String str8, @NotNull String str9, MediaConfig mediaConfig, SectionIntro sectionIntro, @NotNull String str10, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.subtitle = str2;
        this.action = cta;
        this.image_id = str3;
        this.header_styling = headerStyle;
        this.leading_text = str4;
        this.visibility = z;
        this.tooltip = str5;
        this.analytics = analytics;
        this.collapse_config = collapseConfig;
        this.secondary_action = cta2;
        this.share_cta = cta3;
        this.is_back_navigation = z2;
        this.chevron_hidden = z3;
        this.subtitle_prefix_icon = str6;
        this.hide_header = z4;
        this.subtitle_v2 = str7;
        this.header_icon_size = str8;
        this.header_icon_id = str9;
        this.media_config = mediaConfig;
        this.section_intro = sectionIntro;
        this.subtitle_suffix_icon = str10;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u0005\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Header$CollapseConfig;", "Lcom/squareup/wire/Message;", "", "", "enabled", "is_collapsed", "", "collapse_icon", "expand_icon", "Lokio/ByteString;", "unknownFields", "<init>", "(ZZLjava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Z", "getEnabled", "()Z", "Ljava/lang/String;", "getCollapse_icon", "()Ljava/lang/String;", "getExpand_icon", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CollapseConfig extends Message {

        @NotNull
        public static final ProtoAdapter<CollapseConfig> ADAPTER = new x9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CollapseConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Header.CollapseConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "collapseIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String collapse_icon;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final boolean enabled;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "expandIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String expand_icon;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isCollapsed", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final boolean is_collapsed;

        public /* synthetic */ CollapseConfig(boolean z, boolean z2, String str, String str2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? false : z2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static CollapseConfig a(CollapseConfig collapseConfig, ByteString byteString) {
            boolean z = collapseConfig.enabled;
            boolean z2 = collapseConfig.is_collapsed;
            String str = collapseConfig.collapse_icon;
            String str2 = collapseConfig.expand_icon;
            collapseConfig.getClass();
            return new CollapseConfig(z, z2, str, str2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof CollapseConfig)) {
                return false;
            }
            CollapseConfig collapseConfig = (CollapseConfig) obj;
            return Intrinsics.e(unknownFields(), collapseConfig.unknownFields()) && this.enabled == collapseConfig.enabled && this.is_collapsed == collapseConfig.is_collapsed && Intrinsics.e(this.collapse_icon, collapseConfig.collapse_icon) && Intrinsics.e(this.expand_icon, collapseConfig.expand_icon);
        }

        @NotNull
        public final String getCollapse_icon() {
            return this.collapse_icon;
        }

        public final boolean getEnabled() {
            return this.enabled;
        }

        @NotNull
        public final String getExpand_icon() {
            return this.expand_icon;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = this.expand_icon.hashCode() + defpackage.w.b(defpackage.w.c(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.enabled), 37, this.is_collapsed), 37, this.collapse_icon);
            this.hashCode = iHashCode;
            return iHashCode;
        }

        /* JADX INFO: renamed from: is_collapsed, reason: from getter */
        public final boolean getIs_collapsed() {
            return this.is_collapsed;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            com.appsflyer.internal.k.y("enabled=", arrayList, this.enabled);
            com.appsflyer.internal.k.y("is_collapsed=", arrayList, this.is_collapsed);
            com.google.android.gms.internal.ads.a.v("collapse_icon=", Internal.sanitize(this.collapse_icon), arrayList);
            com.google.android.gms.internal.ads.a.v("expand_icon=", Internal.sanitize(this.expand_icon), arrayList);
            return CollectionsKt.b0(arrayList, ", ", "CollapseConfig{", "}", null, 56);
        }

        public CollapseConfig() {
            this(false, false, null, null, null, 31, null);
        }

        public CollapseConfig(boolean z, boolean z2, @NotNull String str, @NotNull String str2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.enabled = z;
            this.is_collapsed = z2;
            this.collapse_icon = str;
            this.expand_icon = str2;
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a¨\u0006\u001f"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Header$SectionIntro;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "subtext", "", "image_id", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "image_size", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "dimension", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtext", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getImage_size", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "getDimension", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class SectionIntro extends Message {

        @NotNull
        public static final ProtoAdapter<SectionIntro> ADAPTER = new aa(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(SectionIntro.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Header.SectionIntro", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        private final ImageInfoLayoutCard.ItemStyle dimension;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        @NotNull
        private final String image_id;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "imageSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final ImageInfoLayoutCard.ItemStyle image_size;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        private final Padding padding;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final TextInfo subtext;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final TextInfo text;

        public /* synthetic */ SectionIntro(TextInfo textInfo, TextInfo textInfo2, String str, ImageInfoLayoutCard.ItemStyle itemStyle, Padding padding, ImageInfoLayoutCard.ItemStyle itemStyle2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textInfo2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? null : itemStyle, (i2 & 16) != 0 ? null : padding, (i2 & 32) != 0 ? null : itemStyle2, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
        }

        public static SectionIntro a(SectionIntro sectionIntro, TextInfo textInfo, TextInfo textInfo2, ImageInfoLayoutCard.ItemStyle itemStyle, Padding padding, ImageInfoLayoutCard.ItemStyle itemStyle2, ByteString byteString) {
            String str = sectionIntro.image_id;
            sectionIntro.getClass();
            return new SectionIntro(textInfo, textInfo2, str, itemStyle, padding, itemStyle2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof SectionIntro)) {
                return false;
            }
            SectionIntro sectionIntro = (SectionIntro) obj;
            return Intrinsics.e(unknownFields(), sectionIntro.unknownFields()) && Intrinsics.e(this.text, sectionIntro.text) && Intrinsics.e(this.subtext, sectionIntro.subtext) && Intrinsics.e(this.image_id, sectionIntro.image_id) && Intrinsics.e(this.image_size, sectionIntro.image_size) && Intrinsics.e(this.padding, sectionIntro.padding) && Intrinsics.e(this.dimension, sectionIntro.dimension);
        }

        public final ImageInfoLayoutCard.ItemStyle getDimension() {
            return this.dimension;
        }

        @NotNull
        public final String getImage_id() {
            return this.image_id;
        }

        public final ImageInfoLayoutCard.ItemStyle getImage_size() {
            return this.image_size;
        }

        public final Padding getPadding() {
            return this.padding;
        }

        public final TextInfo getSubtext() {
            return this.subtext;
        }

        public final TextInfo getText() {
            return this.text;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            TextInfo textInfo = this.text;
            int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
            TextInfo textInfo2 = this.subtext;
            int iB = defpackage.w.b((iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37, 37, this.image_id);
            ImageInfoLayoutCard.ItemStyle itemStyle = this.image_size;
            int iHashCode3 = (iB + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37;
            Padding padding = this.padding;
            int iHashCode4 = (iHashCode3 + (padding != null ? padding.hashCode() : 0)) * 37;
            ImageInfoLayoutCard.ItemStyle itemStyle2 = this.dimension;
            int iHashCode5 = iHashCode4 + (itemStyle2 != null ? itemStyle2.hashCode() : 0);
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
            TextInfo textInfo = this.text;
            if (textInfo != null) {
                h.z("text=", textInfo, arrayList);
            }
            TextInfo textInfo2 = this.subtext;
            if (textInfo2 != null) {
                h.z("subtext=", textInfo2, arrayList);
            }
            com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
            ImageInfoLayoutCard.ItemStyle itemStyle = this.image_size;
            if (itemStyle != null) {
                com.google.android.gms.internal.ads.a.t("image_size=", itemStyle, arrayList);
            }
            Padding padding = this.padding;
            if (padding != null) {
                com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
            }
            ImageInfoLayoutCard.ItemStyle itemStyle2 = this.dimension;
            if (itemStyle2 != null) {
                com.google.android.gms.internal.ads.a.t("dimension=", itemStyle2, arrayList);
            }
            return CollectionsKt.b0(arrayList, ", ", "SectionIntro{", "}", null, 56);
        }

        public SectionIntro() {
            this(null, null, null, null, null, null, null, 127, null);
        }

        public SectionIntro(TextInfo textInfo, TextInfo textInfo2, @NotNull String str, ImageInfoLayoutCard.ItemStyle itemStyle, Padding padding, ImageInfoLayoutCard.ItemStyle itemStyle2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.text = textInfo;
            this.subtext = textInfo2;
            this.image_id = str;
            this.image_size = itemStyle;
            this.padding = padding;
            this.dimension = itemStyle2;
        }
    }

    @Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B¥\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000b\u0012\u0014\b\u0002\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0006\u0010 \u0012\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R \u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010 \u0012\u0004\b&\u0010$\u001a\u0004\b%\u0010\"R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b*\u0010)R\u001a\u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010 \u001a\u0004\b.\u0010\"R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u0012\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010+\u001a\u0004\b5\u0010-R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u00106\u001a\u0004\b7\u00108R\u001a\u0010\u0018\u001a\u00020\u00178\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u00109\u001a\u0004\b:\u0010;R&\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u00138\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010<\u001a\u0004\b=\u0010>¨\u0006?"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Header$HeaderStyle;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "", "title_size", "subtitle_size", "", "title_color", "subtitle_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "title_font_name", "subtitle_top_padding", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "image_style", "", "show_separator", "subtitle_font_name", "", "color_map", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "gradient_style", "Lcom/swiggy/gandalf/widgets/v2/Alignment;", "alignment", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Padding;IILjava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/FontName;ILcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;ZLcom/swiggy/gandalf/widgets/v2/FontName;Ljava/util/Map;Lcom/swiggy/gandalf/widgets/v2/GradientStyle;Lcom/swiggy/gandalf/widgets/v2/Alignment;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "I", "getTitle_size", "()I", "getTitle_size$annotations", "()V", "getSubtitle_size", "getSubtitle_size$annotations", "Ljava/lang/String;", "getTitle_color", "()Ljava/lang/String;", "getSubtitle_color", "Lcom/swiggy/gandalf/widgets/v2/FontName;", "getTitle_font_name", "()Lcom/swiggy/gandalf/widgets/v2/FontName;", "getSubtitle_top_padding", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "getImage_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Z", "getShow_separator", "()Z", "getSubtitle_font_name", "Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "getGradient_style", "()Lcom/swiggy/gandalf/widgets/v2/GradientStyle;", "Lcom/swiggy/gandalf/widgets/v2/Alignment;", "getAlignment", "()Lcom/swiggy/gandalf/widgets/v2/Alignment;", "Ljava/util/Map;", "getColor_map", "()Ljava/util/Map;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class HeaderStyle extends Message {

        @NotNull
        public static final ProtoAdapter<HeaderStyle> ADAPTER = new z9(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(HeaderStyle.class), Syntax.PROTO_3);
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Alignment#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
        @NotNull
        private final Alignment alignment;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "colorMap", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", schemaIndex = 10, tag = 11)
        @NotNull
        private final Map<String, String> color_map;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.GradientStyle#ADAPTER", jsonName = "gradientStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
        private final GradientStyle gradient_style;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$ItemStyle#ADAPTER", jsonName = "imageStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
        private final ImageInfoLayoutCard.ItemStyle image_style;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        private final Padding padding;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "showSeparator", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
        private final boolean show_separator;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "subtitleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
        @NotNull
        private final String subtitle_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "subtitleFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
        @NotNull
        private final FontName subtitle_font_name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "subtitleSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final int subtitle_size;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "subtitleTopPadding", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
        private final int subtitle_top_padding;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "titleColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        @NotNull
        private final String title_color;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.FontName#ADAPTER", jsonName = "titleFontName", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
        @NotNull
        private final FontName title_font_name;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "titleSize", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final int title_size;

        public /* synthetic */ HeaderStyle(Padding padding, int i2, int i3, String str, String str2, FontName fontName, int i4, ImageInfoLayoutCard.ItemStyle itemStyle, boolean z, FontName fontName2, Map map, GradientStyle gradientStyle, Alignment alignment, ByteString byteString, int i5, DefaultConstructorMarker defaultConstructorMarker) {
            this((i5 & 1) != 0 ? null : padding, (i5 & 2) != 0 ? 0 : i2, (i5 & 4) != 0 ? 0 : i3, (i5 & 8) != 0 ? "" : str, (i5 & 16) == 0 ? str2 : "", (i5 & 32) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName, (i5 & 64) != 0 ? 0 : i4, (i5 & 128) != 0 ? null : itemStyle, (i5 & 256) == 0 ? z : false, (i5 & 512) != 0 ? FontName.FONT_NAME_INVALID.INSTANCE : fontName2, (i5 & 1024) != 0 ? kotlin.collections.p0.c() : map, (i5 & Barcode.FORMAT_PDF417) == 0 ? gradientStyle : null, (i5 & 4096) != 0 ? Alignment.ALIGNMENT_INVALID.INSTANCE : alignment, (i5 & 8192) != 0 ? ByteString.f88811d : byteString);
        }

        public static HeaderStyle a(HeaderStyle headerStyle, Padding padding, ImageInfoLayoutCard.ItemStyle itemStyle, GradientStyle gradientStyle, ByteString byteString) {
            int i2 = headerStyle.title_size;
            int i3 = headerStyle.subtitle_size;
            String str = headerStyle.title_color;
            String str2 = headerStyle.subtitle_color;
            FontName fontName = headerStyle.title_font_name;
            int i4 = headerStyle.subtitle_top_padding;
            boolean z = headerStyle.show_separator;
            FontName fontName2 = headerStyle.subtitle_font_name;
            Map<String, String> map = headerStyle.color_map;
            Alignment alignment = headerStyle.alignment;
            headerStyle.getClass();
            return new HeaderStyle(padding, i2, i3, str, str2, fontName, i4, itemStyle, z, fontName2, map, gradientStyle, alignment, byteString);
        }

        @kotlin.d
        public static /* synthetic */ void getSubtitle_size$annotations() {
        }

        @kotlin.d
        public static /* synthetic */ void getTitle_size$annotations() {
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof HeaderStyle)) {
                return false;
            }
            HeaderStyle headerStyle = (HeaderStyle) obj;
            return Intrinsics.e(unknownFields(), headerStyle.unknownFields()) && Intrinsics.e(this.padding, headerStyle.padding) && this.title_size == headerStyle.title_size && this.subtitle_size == headerStyle.subtitle_size && Intrinsics.e(this.title_color, headerStyle.title_color) && Intrinsics.e(this.subtitle_color, headerStyle.subtitle_color) && Intrinsics.e(this.title_font_name, headerStyle.title_font_name) && this.subtitle_top_padding == headerStyle.subtitle_top_padding && Intrinsics.e(this.image_style, headerStyle.image_style) && this.show_separator == headerStyle.show_separator && Intrinsics.e(this.subtitle_font_name, headerStyle.subtitle_font_name) && Intrinsics.e(this.color_map, headerStyle.color_map) && Intrinsics.e(this.gradient_style, headerStyle.gradient_style) && Intrinsics.e(this.alignment, headerStyle.alignment);
        }

        @NotNull
        public final Alignment getAlignment() {
            return this.alignment;
        }

        @NotNull
        public final Map<String, String> getColor_map() {
            return this.color_map;
        }

        public final GradientStyle getGradient_style() {
            return this.gradient_style;
        }

        public final ImageInfoLayoutCard.ItemStyle getImage_style() {
            return this.image_style;
        }

        public final Padding getPadding() {
            return this.padding;
        }

        public final boolean getShow_separator() {
            return this.show_separator;
        }

        @NotNull
        public final String getSubtitle_color() {
            return this.subtitle_color;
        }

        @NotNull
        public final FontName getSubtitle_font_name() {
            return this.subtitle_font_name;
        }

        public final int getSubtitle_size() {
            return this.subtitle_size;
        }

        public final int getSubtitle_top_padding() {
            return this.subtitle_top_padding;
        }

        @NotNull
        public final String getTitle_color() {
            return this.title_color;
        }

        @NotNull
        public final FontName getTitle_font_name() {
            return this.title_font_name;
        }

        public final int getTitle_size() {
            return this.title_size;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = unknownFields().hashCode() * 37;
            Padding padding = this.padding;
            int iB = androidx.camera.camera2.internal.l.b(this.subtitle_top_padding, com.swiggy.assure.v1.x0.a(this.title_font_name, defpackage.w.b(defpackage.w.b(androidx.camera.camera2.internal.l.b(this.subtitle_size, androidx.camera.camera2.internal.l.b(this.title_size, (iHashCode + (padding != null ? padding.hashCode() : 0)) * 37, 37), 37), 37, this.title_color), 37, this.subtitle_color), 37), 37);
            ImageInfoLayoutCard.ItemStyle itemStyle = this.image_style;
            int iD = androidx.activity.a.d(this.color_map, com.swiggy.assure.v1.x0.a(this.subtitle_font_name, defpackage.w.c((iB + (itemStyle != null ? itemStyle.hashCode() : 0)) * 37, 37, this.show_separator), 37), 37);
            GradientStyle gradientStyle = this.gradient_style;
            int iHashCode2 = this.alignment.hashCode() + ((iD + (gradientStyle != null ? gradientStyle.hashCode() : 0)) * 37);
            this.hashCode = iHashCode2;
            return iHashCode2;
        }

        @Override // com.squareup.wire.Message
        public final /* synthetic */ Message.Builder newBuilder() {
            throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
        }

        @Override // com.squareup.wire.Message
        public final String toString() {
            ArrayList arrayList = new ArrayList();
            Padding padding = this.padding;
            if (padding != null) {
                com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
            }
            com.appsflyer.internal.k.q(this.title_size, "title_size=", arrayList);
            com.appsflyer.internal.k.q(this.subtitle_size, "subtitle_size=", arrayList);
            com.google.android.gms.internal.ads.a.v("title_color=", Internal.sanitize(this.title_color), arrayList);
            com.google.android.gms.internal.ads.a.v("subtitle_color=", Internal.sanitize(this.subtitle_color), arrayList);
            com.google.android.gms.internal.ads.a.s("title_font_name=", this.title_font_name, arrayList);
            com.appsflyer.internal.k.q(this.subtitle_top_padding, "subtitle_top_padding=", arrayList);
            ImageInfoLayoutCard.ItemStyle itemStyle = this.image_style;
            if (itemStyle != null) {
                com.google.android.gms.internal.ads.a.t("image_style=", itemStyle, arrayList);
            }
            com.appsflyer.internal.k.y("show_separator=", arrayList, this.show_separator);
            com.google.android.gms.internal.ads.a.s("subtitle_font_name=", this.subtitle_font_name, arrayList);
            if (!this.color_map.isEmpty()) {
                com.swiggy.assure.v1.x0.A("color_map=", this.color_map, arrayList);
            }
            GradientStyle gradientStyle = this.gradient_style;
            if (gradientStyle != null) {
                arrayList.add("gradient_style=" + gradientStyle);
            }
            arrayList.add("alignment=" + this.alignment);
            return CollectionsKt.b0(arrayList, ", ", "HeaderStyle{", "}", null, 56);
        }

        public HeaderStyle() {
            this(null, 0, 0, null, null, null, 0, null, false, null, null, null, null, null, 16383, null);
        }

        public HeaderStyle(Padding padding, int i2, int i3, @NotNull String str, @NotNull String str2, @NotNull FontName fontName, int i4, ImageInfoLayoutCard.ItemStyle itemStyle, boolean z, @NotNull FontName fontName2, @NotNull Map<String, String> map, GradientStyle gradientStyle, @NotNull Alignment alignment, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.padding = padding;
            this.title_size = i2;
            this.subtitle_size = i3;
            this.title_color = str;
            this.subtitle_color = str2;
            this.title_font_name = fontName;
            this.subtitle_top_padding = i4;
            this.image_style = itemStyle;
            this.show_separator = z;
            this.subtitle_font_name = fontName2;
            this.gradient_style = gradientStyle;
            this.alignment = alignment;
            this.color_map = Internal.immutableCopyOf("color_map", map);
        }
    }
}
