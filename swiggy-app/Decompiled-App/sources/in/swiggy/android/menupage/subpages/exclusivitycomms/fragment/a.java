package in.swiggy.android.menupage.subpages.exclusivitycomms.fragment;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import com.facebook.appevents.internal.e;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.composer.common.s;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56584a;
    public final /* synthetic */ AppType b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ExclusivityCommsBottomSheetFragment f56585c;

    public /* synthetic */ a(AppType appType, ExclusivityCommsBottomSheetFragment exclusivityCommsBottomSheetFragment, int i2) {
        this.f56584a = i2;
        this.b = appType;
        this.f56585c = exclusivityCommsBottomSheetFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f56584a;
        ExclusivityCommsBottomSheetFragment exclusivityCommsBottomSheetFragment = this.f56585c;
        AppType appType = this.b;
        int i3 = 1;
        m mVar = (m) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i2) {
            case 0:
                int i4 = ExclusivityCommsBottomSheetFragment.Z1;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e.e(in.swiggy.android.apputils.c.h(null, appType, null, 29), g.d(-1345360866, new a(appType, exclusivityCommsBottomSheetFragment, i3), i0Var), i0Var, 48);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                int i5 = ExclusivityCommsBottomSheetFragment.Z1;
                i0 i0Var2 = (i0) mVar;
                if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    j.a(s.f37745a.a(in.swiggy.android.apputils.c.k(13, appType, null)), g.d(-245330082, new in.swiggy.android.dls.compose.filterchip.c(exclusivityCommsBottomSheetFragment, 28), i0Var2), i0Var2, 56);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
