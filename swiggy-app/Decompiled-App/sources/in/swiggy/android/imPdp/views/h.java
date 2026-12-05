package in.swiggy.android.imPdp.views;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53029a;
    public final /* synthetic */ IMPdpFragment b;

    public /* synthetic */ h(IMPdpFragment iMPdpFragment, int i2) {
        this.f53029a = i2;
        this.b = iMPdpFragment;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f53029a;
        IMPdpFragment iMPdpFragment = this.b;
        switch (i2) {
            case 0:
                String str = iMPdpFragment.c2;
                if (str == null) {
                    return Unit.f87273a;
                }
                iMPdpFragment.c2 = null;
                ((in.swiggy.android.imPdp.databinding.d) iMPdpFragment.t1()).E.post(new g(1, iMPdpFragment, str));
                return Unit.f87273a;
            case 1:
                in.swiggy.android.commonapp.navigator.a aVar = IMPdpFragment.g2;
                Bundle arguments = iMPdpFragment.getArguments();
                return Intrinsics.e(arguments != null ? Boolean.valueOf(arguments.getBoolean("KEY_OPEN_FULL_SCREEN", false)) : null, Boolean.TRUE) ? "full_screen" : "popup";
            case 2:
                in.swiggy.android.commonapp.navigator.a aVar2 = IMPdpFragment.g2;
                return new in.swiggy.android.commonsui.lifecycle.a(iMPdpFragment);
            default:
                in.swiggy.android.commonapp.navigator.a aVar3 = IMPdpFragment.g2;
                ((in.swiggy.android.imPdp.viewmodels.h) iMPdpFragment.u1()).a4().o(new in.swiggy.android.imCart.operations.d(false));
                return Unit.f87273a;
        }
    }
}
