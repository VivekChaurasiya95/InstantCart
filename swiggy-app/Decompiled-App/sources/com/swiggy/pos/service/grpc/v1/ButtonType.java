package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ButtonType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BUTTON_TYPE_INVALID", "BUTTON_TYPE_CLICKABLE_TEXT", "BUTTON_TYPE_BUTTON", "Unrecognized", "Lcom/swiggy/pos/service/grpc/v1/ButtonType$BUTTON_TYPE_BUTTON;", "Lcom/swiggy/pos/service/grpc/v1/ButtonType$BUTTON_TYPE_CLICKABLE_TEXT;", "Lcom/swiggy/pos/service/grpc/v1/ButtonType$BUTTON_TYPE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/ButtonType$Unrecognized;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ButtonType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ButtonType> ADAPTER = new k(kotlin.jvm.internal.q.a(ButtonType.class), Syntax.PROTO_3, BUTTON_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27031a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ButtonType$BUTTON_TYPE_BUTTON;", "Lcom/swiggy/pos/service/grpc/v1/ButtonType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUTTON_TYPE_BUTTON extends ButtonType {

        @NotNull
        public static final BUTTON_TYPE_BUTTON INSTANCE = new BUTTON_TYPE_BUTTON();

        private BUTTON_TYPE_BUTTON() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUTTON_TYPE_BUTTON);
        }

        public final int hashCode() {
            return 2144359977;
        }

        public final String toString() {
            return "BUTTON_TYPE_BUTTON";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ButtonType$BUTTON_TYPE_CLICKABLE_TEXT;", "Lcom/swiggy/pos/service/grpc/v1/ButtonType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUTTON_TYPE_CLICKABLE_TEXT extends ButtonType {

        @NotNull
        public static final BUTTON_TYPE_CLICKABLE_TEXT INSTANCE = new BUTTON_TYPE_CLICKABLE_TEXT();

        private BUTTON_TYPE_CLICKABLE_TEXT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUTTON_TYPE_CLICKABLE_TEXT);
        }

        public final int hashCode() {
            return 1382599809;
        }

        public final String toString() {
            return "BUTTON_TYPE_CLICKABLE_TEXT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ButtonType$BUTTON_TYPE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/ButtonType;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUTTON_TYPE_INVALID extends ButtonType {

        @NotNull
        public static final BUTTON_TYPE_INVALID INSTANCE = new BUTTON_TYPE_INVALID();

        private BUTTON_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUTTON_TYPE_INVALID);
        }

        public final int hashCode() {
            return -525884992;
        }

        public final String toString() {
            return "BUTTON_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/ButtonType$Unrecognized;", "Lcom/swiggy/pos/service/grpc/v1/ButtonType;", "", "value", "<init>", "(I)V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ButtonType {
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

        @Override // com.swiggy.pos.service.grpc.v1.ButtonType, com.squareup.wire.WireEnum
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

    private ButtonType(int i2) {
        this.f27031a = i2;
    }

    @NotNull
    public static final ButtonType fromValue(int i2) {
        if (i2 == 0) {
            return BUTTON_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : BUTTON_TYPE_BUTTON.INSTANCE;
        }
        return BUTTON_TYPE_CLICKABLE_TEXT.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27058a() {
        return this.f27031a;
    }

    public /* synthetic */ ButtonType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
