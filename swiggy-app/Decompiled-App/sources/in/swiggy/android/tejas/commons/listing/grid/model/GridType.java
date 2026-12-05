package in.swiggy.android.tejas.commons.listing.grid.model;

import androidx.camera.camera2.internal.l;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridType;", "", "<init>", "()V", "Unmodified", "ExplodedFirst", "ExplodedLast", "ExplodedNormal", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridType$ExplodedFirst;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridType$ExplodedLast;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridType$ExplodedNormal;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridType$Unmodified;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class GridType {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridType$ExplodedFirst;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridType;", "<init>", "()V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class ExplodedFirst extends GridType {

        @NotNull
        public static final ExplodedFirst INSTANCE = new ExplodedFirst();

        private ExplodedFirst() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridType$ExplodedLast;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridType;", "position", "", "<init>", "(I)V", "getPosition", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ExplodedLast extends GridType {
        private final int position;

        public ExplodedLast(int i2) {
            super(null);
            this.position = i2;
        }

        public static /* synthetic */ ExplodedLast copy$default(ExplodedLast explodedLast, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = explodedLast.position;
            }
            return explodedLast.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        @NotNull
        public final ExplodedLast copy(int position) {
            return new ExplodedLast(position);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExplodedLast) && this.position == ((ExplodedLast) other).position;
        }

        public final int getPosition() {
            return this.position;
        }

        public int hashCode() {
            return Integer.hashCode(this.position);
        }

        @NotNull
        public String toString() {
            return l.j(this.position, "ExplodedLast(position=", ")");
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridType$ExplodedNormal;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridType;", "position", "", "<init>", "(I)V", "getPosition", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class ExplodedNormal extends GridType {
        private final int position;

        public ExplodedNormal(int i2) {
            super(null);
            this.position = i2;
        }

        public static /* synthetic */ ExplodedNormal copy$default(ExplodedNormal explodedNormal, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i2 = explodedNormal.position;
            }
            return explodedNormal.copy(i2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        @NotNull
        public final ExplodedNormal copy(int position) {
            return new ExplodedNormal(position);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ExplodedNormal) && this.position == ((ExplodedNormal) other).position;
        }

        public final int getPosition() {
            return this.position;
        }

        public int hashCode() {
            return Integer.hashCode(this.position);
        }

        @NotNull
        public String toString() {
            return l.j(this.position, "ExplodedNormal(position=", ")");
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/tejas/commons/listing/grid/model/GridType$Unmodified;", "Lin/swiggy/android/tejas/commons/listing/grid/model/GridType;", "<init>", "()V", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class Unmodified extends GridType {

        @NotNull
        public static final Unmodified INSTANCE = new Unmodified();

        private Unmodified() {
            super(null);
        }
    }

    public /* synthetic */ GridType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private GridType() {
    }
}
