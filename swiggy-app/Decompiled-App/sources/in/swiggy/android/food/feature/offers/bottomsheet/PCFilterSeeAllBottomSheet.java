package in.swiggy.android.food.feature.offers.bottomsheet;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.z1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.material.f;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import defpackage.e;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment;
import in.swiggy.android.food.databinding.m;
import in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.c;
import in.swiggy.android.listingkit.interfaces.s;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/food/feature/offers/bottomsheet/PCFilterSeeAllBottomSheet;", "Lin/swiggy/android/commonsui/ui/arch/BaseBottomSheetDialogFragment;", "Lin/swiggy/android/food/feature/offers/bottomsheet/viewmodel/c;", "Lin/swiggy/android/food/databinding/m;", "Lin/swiggy/android/listingkit/interfaces/s;", "<init>", "()V", "food"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PCFilterSeeAllBottomSheet extends BaseBottomSheetDialogFragment<c, m> implements s {
    public static final /* synthetic */ int e2 = 0;
    public boolean Z1;
    public boolean a2;
    public in.swiggy.android.analytics.interfaces.a b2;
    public in.swiggy.android.commons.utils.a c2;
    public final ViewModelLazy d2;

    /* JADX INFO: renamed from: in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet$onViewCreated$3, reason: invalid class name */
    /* JADX INFO: loaded from: classes6.dex */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet$onViewCreated$3", f = "PCFilterSeeAllBottomSheet.kt", l = {109}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass3 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50793a;

        /* JADX INFO: renamed from: in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet$onViewCreated$3$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet$onViewCreated$3$1", f = "PCFilterSeeAllBottomSheet.kt", l = {110}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
        final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f50794a;
            public final /* synthetic */ PCFilterSeeAllBottomSheet b;

            /* JADX INFO: renamed from: in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet$onViewCreated$3$1$1, reason: invalid class name and collision with other inner class name */
            @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet$onViewCreated$3$1$1", f = "PCFilterSeeAllBottomSheet.kt", l = {}, m = "invokeSuspend", v = 1)
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
            final class C00731 extends SuspendLambda implements Function2<Boolean, d<? super Unit>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ PCFilterSeeAllBottomSheet f50795a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00731(PCFilterSeeAllBottomSheet pCFilterSeeAllBottomSheet, d dVar) {
                    super(2, dVar);
                    this.f50795a = pCFilterSeeAllBottomSheet;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object obj, d dVar) {
                    return new C00731(this.f50795a, dVar);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    return ((C00731) create(bool, (d) obj2)).invokeSuspend(Unit.f87273a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    l.b(obj);
                    PCFilterSeeAllBottomSheet pCFilterSeeAllBottomSheet = this.f50795a;
                    pCFilterSeeAllBottomSheet.a2 = true;
                    pCFilterSeeAllBottomSheet.dismiss();
                    return Unit.f87273a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PCFilterSeeAllBottomSheet pCFilterSeeAllBottomSheet, d dVar) {
                super(2, dVar);
                this.b = pCFilterSeeAllBottomSheet;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object obj, d dVar) {
                return new AnonymousClass1(this.b, dVar);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i2 = this.f50794a;
                if (i2 == 0) {
                    l.b(obj);
                    PCFilterSeeAllBottomSheet pCFilterSeeAllBottomSheet = this.b;
                    j0 j0Var = ((c) pCFilterSeeAllBottomSheet.E1()).A;
                    C00731 c00731 = new C00731(pCFilterSeeAllBottomSheet, null);
                    this.f50794a = 1;
                    if (i.h(j0Var, c00731, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i2 != 1) {
                        e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    l.b(obj);
                }
                return Unit.f87273a;
            }
        }

        public AnonymousClass3(d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return PCFilterSeeAllBottomSheet.this.new AnonymousClass3(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f50793a;
            if (i2 == 0) {
                l.b(obj);
                Lifecycle.State state = Lifecycle.State.RESUMED;
                PCFilterSeeAllBottomSheet pCFilterSeeAllBottomSheet = PCFilterSeeAllBottomSheet.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(pCFilterSeeAllBottomSheet, null);
                this.f50793a = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(pCFilterSeeAllBottomSheet, state, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    public PCFilterSeeAllBottomSheet() {
        super(in.swiggy.android.food.e.fragment_pc_filter_bottom_sheet, q.a(c.class));
        this.d2 = z1.a(this, q.a(in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.d.class), new Function0<ViewModelStore>() { // from class: in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().get$viewModelStore();
            }
        }, new Function0<CreationExtras>() { // from class: in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: in.swiggy.android.food.feature.offers.bottomsheet.PCFilterSeeAllBottomSheet$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.b.requireActivity().getDefaultViewModelProviderFactory();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.mvvm.aarch.MvvmBottomSheetDialogFragment
    public final void F1() {
        View viewFindViewById;
        super.F1();
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(f.design_bottom_sheet)) != null) {
            viewFindViewById.getLayoutParams().height = (int) (((double) getResources().getDisplayMetrics().heightPixels) * 0.68d);
            viewFindViewById.requestLayout();
        }
        in.swiggy.android.tejas.feature.home.model.primaryfilter.c cVarV3 = ((in.swiggy.android.food.feature.offers.bottomsheet.viewmodel.d) this.d2.getF87262a()).V3();
        if (cVarV3 != null) {
            ((c) E1()).W3(cVarV3);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        in.swiggy.android.analytics.interfaces.a aVar = this.b2;
        if (aVar != null) {
            new b(aVar).m(null);
        } else {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i2;
        layoutInflater.getClass();
        Context contextRequireContext = requireContext();
        in.swiggy.android.commons.utils.a aVar = this.c2;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a();
        appTypeA.getClass();
        if (com.bumptech.glide.d.c0(appTypeA)) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
        } else {
            i2 = appTypeA == AppType.Toing ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing : in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
        }
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(new ContextThemeWrapper(contextRequireContext, i2));
        layoutInflaterCloneInContext.getClass();
        return super.onCreateView(layoutInflaterCloneInContext, viewGroup, bundle);
    }

    @Override // in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        if (this.a2) {
            return;
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.b2;
        if (aVar != null) {
            new in.swiggy.android.listingkit.analytics.c(aVar, "food-page", null, "click-pc-halfcard-close", "pc-filter-halfcard", this.Z1 ? "cross" : AnalyticsAttribute.BACKGROUND_ATTRIBUTE_NAME, null, null, null, null, null, null).Z0(null);
        } else {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseBottomSheetDialogFragment, in.swiggy.android.dls.bottomhalfcards.DlsBottomHalfCard, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        n();
        ((m) D1()).f10142e.setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(getResources().getDimension(in.swiggy.dls.componentkit.e.dls_ck_dimen_24dp), 3));
        ((m) D1()).f10142e.setClipToOutline(true);
        ((m) D1()).x.setOnClickListener(new in.swiggy.android.dogallery.ui.a(this, 5));
        n.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new AnonymousClass3(null), 3);
        ((c) E1()).U3().observe(getViewLifecycleOwner(), new in.swiggy.android.commons.utils.m(new a(this, 0)));
    }
}
