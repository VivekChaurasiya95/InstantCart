package com.swiggy.presentation.food.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.InfoStyle;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BW\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0011\u001a\u0004\b\u0014\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentationV2;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "subtitle", "subtext", "Lcom/swiggy/gandalf/widgets/v2/InfoStyle;", ComposeSessionReplayConstants.CSS.STYLE, "", "Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;", "offer_logos", "subtext_style", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/InfoStyle;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/InfoStyle;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getSubtext", "Lcom/swiggy/gandalf/widgets/v2/InfoStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/InfoStyle;", "getSubtext_style", "Ljava/util/List;", "getOffer_logos", "()Ljava/util/List;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidgetOfferPresentationV2 extends Message {

    @NotNull
    public static final ProtoAdapter<StackedWidgetOfferPresentationV2> ADAPTER = new ic(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(StackedWidgetOfferPresentationV2.class), "type.googleapis.com/swiggy.presentation.food.v2.StackedWidgetOfferPresentationV2", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/stacked_widget_dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.StackedWidgetLogoCtx#ADAPTER", jsonName = "offerLogos", label = WireField.Label.REPEATED, schemaIndex = 4, tag = 5)
    @NotNull
    private final List<StackedWidgetLogoCtx> offer_logos;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.InfoStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final InfoStyle style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String subtext;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.InfoStyle#ADAPTER", jsonName = "subtextStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final InfoStyle subtext_style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String subtitle;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public StackedWidgetOfferPresentationV2(String str, String str2, String str3, InfoStyle infoStyle, List list, InfoStyle infoStyle2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? null : infoStyle, (i2 & 16) != 0 ? EmptyList.f87280a : list, (i2 & 32) != 0 ? null : infoStyle2, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static StackedWidgetOfferPresentationV2 a(StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2, InfoStyle infoStyle, List list, InfoStyle infoStyle2, ByteString byteString) {
        String str = stackedWidgetOfferPresentationV2.title;
        String str2 = stackedWidgetOfferPresentationV2.subtitle;
        String str3 = stackedWidgetOfferPresentationV2.subtext;
        stackedWidgetOfferPresentationV2.getClass();
        return new StackedWidgetOfferPresentationV2(str, str2, str3, infoStyle, list, infoStyle2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StackedWidgetOfferPresentationV2)) {
            return false;
        }
        StackedWidgetOfferPresentationV2 stackedWidgetOfferPresentationV2 = (StackedWidgetOfferPresentationV2) obj;
        return Intrinsics.e(unknownFields(), stackedWidgetOfferPresentationV2.unknownFields()) && Intrinsics.e(this.title, stackedWidgetOfferPresentationV2.title) && Intrinsics.e(this.subtitle, stackedWidgetOfferPresentationV2.subtitle) && Intrinsics.e(this.subtext, stackedWidgetOfferPresentationV2.subtext) && Intrinsics.e(this.style, stackedWidgetOfferPresentationV2.style) && Intrinsics.e(this.offer_logos, stackedWidgetOfferPresentationV2.offer_logos) && Intrinsics.e(this.subtext_style, stackedWidgetOfferPresentationV2.subtext_style);
    }

    @NotNull
    public final List<StackedWidgetLogoCtx> getOffer_logos() {
        return this.offer_logos;
    }

    public final InfoStyle getStyle() {
        return this.style;
    }

    @NotNull
    public final String getSubtext() {
        return this.subtext;
    }

    public final InfoStyle getSubtext_style() {
        return this.subtext_style;
    }

    @NotNull
    public final String getSubtitle() {
        return this.subtitle;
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
        int iB = defpackage.w.b(defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.subtitle), 37, this.subtext);
        InfoStyle infoStyle = this.style;
        int iD = androidx.camera.camera2.internal.l.d((iB + (infoStyle != null ? infoStyle.hashCode() : 0)) * 37, 37, this.offer_logos);
        InfoStyle infoStyle2 = this.subtext_style;
        int iHashCode = iD + (infoStyle2 != null ? infoStyle2.hashCode() : 0);
        this.hashCode = iHashCode;
        return iHashCode;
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
        com.google.android.gms.internal.ads.a.v("subtext=", Internal.sanitize(this.subtext), arrayList);
        InfoStyle infoStyle = this.style;
        if (infoStyle != null) {
            arrayList.add("style=" + infoStyle);
        }
        if (!this.offer_logos.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offer_logos=", arrayList, this.offer_logos);
        }
        InfoStyle infoStyle2 = this.subtext_style;
        if (infoStyle2 != null) {
            arrayList.add("subtext_style=" + infoStyle2);
        }
        return CollectionsKt.b0(arrayList, ", ", "StackedWidgetOfferPresentationV2{", "}", null, 56);
    }

    public StackedWidgetOfferPresentationV2() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public StackedWidgetOfferPresentationV2(@NotNull String str, @NotNull String str2, @NotNull String str3, InfoStyle infoStyle, @NotNull List<StackedWidgetLogoCtx> list, InfoStyle infoStyle2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.subtitle = str2;
        this.subtext = str3;
        this.style = infoStyle;
        this.subtext_style = infoStyle2;
        this.offer_logos = Internal.immutableCopyOf("offer_logos", list);
    }
}
