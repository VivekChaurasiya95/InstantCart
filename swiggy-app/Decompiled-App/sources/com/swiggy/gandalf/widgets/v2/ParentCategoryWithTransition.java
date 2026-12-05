package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bo\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b*\u0010+¨\u0006,"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ParentCategoryWithTransition;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "subtext", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;", "info", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "animation_config", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "footer", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "container_style", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "", "item_spacing", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;Lcom/swiggy/gandalf/widgets/v2/Footer;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/Analytics;FLokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getText", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSubtext", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;", "getInfo", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "getAnimation_config", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Lcom/swiggy/gandalf/widgets/v2/Footer;", "getFooter", "()Lcom/swiggy/gandalf/widgets/v2/Footer;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getContainer_style", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "F", "getItem_spacing", "()F", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ParentCategoryWithTransition extends Message {

    @NotNull
    public static final ProtoAdapter<ParentCategoryWithTransition> ADAPTER = new ih(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(ParentCategoryWithTransition.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.ParentCategoryWithTransition", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/parent_category_with_transition.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig#ADAPTER", jsonName = "animationConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final AnimationConfig animation_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", jsonName = "containerStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final ContainerStyle container_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Footer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Footer footer;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ImageInfoLayoutCard info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#FLOAT", jsonName = "itemSpacing", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final float item_spacing;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo subtext;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo text;

    public /* synthetic */ ParentCategoryWithTransition(TextInfo textInfo, TextInfo textInfo2, ImageInfoLayoutCard imageInfoLayoutCard, AnimationConfig animationConfig, Footer footer, ContainerStyle containerStyle, Analytics analytics, float f2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textInfo2, (i2 & 4) != 0 ? null : imageInfoLayoutCard, (i2 & 8) != 0 ? null : animationConfig, (i2 & 16) != 0 ? null : footer, (i2 & 32) != 0 ? null : containerStyle, (i2 & 64) != 0 ? null : analytics, (i2 & 128) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : f2, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static ParentCategoryWithTransition a(ParentCategoryWithTransition parentCategoryWithTransition, TextInfo textInfo, TextInfo textInfo2, ImageInfoLayoutCard imageInfoLayoutCard, AnimationConfig animationConfig, Footer footer, ContainerStyle containerStyle, Analytics analytics, ByteString byteString) {
        float f2 = parentCategoryWithTransition.item_spacing;
        parentCategoryWithTransition.getClass();
        return new ParentCategoryWithTransition(textInfo, textInfo2, imageInfoLayoutCard, animationConfig, footer, containerStyle, analytics, f2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ParentCategoryWithTransition)) {
            return false;
        }
        ParentCategoryWithTransition parentCategoryWithTransition = (ParentCategoryWithTransition) obj;
        return Intrinsics.e(unknownFields(), parentCategoryWithTransition.unknownFields()) && Intrinsics.e(this.text, parentCategoryWithTransition.text) && Intrinsics.e(this.subtext, parentCategoryWithTransition.subtext) && Intrinsics.e(this.info, parentCategoryWithTransition.info) && Intrinsics.e(this.animation_config, parentCategoryWithTransition.animation_config) && Intrinsics.e(this.footer, parentCategoryWithTransition.footer) && Intrinsics.e(this.container_style, parentCategoryWithTransition.container_style) && Intrinsics.e(this.analytics, parentCategoryWithTransition.analytics) && this.item_spacing == parentCategoryWithTransition.item_spacing;
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final AnimationConfig getAnimation_config() {
        return this.animation_config;
    }

    public final ContainerStyle getContainer_style() {
        return this.container_style;
    }

    public final Footer getFooter() {
        return this.footer;
    }

    public final ImageInfoLayoutCard getInfo() {
        return this.info;
    }

    public final float getItem_spacing() {
        return this.item_spacing;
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
        int iHashCode3 = (iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
        ImageInfoLayoutCard imageInfoLayoutCard = this.info;
        int iHashCode4 = (iHashCode3 + (imageInfoLayoutCard != null ? imageInfoLayoutCard.hashCode() : 0)) * 37;
        AnimationConfig animationConfig = this.animation_config;
        int iHashCode5 = (iHashCode4 + (animationConfig != null ? animationConfig.hashCode() : 0)) * 37;
        Footer footer = this.footer;
        int iHashCode6 = (iHashCode5 + (footer != null ? footer.hashCode() : 0)) * 37;
        ContainerStyle containerStyle = this.container_style;
        int iHashCode7 = (iHashCode6 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode8 = Float.hashCode(this.item_spacing) + ((iHashCode7 + (analytics != null ? analytics.hashCode() : 0)) * 37);
        this.hashCode = iHashCode8;
        return iHashCode8;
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
        ImageInfoLayoutCard imageInfoLayoutCard = this.info;
        if (imageInfoLayoutCard != null) {
            arrayList.add("info=" + imageInfoLayoutCard);
        }
        AnimationConfig animationConfig = this.animation_config;
        if (animationConfig != null) {
            arrayList.add("animation_config=" + animationConfig);
        }
        Footer footer = this.footer;
        if (footer != null) {
            arrayList.add("footer=" + footer);
        }
        ContainerStyle containerStyle = this.container_style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("container_style=", containerStyle, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.p("item_spacing=", this.item_spacing, arrayList);
        return CollectionsKt.b0(arrayList, ", ", "ParentCategoryWithTransition{", "}", null, 56);
    }

    public ParentCategoryWithTransition() {
        this(null, null, null, null, null, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, 511, null);
    }

    public ParentCategoryWithTransition(TextInfo textInfo, TextInfo textInfo2, ImageInfoLayoutCard imageInfoLayoutCard, AnimationConfig animationConfig, Footer footer, ContainerStyle containerStyle, Analytics analytics, float f2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = textInfo;
        this.subtext = textInfo2;
        this.info = imageInfoLayoutCard;
        this.animation_config = animationConfig;
        this.footer = footer;
        this.container_style = containerStyle;
        this.analytics = analytics;
        this.item_spacing = f2;
    }
}
