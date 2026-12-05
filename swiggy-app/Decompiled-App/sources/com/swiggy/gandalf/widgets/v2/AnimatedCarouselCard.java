package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001Bs\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010'\u001a\u0004\b(\u0010)R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010*\u001a\u0004\b+\u0010,R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010/¨\u00060"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/AnimatedCarouselCard;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/Header;", "header_", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "layout", "", "Lcom/squareup/wire/AnyMessage;", "info", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "animation", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "", "id", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "scroll_anchor", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/Header;Lcom/swiggy/gandalf/widgets/v2/Layout;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/Header;", "getHeader_", "()Lcom/swiggy/gandalf/widgets/v2/Header;", "Lcom/swiggy/gandalf/widgets/v2/Layout;", "getLayout", "()Lcom/swiggy/gandalf/widgets/v2/Layout;", "Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "getAnimation", "()Lcom/swiggy/gandalf/widgets/v2/AnimationConfig;", "Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/ContainerStyle;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "getScroll_anchor", "()Lcom/swiggy/gandalf/widgets/v2/ScrollAnchor;", "Ljava/util/List;", "getInfo", "()Ljava/util/List;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AnimatedCarouselCard extends Message {

    @NotNull
    public static final ProtoAdapter<AnimatedCarouselCard> ADAPTER = new t(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(AnimatedCarouselCard.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.AnimatedCarouselCard", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/carousel_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AnimationConfig#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final AnimationConfig animation;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Header#ADAPTER", declaredName = "header", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final Header header_;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 6, tag = 7)
    @NotNull
    private final String id;

    @WireField(adapter = "com.squareup.wire.AnyMessage#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
    @NotNull
    private final List<AnyMessage> info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Layout layout;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ScrollAnchor#ADAPTER", jsonName = "scrollAnchor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 7, tag = 8)
    private final ScrollAnchor scroll_anchor;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ContainerStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final ContainerStyle style;

    public AnimatedCarouselCard(Header header, Layout layout, List list, AnimationConfig animationConfig, ContainerStyle containerStyle, Analytics analytics, String str, ScrollAnchor scrollAnchor, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : header, (i2 & 2) != 0 ? null : layout, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? null : animationConfig, (i2 & 16) != 0 ? null : containerStyle, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? "" : str, (i2 & 128) != 0 ? null : scrollAnchor, (i2 & 256) != 0 ? ByteString.f88811d : byteString);
    }

    public static AnimatedCarouselCard a(AnimatedCarouselCard animatedCarouselCard, Header header, Layout layout, List list, AnimationConfig animationConfig, ContainerStyle containerStyle, Analytics analytics, ScrollAnchor scrollAnchor, ByteString byteString) {
        String str = animatedCarouselCard.id;
        animatedCarouselCard.getClass();
        return new AnimatedCarouselCard(header, layout, list, animationConfig, containerStyle, analytics, str, scrollAnchor, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AnimatedCarouselCard)) {
            return false;
        }
        AnimatedCarouselCard animatedCarouselCard = (AnimatedCarouselCard) obj;
        return Intrinsics.e(unknownFields(), animatedCarouselCard.unknownFields()) && Intrinsics.e(this.header_, animatedCarouselCard.header_) && Intrinsics.e(this.layout, animatedCarouselCard.layout) && Intrinsics.e(this.info, animatedCarouselCard.info) && Intrinsics.e(this.animation, animatedCarouselCard.animation) && Intrinsics.e(this.style, animatedCarouselCard.style) && Intrinsics.e(this.analytics, animatedCarouselCard.analytics) && Intrinsics.e(this.id, animatedCarouselCard.id) && Intrinsics.e(this.scroll_anchor, animatedCarouselCard.scroll_anchor);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final AnimationConfig getAnimation() {
        return this.animation;
    }

    public final Header getHeader_() {
        return this.header_;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<AnyMessage> getInfo() {
        return this.info;
    }

    public final Layout getLayout() {
        return this.layout;
    }

    public final ScrollAnchor getScroll_anchor() {
        return this.scroll_anchor;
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
        Header header = this.header_;
        int iHashCode2 = (iHashCode + (header != null ? header.hashCode() : 0)) * 37;
        Layout layout = this.layout;
        int iD = androidx.camera.camera2.internal.l.d((iHashCode2 + (layout != null ? layout.hashCode() : 0)) * 37, 37, this.info);
        AnimationConfig animationConfig = this.animation;
        int iHashCode3 = (iD + (animationConfig != null ? animationConfig.hashCode() : 0)) * 37;
        ContainerStyle containerStyle = this.style;
        int iHashCode4 = (iHashCode3 + (containerStyle != null ? containerStyle.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iB = defpackage.w.b((iHashCode4 + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.id);
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        int iHashCode5 = iB + (scrollAnchor != null ? scrollAnchor.hashCode() : 0);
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
        Header header = this.header_;
        if (header != null) {
            h.x("header_=", header, arrayList);
        }
        Layout layout = this.layout;
        if (layout != null) {
            arrayList.add("layout=" + layout);
        }
        if (!this.info.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("info=", arrayList, this.info);
        }
        AnimationConfig animationConfig = this.animation;
        if (animationConfig != null) {
            arrayList.add("animation=" + animationConfig);
        }
        ContainerStyle containerStyle = this.style;
        if (containerStyle != null) {
            com.swiggy.assure.v1.x0.x("style=", containerStyle, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("id=", Internal.sanitize(this.id), arrayList);
        ScrollAnchor scrollAnchor = this.scroll_anchor;
        if (scrollAnchor != null) {
            arrayList.add("scroll_anchor=" + scrollAnchor);
        }
        return CollectionsKt.b0(arrayList, ", ", "AnimatedCarouselCard{", "}", null, 56);
    }

    public AnimatedCarouselCard() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public AnimatedCarouselCard(Header header, Layout layout, @NotNull List<AnyMessage> list, AnimationConfig animationConfig, ContainerStyle containerStyle, Analytics analytics, @NotNull String str, ScrollAnchor scrollAnchor, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.header_ = header;
        this.layout = layout;
        this.animation = animationConfig;
        this.style = containerStyle;
        this.analytics = analytics;
        this.id = str;
        this.scroll_anchor = scrollAnchor;
        this.info = Internal.immutableCopyOf("info", list);
    }
}
