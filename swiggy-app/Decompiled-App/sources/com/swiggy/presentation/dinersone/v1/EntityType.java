package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\b\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015¨\u0006\u0016"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ENTITY_TYPE_INVALID", "ENTITY_TYPE_RESTAURANT", "ENTITY_TYPE_EVENT", "ENTITY_TYPE_RX_MENU", "ENTITY_TYPE_EVENT_V2", "ENTITY_TYPE_EVENT_V3", "ENTITY_TYPE_RESTAURANT_VOUCHER", "Unrecognized", "Lcom/swiggy/presentation/dinersone/v1/EntityType$ENTITY_TYPE_EVENT;", "Lcom/swiggy/presentation/dinersone/v1/EntityType$ENTITY_TYPE_EVENT_V2;", "Lcom/swiggy/presentation/dinersone/v1/EntityType$ENTITY_TYPE_EVENT_V3;", "Lcom/swiggy/presentation/dinersone/v1/EntityType$ENTITY_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/EntityType$ENTITY_TYPE_RESTAURANT;", "Lcom/swiggy/presentation/dinersone/v1/EntityType$ENTITY_TYPE_RESTAURANT_VOUCHER;", "Lcom/swiggy/presentation/dinersone/v1/EntityType$ENTITY_TYPE_RX_MENU;", "Lcom/swiggy/presentation/dinersone/v1/EntityType$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class EntityType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<EntityType> ADAPTER = new d1(kotlin.jvm.internal.q.a(EntityType.class), Syntax.PROTO_3, ENTITY_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27053a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityType$ENTITY_TYPE_EVENT;", "Lcom/swiggy/presentation/dinersone/v1/EntityType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_EVENT extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_EVENT INSTANCE = new ENTITY_TYPE_EVENT();

        private ENTITY_TYPE_EVENT() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_EVENT);
        }

        public final int hashCode() {
            return -953343577;
        }

        public final String toString() {
            return "ENTITY_TYPE_EVENT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityType$ENTITY_TYPE_EVENT_V2;", "Lcom/swiggy/presentation/dinersone/v1/EntityType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_EVENT_V2 extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_EVENT_V2 INSTANCE = new ENTITY_TYPE_EVENT_V2();

        private ENTITY_TYPE_EVENT_V2() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_EVENT_V2);
        }

        public final int hashCode() {
            return 1560320052;
        }

        public final String toString() {
            return "ENTITY_TYPE_EVENT_V2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityType$ENTITY_TYPE_EVENT_V3;", "Lcom/swiggy/presentation/dinersone/v1/EntityType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_EVENT_V3 extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_EVENT_V3 INSTANCE = new ENTITY_TYPE_EVENT_V3();

        private ENTITY_TYPE_EVENT_V3() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_EVENT_V3);
        }

        public final int hashCode() {
            return 1560320053;
        }

        public final String toString() {
            return "ENTITY_TYPE_EVENT_V3";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityType$ENTITY_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/EntityType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_INVALID extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_INVALID INSTANCE = new ENTITY_TYPE_INVALID();

        private ENTITY_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_INVALID);
        }

        public final int hashCode() {
            return 2001145284;
        }

        public final String toString() {
            return "ENTITY_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityType$ENTITY_TYPE_RESTAURANT;", "Lcom/swiggy/presentation/dinersone/v1/EntityType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_RESTAURANT extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_RESTAURANT INSTANCE = new ENTITY_TYPE_RESTAURANT();

        private ENTITY_TYPE_RESTAURANT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_RESTAURANT);
        }

        public final int hashCode() {
            return 2032534576;
        }

        public final String toString() {
            return "ENTITY_TYPE_RESTAURANT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityType$ENTITY_TYPE_RESTAURANT_VOUCHER;", "Lcom/swiggy/presentation/dinersone/v1/EntityType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_RESTAURANT_VOUCHER extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_RESTAURANT_VOUCHER INSTANCE = new ENTITY_TYPE_RESTAURANT_VOUCHER();

        private ENTITY_TYPE_RESTAURANT_VOUCHER() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_RESTAURANT_VOUCHER);
        }

        public final int hashCode() {
            return -1355115137;
        }

        public final String toString() {
            return "ENTITY_TYPE_RESTAURANT_VOUCHER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityType$ENTITY_TYPE_RX_MENU;", "Lcom/swiggy/presentation/dinersone/v1/EntityType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ENTITY_TYPE_RX_MENU extends EntityType {

        @NotNull
        public static final ENTITY_TYPE_RX_MENU INSTANCE = new ENTITY_TYPE_RX_MENU();

        private ENTITY_TYPE_RX_MENU() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ENTITY_TYPE_RX_MENU);
        }

        public final int hashCode() {
            return 1693697957;
        }

        public final String toString() {
            return "ENTITY_TYPE_RX_MENU";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/EntityType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/EntityType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends EntityType {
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

        @Override // com.swiggy.presentation.dinersone.v1.EntityType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27053a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private EntityType(int i2) {
        this.f27053a = i2;
    }

    @NotNull
    public static final EntityType fromValue(int i2) {
        switch (i2) {
            case 0:
                return ENTITY_TYPE_INVALID.INSTANCE;
            case 1:
                return ENTITY_TYPE_RESTAURANT.INSTANCE;
            case 2:
                return ENTITY_TYPE_EVENT.INSTANCE;
            case 3:
                return ENTITY_TYPE_RX_MENU.INSTANCE;
            case 4:
                return ENTITY_TYPE_EVENT_V2.INSTANCE;
            case 5:
                return ENTITY_TYPE_EVENT_V3.INSTANCE;
            case 6:
                return ENTITY_TYPE_RESTAURANT_VOUCHER.INSTANCE;
            default:
                return new Unrecognized(i2);
        }
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27053a() {
        return this.f27053a;
    }

    public /* synthetic */ EntityType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
