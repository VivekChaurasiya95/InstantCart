package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/im/v1/ProductType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "PRODUCT_TYPE_INVALID", "PRODUCT_TYPE_DIGITAL_GIFT_CARD", "Unrecognized", "Lcom/swiggy/im/v1/ProductType$PRODUCT_TYPE_DIGITAL_GIFT_CARD;", "Lcom/swiggy/im/v1/ProductType$PRODUCT_TYPE_INVALID;", "Lcom/swiggy/im/v1/ProductType$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ProductType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ProductType> ADAPTER = new a4(kotlin.jvm.internal.q.a(ProductType.class), Syntax.PROTO_3, PRODUCT_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26869a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ProductType$PRODUCT_TYPE_DIGITAL_GIFT_CARD;", "Lcom/swiggy/im/v1/ProductType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PRODUCT_TYPE_DIGITAL_GIFT_CARD extends ProductType {

        @NotNull
        public static final PRODUCT_TYPE_DIGITAL_GIFT_CARD INSTANCE = new PRODUCT_TYPE_DIGITAL_GIFT_CARD();

        private PRODUCT_TYPE_DIGITAL_GIFT_CARD() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PRODUCT_TYPE_DIGITAL_GIFT_CARD);
        }

        public final int hashCode() {
            return -867889890;
        }

        public final String toString() {
            return "PRODUCT_TYPE_DIGITAL_GIFT_CARD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/ProductType$PRODUCT_TYPE_INVALID;", "Lcom/swiggy/im/v1/ProductType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PRODUCT_TYPE_INVALID extends ProductType {

        @NotNull
        public static final PRODUCT_TYPE_INVALID INSTANCE = new PRODUCT_TYPE_INVALID();

        private PRODUCT_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PRODUCT_TYPE_INVALID);
        }

        public final int hashCode() {
            return -586142915;
        }

        public final String toString() {
            return "PRODUCT_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/ProductType$Unrecognized;", "Lcom/swiggy/im/v1/ProductType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ProductType {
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

        @Override // com.swiggy.im.v1.ProductType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26682a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ProductType(int i2) {
        this.f26869a = i2;
    }

    @NotNull
    public static final ProductType fromValue(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? new Unrecognized(i2) : PRODUCT_TYPE_DIGITAL_GIFT_CARD.INSTANCE;
        }
        return PRODUCT_TYPE_INVALID.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26682a() {
        return this.f26869a;
    }

    public /* synthetic */ ProductType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
