package in.swiggy.android.mvvm.aarch;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.Window;
import androidx.databinding.z;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dagger.j9;
import in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard;
import in.swiggy.android.dls.bottomhalfcards.l;
import in.swiggy.android.mvvm.aarch.a;
import in.swiggy.android.mvvm.utils.h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.q;
import kotlin.reflect.k;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\b\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u00062\u00020\u0007¨\u0006\b"}, d2 = {"Lin/swiggy/android/mvvm/aarch/MvvmBottomSheetDialogFragment;", "Lin/swiggy/android/mvvm/aarch/a;", "VM", "Landroidx/databinding/z;", "VB", "Lin/swiggy/android/dls/bottomhalfcards/DlsBottomHalfCard;", "Ldagger/android/d;", "Lin/swiggy/android/mvvm/injection/a;", "mvvm"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class MvvmBottomSheetDialogFragment<VM extends a, VB extends z> extends DlsBottomHalfCard<VB> implements dagger.android.d, in.swiggy.android.mvvm.injection.a {
    public static final /* synthetic */ k[] V1;
    public javax.inject.a A1;
    public final Lazy C1;
    public final kotlin.properties.d T1;
    public boolean U1;
    public dagger.android.c x1;
    public j9 y1;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MvvmBottomSheetDialogFragment.class, CLConstants.CRED_TYPE_BINDING, "getBinding()Landroidx/databinding/ViewDataBinding;", 0);
        q.f87457a.getClass();
        V1 = new k[]{propertyReference1Impl};
    }

    public MvvmBottomSheetDialogFragment(int i2, kotlin.jvm.internal.f fVar) {
        super(i2);
        c cVar = new c(this, fVar, this);
        Lazy lazy = p.f32020a;
        this.C1 = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) cVar);
        in.swiggy.android.instamart_widgets.pdp.infocard.d dVar = new in.swiggy.android.instamart_widgets.pdp.infocard.d(this, 25);
        V1[0].getClass();
        h hVar = new h(this);
        if (hVar instanceof h) {
            this.T1 = new in.swiggy.android.mvvm.utils.a(hVar.f57958a, dVar);
        } else {
            androidx.work.impl.model.p.j();
            throw null;
        }
    }

    public static void I1(MvvmBottomSheetDialogFragment mvvmBottomSheetDialogFragment) {
        mvvmBottomSheetDialogFragment.H1(true, false, true, true);
    }

    public final z D1() {
        return (z) this.T1.getValue(this, V1[0]);
    }

    public final a E1() {
        return (a) this.C1.getF87262a();
    }

    public void F1() {
        Dialog dialog;
        Window window;
        if (this.R) {
            return;
        }
        Context context = getF30397e();
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        if ((applicationContext instanceof l ? (l) applicationContext : null) == null || !in.swiggy.android.discovery.viewmodels.l.z(getResources().getConfiguration().smallestScreenWidthDp) || (dialog = getDialog()) == null || (window = dialog.getWindow()) == null) {
            return;
        }
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        window.setLayout(in.swiggy.android.discovery.viewmodels.l.t(contextRequireContext), -1);
    }

    public final void H1(boolean z, boolean z2, boolean z3, boolean z4) {
        this.X = z;
        this.W = z3;
        this.Y = z4;
        this.T = z2;
        Dialog dialog = getDialog();
        if (dialog != null) {
            setCancelable(this.W);
            dialog.setCanceledOnTouchOutside(this.W);
        }
        BottomSheetBehavior bottomSheetBehavior = this.e1;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.E(this.Y && !z1());
        }
        this.U1 = true;
    }

    @Override // in.swiggy.android.mvvm.injection.a
    /* JADX INFO: renamed from: c0, reason: from getter */
    public final j9 getN() {
        return this.y1;
    }

    @Override // in.swiggy.android.mvvm.injection.a
    public final void f1(j9 j9Var) {
        this.y1 = j9Var;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        context.getClass();
        j9 j9Var = this.y1;
        if (j9Var == null || !j9Var.a(this)) {
            com.google.android.gms.dynamite.f.t0(this);
        }
        super.onAttach(context);
        this.R = com.facebook.appevents.c.E(context);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.U1) {
            return;
        }
        I1(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        E1().O3();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i2, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i2, strArr, iArr);
        E1().getClass();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        E1().P3();
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        try {
            super.onStart();
            F1();
        } catch (Exception unused) {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        E1().Q3();
    }

    @Override // dagger.android.d
    public final dagger.android.b t() {
        dagger.android.c cVar = this.x1;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("androidInjector");
        throw null;
    }
}
