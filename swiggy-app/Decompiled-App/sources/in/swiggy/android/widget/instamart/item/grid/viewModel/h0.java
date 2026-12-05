package in.swiggy.android.widget.instamart.item.grid.viewModel;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes8.dex */
public final class h0 extends in.swiggy.android.widget.commons.d implements in.swiggy.android.widget.instamart.item.kit.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.dependencies.a f74212a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f74213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f74214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f74215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f74216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f74217g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f74218h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f74219i;

    public h0(in.swiggy.android.widget.instamart.item.dependencies.a aVar, BusinessLine businessLine, String str, int i2, int i3, int i4, int i5, int i6) {
        businessLine.getClass();
        this.f74212a = aVar;
        this.b = businessLine;
        this.f74213c = str;
        this.f74214d = i2;
        this.f74215e = i3;
        this.f74216f = i4;
        this.f74217g = i5;
        this.f74218h = i6;
        this.f74219i = LazyKt.lazy(new f(this, 3));
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.c
    public final int b() {
        return this.f74218h;
    }
}
