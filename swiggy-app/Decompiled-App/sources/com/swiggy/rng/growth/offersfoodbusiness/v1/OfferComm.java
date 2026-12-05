package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import defpackage.w;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B=\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/OfferComm;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "prefix_logo", "suffix_logo", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "header_type_v2", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;Ljava/lang/String;Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;Lokio/ByteString;)V", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "getPrefix_logo", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/LogoCtx;", "getSuffix_logo", "Ljava/lang/String;", "getDescription", "()Ljava/lang/String;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "getHeader_type_v2", "()Lcom/swiggy/rng/growth/offersfoodbusiness/v1/HeaderTypeV2;", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferComm extends Message {

    @NotNull
    public static final ProtoAdapter<OfferComm> ADAPTER = new l(FieldEncoding.LENGTH_DELIMITED, q.a(OfferComm.class), "type.googleapis.com/swiggy.rng.growth.offersfoodbusiness.v1.OfferComm", Syntax.PROTO_3, null, "swiggy/rng/growth/offersfoodbusiness/v1/offers_food_business.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
    @NotNull
    private final String description;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.HeaderTypeV2#ADAPTER", jsonName = "headerTypeV2", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
    @NotNull
    private final HeaderTypeV2 header_type_v2;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx#ADAPTER", jsonName = "prefixLogo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final LogoCtx prefix_logo;

    @WireField(adapter = "com.swiggy.rng.growth.offersfoodbusiness.v1.LogoCtx#ADAPTER", jsonName = "suffixLogo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final LogoCtx suffix_logo;

    public /* synthetic */ OfferComm(LogoCtx logoCtx, LogoCtx logoCtx2, String str, HeaderTypeV2 headerTypeV2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : logoCtx, (i2 & 2) != 0 ? null : logoCtx2, (i2 & 4) != 0 ? "" : str, (i2 & 8) != 0 ? HeaderTypeV2.HEADER_TYPE_V2_INVALID.INSTANCE : headerTypeV2, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
    }

    public static OfferComm a(OfferComm offerComm, LogoCtx logoCtx, LogoCtx logoCtx2, ByteString byteString) {
        String str = offerComm.description;
        HeaderTypeV2 headerTypeV2 = offerComm.header_type_v2;
        offerComm.getClass();
        return new OfferComm(logoCtx, logoCtx2, str, headerTypeV2, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfferComm)) {
            return false;
        }
        OfferComm offerComm = (OfferComm) obj;
        return Intrinsics.e(unknownFields(), offerComm.unknownFields()) && Intrinsics.e(this.prefix_logo, offerComm.prefix_logo) && Intrinsics.e(this.suffix_logo, offerComm.suffix_logo) && Intrinsics.e(this.description, offerComm.description) && Intrinsics.e(this.header_type_v2, offerComm.header_type_v2);
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final HeaderTypeV2 getHeader_type_v2() {
        return this.header_type_v2;
    }

    public final LogoCtx getPrefix_logo() {
        return this.prefix_logo;
    }

    public final LogoCtx getSuffix_logo() {
        return this.suffix_logo;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        LogoCtx logoCtx = this.prefix_logo;
        int iHashCode2 = (iHashCode + (logoCtx != null ? logoCtx.hashCode() : 0)) * 37;
        LogoCtx logoCtx2 = this.suffix_logo;
        int iHashCode3 = this.header_type_v2.hashCode() + w.b((iHashCode2 + (logoCtx2 != null ? logoCtx2.hashCode() : 0)) * 37, 37, this.description);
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
        LogoCtx logoCtx = this.prefix_logo;
        if (logoCtx != null) {
            arrayList.add("prefix_logo=" + logoCtx);
        }
        LogoCtx logoCtx2 = this.suffix_logo;
        if (logoCtx2 != null) {
            arrayList.add("suffix_logo=" + logoCtx2);
        }
        com.google.android.gms.internal.ads.a.v("description=", Internal.sanitize(this.description), arrayList);
        arrayList.add("header_type_v2=" + this.header_type_v2);
        return CollectionsKt.b0(arrayList, ", ", "OfferComm{", "}", null, 56);
    }

    public OfferComm() {
        this(null, null, null, null, null, 31, null);
    }

    public OfferComm(LogoCtx logoCtx, LogoCtx logoCtx2, @NotNull String str, @NotNull HeaderTypeV2 headerTypeV2, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.prefix_logo = logoCtx;
        this.suffix_logo = logoCtx2;
        this.description = str;
        this.header_type_v2 = headerTypeV2;
    }
}
