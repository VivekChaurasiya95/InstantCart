package in.swiggy.dls.do_component_kit.dineout.restaurantlisting.ui;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import defpackage.w;
import in.swiggy.android.commonsui.view.video.ExoPlayerCustomVideoModel;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f82814a;
    public final ExoPlayerCustomVideoModel b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f82815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Float f82816d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f82817e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f82818f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.dls.c f82819g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f82820h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f82821i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f82822j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f82823k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Float f82824l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f82825m;
    public final ObservableBoolean n;
    public final boolean o;

    public /* synthetic */ c(List list, ExoPlayerCustomVideoModel exoPlayerCustomVideoModel, ObservableField observableField, Float f2, Integer num, Integer num2, in.swiggy.android.dls.c cVar, boolean z, Function0 function0, Float f3, ObservableBoolean observableBoolean, int i2) {
        this(list, exoPlayerCustomVideoModel, observableField, f2, (i2 & 16) != 0 ? null : num, (i2 & 32) != 0 ? null : num2, cVar, z, false, false, function0, f3, 3000L, observableBoolean, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f82814a, cVar.f82814a) && Intrinsics.e(this.b, cVar.b) && Intrinsics.e(this.f82815c, cVar.f82815c) && Intrinsics.e(this.f82816d, cVar.f82816d) && Intrinsics.e(this.f82817e, cVar.f82817e) && Intrinsics.e(this.f82818f, cVar.f82818f) && Intrinsics.e(this.f82819g, cVar.f82819g) && this.f82820h == cVar.f82820h && this.f82821i == cVar.f82821i && this.f82822j == cVar.f82822j && Intrinsics.e(this.f82823k, cVar.f82823k) && Intrinsics.e(this.f82824l, cVar.f82824l) && this.f82825m == cVar.f82825m && Intrinsics.e(this.n, cVar.n) && this.o == cVar.o;
    }

    public final int hashCode() {
        int iHashCode = this.f82814a.hashCode() * 31;
        ExoPlayerCustomVideoModel exoPlayerCustomVideoModel = this.b;
        int iHashCode2 = (iHashCode + (exoPlayerCustomVideoModel == null ? 0 : exoPlayerCustomVideoModel.hashCode())) * 31;
        ObservableField observableField = this.f82815c;
        int iHashCode3 = (iHashCode2 + (observableField == null ? 0 : observableField.hashCode())) * 31;
        Float f2 = this.f82816d;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.f82817e;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f82818f;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        in.swiggy.android.dls.c cVar = this.f82819g;
        int iC = w.c(w.c(w.c((iHashCode6 + (cVar == null ? 0 : cVar.hashCode())) * 31, 31, this.f82820h), 31, this.f82821i), 31, this.f82822j);
        Function0 function0 = this.f82823k;
        int iHashCode7 = (iC + (function0 == null ? 0 : function0.hashCode())) * 31;
        Float f3 = this.f82824l;
        int iC2 = l.c((iHashCode7 + (f3 == null ? 0 : f3.hashCode())) * 31, 31, this.f82825m);
        ObservableBoolean observableBoolean = this.n;
        return Boolean.hashCode(this.o) + ((iC2 + (observableBoolean != null ? observableBoolean.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DineoutMediaData(imageDataList=");
        sb.append(this.f82814a);
        sb.append(", videoModel=");
        sb.append(this.b);
        sb.append(", videoViewState=");
        sb.append(this.f82815c);
        sb.append(", aspectRatio=");
        sb.append(this.f82816d);
        sb.append(", imageWidthPx=");
        a1.A(sb, this.f82817e, ", imageHeightPx=", this.f82818f, ", favouriteInfo=");
        sb.append(this.f82819g);
        sb.append(", isPromoted=");
        sb.append(this.f82820h);
        sb.append(", enableParallax=");
        com.airbnb.lottie.compose.a.A(sb, this.f82821i, ", showBottomArc=", this.f82822j, ", onClick=");
        sb.append(this.f82823k);
        sb.append(", cornerRadiusDp=");
        sb.append(this.f82824l);
        sb.append(", autoScrollIntervalMs=");
        sb.append(this.f82825m);
        sb.append(", viewVisibilityEvent=");
        sb.append(this.n);
        return com.airbnb.lottie.compose.a.q(sb, ", pauseVideoOnWindowVisibilityChange=", this.o, ")");
    }

    public c(List list, ExoPlayerCustomVideoModel exoPlayerCustomVideoModel, ObservableField observableField, Float f2, Integer num, Integer num2, in.swiggy.android.dls.c cVar, boolean z, boolean z2, boolean z3, Function0 function0, Float f3, long j2, ObservableBoolean observableBoolean, boolean z4) {
        list.getClass();
        this.f82814a = list;
        this.b = exoPlayerCustomVideoModel;
        this.f82815c = observableField;
        this.f82816d = f2;
        this.f82817e = num;
        this.f82818f = num2;
        this.f82819g = cVar;
        this.f82820h = z;
        this.f82821i = z2;
        this.f82822j = z3;
        this.f82823k = function0;
        this.f82824l = f3;
        this.f82825m = j2;
        this.n = observableBoolean;
        this.o = z4;
    }
}
