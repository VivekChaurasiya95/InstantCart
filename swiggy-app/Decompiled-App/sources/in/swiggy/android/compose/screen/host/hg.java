package in.swiggy.android.compose.screen.host;

import android.view.View;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;

/* JADX INFO: loaded from: classes5.dex */
public final class hg implements in.swiggy.android.listingkit.interfaces.t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f35019a;
    public final /* synthetic */ ig b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.dish.compose.kit.s0 f35020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ToolTipTargetData f35021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f35022e;

    public hg(View view, ig igVar, in.swiggy.android.widget.dish.compose.kit.s0 s0Var, ToolTipTargetData toolTipTargetData, long j2) {
        this.f35019a = view;
        this.b = igVar;
        this.f35020c = s0Var;
        this.f35021d = toolTipTargetData;
        this.f35022e = j2;
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void a0() {
        this.f35019a.post(new com.phonepe.intent.sdk.api.d(this.b, this.f35020c, this.f35021d, this.f35022e, 3));
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void z0() {
        this.f35019a.post(new cg(this.b, 3));
    }
}
