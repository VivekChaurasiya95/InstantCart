package in.swiggy.android.discovery.services;

import android.view.View;
import android.view.ViewStub;
import in.swiggy.android.commonapp.databinding.p1;
import in.swiggy.android.commonapp.databinding.s1;
import in.swiggy.android.discovery.fragment.DiscoveryWrapperFragment;
import in.swiggy.android.discovery.usecases.b1;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.discovery.usecases.i1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class u implements ViewStub.OnInflateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42427a;
    public final /* synthetic */ y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42428c;

    public /* synthetic */ u(b1 b1Var, y yVar) {
        this.f42427a = 2;
        this.f42428c = b1Var;
        this.b = yVar;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        int i2 = this.f42427a;
        y yVar = this.b;
        Object obj = this.f42428c;
        switch (i2) {
            case 0:
                h1 h1Var = (h1) obj;
                DiscoveryWrapperFragment discoveryWrapperFragment = yVar.f42432a;
                androidx.databinding.z zVar = (androidx.databinding.z) ((s1) discoveryWrapperFragment.t1()).F.b;
                if (zVar instanceof in.swiggy.android.overlays.databinding.b) {
                    in.swiggy.android.overlays.databinding.b bVar = (in.swiggy.android.overlays.databinding.b) zVar;
                    bVar.N(36, h1Var.d().b());
                    bVar.J(discoveryWrapperFragment);
                }
                break;
            case 1:
                i1 i1Var = (i1) obj;
                DiscoveryWrapperFragment discoveryWrapperFragment2 = yVar.f42432a;
                androidx.databinding.z zVar2 = (androidx.databinding.z) ((s1) discoveryWrapperFragment2.t1()).A.b;
                p1 p1Var = zVar2 instanceof p1 ? (p1) zVar2 : null;
                if (p1Var != null) {
                    p1Var.Z(i1Var.f42854j);
                }
                if (p1Var != null) {
                    p1Var.J(discoveryWrapperFragment2.getViewLifecycleOwner());
                }
                break;
            default:
                b1 b1Var = (b1) obj;
                in.swiggy.android.instamart.databinding.b bVar2 = (in.swiggy.android.instamart.databinding.b) androidx.databinding.h.a(view);
                if (bVar2 != null) {
                    bVar2.Z(b1Var.b());
                    bVar2.J(yVar.f42432a);
                }
                break;
        }
    }

    public /* synthetic */ u(y yVar, Object obj, int i2) {
        this.f42427a = i2;
        this.b = yVar;
        this.f42428c = obj;
    }
}
