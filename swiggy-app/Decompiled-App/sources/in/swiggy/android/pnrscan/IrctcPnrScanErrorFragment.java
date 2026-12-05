package in.swiggy.android.pnrscan;

import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.WindowManager;
import in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lin/swiggy/android/pnrscan/IrctcPnrScanErrorFragment;", "Lin/swiggy/android/dls/bottomhalfcards/DlsBottomHalfCard;", "Lin/swiggy/android/pnrscan/databinding/b;", "<init>", "()V", "pnr-scan"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IrctcPnrScanErrorFragment extends DlsBottomHalfCard<in.swiggy.android.pnrscan.databinding.b> {
    public IrctcPnrScanErrorFragment() {
        super(z.fragment_irctc_pnr_scan_error);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public final void A1() {
        in.swiggy.android.pnrscan_kit.a aVarD1 = D1();
        if (aVarD1 != null) {
            in.swiggy.android.pnrscan_kit.a.a(aVarD1, "dismiss");
        }
        in.swiggy.android.pnrscan_kit.b bVarE1 = E1();
        if (bVarE1 != null) {
            bVarE1.U();
        }
    }

    public final in.swiggy.android.pnrscan_kit.a D1() {
        in.swiggy.android.pnrscan_kit.b bVarE1 = E1();
        if (bVarE1 != null) {
            return bVarE1.H();
        }
        return null;
    }

    public final in.swiggy.android.pnrscan_kit.b E1() {
        LayoutInflater.Factory activity = getActivity();
        if (activity instanceof in.swiggy.android.pnrscan_kit.b) {
            return (in.swiggy.android.pnrscan_kit.b) activity;
        }
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        this.R = com.facebook.appevents.c.E(context);
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        in.swiggy.android.pnrscan_kit.a aVarD1 = D1();
        if (aVarD1 != null) {
            in.swiggy.android.pnrscan_kit.a.a(aVarD1, "dismiss");
        }
        in.swiggy.android.pnrscan_kit.b bVarE1 = E1();
        if (bVarE1 != null) {
            bVarE1.U();
        }
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        try {
            super.onStart();
        } catch (WindowManager.BadTokenException unused) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        } catch (IllegalStateException unused2) {
            if (isAdded()) {
                dismissAllowingStateLoss();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:74:0x00f9  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v4 java.lang.Object, still in use, count: 2, list:
          (r5v4 java.lang.Object) from 0x00f5: PHI (r5 I:??) = (r5v1 java.lang.Object), (r5v4 java.lang.Object) binds: [B:71:0x00f4, B:91:0x00f5] A[DONT_GENERATE, DONT_INLINE]
          (r5v4 java.lang.Object) from 0x00e7: CHECK_CAST (in.swiggy.android.pnrscan_kit.PnrScanSource) (r5v4 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(android.view.View r8, android.os.Bundle r9) {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.pnrscan.IrctcPnrScanErrorFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }
}
