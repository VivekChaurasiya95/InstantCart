package in.swiggy.android.feature.address.dormantNudges;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.databinding.x;
import in.swiggy.android.overlay.data.OverlayRemovalState;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.overlay.data.g;
import in.swiggy.android.p;
import in.swiggy.android.t;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/feature/address/dormantNudges/DormantAddressNudgeFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/feature/address/dormantNudges/d;", "Lin/swiggy/android/databinding/x;", "<init>", "()V", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DormantAddressNudgeFragment extends BaseBottomSheetDialogFragment<d, x> {
    public static final /* synthetic */ k[] e2;
    public in.swiggy.android.overlay.handler.b Z1;
    public a a2;
    public final in.swiggy.android.mvvm.utils.f b2;
    public boolean c2;
    public BusinessLine d2;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(DormantAddressNudgeFragment.class, "callback", "getCallback()Lin/swiggy/android/feature/address/dormantNudges/IDormantNudgeDismissListener;", 0);
        q.f87457a.getClass();
        e2 = new k[]{propertyReference1Impl};
    }

    public DormantAddressNudgeFragment() {
        super(t.dormant_nudge_fragment, q.a(d.class));
        this.b2 = new in.swiggy.android.mvvm.utils.f(this, f.class);
        this.c2 = true;
        this.d2 = BusinessLine.Food;
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        this.c2 = true;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setStatusBarColor(dialogOnCreateDialog.getContext().getColor(p.transparent));
        }
        return dialogOnCreateDialog;
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.apputils.c.i(12, AppType.Swiggy, this.d2)));
        ((d) E1()).U3();
        final int i2 = 0;
        ((d) E1()).S3().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(16, new Function1(this) { // from class: in.swiggy.android.feature.address.dormantNudges.b
            public final /* synthetic */ DormantAddressNudgeFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Boolean bool = (Boolean) obj;
                switch (i2) {
                    case 0:
                        k[] kVarArr = DormantAddressNudgeFragment.e2;
                        if (bool.booleanValue()) {
                            DormantAddressNudgeFragment dormantAddressNudgeFragment = this.b;
                            in.swiggy.android.utils.c.s(dormantAddressNudgeFragment, 145, false, true, dormantAddressNudgeFragment.d2, 64);
                            dormantAddressNudgeFragment.dismiss();
                        }
                        break;
                    default:
                        k[] kVarArr2 = DormantAddressNudgeFragment.e2;
                        if (bool.booleanValue()) {
                            this.b.dismiss();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i3 = 1;
        ((d) E1()).R3().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(16, new Function1(this) { // from class: in.swiggy.android.feature.address.dormantNudges.b
            public final /* synthetic */ DormantAddressNudgeFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Boolean bool = (Boolean) obj;
                switch (i3) {
                    case 0:
                        k[] kVarArr = DormantAddressNudgeFragment.e2;
                        if (bool.booleanValue()) {
                            DormantAddressNudgeFragment dormantAddressNudgeFragment = this.b;
                            in.swiggy.android.utils.c.s(dormantAddressNudgeFragment, 145, false, true, dormantAddressNudgeFragment.d2, 64);
                            dormantAddressNudgeFragment.dismiss();
                        }
                        break;
                    default:
                        k[] kVarArr2 = DormantAddressNudgeFragment.e2;
                        if (bool.booleanValue()) {
                            this.b.dismiss();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        a aVar = this.a2;
        if (aVar == null) {
            Intrinsics.l("dormantAddressHalfCardManager");
            throw null;
        }
        aVar.f47634e = false;
        if (this.c2) {
            ((d) E1()).T3();
            ((f) this.b2.getValue(this, e2[0])).T();
            in.swiggy.android.overlay.handler.b bVar = this.Z1;
            if (bVar == null) {
                Intrinsics.l("overlayUseCase");
                throw null;
            }
            g gVar = new g(OverlayType.DORMANT_ADDRESS_NUDGE, OverlayRemovalState.ALL_SCREENS);
            String str = in.swiggy.android.overlay.handler.b.f61314k;
            bVar.a(gVar, false);
        }
    }
}
