package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001a\u0010\n\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ScrollIndicatorConfig;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "padding", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "corner_radius", "", "pill_background_color", "pill_text_color", AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Padding;Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Padding;", "getPadding", "()Lcom/swiggy/gandalf/widgets/v2/Padding;", "Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "getCorner_radius", "()Lcom/swiggy/gandalf/widgets/v2/Layout$CornerRadius;", "Ljava/lang/String;", "getPill_background_color", "()Ljava/lang/String;", "getPill_text_color", "getBackground", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ScrollIndicatorConfig extends Message {

    @NotNull
    public static final ProtoAdapter<ScrollIndicatorConfig> ADAPTER = new bl(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ScrollIndicatorConfig.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ScrollIndicatorConfig", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final String background;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$CornerRadius#ADAPTER", jsonName = "cornerRadius", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Layout.CornerRadius corner_radius;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Padding#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Padding padding;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "pillBackgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String pill_background_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "pillTextColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String pill_text_color;

    public /* synthetic */ ScrollIndicatorConfig(Padding padding, Layout.CornerRadius cornerRadius, String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : padding, (i2 & 2) != 0 ? null : cornerRadius, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? "" : str2, (i2 & 16) != 0 ? "" : str3, (i2 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static ScrollIndicatorConfig a(ScrollIndicatorConfig scrollIndicatorConfig, Padding padding, Layout.CornerRadius cornerRadius, ByteString byteString) {
        String str = scrollIndicatorConfig.pill_background_color;
        String str2 = scrollIndicatorConfig.pill_text_color;
        String str3 = scrollIndicatorConfig.background;
        scrollIndicatorConfig.getClass();
        return new ScrollIndicatorConfig(padding, cornerRadius, str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ScrollIndicatorConfig)) {
            return false;
        }
        ScrollIndicatorConfig scrollIndicatorConfig = (ScrollIndicatorConfig) obj;
        return Intrinsics.e(unknownFields(), scrollIndicatorConfig.unknownFields()) && Intrinsics.e(this.padding, scrollIndicatorConfig.padding) && Intrinsics.e(this.corner_radius, scrollIndicatorConfig.corner_radius) && Intrinsics.e(this.pill_background_color, scrollIndicatorConfig.pill_background_color) && Intrinsics.e(this.pill_text_color, scrollIndicatorConfig.pill_text_color) && Intrinsics.e(this.background, scrollIndicatorConfig.background);
    }

    @NotNull
    public final String getBackground() {
        return this.background;
    }

    public final Layout.CornerRadius getCorner_radius() {
        return this.corner_radius;
    }

    public final Padding getPadding() {
        return this.padding;
    }

    @NotNull
    public final String getPill_background_color() {
        return this.pill_background_color;
    }

    @NotNull
    public final String getPill_text_color() {
        return this.pill_text_color;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        Padding padding = this.padding;
        int iHashCode2 = (iHashCode + (padding != null ? padding.hashCode() : 0)) * 37;
        Layout.CornerRadius cornerRadius = this.corner_radius;
        int iHashCode3 = this.background.hashCode() + defpackage.w.b(defpackage.w.b((iHashCode2 + (cornerRadius != null ? cornerRadius.hashCode() : 0)) * 37, 37, this.pill_background_color), 37, this.pill_text_color);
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
        Padding padding = this.padding;
        if (padding != null) {
            com.swiggy.assure.v1.x0.z("padding=", padding, arrayList);
        }
        Layout.CornerRadius cornerRadius = this.corner_radius;
        if (cornerRadius != null) {
            arrayList.add("corner_radius=" + cornerRadius);
        }
        com.google.android.gms.internal.ads.a.v("pill_background_color=", Internal.sanitize(this.pill_background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("pill_text_color=", Internal.sanitize(this.pill_text_color), arrayList);
        com.google.android.gms.internal.ads.a.v("background=", Internal.sanitize(this.background), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ScrollIndicatorConfig{", "}", null, 56);
    }

    public ScrollIndicatorConfig() {
        this(null, null, null, null, null, null, 63, null);
    }

    public ScrollIndicatorConfig(Padding padding, Layout.CornerRadius cornerRadius, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.padding = padding;
        this.corner_radius = cornerRadius;
        this.pill_background_color = str;
        this.pill_text_color = str2;
        this.background = str3;
    }
}
