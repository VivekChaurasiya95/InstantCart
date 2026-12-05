package in.swiggy.android.widget.compose.kit;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f69989a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f69990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f69991d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f69992e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f69993f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.ui.layout.p f69994g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.ui.graphics.painter.c f69995h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f69996i;

    public x0(ArrayList arrayList, BusinessLine businessLine, long j2, androidx.compose.ui.graphics.painter.c cVar, List list) {
        businessLine.getClass();
        list.getClass();
        this.f69989a = arrayList;
        this.b = businessLine;
        this.f69990c = 40.0f;
        this.f69991d = 20.0f;
        this.f69992e = 20.0f;
        this.f69993f = j2;
        this.f69994g = androidx.compose.ui.layout.o.f7679a;
        this.f69995h = cVar;
        this.f69996i = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return Intrinsics.e(this.f69989a, x0Var.f69989a) && this.b == x0Var.b && androidx.compose.ui.unit.g.c(this.f69990c, x0Var.f69990c) && androidx.compose.ui.unit.g.c(this.f69991d, x0Var.f69991d) && androidx.compose.ui.unit.g.c(this.f69992e, x0Var.f69992e) && androidx.compose.ui.unit.g.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) && androidx.compose.ui.graphics.a0.d(this.f69993f, x0Var.f69993f) && Intrinsics.e(this.f69994g, x0Var.f69994g) && Intrinsics.e(this.f69995h, x0Var.f69995h) && Intrinsics.e(this.f69996i, x0Var.f69996i);
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, androidx.appcompat.widget.a1.c(this.f69992e, androidx.appcompat.widget.a1.c(this.f69991d, androidx.appcompat.widget.a1.c(this.f69990c, (this.b.hashCode() + (this.f69989a.hashCode() * 31)) * 31, 31), 31), 31), 31);
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        int iHashCode = (this.f69994g.hashCode() + androidx.camera.camera2.internal.l.c(iC, 31, this.f69993f)) * 31;
        androidx.compose.ui.graphics.painter.c cVar = this.f69995h;
        return this.f69996i.hashCode() + ((iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31);
    }

    public final String toString() {
        String strD = androidx.compose.ui.unit.g.d(this.f69990c);
        String strD2 = androidx.compose.ui.unit.g.d(this.f69991d);
        String strD3 = androidx.compose.ui.unit.g.d(this.f69992e);
        String strD4 = androidx.compose.ui.unit.g.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        String strJ = androidx.compose.ui.graphics.a0.j(this.f69993f);
        StringBuilder sb = new StringBuilder("StackedImageData(imageIds=");
        sb.append(this.f69989a);
        sb.append(", businessLine=");
        sb.append(this.b);
        sb.append(", imageSize=");
        androidx.compose.ui.unit.a.z(sb, strD, ", imageShift=", strD2, ", cornerRadius=");
        androidx.compose.ui.unit.a.z(sb, strD3, ", elevation=", strD4, ", fillColor=");
        sb.append(strJ);
        sb.append(", contentScale=");
        sb.append(this.f69994g);
        sb.append(", placeholder=");
        sb.append(this.f69995h);
        sb.append(", imageTestTags=");
        sb.append(this.f69996i);
        sb.append(")");
        return sb.toString();
    }
}
