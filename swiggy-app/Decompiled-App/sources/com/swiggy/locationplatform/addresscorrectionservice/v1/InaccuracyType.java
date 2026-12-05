package com.swiggy.locationplatform.addresscorrectionservice.v1;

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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "INACCURACY_TYPE_INVALID", "INACCURACY_TYPE_MISSING", "INACCURACY_TYPE_INCORRECT", "Unrecognized", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType$INACCURACY_TYPE_INCORRECT;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType$INACCURACY_TYPE_INVALID;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType$INACCURACY_TYPE_MISSING;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType$Unrecognized;", "address-correction-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class InaccuracyType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<InaccuracyType> ADAPTER = new c(q.a(InaccuracyType.class), Syntax.PROTO_3, INACCURACY_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26914a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType$INACCURACY_TYPE_INCORRECT;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType;", "<init>", "()V", "address-correction-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INACCURACY_TYPE_INCORRECT extends InaccuracyType {

        @NotNull
        public static final INACCURACY_TYPE_INCORRECT INSTANCE = new INACCURACY_TYPE_INCORRECT();

        private INACCURACY_TYPE_INCORRECT() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INACCURACY_TYPE_INCORRECT);
        }

        public final int hashCode() {
            return 598987468;
        }

        public final String toString() {
            return "INACCURACY_TYPE_INCORRECT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType$INACCURACY_TYPE_INVALID;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType;", "<init>", "()V", "address-correction-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INACCURACY_TYPE_INVALID extends InaccuracyType {

        @NotNull
        public static final INACCURACY_TYPE_INVALID INSTANCE = new INACCURACY_TYPE_INVALID();

        private INACCURACY_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INACCURACY_TYPE_INVALID);
        }

        public final int hashCode() {
            return -733090082;
        }

        public final String toString() {
            return "INACCURACY_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType$INACCURACY_TYPE_MISSING;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType;", "<init>", "()V", "address-correction-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class INACCURACY_TYPE_MISSING extends InaccuracyType {

        @NotNull
        public static final INACCURACY_TYPE_MISSING INSTANCE = new INACCURACY_TYPE_MISSING();

        private INACCURACY_TYPE_MISSING() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof INACCURACY_TYPE_MISSING);
        }

        public final int hashCode() {
            return -1623425459;
        }

        public final String toString() {
            return "INACCURACY_TYPE_MISSING";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType$Unrecognized;", "Lcom/swiggy/locationplatform/addresscorrectionservice/v1/InaccuracyType;", "", "value", "<init>", "(I)V", "address-correction-service"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends InaccuracyType {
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

        @Override // com.swiggy.locationplatform.addresscorrectionservice.v1.InaccuracyType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26925a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private InaccuracyType(int i2) {
        this.f26914a = i2;
    }

    @NotNull
    public static final InaccuracyType fromValue(int i2) {
        if (i2 == 0) {
            return INACCURACY_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : INACCURACY_TYPE_INCORRECT.INSTANCE;
        }
        return INACCURACY_TYPE_MISSING.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26925a() {
        return this.f26914a;
    }

    public /* synthetic */ InaccuracyType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
