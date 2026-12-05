package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "PROGRESSIVE_BANNER_TYPE_INVALID", "PROGRESSIVE_BANNER_TYPE_PROFILING_ENTRY_POINT", "PROGRESSIVE_BANNER_TYPE_PROFILING_BOTTOM_SHEET", "PROGRESSIVE_BANNER_TYPE_PROFILING_FEEDBACK", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType$PROGRESSIVE_BANNER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType$PROGRESSIVE_BANNER_TYPE_PROFILING_BOTTOM_SHEET;", "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType$PROGRESSIVE_BANNER_TYPE_PROFILING_ENTRY_POINT;", "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType$PROGRESSIVE_BANNER_TYPE_PROFILING_FEEDBACK;", "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class ProgressiveBannerType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<ProgressiveBannerType> ADAPTER = new fj(kotlin.jvm.internal.q.a(ProgressiveBannerType.class), Syntax.PROTO_3, PROGRESSIVE_BANNER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26784a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static ProgressiveBannerType a(int i2) {
            if (i2 == 0) {
                return PROGRESSIVE_BANNER_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return PROGRESSIVE_BANNER_TYPE_PROFILING_ENTRY_POINT.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : PROGRESSIVE_BANNER_TYPE_PROFILING_FEEDBACK.INSTANCE;
            }
            return PROGRESSIVE_BANNER_TYPE_PROFILING_BOTTOM_SHEET.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType$PROGRESSIVE_BANNER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PROGRESSIVE_BANNER_TYPE_INVALID extends ProgressiveBannerType {

        @NotNull
        public static final PROGRESSIVE_BANNER_TYPE_INVALID INSTANCE = new PROGRESSIVE_BANNER_TYPE_INVALID();

        private PROGRESSIVE_BANNER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PROGRESSIVE_BANNER_TYPE_INVALID);
        }

        public final int hashCode() {
            return 1588802385;
        }

        public final String toString() {
            return "PROGRESSIVE_BANNER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType$PROGRESSIVE_BANNER_TYPE_PROFILING_BOTTOM_SHEET;", "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PROGRESSIVE_BANNER_TYPE_PROFILING_BOTTOM_SHEET extends ProgressiveBannerType {

        @NotNull
        public static final PROGRESSIVE_BANNER_TYPE_PROFILING_BOTTOM_SHEET INSTANCE = new PROGRESSIVE_BANNER_TYPE_PROFILING_BOTTOM_SHEET();

        private PROGRESSIVE_BANNER_TYPE_PROFILING_BOTTOM_SHEET() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PROGRESSIVE_BANNER_TYPE_PROFILING_BOTTOM_SHEET);
        }

        public final int hashCode() {
            return -237869814;
        }

        public final String toString() {
            return "PROGRESSIVE_BANNER_TYPE_PROFILING_BOTTOM_SHEET";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType$PROGRESSIVE_BANNER_TYPE_PROFILING_ENTRY_POINT;", "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PROGRESSIVE_BANNER_TYPE_PROFILING_ENTRY_POINT extends ProgressiveBannerType {

        @NotNull
        public static final PROGRESSIVE_BANNER_TYPE_PROFILING_ENTRY_POINT INSTANCE = new PROGRESSIVE_BANNER_TYPE_PROFILING_ENTRY_POINT();

        private PROGRESSIVE_BANNER_TYPE_PROFILING_ENTRY_POINT() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PROGRESSIVE_BANNER_TYPE_PROFILING_ENTRY_POINT);
        }

        public final int hashCode() {
            return 1242945668;
        }

        public final String toString() {
            return "PROGRESSIVE_BANNER_TYPE_PROFILING_ENTRY_POINT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType$PROGRESSIVE_BANNER_TYPE_PROFILING_FEEDBACK;", "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class PROGRESSIVE_BANNER_TYPE_PROFILING_FEEDBACK extends ProgressiveBannerType {

        @NotNull
        public static final PROGRESSIVE_BANNER_TYPE_PROFILING_FEEDBACK INSTANCE = new PROGRESSIVE_BANNER_TYPE_PROFILING_FEEDBACK();

        private PROGRESSIVE_BANNER_TYPE_PROFILING_FEEDBACK() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof PROGRESSIVE_BANNER_TYPE_PROFILING_FEEDBACK);
        }

        public final int hashCode() {
            return 580566500;
        }

        public final String toString() {
            return "PROGRESSIVE_BANNER_TYPE_PROFILING_FEEDBACK";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/ProgressiveBannerType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends ProgressiveBannerType {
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

        @Override // com.swiggy.gandalf.widgets.v2.ProgressiveBannerType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26716a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private ProgressiveBannerType(int i2) {
        this.f26784a = i2;
    }

    @NotNull
    public static final ProgressiveBannerType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26716a() {
        return this.f26784a;
    }

    public /* synthetic */ ProgressiveBannerType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
