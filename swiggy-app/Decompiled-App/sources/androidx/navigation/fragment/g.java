package androidx.navigation.fragment;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.compose.foundation.text.e0;
import androidx.compose.foundation.text.v0;
import androidx.compose.foundation.w;
import androidx.compose.material.i1;
import androidx.compose.ui.platform.p2;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.i0;
import androidx.fragment.app.k1;
import androidx.fragment.app.q1;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.navigation.a0;
import androidx.navigation.h0;
import androidx.navigation.o;
import androidx.navigation.r0;
import androidx.navigation.s0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.f0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.sequences.s;
import kotlin.sequences.u;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@r0("fragment")
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/navigation/fragment/g;", "Landroidx/navigation/s0;", "Landroidx/navigation/fragment/h;", "a", "navigation-fragment_release"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public class g extends s0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f10966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FragmentManager f10967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f10968e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final LinkedHashSet f10969f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f10970g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p2 f10971h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f10972i;

    public static final class a extends ViewModel {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference f10973a;

        @Override // androidx.lifecycle.ViewModel
        public final void onCleared() {
            super.onCleared();
            WeakReference weakReference = this.f10973a;
            if (weakReference == null) {
                Intrinsics.l("completeTransition");
                throw null;
            }
            Function0 function0 = (Function0) weakReference.get();
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public g(Context context, FragmentManager fragmentManager, int i2) {
        context.getClass();
        fragmentManager.getClass();
        this.f10966c = context;
        this.f10967d = fragmentManager;
        this.f10968e = i2;
        this.f10969f = new LinkedHashSet();
        this.f10970g = new ArrayList();
        this.f10971h = new p2(this, 1);
        this.f10972i = new w(this, 11);
    }

    public static void k(g gVar, String str, int i2) {
        boolean z = (i2 & 2) == 0;
        boolean z2 = (i2 & 4) != 0;
        ArrayList arrayList = gVar.f10970g;
        if (z2) {
            f0.A(arrayList, new i1(str, 2));
        }
        arrayList.add(new Pair(str, Boolean.valueOf(z)));
    }

    public static boolean n() {
        return Log.isLoggable(FragmentManager.TAG, 2) || Log.isLoggable("FragmentNavigator", 2);
    }

    @Override // androidx.navigation.s0
    public final a0 a() {
        return new h(this);
    }

    @Override // androidx.navigation.s0
    public final void d(List list, h0 h0Var) {
        list.getClass();
        FragmentManager fragmentManager = this.f10967d;
        if (fragmentManager.isStateSaved()) {
            Log.i("FragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            androidx.navigation.l lVar = (androidx.navigation.l) it.next();
            boolean zIsEmpty = ((List) b().f11062e.f87960a.getValue()).isEmpty();
            if (h0Var == null || zIsEmpty || !h0Var.b || !this.f10969f.remove(lVar.f11053f)) {
                q1 q1VarM = m(lVar, h0Var);
                String str = lVar.f11053f;
                if (!zIsEmpty) {
                    androidx.navigation.l lVar2 = (androidx.navigation.l) CollectionsKt.d0((List) b().f11062e.f87960a.getValue());
                    if (lVar2 != null) {
                        k(this, lVar2.f11053f, 6);
                    }
                    k(this, str, 6);
                    q1VarM.d(str);
                }
                ((androidx.fragment.app.a) q1VarM).p(false);
                if (n()) {
                    Log.v("FragmentNavigator", "Calling pushWithTransition via navigate() on entry " + lVar);
                }
                b().h(lVar);
            } else {
                fragmentManager.restoreBackStack(lVar.f11053f);
                b().h(lVar);
            }
        }
    }

    @Override // androidx.navigation.s0
    public final void e(final o oVar) {
        super.e(oVar);
        if (n()) {
            Log.v("FragmentNavigator", "onAttach");
        }
        k1 k1Var = new k1() { // from class: androidx.navigation.fragment.f
            @Override // androidx.fragment.app.k1
            public final void a(FragmentManager fragmentManager, Fragment fragment) {
                Object objPrevious;
                fragment.getClass();
                o oVar2 = oVar;
                List list = (List) oVar2.f11062e.f87960a.getValue();
                ListIterator listIterator = list.listIterator(list.size());
                do {
                    if (!listIterator.hasPrevious()) {
                        objPrevious = null;
                        break;
                    }
                    objPrevious = listIterator.previous();
                } while (!Intrinsics.e(((androidx.navigation.l) objPrevious).f11053f, fragment.getTag()));
                androidx.navigation.l lVar = (androidx.navigation.l) objPrevious;
                boolean zN = g.n();
                g gVar = this;
                if (zN) {
                    Log.v("FragmentNavigator", "Attaching fragment " + fragment + " associated with entry " + lVar + " to FragmentManager " + gVar.f10967d);
                }
                if (lVar != null) {
                    fragment.getViewLifecycleOwnerLiveData().observe(fragment, new j(0, new e0(2, gVar, fragment, lVar)));
                    fragment.getLifecycle().addObserver(gVar.f10971h);
                    gVar.l(fragment, lVar, oVar2);
                }
            }
        };
        FragmentManager fragmentManager = this.f10967d;
        fragmentManager.addFragmentOnAttachListener(k1Var);
        fragmentManager.addOnBackStackChangedListener(new i(oVar, this));
    }

    @Override // androidx.navigation.s0
    public final void f(androidx.navigation.l lVar) {
        String str = lVar.f11053f;
        FragmentManager fragmentManager = this.f10967d;
        if (fragmentManager.isStateSaved()) {
            Log.i("FragmentNavigator", "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        q1 q1VarM = m(lVar, null);
        List list = (List) b().f11062e.f87960a.getValue();
        if (list.size() > 1) {
            androidx.navigation.l lVar2 = (androidx.navigation.l) CollectionsKt.W(list.size() - 2, list);
            if (lVar2 != null) {
                k(this, lVar2.f11053f, 6);
            }
            k(this, str, 4);
            fragmentManager.popBackStack(str, 1);
            k(this, str, 2);
            q1VarM.d(str);
        }
        ((androidx.fragment.app.a) q1VarM).p(false);
        b().d(lVar);
    }

    @Override // androidx.navigation.s0
    public final void g(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("androidx-nav-fragment:navigator:savedIds");
        if (stringArrayList != null) {
            LinkedHashSet linkedHashSet = this.f10969f;
            linkedHashSet.clear();
            f0.u(stringArrayList, linkedHashSet);
        }
    }

    @Override // androidx.navigation.s0
    public final Bundle h() {
        LinkedHashSet linkedHashSet = this.f10969f;
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        return com.facebook.appevents.cloudbridge.c.g(new Pair("androidx-nav-fragment:navigator:savedIds", new ArrayList(linkedHashSet)));
    }

    @Override // androidx.navigation.s0
    public final void i(androidx.navigation.l lVar, boolean z) throws Throwable {
        FragmentManager fragmentManager = this.f10967d;
        if (fragmentManager.isStateSaved()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) b().f11062e.f87960a.getValue();
        int iIndexOf = list.indexOf(lVar);
        List listSubList = list.subList(iIndexOf, list.size());
        androidx.navigation.l lVar2 = (androidx.navigation.l) CollectionsKt.U(list);
        androidx.navigation.l lVar3 = (androidx.navigation.l) CollectionsKt.W(iIndexOf - 1, list);
        if (lVar3 != null) {
            k(this, lVar3.f11053f, 6);
        }
        List list2 = listSubList;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            androidx.navigation.l lVar4 = (androidx.navigation.l) obj;
            u uVarL = s.l(CollectionsKt.L(this.f10970g), new androidx.compose.ui.text.r0(13));
            String str = lVar4.f11053f;
            Iterator it = uVarL.iterator();
            int i2 = 0;
            while (true) {
                androidx.core.view.f0 f0Var = (androidx.core.view.f0) it;
                if (!f0Var.hasNext()) {
                    i2 = -1;
                    break;
                }
                Object next = f0Var.next();
                if (i2 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                if (Intrinsics.e(str, next)) {
                    break;
                } else {
                    i2++;
                }
            }
            if ((i2 >= 0) || !Intrinsics.e(lVar4.f11053f, lVar2.f11053f)) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            k(this, ((androidx.navigation.l) it2.next()).f11053f, 4);
        }
        if (z) {
            for (androidx.navigation.l lVar5 : CollectionsKt.n0(list2)) {
                if (Intrinsics.e(lVar5, lVar2)) {
                    Log.i("FragmentNavigator", "FragmentManager cannot save the state of the initial destination " + lVar5);
                } else {
                    fragmentManager.saveBackStack(lVar5.f11053f);
                    this.f10969f.add(lVar5.f11053f);
                }
            }
        } else {
            fragmentManager.popBackStack(lVar.f11053f, 1);
        }
        if (n()) {
            Log.v("FragmentNavigator", "Calling popWithTransition via popBackStack() on entry " + lVar + " with savedState " + z);
        }
        b().f(lVar, z);
    }

    public final void l(Fragment fragment, androidx.navigation.l lVar, o oVar) {
        fragment.getClass();
        ViewModelStore viewModelStore = fragment.get$viewModelStore();
        viewModelStore.getClass();
        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
        initializerViewModelFactoryBuilder.addInitializer(q.a(a.class), new v0(18));
        a aVar = (a) new ViewModelProvider(viewModelStore, initializerViewModelFactoryBuilder.build(), CreationExtras.Empty.INSTANCE).get(a.class);
        WeakReference weakReference = new WeakReference(new androidx.compose.animation.core.d(lVar, oVar, this, fragment));
        aVar.getClass();
        aVar.f10973a = weakReference;
    }

    public final q1 m(androidx.navigation.l lVar, h0 h0Var) {
        a0 a0Var = lVar.b;
        a0Var.getClass();
        Bundle bundleA = lVar.f11055h.a();
        String str = ((h) a0Var).f10974g;
        if (str == null) {
            defpackage.e.f("Fragment class was not set");
            return null;
        }
        char cCharAt = str.charAt(0);
        Context context = this.f10966c;
        if (cCharAt == '.') {
            str = context.getPackageName() + str;
        }
        FragmentManager fragmentManager = this.f10967d;
        i0 fragmentFactory = fragmentManager.getFragmentFactory();
        context.getClassLoader();
        Fragment fragmentA = fragmentFactory.a(str);
        fragmentA.getClass();
        fragmentA.setArguments(bundleA);
        q1 q1VarBeginTransaction = fragmentManager.beginTransaction();
        q1VarBeginTransaction.getClass();
        int i2 = h0Var != null ? h0Var.f10988f : -1;
        int i3 = h0Var != null ? h0Var.f10989g : -1;
        int i4 = h0Var != null ? h0Var.f10990h : -1;
        int i5 = h0Var != null ? h0Var.f10991i : -1;
        if (i2 != -1 || i3 != -1 || i4 != -1 || i5 != -1) {
            if (i2 == -1) {
                i2 = 0;
            }
            if (i3 == -1) {
                i3 = 0;
            }
            if (i4 == -1) {
                i4 = 0;
            }
            q1VarBeginTransaction.k(i2, i3, i4, i5 != -1 ? i5 : 0);
        }
        q1VarBeginTransaction.j(this.f10968e, fragmentA, lVar.f11053f);
        q1VarBeginTransaction.m(fragmentA);
        q1VarBeginTransaction.p = true;
        return q1VarBeginTransaction;
    }
}
