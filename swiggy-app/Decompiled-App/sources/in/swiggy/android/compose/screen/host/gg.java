package in.swiggy.android.compose.screen.host;

import android.view.View;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;

/* JADX INFO: loaded from: classes5.dex */
public final class gg implements in.swiggy.android.listingkit.interfaces.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f34985a;
    public final /* synthetic */ ig b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ToolTipTargetData f34986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f34987d;

    public gg(View view, ig igVar, ToolTipTargetData toolTipTargetData, long j2) {
        this.f34985a = view;
        this.b = igVar;
        this.f34986c = toolTipTargetData;
        this.f34987d = j2;
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void a0() {
        this.f34985a.post(new com.google.android.exoplayer2.video.s(this.f34987d, this.b, this.f34986c, 4));
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void z0() {
        this.f34985a.post(new cg(this.b, 2));
    }
}
