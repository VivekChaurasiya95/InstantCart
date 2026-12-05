package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/HeaderType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "HEADER_TYPE_INVALID", "HEADER_TYPE_1", "HEADER_TYPE_2", "Unrecognized", "Lcom/swiggy/presentation/food/v2/HeaderType$HEADER_TYPE_1;", "Lcom/swiggy/presentation/food/v2/HeaderType$HEADER_TYPE_2;", "Lcom/swiggy/presentation/food/v2/HeaderType$HEADER_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/HeaderType$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class HeaderType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<HeaderType> ADAPTER = new d5(kotlin.jvm.internal.q.a(HeaderType.class), Syntax.PROTO_3, HEADER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27097a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/HeaderType$HEADER_TYPE_1;", "Lcom/swiggy/presentation/food/v2/HeaderType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_1 extends HeaderType {

        @NotNull
        public static final HEADER_TYPE_1 INSTANCE = new HEADER_TYPE_1();

        private HEADER_TYPE_1() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_1);
        }

        public final int hashCode() {
            return 1209198336;
        }

        public final String toString() {
            return "HEADER_TYPE_1";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/HeaderType$HEADER_TYPE_2;", "Lcom/swiggy/presentation/food/v2/HeaderType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_2 extends HeaderType {

        @NotNull
        public static final HEADER_TYPE_2 INSTANCE = new HEADER_TYPE_2();

        private HEADER_TYPE_2() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_2);
        }

        public final int hashCode() {
            return 1209198337;
        }

        public final String toString() {
            return "HEADER_TYPE_2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/HeaderType$HEADER_TYPE_INVALID;", "Lcom/swiggy/presentation/food/v2/HeaderType;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class HEADER_TYPE_INVALID extends HeaderType {

        @NotNull
        public static final HEADER_TYPE_INVALID INSTANCE = new HEADER_TYPE_INVALID();

        private HEADER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof HEADER_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1315713690;
        }

        public final String toString() {
            return "HEADER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/HeaderType$Unrecognized;", "Lcom/swiggy/presentation/food/v2/HeaderType;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends HeaderType {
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

        @Override // com.swiggy.presentation.food.v2.HeaderType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27097a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private HeaderType(int i2) {
        this.f27097a = i2;
    }

    @NotNull
    public static final HeaderType fromValue(int i2) {
        if (i2 == 0) {
            return HEADER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : HEADER_TYPE_2.INSTANCE;
        }
        return HEADER_TYPE_1.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27097a() {
        return this.f27097a;
    }

    public /* synthetic */ HeaderType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
