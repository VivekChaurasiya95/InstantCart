package in.swiggy.android.mxn.analytics;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WidgetType f58274a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f58275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f58276d;

    public a(WidgetType widgetType, String str, String str2, String str3) {
        widgetType.getClass();
        str2.getClass();
        str3.getClass();
        this.f58274a = widgetType;
        this.b = str;
        this.f58275c = str2;
        this.f58276d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f58274a == aVar.f58274a && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f58275c, aVar.f58275c) && Intrinsics.e(this.f58276d, aVar.f58276d);
    }

    public final int hashCode() {
        int iHashCode = this.f58274a.hashCode() * 31;
        String str = this.b;
        return this.f58276d.hashCode() + w.b((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f58275c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImpressionDataForAnchorWidgets(widgetType=");
        sb.append(this.f58274a);
        sb.append(", anchorRestId=");
        sb.append(this.b);
        sb.append(", theme=");
        return l.w(sb, this.f58275c, ", collectionId=", this.f58276d, ")");
    }
}
