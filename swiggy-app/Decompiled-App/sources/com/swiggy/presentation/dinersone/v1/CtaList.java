package com.swiggy.presentation.dinersone.v1;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.ContainerStyle;
import com.swiggy.gandalf.widgets.v2.Cta;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.MenuImages;
import com.swiggy.gandalf.widgets.v2.RichText;
import com.swiggy.gandalf.widgets.v2.ScrollAnchor;
import com.swiggy.gandalf.widgets.v2.TextInfo;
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
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b)\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0002DEB¯\u0001\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0016\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0014\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010&R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b+\u0010,R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010-\u001a\u0004\b.\u0010/R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u00100\u001a\u0004\b1\u00102R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u00103\u001a\u0004\b4\u00105R\u001a\u0010\u0017\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u00106\u001a\u0004\b7\u00108R\u001a\u0010\u0019\u001a\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u00109\u001a\u0004\b:\u0010;R\u001a\u0010\u001b\u001a\u00020\u001a8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010<\u001a\u0004\b=\u0010>R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u00148\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u00103\u001a\u0004\b?\u00105R \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010@\u001a\u0004\bA\u0010BR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010@\u001a\u0004\bC\u0010B¨\u0006F"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaList;", "Lcom/squareup/wire/Message;", "", "", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "ctas", "Lcom/swiggy/gandalf/widgets/v2/MenuImages;", "menu_images", "Lcom/swiggy/gandalf/widgets/v2/RichText;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "widget_theme", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics_info", "Lcom/swiggy/presentation/dinersone/v1/Nudge;", "nudges", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "scroll_anchor", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "subtext", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType;", "cta_list_type", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState;", "cta_list_state", "", in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/MenuImages;Lcom/swiggy/gandalf/widgets/v2/RichText;Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType;Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/MenuImages;", "getMenu_images", "()Lcom/swiggy/gandalf/widgets/v2/MenuImages;", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/RichText;", "Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "getWidget_theme", "()Lcom/swiggy/gandalf/widgets/v2/Layout$Theme;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics_info", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "getScroll_anchor", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtext", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType;", "getCta_list_type", "()Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState;", "getCta_list_state", "()Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState;", "Ljava/lang/String;", "getWidget_id", "()Ljava/lang/String;", "getDescription", "Ljava/util/List;", "getCtas", "()Ljava/util/List;", "getNudges", "CtaListType", "CtaListState", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CtaList extends Message {

    @NotNull
    public static final ProtoAdapter<CtaList> ADAPTER = new o(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(CtaList.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.CtaList", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", jsonName = "analyticsInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.CtaList$CtaListState#ADAPTER", jsonName = "ctaListState", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 10, tag = 11)
    @NotNull
    private final CtaListState cta_list_state;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.CtaList$CtaListType#ADAPTER", jsonName = "ctaListType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final CtaListType cta_list_type;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 0, tag = 1)
    @NotNull
    private final List<Cta> ctas;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 12, tag = 13)
    private final TextInfo description;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.MenuImages#ADAPTER", jsonName = "menuImages", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final MenuImages menu_images;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Nudge#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 5, tag = 6)
    @NotNull
    private final List<Nudge> nudges;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchor#ADAPTER", jsonName = "scrollAnchor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final ScrollAnchor scroll_anchor;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final TextInfo subtext;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final RichText text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "widgetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 11, tag = 12)
    @NotNull
    private final String widget_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$Theme#ADAPTER", jsonName = "widgetTheme", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Layout.Theme widget_theme;

    public CtaList(List list, MenuImages menuImages, RichText richText, Layout.Theme theme, Analytics analytics, List list2, ContainerStyle containerStyle, ScrollAnchor scrollAnchor, TextInfo textInfo, CtaListType ctaListType, CtaListState ctaListState, String str, TextInfo textInfo2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? EmptyList.f87280a : list, (i2 & 2) != 0 ? null : menuImages, (i2 & 4) != 0 ? null : richText, (i2 & 8) != 0 ? null : theme, (i2 & 16) != 0 ? null : analytics, (i2 & 32) != 0 ? EmptyList.f87280a : list2, (i2 & 64) != 0 ? null : containerStyle, (i2 & 128) != 0 ? null : scrollAnchor, (i2 & 256) != 0 ? null : textInfo, (i2 & 512) != 0 ? CtaListType.CTA_LIST_TYPE_INVALID.INSTANCE : ctaListType, (i2 & 1024) != 0 ? CtaListState.CTA_LIST_STATE_INVALID.INSTANCE : ctaListState, (i2 & Barcode.FORMAT_PDF417) != 0 ? "" : str, (i2 & 4096) == 0 ? textInfo2 : null, (i2 & 8192) != 0 ? ByteString.f88811d : byteString);
    }

    public static CtaList a(CtaList ctaList, List list, MenuImages menuImages, RichText richText, Layout.Theme theme, Analytics analytics, List list2, ContainerStyle containerStyle, ScrollAnchor scrollAnchor, TextInfo textInfo, TextInfo textInfo2, ByteString byteString) {
        CtaListType ctaListType = ctaList.cta_list_type;
        CtaListState ctaListState = ctaList.cta_list_state;
        String str = ctaList.widget_id;
        ctaList.getClass();
        return new CtaList(list, menuImages, richText, theme, analytics, list2, containerStyle, scrollAnchor, textInfo, ctaListType, ctaListState, str, textInfo2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CtaList)) {
            return false;
        }
        CtaList ctaList = (CtaList) obj;
        return Intrinsics.e(unknownFields(), ctaList.unknownFields()) && Intrinsics.e(this.ctas, ctaList.ctas) && Intrinsics.e(this.menu_images, ctaList.menu_images) && Intrinsics.e(this.text, ctaList.text) && Intrinsics.e(this.widget_theme, ctaList.widget_theme) && Intrinsics.e(this.analytics_info, ctaList.analytics_info) && Intrinsics.e(this.nudges, ctaList.nudges) && Intrinsics.e(this.container_style, ctaList.container_style) && Intrinsics.e(this.scroll_anchor, ctaList.scroll_anchor) && Intrinsics.e(this.subtext, ctaList.subtext) && Intrinsics.e(this.cta_list_type, ctaList.cta_list_type) && Intrinsics.e(this.cta_list_state, ctaList.cta_list_state) && Intrinsics.e(this.widget_id, ctaList.widget_id) && Intrinsics.e(this.description, ctaList.description);
    }

    public final Analytics getAnalytics_info() {
        return this.analytics_info;
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    @NotNull
    public final CtaListState getCta_list_state() {
        return this.cta_list_state;
    }

    @NotNull
    public final CtaListType getCta_list_type() {
        return this.cta_list_type;
    }

    @NotNull
    public final List<Cta> getCtas() {
        return this.ctas;
    }

    public final TextInfo getDescription() {
        return this.description;
    }

    public final MenuImages getMenu_images() {
        return this.menu_images;
    }

    @NotNull
    public final List<Nudge> getNudges() {
        return this.nudges;
    }

    public final ScrollAnchor getScroll_anchor() {
        return this.scroll_anchor;
    }

    public final TextInfo getSubtext() {
        return this.subtext;
    }

    public final RichText getText() {
        return this.text;
    }

    @NotNull
    public final String getWidget_id() {
        return this.widget_id;
    }

    public final Layout.Theme getWidget_theme() {
        return this.widget_theme;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iD = androidx.camera.camera2.internal.l.d(unknownFields().hashCode() * 37, 37, this.ctas);
        MenuImages menuImages = this.menu_images;
        int iHashCode = (iD + (menuImages != null ? menuImages.hashCode() : 0)) * 37;
        RichText richText = this.text;
        int iHashCode2 = (iHashCode + (richText != null ? richText.hashCode() : 0)) * 37;
        Layout.Theme theme = this.widget_theme;
        int iHashCode3 = (iHashCode2 + (theme != null ? theme.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics_info;
        int iD2 = androidx.camera.camera2.internal.l.d((iHashCode3 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.nudges);
        ContainerStyle containerStyle = this.container_style;
        int iHashCode4 = (iD2 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37;
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        int iHashCode5 = (iHashCode4 + (scrollAnchor != null ? scrollAnchor.hashCode() : 0)) * 37;
        TextInfo textInfo = this.subtext;
        int iB = defpackage.w.b((this.cta_list_state.hashCode() + ((this.cta_list_type.hashCode() + ((iHashCode5 + (textInfo != null ? textInfo.hashCode() : 0)) * 37)) * 37)) * 37, 37, this.widget_id);
        TextInfo textInfo2 = this.description;
        int iHashCode6 = iB + (textInfo2 != null ? textInfo2.hashCode() : 0);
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
        if (!this.ctas.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("ctas=", arrayList, this.ctas);
        }
        MenuImages menuImages = this.menu_images;
        if (menuImages != null) {
            arrayList.add("menu_images=" + menuImages);
        }
        RichText richText = this.text;
        if (richText != null) {
            arrayList.add("text=" + richText);
        }
        Layout.Theme theme = this.widget_theme;
        if (theme != null) {
            arrayList.add("widget_theme=" + theme);
        }
        Analytics analytics = this.analytics_info;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics_info=", analytics, arrayList);
        }
        if (!this.nudges.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("nudges=", arrayList, this.nudges);
        }
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
        }
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        if (scrollAnchor != null) {
            arrayList.add("scroll_anchor=" + scrollAnchor);
        }
        TextInfo textInfo = this.subtext;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("subtext=", textInfo, arrayList);
        }
        arrayList.add("cta_list_type=" + this.cta_list_type);
        arrayList.add("cta_list_state=" + this.cta_list_state);
        com.google.android.gms.internal.ads.a.v("widget_id=", Internal.sanitize(this.widget_id), arrayList);
        TextInfo textInfo2 = this.description;
        if (textInfo2 != null) {
            com.swiggy.gandalf.widgets.v2.h.z("description=", textInfo2, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "CtaList{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CTA_LIST_STATE_INVALID", "CTA_LIST_STATE_ENABLED", "CTA_LIST_STATE_DISABLED", "Unrecognized", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState$CTA_LIST_STATE_DISABLED;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState$CTA_LIST_STATE_ENABLED;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState$CTA_LIST_STATE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class CtaListState implements WireEnum {

        @NotNull
        public static final ProtoAdapter<CtaListState> ADAPTER = new p(kotlin.jvm.internal.q.a(CtaListState.class), Syntax.PROTO_3, CTA_LIST_STATE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27045a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState$CTA_LIST_STATE_DISABLED;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CTA_LIST_STATE_DISABLED extends CtaListState {

            @NotNull
            public static final CTA_LIST_STATE_DISABLED INSTANCE = new CTA_LIST_STATE_DISABLED();

            private CTA_LIST_STATE_DISABLED() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CTA_LIST_STATE_DISABLED);
            }

            public final int hashCode() {
                return 1422778040;
            }

            public final String toString() {
                return "CTA_LIST_STATE_DISABLED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState$CTA_LIST_STATE_ENABLED;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CTA_LIST_STATE_ENABLED extends CtaListState {

            @NotNull
            public static final CTA_LIST_STATE_ENABLED INSTANCE = new CTA_LIST_STATE_ENABLED();

            private CTA_LIST_STATE_ENABLED() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CTA_LIST_STATE_ENABLED);
            }

            public final int hashCode() {
                return 1475603301;
            }

            public final String toString() {
                return "CTA_LIST_STATE_ENABLED";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState$CTA_LIST_STATE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CTA_LIST_STATE_INVALID extends CtaListState {

            @NotNull
            public static final CTA_LIST_STATE_INVALID INSTANCE = new CTA_LIST_STATE_INVALID();

            private CTA_LIST_STATE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CTA_LIST_STATE_INVALID);
            }

            public final int hashCode() {
                return 750015003;
            }

            public final String toString() {
                return "CTA_LIST_STATE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListState;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends CtaListState {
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

            @Override // com.swiggy.presentation.dinersone.v1.CtaList.CtaListState, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26906a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private CtaListState(int i2) {
            this.f27045a = i2;
        }

        @NotNull
        public static final CtaListState fromValue(int i2) {
            if (i2 == 0) {
                return CTA_LIST_STATE_INVALID.INSTANCE;
            }
            if (i2 != 1) {
                return i2 != 2 ? new Unrecognized(i2) : CTA_LIST_STATE_DISABLED.INSTANCE;
            }
            return CTA_LIST_STATE_ENABLED.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26906a() {
            return this.f27045a;
        }

        public /* synthetic */ CtaListState(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CTA_LIST_TYPE_INVALID", "CTA_LIST_TYPE_V2", "CTA_LIST_TYPE_MASTHEAD", "CTA_LIST_TYPE_FOOTER", "Unrecognized", "Companion", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType$CTA_LIST_TYPE_FOOTER;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType$CTA_LIST_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType$CTA_LIST_TYPE_MASTHEAD;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType$CTA_LIST_TYPE_V2;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class CtaListType implements WireEnum {

        @NotNull
        public static final ProtoAdapter<CtaListType> ADAPTER = new q(kotlin.jvm.internal.q.a(CtaListType.class), Syntax.PROTO_3, CTA_LIST_TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27046a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType$CTA_LIST_TYPE_FOOTER;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CTA_LIST_TYPE_FOOTER extends CtaListType {

            @NotNull
            public static final CTA_LIST_TYPE_FOOTER INSTANCE = new CTA_LIST_TYPE_FOOTER();

            private CTA_LIST_TYPE_FOOTER() {
                super(3, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CTA_LIST_TYPE_FOOTER);
            }

            public final int hashCode() {
                return -732677413;
            }

            public final String toString() {
                return "CTA_LIST_TYPE_FOOTER";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType$CTA_LIST_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CTA_LIST_TYPE_INVALID extends CtaListType {

            @NotNull
            public static final CTA_LIST_TYPE_INVALID INSTANCE = new CTA_LIST_TYPE_INVALID();

            private CTA_LIST_TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CTA_LIST_TYPE_INVALID);
            }

            public final int hashCode() {
                return 1401623703;
            }

            public final String toString() {
                return "CTA_LIST_TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType$CTA_LIST_TYPE_MASTHEAD;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CTA_LIST_TYPE_MASTHEAD extends CtaListType {

            @NotNull
            public static final CTA_LIST_TYPE_MASTHEAD INSTANCE = new CTA_LIST_TYPE_MASTHEAD();

            private CTA_LIST_TYPE_MASTHEAD() {
                super(2, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CTA_LIST_TYPE_MASTHEAD);
            }

            public final int hashCode() {
                return 160859029;
            }

            public final String toString() {
                return "CTA_LIST_TYPE_MASTHEAD";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType$CTA_LIST_TYPE_V2;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class CTA_LIST_TYPE_V2 extends CtaListType {

            @NotNull
            public static final CTA_LIST_TYPE_V2 INSTANCE = new CTA_LIST_TYPE_V2();

            private CTA_LIST_TYPE_V2() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof CTA_LIST_TYPE_V2);
            }

            public final int hashCode() {
                return 1490893788;
            }

            public final String toString() {
                return "CTA_LIST_TYPE_V2";
            }
        }

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final class Companion {
            public static CtaListType a(int i2) {
                if (i2 == 0) {
                    return CTA_LIST_TYPE_INVALID.INSTANCE;
                }
                if (i2 == 1) {
                    return CTA_LIST_TYPE_V2.INSTANCE;
                }
                if (i2 != 2) {
                    return i2 != 3 ? new Unrecognized(i2) : CTA_LIST_TYPE_FOOTER.INSTANCE;
                }
                return CTA_LIST_TYPE_MASTHEAD.INSTANCE;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/CtaList$CtaListType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends CtaListType {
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

            @Override // com.swiggy.presentation.dinersone.v1.CtaList.CtaListType, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF26906a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private CtaListType(int i2) {
            this.f27046a = i2;
        }

        @NotNull
        public static final CtaListType fromValue(int i2) {
            return Companion.a(i2);
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF26906a() {
            return this.f27046a;
        }

        public /* synthetic */ CtaListType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public CtaList() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
    }

    public CtaList(@NotNull List<Cta> list, MenuImages menuImages, RichText richText, Layout.Theme theme, Analytics analytics, @NotNull List<Nudge> list2, ContainerStyle containerStyle, ScrollAnchor scrollAnchor, TextInfo textInfo, @NotNull CtaListType ctaListType, @NotNull CtaListState ctaListState, @NotNull String str, TextInfo textInfo2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.menu_images = menuImages;
        this.text = richText;
        this.widget_theme = theme;
        this.analytics_info = analytics;
        this.container_style = containerStyle;
        this.scroll_anchor = scrollAnchor;
        this.subtext = textInfo;
        this.cta_list_type = ctaListType;
        this.cta_list_state = ctaListState;
        this.widget_id = str;
        this.description = textInfo2;
        this.ctas = Internal.immutableCopyOf("ctas", list);
        this.nudges = Internal.immutableCopyOf("nudges", list2);
    }
}
