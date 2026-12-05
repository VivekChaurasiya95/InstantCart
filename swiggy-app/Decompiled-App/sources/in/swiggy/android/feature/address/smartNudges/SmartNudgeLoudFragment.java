package in.swiggy.android.feature.address.smartNudges;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import defpackage.w;
import in.juspay.airborne.ota.Constants;
import in.swiggy.android.apputils.AddressTwoStepScreen1Configuration;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.databinding.g2;
import in.swiggy.android.mvvm.utils.f;
import in.swiggy.android.nudgeFramework.Nudge;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/feature/address/smartNudges/SmartNudgeLoudFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/feature/address/smartNudges/c;", "Lin/swiggy/android/databinding/g2;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/d", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SmartNudgeLoudFragment extends BaseBottomSheetDialogFragment<c, g2> {
    public in.swiggy.android.overlay.handler.b Z1;
    public in.swiggy.android.nudgeFramework.d a2;
    public IFeatureFlags b2;
    public final f c2;
    public final in.swiggy.android.commonapp.navigator.e d2;
    public boolean e2;
    public static final /* synthetic */ k[] g2 = {new PropertyReference1Impl(SmartNudgeLoudFragment.class, "callback", "getCallback()Lin/swiggy/android/feature/address/smartNudges/ISmartNudgeDismissListener;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, SmartNudgeLoudFragment.class, "nudge", "getNudge()Lin/swiggy/android/nudgeFramework/Nudge;", 0)};
    public static final in.swiggy.android.commonapp.navigator.d f2 = new in.swiggy.android.commonapp.navigator.d(11);

    public SmartNudgeLoudFragment() {
        super(t.smart_nudge_fragment, q.a(c.class));
        this.c2 = new f(this, a.class);
        this.d2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.e2 = true;
    }

    public final Nudge L1() {
        return (Nudge) this.d2.getValue(this, g2[1]);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        this.e2 = true;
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
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light));
        ((c) E1()).U3(L1());
        final int i2 = 0;
        ((c) E1()).S3().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(17, new Function1(this) { // from class: in.swiggy.android.feature.address.smartNudges.e
            public final /* synthetic */ SmartNudgeLoudFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FragmentActivity activity;
                int i3 = i2;
                SmartNudgeLoudFragment smartNudgeLoudFragment = this.b;
                Boolean bool = (Boolean) obj;
                switch (i3) {
                    case 0:
                        in.swiggy.android.commonapp.navigator.d dVar = SmartNudgeLoudFragment.f2;
                        if (bool.booleanValue()) {
                            String str = smartNudgeLoudFragment.L1().f60499e;
                            if (str != null && (activity = smartNudgeLoudFragment.getActivity()) != null) {
                                in.swiggy.android.utils.c.m(activity, null, new AddressTwoStepScreen1Configuration(false, true, false, w.k("inapp-nudge-", smartNudgeLoudFragment.L1().f60502h), null, null, 1008), -1, str, null, smartNudgeLoudFragment.L1(), null, 130);
                            }
                            smartNudgeLoudFragment.dismiss();
                        }
                        break;
                    default:
                        in.swiggy.android.commonapp.navigator.d dVar2 = SmartNudgeLoudFragment.f2;
                        if (bool.booleanValue()) {
                            smartNudgeLoudFragment.dismiss();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }));
        final int i3 = 1;
        ((c) E1()).R3().observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(17, new Function1(this) { // from class: in.swiggy.android.feature.address.smartNudges.e
            public final /* synthetic */ SmartNudgeLoudFragment b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                FragmentActivity activity;
                int i4 = i3;
                SmartNudgeLoudFragment smartNudgeLoudFragment = this.b;
                Boolean bool = (Boolean) obj;
                switch (i4) {
                    case 0:
                        in.swiggy.android.commonapp.navigator.d dVar = SmartNudgeLoudFragment.f2;
                        if (bool.booleanValue()) {
                            String str = smartNudgeLoudFragment.L1().f60499e;
                            if (str != null && (activity = smartNudgeLoudFragment.getActivity()) != null) {
                                in.swiggy.android.utils.c.m(activity, null, new AddressTwoStepScreen1Configuration(false, true, false, w.k("inapp-nudge-", smartNudgeLoudFragment.L1().f60502h), null, null, 1008), -1, str, null, smartNudgeLoudFragment.L1(), null, 130);
                            }
                            smartNudgeLoudFragment.dismiss();
                        }
                        break;
                    default:
                        in.swiggy.android.commonapp.navigator.d dVar2 = SmartNudgeLoudFragment.f2;
                        if (bool.booleanValue()) {
                            smartNudgeLoudFragment.dismiss();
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
        in.swiggy.android.nudgeFramework.d dVar = this.a2;
        if (dVar == null) {
            Intrinsics.l("nudgesManager");
            throw null;
        }
        dVar.e();
        if (this.e2) {
            ((c) E1()).T3();
            ((a) this.c2.getValue(this, g2[0])).F0();
            in.swiggy.android.overlay.handler.b bVar = this.Z1;
            if (bVar == null) {
                Intrinsics.l("overlayUseCase");
                throw null;
            }
            g gVar = new g(OverlayType.SMART_ADDRESS_NUDGE, OverlayRemovalState.ALL_SCREENS);
            String str = in.swiggy.android.overlay.handler.b.f61314k;
            bVar.a(gVar, false);
        }
    }
}
