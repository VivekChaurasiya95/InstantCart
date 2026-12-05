package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B)\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/presentation/food/v2/LootMetaInfo;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/presentation/food/v2/PreorderMeta;", "preorder_meta", "Lcom/swiggy/presentation/food/v2/LootMetaInfo$Offer;", "offer", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/presentation/food/v2/PreorderMeta;Lcom/swiggy/presentation/food/v2/LootMetaInfo$Offer;Lokio/ByteString;)V", "Lcom/swiggy/presentation/food/v2/PreorderMeta;", "getPreorder_meta", "()Lcom/swiggy/presentation/food/v2/PreorderMeta;", "Lcom/swiggy/presentation/food/v2/LootMetaInfo$Offer;", "getOffer", "()Lcom/swiggy/presentation/food/v2/LootMetaInfo$Offer;", "Offer", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LootMetaInfo extends Message {

    @NotNull
    public static final ProtoAdapter<LootMetaInfo> ADAPTER = new i6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(LootMetaInfo.class), "type.googleapis.com/swiggy.presentation.food.v2.LootMetaInfo", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.LootMetaInfo$Offer#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Offer offer;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PreorderMeta#ADAPTER", jsonName = "preorderMeta", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    private final PreorderMeta preorder_meta;

    public /* synthetic */ LootMetaInfo(PreorderMeta preorderMeta, Offer offer, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : preorderMeta, (i2 & 2) != 0 ? null : offer, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LootMetaInfo)) {
            return false;
        }
        LootMetaInfo lootMetaInfo = (LootMetaInfo) obj;
        return Intrinsics.e(unknownFields(), lootMetaInfo.unknownFields()) && Intrinsics.e(this.preorder_meta, lootMetaInfo.preorder_meta) && Intrinsics.e(this.offer, lootMetaInfo.offer);
    }

    public final Offer getOffer() {
        return this.offer;
    }

    public final PreorderMeta getPreorder_meta() {
        return this.preorder_meta;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = unknownFields().hashCode() * 37;
        PreorderMeta preorderMeta = this.preorder_meta;
        int iHashCode2 = (iHashCode + (preorderMeta != null ? preorderMeta.hashCode() : 0)) * 37;
        Offer offer = this.offer;
        int iHashCode3 = iHashCode2 + (offer != null ? offer.hashCode() : 0);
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
        PreorderMeta preorderMeta = this.preorder_meta;
        if (preorderMeta != null) {
            arrayList.add("preorder_meta=" + preorderMeta);
        }
        Offer offer = this.offer;
        if (offer != null) {
            arrayList.add("offer=" + offer);
        }
        return CollectionsKt.b0(arrayList, ", ", "LootMetaInfo{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/food/v2/LootMetaInfo$Offer;", "Lcom/squareup/wire/Message;", "", "", "callout", "", "booking_end_time", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;JLokio/ByteString;)V", "Ljava/lang/String;", "getCallout", "()Ljava/lang/String;", "J", "getBooking_end_time", "()J", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Offer extends Message {

        @NotNull
        public static final ProtoAdapter<Offer> ADAPTER = new j6(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Offer.class), "type.googleapis.com/swiggy.presentation.food.v2.LootMetaInfo.Offer", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "bookingEndTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final long booking_end_time;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String callout;

        public /* synthetic */ Offer(String str, long j2, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
        }

        public static Offer a(Offer offer, ByteString byteString) {
            String str = offer.callout;
            long j2 = offer.booking_end_time;
            offer.getClass();
            return new Offer(str, j2, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Offer)) {
                return false;
            }
            Offer offer = (Offer) obj;
            return Intrinsics.e(unknownFields(), offer.unknownFields()) && Intrinsics.e(this.callout, offer.callout) && this.booking_end_time == offer.booking_end_time;
        }

        public final long getBooking_end_time() {
            return this.booking_end_time;
        }

        @NotNull
        public final String getCallout() {
            return this.callout;
        }

        public final int hashCode() {
            int i2 = this.hashCode;
            if (i2 != 0) {
                return i2;
            }
            int iHashCode = Long.hashCode(this.booking_end_time) + defpackage.w.b(unknownFields().hashCode() * 37, 37, this.callout);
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
            com.google.android.gms.internal.ads.a.v("callout=", Internal.sanitize(this.callout), arrayList);
            com.google.android.gms.internal.ads.a.o(this.booking_end_time, "booking_end_time=", arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Offer{", "}", null, 56);
        }

        public Offer() {
            this(null, 0L, null, 7, null);
        }

        public Offer(@NotNull String str, long j2, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.callout = str;
            this.booking_end_time = j2;
        }
    }

    public LootMetaInfo() {
        this(null, null, null, 7, null);
    }

    public LootMetaInfo(PreorderMeta preorderMeta, Offer offer, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.preorder_meta = preorderMeta;
        this.offer = offer;
    }
}
