package in.swiggy.android.menupage.fragment;

import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.menupage.viewmodel.s;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56292a;
    public final /* synthetic */ MenuFragmentV4 b;

    public /* synthetic */ a(MenuFragmentV4 menuFragmentV4, int i2) {
        this.f56292a = i2;
        this.b = menuFragmentV4;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f56292a;
        MenuFragmentV4 menuFragmentV4 = this.b;
        switch (i2) {
            case 0:
                int i3 = MenuFragmentV4.p2;
                dagger.a aVar = menuFragmentV4.T1;
                if (aVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                return new in.swiggy.android.menupage.tooltip.a((j) obj);
            case 1:
                int i4 = MenuFragmentV4.p2;
                if (menuFragmentV4.isAdded() && menuFragmentV4.getView() != null && menuFragmentV4.d2) {
                    menuFragmentV4.d2 = false;
                    menuFragmentV4.R1(true);
                    in.swiggy.android.menupage.menuprogressbar.a aVar2 = menuFragmentV4.g2;
                    if (aVar2 != null) {
                        menuFragmentV4.g2 = null;
                        aVar2.invoke();
                    }
                }
                return Unit.f87273a;
            default:
                int i5 = MenuFragmentV4.p2;
                ((s) menuFragmentV4.u1()).t5(null, false);
                return Unit.f87273a;
        }
    }
}
