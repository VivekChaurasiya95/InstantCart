package in.swiggy.android.tejas.feature.blpathways.model;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.BlPathwaysWidget;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {
    private final boolean hasDefaultLanding;

    @NotNull
    private final List<c> items;
    private final int maxTextLength;
    private final int minTabsCount;

    @NotNull
    private final BlPathwaysWidget.ViewType viewType;

    @NotNull
    private final String widgetId;

    public b(String str, ArrayList arrayList, int i2, int i3, BlPathwaysWidget.ViewType viewType, boolean z) {
        str.getClass();
        viewType.getClass();
        this.widgetId = str;
        this.items = arrayList;
        this.maxTextLength = i2;
        this.minTabsCount = i3;
        this.viewType = viewType;
        this.hasDefaultLanding = z;
    }

    public final boolean a() {
        return this.hasDefaultLanding;
    }

    public final List b() {
        return this.items;
    }

    public final int c() {
        return this.maxTextLength;
    }

    public final int d() {
        return this.minTabsCount;
    }

    public final BlPathwaysWidget.ViewType e() {
        return this.viewType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.widgetId, bVar.widgetId) && Intrinsics.e(this.items, bVar.items) && this.maxTextLength == bVar.maxTextLength && this.minTabsCount == bVar.minTabsCount && Intrinsics.e(this.viewType, bVar.viewType) && this.hasDefaultLanding == bVar.hasDefaultLanding;
    }

    public final String f() {
        return this.widgetId;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.hasDefaultLanding) + ((this.viewType.hashCode() + l.b(this.minTabsCount, l.b(this.maxTextLength, l.d(this.widgetId.hashCode() * 31, 31, this.items), 31), 31)) * 31);
    }

    public final String toString() {
        String str = this.widgetId;
        List<c> list = this.items;
        int i2 = this.maxTextLength;
        int i3 = this.minTabsCount;
        BlPathwaysWidget.ViewType viewType = this.viewType;
        boolean z = this.hasDefaultLanding;
        StringBuilder sbQ = a1.q("BlPathwaysInfo(widgetId=", str, ", items=", list, ", maxTextLength=");
        l.B(i2, i3, ", minTabsCount=", ", viewType=", sbQ);
        sbQ.append(viewType);
        sbQ.append(", hasDefaultLanding=");
        sbQ.append(z);
        sbQ.append(")");
        return sbQ.toString();
    }
}
