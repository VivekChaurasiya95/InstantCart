package in.swiggy.android.fragments;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.newrelic.agent.android.HttpHeaders;
import in.swiggy.android.activities.l;
import in.swiggy.android.commonapp.databinding.m5;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.mvvm.viewmodels.w;
import in.swiggy.android.overlay.data.OverlayRemovalState;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.feature.address.model.Address;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/fragments/OFOEntryPointBottomDialogFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/mvvm/viewmodels/w;", "Lin/swiggy/android/commonapp/databinding/m5;", "<init>", "()V", "in/swiggy/android/commonapp/navigator/e", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OFOEntryPointBottomDialogFragment extends BaseBottomSheetDialogFragment<w, m5> {
    public in.swiggy.android.overlay.handler.b Z1;
    public final in.swiggy.android.commonapp.navigator.e a2;
    public final in.swiggy.android.commonapp.navigator.e b2;
    public final in.swiggy.android.commonapp.navigator.e c2;
    public boolean d2;
    public final in.swiggy.android.commonapp.navigator.e e2;
    public kotlin.jvm.functions.c f2;
    public static final /* synthetic */ k[] h2 = {new MutablePropertyReference1Impl(OFOEntryPointBottomDialogFragment.class, "address", "getAddress()Lin/swiggy/android/tejas/feature/address/model/Address;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, OFOEntryPointBottomDialogFragment.class, HttpHeaders.OPERATION_TYPE, "getOperationType()Lin/swiggy/android/swiggylynx/model/address/edit/OperationType;", 0), new MutablePropertyReference1Impl(OFOEntryPointBottomDialogFragment.class, "source", "getSource()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(OFOEntryPointBottomDialogFragment.class, "businessLine", "getBusinessLine()Lin/swiggy/android/commons/utils/imageutil/BusinessLine;", 0)};
    public static final in.swiggy.android.commonapp.navigator.e g2 = new in.swiggy.android.commonapp.navigator.e(18);

    public OFOEntryPointBottomDialogFragment() {
        super(in.swiggy.android.commonapp.i.ofo_entry_point_btm_dg_fragment, q.a(w.class));
        this.a2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.b2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.c2 = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.d2 = true;
        this.e2 = in.swiggy.android.instamart_widgets.di.a.f(this);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        kotlin.jvm.functions.c cVar = this.f2;
        if (cVar != null) {
            ((w) E1()).T3(cVar);
        }
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), in.swiggy.android.apputils.c.e(6, null, (BusinessLine) this.e2.getValue(this, h2[3]))));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        kotlin.jvm.functions.c cVar;
        dialogInterface.getClass();
        if (Intrinsics.e(((w) E1()).R3().getValue(), Boolean.FALSE) && (cVar = this.f2) != null) {
            k[] kVarArr = h2;
            cVar.invoke((Address) this.a2.getValue(this, kVarArr[0]), (OperationType) this.b2.getValue(this, kVarArr[1]), 0);
        }
        if (this.d2) {
            in.swiggy.android.overlay.handler.b bVar = this.Z1;
            if (bVar == null) {
                Intrinsics.l("overlayUseCase");
                throw null;
            }
            in.swiggy.android.overlay.data.g gVar = new in.swiggy.android.overlay.data.g(OverlayType.ORDER_FOR_OTHERS_OVERLAY, OverlayRemovalState.CURRENT_SCREEN);
            String str = in.swiggy.android.overlay.handler.b.f61314k;
            bVar.a(gVar, false);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        ((w) E1()).R3().observe(getViewLifecycleOwner(), new l(25, new in.swiggy.android.food.feature.offers.bottomsheet.a(this, 3)));
    }
}
