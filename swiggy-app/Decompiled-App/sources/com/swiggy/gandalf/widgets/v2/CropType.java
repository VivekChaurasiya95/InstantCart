package com.swiggy.gandalf.widgets.v2;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.Syntax;
import com.squareup.wire.WireEnum;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\u0006\u0007\b\t\n\u000b\fB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0001\u0006\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CropType;", "Lcom/squareup/wire/WireEnum;", "", "value", "<init>", "(I)V", "CROP_TYPE_INVALID", "CROP_TYPE_FIXED_WIDTH_FROM_TOP", "CROP_TYPE_FIXED_HEIGHT_FROM_LEFT", "CROP_TYPE_FIXED_ASPECT_RATIO_FROM_BOTTOM_RIGHT", "CROP_TYPE_FIXED_WIDTH_FROM_BOTTOM", "Unrecognized", "Companion", "Lcom/swiggy/gandalf/widgets/v2/CropType$CROP_TYPE_FIXED_ASPECT_RATIO_FROM_BOTTOM_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/CropType$CROP_TYPE_FIXED_HEIGHT_FROM_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/CropType$CROP_TYPE_FIXED_WIDTH_FROM_BOTTOM;", "Lcom/swiggy/gandalf/widgets/v2/CropType$CROP_TYPE_FIXED_WIDTH_FROM_TOP;", "Lcom/swiggy/gandalf/widgets/v2/CropType$CROP_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CropType$Unrecognized;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class CropType implements WireEnum {

    @NotNull
    public static final ProtoAdapter<CropType> ADAPTER = new e5(kotlin.jvm.internal.q.a(CropType.class), Syntax.PROTO_3, CROP_TYPE_INVALID.INSTANCE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f26708a;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CropType$CROP_TYPE_FIXED_ASPECT_RATIO_FROM_BOTTOM_RIGHT;", "Lcom/swiggy/gandalf/widgets/v2/CropType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CROP_TYPE_FIXED_ASPECT_RATIO_FROM_BOTTOM_RIGHT extends CropType {

        @NotNull
        public static final CROP_TYPE_FIXED_ASPECT_RATIO_FROM_BOTTOM_RIGHT INSTANCE = new CROP_TYPE_FIXED_ASPECT_RATIO_FROM_BOTTOM_RIGHT();

        private CROP_TYPE_FIXED_ASPECT_RATIO_FROM_BOTTOM_RIGHT() {
            super(3, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CROP_TYPE_FIXED_ASPECT_RATIO_FROM_BOTTOM_RIGHT);
        }

        public final int hashCode() {
            return -623232188;
        }

        public final String toString() {
            return "CROP_TYPE_FIXED_ASPECT_RATIO_FROM_BOTTOM_RIGHT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CropType$CROP_TYPE_FIXED_HEIGHT_FROM_LEFT;", "Lcom/swiggy/gandalf/widgets/v2/CropType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CROP_TYPE_FIXED_HEIGHT_FROM_LEFT extends CropType {

        @NotNull
        public static final CROP_TYPE_FIXED_HEIGHT_FROM_LEFT INSTANCE = new CROP_TYPE_FIXED_HEIGHT_FROM_LEFT();

        private CROP_TYPE_FIXED_HEIGHT_FROM_LEFT() {
            super(2, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CROP_TYPE_FIXED_HEIGHT_FROM_LEFT);
        }

        public final int hashCode() {
            return 1539745286;
        }

        public final String toString() {
            return "CROP_TYPE_FIXED_HEIGHT_FROM_LEFT";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CropType$CROP_TYPE_FIXED_WIDTH_FROM_BOTTOM;", "Lcom/swiggy/gandalf/widgets/v2/CropType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CROP_TYPE_FIXED_WIDTH_FROM_BOTTOM extends CropType {

        @NotNull
        public static final CROP_TYPE_FIXED_WIDTH_FROM_BOTTOM INSTANCE = new CROP_TYPE_FIXED_WIDTH_FROM_BOTTOM();

        private CROP_TYPE_FIXED_WIDTH_FROM_BOTTOM() {
            super(4, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CROP_TYPE_FIXED_WIDTH_FROM_BOTTOM);
        }

        public final int hashCode() {
            return 1280767973;
        }

        public final String toString() {
            return "CROP_TYPE_FIXED_WIDTH_FROM_BOTTOM";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CropType$CROP_TYPE_FIXED_WIDTH_FROM_TOP;", "Lcom/swiggy/gandalf/widgets/v2/CropType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CROP_TYPE_FIXED_WIDTH_FROM_TOP extends CropType {

        @NotNull
        public static final CROP_TYPE_FIXED_WIDTH_FROM_TOP INSTANCE = new CROP_TYPE_FIXED_WIDTH_FROM_TOP();

        private CROP_TYPE_FIXED_WIDTH_FROM_TOP() {
            super(1, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CROP_TYPE_FIXED_WIDTH_FROM_TOP);
        }

        public final int hashCode() {
            return -1485322821;
        }

        public final String toString() {
            return "CROP_TYPE_FIXED_WIDTH_FROM_TOP";
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CropType$CROP_TYPE_INVALID;", "Lcom/swiggy/gandalf/widgets/v2/CropType;", "<init>", "()V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class CROP_TYPE_INVALID extends CropType {

        @NotNull
        public static final CROP_TYPE_INVALID INSTANCE = new CROP_TYPE_INVALID();

        private CROP_TYPE_INVALID() {
            super(0, null);
        }

        public final boolean equals(Object obj) {
            return this == obj || (obj instanceof CROP_TYPE_INVALID);
        }

        public final int hashCode() {
            return -1082308448;
        }

        public final String toString() {
            return "CROP_TYPE_INVALID";
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CropType$Companion;", "", "Lcom/squareup/wire/ProtoAdapter;", "Lcom/swiggy/gandalf/widgets/v2/CropType;", "ADAPTER", "Lcom/squareup/wire/ProtoAdapter;", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Companion {
        public static CropType a(int i2) {
            if (i2 == 0) {
                return CROP_TYPE_INVALID.INSTANCE;
            }
            if (i2 == 1) {
                return CROP_TYPE_FIXED_WIDTH_FROM_TOP.INSTANCE;
            }
            if (i2 == 2) {
                return CROP_TYPE_FIXED_HEIGHT_FROM_LEFT.INSTANCE;
            }
            if (i2 != 3) {
                return i2 != 4 ? new Unrecognized(i2) : CROP_TYPE_FIXED_WIDTH_FROM_BOTTOM.INSTANCE;
            }
            return CROP_TYPE_FIXED_ASPECT_RATIO_FROM_BOTTOM_RIGHT.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/swiggy/gandalf/widgets/v2/CropType$Unrecognized;", "Lcom/swiggy/gandalf/widgets/v2/CropType;", "", "value", "<init>", "(I)V", "widgets"}, k = 1, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class Unrecognized extends CropType {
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

        @Override // com.swiggy.gandalf.widgets.v2.CropType, com.squareup.wire.WireEnum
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

    private CropType(int i2) {
        this.f26708a = i2;
    }

    @NotNull
    public static final CropType fromValue(int i2) {
        return Companion.a(i2);
    }

    @Override // com.squareup.wire.WireEnum
    /* JADX INFO: renamed from: getValue, reason: from getter */
    public int getF26716a() {
        return this.f26708a;
    }

    public /* synthetic */ CropType(int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2);
    }
}
