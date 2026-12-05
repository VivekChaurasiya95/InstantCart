package com.swiggy.pos.service.grpc.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/LabelStyle;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "LABEL_STYLE_INVALID", "LABEL_STYLE_EARLY", "LABEL_STYLE_ON_TIME", "LABEL_STYLE_DELAYED", "LABEL_STYLE_ARRIVING_EARLY", "Unrecognized", "Companion", "Lcom/swiggy/pos/service/grpc/v1/LabelStyle$LABEL_STYLE_ARRIVING_EARLY;", "Lcom/swiggy/pos/service/grpc/v1/LabelStyle$LABEL_STYLE_DELAYED;", "Lcom/swiggy/pos/service/grpc/v1/LabelStyle$LABEL_STYLE_EARLY;", "Lcom/swiggy/pos/service/grpc/v1/LabelStyle$LABEL_STYLE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/LabelStyle$LABEL_STYLE_ON_TIME;", "Lcom/swiggy/pos/service/grpc/v1/LabelStyle$Unrecognized;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class LabelStyle implements WireEnum {

    @NotNull
    public static final ProtoAdapter<LabelStyle> ADAPTER = new v(kotlin.jvm.internal.q.a(LabelStyle.class), Syntax.PROTO_3, LABEL_STYLE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27034a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/LabelStyle$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/pos/service/grpc/v1/LabelStyle;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static LabelStyle a(int i2) {
            if (i2 == 0) {
                return LABEL_STYLE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return LABEL_STYLE_EARLY.INSTANCE;
            }
            if (i2 == 2) {
                return LABEL_STYLE_ON_TIME.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : LABEL_STYLE_ARRIVING_EARLY.INSTANCE;
            }
            return LABEL_STYLE_DELAYED.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/LabelStyle$LABEL_STYLE_ARRIVING_EARLY;", "Lcom/swiggy/pos/service/grpc/v1/LabelStyle;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LABEL_STYLE_ARRIVING_EARLY extends LabelStyle {

        @NotNull
        public static final LABEL_STYLE_ARRIVING_EARLY INSTANCE = new LABEL_STYLE_ARRIVING_EARLY();

        private LABEL_STYLE_ARRIVING_EARLY() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LABEL_STYLE_ARRIVING_EARLY);
        }

        public final int hashCode() {
            return -580385089;
        }

        public final String toString() {
            return "LABEL_STYLE_ARRIVING_EARLY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/LabelStyle$LABEL_STYLE_DELAYED;", "Lcom/swiggy/pos/service/grpc/v1/LabelStyle;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LABEL_STYLE_DELAYED extends LabelStyle {

        @NotNull
        public static final LABEL_STYLE_DELAYED INSTANCE = new LABEL_STYLE_DELAYED();

        private LABEL_STYLE_DELAYED() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LABEL_STYLE_DELAYED);
        }

        public final int hashCode() {
            return 1986523515;
        }

        public final String toString() {
            return "LABEL_STYLE_DELAYED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/LabelStyle$LABEL_STYLE_EARLY;", "Lcom/swiggy/pos/service/grpc/v1/LabelStyle;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LABEL_STYLE_EARLY extends LabelStyle {

        @NotNull
        public static final LABEL_STYLE_EARLY INSTANCE = new LABEL_STYLE_EARLY();

        private LABEL_STYLE_EARLY() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LABEL_STYLE_EARLY);
        }

        public final int hashCode() {
            return -707736132;
        }

        public final String toString() {
            return "LABEL_STYLE_EARLY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/LabelStyle$LABEL_STYLE_INVALID;", "Lcom/swiggy/pos/service/grpc/v1/LabelStyle;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LABEL_STYLE_INVALID extends LabelStyle {

        @NotNull
        public static final LABEL_STYLE_INVALID INSTANCE = new LABEL_STYLE_INVALID();

        private LABEL_STYLE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LABEL_STYLE_INVALID);
        }

        public final int hashCode() {
            return -1899007472;
        }

        public final String toString() {
            return "LABEL_STYLE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/LabelStyle$LABEL_STYLE_ON_TIME;", "Lcom/swiggy/pos/service/grpc/v1/LabelStyle;", "<init>", "()V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class LABEL_STYLE_ON_TIME extends LabelStyle {

        @NotNull
        public static final LABEL_STYLE_ON_TIME INSTANCE = new LABEL_STYLE_ON_TIME();

        private LABEL_STYLE_ON_TIME() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof LABEL_STYLE_ON_TIME);
        }

        public final int hashCode() {
            return -860077722;
        }

        public final String toString() {
            return "LABEL_STYLE_ON_TIME";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/pos/service/grpc/v1/LabelStyle$Unrecognized;", "Lcom/swiggy/pos/service/grpc/v1/LabelStyle;", "", "value", "<init>", "(I)V", "track-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends LabelStyle {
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

        @Override // com.swiggy.pos.service.grpc.v1.LabelStyle, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27034a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private LabelStyle(int i2) {
        this.f27034a = i2;
    }

    @NotNull
    public static final LabelStyle fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27034a() {
        return this.f27034a;
    }

    public /* synthetic */ LabelStyle(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
