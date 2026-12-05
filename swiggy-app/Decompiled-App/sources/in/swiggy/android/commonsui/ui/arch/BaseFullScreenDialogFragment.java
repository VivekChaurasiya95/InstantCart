package in.swiggy.android.commonsui.ui.arch;

import android.app.Dialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.runtime.l0;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.lifecycle.Lifecycle;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.view.j;
import in.swiggy.android.commonsui.view.l;
import in.swiggy.android.mvvm.aarch.MvvmDialogFragment;
import in.swiggy.android.mvvm.aarch.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/commonsui/ui/arch/BaseFullScreenDialogFragment;", "Lin/swiggy/android/mvvm/aarch/a;", "VM", "Landroidx/databinding/z;", "VB", "Lin/swiggy/android/mvvm/aarch/MvvmDialogFragment;", "Lin/swiggy/android/commonsui/view/j;", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BaseFullScreenDialogFragment<VM extends in.swiggy.android.mvvm.aarch.a, VB extends z> extends MvvmDialogFragment<VM, VB> implements j {
    public static final /* synthetic */ int Y = 0;
    public final g W;
    public final Lazy X;

    public BaseFullScreenDialogFragment(int i2, kotlin.jvm.internal.f fVar) {
        g gVar = new g();
        super(i2, fVar);
        this.W = gVar;
        this.X = LazyKt.lazy(new l0(this, 1));
    }

    @Override // in.swiggy.android.commonsui.view.j
    public final void m1(l lVar) {
        this.W.m1(lVar);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.requestFeature(1);
            if (((Boolean) this.T.getValue(this, MvvmDialogFragment.V[2])).booleanValue()) {
                window.setDimAmount(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
        }
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Lazy lazy = this.X;
        View view = h.d(layoutInflater, this.O, viewGroup, false, (androidx.databinding.g) lazy.getF87262a()).f10142e;
        view.setTag(in.swiggy.android.commonsui.ui.j.tag_data_binding, (androidx.databinding.g) lazy.getF87262a());
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Lifecycle lifecycle = getViewLifecycleOwner().getLifecycle();
        g gVar = this.W;
        com.google.android.play.core.appupdate.b.I(lifecycle, gVar);
        v1().f57508a = getArguments();
        v1().init();
        gVar.b = u1().f10142e;
        v1().f57509c.observe(getViewLifecycleOwner(), new m(new b(this, 1)));
        v1().b.observe(getViewLifecycleOwner(), new m(new c(this, 1)));
        u1().N(225, v1());
        u1().j();
    }
}
