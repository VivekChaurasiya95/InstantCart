package in.swiggy.android.tejas.commons.gradient;

import androidx.appcompat.widget.a1;
import com.swiggy.gandalf.widgets.v2.GradientDirection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    private final List<String> colors;

    @NotNull
    private final GradientDirection gradientDirection;

    @NotNull
    private final List<Float> opacities;

    public b(GradientDirection gradientDirection, List list, List list2) {
        list.getClass();
        gradientDirection.getClass();
        list2.getClass();
        this.colors = list;
        this.gradientDirection = gradientDirection;
        this.opacities = list2;
    }

    public final List a() {
        return this.colors;
    }

    public final GradientDirection b() {
        return this.gradientDirection;
    }

    public final List c() {
        return this.opacities;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.colors, bVar.colors) && Intrinsics.e(this.gradientDirection, bVar.gradientDirection) && Intrinsics.e(this.opacities, bVar.opacities);
    }

    public final int hashCode() {
        return this.opacities.hashCode() + ((this.gradientDirection.hashCode() + (this.colors.hashCode() * 31)) * 31);
    }

    public final String toString() {
        List<String> list = this.colors;
        GradientDirection gradientDirection = this.gradientDirection;
        List<Float> list2 = this.opacities;
        StringBuilder sb = new StringBuilder("LinearGradient(colors=");
        sb.append(list);
        sb.append(", gradientDirection=");
        sb.append(gradientDirection);
        sb.append(", opacities=");
        return a1.m(sb, list2, ")");
    }
}
