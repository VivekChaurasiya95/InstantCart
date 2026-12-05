package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "PAST_ORDER_ICON_ENUM_INVALID", "PAST_ORDER_ICON_ENUM_STAR", "PAST_ORDER_ICON_ENUM_DELIVERED", "PAST_ORDER_ICON_ENUM_CANCELLED", "PAST_ORDER_ICON_ENUM_RIGHT_ARROW", "PAST_ORDER_ICON_ENUM_DOTTED_LINE", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$PAST_ORDER_ICON_ENUM_CANCELLED;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$PAST_ORDER_ICON_ENUM_DELIVERED;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$PAST_ORDER_ICON_ENUM_DOTTED_LINE;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$PAST_ORDER_ICON_ENUM_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$PAST_ORDER_ICON_ENUM_RIGHT_ARROW;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$PAST_ORDER_ICON_ENUM_STAR;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class PastOrderIconEnum implements WireEnum {

    @NotNull
    public static final ProtoAdapter<PastOrderIconEnum> ADAPTER = new lh(kotlin.jvm.internal.q.a(PastOrderIconEnum.class), Syntax.PROTO_3, PAST_ORDER_ICON_ENUM_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26775a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static PastOrderIconEnum a(int i2) {
            if (i2 == 0) {
                return PAST_ORDER_ICON_ENUM_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return PAST_ORDER_ICON_ENUM_STAR.INSTANCE;
            }
            if (i2 == 2) {
                return PAST_ORDER_ICON_ENUM_DELIVERED.INSTANCE;
            }
            if (i2 == 3) {
                return PAST_ORDER_ICON_ENUM_CANCELLED.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : PAST_ORDER_ICON_ENUM_DOTTED_LINE.INSTANCE;
            }
            return PAST_ORDER_ICON_ENUM_RIGHT_ARROW.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$PAST_ORDER_ICON_ENUM_CANCELLED;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAST_ORDER_ICON_ENUM_CANCELLED extends PastOrderIconEnum {

        @NotNull
        public static final PAST_ORDER_ICON_ENUM_CANCELLED INSTANCE = new PAST_ORDER_ICON_ENUM_CANCELLED();

        private PAST_ORDER_ICON_ENUM_CANCELLED() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAST_ORDER_ICON_ENUM_CANCELLED);
        }

        public final int hashCode() {
            return 1304537366;
        }

        public final String toString() {
            return "PAST_ORDER_ICON_ENUM_CANCELLED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$PAST_ORDER_ICON_ENUM_DELIVERED;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAST_ORDER_ICON_ENUM_DELIVERED extends PastOrderIconEnum {

        @NotNull
        public static final PAST_ORDER_ICON_ENUM_DELIVERED INSTANCE = new PAST_ORDER_ICON_ENUM_DELIVERED();

        private PAST_ORDER_ICON_ENUM_DELIVERED() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAST_ORDER_ICON_ENUM_DELIVERED);
        }

        public final int hashCode() {
            return 585621577;
        }

        public final String toString() {
            return "PAST_ORDER_ICON_ENUM_DELIVERED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$PAST_ORDER_ICON_ENUM_DOTTED_LINE;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAST_ORDER_ICON_ENUM_DOTTED_LINE extends PastOrderIconEnum {

        @NotNull
        public static final PAST_ORDER_ICON_ENUM_DOTTED_LINE INSTANCE = new PAST_ORDER_ICON_ENUM_DOTTED_LINE();

        private PAST_ORDER_ICON_ENUM_DOTTED_LINE() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAST_ORDER_ICON_ENUM_DOTTED_LINE);
        }

        public final int hashCode() {
            return 668694414;
        }

        public final String toString() {
            return "PAST_ORDER_ICON_ENUM_DOTTED_LINE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$PAST_ORDER_ICON_ENUM_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAST_ORDER_ICON_ENUM_INVALID extends PastOrderIconEnum {

        @NotNull
        public static final PAST_ORDER_ICON_ENUM_INVALID INSTANCE = new PAST_ORDER_ICON_ENUM_INVALID();

        private PAST_ORDER_ICON_ENUM_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAST_ORDER_ICON_ENUM_INVALID);
        }

        public final int hashCode() {
            return 1607574268;
        }

        public final String toString() {
            return "PAST_ORDER_ICON_ENUM_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$PAST_ORDER_ICON_ENUM_RIGHT_ARROW;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAST_ORDER_ICON_ENUM_RIGHT_ARROW extends PastOrderIconEnum {

        @NotNull
        public static final PAST_ORDER_ICON_ENUM_RIGHT_ARROW INSTANCE = new PAST_ORDER_ICON_ENUM_RIGHT_ARROW();

        private PAST_ORDER_ICON_ENUM_RIGHT_ARROW() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAST_ORDER_ICON_ENUM_RIGHT_ARROW);
        }

        public final int hashCode() {
            return 1921599115;
        }

        public final String toString() {
            return "PAST_ORDER_ICON_ENUM_RIGHT_ARROW";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$PAST_ORDER_ICON_ENUM_STAR;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PAST_ORDER_ICON_ENUM_STAR extends PastOrderIconEnum {

        @NotNull
        public static final PAST_ORDER_ICON_ENUM_STAR INSTANCE = new PAST_ORDER_ICON_ENUM_STAR();

        private PAST_ORDER_ICON_ENUM_STAR() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PAST_ORDER_ICON_ENUM_STAR);
        }

        public final int hashCode() {
            return 2042524493;
        }

        public final String toString() {
            return "PAST_ORDER_ICON_ENUM_STAR";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/PastOrderIconEnum;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends PastOrderIconEnum {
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

        @Override // com.swiggy.gandalf.widgets.v2.PastOrderIconEnum, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26775a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private PastOrderIconEnum(int i2) {
        this.f26775a = i2;
    }

    @NotNull
    public static final PastOrderIconEnum fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26775a() {
        return this.f26775a;
    }

    public /* synthetic */ PastOrderIconEnum(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
