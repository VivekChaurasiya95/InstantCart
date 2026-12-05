package com.swiggy.im.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient;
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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012R\u001c\u0010\n\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u001b\u0010\u0012¨\u0006\u001c"}, d2 = {"Lcom/swiggy/im/v1/OverviewCard;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "analytics", "background_image", "Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "title_gradient", "footer_title", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Analytics;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;Ljava/lang/String;Lokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getDescription", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getAnalytics", "()Lcom/swiggy/gandalf/widgets/v2/Analytics;", "getBackground_image", "Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "getTitle_gradient", "()Lcom/swiggy/gandalf/widgets/v2/LeftToRightLinearGradient;", "getFooter_title", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OverviewCard extends Message {

    @NotNull
    public static final ProtoAdapter<OverviewCard> ADAPTER = new n3(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OverviewCard.class), "type.googleapis.com/swiggy.im.v1.OverviewCard", Syntax.PROTO_3, null, "swiggy/im/v1/overview_card.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Analytics#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final Analytics analytics;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundImage", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String background_image;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "footerTitle", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String footer_title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String title;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.LeftToRightLinearGradient#ADAPTER", jsonName = "titleGradient", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    private final LeftToRightLinearGradient title_gradient;

    public /* synthetic */ OverviewCard(String str, String str2, Analytics analytics, String str3, LeftToRightLinearGradient leftToRightLinearGradient, String str4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : analytics, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? null : leftToRightLinearGradient, (i2 & 32) != 0 ? "" : str4, (i2 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static OverviewCard a(OverviewCard overviewCard, Analytics analytics, LeftToRightLinearGradient leftToRightLinearGradient, ByteString byteString) {
        String str = overviewCard.title;
        String str2 = overviewCard.description;
        String str3 = overviewCard.background_image;
        String str4 = overviewCard.footer_title;
        overviewCard.getClass();
        return new OverviewCard(str, str2, analytics, str3, leftToRightLinearGradient, str4, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OverviewCard)) {
            return false;
        }
        OverviewCard overviewCard = (OverviewCard) obj;
        return Intrinsics.e(unknownFields(), overviewCard.unknownFields()) && Intrinsics.e(this.title, overviewCard.title) && Intrinsics.e(this.description, overviewCard.description) && Intrinsics.e(this.analytics, overviewCard.analytics) && Intrinsics.e(this.background_image, overviewCard.background_image) && Intrinsics.e(this.title_gradient, overviewCard.title_gradient) && Intrinsics.e(this.footer_title, overviewCard.footer_title);
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    @NotNull
    public final String getBackground_image() {
        return this.background_image;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getFooter_title() {
        return this.footer_title;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final LeftToRightLinearGradient getTitle_gradient() {
        return this.title_gradient;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.description);
        Analytics analytics = this.analytics;
        int iB2 = defpackage.w.b((iB + (analytics != null ? analytics.hashCode() : 0)) * 37, 37, this.background_image);
        LeftToRightLinearGradient leftToRightLinearGradient = this.title_gradient;
        int iHashCode = this.footer_title.hashCode() + ((iB2 + (leftToRightLinearGradient != null ? leftToRightLinearGradient.hashCode() : 0)) * 37);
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
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        Analytics analytics = this.analytics;
        if (analytics != null) {
            com.google.android.gms.internal.ads.a.r("analytics=", analytics, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("background_image=", Internal.sanitize(this.background_image), arrayList);
        LeftToRightLinearGradient leftToRightLinearGradient = this.title_gradient;
        if (leftToRightLinearGradient != null) {
            arrayList.add("title_gradient=" + leftToRightLinearGradient);
        }
        com.google.android.gms.internal.ads.a.v("footer_title=", Internal.sanitize(this.footer_title), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OverviewCard{", "}", null, 56);
    }

    public OverviewCard() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public OverviewCard(@NotNull String str, @NotNull String str2, Analytics analytics, @NotNull String str3, LeftToRightLinearGradient leftToRightLinearGradient, @NotNull String str4, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.description = str2;
        this.analytics = analytics;
        this.background_image = str3;
        this.title_gradient = leftToRightLinearGradient;
        this.footer_title = str4;
    }
}
