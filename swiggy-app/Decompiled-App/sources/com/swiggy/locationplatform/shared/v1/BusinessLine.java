package com.swiggy.locationplatform.shared.v1;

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
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0006\u0007\b\t\n\u000b\f\rB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0007\u000e\u000f\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/swiggy/locationplatform/shared/v1/BusinessLine;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "BUSINESS_LINE_INVALID", "BUSINESS_LINE_ALL", "BUSINESS_LINE_FOOD", "BUSINESS_LINE_DAILY", "BUSINESS_LINE_STORES", "BUSINESS_LINE_GO", "Unrecognized", "Companion", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine$BUSINESS_LINE_ALL;", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine$BUSINESS_LINE_DAILY;", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine$BUSINESS_LINE_FOOD;", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine$BUSINESS_LINE_GO;", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine$BUSINESS_LINE_INVALID;", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine$BUSINESS_LINE_STORES;", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine$Unrecognized;", "location-platform-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BusinessLine implements WireEnum {

    @NotNull
    public static final ProtoAdapter<BusinessLine> ADAPTER = new a(q.a(BusinessLine.class), Syntax.PROTO_3, BUSINESS_LINE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26929a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/shared/v1/BusinessLine$BUSINESS_LINE_ALL;", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine;", "<init>", "()V", "location-platform-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_ALL extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_ALL INSTANCE = new BUSINESS_LINE_ALL();

        private BUSINESS_LINE_ALL() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_ALL);
        }

        public final int hashCode() {
            return 2093926334;
        }

        public final String toString() {
            return "BUSINESS_LINE_ALL";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/shared/v1/BusinessLine$BUSINESS_LINE_DAILY;", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine;", "<init>", "()V", "location-platform-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_DAILY extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_DAILY INSTANCE = new BUSINESS_LINE_DAILY();

        private BUSINESS_LINE_DAILY() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_DAILY);
        }

        public final int hashCode() {
            return -2074012426;
        }

        public final String toString() {
            return "BUSINESS_LINE_DAILY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/shared/v1/BusinessLine$BUSINESS_LINE_FOOD;", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine;", "<init>", "()V", "location-platform-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_FOOD extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_FOOD INSTANCE = new BUSINESS_LINE_FOOD();

        private BUSINESS_LINE_FOOD() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_FOOD);
        }

        public final int hashCode() {
            return 487358913;
        }

        public final String toString() {
            return "BUSINESS_LINE_FOOD";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/shared/v1/BusinessLine$BUSINESS_LINE_GO;", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine;", "<init>", "()V", "location-platform-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_GO extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_GO INSTANCE = new BUSINESS_LINE_GO();

        private BUSINESS_LINE_GO() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_GO);
        }

        public final int hashCode() {
            return 1868661515;
        }

        public final String toString() {
            return "BUSINESS_LINE_GO";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/shared/v1/BusinessLine$BUSINESS_LINE_INVALID;", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine;", "<init>", "()V", "location-platform-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_INVALID extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_INVALID INSTANCE = new BUSINESS_LINE_INVALID();

        private BUSINESS_LINE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_INVALID);
        }

        public final int hashCode() {
            return 265281940;
        }

        public final String toString() {
            return "BUSINESS_LINE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/locationplatform/shared/v1/BusinessLine$BUSINESS_LINE_STORES;", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine;", "<init>", "()V", "location-platform-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class BUSINESS_LINE_STORES extends BusinessLine {

        @NotNull
        public static final BUSINESS_LINE_STORES INSTANCE = new BUSINESS_LINE_STORES();

        private BUSINESS_LINE_STORES() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof BUSINESS_LINE_STORES);
        }

        public final int hashCode() {
            return 577292373;
        }

        public final String toString() {
            return "BUSINESS_LINE_STORES";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/shared/v1/BusinessLine$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "location-platform-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static BusinessLine a(int i2) {
            if (i2 == 0) {
                return BUSINESS_LINE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return BUSINESS_LINE_ALL.INSTANCE;
            }
            if (i2 == 2) {
                return BUSINESS_LINE_FOOD.INSTANCE;
            }
            if (i2 == 3) {
                return BUSINESS_LINE_DAILY.INSTANCE;
            }
            if (i2 != 4) {
                return i2 != 5 ? new Unrecognized(i2) : BUSINESS_LINE_GO.INSTANCE;
            }
            return BUSINESS_LINE_STORES.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/locationplatform/shared/v1/BusinessLine$Unrecognized;", "Lcom/swiggy/locationplatform/shared/v1/BusinessLine;", "", "value", "<init>", "(I)V", "location-platform-commons"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends BusinessLine {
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

        @Override // com.swiggy.locationplatform.shared.v1.BusinessLine, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26849a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private BusinessLine(int i2) {
        this.f26929a = i2;
    }

    @NotNull
    public static final BusinessLine fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26849a() {
        return this.f26929a;
    }

    public /* synthetic */ BusinessLine(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
