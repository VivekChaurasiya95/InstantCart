package in.swiggy.android.imshoppinglist.fragments;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.activity.i0;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import in.swiggy.android.commonsui.ui.arch.BaseFragment;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.imOverlay.multivariant.viewmodel.j;
import in.swiggy.android.imshoppinglist.ShoppingListActivity;
import in.swiggy.android.imshoppinglist.databinding.i;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mndutils.navigation.w4;
import in.swiggy.android.mndutils.navigation.x4;
import in.swiggy.android.mvvm.services.k;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/imshoppinglist/fragments/ShoppingListResultsFragment;", "Lin/swiggy/android/commonsui/ui/arch/BaseFragment;", "Lin/swiggy/android/imshoppinglist/viewmodels/i;", "Lin/swiggy/android/imshoppinglist/databinding/i;", "", "<init>", "()V", "im-shopping-list"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ShoppingListResultsFragment extends BaseFragment {
    public static final /* synthetic */ int y1 = 0;
    public in.swiggy.android.discovery.services.a A0;
    public p C0;
    public final /* synthetic */ com.google.android.gms.dynamic.d c0;
    public dagger.a c1;
    public dagger.a e1;
    public dagger.a g1;
    public x4 p0;
    public final androidx.activity.compose.internal.b p1;
    public final Lazy x1;

    /* JADX INFO: renamed from: in.swiggy.android.imshoppinglist.fragments.ShoppingListResultsFragment$onViewCreated$4, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.fragments.ShoppingListResultsFragment$onViewCreated$4", f = "ShoppingListResultsFragment.kt", l = {158}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass4 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f53059a;

        /* JADX INFO: renamed from: in.swiggy.android.imshoppinglist.fragments.ShoppingListResultsFragment$onViewCreated$4$1, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imshoppinglist.fragments.ShoppingListResultsFragment$onViewCreated$4$1", f = "ShoppingListResultsFragment.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "visible", ""}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f53060a;
            public final /* synthetic */ ShoppingListResultsFragment b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ShoppingListResultsFragment shoppingListResultsFragment, kotlin.coroutines.d dVar) {
                super(2, dVar);
                this.b = shoppingListResultsFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
                anonymousClass1.f53060a = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((AnonymousClass1) create(bool, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.f53060a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                l.b(obj);
                ShoppingListResultsFragment shoppingListResultsFragment = this.b;
                FrameLayout frameLayout = ((i) shoppingListResultsFragment.t1()).A;
                frameLayout.getClass();
                int i2 = 8;
                frameLayout.setVisibility(!z ? 0 : 8);
                ComposeView composeView = ((i) shoppingListResultsFragment.t1()).B;
                composeView.getClass();
                composeView.setVisibility(z ? 0 : 8);
                if (!z) {
                    Object obj2 = ((in.swiggy.android.imshoppinglist.viewmodels.i) shoppingListResultsFragment.u1()).f53388d.get();
                    obj2.getClass();
                    h1 h1Var = (h1) obj2;
                    ((i) shoppingListResultsFragment.t1()).y.o(new in.swiggy.android.clusterwidget.e(i2, shoppingListResultsFragment, h1Var));
                    ViewStub viewStub = (ViewStub) ((i) shoppingListResultsFragment.t1()).y.f6552a;
                    if (viewStub != null) {
                        viewStub.setVisibility(0);
                    }
                    h1Var.k(true);
                    LifecycleOwner viewLifecycleOwner = shoppingListResultsFragment.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new ShoppingListResultsFragment$listenCouponLessOffers$1(shoppingListResultsFragment, null), 3);
                }
                if (!z && ((in.swiggy.android.imshoppinglist.viewmodels.i) shoppingListResultsFragment.u1()).B.isEmpty()) {
                    FragmentActivity activity = shoppingListResultsFragment.getActivity();
                    ShoppingListActivity shoppingListActivity = activity instanceof ShoppingListActivity ? (ShoppingListActivity) activity : null;
                    if (shoppingListActivity != null) {
                        Drawable drawable = shoppingListActivity.getDrawable(in.swiggy.android.imshoppinglist.c.error_hexagon);
                        in.swiggy.dls.componentkit.snackbar.datamodels.b bVar = drawable != null ? new in.swiggy.dls.componentkit.snackbar.datamodels.b(drawable, new j(21)) : null;
                        dagger.a aVar = shoppingListResultsFragment.c1;
                        if (aVar == null) {
                            Intrinsics.l("resourcesService");
                            throw null;
                        }
                        shoppingListActivity.K0(new in.swiggy.dls.componentkit.snackbar.datamodels.g(((k) aVar.get()).getString(in.swiggy.android.imshoppinglist.f.shopping_list_api_error_msg), (in.swiggy.dls.componentkit.snackbar.datamodels.e) bVar, (in.swiggy.dls.componentkit.snackbar.datamodels.e) null, 1500L, false, (in.swiggy.android.dls.a) null, 84));
                    }
                    if (!shoppingListResultsFragment.getParentFragmentManager().isStateSaved()) {
                        shoppingListResultsFragment.getParentFragmentManager().popBackStack();
                    }
                }
                return Unit.f87273a;
            }
        }

        public AnonymousClass4(kotlin.coroutines.d dVar) {
            super(2, dVar);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return ShoppingListResultsFragment.this.new AnonymousClass4(dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f53059a;
            if (i2 == 0) {
                l.b(obj);
                ShoppingListResultsFragment shoppingListResultsFragment = ShoppingListResultsFragment.this;
                q0 q0Var = ((in.swiggy.android.imshoppinglist.viewmodels.i) shoppingListResultsFragment.u1()).F;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(shoppingListResultsFragment, null);
                this.f53059a = 1;
                if (kotlinx.coroutines.flow.i.h(q0Var, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    public ShoppingListResultsFragment() {
        super(in.swiggy.android.imshoppinglist.e.fragment_shopping_list_results, q.a(in.swiggy.android.imshoppinglist.viewmodels.i.class));
        this.c0 = new com.google.android.gms.dynamic.d((byte) 0, 26);
        this.p1 = new androidx.activity.compose.internal.b(this, 12);
        this.x1 = LazyKt.lazy(new f(this, 0));
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, in.swiggy.android.mvvm.aarch.MvvmFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null) {
            getParentFragmentManager().popBackStack();
            return;
        }
        in.swiggy.android.imshoppinglist.viewmodels.i iVar = (in.swiggy.android.imshoppinglist.viewmodels.i) u1();
        ArrayList arrayList = iVar.A;
        Serializable serializable = arguments.getSerializable("parentData");
        ArrayList arrayList2 = serializable instanceof ArrayList ? (ArrayList) serializable : null;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        iVar.y = arrayList2;
        arrayList.clear();
        ArrayList<String> stringArrayList = arguments.getStringArrayList("listItems");
        if (stringArrayList == null) {
            stringArrayList = new ArrayList<>();
        }
        arrayList.addAll(stringArrayList);
        ((in.swiggy.android.imshoppinglist.viewmodels.i) u1()).V3();
    }

    @Override // in.swiggy.android.commonsui.ui.arch.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        i0 onBackPressedDispatcher;
        view.getClass();
        super.onViewCreated(view, bundle);
        int i2 = 1;
        ((i) t1()).B.setContent(new androidx.compose.runtime.internal.f(new g(this, 0), true, -1368811542));
        ComposeView composeView = ((i) t1()).z;
        dagger.a aVar = this.c1;
        if (aVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        composeView.setOutlineProvider(new h(((k) aVar.get()).s(in.swiggy.android.commonsui.ui.g.dimen_24dp), this, composeView));
        composeView.setClipToOutline(true);
        ((i) t1()).z.setContent(new androidx.compose.runtime.internal.f(new g(this, i2), true, -42747551));
        FragmentActivity activity = getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            onBackPressedDispatcher.b(this.p1, viewLifecycleOwner);
        }
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner2), null, null, new AnonymousClass4(null), 3);
        x4 x4Var = this.p0;
        if (x4Var == null) {
            Intrinsics.l("discoveryNavigatorService");
            throw null;
        }
        in.swiggy.android.discovery.services.a aVar2 = this.A0;
        if (aVar2 == null) {
            Intrinsics.l("clickNavigatorService");
            throw null;
        }
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        w4 w4Var = new w4(x4Var, aVar2, viewLifecycleOwner3, null);
        w4Var.e(((in.swiggy.android.imshoppinglist.viewmodels.i) u1()).x);
        p pVar = this.C0;
        if (pVar == null) {
            Intrinsics.l("clickActionNavigationService");
            throw null;
        }
        w4Var.d(pVar.f());
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        viewLifecycleOwner4.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner4), null, null, new ShoppingListResultsFragment$listenInstarushItemLimitHalfCard$1(this, null), 3);
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        viewLifecycleOwner5.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner5), null, null, new ShoppingListResultsFragment$listenInstarushItemLimitHalfCard$2(this, null), 3);
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        viewLifecycleOwner6.getClass();
        n.w(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner6), null, null, new ShoppingListResultsFragment$listenInstarushItemLimitHalfCard$3(this, null), 3);
    }
}
