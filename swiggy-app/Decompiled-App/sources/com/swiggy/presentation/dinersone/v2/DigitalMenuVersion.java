package com.swiggy.presentation.dinersone.v2;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "DIGITAL_MENU_VERSION_INVALID", "DIGITAL_MENU_VERSION_V1", "DIGITAL_MENU_VERSION_V2", "Unrecognized", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion$DIGITAL_MENU_VERSION_INVALID;", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion$DIGITAL_MENU_VERSION_V1;", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion$DIGITAL_MENU_VERSION_V2;", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion$Unrecognized;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DigitalMenuVersion implements WireEnum {

    @NotNull
    public static final ProtoAdapter<DigitalMenuVersion> ADAPTER = new e(q.a(DigitalMenuVersion.class), Syntax.PROTO_3, DIGITAL_MENU_VERSION_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27068a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion$DIGITAL_MENU_VERSION_INVALID;", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DIGITAL_MENU_VERSION_INVALID extends DigitalMenuVersion {

        @NotNull
        public static final DIGITAL_MENU_VERSION_INVALID INSTANCE = new DIGITAL_MENU_VERSION_INVALID();

        private DIGITAL_MENU_VERSION_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DIGITAL_MENU_VERSION_INVALID);
        }

        public final int hashCode() {
            return 498575870;
        }

        public final String toString() {
            return "DIGITAL_MENU_VERSION_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion$DIGITAL_MENU_VERSION_V1;", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DIGITAL_MENU_VERSION_V1 extends DigitalMenuVersion {

        @NotNull
        public static final DIGITAL_MENU_VERSION_V1 INSTANCE = new DIGITAL_MENU_VERSION_V1();

        private DIGITAL_MENU_VERSION_V1() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DIGITAL_MENU_VERSION_V1);
        }

        public final int hashCode() {
            return 44343828;
        }

        public final String toString() {
            return "DIGITAL_MENU_VERSION_V1";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion$DIGITAL_MENU_VERSION_V2;", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DIGITAL_MENU_VERSION_V2 extends DigitalMenuVersion {

        @NotNull
        public static final DIGITAL_MENU_VERSION_V2 INSTANCE = new DIGITAL_MENU_VERSION_V2();

        private DIGITAL_MENU_VERSION_V2() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof DIGITAL_MENU_VERSION_V2);
        }

        public final int hashCode() {
            return 44343829;
        }

        public final String toString() {
            return "DIGITAL_MENU_VERSION_V2";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v2/DigitalMenuVersion;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends DigitalMenuVersion {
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

        @Override // com.swiggy.presentation.dinersone.v2.DigitalMenuVersion, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27043a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private DigitalMenuVersion(int i2) {
        this.f27068a = i2;
    }

    @NotNull
    public static final DigitalMenuVersion fromValue(int i2) {
        if (i2 == 0) {
            return DIGITAL_MENU_VERSION_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : DIGITAL_MENU_VERSION_V2.INSTANCE;
        }
        return DIGITAL_MENU_VERSION_V1.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27043a() {
        return this.f27068a;
    }

    public /* synthetic */ DigitalMenuVersion(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
