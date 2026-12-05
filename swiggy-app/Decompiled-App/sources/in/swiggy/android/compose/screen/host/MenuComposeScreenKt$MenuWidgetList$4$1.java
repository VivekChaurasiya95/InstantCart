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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuWidgetList$4$1", f = "MenuComposeScreen.kt", l = {1037, 1057, 1076, 1103}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
@Instrumented
final class MenuComposeScreenKt$MenuWidgetList$4$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.widget.menu.cross.sell.compose.factory.f f34298a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f34302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pb f34303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.list.paging.j f34306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34307k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.y2 f34308l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f34309m;

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuWidgetList$4$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuWidgetList$4$1$1", f = "MenuComposeScreen.kt", l = {1038}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)Z"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f34310a;
        public final /* synthetic */ View b;

        /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuWidgetList$4$1$1$2, reason: invalid class name */
        @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuWidgetList$4$1$1$2", f = "MenuComposeScreen.kt", l = {}, m = "invokeSuspend", v = 1)
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
        final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, kotlin.coroutines.d<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f34311a;

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, dVar);
                anonymousClass2.f34311a = ((Boolean) obj).booleanValue();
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
                boolean z = this.f34311a;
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
            int i2 = this.f34310a;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.l.b(obj);
                    return obj;
                }
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            kotlinx.coroutines.flow.f0 f0VarY = androidx.compose.runtime.t.y(new hb(this.b, 0));
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(2, null);
            this.f34310a = 1;
            Object objL = kotlinx.coroutines.flow.i.l(f0VarY, anonymousClass2, this);
            return objL == coroutineSingletons ? coroutineSingletons : objL;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeScreenKt$MenuWidgetList$4$1(pb pbVar, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, in.swiggy.android.widget.list.paging.j jVar, androidx.compose.runtime.h1 h1Var3, androidx.compose.runtime.y2 y2Var, View view, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34303g = pbVar;
        this.f34304h = h1Var;
        this.f34305i = h1Var2;
        this.f34306j = jVar;
        this.f34307k = h1Var3;
        this.f34308l = y2Var;
        this.f34309m = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuComposeScreenKt$MenuWidgetList$4$1 menuComposeScreenKt$MenuWidgetList$4$1 = new MenuComposeScreenKt$MenuWidgetList$4$1(this.f34303g, this.f34304h, this.f34305i, this.f34306j, this.f34307k, this.f34308l, this.f34309m, dVar);
        menuComposeScreenKt$MenuWidgetList$4$1.f34302f = obj;
        return menuComposeScreenKt$MenuWidgetList$4$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeScreenKt$MenuWidgetList$4$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00db  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:49:0x0114  */
    /* JADX WARN: Code duplicated, block: B:53:0x013a  */
    /* JADX WARN: Code duplicated, block: B:56:0x014c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0157  */
    /* JADX WARN: Code duplicated, block: B:62:0x0161  */
    /* JADX WARN: Code duplicated, block: B:67:0x0188 A[LOOP:0: B:65:0x0182->B:67:0x0188, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:72:0x0200  */
    /* JADX WARN: Code duplicated, block: B:82:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0102 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:? A[LOOP:2: B:38:0x00e3->B:87:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x00b5, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x0200, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar;
        Object objH;
        String str;
        Object objH2;
        kotlinx.collections.immutable.b bVar;
        ListIterator listIterator;
        int iNextIndex;
        Integer num;
        int i2;
        a8 a8Var;
        String str2;
        int i3;
        List list;
        Iterator it;
        ArrayList arrayList;
        Iterator it2;
        androidx.compose.runtime.h1 h1Var;
        int i4;
        androidx.compose.foundation.lazy.grid.y yVar;
        androidx.compose.foundation.lazy.grid.y yVar2 = this.f34306j.b;
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f34302f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = this.f34301e;
        androidx.compose.runtime.h1 h1Var2 = this.f34305i;
        androidx.compose.runtime.h1 h1Var3 = this.f34304h;
        boolean z = true;
        if (i5 == 0) {
            kotlin.l.b(obj);
            fVar = (in.swiggy.android.widget.menu.cross.sell.compose.factory.f) this.f34308l.getValue();
            if (fVar != null) {
                if (!fVar.f75083d) {
                    fVar = null;
                }
                if (fVar != null) {
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f34309m, null);
                    this.f34302f = d0Var;
                    this.f34298a = fVar;
                    this.f34301e = 1;
                    objH = kotlinx.coroutines.f0.h(1500L, anonymousClass1, this);
                    if (objH != coroutineSingletons) {
                    }
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i5 == 1) {
            in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar2 = this.f34298a;
            kotlin.l.b(obj);
            objH = obj;
            fVar = fVar2;
        } else {
            if (i5 == 2) {
                String str3 = this.b;
                kotlin.l.b(obj);
                objH2 = obj;
                str = str3;
                bVar = (kotlinx.collections.immutable.b) objH2;
                if (bVar == null) {
                    LogInstrumentation.d("MenuXsellScroll", "anchor unresolvable within timeout: placementKey=" + str + " renderedSlots.size=" + ((kotlinx.collections.immutable.b) h1Var3.getValue()).size());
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
                num = (Integer) h1Var2.getValue();
                if (num != null || iNextIndex < num.intValue()) {
                    i2 = iNextIndex;
                } else {
                    i2 = iNextIndex + 1;
                }
                a8Var = new a8(21);
                this.f34302f = null;
                this.f34298a = null;
                this.b = str;
                this.f34299c = iNextIndex;
                this.f34300d = i2;
                this.f34301e = 3;
                if (androidx.compose.runtime.j.m(getContext()).v(a8Var, this) != coroutineSingletons) {
                    int i6 = iNextIndex;
                    str2 = str;
                    i3 = i6;
                    list = yVar2.h().f3849m;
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
                    List list2 = yVar2.h().f3849m;
                    arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
                    it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(new Integer(((androidx.compose.foundation.lazy.grid.q) it2.next()).f3850a));
                    }
                    List listR0 = CollectionsKt.r0(arrayList);
                    int iA = yVar2.f3882d.a();
                    int iB = yVar2.f3882d.b();
                    int size = ((kotlinx.collections.immutable.b) h1Var3.getValue()).size();
                    Object value = h1Var2.getValue();
                    h1Var = this.f34307k;
                    Object value2 = h1Var.getValue();
                    StringBuilder sbR = androidx.activity.a.r(i3, "placementKey=", str2, " anchorIndex=", " anchorRenderedIndex=");
                    com.swiggy.gandalf.widgets.v2.h.B(sbR, i2, " isAnchorVisible=", z, " visibleItems=");
                    sbR.append(listR0);
                    sbR.append(" firstVisible=");
                    sbR.append(iA);
                    sbR.append(" firstOffset=");
                    androidx.camera.camera2.internal.l.B(iB, size, " slots=", " emptyFilterInsertionIndex=", sbR);
                    sbR.append(value);
                    sbR.append(" stickyContentHeightPx=");
                    sbR.append(value2);
                    LogInstrumentation.d("MenuXsellScroll", sbR.toString());
                    if (z) {
                        return Unit.f87273a;
                    }
                    LogInstrumentation.d("MenuXsellScroll", "scrolling to index=" + i2 + " offset=-" + h1Var.getValue());
                    i4 = -((Number) h1Var.getValue()).intValue();
                    this.f34302f = null;
                    this.f34298a = null;
                    this.b = null;
                    this.f34299c = i3;
                    this.f34300d = i2;
                    this.f34301e = 4;
                    yVar = yVar2;
                    if (yVar.j(i2, i4, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return coroutineSingletons;
            }
            if (i5 == 3) {
                int i7 = this.f34300d;
                i3 = this.f34299c;
                str2 = this.b;
                kotlin.l.b(obj);
                i2 = i7;
                list = yVar2.h().f3849m;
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
                List list3 = yVar2.h().f3849m;
                arrayList = new ArrayList(kotlin.collections.b0.q(list3, 10));
                it2 = list3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new Integer(((androidx.compose.foundation.lazy.grid.q) it2.next()).f3850a));
                }
                List listR1 = CollectionsKt.r0(arrayList);
                int iA2 = yVar2.f3882d.a();
                int iB2 = yVar2.f3882d.b();
                int size2 = ((kotlinx.collections.immutable.b) h1Var3.getValue()).size();
                Object value3 = h1Var2.getValue();
                h1Var = this.f34307k;
                Object value4 = h1Var.getValue();
                StringBuilder sbR2 = androidx.activity.a.r(i3, "placementKey=", str2, " anchorIndex=", " anchorRenderedIndex=");
                com.swiggy.gandalf.widgets.v2.h.B(sbR2, i2, " isAnchorVisible=", z, " visibleItems=");
                sbR2.append(listR1);
                sbR2.append(" firstVisible=");
                sbR2.append(iA2);
                sbR2.append(" firstOffset=");
                androidx.camera.camera2.internal.l.B(iB2, size2, " slots=", " emptyFilterInsertionIndex=", sbR2);
                sbR2.append(value3);
                sbR2.append(" stickyContentHeightPx=");
                sbR2.append(value4);
                LogInstrumentation.d("MenuXsellScroll", sbR2.toString());
                if (z) {
                    return Unit.f87273a;
                }
                LogInstrumentation.d("MenuXsellScroll", "scrolling to index=" + i2 + " offset=-" + h1Var.getValue());
                i4 = -((Number) h1Var.getValue()).intValue();
                this.f34302f = null;
                this.f34298a = null;
                this.b = null;
                this.f34299c = i3;
                this.f34300d = i2;
                this.f34301e = 4;
                yVar = yVar2;
                if (yVar.j(i2, i4, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i5 != 4) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
                yVar = yVar2;
            }
        }
        LogInstrumentation.d("MenuXsellScroll", "scrolled instantly firstVisible=" + yVar.f3882d.a() + " firstOffset=" + yVar.f3882d.b());
        return Unit.f87273a;
        if (((Boolean) objH) == null) {
            LogInstrumentation.d("MenuXsellScroll", "window focus not regained within timeout — skipping auto-scroll placementKey=" + fVar.b);
            return Unit.f87273a;
        }
        str = fVar.b;
        in.swiggy.android.widget.menu.cross.sell.compose.factory.d dVar = this.f34303g.r;
        in.swiggy.android.widget.compose.kit.h0 h0Var = ((in.swiggy.android.widget.menu.cross.sell.compose.factory.g) dVar.p.f87960a.getValue()).b;
        if (h0Var == null) {
            h0Var = dVar.f75078l;
        }
        MenuComposeScreenKt$MenuWidgetList$4$1$slotsAtResolve$1 menuComposeScreenKt$MenuWidgetList$4$1$slotsAtResolve$1 = new MenuComposeScreenKt$MenuWidgetList$4$1$slotsAtResolve$1(h1Var3, h0Var.f69889a, str, null);
        this.f34302f = null;
        this.f34298a = null;
        this.b = str;
        this.f34301e = 2;
        objH2 = kotlinx.coroutines.f0.h(500L, menuComposeScreenKt$MenuWidgetList$4$1$slotsAtResolve$1, this);
        if (objH2 != coroutineSingletons) {
            bVar = (kotlinx.collections.immutable.b) objH2;
            if (bVar == null) {
                LogInstrumentation.d("MenuXsellScroll", "anchor unresolvable within timeout: placementKey=" + str + " renderedSlots.size=" + ((kotlinx.collections.immutable.b) h1Var3.getValue()).size());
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
            num = (Integer) h1Var2.getValue();
            if (num != null) {
                i2 = iNextIndex;
            } else {
                i2 = iNextIndex;
            }
            a8Var = new a8(21);
            this.f34302f = null;
            this.f34298a = null;
            this.b = str;
            this.f34299c = iNextIndex;
            this.f34300d = i2;
            this.f34301e = 3;
            if (androidx.compose.runtime.j.m(getContext()).v(a8Var, this) != coroutineSingletons) {
                int i8 = iNextIndex;
                str2 = str;
                i3 = i8;
                list = yVar2.h().f3849m;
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
                List list4 = yVar2.h().f3849m;
                arrayList = new ArrayList(kotlin.collections.b0.q(list4, 10));
                it2 = list4.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new Integer(((androidx.compose.foundation.lazy.grid.q) it2.next()).f3850a));
                }
                List listR2 = CollectionsKt.r0(arrayList);
                int iA3 = yVar2.f3882d.a();
                int iB3 = yVar2.f3882d.b();
                int size3 = ((kotlinx.collections.immutable.b) h1Var3.getValue()).size();
                Object value5 = h1Var2.getValue();
                h1Var = this.f34307k;
                Object value6 = h1Var.getValue();
                StringBuilder sbR3 = androidx.activity.a.r(i3, "placementKey=", str2, " anchorIndex=", " anchorRenderedIndex=");
                com.swiggy.gandalf.widgets.v2.h.B(sbR3, i2, " isAnchorVisible=", z, " visibleItems=");
                sbR3.append(listR2);
                sbR3.append(" firstVisible=");
                sbR3.append(iA3);
                sbR3.append(" firstOffset=");
                androidx.camera.camera2.internal.l.B(iB3, size3, " slots=", " emptyFilterInsertionIndex=", sbR3);
                sbR3.append(value5);
                sbR3.append(" stickyContentHeightPx=");
                sbR3.append(value6);
                LogInstrumentation.d("MenuXsellScroll", sbR3.toString());
                if (z) {
                    return Unit.f87273a;
                }
                LogInstrumentation.d("MenuXsellScroll", "scrolling to index=" + i2 + " offset=-" + h1Var.getValue());
                i4 = -((Number) h1Var.getValue()).intValue();
                this.f34302f = null;
                this.f34298a = null;
                this.b = null;
                this.f34299c = i3;
                this.f34300d = i2;
                this.f34301e = 4;
                yVar = yVar2;
                if (yVar.j(i2, i4, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                LogInstrumentation.d("MenuXsellScroll", "scrolled instantly firstVisible=" + yVar.f3882d.a() + " firstOffset=" + yVar.f3882d.b());
                return Unit.f87273a;
            }
        }
        return coroutineSingletons;
    }
}
