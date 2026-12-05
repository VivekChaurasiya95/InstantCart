package in.swiggy.android.menupage.viewmodel;

import android.util.DisplayMetrics;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.menucommons.datamodel.e1;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class x extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Restaurant f56943d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableArrayList f56944e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f56945f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableArrayList f56946g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f56947h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f56948i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f56949j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f56950k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f56951l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f56952m;
    public final ObservableInt n;
    public int o;
    public final ObservableInt p;
    public in.swiggy.android.menu.tabsection.a q;
    public final ObservableInt r;
    public in.swiggy.android.mvvm.services.k s;
    public in.swiggy.android.commons.utils.contextservice.c t;
    public io.reactivex.internal.disposables.a u;
    public in.swiggy.android.menu.impl.a v;
    public ICartServiceProvider w;
    public ICartService x;
    public LambdaSubscriber y;

    public x(Restaurant restaurant, ObservableArrayList observableArrayList, in.swiggy.android.analytics.interfaces.a aVar) {
        observableArrayList.getClass();
        aVar.getClass();
        this.f56943d = restaurant;
        this.f56944e = observableArrayList;
        this.f56945f = aVar;
        this.f56946g = new ObservableArrayList();
        this.f56947h = new ObservableInt(0);
        this.f56948i = new ObservableInt(0);
        this.f56949j = new ObservableBoolean(false);
        this.f56951l = new ObservableInt(0);
        this.n = new ObservableInt();
        this.p = new ObservableInt(0);
        this.r = new ObservableInt(0);
    }

    public final ICartService R3() {
        ICartService iCartService = this.x;
        if (iCartService != null) {
            return iCartService;
        }
        ICartServiceProvider iCartServiceProvider = this.w;
        if (iCartServiceProvider == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        Restaurant restaurant = this.f56943d;
        String str = restaurant != null ? restaurant.mId : null;
        if (str == null) {
            str = "";
        }
        return iCartServiceProvider.getCartService(new CartServiceProviderContext(str, null, 2, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String S3() {
        int i2 = this.f56948i.b;
        if (i2 < 0) {
            return null;
        }
        ObservableArrayList observableArrayList = this.f56946g;
        if (i2 >= observableArrayList.size()) {
            return null;
        }
        T t = observableArrayList.get(i2);
        t.getClass();
        return ((in.swiggy.android.menu.tabsection.a) t).f56026e;
    }

    public final void T3(int i2) {
        for (in.swiggy.android.mvvm.base.a aVar : this.f56946g) {
            aVar.getClass();
            in.swiggy.android.menu.tabsection.a aVar2 = (in.swiggy.android.menu.tabsection.a) aVar;
            int i3 = aVar2.f56028g;
            if (i3 == this.f56951l.b) {
                aVar2.R3(false, true, this.f56950k);
            } else if (i3 == i2) {
                this.f56948i.f(aVar2.f56032k - 1);
                in.swiggy.android.menu.impl.a aVar3 = this.v;
                if (aVar3 == null) {
                    Intrinsics.l("menuClickNavigationService");
                    throw null;
                }
                String str = aVar2.f56026e;
                str.getClass();
                aVar3.f56022a.setValue(new in.swiggy.android.commons.utils.l(new e1(str)));
                aVar2.R3(true, false, this.f56950k);
            } else {
                aVar2.R3(false, false, this.f56950k);
            }
        }
    }

    public final void U3(boolean z) {
        ObservableArrayList observableArrayList = this.f56946g;
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.d0(observableArrayList);
        if (aVar != null) {
            ObservableBoolean observableBoolean = ((in.swiggy.android.menu.tabsection.a) aVar).t;
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = R3().getCart();
            cart.getClass();
            observableBoolean.f(!cart.isEmpty() && z && observableArrayList.size() > 3);
        }
        this.f56948i.b();
    }

    public final void V3() {
        in.swiggy.android.mvvm.base.a aVar;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (Object obj : this.f56944e) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) obj;
            if (aVar2 instanceof in.swiggy.android.menu.category.h) {
                ArrayList<in.swiggy.android.mvvm.base.a> arrayList = ((in.swiggy.android.menu.category.h) aVar2).f55691f;
                int i6 = i2;
                for (in.swiggy.android.mvvm.base.a aVar3 : arrayList) {
                    if (aVar3 instanceof c0) {
                        ((c0) aVar3).r2 = i2;
                        i6 = 0;
                    }
                }
                if (arrayList != null && (aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(arrayList)) != null && (aVar instanceof c0)) {
                    ((c0) aVar).C = true;
                }
                in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) this.f56946g.get(i4);
                if (aVar4 != null) {
                    in.swiggy.android.menu.tabsection.a aVar5 = (in.swiggy.android.menu.tabsection.a) aVar4;
                    aVar5.f56028g = i2;
                    aVar5.f56032k = i4;
                }
                i4++;
                i3 = i6;
            } else if (aVar2 instanceof in.swiggy.android.menu.category.m) {
                if (i3 == 0) {
                    i3 = i2 - 1;
                }
                in.swiggy.android.menu.category.m mVar = (in.swiggy.android.menu.category.m) aVar2;
                mVar.o = i3;
                if (mVar.r.b) {
                    for (in.swiggy.android.mvvm.base.a aVar6 : mVar.f55714f) {
                        if (aVar6 instanceof c0) {
                            ((c0) aVar6).r2 = i3;
                        }
                    }
                }
            }
            i2 = i5;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void W3() {
        ObservableArrayList observableArrayList = new ObservableArrayList();
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList2 = this.f56946g;
        observableArrayList2.clear();
        ArrayList arrayList = new ArrayList();
        ObservableArrayList observableArrayList3 = this.f56944e;
        for (Object obj : observableArrayList3) {
            if (obj instanceof in.swiggy.android.menu.category.h) {
                arrayList.add(obj);
            }
        }
        in.swiggy.android.menu.category.h hVar = (in.swiggy.android.menu.category.h) CollectionsKt.d0(arrayList);
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        for (Object obj2 : observableArrayList3) {
            int i5 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) obj2;
            if (aVar instanceof in.swiggy.android.menu.category.h) {
                observableArrayList.add(aVar);
                int iIndexOf = observableArrayList.indexOf(aVar);
                if (iIndexOf == 0) {
                    ((in.swiggy.android.menu.category.h) aVar).f55693h = false;
                }
                in.swiggy.android.menu.category.h hVar2 = (in.swiggy.android.menu.category.h) aVar;
                ArrayList<in.swiggy.android.mvvm.base.a> arrayList2 = hVar2.f55691f;
                observableArrayList.addAll(iIndexOf + 1, arrayList2);
                int i6 = iIndexOf;
                for (in.swiggy.android.mvvm.base.a aVar2 : arrayList2) {
                    if (aVar2 instanceof c0) {
                        ((c0) aVar2).r2 = iIndexOf;
                        i6 = 0;
                    }
                }
                in.swiggy.android.mvvm.base.a aVar3 = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(arrayList2);
                if (aVar3 != null && (aVar3 instanceof c0)) {
                    ((c0) aVar3).C = true;
                }
                String str = hVar2.u;
                if (str != null) {
                    Restaurant restaurant = this.f56943d;
                    observableArrayList2.add(new in.swiggy.android.menu.tabsection.a(restaurant != null ? restaurant.mId : null, str, androidx.camera.camera2.internal.l.j(hVar2.S3(), "(", ")"), iIndexOf, this.f56947h, this.f56951l, this.f56945f, observableArrayList2.size() + 1, new w(this, i2), aVar == hVar));
                }
                i4 = i6;
            } else if (aVar instanceof in.swiggy.android.menu.category.m) {
                observableArrayList.add(aVar);
                int iIndexOf2 = observableArrayList.indexOf(aVar);
                if (i4 == 0) {
                    i4 = iIndexOf2 - 1;
                }
                in.swiggy.android.menu.category.m mVar = (in.swiggy.android.menu.category.m) aVar;
                ArrayList<in.swiggy.android.mvvm.base.a> arrayList3 = mVar.f55714f;
                mVar.o = i4;
                observableArrayList.addAll(iIndexOf2 + 1, arrayList3);
                for (in.swiggy.android.mvvm.base.a aVar4 : arrayList3) {
                    if (aVar4 instanceof c0) {
                        ((c0) aVar4).r2 = i4;
                    }
                }
            }
            i3 = i5;
        }
        observableArrayList3.clear();
        observableArrayList3.addAll(observableArrayList);
        U3(true);
        this.f56949j.f(false);
        this.f56948i.f(0);
        ObservableInt observableInt = this.f56947h;
        observableInt.f(0);
        this.f56951l.f(0);
        this.p.f(0);
        observableInt.b();
        for (in.swiggy.android.mvvm.base.a aVar5 : observableArrayList2) {
            aVar5.getClass();
            ((in.swiggy.android.menu.tabsection.a) aVar5).S3();
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.f56947h.f(0);
        this.f56948i.f(0);
        this.f56951l.f(0);
        in.swiggy.android.commons.utils.contextservice.c cVar = this.t;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        int iIntValue = ((in.swiggy.android.commons.utils.contextservice.b) cVar).u().z().intValue();
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.t;
        if (cVar2 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        int i2 = iIntValue + ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) cVar2).u().f12685c).heightPixels;
        in.swiggy.android.mvvm.services.k kVar = this.s;
        if (kVar == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) + i2;
        in.swiggy.android.mvvm.services.k kVar2 = this.s;
        if (kVar2 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        int iN2 = iN - kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_154dp);
        in.swiggy.android.mvvm.services.k kVar3 = this.s;
        if (kVar3 == null) {
            Intrinsics.l("resourcesService");
            throw null;
        }
        this.n.f(iN2 - kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_36dp));
        in.swiggy.android.commons.utils.contextservice.c cVar3 = this.t;
        if (cVar3 == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        this.r.f((int) (((double) ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) cVar3).u().f12685c).widthPixels) * 0.21d));
        LambdaSubscriber lambdaSubscriber = this.y;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        LambdaSubscriber lambdaSubscriber2 = (LambdaSubscriber) R3().subscribeToCartItemChanged().i(io.reactivex.android.schedulers.b.a()).l(new h(new w(this, 1), 6), new h(new q(2), 7));
        this.y = lambdaSubscriber2;
        io.reactivex.internal.disposables.a aVar = this.u;
        if (aVar != null) {
            aVar.b(lambdaSubscriber2);
        } else {
            Intrinsics.l("subscriptions");
            throw null;
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        Object obj;
        String strL = androidx.camera.core.impl.utils.executor.i.l(this.o, androidx.camera.core.impl.utils.executor.i.l(this.f56944e.size(), "{}", "total_scroll_length"), "user_scroll_length");
        Restaurant restaurant = this.f56943d;
        if (restaurant == null || (obj = restaurant.mId) == null) {
            obj = 0;
        }
        this.f56945f.a(this.f56945f.q("menu", "impression-scroll-depth", obj.toString(), "-", strL));
    }
}
