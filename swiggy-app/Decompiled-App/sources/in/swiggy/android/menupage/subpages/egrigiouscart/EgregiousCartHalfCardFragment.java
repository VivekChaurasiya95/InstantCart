package in.swiggy.android.menupage.subpages.egrigiouscart;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.runtime.internal.f;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import dagger.android.support.DaggerDialogFragment;
import defpackage.w;
import in.swiggy.android.commons.utils.m;
import in.swiggy.android.commons.utils.p;
import in.swiggy.android.dagger.k2;
import in.swiggy.android.foodcommons.j;
import in.swiggy.android.tejas.feature.egregiouscart.model.EgregiousCartComms;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/menupage/subpages/egrigiouscart/EgregiousCartHalfCardFragment;", "Ldagger/android/support/DaggerDialogFragment;", "<init>", "()V", "menupage"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EgregiousCartHalfCardFragment extends DaggerDialogFragment {
    public k2 O;
    public final Lazy P;

    public EgregiousCartHalfCardFragment() {
        c cVar = new c(this, q.a(in.swiggy.android.feature.egregiouscart.viewmodel.a.class), this);
        Lazy lazy = p.f32020a;
        this.P = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) cVar);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, j.BottomSheetDialogStyle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String title;
        String restaurantId;
        layoutInflater.getClass();
        Bundle arguments = getArguments();
        EgregiousCartComms egregiousCartComms = arguments != null ? (EgregiousCartComms) arguments.getParcelable("egregiousCartData") : null;
        in.swiggy.android.feature.egregiouscart.viewmodel.a aVarU1 = u1();
        String str = "";
        if (egregiousCartComms == null || (title = egregiousCartComms.getTitle()) == null) {
            title = "";
        }
        if (egregiousCartComms != null && (restaurantId = egregiousCartComms.getRestaurantId()) != null) {
            str = restaurantId;
        }
        aVarU1.getClass();
        in.swiggy.android.analytics.interfaces.a aVar = aVarU1.b;
        if (aVar == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        in.swiggy.android.analytics.gtm.c cVarQ = aVar.q("menu", "impression-egregious-cart-pop-up", w.D("{\n\"banner_text\":\"", title, "\"\n}"), null, w.D("{\n\"restaurant_id\":\"", str, "\",\n\"egregious_cart_type\":1\n}"));
        in.swiggy.android.analytics.interfaces.a aVar2 = aVarU1.b;
        if (aVar2 == null) {
            Intrinsics.l("mSwiggyEventHandler");
            throw null;
        }
        aVar2.a(cVarQ);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(new f(new a(0, this, egregiousCartComms), true, -1299945306));
        return composeView;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        Window window;
        try {
            super.onStart();
            Dialog dialog = getDialog();
            if (dialog == null || (window = dialog.getWindow()) == null) {
                return;
            }
            window.setLayout(-1, -1);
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

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        in.swiggy.android.feature.egregiouscart.c cVar = new in.swiggy.android.feature.egregiouscart.c(viewLifecycleOwner, this);
        MutableLiveData mutableLiveData = u1().f48653d;
        mutableLiveData.getClass();
        mutableLiveData.observe(viewLifecycleOwner, new m(new in.swiggy.android.dodigitalmenu.navigator.b(cVar, 17)));
    }

    public final in.swiggy.android.feature.egregiouscart.viewmodel.a u1() {
        return (in.swiggy.android.feature.egregiouscart.viewmodel.a) this.P.getF87262a();
    }
}
