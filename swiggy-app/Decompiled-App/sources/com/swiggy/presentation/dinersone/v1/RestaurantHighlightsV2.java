package com.swiggy.presentation.dinersone.v1;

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
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B3\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantHighlightsV2;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "logo", "", EntityTileTextContainer.TITLE, "Lcom/swiggy/gandalf/widgets/v2/InfoStyle;", ComposeSessionReplayConstants.CSS.STYLE, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/dinersone/v1/LogoCtx;Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/InfoStyle;Lokio/ByteString;)V", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "getLogo", "()Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/InfoStyle;", "getStyle", "()Lcom/swiggy/gandalf/widgets/v2/InfoStyle;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RestaurantHighlightsV2 extends Message {

    @NotNull
    public static final ProtoAdapter<RestaurantHighlightsV2> ADAPTER = new w2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RestaurantHighlightsV2.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.RestaurantHighlightsV2", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.LogoCtx#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final LogoCtx logo;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.InfoStyle#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final InfoStyle style;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String title;

    public /* synthetic */ RestaurantHighlightsV2(LogoCtx logoCtx, String str, InfoStyle infoStyle, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : logoCtx, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? null : infoStyle, (i2 & 8) != 0 ? ByteString.f88811d : byteString);
    }

    public static RestaurantHighlightsV2 a(RestaurantHighlightsV2 restaurantHighlightsV2, LogoCtx logoCtx, InfoStyle infoStyle, ByteString byteString) {
        String str = restaurantHighlightsV2.title;
        restaurantHighlightsV2.getClass();
        return new RestaurantHighlightsV2(logoCtx, str, infoStyle, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RestaurantHighlightsV2)) {
            return false;
        }
        RestaurantHighlightsV2 restaurantHighlightsV2 = (RestaurantHighlightsV2) obj;
        return Intrinsics.e(unknownFields(), restaurantHighlightsV2.unknownFields()) && Intrinsics.e(this.logo, restaurantHighlightsV2.logo) && Intrinsics.e(this.title, restaurantHighlightsV2.title) && Intrinsics.e(this.style, restaurantHighlightsV2.style);
    }

    public final LogoCtx getLogo() {
        return this.logo;
    }

    public final InfoStyle getStyle() {
        return this.style;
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
        int iHashCode = unknownFields().hashCode() * 37;
        LogoCtx logoCtx = this.logo;
        int iB = defpackage.w.b((iHashCode + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37, 37, this.title);
        InfoStyle infoStyle = this.style;
        int iHashCode2 = iB + (infoStyle != null ? infoStyle.hashCode() : 0);
        this.hashCode = iHashCode2;
        return iHashCode2;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        LogoCtx logoCtx = this.logo;
        if (logoCtx != null) {
            arrayList.add("logo=" + logoCtx);
        }
        com.google.android.gms.internal.ads.a.v("title=", Internal.sanitize(this.title), arrayList);
        InfoStyle infoStyle = this.style;
        if (infoStyle != null) {
            arrayList.add("style=" + infoStyle);
        }
        return CollectionsKt.b0(arrayList, ", ", "RestaurantHighlightsV2{", "}", null, 56);
    }

    public RestaurantHighlightsV2() {
        this(null, null, null, null, 15, null);
    }

    public RestaurantHighlightsV2(LogoCtx logoCtx, @NotNull String str, InfoStyle infoStyle, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.logo = logoCtx;
        this.title = str;
        this.style = infoStyle;
    }
}
