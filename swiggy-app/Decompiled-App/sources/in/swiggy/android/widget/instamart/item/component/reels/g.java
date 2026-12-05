package in.swiggy.android.widget.instamart.item.component.reels;

import androidx.camera.camera2.internal.l;
import com.swiggy.gandalf.widgets.v2.h;
import defpackage.w;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f74041a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f74042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f74043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f74044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f74045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f74046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f74047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f74048i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f74049j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f74050k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f74051l;

    public g(in.swiggy.android.dls.imageloading.e eVar, boolean z, boolean z2, int i2, String str, String str2, int i3, int i4, Function0 function0, in.swiggy.android.widget.instamart.item.grid.viewModel.reels.b bVar, in.swiggy.android.widget.instamart.item.grid.viewModel.reels.b bVar2, in.swiggy.android.widget.instamart.item.grid.viewModel.reels.a aVar) {
        this.f74041a = eVar;
        this.b = z;
        this.f74042c = z2;
        this.f74043d = i2;
        this.f74044e = str;
        this.f74045f = str2;
        this.f74046g = i3;
        this.f74047h = i4;
        this.f74048i = function0;
        this.f74049j = bVar;
        this.f74050k = bVar2;
        this.f74051l = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f74041a, gVar.f74041a) && this.b == gVar.b && this.f74042c == gVar.f74042c && this.f74043d == gVar.f74043d && this.f74044e.equals(gVar.f74044e) && Intrinsics.e(this.f74045f, gVar.f74045f) && this.f74046g == gVar.f74046g && this.f74047h == gVar.f74047h && this.f74048i.equals(gVar.f74048i) && Intrinsics.e(this.f74049j, gVar.f74049j) && Intrinsics.e(this.f74050k, gVar.f74050k) && Intrinsics.e(this.f74051l, gVar.f74051l);
    }

    public final int hashCode() {
        in.swiggy.android.dls.imageloading.e eVar = this.f74041a;
        int iB = w.b(l.b(this.f74043d, w.c(w.c((eVar == null ? 0 : eVar.hashCode()) * 31, 31, this.b), 31, this.f74042c), 31), 31, this.f74044e);
        String str = this.f74045f;
        int iE = androidx.activity.a.e(this.f74048i, l.b(this.f74047h, l.b(this.f74046g, (iB + (str == null ? 0 : str.hashCode())) * 31, 31), 31), 31);
        Function1 function1 = this.f74049j;
        int iHashCode = (iE + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function1 function2 = this.f74050k;
        int iHashCode2 = (iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function0 function0 = this.f74051l;
        return iHashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoReelItemDataModel(thumbnailImageData=");
        sb.append(this.f74041a);
        sb.append(", showThumbnail=");
        sb.append(this.b);
        sb.append(", showPlayIcon=");
        h.C(sb, this.f74042c, ", borderColor=", this.f74043d, ", reelId=");
        androidx.compose.ui.unit.a.z(sb, this.f74044e, ", autoplayVideoId=", this.f74045f, ", itemWidth=");
        l.B(this.f74046g, this.f74047h, ", itemHeight=", ", onItemClick=", sb);
        sb.append(this.f74048i);
        sb.append(", onMediaPrepared=");
        sb.append(this.f74049j);
        sb.append(", onFirstBind=");
        sb.append(this.f74050k);
        sb.append(", onPlaybackFailed=");
        sb.append(this.f74051l);
        sb.append(")");
        return sb.toString();
    }
}
