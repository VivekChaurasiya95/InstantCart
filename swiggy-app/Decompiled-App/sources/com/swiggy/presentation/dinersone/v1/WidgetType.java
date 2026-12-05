package com.swiggy.presentation.dinersone.v1;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0011\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016B\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0010\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&¨\u0006'"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "WIDGET_TYPE_INVALID", "WIDGET_TYPE_SIMILAR", "WIDGET_TYPE_TOP_10", "WIDGET_TYPE_FAVOURITE", "WIDGET_TYPE_NEARBY", "WIDGET_TYPE_NEARBY_PAY", "WIDGET_TYPE_FEATURED", "WIDGET_TYPE_TRENDING", "WIDGET_TYPE_GENERIC_LARGE", "WIDGET_TYPE_NEARBY_PAY_CX", "WIDGET_TYPE_NEARBY_PAY_CX_SINGLE", in.swiggy.android.tejas.feature.dineout.restaurantcollection.c.GENERIC_SMALL_WIDGET_TYPE_NAME, "WIDGET_TYPE_GENERIC_LARGE_V2", "WIDGET_TYPE_GENERIC_PAGER", "WIDGET_TYPE_SUGGESTION", "Unrecognized", "Companion", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_FAVOURITE;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_FEATURED;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_GENERIC_LARGE;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_GENERIC_LARGE_V2;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_GENERIC_PAGER;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_GENERIC_SMALL;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_NEARBY;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_NEARBY_PAY;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_NEARBY_PAY_CX;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_NEARBY_PAY_CX_SINGLE;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_SIMILAR;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_SUGGESTION;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_TOP_10;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_TRENDING;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class WidgetType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<WidgetType> ADAPTER = new g4(kotlin.jvm.internal.q.a(WidgetType.class), Syntax.PROTO_3, WIDGET_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27061a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static WidgetType a(int i2) {
            switch (i2) {
                case 0:
                    return WIDGET_TYPE_INVALID.INSTANCE;
                case 1:
                    return WIDGET_TYPE_SIMILAR.INSTANCE;
                case 2:
                    return WIDGET_TYPE_TOP_10.INSTANCE;
                case 3:
                    return WIDGET_TYPE_FAVOURITE.INSTANCE;
                case 4:
                    return WIDGET_TYPE_NEARBY.INSTANCE;
                case 5:
                    return WIDGET_TYPE_NEARBY_PAY.INSTANCE;
                case 6:
                    return WIDGET_TYPE_FEATURED.INSTANCE;
                case 7:
                    return WIDGET_TYPE_TRENDING.INSTANCE;
                case 8:
                    return WIDGET_TYPE_GENERIC_LARGE.INSTANCE;
                case 9:
                    return WIDGET_TYPE_NEARBY_PAY_CX.INSTANCE;
                case 10:
                    return WIDGET_TYPE_NEARBY_PAY_CX_SINGLE.INSTANCE;
                case 11:
                    return WIDGET_TYPE_GENERIC_SMALL.INSTANCE;
                case 12:
                    return WIDGET_TYPE_GENERIC_LARGE_V2.INSTANCE;
                case 13:
                    return WIDGET_TYPE_GENERIC_PAGER.INSTANCE;
                case 14:
                    return WIDGET_TYPE_SUGGESTION.INSTANCE;
                default:
                    return new Unrecognized(i2);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$Unrecognized;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "", "value", "<init>", "(I)V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends WidgetType {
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

        @Override // com.swiggy.presentation.dinersone.v1.WidgetType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF27031a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_FAVOURITE;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_FAVOURITE extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_FAVOURITE INSTANCE = new WIDGET_TYPE_FAVOURITE();

        private WIDGET_TYPE_FAVOURITE() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_FAVOURITE);
        }

        public final int hashCode() {
            return 1082074070;
        }

        public final String toString() {
            return "WIDGET_TYPE_FAVOURITE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_FEATURED;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_FEATURED extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_FEATURED INSTANCE = new WIDGET_TYPE_FEATURED();

        private WIDGET_TYPE_FEATURED() {
            super(6, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_FEATURED);
        }

        public final int hashCode() {
            return 910115649;
        }

        public final String toString() {
            return "WIDGET_TYPE_FEATURED";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_GENERIC_LARGE;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GENERIC_LARGE extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GENERIC_LARGE INSTANCE = new WIDGET_TYPE_GENERIC_LARGE();

        private WIDGET_TYPE_GENERIC_LARGE() {
            super(8, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GENERIC_LARGE);
        }

        public final int hashCode() {
            return 795630432;
        }

        public final String toString() {
            return "WIDGET_TYPE_GENERIC_LARGE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_GENERIC_LARGE_V2;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GENERIC_LARGE_V2 extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GENERIC_LARGE_V2 INSTANCE = new WIDGET_TYPE_GENERIC_LARGE_V2();

        private WIDGET_TYPE_GENERIC_LARGE_V2() {
            super(12, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GENERIC_LARGE_V2);
        }

        public final int hashCode() {
            return -1298212901;
        }

        public final String toString() {
            return "WIDGET_TYPE_GENERIC_LARGE_V2";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_GENERIC_PAGER;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GENERIC_PAGER extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GENERIC_PAGER INSTANCE = new WIDGET_TYPE_GENERIC_PAGER();

        private WIDGET_TYPE_GENERIC_PAGER() {
            super(13, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GENERIC_PAGER);
        }

        public final int hashCode() {
            return 799313896;
        }

        public final String toString() {
            return "WIDGET_TYPE_GENERIC_PAGER";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_GENERIC_SMALL;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_GENERIC_SMALL extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_GENERIC_SMALL INSTANCE = new WIDGET_TYPE_GENERIC_SMALL();

        private WIDGET_TYPE_GENERIC_SMALL() {
            super(11, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_GENERIC_SMALL);
        }

        public final int hashCode() {
            return 802436396;
        }

        public final String toString() {
            return in.swiggy.android.tejas.feature.dineout.restaurantcollection.c.GENERIC_SMALL_WIDGET_TYPE_NAME;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_INVALID;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_INVALID extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_INVALID INSTANCE = new WIDGET_TYPE_INVALID();

        private WIDGET_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1465163676;
        }

        public final String toString() {
            return "WIDGET_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_NEARBY;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_NEARBY extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_NEARBY INSTANCE = new WIDGET_TYPE_NEARBY();

        private WIDGET_TYPE_NEARBY() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_NEARBY);
        }

        public final int hashCode() {
            return -1437059502;
        }

        public final String toString() {
            return "WIDGET_TYPE_NEARBY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_NEARBY_PAY;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_NEARBY_PAY extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_NEARBY_PAY INSTANCE = new WIDGET_TYPE_NEARBY_PAY();

        private WIDGET_TYPE_NEARBY_PAY() {
            super(5, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_NEARBY_PAY);
        }

        public final int hashCode() {
            return -1141038821;
        }

        public final String toString() {
            return "WIDGET_TYPE_NEARBY_PAY";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_NEARBY_PAY_CX;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_NEARBY_PAY_CX extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_NEARBY_PAY_CX INSTANCE = new WIDGET_TYPE_NEARBY_PAY_CX();

        private WIDGET_TYPE_NEARBY_PAY_CX() {
            super(9, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_NEARBY_PAY_CX);
        }

        public final int hashCode() {
            return 1978724889;
        }

        public final String toString() {
            return "WIDGET_TYPE_NEARBY_PAY_CX";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_NEARBY_PAY_CX_SINGLE;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_NEARBY_PAY_CX_SINGLE extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_NEARBY_PAY_CX_SINGLE INSTANCE = new WIDGET_TYPE_NEARBY_PAY_CX_SINGLE();

        private WIDGET_TYPE_NEARBY_PAY_CX_SINGLE() {
            super(10, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_NEARBY_PAY_CX_SINGLE);
        }

        public final int hashCode() {
            return 817079598;
        }

        public final String toString() {
            return "WIDGET_TYPE_NEARBY_PAY_CX_SINGLE";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_SIMILAR;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_SIMILAR extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_SIMILAR INSTANCE = new WIDGET_TYPE_SIMILAR();

        private WIDGET_TYPE_SIMILAR() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_SIMILAR);
        }

        public final int hashCode() {
            return -1331280808;
        }

        public final String toString() {
            return "WIDGET_TYPE_SIMILAR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_SUGGESTION;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_SUGGESTION extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_SUGGESTION INSTANCE = new WIDGET_TYPE_SUGGESTION();

        private WIDGET_TYPE_SUGGESTION() {
            super(14, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_SUGGESTION);
        }

        public final int hashCode() {
            return -203772841;
        }

        public final String toString() {
            return "WIDGET_TYPE_SUGGESTION";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_TOP_10;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_TOP_10 extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_TOP_10 INSTANCE = new WIDGET_TYPE_TOP_10();

        private WIDGET_TYPE_TOP_10() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_TOP_10);
        }

        public final int hashCode() {
            return -1255590596;
        }

        public final String toString() {
            return "WIDGET_TYPE_TOP_10";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/presentation/dinersone/v1/WidgetType$WIDGET_TYPE_TRENDING;", "Lcom/swiggy/presentation/dinersone/v1/WidgetType;", "<init>", "()V", "dinersone"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class WIDGET_TYPE_TRENDING extends WidgetType {

        @NotNull
        public static final WIDGET_TYPE_TRENDING INSTANCE = new WIDGET_TYPE_TRENDING();

        private WIDGET_TYPE_TRENDING() {
            super(7, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof WIDGET_TYPE_TRENDING);
        }

        public final int hashCode() {
            return -1699236808;
        }

        public final String toString() {
            return "WIDGET_TYPE_TRENDING";
        }
    }

    private WidgetType(int i2) {
        this.f27061a = i2;
    }

    @NotNull
    public static final WidgetType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF27031a() {
        return this.f27061a;
    }

    public /* synthetic */ WidgetType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
