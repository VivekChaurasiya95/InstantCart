package in.swiggy.android.compose.screen.host;

import android.view.View;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuSearchUiKt$MenuSearchResultList$1$1", f = "MenuSearchUi.kt", l = {439, 451, 470, 482}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
@Instrumented
final class MenuSearchUiKt$MenuSearchResultList$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.widget.menu.cross.sell.compose.factory.f f34513a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f34516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.menu.cross.sell.compose.factory.f f34517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.h0 f34518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.grid.y f34520i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ View f34521j;

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuSearchUiKt$MenuSearchResultList$1$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuSearchUiKt$MenuSearchResultList$1$1$1", f = "MenuSearchUi.kt", l = {440}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34522a;
        public final /* synthetic */ View b;

        /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuSearchUiKt$MenuSearchResultList$1$1$1$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuSearchUiKt$MenuSearchResultList$1$1$1$2", f = "MenuSearchUi.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f34523a;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, dVar);
                anonymousClass2.f34523a = ((Boolean) obj).booleanValue();
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((AnonymousClass2) create(bool, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.f34523a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                kotlin.l.b(obj);
                return Boolean.valueOf(z);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = view;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f34522a;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.l.b(obj);
                    return obj;
                }
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.f0 f0VarY = androidx.compose.runtime.t.y(new hb(this.b, 1));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
            this.f34522a = 1;
            Object objL = kotlinx.coroutines.flow.i.l(f0VarY, anonymousClass2, this);
            return objL == coroutineSingletons ? coroutineSingletons : objL;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuSearchUiKt$MenuSearchResultList$1$1(in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar, in.swiggy.android.widget.compose.kit.h0 h0Var, androidx.compose.runtime.h1 h1Var, androidx.compose.foundation.lazy.grid.y yVar, View view, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34517f = fVar;
        this.f34518g = h0Var;
        this.f34519h = h1Var;
        this.f34520i = yVar;
        this.f34521j = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuSearchUiKt$MenuSearchResultList$1$1 menuSearchUiKt$MenuSearchResultList$1$1 = new MenuSearchUiKt$MenuSearchResultList$1$1(this.f34517f, this.f34518g, this.f34519h, this.f34520i, this.f34521j, dVar);
        menuSearchUiKt$MenuSearchResultList$1$1.f34516e = obj;
        return menuSearchUiKt$MenuSearchResultList$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuSearchUiKt$MenuSearchResultList$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    /* JADX WARN: Code duplicated, block: B:47:0x0112  */
    /* JADX WARN: Code duplicated, block: B:50:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0127  */
    /* JADX WARN: Code duplicated, block: B:58:0x014e A[LOOP:0: B:56:0x0148->B:58:0x014e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0188  */
    /* JADX WARN: Code duplicated, block: B:63:0x018b  */
    /* JADX WARN: Code duplicated, block: B:73:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:? A[LOOP:2: B:35:0x00bf->B:78:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01af, code lost:
    
        if (r10.j(r1, 0, r17) == r2) goto L65;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x0093, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x018b, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar;
        Object objH;
        String str;
        Object objH2;
        kotlinx.collections.immutable.b bVar;
        ListIterator listIterator;
        int iNextIndex;
        a8 a8Var;
        String str2;
        int i2;
        List list;
        Iterator it;
        ArrayList arrayList;
        Iterator it2;
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f34516e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f34515d;
        androidx.compose.runtime.h1 h1Var = this.f34519h;
        boolean z = true;
        androidx.compose.foundation.lazy.grid.y yVar = this.f34520i;
        if (i3 == 0) {
            kotlin.l.b(obj);
            fVar = this.f34517f;
            if (fVar != null) {
                if (!fVar.f75083d) {
                    fVar = null;
                }
                if (fVar != null) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f34521j, null);
                    this.f34516e = d0Var;
                    this.f34513a = fVar;
                    this.f34515d = 1;
                    objH = kotlinx.coroutines.f0.h(1500L, anonymousClass1, this);
                    if (objH != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i3 == 1) {
            in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar2 = this.f34513a;
            kotlin.l.b(obj);
            fVar = fVar2;
            objH = obj;
        } else {
            if (i3 == 2) {
                str = this.b;
                kotlin.l.b(obj);
                objH2 = obj;
                bVar = (kotlinx.collections.immutable.b) objH2;
                if (bVar == null) {
                    LogInstrumentation.d("MenuXsellScroll", "search anchor unresolvable within timeout: placementKey=" + str + " slots=" + ((kotlinx.collections.immutable.b) h1Var.getValue()).size());
                    return Unit.f87273a;
                }
                listIterator = bVar.listIterator(bVar.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        iNextIndex = -1;
                        break;
                    }
                    if (kc.p((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) listIterator.previous()).f69889a.getValue(), str)) {
                        iNextIndex = listIterator.nextIndex();
                        break;
                    }
                }
                a8Var = new a8(21);
                this.f34516e = null;
                this.f34513a = null;
                this.b = str;
                this.f34514c = iNextIndex;
                this.f34515d = 3;
                if (androidx.compose.runtime.j.m(getContext()).v(a8Var, this) != coroutineSingletons) {
                    int i4 = iNextIndex;
                    str2 = str;
                    i2 = i4;
                    list = yVar.h().f3849m;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                        } while (((androidx.compose.foundation.lazy.grid.q) it.next()).f3850a != i2);
                    } else {
                        it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                        } while (((androidx.compose.foundation.lazy.grid.q) it.next()).f3850a != i2);
                    }
                    List list2 = yVar.h().f3849m;
                    arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                    it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(new Integer(((androidx.compose.foundation.lazy.grid.q) it2.next()).f3850a));
                    }
                    List listR0 = CollectionsKt.r0(arrayList);
                    int size = ((kotlinx.collections.immutable.b) h1Var.getValue()).size();
                    StringBuilder sbR = androidx.activity.a.r(i2, "search placementKey=", str2, " anchorIndex=", " isAnchorVisible=");
                    com.airbnb.lottie.compose.a.z(sbR, z, " visibleItems=", listR0, " slots=");
                    sbR.append(size);
                    LogInstrumentation.d("MenuXsellScroll", sbR.toString());
                    if (z) {
                        return Unit.f87273a;
                    }
                    LogInstrumentation.d("MenuXsellScroll", "search scrolling to index=" + i2 + " offset=0");
                    this.f34516e = null;
                    this.f34513a = null;
                    this.b = null;
                    this.f34514c = i2;
                    this.f34515d = 4;
                }
                return coroutineSingletons;
            }
            if (i3 == 3) {
                i2 = this.f34514c;
                str2 = this.b;
                kotlin.l.b(obj);
                list = yVar.h().f3849m;
                if ((list instanceof Collection) || !list.isEmpty()) {
                    it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                    } while (((androidx.compose.foundation.lazy.grid.q) it.next()).f3850a != i2);
                } else {
                    z = false;
                    break;
                }
                List list3 = yVar.h().f3849m;
                arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
                it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new Integer(((androidx.compose.foundation.lazy.grid.q) it2.next()).f3850a));
                }
                List listR1 = CollectionsKt.r0(arrayList);
                int size2 = ((kotlinx.collections.immutable.b) h1Var.getValue()).size();
                StringBuilder sbR2 = androidx.activity.a.r(i2, "search placementKey=", str2, " anchorIndex=", " isAnchorVisible=");
                com.airbnb.lottie.compose.a.z(sbR2, z, " visibleItems=", listR1, " slots=");
                sbR2.append(size2);
                LogInstrumentation.d("MenuXsellScroll", sbR2.toString());
                if (z) {
                    return Unit.f87273a;
                }
                LogInstrumentation.d("MenuXsellScroll", "search scrolling to index=" + i2 + " offset=0");
                this.f34516e = null;
                this.f34513a = null;
                this.b = null;
                this.f34514c = i2;
                this.f34515d = 4;
            } else {
                if (i3 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
        }
        LogInstrumentation.d("MenuXsellScroll", "search scroll completed firstVisible=" + yVar.f3882d.a() + " firstOffset=" + yVar.f3882d.b());
        return Unit.f87273a;
        if (((Boolean) objH) == null) {
            LogInstrumentation.d("MenuXsellScroll", "search window focus not regained within timeout — skipping auto-scroll placementKey=" + fVar.b);
            return Unit.f87273a;
        }
        str = fVar.b;
        MenuSearchUiKt$MenuSearchResultList$1$1$slotsAtResolve$1 menuSearchUiKt$MenuSearchResultList$1$1$slotsAtResolve$1 = new MenuSearchUiKt$MenuSearchResultList$1$1$slotsAtResolve$1(h1Var, this.f34518g.f69889a, str, null);
        this.f34516e = null;
        this.f34513a = null;
        this.b = str;
        this.f34515d = 2;
        objH2 = kotlinx.coroutines.f0.h(500L, menuSearchUiKt$MenuSearchResultList$1$1$slotsAtResolve$1, this);
        if (objH2 != coroutineSingletons) {
            bVar = (kotlinx.collections.immutable.b) objH2;
            if (bVar == null) {
                LogInstrumentation.d("MenuXsellScroll", "search anchor unresolvable within timeout: placementKey=" + str + " slots=" + ((kotlinx.collections.immutable.b) h1Var.getValue()).size());
                return Unit.f87273a;
            }
            listIterator = bVar.listIterator(bVar.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    iNextIndex = -1;
                    break;
                }
                if (kc.p((in.swiggy.android.widget.compose.kit.c2) ((in.swiggy.android.widget.compose.kit.h0) listIterator.previous()).f69889a.getValue(), str)) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            a8Var = new a8(21);
            this.f34516e = null;
            this.f34513a = null;
            this.b = str;
            this.f34514c = iNextIndex;
            this.f34515d = 3;
            if (androidx.compose.runtime.j.m(getContext()).v(a8Var, this) != coroutineSingletons) {
                int i5 = iNextIndex;
                str2 = str;
                i2 = i5;
                list = yVar.h().f3849m;
                if (list instanceof Collection) {
                    it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                    } while (((androidx.compose.foundation.lazy.grid.q) it.next()).f3850a != i2);
                } else {
                    it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                    } while (((androidx.compose.foundation.lazy.grid.q) it.next()).f3850a != i2);
                }
                List list4 = yVar.h().f3849m;
                arrayList = new ArrayList(kotlin.collections.b0.q(list4, 10));
                it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new Integer(((androidx.compose.foundation.lazy.grid.q) it2.next()).f3850a));
                }
                List listR2 = CollectionsKt.r0(arrayList);
                int size3 = ((kotlinx.collections.immutable.b) h1Var.getValue()).size();
                StringBuilder sbR3 = androidx.activity.a.r(i2, "search placementKey=", str2, " anchorIndex=", " isAnchorVisible=");
                com.airbnb.lottie.compose.a.z(sbR3, z, " visibleItems=", listR2, " slots=");
                sbR3.append(size3);
                LogInstrumentation.d("MenuXsellScroll", sbR3.toString());
                if (z) {
                    return Unit.f87273a;
                }
                LogInstrumentation.d("MenuXsellScroll", "search scrolling to index=" + i2 + " offset=0");
                this.f34516e = null;
                this.f34513a = null;
                this.b = null;
                this.f34514c = i2;
                this.f34515d = 4;
            }
        }
        return coroutineSingletons;
    }
}
