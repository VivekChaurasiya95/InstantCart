package in.swiggy.android.commonsui.ui.arch;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.v;
import androidx.compose.runtime.l0;
import androidx.core.view.l2;
import androidx.core.view.m2;
import androidx.core.view.n2;
import androidx.core.view.o2;
import androidx.databinding.z;
import androidx.lifecycle.Lifecycle;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commonsui.ui.o;
import in.swiggy.android.commonsui.view.j;
import in.swiggy.android.commonsui.view.l;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment;
import in.swiggy.android.mvvm.aarch.a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/mvvm/aarch/a;", "VM", "Landroidx/databinding/z;", "VB", "Lin/swiggy/android/mvvm/aarch/MvvmBottomSheetDialogFragment;", "Lin/swiggy/android/commonsui/view/j;", "commonsui"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class BaseBottomSheetDialogFragment<VM extends in.swiggy.android.mvvm.aarch.a, VB extends z> extends MvvmBottomSheetDialogFragment<VM, VB> implements j {
    public static final /* synthetic */ int Y1 = 0;
    public final g W1;
    public final Lazy X1;

    public BaseBottomSheetDialogFragment(int i2, kotlin.jvm.internal.f fVar) {
        g gVar = new g();
        super(i2, fVar);
        this.W1 = gVar;
        this.X1 = LazyKt.lazy(new l0(this, 1));
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard
    public void A1() {
    }

    public final void J1(ThemeType themeType) {
        Window window;
        com.facebook.appevents.cloudbridge.c m2Var;
        themeType.getClass();
        Dialog dialog = getDialog();
        if (dialog == null || (window = dialog.getWindow()) == null) {
            return;
        }
        v vVar = new v(window.getDecorView());
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            m2Var = new o2(window, vVar);
        } else if (i2 >= 30) {
            m2Var = new n2(window, vVar);
        } else {
            m2Var = i2 >= 26 ? new m2(window, vVar) : new l2(window, vVar);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            window.setNavigationBarDividerColor(0);
        }
        if (themeType == ThemeType.DARK) {
            m2Var.Y(false);
        } else {
            window.setNavigationBarColor(-1);
            m2Var.Y(true);
        }
    }

    @Override // in.swiggy.android.commonsui.view.j
    public final void m1(l lVar) {
        this.W1.m1(lVar);
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, o.DialogStyle);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        final com.google.android.material.bottomsheet.g gVar = (com.google.android.material.bottomsheet.g) dialogOnCreateDialog;
        dialogOnCreateDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: in.swiggy.android.commonsui.ui.arch.a
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                int i2 = BaseBottomSheetDialogFragment.Y1;
                Context context = gVar.getContext();
                BaseBottomSheetDialogFragment baseBottomSheetDialogFragment = this;
                com.facebook.appevents.internal.e.E(context, baseBottomSheetDialogFragment.getView());
                baseBottomSheetDialogFragment.E1().getClass();
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        Lifecycle lifecycle = getViewLifecycleOwner().getLifecycle();
        g gVar = this.W1;
        com.google.android.play.core.appupdate.b.I(lifecycle, gVar);
        E1().f57508a = getArguments();
        E1().init();
        gVar.b = D1().f10142e;
        E1().b.observe(getViewLifecycleOwner(), new m(new coil3.disk.a(this, 29)));
        D1().N(225, E1());
        D1().j();
    }
}
