package in.swiggy.android.widget.grid.open.item.v4.compose.factory;

import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.v1;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends androidx.databinding.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72514a;
    public final /* synthetic */ i b;

    public /* synthetic */ d(i iVar, int i2) {
        this.f72514a = i2;
        this.b = iVar;
    }

    @Override // androidx.databinding.m
    public final void d(int i2, androidx.databinding.n nVar) {
        int i3 = this.f72514a;
        i iVar = this.b;
        switch (i3) {
            case 0:
                iVar.H(null, iVar.f72528g.b.b);
                break;
            default:
                in.swiggy.android.widget.instamart.item.kit.helpers.m mVar = (in.swiggy.android.widget.instamart.item.kit.helpers.m) iVar.f72528g.f74389c.b;
                if (mVar != null) {
                    b2 b2Var = iVar.f72524c.f72503c;
                    b2Var.f69854a.a(new v1(mVar.f74429a, mVar.b));
                }
                break;
        }
    }
}
