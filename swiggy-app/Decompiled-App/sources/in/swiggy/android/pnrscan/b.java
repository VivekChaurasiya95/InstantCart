package in.swiggy.android.pnrscan;

import android.view.View;
import androidx.fragment.app.Fragment;
import dagger.android.support.DaggerAppCompatActivity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62183a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i2) {
        this.f62183a = i2;
        this.b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f62183a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                IrctcPnrScanErrorFragment irctcPnrScanErrorFragment = (IrctcPnrScanErrorFragment) obj;
                in.swiggy.android.pnrscan_kit.a aVarD1 = irctcPnrScanErrorFragment.D1();
                if (aVarD1 != null) {
                    in.swiggy.android.pnrscan_kit.a.a(aVarD1, "enter_pnr");
                }
                in.swiggy.android.pnrscan_kit.b bVarE1 = irctcPnrScanErrorFragment.E1();
                if (bVarE1 != null) {
                    bVarE1.P();
                }
                irctcPnrScanErrorFragment.dismissAllowingStateLoss();
                return;
            default:
                j jVar = (j) obj;
                in.swiggy.android.pnrscan_kit.a aVar = (in.swiggy.android.pnrscan_kit.a) jVar.f62197i.getF87262a();
                aVar.getClass();
                in.swiggy.android.pnrscan_kit.a.a(aVar, "irctc_pnr_loader_back");
                jVar.m0();
                DaggerAppCompatActivity daggerAppCompatActivity = jVar.f62190a;
                if (daggerAppCompatActivity == null) {
                    Intrinsics.l("activity");
                    throw null;
                }
                Fragment fragmentFindFragmentByTag = daggerAppCompatActivity.getSupportFragmentManager().findFragmentByTag("IrctcPnrScanHalfSheet");
                IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment = fragmentFindFragmentByTag instanceof IrctcPnrScanHalfSheetFragment ? (IrctcPnrScanHalfSheetFragment) fragmentFindFragmentByTag : null;
                if (irctcPnrScanHalfSheetFragment != null) {
                    irctcPnrScanHalfSheetFragment.x1 = true;
                    irctcPnrScanHalfSheetFragment.dismissAllowingStateLoss();
                    return;
                }
                return;
        }
    }
}
