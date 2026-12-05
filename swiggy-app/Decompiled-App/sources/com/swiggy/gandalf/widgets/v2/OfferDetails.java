package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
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
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B?\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0018"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OfferDetails;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", EntityTileTextContainer.TITLE, "", "image_id", "Lcom/swiggy/gandalf/widgets/v2/ImageStyle;", "image_style", "subtitle", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/ImageStyle;Lcom/swiggy/gandalf/widgets/v2/TextInfo;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Ljava/lang/String;", "getImage_id", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/ImageStyle;", "getImage_style", "()Lcom/swiggy/gandalf/widgets/v2/ImageStyle;", "getSubtitle", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferDetails extends Message {

    @NotNull
    public static final ProtoAdapter<OfferDetails> ADAPTER = new gg(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferDetails.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OfferDetails", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/ticket_listing.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "imageId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String image_id;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.ImageStyle#ADAPTER", jsonName = "imageStyle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final ImageStyle image_style;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final TextInfo subtitle;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo title;

    public /* synthetic */ OfferDetails(TextInfo textInfo, String str, ImageStyle imageStyle, TextInfo textInfo2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : imageStyle, (i2 & 8) != 0 ? null : textInfo2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferDetails a(OfferDetails offerDetails, TextInfo textInfo, ImageStyle imageStyle, TextInfo textInfo2, ByteString byteString) {
        String str = offerDetails.image_id;
        offerDetails.getClass();
        return new OfferDetails(textInfo, str, imageStyle, textInfo2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferDetails)) {
            return false;
        }
        OfferDetails offerDetails = (OfferDetails) obj;
        return Intrinsics.e(unknownFields(), offerDetails.unknownFields()) && Intrinsics.e(this.title, offerDetails.title) && Intrinsics.e(this.image_id, offerDetails.image_id) && Intrinsics.e(this.image_style, offerDetails.image_style) && Intrinsics.e(this.subtitle, offerDetails.subtitle);
    }

    @NotNull
    public final String getImage_id() {
        return this.image_id;
    }

    public final ImageStyle getImage_style() {
        return this.image_style;
    }

    public final TextInfo getSubtitle() {
        return this.subtitle;
    }

    public final TextInfo getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.title;
        int iB = defpackage.w.b((iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.image_id);
        ImageStyle imageStyle = this.image_style;
        int iHashCode2 = (iB + (imageStyle != null ? imageStyle.hashCode() : 0)) * 37;
        TextInfo textInfo2 = this.subtitle;
        int iHashCode3 = iHashCode2 + (textInfo2 != null ? textInfo2.hashCode() : 0);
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
        TextInfo textInfo = this.title;
        if (textInfo != null) {
            h.z("title=", textInfo, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("image_id=", Internal.sanitize(this.image_id), arrayList);
        ImageStyle imageStyle = this.image_style;
        if (imageStyle != null) {
            arrayList.add("image_style=" + imageStyle);
        }
        TextInfo textInfo2 = this.subtitle;
        if (textInfo2 != null) {
            h.z("subtitle=", textInfo2, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "OfferDetails{", "}", null, 56);
    }

    public OfferDetails() {
        this(null, null, null, null, null, 31, null);
    }

    public OfferDetails(TextInfo textInfo, @NotNull String str, ImageStyle imageStyle, TextInfo textInfo2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = textInfo;
        this.image_id = str;
        this.image_style = imageStyle;
        this.subtitle = textInfo2;
    }
}
