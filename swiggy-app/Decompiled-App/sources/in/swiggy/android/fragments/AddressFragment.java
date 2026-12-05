package in.swiggy.android.fragments;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.y1;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.base.fragments.arch.ComponentBaseFragment;
import in.swiggy.android.commonapp.databinding.q1;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.dls.titleBar.DlsTitleBar;
import in.swiggy.android.mvvm.viewmodels.account.k;
import in.swiggy.android.mvvm.viewmodels.account.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.q;
import kotlinx.coroutines.o0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/fragments/AddressFragment;", "Lin/swiggy/android/base/fragments/arch/ComponentBaseFragment;", "Lin/swiggy/android/mvvm/viewmodels/account/i;", "Lin/swiggy/android/commonapp/databinding/q1;", "<init>", "()V", "in/swiggy/android/dls/titleBar/delegate/f", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class AddressFragment extends ComponentBaseFragment<in.swiggy.android.mvvm.viewmodels.account.i, q1> {
    public static final /* synthetic */ int C0 = 0;
    public in.swiggy.android.dochatbot.databinding.b A0;

    public AddressFragment() {
        super(in.swiggy.android.commonapp.i.fragment_address_v2, q.a(in.swiggy.android.mvvm.viewmodels.account.i.class));
    }

    public final void C1(List list, m mVar, int i2) {
        boolean z;
        i0 i0Var = (i0) mVar;
        i0Var.l0(198605395);
        int i3 = (i0Var.i(list) ? 4 : 2) | i2 | (i0Var.i(this) ? 32 : 16);
        boolean z2 = false;
        if (i0Var.Z(i3 & 1, (i3 & 19) != 18)) {
            ArrayList arrayList = new ArrayList();
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
            Ref$ObjectRef ref$ObjectRef4 = new Ref$ObjectRef();
            i0Var.j0(1881241311);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
                if (aVar instanceof n) {
                    i0Var.j0(1734825989);
                    i0Var.s(z2);
                    n nVar = (n) aVar;
                    ref$ObjectRef3.f87429a = new in.swiggy.android.composer.feature.manageAddress.state.g(nVar.v, nVar.C, nVar.A, nVar.D, nVar.z, nVar.y, nVar.B);
                    arrayList = arrayList;
                    ref$ObjectRef2 = ref$ObjectRef2;
                    z = false;
                } else if (aVar instanceof in.swiggy.android.mvvm.viewmodels.q) {
                    i0Var.j0(1735469115);
                    in.swiggy.android.mvvm.viewmodels.q qVar = (in.swiggy.android.mvvm.viewmodels.q) aVar;
                    MutableLiveData mutableLiveData = qVar.w;
                    mutableLiveData.getClass();
                    h1 h1VarO = coil3.network.g.O(mutableLiveData, mutableLiveData.getValue(), i0Var, 0);
                    MutableLiveData mutableLiveData2 = qVar.x;
                    mutableLiveData2.getClass();
                    ref$ObjectRef2.f87429a = new in.swiggy.android.composer.feature.manageAddress.state.e(h1VarO, coil3.network.g.O(mutableLiveData2, mutableLiveData2.getValue(), i0Var, 0));
                    i0Var.s(false);
                    arrayList = arrayList;
                    ref$ObjectRef2 = ref$ObjectRef2;
                    z = false;
                } else {
                    final int i4 = 0;
                    boolean z3 = aVar instanceof k;
                    w0 w0Var = l.f6605a;
                    if (z3) {
                        i0Var.j0(471636271);
                        final k kVar = (k) aVar;
                        MutableLiveData mutableLiveData3 = kVar.D;
                        mutableLiveData3.getClass();
                        h1 h1VarO2 = coil3.network.g.O(mutableLiveData3, mutableLiveData3.getValue(), i0Var, 0);
                        MutableLiveData mutableLiveData4 = kVar.z;
                        mutableLiveData4.getClass();
                        h1 h1VarO3 = coil3.network.g.O(mutableLiveData4, mutableLiveData4.getValue(), i0Var, 0);
                        MutableLiveData mutableLiveData5 = kVar.A;
                        mutableLiveData5.getClass();
                        h1 h1VarO4 = coil3.network.g.O(mutableLiveData5, mutableLiveData5.getValue(), i0Var, 0);
                        MutableLiveData mutableLiveData6 = kVar.B;
                        mutableLiveData6.getClass();
                        h1 h1VarO5 = coil3.network.g.O(mutableLiveData6, mutableLiveData6.getValue(), i0Var, 0);
                        MutableLiveData mutableLiveData7 = kVar.G;
                        mutableLiveData7.getClass();
                        h1 h1VarO6 = coil3.network.g.O(mutableLiveData7, mutableLiveData7.getValue(), i0Var, 0);
                        boolean zI = i0Var.i(aVar);
                        Object objU = i0Var.U();
                        if (zI || objU == w0Var) {
                            objU = new Function0() { // from class: in.swiggy.android.fragments.b
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i5 = i4;
                                    k kVar2 = kVar;
                                    switch (i5) {
                                        case 0:
                                            int i6 = AddressFragment.C0;
                                            kVar2.I.run();
                                            break;
                                        case 1:
                                            int i7 = AddressFragment.C0;
                                            kVar2.J.run();
                                            break;
                                        default:
                                            int i8 = AddressFragment.C0;
                                            kVar2.K.run();
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU);
                        }
                        Function0 function0 = (Function0) objU;
                        boolean zI2 = i0Var.i(aVar);
                        Object objU2 = i0Var.U();
                        if (zI2 || objU2 == w0Var) {
                            final int i5 = 1;
                            objU2 = new Function0() { // from class: in.swiggy.android.fragments.b
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i6 = i5;
                                    k kVar2 = kVar;
                                    switch (i6) {
                                        case 0:
                                            int i7 = AddressFragment.C0;
                                            kVar2.I.run();
                                            break;
                                        case 1:
                                            int i8 = AddressFragment.C0;
                                            kVar2.J.run();
                                            break;
                                        default:
                                            int i9 = AddressFragment.C0;
                                            kVar2.K.run();
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU2);
                        }
                        Function0 function1 = (Function0) objU2;
                        boolean zI3 = i0Var.i(aVar);
                        Object objU3 = i0Var.U();
                        if (zI3 || objU3 == w0Var) {
                            final int i6 = 2;
                            objU3 = new Function0() { // from class: in.swiggy.android.fragments.b
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i7 = i6;
                                    k kVar2 = kVar;
                                    switch (i7) {
                                        case 0:
                                            int i8 = AddressFragment.C0;
                                            kVar2.I.run();
                                            break;
                                        case 1:
                                            int i9 = AddressFragment.C0;
                                            kVar2.J.run();
                                            break;
                                        default:
                                            int i10 = AddressFragment.C0;
                                            kVar2.K.run();
                                            break;
                                    }
                                    return Unit.f87273a;
                                }
                            };
                            i0Var.t0(objU3);
                        }
                        MutableLiveData mutableLiveData8 = kVar.F;
                        mutableLiveData8.getClass();
                        z = false;
                        h1 h1VarO7 = coil3.network.g.O(mutableLiveData8, mutableLiveData8.getValue(), i0Var, 0);
                        MutableLiveData mutableLiveData9 = kVar.E;
                        mutableLiveData9.getClass();
                        arrayList.add(new in.swiggy.android.composer.feature.manageAddress.state.b(h1VarO2, h1VarO3, h1VarO4, h1VarO5, h1VarO6, function0, function1, (Function0) objU3, h1VarO7, coil3.network.g.O(mutableLiveData9, mutableLiveData9.getValue(), i0Var, 0)));
                        i0Var.s(false);
                    } else if (aVar instanceof in.swiggy.android.mvvm.viewmodels.account.c) {
                        i0Var.j0(1736723809);
                        boolean zI4 = i0Var.i(aVar);
                        Object objU4 = i0Var.U();
                        if (zI4 || objU4 == w0Var) {
                            objU4 = new in.swiggy.android.feature.landing.service.a((in.swiggy.android.mvvm.viewmodels.account.c) aVar, 25);
                            i0Var.t0(objU4);
                        }
                        ref$ObjectRef4.f87429a = new in.swiggy.android.composer.feature.manageAddress.state.a((Function0) objU4);
                        z = false;
                        i0Var.s(false);
                    } else {
                        if (aVar instanceof in.swiggy.android.viewmodelfactoryutils.f) {
                            i0Var.j0(1737049216);
                            in.swiggy.android.viewmodelfactoryutils.f fVar = (in.swiggy.android.viewmodelfactoryutils.f) aVar;
                            int i7 = fVar.f68431f;
                            ObservableInt observableInt = fVar.q;
                            observableInt.getClass();
                            h1 h1VarE0 = com.google.android.gms.dynamite.f.E0(observableInt, i0Var);
                            ObservableInt observableInt2 = fVar.p;
                            observableInt2.getClass();
                            h1 h1VarE1 = com.google.android.gms.dynamite.f.E0(observableInt2, i0Var);
                            String str = fVar.f68432g;
                            str.getClass();
                            String str2 = fVar.f68433h;
                            str2.getClass();
                            boolean zI5 = i0Var.i(aVar);
                            Object objU5 = i0Var.U();
                            if (zI5 || objU5 == w0Var) {
                                objU5 = new in.swiggy.android.compose.screen.host.composable.b(fVar, 1);
                                i0Var.t0(objU5);
                            }
                            Function0 function2 = (Function0) objU5;
                            String str3 = fVar.f68434i;
                            boolean zI6 = i0Var.i(aVar);
                            Object objU6 = i0Var.U();
                            if (zI6 || objU6 == w0Var) {
                                objU6 = new in.swiggy.android.food.pmm.g(fVar, 5);
                                i0Var.t0(objU6);
                            }
                            String str4 = fVar.f68435j;
                            MutableLiveData mutableLiveData10 = fVar.n;
                            mutableLiveData10.getClass();
                            z = false;
                            ref$ObjectRef.f87429a = new in.swiggy.android.composer.feature.manageAddress.state.f(i7, h1VarE0, h1VarE1, str, str2, function2, str3, (Function0) objU6, str4, coil3.network.g.O(mutableLiveData10, mutableLiveData10.getValue(), i0Var, 0));
                        } else {
                            ref$ObjectRef2 = ref$ObjectRef2;
                            z = false;
                            i0Var.j0(1728387010);
                        }
                        i0Var.s(z);
                    }
                    arrayList = arrayList;
                    ref$ObjectRef2 = ref$ObjectRef2;
                }
                z2 = z;
                ref$ObjectRef2 = ref$ObjectRef2;
                arrayList = arrayList;
            }
            i0Var.s(z2);
            ThemeType themeTypeU = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.u(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.mvvm.viewmodels.account.i) u1()).E).a());
            com.facebook.appevents.internal.e.e(in.swiggy.android.apputils.c.h(null, ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.mvvm.viewmodels.account.i) u1()).E).a(), themeTypeU, 16), androidx.compose.runtime.internal.g.d(1785485704, new com.swiggy.android.dw.renderer.compose.view.j(themeTypeU, arrayList, ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef3, ref$ObjectRef4, this, 5), i0Var), i0Var, 48);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.customisationsheets.sheets.viewmodels.h(this, list, i2, 21);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.perfkit.jankstats.f
    public final String j() {
        return "AddressFragment";
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        ComposeView composeView;
        layoutInflater.getClass();
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.mvvm.viewmodels.account.i) u1()).E).a();
        appTypeA.getClass();
        if (BusinessLine.Instamart == null || com.bumptech.glide.d.c0(appTypeA)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = com.bumptech.glide.d.h0(appTypeA) ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(getActivity(), i2));
        layoutInflaterCloneInContext.getClass();
        View viewOnCreateView = super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
        in.swiggy.android.dochatbot.databinding.b bVar = this.A0;
        if (bVar == null) {
            Intrinsics.l("titleBarFeatureFlagProvider");
            throw null;
        }
        if (!bVar.f()) {
            Toolbar toolbar = (Toolbar) viewOnCreateView.findViewById(in.swiggy.android.commonapp.h.address_controller_toolbar);
            new WeakHashMap();
            if (toolbar == null) {
                com.google.gson.internal.c.t("Toolbar is necessary to create UIComponentService");
                return null;
            }
            toolbar.setNavigationOnClickListener(new in.swiggy.android.dogallery.ui.a(this, 8));
            in.swiggy.android.mvvm.viewmodels.account.i iVar = (in.swiggy.android.mvvm.viewmodels.account.i) u1();
            iVar.getClass();
            toolbar.setTitle(iVar.f4().getString(in.swiggy.android.accounts.h.address_controller__manage_address_title));
        }
        if (((in.swiggy.android.mvvm.viewmodels.account.i) u1()).U && (composeView = (ComposeView) viewOnCreateView.findViewById(in.swiggy.android.commonapp.h.compose_address)) != null) {
            composeView.setViewCompositionStrategy(n2.f8101a);
            composeView.setContent(new androidx.compose.runtime.internal.f(new a(this, 0), true, -1768671426));
        }
        return viewOnCreateView;
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ValueAnimator valueAnimator = ((q1) t1()).x.f32934i;
        if (valueAnimator != null && valueAnimator.isStarted()) {
            ((q1) t1()).x.a();
        }
        super.onDestroyView();
    }

    @Override // in.swiggy.android.base.fragments.arch.ComponentBaseFragment, in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.dochatbot.databinding.b bVar = this.A0;
        if (bVar == null) {
            Intrinsics.l("titleBarFeatureFlagProvider");
            throw null;
        }
        boolean zF = bVar.f();
        ((q1) t1()).N(PayU3DS2ErrorConstants.HASH_ISSUE_ERROR_CODE, Boolean.valueOf(zF));
        if (zF) {
            DlsTitleBar dlsTitleBar = ((q1) t1()).y;
            String string = getResources().getString(in.swiggy.android.commonapp.m.address_screen_title);
            string.getClass();
            dlsTitleBar.setTitleBarState(in.swiggy.android.utils.m.a(string, new in.swiggy.android.feature.landing.service.a(this, 24)));
        }
        LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(lifecycleScope, kotlinx.coroutines.internal.m.f88127a, null, new AddressFragment$initSearchBarObserver$1(this, null), 2);
    }
}
