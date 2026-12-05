package in.swiggy.dls.do_component_kit.pagesection.model;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f83191a;
    public final CornerRadius b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextColor f83192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function1 f83193d;

    public b(ArrayList arrayList, CornerRadius cornerRadius, TextColor textColor, Function1 function1) {
        textColor.getClass();
        this.f83191a = arrayList;
        this.b = cornerRadius;
        this.f83192c = textColor;
        this.f83193d = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f83191a.equals(bVar.f83191a) && this.b.equals(bVar.b) && this.f83192c == bVar.f83192c && this.f83193d.equals(bVar.f83193d);
    }

    public final int hashCode() {
        return this.f83193d.hashCode() + x0.c(this.f83192c, (this.b.hashCode() + (this.f83191a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "PageSectionNavigatorModel(segments=" + this.f83191a + ", cornerRadius=" + this.b + ", backgroundColor=" + this.f83192c + ", isTabSelected=" + this.f83193d + ")";
    }
}
