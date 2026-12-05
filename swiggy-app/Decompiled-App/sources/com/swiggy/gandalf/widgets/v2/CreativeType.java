package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CREATIVE_TYPE_INVALID", "CREATIVE_TYPE_IMAGE", "CREATIVE_TYPE_LOTTE", "CREATIVE_TYPE_VIDEO", "CREATIVE_TYPE_ICON", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/CreativeType$CREATIVE_TYPE_ICON;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType$CREATIVE_TYPE_IMAGE;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType$CREATIVE_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType$CREATIVE_TYPE_LOTTE;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType$CREATIVE_TYPE_VIDEO;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CreativeType implements WireEnum {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26706a;
    public static final Companion b = new Companion();

    @NotNull
    public static final ProtoAdapter<CreativeType> ADAPTER = new a5(kotlin.jvm.internal.q.a(CreativeType.class), Syntax.PROTO_3, CREATIVE_TYPE_INVALID.INSTANCE);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CreativeType$CREATIVE_TYPE_ICON;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CREATIVE_TYPE_ICON extends CreativeType {

        @NotNull
        public static final CREATIVE_TYPE_ICON INSTANCE = new CREATIVE_TYPE_ICON();

        private CREATIVE_TYPE_ICON() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CREATIVE_TYPE_ICON);
        }

        public final int hashCode() {
            return 1834090928;
        }

        public final String toString() {
            return "CREATIVE_TYPE_ICON";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CreativeType$CREATIVE_TYPE_IMAGE;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CREATIVE_TYPE_IMAGE extends CreativeType {

        @NotNull
        public static final CREATIVE_TYPE_IMAGE INSTANCE = new CREATIVE_TYPE_IMAGE();

        private CREATIVE_TYPE_IMAGE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CREATIVE_TYPE_IMAGE);
        }

        public final int hashCode() {
            return 1022528228;
        }

        public final String toString() {
            return "CREATIVE_TYPE_IMAGE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CreativeType$CREATIVE_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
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
            return -850030272;
        }

        public final String toString() {
            return "CREATIVE_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CreativeType$CREATIVE_TYPE_LOTTE;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CREATIVE_TYPE_LOTTE extends CreativeType {

        @NotNull
        public static final CREATIVE_TYPE_LOTTE INSTANCE = new CREATIVE_TYPE_LOTTE();

        private CREATIVE_TYPE_LOTTE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CREATIVE_TYPE_LOTTE);
        }

        public final int hashCode() {
            return 1025377035;
        }

        public final String toString() {
            return "CREATIVE_TYPE_LOTTE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CreativeType$CREATIVE_TYPE_VIDEO;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CREATIVE_TYPE_VIDEO extends CreativeType {

        @NotNull
        public static final CREATIVE_TYPE_VIDEO INSTANCE = new CREATIVE_TYPE_VIDEO();

        private CREATIVE_TYPE_VIDEO() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CREATIVE_TYPE_VIDEO);
        }

        public final int hashCode() {
            return 1034417668;
        }

        public final String toString() {
            return "CREATIVE_TYPE_VIDEO";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CreativeType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static CreativeType a(int i2) {
            if (i2 == 0) {
                return CREATIVE_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return CREATIVE_TYPE_IMAGE.INSTANCE;
            }
            if (i2 == 2) {
                return CREATIVE_TYPE_LOTTE.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : CREATIVE_TYPE_ICON.INSTANCE;
            }
            return CREATIVE_TYPE_VIDEO.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CreativeType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/CreativeType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends CreativeType {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f26707c;

        public Unrecognized(int i2) {
            super(i2, null);
            this.f26707c = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Unrecognized) && this.f26707c == ((Unrecognized) obj).f26707c;
        }

        @Override // com.swiggy.gandalf.widgets.v2.CreativeType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26706a() {
            return this.f26707c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f26707c);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.f26707c, "Unrecognized(value=", ")");
        }
    }

    private CreativeType(int i2) {
        this.f26706a = i2;
    }

    @NotNull
    public static final CreativeType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26706a() {
        return this.f26706a;
    }

    public /* synthetic */ CreativeType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
