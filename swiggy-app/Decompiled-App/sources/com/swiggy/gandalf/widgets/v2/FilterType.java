package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FilterType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "FILTER_TYPE_INVALID", "FILTER_TYPE_DEFAULT", "FILTER_TYPE_WIDGETIZATION", "Unrecognized", "Lcom/swiggy/gandalf/widgets/v2/FilterType$FILTER_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/FilterType$FILTER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FilterType$FILTER_TYPE_WIDGETIZATION;", "Lcom/swiggy/gandalf/widgets/v2/FilterType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class FilterType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<FilterType> ADAPTER = new l7(kotlin.jvm.internal.q.a(FilterType.class), Syntax.PROTO_3, FILTER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26725a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FilterType$FILTER_TYPE_DEFAULT;", "Lcom/swiggy/gandalf/widgets/v2/FilterType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FILTER_TYPE_DEFAULT extends FilterType {

        @NotNull
        public static final FILTER_TYPE_DEFAULT INSTANCE = new FILTER_TYPE_DEFAULT();

        private FILTER_TYPE_DEFAULT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FILTER_TYPE_DEFAULT);
        }

        public final int hashCode() {
            return -941430422;
        }

        public final String toString() {
            return "FILTER_TYPE_DEFAULT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FilterType$FILTER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/FilterType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FILTER_TYPE_INVALID extends FilterType {

        @NotNull
        public static final FILTER_TYPE_INVALID INSTANCE = new FILTER_TYPE_INVALID();

        private FILTER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FILTER_TYPE_INVALID);
        }

        public final int hashCode() {
            return -526449376;
        }

        public final String toString() {
            return "FILTER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FilterType$FILTER_TYPE_WIDGETIZATION;", "Lcom/swiggy/gandalf/widgets/v2/FilterType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class FILTER_TYPE_WIDGETIZATION extends FilterType {

        @NotNull
        public static final FILTER_TYPE_WIDGETIZATION INSTANCE = new FILTER_TYPE_WIDGETIZATION();

        private FILTER_TYPE_WIDGETIZATION() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof FILTER_TYPE_WIDGETIZATION);
        }

        public final int hashCode() {
            return -29271543;
        }

        public final String toString() {
            return "FILTER_TYPE_WIDGETIZATION";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/FilterType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/FilterType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends FilterType {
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

        @Override // com.swiggy.gandalf.widgets.v2.FilterType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26717a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private FilterType(int i2) {
        this.f26725a = i2;
    }

    @NotNull
    public static final FilterType fromValue(int i2) {
        if (i2 == 0) {
            return FILTER_TYPE_INVALID.INSTANCE;
        }
        if (i2 != 1) {
            return i2 != 2 ? new Unrecognized(i2) : FILTER_TYPE_WIDGETIZATION.INSTANCE;
        }
        return FILTER_TYPE_DEFAULT.INSTANCE;
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26717a() {
        return this.f26725a;
    }

    public /* synthetic */ FilterType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
