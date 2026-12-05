package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0006\u0007\b\t\n\u000bB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0005\f\r\u000e\u000f\u0010¨\u0006\u0011"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RenderType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "RENDER_TYPE_INVALID", "RENDER_TYPE_SEARCH_ICON", "RENDER_TYPE_SEARCH_BAR", "RENDER_TYPE_PRE_SEARCH_PMM", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/RenderType$RENDER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/RenderType$RENDER_TYPE_PRE_SEARCH_PMM;", "Lcom/swiggy/gandalf/widgets/v2/RenderType$RENDER_TYPE_SEARCH_BAR;", "Lcom/swiggy/gandalf/widgets/v2/RenderType$RENDER_TYPE_SEARCH_ICON;", "Lcom/swiggy/gandalf/widgets/v2/RenderType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class RenderType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<RenderType> ADAPTER = new dk(kotlin.jvm.internal.q.a(RenderType.class), Syntax.PROTO_3, RENDER_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26789a;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RenderType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/RenderType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static RenderType a(int i2) {
            if (i2 == 0) {
                return RENDER_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return RENDER_TYPE_SEARCH_ICON.INSTANCE;
            }
            if (i2 != 2) {
                return i2 != 3 ? new Unrecognized(i2) : RENDER_TYPE_PRE_SEARCH_PMM.INSTANCE;
            }
            return RENDER_TYPE_SEARCH_BAR.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RenderType$RENDER_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/RenderType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RENDER_TYPE_INVALID extends RenderType {

        @NotNull
        public static final RENDER_TYPE_INVALID INSTANCE = new RENDER_TYPE_INVALID();

        private RENDER_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RENDER_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1443664928;
        }

        public final String toString() {
            return "RENDER_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RenderType$RENDER_TYPE_PRE_SEARCH_PMM;", "Lcom/swiggy/gandalf/widgets/v2/RenderType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RENDER_TYPE_PRE_SEARCH_PMM extends RenderType {

        @NotNull
        public static final RENDER_TYPE_PRE_SEARCH_PMM INSTANCE = new RENDER_TYPE_PRE_SEARCH_PMM();

        private RENDER_TYPE_PRE_SEARCH_PMM() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RENDER_TYPE_PRE_SEARCH_PMM);
        }

        public final int hashCode() {
            return 907448300;
        }

        public final String toString() {
            return "RENDER_TYPE_PRE_SEARCH_PMM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RenderType$RENDER_TYPE_SEARCH_BAR;", "Lcom/swiggy/gandalf/widgets/v2/RenderType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RENDER_TYPE_SEARCH_BAR extends RenderType {

        @NotNull
        public static final RENDER_TYPE_SEARCH_BAR INSTANCE = new RENDER_TYPE_SEARCH_BAR();

        private RENDER_TYPE_SEARCH_BAR() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RENDER_TYPE_SEARCH_BAR);
        }

        public final int hashCode() {
            return -1591615949;
        }

        public final String toString() {
            return "RENDER_TYPE_SEARCH_BAR";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RenderType$RENDER_TYPE_SEARCH_ICON;", "Lcom/swiggy/gandalf/widgets/v2/RenderType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class RENDER_TYPE_SEARCH_ICON extends RenderType {

        @NotNull
        public static final RENDER_TYPE_SEARCH_ICON INSTANCE = new RENDER_TYPE_SEARCH_ICON();

        private RENDER_TYPE_SEARCH_ICON() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof RENDER_TYPE_SEARCH_ICON);
        }

        public final int hashCode() {
            return -2095243719;
        }

        public final String toString() {
            return "RENDER_TYPE_SEARCH_ICON";
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/RenderType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/RenderType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends RenderType {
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

        @Override // com.swiggy.gandalf.widgets.v2.RenderType, com.squareup.wire.WireEnum
        /* JADX INFO: renamed from: getValue, reason: from getter */
        public final int getF26730a() {
            return this.b;
        }

        public final int hashCode() {
            return Integer.hashCode(this.b);
        }

        public final String toString() {
            return androidx.camera.camera2.internal.l.j(this.b, "Unrecognized(value=", ")");
        }
    }

    private RenderType(int i2) {
        this.f26789a = i2;
    }

    @NotNull
    public static final RenderType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26730a() {
        return this.f26789a;
    }

    public /* synthetic */ RenderType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
