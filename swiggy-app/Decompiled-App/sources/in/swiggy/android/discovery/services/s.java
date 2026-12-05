package in.swiggy.android.discovery.services;

import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import in.swiggy.android.commonapp.databinding.s1;
import in.swiggy.android.discovery.fragment.DiscoveryFragment;
import in.swiggy.android.mndutils.navigation.x4;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42425a;
    public final /* synthetic */ y b;

    public /* synthetic */ s(y yVar, int i2) {
        this.f42425a = i2;
        this.b = yVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        x4 x4Var;
        in.swiggy.android.mndutils.interfaces.s sVar;
        in.swiggy.android.discovery.pageviewmodels.k kVar;
        int i2 = this.f42425a;
        y yVar = this.b;
        switch (i2) {
            case 0:
                ((Boolean) obj).getClass();
                androidx.compose.runtime.internal.b bVar = ((s1) yVar.f42432a.t1()).F;
                bVar.getClass();
                if (bVar.m()) {
                    return (View) bVar.f6553c;
                }
                ViewStub viewStub = (ViewStub) bVar.f6552a;
                if (viewStub != null) {
                    return viewStub.inflate();
                }
                return null;
            case 1:
                String str = (String) obj;
                str.getClass();
                Fragment fragmentC = yVar.c();
                DiscoveryFragment discoveryFragment = fragmentC instanceof DiscoveryFragment ? (DiscoveryFragment) fragmentC : null;
                if (discoveryFragment != null && (kVar = (in.swiggy.android.discovery.pageviewmodels.k) discoveryFragment.u1()) != null) {
                    kVar.b4();
                }
                if (discoveryFragment != null && (x4Var = (x4) discoveryFragment.D1().get()) != null && (sVar = x4Var.f57426a) != null) {
                    ((o) sVar).N0(str);
                }
                return Unit.f87273a;
            default:
                if (yVar.f42432a.L1()) {
                    yVar.A(true);
                } else {
                    yVar.A(false);
                }
                return Unit.f87273a;
        }
    }
}
