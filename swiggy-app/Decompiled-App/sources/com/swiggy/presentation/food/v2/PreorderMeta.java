package com.swiggy.presentation.food.v2;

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
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/presentation/food/v2/PreorderMeta;", "Lcom/squareup/wire/Message;", "", "", "type", "Lcom/swiggy/presentation/food/v2/PreorderMeta$Delivery;", "delivery", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;Lcom/swiggy/presentation/food/v2/PreorderMeta$Delivery;Lokio/ByteString;)V", "Ljava/lang/String;", "getType", "()Ljava/lang/String;", "Lcom/swiggy/presentation/food/v2/PreorderMeta$Delivery;", "getDelivery", "()Lcom/swiggy/presentation/food/v2/PreorderMeta$Delivery;", "Delivery", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PreorderMeta extends Message {

    @NotNull
    public static final ProtoAdapter<PreorderMeta> ADAPTER = new w8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(PreorderMeta.class), "type.googleapis.com/swiggy.presentation.food.v2.PreorderMeta", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.presentation.food.v2.PreorderMeta$Delivery#ADAPTER", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
    private final Delivery delivery;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final String type;

    public /* synthetic */ PreorderMeta(String str, Delivery delivery, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : delivery, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static PreorderMeta a(PreorderMeta preorderMeta, Delivery delivery, ByteString byteString) {
        String str = preorderMeta.type;
        preorderMeta.getClass();
        return new PreorderMeta(str, delivery, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PreorderMeta)) {
            return false;
        }
        PreorderMeta preorderMeta = (PreorderMeta) obj;
        return Intrinsics.e(unknownFields(), preorderMeta.unknownFields()) && Intrinsics.e(this.type, preorderMeta.type) && Intrinsics.e(this.delivery, preorderMeta.delivery);
    }

    public final Delivery getDelivery() {
        return this.delivery;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iB = defpackage.w.b(unknownFields().hashCode() * 37, 37, this.type);
        Delivery delivery = this.delivery;
        int iHashCode = iB + (delivery != null ? delivery.hashCode() : 0);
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
        com.google.android.gms.internal.ads.a.v("type=", Internal.sanitize(this.type), arrayList);
        Delivery delivery = this.delivery;
        if (delivery != null) {
            arrayList.add("delivery=" + delivery);
        }
        return CollectionsKt.b0(arrayList, ", ", "PreorderMeta{", "}", null, 56);
    }

    public PreorderMeta() {
        this(null, null, null, 7, null);
    }

    public PreorderMeta(@NotNull String str, Delivery delivery, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.delivery = delivery;
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B9\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012R\u001a\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/swiggy/presentation/food/v2/PreorderMeta$Delivery;", "Lcom/squareup/wire/Message;", "", "", EntityTileTextContainer.TITLE, "", "start_time", "end_time", "offset_time", "Lokio/ByteString;", "unknownFields", "<init>", "(Ljava/lang/String;JJJLokio/ByteString;)V", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "J", "getStart_time", "()J", "getEnd_time", "getOffset_time", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Delivery extends Message {

        @NotNull
        public static final ProtoAdapter<Delivery> ADAPTER = new x8(FieldEncoding.LENGTH_DELIMITED, kotlin.jvm.internal.q.a(Delivery.class), "type.googleapis.com/swiggy.presentation.food.v2.PreorderMeta.Delivery", Syntax.PROTO_3, null, "swiggy/presentation/food/v2/dish.proto");
        private static final long serialVersionUID = 0;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "endTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 2, tag = 3)
        private final long end_time;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "offsetTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 3, tag = 4)
        private final long offset_time;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", jsonName = "startTime", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 1, tag = 2)
        private final long start_time;

        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
        @NotNull
        private final String title;

        public /* synthetic */ Delivery(String str, long j2, long j3, long j4, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? 0L : j2, (i2 & 4) != 0 ? 0L : j3, (i2 & 8) != 0 ? 0L : j4, (i2 & 16) != 0 ? ByteString.f88811d : byteString);
        }

        public static Delivery a(Delivery delivery, ByteString byteString) {
            String str = delivery.title;
            long j2 = delivery.start_time;
            long j3 = delivery.end_time;
            long j4 = delivery.offset_time;
            delivery.getClass();
            return new Delivery(str, j2, j3, j4, byteString);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Delivery)) {
                return false;
            }
            Delivery delivery = (Delivery) obj;
            return Intrinsics.e(unknownFields(), delivery.unknownFields()) && Intrinsics.e(this.title, delivery.title) && this.start_time == delivery.start_time && this.end_time == delivery.end_time && this.offset_time == delivery.offset_time;
        }

        public final long getEnd_time() {
            return this.end_time;
        }

        public final long getOffset_time() {
            return this.offset_time;
        }

        public final long getStart_time() {
            return this.start_time;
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
            int iHashCode = Long.hashCode(this.offset_time) + androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.c(defpackage.w.b(unknownFields().hashCode() * 37, 37, this.title), 37, this.start_time), 37, this.end_time);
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
            com.google.android.gms.internal.ads.a.o(this.start_time, "start_time=", arrayList);
            com.google.android.gms.internal.ads.a.o(this.end_time, "end_time=", arrayList);
            com.google.android.gms.internal.ads.a.o(this.offset_time, "offset_time=", arrayList);
            return CollectionsKt.b0(arrayList, ", ", "Delivery{", "}", null, 56);
        }

        public Delivery() {
            this(null, 0L, 0L, 0L, null, 31, null);
        }

        public Delivery(@NotNull String str, long j2, long j3, long j4, @NotNull ByteString byteString) {
            super(ADAPTER, byteString);
            this.title = str;
            this.start_time = j2;
            this.end_time = j3;
            this.offset_time = j4;
        }
    }
}
