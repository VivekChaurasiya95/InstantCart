package com.swiggy.presentation.dinersone.v1;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.AdditionalInfo;
import com.swiggy.gandalf.widgets.v2.Analytics;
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
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0081\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b$\u0010#R\u001a\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u0017\u001a\u0004\b%\u0010\u0019R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0012\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b,\u0010\u0019¨\u0006-"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/TimingsInfo;", "Lcom/squareup/wire/Message;", "", "", "status", "message", "Lcom/swiggy/presentation/dinersone/v1/InfoList;", "outlet_timing", "Lcom/swiggy/presentation/dinersone/v1/StyleInfo;", "style_info", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "subtext", "icon_url", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;", "additional_info", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", EntityTileTextContainer.TITLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/presentation/dinersone/v1/InfoList;Lcom/swiggy/presentation/dinersone/v1/StyleInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "getMessage", "Lcom/swiggy/presentation/dinersone/v1/InfoList;", "getOutlet_timing", "()Lcom/swiggy/presentation/dinersone/v1/InfoList;", "Lcom/swiggy/presentation/dinersone/v1/StyleInfo;", "getStyle_info", "()Lcom/swiggy/presentation/dinersone/v1/StyleInfo;", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtext", "getIcon_url", "Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;", "getAdditional_info", "()Lcom/swiggy/gandalf/widgets/v2/AdditionalInfo;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getTitle", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TimingsInfo extends Message {

    @NotNull
    public static final ProtoAdapter<TimingsInfo> ADAPTER = new d4(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(TimingsInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.TimingsInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AdditionalInfo#ADAPTER", jsonName = "additionalInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final AdditionalInfo additional_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 8, tag = 9)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "iconUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String icon_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String message;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.InfoList#ADAPTER", jsonName = "outletTiming", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final InfoList outlet_timing;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String status;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.StyleInfo#ADAPTER", jsonName = "styleInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final StyleInfo style_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final TextInfo subtext;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final TextInfo text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 9, tag = 10)
    @NotNull
    private final String title;

    public /* synthetic */ TimingsInfo(String str, String str2, InfoList infoList, StyleInfo styleInfo, TextInfo textInfo, TextInfo textInfo2, String str3, AdditionalInfo additionalInfo, Analytics analytics, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : infoList, (i2 & 8) != 0 ? null : styleInfo, (i2 & 16) != 0 ? null : textInfo, (i2 & 32) != 0 ? null : textInfo2, (i2 & 64) != 0 ? "" : str3, (i2 & 128) != 0 ? null : additionalInfo, (i2 & 256) != 0 ? null : analytics, (i2 & 512) != 0 ? "" : str4, (i2 & 1024) != 0 ? ByteString.f88811d : byteString);
    }

    public static TimingsInfo a(TimingsInfo timingsInfo, InfoList infoList, StyleInfo styleInfo, TextInfo textInfo, TextInfo textInfo2, AdditionalInfo additionalInfo, Analytics analytics, ByteString byteString) {
        String str = timingsInfo.status;
        String str2 = timingsInfo.message;
        String str3 = timingsInfo.icon_url;
        String str4 = timingsInfo.title;
        timingsInfo.getClass();
        return new TimingsInfo(str, str2, infoList, styleInfo, textInfo, textInfo2, str3, additionalInfo, analytics, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TimingsInfo)) {
            return false;
        }
        TimingsInfo timingsInfo = (TimingsInfo) obj;
        return Intrinsics.e(unknownFields(), timingsInfo.unknownFields()) && Intrinsics.e(this.status, timingsInfo.status) && Intrinsics.e(this.message, timingsInfo.message) && Intrinsics.e(this.outlet_timing, timingsInfo.outlet_timing) && Intrinsics.e(this.style_info, timingsInfo.style_info) && Intrinsics.e(this.text, timingsInfo.text) && Intrinsics.e(this.subtext, timingsInfo.subtext) && Intrinsics.e(this.icon_url, timingsInfo.icon_url) && Intrinsics.e(this.additional_info, timingsInfo.additional_info) && Intrinsics.e(this.analytics, timingsInfo.analytics) && Intrinsics.e(this.title, timingsInfo.title);
    }

    public final AdditionalInfo getAdditional_info() {
        return this.additional_info;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getIcon_url() {
        return this.icon_url;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final InfoList getOutlet_timing() {
        return this.outlet_timing;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public final StyleInfo getStyle_info() {
        return this.style_info;
    }

    public final TextInfo getSubtext() {
        return this.subtext;
    }

    public final TextInfo getText() {
        return this.text;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.status), 37, this.message);
        InfoList infoList = this.outlet_timing;
        int iHashCode = (iB + (infoList != null ? infoList.hashCode() : 0)) * 37;
        StyleInfo styleInfo = this.style_info;
        int iHashCode2 = (iHashCode + (styleInfo != null ? styleInfo.hashCode() : 0)) * 37;
        TextInfo textInfo = this.text;
        int iHashCode3 = (iHashCode2 + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.subtext;
        int iB2 = defpackage.w.b((iHashCode3 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37, 37, this.icon_url);
        AdditionalInfo additionalInfo = this.additional_info;
        int iHashCode4 = (iB2 + (additionalInfo != null ? additionalInfo.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode5 = this.title.hashCode() + ((iHashCode4 + (analytics != null ? analytics.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("status=", Internal.sanitize(this.status), arrayList);
        com.google.android.gms.internal.ads.a.v("message=", Internal.sanitize(this.message), arrayList);
        InfoList infoList = this.outlet_timing;
        if (infoList != null) {
            arrayList.add("outlet_timing=" + infoList);
        }
        StyleInfo styleInfo = this.style_info;
        if (styleInfo != null) {
            arrayList.add("style_info=" + styleInfo);
        }
        TextInfo textInfo = this.text;
        if (textInfo != null) {
            com.swiggy.gandalf.widgets.v2.h.z("text=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.subtext;
        if (textInfo2 != null) {
            com.swiggy.gandalf.widgets.v2.h.z("subtext=", textInfo2, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("icon_url=", Internal.sanitize(this.icon_url), arrayList);
        AdditionalInfo additionalInfo = this.additional_info;
        if (additionalInfo != null) {
            arrayList.add("additional_info=" + additionalInfo);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "TimingsInfo{", "}", null, 56);
    }

    public TimingsInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    public TimingsInfo(@NotNull String str, @NotNull String str2, InfoList infoList, StyleInfo styleInfo, TextInfo textInfo, TextInfo textInfo2, @NotNull String str3, AdditionalInfo additionalInfo, Analytics analytics, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.status = str;
        this.message = str2;
        this.outlet_timing = infoList;
        this.style_info = styleInfo;
        this.text = textInfo;
        this.subtext = textInfo2;
        this.icon_url = str3;
        this.additional_info = additionalInfo;
        this.analytics = analytics;
        this.title = str4;
    }
}
