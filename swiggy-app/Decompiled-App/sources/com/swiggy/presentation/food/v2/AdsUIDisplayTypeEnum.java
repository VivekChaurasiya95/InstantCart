package com.swiggy.presentation.food.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "ADS_UI_DISPLAY_TYPE_ENUM_INVALID", "ADS_UI_DISPLAY_TYPE_ENUM_DEFAULT", "ADS_UI_DISPLAY_TYPE_ENUM_DIFFERENTIATED", "Unrecognized", "Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum$ADS_UI_DISPLAY_TYPE_ENUM_DEFAULT;", "Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum$ADS_UI_DISPLAY_TYPE_ENUM_DIFFERENTIATED;", "Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum$ADS_UI_DISPLAY_TYPE_ENUM_INVALID;", "Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum$Unrecognized;", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class AdsUIDisplayTypeEnum implements WireEnum {

    @NotNull
    public static final ProtoAdapter<AdsUIDisplayTypeEnum> ADAPTER = new o(kotlin.jvm.internal.q.a(AdsUIDisplayTypeEnum.class), Syntax.PROTO_3, ADS_UI_DISPLAY_TYPE_ENUM_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27077a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum$ADS_UI_DISPLAY_TYPE_ENUM_DEFAULT;", "Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADS_UI_DISPLAY_TYPE_ENUM_DEFAULT extends AdsUIDisplayTypeEnum {

        @NotNull
        public static final ADS_UI_DISPLAY_TYPE_ENUM_DEFAULT INSTANCE = new ADS_UI_DISPLAY_TYPE_ENUM_DEFAULT();

        private ADS_UI_DISPLAY_TYPE_ENUM_DEFAULT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADS_UI_DISPLAY_TYPE_ENUM_DEFAULT);
        }

        public final int hashCode() {
            return 1632122235;
        }

        public final String toString() {
            return "ADS_UI_DISPLAY_TYPE_ENUM_DEFAULT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum$ADS_UI_DISPLAY_TYPE_ENUM_DIFFERENTIATED;", "Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADS_UI_DISPLAY_TYPE_ENUM_DIFFERENTIATED extends AdsUIDisplayTypeEnum {

        @NotNull
        public static final ADS_UI_DISPLAY_TYPE_ENUM_DIFFERENTIATED INSTANCE = new ADS_UI_DISPLAY_TYPE_ENUM_DIFFERENTIATED();

        private ADS_UI_DISPLAY_TYPE_ENUM_DIFFERENTIATED() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADS_UI_DISPLAY_TYPE_ENUM_DIFFERENTIATED);
        }

        public final int hashCode() {
            return 405331656;
        }

        public final String toString() {
            return "ADS_UI_DISPLAY_TYPE_ENUM_DIFFERENTIATED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum$ADS_UI_DISPLAY_TYPE_ENUM_INVALID;", "Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum;", "<init>", "()V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ADS_UI_DISPLAY_TYPE_ENUM_INVALID extends AdsUIDisplayTypeEnum {

        @NotNull
        public static final ADS_UI_DISPLAY_TYPE_ENUM_INVALID INSTANCE = new ADS_UI_DISPLAY_TYPE_ENUM_INVALID();

        private ADS_UI_DISPLAY_TYPE_ENUM_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof ADS_UI_DISPLAY_TYPE_ENUM_INVALID);
        }

        public final int hashCode() {
            return 2047103281;
        }

        public final String toString() {
            return "ADS_UI_DISPLAY_TYPE_ENUM_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum$Unrecognized;", "Lcom/swiggy/presentation/food/v2/AdsUIDisplayTypeEnum;", "", "value", "<init>", "(I)V", "food"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends AdsUIDisplayTypeEnum {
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

        @Override // com.swiggy.presentation.food.v2.AdsUIDisplayTypeEnum, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27077a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private AdsUIDisplayTypeEnum(int i2) {
        this.f27077a = i2;
    }

    @NotNull
    public static final AdsUIDisplayTypeEnum fromValue(int i2) {
        if (i2 == 0) {
            return ADS_UI_DISPLAY_TYPE_ENUM_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : ADS_UI_DISPLAY_TYPE_ENUM_DIFFERENTIATED.INSTANCE;
        }
        return ADS_UI_DISPLAY_TYPE_ENUM_DEFAULT.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27077a() {
        return this.f27077a;
    }

    public /* synthetic */ AdsUIDisplayTypeEnum(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
