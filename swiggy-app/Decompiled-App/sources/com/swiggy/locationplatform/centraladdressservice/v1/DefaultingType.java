package com.swiggy.locationplatform.centraladdressservice.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DEFAULTING_TYPE_INVALID", "DEFAULTING_TYPE_VARIABLES", "DEFAULTING_TYPE_FINAL_SCORE", "DEFAULTING_TYPE_SORTED", "Unrecognized", "Companion", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType$DEFAULTING_TYPE_FINAL_SCORE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType$DEFAULTING_TYPE_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType$DEFAULTING_TYPE_SORTED;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType$DEFAULTING_TYPE_VARIABLES;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType$Unrecognized;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DefaultingType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<DefaultingType> ADAPTER = new q(kotlin.jvm.internal.q.a(DefaultingType.class), Syntax.PROTO_3, DEFAULTING_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26918a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static DefaultingType a(int i2) {
            if (i2 == 0) {
                return DEFAULTING_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return DEFAULTING_TYPE_VARIABLES.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : DEFAULTING_TYPE_SORTED.INSTANCE;
            }
            return DEFAULTING_TYPE_FINAL_SCORE.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType$DEFAULTING_TYPE_FINAL_SCORE;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DEFAULTING_TYPE_FINAL_SCORE extends DefaultingType {

        @NotNull
        public static final DEFAULTING_TYPE_FINAL_SCORE INSTANCE = new DEFAULTING_TYPE_FINAL_SCORE();

        private DEFAULTING_TYPE_FINAL_SCORE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DEFAULTING_TYPE_FINAL_SCORE);
        }

        public final int hashCode() {
            return 1312825137;
        }

        public final String toString() {
            return "DEFAULTING_TYPE_FINAL_SCORE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType$DEFAULTING_TYPE_INVALID;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DEFAULTING_TYPE_INVALID extends DefaultingType {

        @NotNull
        public static final DEFAULTING_TYPE_INVALID INSTANCE = new DEFAULTING_TYPE_INVALID();

        private DEFAULTING_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DEFAULTING_TYPE_INVALID);
        }

        public final int hashCode() {
            return 868923071;
        }

        public final String toString() {
            return "DEFAULTING_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType$DEFAULTING_TYPE_SORTED;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DEFAULTING_TYPE_SORTED extends DefaultingType {

        @NotNull
        public static final DEFAULTING_TYPE_SORTED INSTANCE = new DEFAULTING_TYPE_SORTED();

        private DEFAULTING_TYPE_SORTED() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DEFAULTING_TYPE_SORTED);
        }

        public final int hashCode() {
            return -1070329643;
        }

        public final String toString() {
            return "DEFAULTING_TYPE_SORTED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType$DEFAULTING_TYPE_VARIABLES;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType;", "<init>", "()V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DEFAULTING_TYPE_VARIABLES extends DefaultingType {

        @NotNull
        public static final DEFAULTING_TYPE_VARIABLES INSTANCE = new DEFAULTING_TYPE_VARIABLES();

        private DEFAULTING_TYPE_VARIABLES() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DEFAULTING_TYPE_VARIABLES);
        }

        public final int hashCode() {
            return -428725185;
        }

        public final String toString() {
            return "DEFAULTING_TYPE_VARIABLES";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType$Unrecognized;", "Lcom/swiggy/locationplatform/centraladdressservice/v1/DefaultingType;", "", "value", "<init>", "(I)V", "central-address-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends DefaultingType {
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

        @Override // com.swiggy.locationplatform.centraladdressservice.v1.DefaultingType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26873a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private DefaultingType(int i2) {
        this.f26918a = i2;
    }

    @NotNull
    public static final DefaultingType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26873a() {
        return this.f26918a;
    }

    public /* synthetic */ DefaultingType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
