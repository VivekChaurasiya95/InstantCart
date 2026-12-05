package in.swiggy.dls.common_component_kit.view.stackedimageview;

import android.widget.ImageView;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.dls.cardcontainer.e;
import in.swiggy.android.dls.cardcontainer.o;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.dls.imageloading.h;
import in.swiggy.dls.common_component_kit.b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f79905a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f79906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView.ScaleType f79907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f79908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f79909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f79910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f79911h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dls.cardcontainer.a f79912i;

    public a(List list, h hVar, g gVar, ImageView.ScaleType scaleType, boolean z, int i2, int i3, int i4, in.swiggy.android.dls.cardcontainer.a aVar, int i5) {
        ImageView.ScaleType scaleType2 = (i5 & 8) != 0 ? ImageView.ScaleType.CENTER_CROP : scaleType;
        boolean z2 = (i5 & 16) != 0 ? true : z;
        int i6 = (i5 & 128) != 0 ? b.dls_ck_dimen_0dp : i4;
        in.swiggy.android.dls.cardcontainer.a aVar2 = (i5 & 256) != 0 ? new in.swiggy.android.dls.cardcontainer.a(o.b, e.f44049l, new in.swiggy.android.dls.cardcontainer.g(i6), null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56) : aVar;
        list.getClass();
        hVar.getClass();
        gVar.getClass();
        scaleType2.getClass();
        this.f79905a = list;
        this.b = hVar;
        this.f79906c = gVar;
        this.f79907d = scaleType2;
        this.f79908e = z2;
        this.f79909f = i2;
        this.f79910g = i3;
        this.f79911h = i6;
        this.f79912i = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f79905a, aVar.f79905a) && Intrinsics.e(this.b, aVar.b) && Intrinsics.e(this.f79906c, aVar.f79906c) && this.f79907d == aVar.f79907d && this.f79908e == aVar.f79908e && this.f79909f == aVar.f79909f && this.f79910g == aVar.f79910g && this.f79911h == aVar.f79911h && Intrinsics.e(this.f79912i, aVar.f79912i);
    }

    public final int hashCode() {
        int iB = l.b(this.f79911h, l.b(this.f79910g, l.b(this.f79909f, w.c((this.f79907d.hashCode() + ((this.f79906c.hashCode() + ((this.b.hashCode() + (this.f79905a.hashCode() * 31)) * 31)) * 31)) * 31, 31, this.f79908e), 31), 31), 31);
        in.swiggy.android.dls.cardcontainer.a aVar = this.f79912i;
        return iB + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StackedImageDataModel(imageIds=");
        sb.append(this.f79905a);
        sb.append(", imageUrlBuilder=");
        sb.append(this.b);
        sb.append(", imageLoader=");
        sb.append(this.f79906c);
        sb.append(", imageScaleType=");
        sb.append(this.f79907d);
        sb.append(", isLTR=");
        com.swiggy.gandalf.widgets.v2.h.C(sb, this.f79908e, ", imageSize=", this.f79909f, ", imageShift=");
        l.B(this.f79910g, this.f79911h, ", imageElevation=", ", cardContainerDataModel=", sb);
        sb.append(this.f79912i);
        sb.append(")");
        return sb.toString();
    }
}
