package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BU\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/BottomStickyWidget;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "action", "", "lottie_url", "display_text", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "lottie_style", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Cta;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getAction", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Ljava/lang/String;", "getLottie_url", "()Ljava/lang/String;", "getDisplay_text", "Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "getLottie_style", "()Lcom/swiggy/gandalf/widgets/v2/LotteInfoLayoutCard$LotteStyle;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BottomStickyWidget extends Message {

    @NotNull
    public static final ProtoAdapter<BottomStickyWidget> ADAPTER = new v1(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(BottomStickyWidget.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.BottomStickyWidget", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/bottom_sticky_widget.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Cta action;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "displayText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String display_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LotteInfoLayoutCard$LotteStyle#ADAPTER", jsonName = "lottieStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final LotteInfoLayoutCard.LotteStyle lottie_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "lottieUrl", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String lottie_url;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final ContainerStyle style;

    public /* synthetic */ BottomStickyWidget(Cta cta, String str, String str2, LotteInfoLayoutCard.LotteStyle lotteStyle, ContainerStyle containerStyle, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : cta, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? null : lotteStyle, (i2 & 16) != 0 ? null : containerStyle, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static BottomStickyWidget a(BottomStickyWidget bottomStickyWidget, Cta cta, LotteInfoLayoutCard.LotteStyle lotteStyle, ContainerStyle containerStyle, Analytics analytics, ByteString byteString) {
        String str = bottomStickyWidget.lottie_url;
        String str2 = bottomStickyWidget.display_text;
        bottomStickyWidget.getClass();
        return new BottomStickyWidget(cta, str, str2, lotteStyle, containerStyle, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BottomStickyWidget)) {
            return false;
        }
        BottomStickyWidget bottomStickyWidget = (BottomStickyWidget) obj;
        return Intrinsics.e(unknownFields(), bottomStickyWidget.unknownFields()) && Intrinsics.e(this.action, bottomStickyWidget.action) && Intrinsics.e(this.lottie_url, bottomStickyWidget.lottie_url) && Intrinsics.e(this.display_text, bottomStickyWidget.display_text) && Intrinsics.e(this.lottie_style, bottomStickyWidget.lottie_style) && Intrinsics.e(this.style, bottomStickyWidget.style) && Intrinsics.e(this.analytics, bottomStickyWidget.analytics);
    }

    public final Cta getAction() {
        return this.action;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getDisplay_text() {
        return this.display_text;
    }

    public final LotteInfoLayoutCard.LotteStyle getLottie_style() {
        return this.lottie_style;
    }

    @NotNull
    public final String getLottie_url() {
        return this.lottie_url;
    }

    public final ContainerStyle getStyle() {
        return this.style;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Cta cta = this.action;
        int iB = defpackage.w.b(defpackage.w.b((iHashCode + (cta != null ? cta.hashCode() : 0)) * 37, 37, this.lottie_url), 37, this.display_text);
        LotteInfoLayoutCard.LotteStyle lotteStyle = this.lottie_style;
        int iHashCode2 = (iB + (lotteStyle != null ? lotteStyle.hashCode() : 0)) * 37;
        ContainerStyle containerStyle = this.style;
        int iHashCode3 = (iHashCode2 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode4 = iHashCode3 + (analytics != null ? analytics.hashCode() : 0);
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
        Cta cta = this.action;
        if (cta != null) {
            com.appsflyer.internal.k.u("action=", cta, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("lottie_url=", Internal.sanitize(this.lottie_url), arrayList);
        com.google.android.gms.internal.ads.a.v("display_text=", Internal.sanitize(this.display_text), arrayList);
        LotteInfoLayoutCard.LotteStyle lotteStyle = this.lottie_style;
        if (lotteStyle != null) {
            arrayList.add("lottie_style=" + lotteStyle);
        }
        ContainerStyle containerStyle = this.style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("style=", containerStyle, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "BottomStickyWidget{", "}", null, 56);
    }

    public BottomStickyWidget() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public BottomStickyWidget(Cta cta, @NotNull String str, @NotNull String str2, LotteInfoLayoutCard.LotteStyle lotteStyle, ContainerStyle containerStyle, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.action = cta;
        this.lottie_url = str;
        this.display_text = str2;
        this.lottie_style = lotteStyle;
        this.style = containerStyle;
        this.analytics = analytics;
    }
}
