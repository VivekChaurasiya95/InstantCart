package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BM\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u001a\u0004\b\u0004\u0010\u0012R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015¨\u0006\u001e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RatingInfo;", "Lcom/squareup/wire/Message;", "", "", "is_rating_applicable", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "", "rating", "rating_text", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "star_icon", "asset_id", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/lang/String;ILjava/lang/String;Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;Ljava/lang/String;Lokio/ByteString;)V", "Z", "()Z", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "I", "getRating", "()I", "getRating_text", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "getStar_icon", "()Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "getAsset_id", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RatingInfo extends Message {

    @NotNull
    public static final ProtoAdapter<RatingInfo> ADAPTER = new lj(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(RatingInfo.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.RatingInfo", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/order_details.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "assetId", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 5, tag = 6)
    @NotNull
    private final String asset_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "isRatingApplicable", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean is_rating_applicable;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    private final int rating;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "ratingText", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String rating_text;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.PastOrderIconEnum#ADAPTER", jsonName = "starIcon", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 4, tag = 5)
    @NotNull
    private final PastOrderIconEnum star_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String text;

    public /* synthetic */ RatingInfo(boolean z, String str, int i2, String str2, PastOrderIconEnum pastOrderIconEnum, String str3, ByteString byteString, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? PastOrderIconEnum.PAST_ORDER_ICON_ENUM_INVALID.INSTANCE : pastOrderIconEnum, (i3 & 32) != 0 ? "" : str3, (i3 & 64) != 0 ? ByteString.f88811d : byteString);
    }

    public static RatingInfo a(RatingInfo ratingInfo, ByteString byteString) {
        boolean z = ratingInfo.is_rating_applicable;
        String str = ratingInfo.text;
        int i2 = ratingInfo.rating;
        String str2 = ratingInfo.rating_text;
        PastOrderIconEnum pastOrderIconEnum = ratingInfo.star_icon;
        String str3 = ratingInfo.asset_id;
        ratingInfo.getClass();
        return new RatingInfo(z, str, i2, str2, pastOrderIconEnum, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RatingInfo)) {
            return false;
        }
        RatingInfo ratingInfo = (RatingInfo) obj;
        return Intrinsics.e(unknownFields(), ratingInfo.unknownFields()) && this.is_rating_applicable == ratingInfo.is_rating_applicable && Intrinsics.e(this.text, ratingInfo.text) && this.rating == ratingInfo.rating && Intrinsics.e(this.rating_text, ratingInfo.rating_text) && Intrinsics.e(this.star_icon, ratingInfo.star_icon) && Intrinsics.e(this.asset_id, ratingInfo.asset_id);
    }

    @NotNull
    public final String getAsset_id() {
        return this.asset_id;
    }

    public final int getRating() {
        return this.rating;
    }

    @NotNull
    public final String getRating_text() {
        return this.rating_text;
    }

    @NotNull
    public final PastOrderIconEnum getStar_icon() {
        return this.star_icon;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.asset_id.hashCode() + ((this.star_icon.hashCode() + defpackage.w.b(androidx.camera.camera2.internal.l.b(this.rating, defpackage.w.b(defpackage.w.c(unknownFields().hashCode() * 37, 37, this.is_rating_applicable), 37, this.text), 37), 37, this.rating_text)) * 37);
        this.hashCode = iHashCode;
        return iHashCode;
    }

    /* JADX INFO: renamed from: is_rating_applicable, reason: from getter */
    public final boolean getIs_rating_applicable() {
        return this.is_rating_applicable;
    }

    @Override // com.squareup.wire.Message
    public final /* synthetic */ Message.Builder newBuilder() {
        throw new AssertionError("Builders are deprecated and only available in a javaInterop build; see https://square.github.io/wire/wire_compiler/#kotlin");
    }

    @Override // com.squareup.wire.Message
    public final String toString() {
        ArrayList arrayList = new ArrayList();
        com.appsflyer.internal.k.y("is_rating_applicable=", arrayList, this.is_rating_applicable);
        com.google.android.gms.internal.ads.a.v("text=", Internal.sanitize(this.text), arrayList);
        com.appsflyer.internal.k.q(this.rating, "rating=", arrayList);
        com.google.android.gms.internal.ads.a.v("rating_text=", Internal.sanitize(this.rating_text), arrayList);
        arrayList.add("star_icon=" + this.star_icon);
        com.google.android.gms.internal.ads.a.v("asset_id=", Internal.sanitize(this.asset_id), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "RatingInfo{", "}", null, 56);
    }

    public RatingInfo() {
        this(false, null, 0, null, null, null, null, 127, null);
    }

    public RatingInfo(boolean z, @NotNull String str, int i2, @NotNull String str2, @NotNull PastOrderIconEnum pastOrderIconEnum, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_rating_applicable = z;
        this.text = str;
        this.rating = i2;
        this.rating_text = str2;
        this.star_icon = pastOrderIconEnum;
        this.asset_id = str3;
    }
}
