package com.swiggy.rng.growth.offersfoodbusiness.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SECONDARY_HEADER_TYPE_INVALID", "SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER", "SECONDARY_HEADER_TYPE_EO_OFFER", "Unrecognized", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType$SECONDARY_HEADER_TYPE_EO_OFFER;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType$SECONDARY_HEADER_TYPE_INVALID;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType$SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType$Unrecognized;", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class SecondaryHeaderType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<SecondaryHeaderType> ADAPTER = new n(q.a(SecondaryHeaderType.class), Syntax.PROTO_3, SECONDARY_HEADER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27152a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType$SECONDARY_HEADER_TYPE_EO_OFFER;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SECONDARY_HEADER_TYPE_EO_OFFER extends SecondaryHeaderType {

        @NotNull
        public static final SECONDARY_HEADER_TYPE_EO_OFFER INSTANCE = new SECONDARY_HEADER_TYPE_EO_OFFER();

        private SECONDARY_HEADER_TYPE_EO_OFFER() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SECONDARY_HEADER_TYPE_EO_OFFER);
        }

        public final int hashCode() {
            return 1944693001;
        }

        public final String toString() {
            return "SECONDARY_HEADER_TYPE_EO_OFFER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType$SECONDARY_HEADER_TYPE_INVALID;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SECONDARY_HEADER_TYPE_INVALID extends SecondaryHeaderType {

        @NotNull
        public static final SECONDARY_HEADER_TYPE_INVALID INSTANCE = new SECONDARY_HEADER_TYPE_INVALID();

        private SECONDARY_HEADER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SECONDARY_HEADER_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1412309259;
        }

        public final String toString() {
            return "SECONDARY_HEADER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType$SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType;", "<init>", "()V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER extends SecondaryHeaderType {

        @NotNull
        public static final SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER INSTANCE = new SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER();

        private SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER);
        }

        public final int hashCode() {
            return 1982412408;
        }

        public final String toString() {
            return "SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType$Unrecognized;", "Lcom/swiggy/rng/growth/offersfoodbusiness/v1/SecondaryHeaderType;", "", "value", "<init>", "(I)V", "offers-food-business"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends SecondaryHeaderType {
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

        @Override // com.swiggy.rng.growth.offersfoodbusiness.v1.SecondaryHeaderType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27152a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private SecondaryHeaderType(int i2) {
        this.f27152a = i2;
    }

    @NotNull
    public static final SecondaryHeaderType fromValue(int i2) {
        if (i2 == 0) {
            return SECONDARY_HEADER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : SECONDARY_HEADER_TYPE_EO_OFFER.INSTANCE;
        }
        return SECONDARY_HEADER_TYPE_USAGE_LIMIT_OFFER.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27152a() {
        return this.f27152a;
    }

    public /* synthetic */ SecondaryHeaderType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
