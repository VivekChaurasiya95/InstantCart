package com.swiggy.just.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/just/v1/PreselectStatus;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "PRESELECT_STATUS_INVALID", "PRESELECT_STATUS_PRESELECTED", "PRESELECT_STATUS_NOT_PRESELECTED", "PRESELECT_STATUS_DISABLED", "Unrecognized", "Companion", "Lcom/swiggy/just/v1/PreselectStatus$PRESELECT_STATUS_DISABLED;", "Lcom/swiggy/just/v1/PreselectStatus$PRESELECT_STATUS_INVALID;", "Lcom/swiggy/just/v1/PreselectStatus$PRESELECT_STATUS_NOT_PRESELECTED;", "Lcom/swiggy/just/v1/PreselectStatus$PRESELECT_STATUS_PRESELECTED;", "Lcom/swiggy/just/v1/PreselectStatus$Unrecognized;", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class PreselectStatus implements WireEnum {

    @NotNull
    public static final ProtoAdapter<PreselectStatus> ADAPTER = new c0(kotlin.jvm.internal.q.a(PreselectStatus.class), Syntax.PROTO_3, PRESELECT_STATUS_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26907a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/just/v1/PreselectStatus$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/just/v1/PreselectStatus;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static PreselectStatus a(int i2) {
            if (i2 == 0) {
                return PRESELECT_STATUS_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return PRESELECT_STATUS_PRESELECTED.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : PRESELECT_STATUS_DISABLED.INSTANCE;
            }
            return PRESELECT_STATUS_NOT_PRESELECTED.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/PreselectStatus$PRESELECT_STATUS_DISABLED;", "Lcom/swiggy/just/v1/PreselectStatus;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PRESELECT_STATUS_DISABLED extends PreselectStatus {

        @NotNull
        public static final PRESELECT_STATUS_DISABLED INSTANCE = new PRESELECT_STATUS_DISABLED();

        private PRESELECT_STATUS_DISABLED() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PRESELECT_STATUS_DISABLED);
        }

        public final int hashCode() {
            return -352981778;
        }

        public final String toString() {
            return "PRESELECT_STATUS_DISABLED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/PreselectStatus$PRESELECT_STATUS_INVALID;", "Lcom/swiggy/just/v1/PreselectStatus;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PRESELECT_STATUS_INVALID extends PreselectStatus {

        @NotNull
        public static final PRESELECT_STATUS_INVALID INSTANCE = new PRESELECT_STATUS_INVALID();

        private PRESELECT_STATUS_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PRESELECT_STATUS_INVALID);
        }

        public final int hashCode() {
            return 1524016421;
        }

        public final String toString() {
            return "PRESELECT_STATUS_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/PreselectStatus$PRESELECT_STATUS_NOT_PRESELECTED;", "Lcom/swiggy/just/v1/PreselectStatus;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PRESELECT_STATUS_NOT_PRESELECTED extends PreselectStatus {

        @NotNull
        public static final PRESELECT_STATUS_NOT_PRESELECTED INSTANCE = new PRESELECT_STATUS_NOT_PRESELECTED();

        private PRESELECT_STATUS_NOT_PRESELECTED() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PRESELECT_STATUS_NOT_PRESELECTED);
        }

        public final int hashCode() {
            return 1330640864;
        }

        public final String toString() {
            return "PRESELECT_STATUS_NOT_PRESELECTED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/just/v1/PreselectStatus$PRESELECT_STATUS_PRESELECTED;", "Lcom/swiggy/just/v1/PreselectStatus;", "<init>", "()V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PRESELECT_STATUS_PRESELECTED extends PreselectStatus {

        @NotNull
        public static final PRESELECT_STATUS_PRESELECTED INSTANCE = new PRESELECT_STATUS_PRESELECTED();

        private PRESELECT_STATUS_PRESELECTED() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PRESELECT_STATUS_PRESELECTED);
        }

        public final int hashCode() {
            return 45528684;
        }

        public final String toString() {
            return "PRESELECT_STATUS_PRESELECTED";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/just/v1/PreselectStatus$Unrecognized;", "Lcom/swiggy/just/v1/PreselectStatus;", "", "value", "<init>", "(I)V", "just"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends PreselectStatus {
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

        @Override // com.swiggy.just.v1.PreselectStatus, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26908a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private PreselectStatus(int i2) {
        this.f26907a = i2;
    }

    @NotNull
    public static final PreselectStatus fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26908a() {
        return this.f26907a;
    }

    public /* synthetic */ PreselectStatus(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
