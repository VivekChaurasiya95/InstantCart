package com.swiggy.platform.shared.money.v1;

import androidx.camera.camera2.internal.l;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/swiggy/platform/shared/money/v1/CurrencyCode;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CURRENCY_CODE_INVALID", "CURRENCY_CODE_INR", "Unrecognized", "Lcom/swiggy/platform/shared/money/v1/CurrencyCode$CURRENCY_CODE_INR;", "Lcom/swiggy/platform/shared/money/v1/CurrencyCode$CURRENCY_CODE_INVALID;", "Lcom/swiggy/platform/shared/money/v1/CurrencyCode$Unrecognized;", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@d
public abstract class CurrencyCode implements WireEnum {

    @NotNull
    public static final ProtoAdapter<CurrencyCode> ADAPTER = new a(q.a(CurrencyCode.class), Syntax.PROTO_3, CURRENCY_CODE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27027a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/money/v1/CurrencyCode$CURRENCY_CODE_INR;", "Lcom/swiggy/platform/shared/money/v1/CurrencyCode;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CURRENCY_CODE_INR extends CurrencyCode {

        @NotNull
        public static final CURRENCY_CODE_INR INSTANCE = new CURRENCY_CODE_INR();

        private CURRENCY_CODE_INR() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CURRENCY_CODE_INR);
        }

        public final int hashCode() {
            return 1405888067;
        }

        public final String toString() {
            return "CURRENCY_CODE_INR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/platform/shared/money/v1/CurrencyCode$CURRENCY_CODE_INVALID;", "Lcom/swiggy/platform/shared/money/v1/CurrencyCode;", "<init>", "()V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CURRENCY_CODE_INVALID extends CurrencyCode {

        @NotNull
        public static final CURRENCY_CODE_INVALID INSTANCE = new CURRENCY_CODE_INVALID();

        private CURRENCY_CODE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CURRENCY_CODE_INVALID);
        }

        public final int hashCode() {
            return -1454351027;
        }

        public final String toString() {
            return "CURRENCY_CODE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/platform/shared/money/v1/CurrencyCode$Unrecognized;", "Lcom/swiggy/platform/shared/money/v1/CurrencyCode;", "", "value", "<init>", "(I)V", "bundle-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends CurrencyCode {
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

        @Override // com.swiggy.platform.shared.money.v1.CurrencyCode, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27025a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private CurrencyCode(int i2) {
        this.f27027a = i2;
    }

    @NotNull
    public static final CurrencyCode fromValue(int i2) {
        if (i2 != 0) {
            return i2 != 1 ? new Unrecognized(i2) : CURRENCY_CODE_INR.INSTANCE;
        }
        return CURRENCY_CODE_INVALID.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27025a() {
        return this.f27027a;
    }

    public /* synthetic */ CurrencyCode(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
