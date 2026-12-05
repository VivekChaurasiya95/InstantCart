package in.swiggy.android.dash.timeline.list.viewModel.component;

import in.swiggy.android.dash.timeline.list.viewModel.z;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;

/* JADX INFO: loaded from: classes3.dex */
public final class l extends z {
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f41072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f41073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f41074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f41075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f41076g;

    public /* synthetic */ l(int i2, int i3, int i4, boolean z) {
        this((i4 & 4) != 0 ? false : z, (i4 & 1) != 0 ? 0 : i2, (i4 & 2) != 0 ? 0 : i3, 0, 0);
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final boolean d() {
        return this.f41073d || this.b + this.f41072c != 0;
    }

    @Override // in.swiggy.android.dash.timeline.list.viewModel.z
    public final void e(TimelineState timelineState) {
        timelineState.getClass();
    }

    public l(boolean z, int i2, int i3, int i4, int i5) {
        super("padding_seperator");
        this.b = i2;
        this.f41072c = i3;
        this.f41073d = z;
        this.f41074e = i4;
        this.f41075f = i5;
        this.f41076g = z ? 0 : 8;
    }
}
