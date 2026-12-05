package com.swiggy.cms.catalogintelligence.entityattributes.v1;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ITEM_CART_CATEGORY_TYPE_INVALID", "ITEM_CART_CATEGORY_TYPE_AFFORDABLE", "ITEM_CART_CATEGORY_TYPE_SOLO", "Unrecognized", "Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType$ITEM_CART_CATEGORY_TYPE_AFFORDABLE;", "Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType$ITEM_CART_CATEGORY_TYPE_INVALID;", "Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType$ITEM_CART_CATEGORY_TYPE_SOLO;", "Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType$Unrecognized;", "catalog-intelligence"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ItemCartCategoryType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ItemCartCategoryType> ADAPTER = new a(q.a(ItemCartCategoryType.class), Syntax.PROTO_3, ITEM_CART_CATEGORY_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26652a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType$ITEM_CART_CATEGORY_TYPE_AFFORDABLE;", "Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType;", "<init>", "()V", "catalog-intelligence"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ITEM_CART_CATEGORY_TYPE_AFFORDABLE extends ItemCartCategoryType {

        @NotNull
        public static final ITEM_CART_CATEGORY_TYPE_AFFORDABLE INSTANCE = new ITEM_CART_CATEGORY_TYPE_AFFORDABLE();

        private ITEM_CART_CATEGORY_TYPE_AFFORDABLE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ITEM_CART_CATEGORY_TYPE_AFFORDABLE);
        }

        public final int hashCode() {
            return 1133350509;
        }

        public final String toString() {
            return "ITEM_CART_CATEGORY_TYPE_AFFORDABLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType$ITEM_CART_CATEGORY_TYPE_INVALID;", "Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType;", "<init>", "()V", "catalog-intelligence"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ITEM_CART_CATEGORY_TYPE_INVALID extends ItemCartCategoryType {

        @NotNull
        public static final ITEM_CART_CATEGORY_TYPE_INVALID INSTANCE = new ITEM_CART_CATEGORY_TYPE_INVALID();

        private ITEM_CART_CATEGORY_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ITEM_CART_CATEGORY_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1688505340;
        }

        public final String toString() {
            return "ITEM_CART_CATEGORY_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType$ITEM_CART_CATEGORY_TYPE_SOLO;", "Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType;", "<init>", "()V", "catalog-intelligence"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ITEM_CART_CATEGORY_TYPE_SOLO extends ItemCartCategoryType {

        @NotNull
        public static final ITEM_CART_CATEGORY_TYPE_SOLO INSTANCE = new ITEM_CART_CATEGORY_TYPE_SOLO();

        private ITEM_CART_CATEGORY_TYPE_SOLO() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ITEM_CART_CATEGORY_TYPE_SOLO);
        }

        public final int hashCode() {
            return -1572508206;
        }

        public final String toString() {
            return "ITEM_CART_CATEGORY_TYPE_SOLO";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType$Unrecognized;", "Lcom/swiggy/cms/catalogintelligence/entityattributes/v1/ItemCartCategoryType;", "", "value", "<init>", "(I)V", "catalog-intelligence"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ItemCartCategoryType {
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

        @Override // com.swiggy.cms.catalogintelligence.entityattributes.v1.ItemCartCategoryType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26652a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ItemCartCategoryType(int i2) {
        this.f26652a = i2;
    }

    @NotNull
    public static final ItemCartCategoryType fromValue(int i2) {
        if (i2 == 0) {
            return ITEM_CART_CATEGORY_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : ITEM_CART_CATEGORY_TYPE_SOLO.INSTANCE;
        }
        return ITEM_CART_CATEGORY_TYPE_AFFORDABLE.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26652a() {
        return this.f26652a;
    }

    public /* synthetic */ ItemCartCategoryType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
