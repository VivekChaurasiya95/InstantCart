package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RESTAURANT_TYPE_INVALID", "RESTAURANT_TYPE_PARTICIPATING", "RESTAURANT_TYPE_NON_PARTICIPATING", "Unrecognized", "Lcom/swiggy/presentation/dinersone/v1/RestaurantType$RESTAURANT_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantType$RESTAURANT_TYPE_NON_PARTICIPATING;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantType$RESTAURANT_TYPE_PARTICIPATING;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantType$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class RestaurantType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<RestaurantType> ADAPTER = new a3(kotlin.jvm.internal.q.a(RestaurantType.class), Syntax.PROTO_3, RESTAURANT_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27058a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantType$RESTAURANT_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_TYPE_INVALID extends RestaurantType {

        @NotNull
        public static final RESTAURANT_TYPE_INVALID INSTANCE = new RESTAURANT_TYPE_INVALID();

        private RESTAURANT_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1103251836;
        }

        public final String toString() {
            return "RESTAURANT_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantType$RESTAURANT_TYPE_NON_PARTICIPATING;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_TYPE_NON_PARTICIPATING extends RestaurantType {

        @NotNull
        public static final RESTAURANT_TYPE_NON_PARTICIPATING INSTANCE = new RESTAURANT_TYPE_NON_PARTICIPATING();

        private RESTAURANT_TYPE_NON_PARTICIPATING() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_TYPE_NON_PARTICIPATING);
        }

        public final int hashCode() {
            return 863369046;
        }

        public final String toString() {
            return "RESTAURANT_TYPE_NON_PARTICIPATING";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantType$RESTAURANT_TYPE_PARTICIPATING;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_TYPE_PARTICIPATING extends RestaurantType {

        @NotNull
        public static final RESTAURANT_TYPE_PARTICIPATING INSTANCE = new RESTAURANT_TYPE_PARTICIPATING();

        private RESTAURANT_TYPE_PARTICIPATING() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_TYPE_PARTICIPATING);
        }

        public final int hashCode() {
            return -1452415000;
        }

        public final String toString() {
            return "RESTAURANT_TYPE_PARTICIPATING";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends RestaurantType {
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

        @Override // com.swiggy.presentation.dinersone.v1.RestaurantType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27058a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private RestaurantType(int i2) {
        this.f27058a = i2;
    }

    @NotNull
    public static final RestaurantType fromValue(int i2) {
        if (i2 == 0) {
            return RESTAURANT_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : RESTAURANT_TYPE_NON_PARTICIPATING.INSTANCE;
        }
        return RESTAURANT_TYPE_PARTICIPATING.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27058a() {
        return this.f27058a;
    }

    public /* synthetic */ RestaurantType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
