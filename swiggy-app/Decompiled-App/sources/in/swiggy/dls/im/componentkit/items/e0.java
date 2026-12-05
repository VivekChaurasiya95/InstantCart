package in.swiggy.dls.im.componentkit.items;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83816a;
    public final kotlin.jvm.functions.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.c f83817c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f83818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r0 f83819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d1 f83820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function2 f83821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f83822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f83823i;

    public e0(String str, kotlin.jvm.functions.c cVar, kotlin.jvm.functions.c cVar2, String str2, r0 r0Var, d1 d1Var, Function2 function2, Function1 function1, boolean z) {
        str.getClass();
        str2.getClass();
        r0Var.getClass();
        this.f83816a = str;
        this.b = cVar;
        this.f83817c = cVar2;
        this.f83818d = str2;
        this.f83819e = r0Var;
        this.f83820f = d1Var;
        this.f83821g = function2;
        this.f83822h = function1;
        this.f83823i = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return Intrinsics.e(this.f83816a, e0Var.f83816a) && Intrinsics.e(this.b, e0Var.b) && Intrinsics.e(this.f83817c, e0Var.f83817c) && Intrinsics.e(this.f83818d, e0Var.f83818d) && Intrinsics.e(this.f83819e, e0Var.f83819e) && Intrinsics.e(this.f83820f, e0Var.f83820f) && Intrinsics.e(this.f83821g, e0Var.f83821g) && Intrinsics.e(this.f83822h, e0Var.f83822h) && this.f83823i == e0Var.f83823i;
    }

    public final int hashCode() {
        int iHashCode = (this.f83819e.hashCode() + defpackage.w.b((this.f83817c.hashCode() + ((this.b.hashCode() + (this.f83816a.hashCode() * 31)) * 31)) * 31, 31, this.f83818d)) * 31;
        d1 d1Var = this.f83820f;
        return Boolean.hashCode(this.f83823i) + androidx.activity.a.b((this.f83821g.hashCode() + ((iHashCode + (d1Var == null ? 0 : d1Var.hashCode())) * 31)) * 31, 31, this.f83822h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoItem(videoId=");
        sb.append(this.f83816a);
        sb.append(", mediaSource=");
        sb.append(this.b);
        sb.append(", fallbackMediaSource=");
        sb.append(this.f83817c);
        sb.append(", thumbnailId=");
        sb.append(this.f83818d);
        sb.append(", playerClientManager=");
        sb.append(this.f83819e);
        sb.append(", videoItemAnalyticsData=");
        sb.append(this.f83820f);
        sb.append(", onPlayerError=");
        sb.append(this.f83821g);
        sb.append(", canStartPlayback=");
        sb.append(this.f83822h);
        sb.append(", showPlayPauseControl=");
        return defpackage.w.q(sb, this.f83823i, ")");
    }

    public /* synthetic */ e0(String str, kotlin.jvm.functions.c cVar, kotlin.jvm.functions.c cVar2, String str2, r0 r0Var, d1 d1Var, Function2 function2, int i2) {
        this(str, cVar, cVar2, str2, r0Var, (i2 & 32) != 0 ? null : d1Var, function2, new in.swiggy.dls.do_component_kit.offerwidget.v1.b(6), false);
    }
}
