package in.swiggy.dls.im.componentkit.items;

import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f84189a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Integer f84190c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Integer f84191d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f84192e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.reels.analytics.a f84193f;

    public w0(in.swiggy.android.dls.imageloading.e eVar, Integer num, Integer num2, Integer num3, in.swiggy.android.mxn.feature.reels.analytics.a aVar) {
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        this.f84189a = eVar;
        this.b = emptyList;
        this.f84190c = num;
        this.f84191d = num2;
        this.f84192e = num3;
        this.f84193f = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w0) {
            w0 w0Var = (w0) obj;
            return Intrinsics.e(this.f84189a, w0Var.f84189a) && this.b.equals(w0Var.b) && this.f84190c.equals(w0Var.f84190c) && this.f84191d.equals(w0Var.f84191d) && this.f84192e.equals(w0Var.f84192e) && Float.compare(1.0f, 1.0f) == 0 && this.f84193f == w0Var.f84193f;
        }
        return false;
    }

    public final int hashCode() {
        in.swiggy.android.dls.imageloading.e eVar = this.f84189a;
        return this.f84193f.hashCode() + androidx.appcompat.widget.a1.c(1.0f, com.swiggy.gandalf.widgets.v2.h.d(this.f84192e, com.swiggy.gandalf.widgets.v2.h.d(this.f84191d, com.swiggy.gandalf.widgets.v2.h.d(this.f84190c, androidx.camera.camera2.internal.l.d((eVar == null ? 0 : eVar.hashCode()) * 31, 29791, this.b), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShoppingListBasicItemDataModel(imageData=");
        sb.append(this.f84189a);
        sb.append(", imageIds=");
        sb.append(this.b);
        sb.append(", title=null, description=null, imageWidth=");
        androidx.appcompat.widget.a1.A(sb, this.f84190c, ", imageHeight=", this.f84191d, ", padding=");
        sb.append(this.f84192e);
        sb.append(", alpha=1.0, onItemClick=");
        sb.append(this.f84193f);
        sb.append(")");
        return sb.toString();
    }
}
