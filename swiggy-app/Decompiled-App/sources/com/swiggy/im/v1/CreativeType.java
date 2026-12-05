package com.swiggy.im.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/im/v1/CreativeType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CREATIVE_TYPE_INVALID", "CREATIVE_TYPE_LOTTIE", "CREATIVE_TYPE_IMAGE", "Unrecognized", "Lcom/swiggy/im/v1/CreativeType$CREATIVE_TYPE_IMAGE;", "Lcom/swiggy/im/v1/CreativeType$CREATIVE_TYPE_INVALID;", "Lcom/swiggy/im/v1/CreativeType$CREATIVE_TYPE_LOTTIE;", "Lcom/swiggy/im/v1/CreativeType$Unrecognized;", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CreativeType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<CreativeType> ADAPTER = new w(kotlin.jvm.internal.q.a(CreativeType.class), Syntax.PROTO_3, CREATIVE_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26846a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/CreativeType$CREATIVE_TYPE_IMAGE;", "Lcom/swiggy/im/v1/CreativeType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CREATIVE_TYPE_IMAGE extends CreativeType {

        @NotNull
        public static final CREATIVE_TYPE_IMAGE INSTANCE = new CREATIVE_TYPE_IMAGE();

        private CREATIVE_TYPE_IMAGE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CREATIVE_TYPE_IMAGE);
        }

        public final int hashCode() {
            return -839529;
        }

        public final String toString() {
            return "CREATIVE_TYPE_IMAGE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/CreativeType$CREATIVE_TYPE_INVALID;", "Lcom/swiggy/im/v1/CreativeType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CREATIVE_TYPE_INVALID extends CreativeType {

        @NotNull
        public static final CREATIVE_TYPE_INVALID INSTANCE = new CREATIVE_TYPE_INVALID();

        private CREATIVE_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CREATIVE_TYPE_INVALID);
        }

        public final int hashCode() {
            return -758933965;
        }

        public final String toString() {
            return "CREATIVE_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/im/v1/CreativeType$CREATIVE_TYPE_LOTTIE;", "Lcom/swiggy/im/v1/CreativeType;", "<init>", "()V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CREATIVE_TYPE_LOTTIE extends CreativeType {

        @NotNull
        public static final CREATIVE_TYPE_LOTTIE INSTANCE = new CREATIVE_TYPE_LOTTIE();

        private CREATIVE_TYPE_LOTTIE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CREATIVE_TYPE_LOTTIE);
        }

        public final int hashCode() {
            return 62287811;
        }

        public final String toString() {
            return "CREATIVE_TYPE_LOTTIE";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/im/v1/CreativeType$Unrecognized;", "Lcom/swiggy/im/v1/CreativeType;", "", "value", "<init>", "(I)V", "im"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends CreativeType {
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

        @Override // com.swiggy.im.v1.CreativeType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26846a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private CreativeType(int i2) {
        this.f26846a = i2;
    }

    @NotNull
    public static final CreativeType fromValue(int i2) {
        if (i2 == 0) {
            return CREATIVE_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : CREATIVE_TYPE_IMAGE.INSTANCE;
        }
        return CREATIVE_TYPE_LOTTIE.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26846a() {
        return this.f26846a;
    }

    public /* synthetic */ CreativeType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
