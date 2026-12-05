package in.swiggy.android.mvvm.aarch;

import android.app.Dialog;
import android.os.Bundle;
import androidx.databinding.z;
import dagger.android.support.DaggerDialogFragment;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.mvvm.aarch.a;
import in.swiggy.android.mvvm.utils.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0005¨\u0006\u0006"}, d2 = {"Lin/swiggy/android/mvvm/aarch/MvvmDialogFragment;", "Lin/swiggy/android/mvvm/aarch/a;", "VM", "Landroidx/databinding/z;", "VB", "Ldagger/android/support/DaggerDialogFragment;", "mvvm"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class MvvmDialogFragment<VM extends a, VB extends z> extends DaggerDialogFragment {
    public static final /* synthetic */ k[] V = {new PropertyReference1Impl(MvvmDialogFragment.class, CLConstants.CRED_TYPE_BINDING, "getBinding()Landroidx/databinding/ViewDataBinding;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, MvvmDialogFragment.class, "isFragCancelable", "isFragCancelable()Z", 0), new MutablePropertyReference1Impl(MvvmDialogFragment.class, "isDarkBg", "isDarkBg()Z", 0)};
    public final int O;
    public javax.inject.a P;
    public final Lazy Q;
    public final kotlin.properties.d R;
    public final in.swiggy.android.commonapp.navigator.e S;
    public final in.swiggy.android.commonapp.navigator.e T;
    public boolean U;

    public MvvmDialogFragment(int i2, kotlin.jvm.internal.f fVar) {
        this.O = i2;
        d dVar = new d(this, fVar, this);
        Lazy lazy = p.f32020a;
        this.Q = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) dVar);
        V[0].getClass();
        h hVar = new h(this);
        if (!(hVar instanceof h)) {
            androidx.work.impl.model.p.j();
            throw null;
        }
        this.R = new in.swiggy.android.mvvm.utils.a(hVar.f57958a, null);
        this.S = in.swiggy.android.instamart_widgets.di.a.f(this);
        this.T = in.swiggy.android.instamart_widgets.di.a.f(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.U) {
            return;
        }
        k[] kVarArr = V;
        this.S.O(this, kVarArr[1], Boolean.TRUE);
        this.T.O(this, kVarArr[2], Boolean.FALSE);
        this.U = true;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        k[] kVarArr = V;
        k kVar = kVarArr[1];
        in.swiggy.android.commonapp.navigator.e eVar = this.S;
        dialogOnCreateDialog.setCancelable(((Boolean) eVar.getValue(this, kVar)).booleanValue());
        dialogOnCreateDialog.setCanceledOnTouchOutside(((Boolean) eVar.getValue(this, kVarArr[1])).booleanValue());
        dialogOnCreateDialog.setOnDismissListener(new in.swiggy.android.dls.bottomhalfcards.e(this, 1));
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        v1().O3();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i2, strArr, iArr);
        v1().getClass();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        v1().P3();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        try {
            super.onStart();
            w1();
        } catch (Exception unused) {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        v1().Q3();
    }

    public final z u1() {
        return (z) this.R.getValue(this, V[0]);
    }

    public final a v1() {
        return (a) this.Q.getF87262a();
    }

    public void w1() {
    }
}
