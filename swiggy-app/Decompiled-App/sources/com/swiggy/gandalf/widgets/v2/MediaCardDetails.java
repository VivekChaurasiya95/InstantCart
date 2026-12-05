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
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BY\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/MediaCardDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "primary_info", "secondary_info", "Lcom/swiggy/gandalf/widgets/v2/Media;", "media", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "cta", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon;", "icon", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lcom/swiggy/gandalf/widgets/v2/Media;Lcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getPrimary_info", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getSecondary_info", "Lcom/swiggy/gandalf/widgets/v2/Media;", "getMedia", "()Lcom/swiggy/gandalf/widgets/v2/Media;", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getCta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon;", "getIcon", "()Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$OverlayIcon;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class MediaCardDetails extends Message {

    @NotNull
    public static final ProtoAdapter<MediaCardDetails> ADAPTER = new qe(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(MediaCardDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.MediaCardDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/media.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    private final Analytics analytics;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard$OverlayIcon#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final ImageInfoLayoutCard.OverlayIcon icon;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Media#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Media media;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "primaryInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo primary_info;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", jsonName = "secondaryInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final TextInfo secondary_info;

    public /* synthetic */ MediaCardDetails(TextInfo textInfo, TextInfo textInfo2, Media media, Cta cta, ImageInfoLayoutCard.OverlayIcon overlayIcon, Analytics analytics, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? null : textInfo2, (i2 & 4) != 0 ? null : media, (i2 & 8) != 0 ? null : cta, (i2 & 16) != 0 ? null : overlayIcon, (i2 & 32) != 0 ? null : analytics, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediaCardDetails)) {
            return false;
        }
        MediaCardDetails mediaCardDetails = (MediaCardDetails) obj;
        return Intrinsics.e(unknownFields(), mediaCardDetails.unknownFields()) && Intrinsics.e(this.primary_info, mediaCardDetails.primary_info) && Intrinsics.e(this.secondary_info, mediaCardDetails.secondary_info) && Intrinsics.e(this.media, mediaCardDetails.media) && Intrinsics.e(this.cta, mediaCardDetails.cta) && Intrinsics.e(this.icon, mediaCardDetails.icon) && Intrinsics.e(this.analytics, mediaCardDetails.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final Cta getCta() {
        return this.cta;
    }

    public final ImageInfoLayoutCard.OverlayIcon getIcon() {
        return this.icon;
    }

    public final Media getMedia() {
        return this.media;
    }

    public final TextInfo getPrimary_info() {
        return this.primary_info;
    }

    public final TextInfo getSecondary_info() {
        return this.secondary_info;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.primary_info;
        int iHashCode2 = (iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.secondary_info;
        int iHashCode3 = (iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0)) * 37;
        Media media = this.media;
        int iHashCode4 = (iHashCode3 + (media != null ? media.hashCode() : 0)) * 37;
        Cta cta = this.cta;
        int iHashCode5 = (iHashCode4 + (cta != null ? cta.hashCode() : 0)) * 37;
        ImageInfoLayoutCard.OverlayIcon overlayIcon = this.icon;
        int iHashCode6 = (iHashCode5 + (overlayIcon != null ? overlayIcon.hashCode() : 0)) * 37;
        Analytics analytics = this.analytics;
        int iHashCode7 = iHashCode6 + (analytics != null ? analytics.hashCode() : 0);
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
        TextInfo textInfo = this.primary_info;
        if (textInfo != null) {
            h.z("primary_info=", textInfo, arrayList);
        }
        TextInfo textInfo2 = this.secondary_info;
        if (textInfo2 != null) {
            h.z("secondary_info=", textInfo2, arrayList);
        }
        Media media = this.media;
        if (media != null) {
            arrayList.add("media=" + media);
        }
        Cta cta = this.cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("cta=", cta, arrayList);
        }
        ImageInfoLayoutCard.OverlayIcon overlayIcon = this.icon;
        if (overlayIcon != null) {
            arrayList.add("icon=" + overlayIcon);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "MediaCardDetails{", "}", null, 56);
    }

    public MediaCardDetails() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public MediaCardDetails(TextInfo textInfo, TextInfo textInfo2, Media media, Cta cta, ImageInfoLayoutCard.OverlayIcon overlayIcon, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.primary_info = textInfo;
        this.secondary_info = textInfo2;
        this.media = media;
        this.cta = cta;
        this.icon = overlayIcon;
        this.analytics = analytics;
    }
}
