package in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel;

import android.graphics.drawable.GradientDrawable;
import defpackage.w;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class b {

    @NotNull
    private static final String TRANSPARENT_HEX_CODE = "#00ffffff";

    @NotNull
    public static final a Companion = new a(0);

    @NotNull
    private static final Lazy<in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.a> defaultBackgroundConfig$delegate = LazyKt.lazy(new in.swiggy.android.systemcheck.tools.c(8));

    /* JADX INFO: renamed from: in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.b$b, reason: collision with other inner class name */
    public static final class C0105b extends b {

        @NotNull
        private final String endColor;

        @NotNull
        private final String midColor;

        @NotNull
        private final GradientDrawable.Orientation orientation;

        @NotNull
        private final String startColor;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0105b(String str, String str2, String str3, GradientDrawable.Orientation orientation) {
            super(0);
            orientation.getClass();
            this.startColor = str;
            this.midColor = str2;
            this.endColor = str3;
            this.orientation = orientation;
        }

        public final String b() {
            return this.endColor;
        }

        public final String c() {
            return this.midColor;
        }

        public final GradientDrawable.Orientation d() {
            return this.orientation;
        }

        public final String e() {
            return this.startColor;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0105b)) {
                return false;
            }
            C0105b c0105b = (C0105b) obj;
            return Intrinsics.e(this.startColor, c0105b.startColor) && Intrinsics.e(this.midColor, c0105b.midColor) && Intrinsics.e(this.endColor, c0105b.endColor) && this.orientation == c0105b.orientation;
        }

        public final int hashCode() {
            return this.orientation.hashCode() + w.b(w.b(this.startColor.hashCode() * 31, 31, this.midColor), 31, this.endColor);
        }

        public final String toString() {
            String str = this.startColor;
            String str2 = this.midColor;
            String str3 = this.endColor;
            GradientDrawable.Orientation orientation = this.orientation;
            StringBuilder sbW = w.w("LinearGradient(startColor=", str, ", midColor=", str2, ", endColor=");
            sbW.append(str3);
            sbW.append(", orientation=");
            sbW.append(orientation);
            sbW.append(")");
            return sbW.toString();
        }
    }

    public /* synthetic */ b(int i2) {
        this();
    }

    public static final class a {
        public /* synthetic */ a(int i2) {
            this();
        }

        private a() {
        }
    }

    private b() {
    }
}
