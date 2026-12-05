package in.swiggy.android.imshoppinglist.fragments;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.view.o0;
import androidx.core.view.x0;
import dagger.android.support.DaggerDialogFragment;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.imOverlay.multivariant.viewmodel.j;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/imshoppinglist/fragments/ShoppingListHalfCardFragment;", "Ldagger/android/support/DaggerDialogFragment;", "<init>", "()V", "im-shopping-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListHalfCardFragment extends DaggerDialogFragment {
    public Function0 O = new j(19);
    public dagger.a P;
    public final Lazy Q;
    public final Lazy R;
    public com.bureau.backendconfig.di.c S;
    public final Lazy T;

    public ShoppingListHalfCardFragment() {
        new in.swiggy.android.permission.e(this, z.c("android.permission.CAMERA"));
        this.Q = LazyKt.lazy(new j(20));
        this.R = LazyKt.lazy(new d(this, 5));
        e eVar = new e(this, q.a(in.swiggy.android.imshoppinglist.viewmodels.d.class), this);
        Lazy lazy = p.f32020a;
        this.T = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) eVar);
    }

    public static Unit u1(ShoppingListHalfCardFragment shoppingListHalfCardFragment) {
        Dialog dialog;
        Window window;
        super.onStart();
        if (!((Boolean) shoppingListHalfCardFragment.Q.getF87262a()).booleanValue() && (dialog = shoppingListHalfCardFragment.getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
            window.setStatusBarColor(0);
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                window.setDecorFitsSystemWindows(false);
                View viewFindViewById = dialog.findViewById(R.id.content);
                in.swiggy.android.docamerapaybill.fragments.a aVar = new in.swiggy.android.docamerapaybill.fragments.a(16);
                WeakHashMap weakHashMap = x0.f10008a;
                o0.m(viewFindViewById, aVar);
            } else {
                window.getDecorView().setSystemUiVisibility(i2 >= 26 ? 1296 : 1280);
            }
            window.addFlags(Integer.MIN_VALUE);
        }
        return Unit.f87273a;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, ((Boolean) this.Q.getF87262a()).booleanValue() ? in.swiggy.android.grouporder.f.BottomSheetDialogStyle : in.swiggy.android.imshoppinglist.g.FullScreenBottomSheetDialog);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(new androidx.compose.runtime.internal.f(new c(this, 0), true, -794417071));
        return composeView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        in.swiggy.android.dodineoutwidgets.di.a.r(this, new d(this, 4));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        v1().T3();
        v1().V3();
    }

    public final in.swiggy.android.imshoppinglist.viewmodels.d v1() {
        return (in.swiggy.android.imshoppinglist.viewmodels.d) this.T.getF87262a();
    }
}
