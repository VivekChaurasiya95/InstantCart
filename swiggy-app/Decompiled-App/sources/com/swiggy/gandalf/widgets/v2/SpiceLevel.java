package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SpiceLevel;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "SPICE_LEVEL_INVALID", "SPICE_LEVEL_NONSPICY", "SPICE_LEVEL_MEDIUMSPICY", "SPICE_LEVEL_VERYSPICY", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/SpiceLevel$SPICE_LEVEL_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SpiceLevel$SPICE_LEVEL_MEDIUMSPICY;", "Lcom/swiggy/gandalf/widgets/v2/SpiceLevel$SPICE_LEVEL_NONSPICY;", "Lcom/swiggy/gandalf/widgets/v2/SpiceLevel$SPICE_LEVEL_VERYSPICY;", "Lcom/swiggy/gandalf/widgets/v2/SpiceLevel$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class SpiceLevel implements WireEnum {

    @NotNull
    public static final ProtoAdapter<SpiceLevel> ADAPTER = new zl(kotlin.jvm.internal.q.a(SpiceLevel.class), Syntax.PROTO_3, SPICE_LEVEL_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26797a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SpiceLevel$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/SpiceLevel;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static SpiceLevel a(int i2) {
            if (i2 == 0) {
                return SPICE_LEVEL_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return SPICE_LEVEL_NONSPICY.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : SPICE_LEVEL_VERYSPICY.INSTANCE;
            }
            return SPICE_LEVEL_MEDIUMSPICY.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SpiceLevel$SPICE_LEVEL_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/SpiceLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SPICE_LEVEL_INVALID extends SpiceLevel {

        @NotNull
        public static final SPICE_LEVEL_INVALID INSTANCE = new SPICE_LEVEL_INVALID();

        private SPICE_LEVEL_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SPICE_LEVEL_INVALID);
        }

        public final int hashCode() {
            return 1051243158;
        }

        public final String toString() {
            return "SPICE_LEVEL_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SpiceLevel$SPICE_LEVEL_MEDIUMSPICY;", "Lcom/swiggy/gandalf/widgets/v2/SpiceLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SPICE_LEVEL_MEDIUMSPICY extends SpiceLevel {

        @NotNull
        public static final SPICE_LEVEL_MEDIUMSPICY INSTANCE = new SPICE_LEVEL_MEDIUMSPICY();

        private SPICE_LEVEL_MEDIUMSPICY() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SPICE_LEVEL_MEDIUMSPICY);
        }

        public final int hashCode() {
            return -228773396;
        }

        public final String toString() {
            return "SPICE_LEVEL_MEDIUMSPICY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SpiceLevel$SPICE_LEVEL_NONSPICY;", "Lcom/swiggy/gandalf/widgets/v2/SpiceLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SPICE_LEVEL_NONSPICY extends SpiceLevel {

        @NotNull
        public static final SPICE_LEVEL_NONSPICY INSTANCE = new SPICE_LEVEL_NONSPICY();

        private SPICE_LEVEL_NONSPICY() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SPICE_LEVEL_NONSPICY);
        }

        public final int hashCode() {
            return -971870314;
        }

        public final String toString() {
            return "SPICE_LEVEL_NONSPICY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SpiceLevel$SPICE_LEVEL_VERYSPICY;", "Lcom/swiggy/gandalf/widgets/v2/SpiceLevel;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class SPICE_LEVEL_VERYSPICY extends SpiceLevel {

        @NotNull
        public static final SPICE_LEVEL_VERYSPICY INSTANCE = new SPICE_LEVEL_VERYSPICY();

        private SPICE_LEVEL_VERYSPICY() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof SPICE_LEVEL_VERYSPICY);
        }

        public final int hashCode() {
            return 1838597259;
        }

        public final String toString() {
            return "SPICE_LEVEL_VERYSPICY";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/SpiceLevel$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/SpiceLevel;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends SpiceLevel {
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

        @Override // com.swiggy.gandalf.widgets.v2.SpiceLevel, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26874a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private SpiceLevel(int i2) {
        this.f26797a = i2;
    }

    @NotNull
    public static final SpiceLevel fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26874a() {
        return this.f26797a;
    }

    public /* synthetic */ SpiceLevel(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
