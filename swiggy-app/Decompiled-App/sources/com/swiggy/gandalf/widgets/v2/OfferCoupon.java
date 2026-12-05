package com.swiggy.gandalf.widgets.v2;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B;\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/OfferCoupon;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "code", "", "background_color", "logo", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/gandalf/widgets/v2/TextInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lokio/ByteString;)V", "Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "getCode", "()Lcom/swiggy/gandalf/widgets/v2/TextInfo;", "Ljava/lang/String;", "getBackground_color", "()Ljava/lang/String;", "getLogo", "getDescription", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferCoupon extends Message {

    @NotNull
    public static final ProtoAdapter<OfferCoupon> ADAPTER = new fg(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OfferCoupon.class), "type.googleapis.com/swiggy.gandalf.widgets.v2.OfferCoupon", Syntax.PROTO_3, null, "swiggy/gandalf/widgets/v2/ticket_listing.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", jsonName = "backgroundColor", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    @NotNull
    private final String background_color;

    @WireField(adapter = "com.swiggy.gandalf.widgets.v2.TextInfo#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final TextInfo code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String logo;

    public /* synthetic */ OfferCoupon(TextInfo textInfo, String str, String str2, String str3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : textInfo, (i2 & 2) != 0 ? "" : str, (i2 & 4) != 0 ? "" : str2, (i2 & 8) != 0 ? "" : str3, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferCoupon a(OfferCoupon offerCoupon, TextInfo textInfo, ByteString byteString) {
        String str = offerCoupon.background_color;
        String str2 = offerCoupon.logo;
        String str3 = offerCoupon.description;
        offerCoupon.getClass();
        return new OfferCoupon(textInfo, str, str2, str3, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferCoupon)) {
            return false;
        }
        OfferCoupon offerCoupon = (OfferCoupon) obj;
        return Intrinsics.e(unknownFields(), offerCoupon.unknownFields()) && Intrinsics.e(this.code, offerCoupon.code) && Intrinsics.e(this.background_color, offerCoupon.background_color) && Intrinsics.e(this.logo, offerCoupon.logo) && Intrinsics.e(this.description, offerCoupon.description);
    }

    @NotNull
    public final String getBackground_color() {
        return this.background_color;
    }

    public final TextInfo getCode() {
        return this.code;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final String getLogo() {
        return this.logo;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        TextInfo textInfo = this.code;
        int iHashCode2 = this.description.hashCode() + defpackage.w.b(defpackage.w.b((iHashCode + (textInfo != null ? textInfo.hashCode() : 0)) * 37, 37, this.background_color), 37, this.logo);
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
        TextInfo textInfo = this.code;
        if (textInfo != null) {
            h.z("code=", textInfo, arrayList);
        }
        com.google.android.gms.internal.ads.a.v("background_color=", Internal.sanitize(this.background_color), arrayList);
        com.google.android.gms.internal.ads.a.v("logo=", Internal.sanitize(this.logo), arrayList);
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        return CollectionsKt.b0(arrayList, ", ", "OfferCoupon{", "}", null, 56);
    }

    public OfferCoupon() {
        this(null, null, null, null, null, 31, null);
    }

    public OfferCoupon(TextInfo textInfo, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.code = textInfo;
        this.background_color = str;
        this.logo = str2;
        this.description = str3;
    }
}
