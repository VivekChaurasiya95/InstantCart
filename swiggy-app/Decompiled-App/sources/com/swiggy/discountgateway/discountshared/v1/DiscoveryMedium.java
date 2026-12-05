package com.swiggy.discountgateway.discountshared.v1;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import okio.ByteString;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0011B'\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium;", "Lcom/squareup/wire/Message;", "", "Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium$Type;", "discovery_medium_type", "Lcom/swiggy/discountgateway/discountshared/v1/ScratchCard;", "scratch_card", "Lokio/ByteString;", "unknownFields", "<init>", "(Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium$Type;Lcom/swiggy/discountgateway/discountshared/v1/ScratchCard;Lokio/ByteString;)V", "Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium$Type;", "getDiscovery_medium_type", "()Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium$Type;", "Lcom/swiggy/discountgateway/discountshared/v1/ScratchCard;", "getScratch_card", "()Lcom/swiggy/discountgateway/discountshared/v1/ScratchCard;", "Type", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DiscoveryMedium extends Message {

    @NotNull
    public static final ProtoAdapter<DiscoveryMedium> ADAPTER = new e(FieldEncoding.LENGTH_DELIMITED, q.a(DiscoveryMedium.class), "type.googleapis.com/com.swiggy.discountgateway.discountshared.v1.DiscoveryMedium", Syntax.PROTO_3, null, "com/swiggy/discountgateway/discountshared/v1/presentation.proto");
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.DiscoveryMedium$Type#ADAPTER", jsonName = "discoveryMediumType", label = WireField.Label.OMIT_IDENTITY, schemaIndex = 0, tag = 1)
    @NotNull
    private final Type discovery_medium_type;

    @WireField(adapter = "com.swiggy.discountgateway.discountshared.v1.ScratchCard#ADAPTER", jsonName = "scratchCard", oneofName = "discovery_medium", schemaIndex = 1, tag = 2)
    private final ScratchCard scratch_card;

    public /* synthetic */ DiscoveryMedium(Type type, ScratchCard scratchCard, ByteString byteString, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? Type.TYPE_INVALID.INSTANCE : type, (i2 & 2) != 0 ? null : scratchCard, (i2 & 4) != 0 ? ByteString.f88811d : byteString);
    }

    public static DiscoveryMedium a(DiscoveryMedium discoveryMedium, ScratchCard scratchCard, ByteString byteString) {
        Type type = discoveryMedium.discovery_medium_type;
        discoveryMedium.getClass();
        type.getClass();
        byteString.getClass();
        return new DiscoveryMedium(type, scratchCard, byteString);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DiscoveryMedium)) {
            return false;
        }
        DiscoveryMedium discoveryMedium = (DiscoveryMedium) obj;
        return Intrinsics.e(unknownFields(), discoveryMedium.unknownFields()) && Intrinsics.e(this.discovery_medium_type, discoveryMedium.discovery_medium_type) && Intrinsics.e(this.scratch_card, discoveryMedium.scratch_card);
    }

    @NotNull
    public final Type getDiscovery_medium_type() {
        return this.discovery_medium_type;
    }

    public final ScratchCard getScratch_card() {
        return this.scratch_card;
    }

    public final int hashCode() {
        int i2 = this.hashCode;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = (this.discovery_medium_type.hashCode() + (unknownFields().hashCode() * 37)) * 37;
        ScratchCard scratchCard = this.scratch_card;
        int iHashCode2 = iHashCode + (scratchCard != null ? scratchCard.hashCode() : 0);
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
        arrayList.add("discovery_medium_type=" + this.discovery_medium_type);
        ScratchCard scratchCard = this.scratch_card;
        if (scratchCard != null) {
            arrayList.add("scratch_card=" + scratchCard);
        }
        return CollectionsKt.b0(arrayList, ", ", "DiscoveryMedium{", "}", null, 56);
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium$Type;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "TYPE_INVALID", "TYPE_SCRATCH_CARD", "Unrecognized", "Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium$Type$TYPE_INVALID;", "Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium$Type$TYPE_SCRATCH_CARD;", "Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium$Type$Unrecognized;", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static abstract class Type implements WireEnum {

        @NotNull
        public static final ProtoAdapter<Type> ADAPTER = new f(q.a(Type.class), Syntax.PROTO_3, TYPE_INVALID.INSTANCE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f26668a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium$Type$TYPE_INVALID;", "Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium$Type;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_INVALID extends Type {

            @NotNull
            public static final TYPE_INVALID INSTANCE = new TYPE_INVALID();

            private TYPE_INVALID() {
                super(0, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_INVALID);
            }

            public final int hashCode() {
                return -1793067846;
            }

            public final String toString() {
                return "TYPE_INVALID";
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium$Type$TYPE_SCRATCH_CARD;", "Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium$Type;", "<init>", "()V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class TYPE_SCRATCH_CARD extends Type {

            @NotNull
            public static final TYPE_SCRATCH_CARD INSTANCE = new TYPE_SCRATCH_CARD();

            private TYPE_SCRATCH_CARD() {
                super(1, null);
            }

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof TYPE_SCRATCH_CARD);
            }

            public final int hashCode() {
                return -2048490414;
            }

            public final String toString() {
                return "TYPE_SCRATCH_CARD";
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium$Type$Unrecognized;", "Lcom/swiggy/discountgateway/discountshared/v1/DiscoveryMedium$Type;", "", "value", "<init>", "(I)V", "discountgateway_discountshared_v1"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        public static final /* data */ class Unrecognized extends Type {
            public final int b;

            public Unrecognized(int i2) {
                super(i2, null);
                this.b = i2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Unrecognized) && this.b == ((Unrecognized) obj).b;
            }

            @Override // com.swiggy.discountgateway.discountshared.v1.DiscoveryMedium.Type, com.squareup.wire.WireEnum
            /* JADX INFO: renamed from: getValue, reason: from getter */
            public final int getF27083a() {
                return this.b;
            }

            public final int hashCode() {
                return Integer.hashCode(this.b);
            }

            public final String toString() {
                return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
            }
        }

        private Type(int i2) {
            this.f26668a = i2;
        }

        @NotNull
        public static final Type fromValue(int i2) {
            if (i2 != 0) {
                return i2 != 1 ? new Unrecognized(i2) : TYPE_SCRATCH_CARD.INSTANCE;
            }
            return TYPE_INVALID.INSTANCE;
        }

        @Override // com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public int getF27083a() {
            return this.f26668a;
        }

        public /* synthetic */ Type(int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i2);
        }
    }

    public DiscoveryMedium() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryMedium(@NotNull Type type, ScratchCard scratchCard, @NotNull ByteString byteString) {
        super(ADAPTER, byteString);
        type.getClass();
        byteString.getClass();
        this.discovery_medium_type = type;
        this.scratch_card = scratchCard;
    }
}
