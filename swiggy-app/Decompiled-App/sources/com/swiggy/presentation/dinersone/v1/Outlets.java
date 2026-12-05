package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.swiggy.gandalf.widgets.v2.Rating;
import com.swiggy.gandalf.widgets.v2.RichText;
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
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Outlets;", "Lcom/squareup/wire/Message;", "", "", "has_multiple_outlets", "", "Lcom/swiggy/presentation/dinersone/v1/Outlets$OutletInfo;", "outlets", "Lokio/ByteString;", "unknownFields", "<init>", "(ZLjava/util/List;Lokio/ByteString;)V", "Z", "getHas_multiple_outlets", "()Z", "Ljava/util/List;", "getOutlets", "()Ljava/util/List;", "OutletInfo", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class Outlets extends Message {

    @NotNull
    public static final ProtoAdapter<Outlets> ADAPTER = new g2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Outlets.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.Outlets", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", jsonName = "hasMultipleOutlets", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final boolean has_multiple_outlets;

    @WireField(adapter = "com.swiggy.presentation.dinersone.v1.Outlets$OutletInfo#ADAPTER", label = WireField.Label.REPEATED, schemaIndex = 1, tag = 2)
    @NotNull
    private final List<OutletInfo> outlets;

    public Outlets(boolean z, List list, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? EmptyList.f87280a : list, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static Outlets a(Outlets outlets, List list, ByteString byteString) {
        boolean z = outlets.has_multiple_outlets;
        outlets.getClass();
        return new Outlets(z, list, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Outlets)) {
            return false;
        }
        Outlets outlets = (Outlets) obj;
        return Intrinsics.e(unknownFields(), outlets.unknownFields()) && this.has_multiple_outlets == outlets.has_multiple_outlets && Intrinsics.e(this.outlets, outlets.outlets);
    }

    public final boolean getHas_multiple_outlets() {
        return this.has_multiple_outlets;
    }

    @NotNull
    public final List<OutletInfo> getOutlets() {
        return this.outlets;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = this.outlets.hashCode() + defpackage.w.c(unknownFields().hashCode() * 37, 37, this.has_multiple_outlets);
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
        com.appsflyer.internal.k.y("has_multiple_outlets=", arrayList, this.has_multiple_outlets);
        if (!this.outlets.isEmpty()) {
            com.google.android.gms.internal.ads.a.w("outlets=", arrayList, this.outlets);
        }
        return CollectionsKt.b0(arrayList, ", ", "Outlets{", "}", null, 56);
    }

    public Outlets(boolean z, @NotNull List<OutletInfo> list, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.has_multiple_outlets = z;
        this.outlets = Internal.immutableCopyOf("outlets", list);
    }

    public Outlets() {
        this(false, null, null, 7, null);
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001BC\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/Outlets$OutletInfo;", "Lcom/squareup/wire/Message;", "", "", "address", "Lcom/swiggy/gandalf/widgets/v2/Rating;", "ratings_info", "", "Lcom/swiggy/gandalf/widgets/v2/RichText;", "info_list", "Lcom/swiggy/presentation/dinersone/v1/OfferInfoV3;", "offer_info", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/gandalf/widgets/v2/Rating;Ljava/util/List;Lcom/swiggy/presentation/dinersone/v1/OfferInfoV3;Lokio/ByteString;)V", "Ljava/lang/String;", "getAddress", "()Ljava/lang/String;", "Lcom/swiggy/gandalf/widgets/v2/Rating;", "getRatings_info", "()Lcom/swiggy/gandalf/widgets/v2/Rating;", "Lcom/swiggy/presentation/dinersone/v1/OfferInfoV3;", "getOffer_info", "()Lcom/swiggy/presentation/dinersone/v1/OfferInfoV3;", "Ljava/util/List;", "getInfo_list", "()Ljava/util/List;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class OutletInfo extends Message {

        @NotNull
        public static final ProtoAdapter<OutletInfo> ADAPTER = new h2(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(OutletInfo.class), "type.googleapis.com/swiggy.presentation.dinersone.v1.Outlets.OutletInfo", Syntax.PROTO_3, null, "swiggy/presentation/dinersone/v1/dinersone.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String address;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.RichText#ADAPTER", jsonName = "infoList", label = WireField.Label.REPEATED, schemaIndex = 2, tag = 3)
        @NotNull
        private final List<RichText> info_list;

        @WireField(adapter = "com.swiggy.presentation.dinersone.v1.OfferInfoV3#ADAPTER", jsonName = "offerInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final OfferInfoV3 offer_info;

        @WireField(adapter = "com.swiggy.gandalf.widgets.v2.Rating#ADAPTER", jsonName = "ratingsInfo", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final Rating ratings_info;

        public OutletInfo(String str, Rating rating, List list, OfferInfoV3 offerInfoV3, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : rating, (i2 & 4) != 0 ? EmptyList.f87280a : list, (i2 & 8) != 0 ? null : offerInfoV3, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static OutletInfo a(OutletInfo outletInfo, Rating rating, List list, OfferInfoV3 offerInfoV3, ByteString byteString) {
            String str = outletInfo.address;
            outletInfo.getClass();
            return new OutletInfo(str, rating, list, offerInfoV3, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OutletInfo)) {
                return false;
            }
            OutletInfo outletInfo = (OutletInfo) obj;
            return Intrinsics.e(unknownFields(), outletInfo.unknownFields()) && Intrinsics.e(this.address, outletInfo.address) && Intrinsics.e(this.ratings_info, outletInfo.ratings_info) && Intrinsics.e(this.info_list, outletInfo.info_list) && Intrinsics.e(this.offer_info, outletInfo.offer_info);
        }

        @NotNull
        public final String getAddress() {
            return this.address;
        }

        @NotNull
        public final List<RichText> getInfo_list() {
            return this.info_list;
        }

        public final OfferInfoV3 getOffer_info() {
            return this.offer_info;
        }

        public final Rating getRatings_info() {
            return this.ratings_info;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.address);
            Rating rating = this.ratings_info;
            int iD = androidx.camera.camera2.internal.l.d((iB + (rating != null ? rating.hashCode() : 0)) * 37, 37, this.info_list);
            OfferInfoV3 offerInfoV3 = this.offer_info;
            int iHashCode = iD + (offerInfoV3 != null ? offerInfoV3.hashCode() : 0);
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
            com.google.android.gms.internal.ads.a.v("address=", Internal.sanitize(this.address), arrayList);
            Rating rating = this.ratings_info;
            if (rating != null) {
                arrayList.add("ratings_info=" + rating);
            }
            if (!this.info_list.isEmpty()) {
                com.google.android.gms.internal.ads.a.w("info_list=", arrayList, this.info_list);
            }
            OfferInfoV3 offerInfoV3 = this.offer_info;
            if (offerInfoV3 != null) {
                arrayList.add("offer_info=" + offerInfoV3);
            }
            return CollectionsKt.b0(arrayList, ", ", "OutletInfo{", "}", null, 56);
        }

        public OutletInfo() {
            this(null, null, null, null, null, 31, null);
        }

        public OutletInfo(@NotNull String str, Rating rating, @NotNull List<RichText> list, OfferInfoV3 offerInfoV3, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.address = str;
            this.ratings_info = rating;
            this.offer_info = offerInfoV3;
            this.info_list = Internal.immutableCopyOf("info_list", list);
        }
    }
}
