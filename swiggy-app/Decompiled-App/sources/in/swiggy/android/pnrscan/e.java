package in.swiggy.android.pnrscan;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class e implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IrctcPnrScanHalfSheetFragment f62186a;

    public /* synthetic */ e(IrctcPnrScanHalfSheetFragment irctcPnrScanHalfSheetFragment) {
        this.f62186a = irctcPnrScanHalfSheetFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        in.swiggy.android.pnrscan_kit.a aVarD1 = this.f62186a.D1();
        if (aVarD1 != null) {
            in.swiggy.android.pnrscan_kit.a.c(aVarD1, "irctc_pnr_file_size", String.format("%.2fMB", Arrays.copyOf(new Object[]{Double.valueOf(((double) iIntValue) / 1048576.0d)}, 1)), 4);
        }
        return Unit.f87273a;
    }
}
