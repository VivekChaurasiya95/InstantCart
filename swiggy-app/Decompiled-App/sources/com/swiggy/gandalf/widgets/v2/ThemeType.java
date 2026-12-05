package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "THEME_TYPE_INVALID", "THEME_TYPE_INACTIVE", "THEME_TYPE_ACTIVE", "THEME_TYPE_DARK", "THEME_TYPE_LIGHT", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/ThemeType$THEME_TYPE_ACTIVE;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType$THEME_TYPE_DARK;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType$THEME_TYPE_INACTIVE;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType$THEME_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType$THEME_TYPE_LIGHT;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ThemeType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ThemeType> ADAPTER = new lp(kotlin.jvm.internal.q.a(ThemeType.class), Syntax.PROTO_3, THEME_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26811a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ThemeType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static ThemeType a(int i2) {
            if (i2 == 0) {
                return THEME_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return THEME_TYPE_INACTIVE.INSTANCE;
            }
            if (i2 == 2) {
                return THEME_TYPE_ACTIVE.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : THEME_TYPE_LIGHT.INSTANCE;
            }
            return THEME_TYPE_DARK.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ThemeType$THEME_TYPE_ACTIVE;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class THEME_TYPE_ACTIVE extends ThemeType {

        @NotNull
        public static final THEME_TYPE_ACTIVE INSTANCE = new THEME_TYPE_ACTIVE();

        private THEME_TYPE_ACTIVE() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof THEME_TYPE_ACTIVE);
        }

        public final int hashCode() {
            return 625103207;
        }

        public final String toString() {
            return "THEME_TYPE_ACTIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ThemeType$THEME_TYPE_DARK;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class THEME_TYPE_DARK extends ThemeType {

        @NotNull
        public static final THEME_TYPE_DARK INSTANCE = new THEME_TYPE_DARK();

        private THEME_TYPE_DARK() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof THEME_TYPE_DARK);
        }

        public final int hashCode() {
            return -669652457;
        }

        public final String toString() {
            return "THEME_TYPE_DARK";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ThemeType$THEME_TYPE_INACTIVE;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class THEME_TYPE_INACTIVE extends ThemeType {

        @NotNull
        public static final THEME_TYPE_INACTIVE INSTANCE = new THEME_TYPE_INACTIVE();

        private THEME_TYPE_INACTIVE() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof THEME_TYPE_INACTIVE);
        }

        public final int hashCode() {
            return 1109399180;
        }

        public final String toString() {
            return "THEME_TYPE_INACTIVE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ThemeType$THEME_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class THEME_TYPE_INVALID extends ThemeType {

        @NotNull
        public static final THEME_TYPE_INVALID INSTANCE = new THEME_TYPE_INVALID();

        private THEME_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof THEME_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1024945046;
        }

        public final String toString() {
            return "THEME_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ThemeType$THEME_TYPE_LIGHT;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class THEME_TYPE_LIGHT extends ThemeType {

        @NotNull
        public static final THEME_TYPE_LIGHT INSTANCE = new THEME_TYPE_LIGHT();

        private THEME_TYPE_LIGHT() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof THEME_TYPE_LIGHT);
        }

        public final int hashCode() {
            return 723226229;
        }

        public final String toString() {
            return "THEME_TYPE_LIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ThemeType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ThemeType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ThemeType {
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

        @Override // com.swiggy.gandalf.widgets.v2.ThemeType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26811a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ThemeType(int i2) {
        this.f26811a = i2;
    }

    @NotNull
    public static final ThemeType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26811a() {
        return this.f26811a;
    }

    public /* synthetic */ ThemeType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
