package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BK\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RatingHalfCardInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", EntityTileTextContainer.TITLE, "subtitle", "", "max_rating", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "submit_cta", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/StylizedText;Lcom/swiggy/gandalf/widgets/v2/StylizedText;ILcom/swiggy/gandalf/widgets/v2/Cta;Lcom/swiggy/gandalf/widgets/v2/Analytics;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getTitle", "()Lcom/swiggy/gandalf/widgets/v2/StylizedText;", "getSubtitle", "I", "getMax_rating", "()I", "Lcom/swiggy/gandalf/widgets/v2/Cta;", "getSubmit_cta", "()Lcom/swiggy/gandalf/widgets/v2/Cta;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RatingHalfCardInfo extends Message {

    @NotNull
    public static final ProtoAdapter<RatingHalfCardInfo> ADAPTER = new kj(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RatingHalfCardInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.RatingHalfCardInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/rating_half_card_info.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", jsonName = "maxRating", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int max_rating;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Cta#ADAPTER", jsonName = "submitCta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    private final Cta submit_cta;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final StylizedText subtitle;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.StylizedText#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final StylizedText title;

    public /* synthetic */ RatingHalfCardInfo(StylizedText stylizedText, StylizedText stylizedText2, int i2, Cta cta, Analytics analytics, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : stylizedText, (i3 & 2) != 0 ? null : stylizedText2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : cta, (i3 & 16) != 0 ? null : analytics, (i3 & 32) != 0 ? ByteString.f88811d : byteString);
    }

    public static RatingHalfCardInfo a(RatingHalfCardInfo ratingHalfCardInfo, StylizedText stylizedText, StylizedText stylizedText2, Cta cta, Analytics analytics, ByteString byteString) {
        int i2 = ratingHalfCardInfo.max_rating;
        ratingHalfCardInfo.getClass();
        return new RatingHalfCardInfo(stylizedText, stylizedText2, i2, cta, analytics, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RatingHalfCardInfo)) {
            return false;
        }
        RatingHalfCardInfo ratingHalfCardInfo = (RatingHalfCardInfo) obj;
        return Intrinsics.e(unknownFields(), ratingHalfCardInfo.unknownFields()) && Intrinsics.e(this.title, ratingHalfCardInfo.title) && Intrinsics.e(this.subtitle, ratingHalfCardInfo.subtitle) && this.max_rating == ratingHalfCardInfo.max_rating && Intrinsics.e(this.submit_cta, ratingHalfCardInfo.submit_cta) && Intrinsics.e(this.analytics, ratingHalfCardInfo.analytics);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    public final int getMax_rating() {
        return this.max_rating;
    }

    public final Cta getSubmit_cta() {
        return this.submit_cta;
    }

    public final StylizedText getSubtitle() {
        return this.subtitle;
    }

    public final StylizedText getTitle() {
        return this.title;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        StylizedText stylizedText = this.title;
        int iHashCode2 = (iHashCode + (stylizedText != null ? stylizedText.hashCode() : 0)) * 37;
        StylizedText stylizedText2 = this.subtitle;
        int iB = androidx.camera.camera2.internal.l.b(this.max_rating, (iHashCode2 + (stylizedText2 != null ? stylizedText2.hashCode() : 0)) * 37, 37);
        Cta cta = this.submit_cta;
        int iHashCode3 = (iB + (cta != null ? cta.hashCode() : 0)) * 37;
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
        StylizedText stylizedText = this.title;
        if (stylizedText != null) {
            com.google.android.gms.internal.ads.a.u("title=", stylizedText, arrayList);
        }
        StylizedText stylizedText2 = this.subtitle;
        if (stylizedText2 != null) {
            com.google.android.gms.internal.ads.a.u("subtitle=", stylizedText2, arrayList);
        }
        com.appsflyer.internal.k.q(this.max_rating, "max_rating=", arrayList);
        Cta cta = this.submit_cta;
        if (cta != null) {
            com.appsflyer.internal.k.u("submit_cta=", cta, arrayList);
        }
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        return CollectionsKt.b0(arrayList, ", ", "RatingHalfCardInfo{", "}", null, 56);
    }

    public RatingHalfCardInfo() {
        this(null, null, 0, null, null, null, 63, null);
    }

    public RatingHalfCardInfo(StylizedText stylizedText, StylizedText stylizedText2, int i2, Cta cta, Analytics analytics, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = stylizedText;
        this.subtitle = stylizedText2;
        this.max_rating = i2;
        this.submit_cta = cta;
        this.analytics = analytics;
    }
}
