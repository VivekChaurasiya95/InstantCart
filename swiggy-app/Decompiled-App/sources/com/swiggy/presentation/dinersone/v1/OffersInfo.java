package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.DotScrollBar;
import com.swiggy.gandalf.widgets.v2.Layout;
import com.swiggy.gandalf.widgets.v2.TooltipV2;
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
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/OffersInfo;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "", "Lcom/swiggy/presentation/dinersone/v1/DineoutOffer;", "offers", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;", "dot_scroll_bar", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "auto_scroll_config", "Lcom/swiggy/presentation/dinersone/v1/Nudge;", "nudge", "Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "offer_tooltip", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/util/List;Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;Lcom/swiggy/presentation/dinersone/v1/Nudge;Lcom/swiggy/gandalf/widgets/v2/TooltipV2;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;", "getDot_scroll_bar", "()Lcom/swiggy/gandalf/widgets/v2/DotScrollBar;", "Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "getAuto_scroll_config", "()Lcom/swiggy/gandalf/widgets/v2/Layout$AutoScrollConfig;", "Lcom/swiggy/presentation/dinersone/v1/Nudge;", "getNudge", "()Lcom/swiggy/presentation/dinersone/v1/Nudge;", "Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "getOffer_tooltip", "()Lcom/swiggy/gandalf/widgets/v2/TooltipV2;", "Ljava/util/List;", "getOffers", "()Ljava/util/List;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OffersInfo extends Message {

    @NotNull
    public static final ProtoAdapter<OffersInfo> ADAPTER = new d2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OffersInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.OffersInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/offers_section.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Layout$AutoScrollConfig#ADAPTER", jsonName = "autoScrollConfig", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Layout.AutoScrollConfig auto_scroll_config;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.DotScrollBar#ADAPTER", jsonName = "dotScrollBar", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final DotScrollBar dot_scroll_bar;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Nudge#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Nudge nudge;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TooltipV2#ADAPTER", jsonName = "offerTooltip", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final TooltipV2 offer_tooltip;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.DineoutOffer#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<DineoutOffer> offers;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    public OffersInfo(String str, List list, DotScrollBar dotScrollBar, Layout.AutoScrollConfig autoScrollConfig, Nudge nudge, TooltipV2 tooltipV2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? null : dotScrollBar, (i2 & 8) != 0 ? null : autoScrollConfig, (i2 & 16) != 0 ? null : nudge, (i2 & 32) != 0 ? null : tooltipV2, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static OffersInfo a(OffersInfo offersInfo, List list, DotScrollBar dotScrollBar, Layout.AutoScrollConfig autoScrollConfig, Nudge nudge, TooltipV2 tooltipV2, ByteString byteString) {
        String str = offersInfo.title;
        offersInfo.getClass();
        return new OffersInfo(str, list, dotScrollBar, autoScrollConfig, nudge, tooltipV2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OffersInfo)) {
            return false;
        }
        OffersInfo offersInfo = (OffersInfo) obj;
        return Intrinsics.e(unknownFields(), offersInfo.unknownFields()) && Intrinsics.e(this.title, offersInfo.title) && Intrinsics.e(this.offers, offersInfo.offers) && Intrinsics.e(this.dot_scroll_bar, offersInfo.dot_scroll_bar) && Intrinsics.e(this.auto_scroll_config, offersInfo.auto_scroll_config) && Intrinsics.e(this.nudge, offersInfo.nudge) && Intrinsics.e(this.offer_tooltip, offersInfo.offer_tooltip);
    }

    public final Layout.AutoScrollConfig getAuto_scroll_config() {
        return this.auto_scroll_config;
    }

    public final DotScrollBar getDot_scroll_bar() {
        return this.dot_scroll_bar;
    }

    public final Nudge getNudge() {
        return this.nudge;
    }

    public final TooltipV2 getOffer_tooltip() {
        return this.offer_tooltip;
    }

    @NotNull
    public final List<DineoutOffer> getOffers() {
        return this.offers;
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
        int iD = androidx.camera.camera2.internal.l.d(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.offers);
        DotScrollBar dotScrollBar = this.dot_scroll_bar;
        int iHashCode = (iD + (dotScrollBar != null ? dotScrollBar.hashCode() : 0)) * 37;
        Layout.AutoScrollConfig autoScrollConfig = this.auto_scroll_config;
        int iHashCode2 = (iHashCode + (autoScrollConfig != null ? autoScrollConfig.hashCode() : 0)) * 37;
        Nudge nudge = this.nudge;
        int iHashCode3 = (iHashCode2 + (nudge != null ? nudge.hashCode() : 0)) * 37;
        TooltipV2 tooltipV2 = this.offer_tooltip;
        int iHashCode4 = iHashCode3 + (tooltipV2 != null ? tooltipV2.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        if (!this.offers.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("offers=", arrayList, this.offers);
        }
        DotScrollBar dotScrollBar = this.dot_scroll_bar;
        if (dotScrollBar != null) {
            arrayList.add("dot_scroll_bar=" + dotScrollBar);
        }
        Layout.AutoScrollConfig autoScrollConfig = this.auto_scroll_config;
        if (autoScrollConfig != null) {
            arrayList.add("auto_scroll_config=" + autoScrollConfig);
        }
        Nudge nudge = this.nudge;
        if (nudge != null) {
            arrayList.add("nudge=" + nudge);
        }
        TooltipV2 tooltipV2 = this.offer_tooltip;
        if (tooltipV2 != null) {
            arrayList.add("offer_tooltip=" + tooltipV2);
        }
        return CollectionsKt.b0(arrayList, ", ", "OffersInfo{", "}", null, 56);
    }

    public OffersInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public OffersInfo(@NotNull String str, @NotNull List<DineoutOffer> list, DotScrollBar dotScrollBar, Layout.AutoScrollConfig autoScrollConfig, Nudge nudge, TooltipV2 tooltipV2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.dot_scroll_bar = dotScrollBar;
        this.auto_scroll_config = autoScrollConfig;
        this.nudge = nudge;
        this.offer_tooltip = tooltipV2;
        this.offers = Internal.immutableCopyOf("offers", list);
    }
}
