package com.swiggy.gandalf.widgets.v2;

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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BY\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/Pathway;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/AssetAttributes;", "asset_attributes", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "selected_asset_background", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "scroll_masthead_background", "Lcom/swiggy/gandalf/widgets/v2/BackgroundElement;", "masthead_background", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/AssetAttributes;Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;Lcom/swiggy/gandalf/widgets/v2/BackgroundElement;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/AssetAttributes;", "getAsset_attributes", "()Lcom/swiggy/gandalf/widgets/v2/AssetAttributes;", "Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "getSelected_asset_background", "()Lcom/swiggy/gandalf/widgets/v2/BackgroundDetails;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "getScroll_masthead_background", "Lcom/swiggy/gandalf/widgets/v2/BackgroundElement;", "getMasthead_background", "()Lcom/swiggy/gandalf/widgets/v2/BackgroundElement;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Pathway extends Message {

    @NotNull
    public static final ProtoAdapter<Pathway> ADAPTER = new mh(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Pathway.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.Pathway", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/pathway.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.AssetAttributes#ADAPTER", jsonName = "assetAttributes", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final AssetAttributes asset_attributes;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundElement#ADAPTER", jsonName = "mastheadBackground", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final BackgroundElement masthead_background;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundDetails#ADAPTER", jsonName = "scrollMastheadBackground", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final BackgroundDetails scroll_masthead_background;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.BackgroundDetails#ADAPTER", jsonName = "selectedAssetBackground", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final BackgroundDetails selected_asset_background;

    public /* synthetic */ Pathway(AssetAttributes assetAttributes, BackgroundDetails backgroundDetails, Analytics analytics, Cta cta, BackgroundDetails backgroundDetails2, BackgroundElement backgroundElement, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : assetAttributes, (i2 & 2) != 0 ? null : backgroundDetails, (i2 & 4) != 0 ? null : analytics, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : backgroundDetails2, (i2 & 32) != 0 ? null : backgroundElement, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Pathway)) {
            return false;
        }
        Pathway pathway = (Pathway) obj;
        return Intrinsics.e(unknownFields(), pathway.unknownFields()) && Intrinsics.e(this.asset_attributes, pathway.asset_attributes) && Intrinsics.e(this.selected_asset_background, pathway.selected_asset_background) && Intrinsics.e(this.analytics, pathway.analytics) && Intrinsics.e(this.cta, pathway.cta) && Intrinsics.e(this.scroll_masthead_background, pathway.scroll_masthead_background) && Intrinsics.e(this.masthead_background, pathway.masthead_background);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final AssetAttributes getAsset_attributes() {
        return this.asset_attributes;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final BackgroundElement getMasthead_background() {
        return this.masthead_background;
    }

    public final BackgroundDetails getScroll_masthead_background() {
        return this.scroll_masthead_background;
    }

    public final BackgroundDetails getSelected_asset_background() {
        return this.selected_asset_background;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        AssetAttributes assetAttributes = this.asset_attributes;
        int iHashCode2 = (iHashCode + (assetAttributes != null ? assetAttributes.hashCode() : 0)) * 37;
        BackgroundDetails backgroundDetails = this.selected_asset_background;
        int iHashCode3 = (iHashCode2 + (backgroundDetails != null ? backgroundDetails.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode4 = (iHashCode3 + (analytics != null ? analytics.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode5 = (iHashCode4 + (cta != null ? cta.hashCode() : 0)) * 37;
        BackgroundDetails backgroundDetails2 = this.scroll_masthead_background;
        int iHashCode6 = (iHashCode5 + (backgroundDetails2 != null ? backgroundDetails2.hashCode() : 0)) * 37;
        BackgroundElement backgroundElement = this.masthead_background;
        int iHashCode7 = iHashCode6 + (backgroundElement != null ? backgroundElement.hashCode() : 0);
        this.hashCode = iHashCode7;
        return iHashCode7;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        AssetAttributes assetAttributes = this.asset_attributes;
        if (assetAttributes != null) {
            arrayList.add("asset_attributes=" + assetAttributes);
        }
        BackgroundDetails backgroundDetails = this.selected_asset_background;
        if (backgroundDetails != null) {
            arrayList.add("selected_asset_background=" + backgroundDetails);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        BackgroundDetails backgroundDetails2 = this.scroll_masthead_background;
        if (backgroundDetails2 != null) {
            arrayList.add("scroll_masthead_background=" + backgroundDetails2);
        }
        BackgroundElement backgroundElement = this.masthead_background;
        if (backgroundElement != null) {
            arrayList.add("masthead_background=" + backgroundElement);
        }
        return CollectionsKt.b0(arrayList, ", ", "Pathway{", "}", null, 56);
    }

    public Pathway() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public Pathway(AssetAttributes assetAttributes, BackgroundDetails backgroundDetails, Analytics analytics, Cta cta, BackgroundDetails backgroundDetails2, BackgroundElement backgroundElement, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.asset_attributes = assetAttributes;
        this.selected_asset_background = backgroundDetails;
        this.analytics = analytics;
        this.cta = cta;
        this.scroll_masthead_background = backgroundDetails2;
        this.masthead_background = backgroundElement;
    }
}
