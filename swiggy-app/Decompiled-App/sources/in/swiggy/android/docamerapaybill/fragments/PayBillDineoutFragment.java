package in.swiggy.android.docamerapaybill.fragments;

import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.IBinder;
import android.text.SpannableString;
import android.text.style.AbsoluteSizeSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.i0;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.platform.n2;
import androidx.core.view.o0;
import androidx.core.view.x0;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.appsflyer.internal.k;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.view.SwiggyEditText;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.x;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t²\u0006\u000e\u0010\b\u001a\u0004\u0018\u00010\u00078\nX\u008a\u0084\u0002"}, d2 = {"Lin/swiggy/android/docamerapaybill/fragments/PayBillDineoutFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/docamerapaybill/viewmodels/e;", "Lin/swiggy/android/docamerapaybill/databinding/e;", "<init>", "()V", "_COROUTINE/a", "Lin/swiggy/android/widget/paybill/generation/compose/p;", "item", "do-camera-paybill"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PayBillDineoutFragment extends BaseFragment {
    public static final /* synthetic */ int C0 = 0;
    public in.swiggy.android.navigation.a A0;
    public h c0;
    public in.swiggy.android.dinersone.navigation.d p0;

    /* JADX INFO: renamed from: in.swiggy.android.docamerapaybill.fragments.PayBillDineoutFragment$onViewCreated$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docamerapaybill.fragments.PayBillDineoutFragment$onViewCreated$2", f = "PayBillDineoutFragment.kt", l = {110}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f45382a;

        public AnonymousClass2(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return PayBillDineoutFragment.this.new AnonymousClass2(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ArrayList arrayList;
            String string;
            Context context;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f45382a;
            String string2 = null;
            if (i2 == 0) {
                l.b(obj);
                this.f45382a = 1;
                if (n.l(500L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            PayBillDineoutFragment payBillDineoutFragment = PayBillDineoutFragment.this;
            in.swiggy.android.docamerapaybill.viewmodels.h hVar = (in.swiggy.android.docamerapaybill.viewmodels.h) ((in.swiggy.android.docamerapaybill.viewmodels.e) payBillDineoutFragment.u1()).e4().f45463k.b;
            if (hVar != null) {
                ArrayList<in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.c> arrayList2 = hVar.a().f80266a;
                arrayList = new ArrayList(b0.q(arrayList2, 10));
                for (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.c cVar : arrayList2) {
                    in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d) CollectionsKt.firstOrNull(cVar.b);
                    String str = dVar != null ? dVar.b.f79601a : null;
                    in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d dVar2 = (in.swiggy.dls.componentkit.combinedinventory.paymodal.datamodels.d) CollectionsKt.firstOrNull(cVar.b);
                    k.x(str, " ", dVar2 != null ? dVar2.f80272c.f79601a : null, arrayList);
                }
            } else {
                arrayList = null;
            }
            String str2 = arrayList != null ? (String) CollectionsKt.firstOrNull(arrayList) : null;
            String str3 = arrayList != null ? (String) CollectionsKt.d0(arrayList) : null;
            DoTextInfoV2 doTextInfoV2 = (DoTextInfoV2) ((in.swiggy.android.docamerapaybill.viewmodels.e) payBillDineoutFragment.u1()).e4().A.b;
            String str4 = doTextInfoV2 != null ? doTextInfoV2.f79601a : null;
            Context context2 = payBillDineoutFragment.getF30397e();
            if (context2 != null) {
                int i3 = in.swiggy.android.docamerapaybill.e.announce_dineout_pay_bill_page_content_description;
                DoTextInfoV2 doTextInfoV3 = (DoTextInfoV2) ((in.swiggy.android.docamerapaybill.viewmodels.e) payBillDineoutFragment.u1()).e4().y.b;
                String str5 = doTextInfoV3 != null ? doTextInfoV3.f79601a : null;
                DoTextInfoV2 doTextInfoV4 = (DoTextInfoV2) ((in.swiggy.android.docamerapaybill.viewmodels.e) payBillDineoutFragment.u1()).e4().z.b;
                string = context2.getString(i3, str5, doTextInfoV4 != null ? doTextInfoV4.f79601a : null, str2, str3);
            } else {
                string = null;
            }
            if (str4 != null && str4.length() != 0 && (context = payBillDineoutFragment.getF30397e()) != null) {
                string2 = context.getString(in.swiggy.android.docamerapaybill.e.announce_dineout_pay_bill_page_away_location, str4);
            }
            String strB0 = CollectionsKt.b0(x.v(new String[]{string, string2}), ". ", null, null, null, 62);
            ((in.swiggy.android.docamerapaybill.databinding.e) payBillDineoutFragment.t1()).I.sendAccessibilityEvent(16384);
            ((in.swiggy.android.docamerapaybill.databinding.e) payBillDineoutFragment.t1()).I.announceForAccessibility(strB0);
            payBillDineoutFragment.A1().setImportantForAccessibility(1);
            return Unit.f87273a;
        }
    }

    public PayBillDineoutFragment() {
        super(in.swiggy.android.docamerapaybill.d.fragment_pay_bill_dineout, q.a(in.swiggy.android.docamerapaybill.viewmodels.e.class));
    }

    public final SwiggyEditText A1() {
        SwiggyEditText swiggyEditText = ((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).e4().J.b ? ((in.swiggy.android.docamerapaybill.databinding.e) t1()).z.z : ((in.swiggy.android.docamerapaybill.databinding.e) t1()).T;
        swiggyEditText.getClass();
        return swiggyEditText;
    }

    public final void B1(boolean z) {
        SwiggyEditText swiggyEditTextA1 = A1();
        Context context = swiggyEditTextA1.getContext();
        IBinder windowToken = swiggyEditTextA1.getWindowToken();
        if (z) {
            swiggyEditTextA1.post(new com.moengage.pushbase.activities.d(16, swiggyEditTextA1, context, windowToken));
        } else {
            if (context == null || windowToken == null) {
                return;
            }
            Object systemService = context.getSystemService("input_method");
            systemService.getClass();
            ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 0);
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intent intent;
        layoutInflater.getClass();
        in.swiggy.android.docamerapaybill.viewmodels.e eVar = (in.swiggy.android.docamerapaybill.viewmodels.e) u1();
        Bundle arguments = getArguments();
        FragmentActivity activity = getActivity();
        eVar.X3(arguments, (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getDataString());
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.f82585a;
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager.a.c();
        ((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).onDestroy();
    }

    @Override // in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        h hVar = this.c0;
        if (hVar != null) {
            ((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).T1.y3(hVar);
        }
        this.c0 = null;
        super.onDestroyView();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        B1(false);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        B1(!((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).e4().E.b);
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        in.swiggy.android.dinersone.navigation.d dVar = this.p0;
        if (dVar == null) {
            Intrinsics.l("dineoutNavigator");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        FragmentActivity activity = getActivity();
        in.swiggy.android.discovery.services.d dVar2 = ((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).f45454l;
        if (dVar2 == null) {
            Intrinsics.l("dineoutRestaurantNavigationService");
            throw null;
        }
        dVar.f41567c = viewLifecycleOwner;
        dVar.f41568d = activity;
        dVar.f41569e = dVar2;
        dVar.f41570f = null;
        in.swiggy.android.dinersone.navigation.d dVar3 = this.p0;
        if (dVar3 == null) {
            Intrinsics.l("dineoutNavigator");
            throw null;
        }
        dVar3.b();
        in.swiggy.android.dinersone.navigation.d dVar4 = this.p0;
        if (dVar4 == null) {
            Intrinsics.l("dineoutNavigator");
            throw null;
        }
        p pVar = ((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).t;
        if (pVar == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        dVar4.a(pVar.f());
        ((in.swiggy.android.docamerapaybill.databinding.e) t1()).Z(((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).Z3());
        int i2 = 1;
        ((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).U.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(11, new f(this, i2)));
        ((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).Z3().f47370e.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(10, new f(this, 2)));
        ((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).X.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(10, new f(this, 3)));
        ((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).Y.observe(getViewLifecycleOwner(), new com.moengage.sdk.debugger.e(11, new f(this, 4)));
        ((in.swiggy.android.docamerapaybill.databinding.e) t1()).x.setOnClickListener(new com.google.android.exoplayer2.ui.b0(this, 23));
        FragmentActivity activity2 = getActivity();
        if (activity2 != null) {
            i0 onBackPressedDispatcher = activity2.getOnBackPressedDispatcher();
            LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
            viewLifecycleOwner2.getClass();
            onBackPressedDispatcher.b(new androidx.activity.compose.internal.b(this, 7), viewLifecycleOwner2);
        }
        View view2 = ((in.swiggy.android.docamerapaybill.databinding.e) t1()).f10142e;
        in.swiggy.android.dash.timeline.list.viewModel.component.n nVar = new in.swiggy.android.dash.timeline.list.viewModel.component.n(this, 19);
        WeakHashMap weakHashMap = x0.f10008a;
        o0.m(view2, nVar);
        ComposeView composeView = ((in.swiggy.android.docamerapaybill.databinding.e) t1()).y;
        composeView.setViewCompositionStrategy(n2.f8101a);
        composeView.setContent(new androidx.compose.runtime.internal.f(new in.swiggy.android.dls.compose.filterchip.c(this, i2), true, -448607225));
        SwiggyEditText swiggyEditText = ((in.swiggy.android.docamerapaybill.databinding.e) t1()).z.z;
        swiggyEditText.getClass();
        CharSequence hint = swiggyEditText.getHint();
        String string = hint != null ? hint.toString() : null;
        if (string == null) {
            string = "";
        }
        int i3 = 0;
        if (string.length() != 0) {
            Context context = swiggyEditText.getContext();
            context.getClass();
            Typeface typefaceE = in.swiggy.android.commonsui.view.fonts.d.b.e(context, Font.DLSGilroyRegular);
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new androidx.compose.ui.text.android.style.l(typefaceE), 0, spannableString.length(), 33);
            spannableString.setSpan(new AbsoluteSizeSpan(16, true), 0, spannableString.length(), 33);
            swiggyEditText.setHint(spannableString);
        }
        SwiggyEditText swiggyEditText2 = ((in.swiggy.android.docamerapaybill.databinding.e) t1()).z.z;
        swiggyEditText2.getClass();
        LinearLayout linearLayout = ((in.swiggy.android.docamerapaybill.databinding.e) t1()).z.w;
        linearLayout.getClass();
        swiggyEditText2.setOnFocusChangeListener(new g(linearLayout, i3));
        for (SwiggyEditText swiggyEditText3 : a0.j(((in.swiggy.android.docamerapaybill.databinding.e) t1()).T, ((in.swiggy.android.docamerapaybill.databinding.e) t1()).z.z)) {
            swiggyEditText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: in.swiggy.android.docamerapaybill.fragments.e
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i4, KeyEvent keyEvent) {
                    int i5 = PayBillDineoutFragment.C0;
                    if (i4 != 6) {
                        return false;
                    }
                    PayBillDineoutFragment payBillDineoutFragment = this.f45387a;
                    String str = ((in.swiggy.android.docamerapaybill.viewmodels.e) payBillDineoutFragment.u1()).e4().U;
                    if (str == null) {
                        return true;
                    }
                    ((in.swiggy.android.docamerapaybill.viewmodels.e) payBillDineoutFragment.u1()).j4(str, false);
                    return true;
                }
            });
            swiggyEditText3.setImportantForAccessibility(2);
        }
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner3), null, null, new AnonymousClass2(null), 3);
        h hVar = new h(this);
        ((in.swiggy.android.docamerapaybill.viewmodels.e) u1()).T1.z(hVar);
        this.c0 = hVar;
    }
}
