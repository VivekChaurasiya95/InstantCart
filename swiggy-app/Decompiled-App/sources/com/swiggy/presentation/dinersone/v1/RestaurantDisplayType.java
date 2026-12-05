package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RESTAURANT_DISPLAY_TYPE_INVALID", "RESTAURANT_DISPLAY_TYPE_DEFAULT", "RESTAURANT_DISPLAY_TYPE_CARD_WITH_TICKET_INFO", "RESTAURANT_DISPLAY_TYPE_CARD_BOT", "Unrecognized", "Companion", "Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType$RESTAURANT_DISPLAY_TYPE_CARD_BOT;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType$RESTAURANT_DISPLAY_TYPE_CARD_WITH_TICKET_INFO;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType$RESTAURANT_DISPLAY_TYPE_DEFAULT;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType$RESTAURANT_DISPLAY_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class RestaurantDisplayType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<RestaurantDisplayType> ADAPTER = new s2(kotlin.jvm.internal.q.a(RestaurantDisplayType.class), Syntax.PROTO_3, RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27056a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static RestaurantDisplayType a(int i2) {
            if (i2 == 0) {
                return RESTAURANT_DISPLAY_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return RESTAURANT_DISPLAY_TYPE_DEFAULT.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : RESTAURANT_DISPLAY_TYPE_CARD_BOT.INSTANCE;
            }
            return RESTAURANT_DISPLAY_TYPE_CARD_WITH_TICKET_INFO.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType$RESTAURANT_DISPLAY_TYPE_CARD_BOT;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_DISPLAY_TYPE_CARD_BOT extends RestaurantDisplayType {

        @NotNull
        public static final RESTAURANT_DISPLAY_TYPE_CARD_BOT INSTANCE = new RESTAURANT_DISPLAY_TYPE_CARD_BOT();

        private RESTAURANT_DISPLAY_TYPE_CARD_BOT() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_DISPLAY_TYPE_CARD_BOT);
        }

        public final int hashCode() {
            return -189744844;
        }

        public final String toString() {
            return "RESTAURANT_DISPLAY_TYPE_CARD_BOT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType$RESTAURANT_DISPLAY_TYPE_CARD_WITH_TICKET_INFO;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_DISPLAY_TYPE_CARD_WITH_TICKET_INFO extends RestaurantDisplayType {

        @NotNull
        public static final RESTAURANT_DISPLAY_TYPE_CARD_WITH_TICKET_INFO INSTANCE = new RESTAURANT_DISPLAY_TYPE_CARD_WITH_TICKET_INFO();

        private RESTAURANT_DISPLAY_TYPE_CARD_WITH_TICKET_INFO() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_DISPLAY_TYPE_CARD_WITH_TICKET_INFO);
        }

        public final int hashCode() {
            return 1044971931;
        }

        public final String toString() {
            return "RESTAURANT_DISPLAY_TYPE_CARD_WITH_TICKET_INFO";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType$RESTAURANT_DISPLAY_TYPE_DEFAULT;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_DISPLAY_TYPE_DEFAULT extends RestaurantDisplayType {

        @NotNull
        public static final RESTAURANT_DISPLAY_TYPE_DEFAULT INSTANCE = new RESTAURANT_DISPLAY_TYPE_DEFAULT();

        private RESTAURANT_DISPLAY_TYPE_DEFAULT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_DISPLAY_TYPE_DEFAULT);
        }

        public final int hashCode() {
            return 1123265893;
        }

        public final String toString() {
            return "RESTAURANT_DISPLAY_TYPE_DEFAULT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType$RESTAURANT_DISPLAY_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RESTAURANT_DISPLAY_TYPE_INVALID extends RestaurantDisplayType {

        @NotNull
        public static final RESTAURANT_DISPLAY_TYPE_INVALID INSTANCE = new RESTAURANT_DISPLAY_TYPE_INVALID();

        private RESTAURANT_DISPLAY_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RESTAURANT_DISPLAY_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1538246939;
        }

        public final String toString() {
            return "RESTAURANT_DISPLAY_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/RestaurantDisplayType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends RestaurantDisplayType {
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

        @Override // com.swiggy.presentation.dinersone.v1.RestaurantDisplayType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getB() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private RestaurantDisplayType(int i2) {
        this.f27056a = i2;
    }

    @NotNull
    public static final RestaurantDisplayType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27043a() {
        return this.f27056a;
    }

    public /* synthetic */ RestaurantDisplayType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
