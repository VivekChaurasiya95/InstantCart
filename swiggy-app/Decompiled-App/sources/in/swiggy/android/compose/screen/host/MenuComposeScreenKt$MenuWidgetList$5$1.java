package in.swiggy.android.compose.screen.host;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeScreenKt$MenuWidgetList$5$1", f = "MenuComposeScreen.kt", l = {1139, 1142}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuComposeScreenKt$MenuWidgetList$5$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.widget.compose.kit.r0 f34317a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.collections.immutable.b f34318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb f34319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.list.paging.j f34320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.y2 f34321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.y2 f34323h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeScreenKt$MenuWidgetList$5$1(kotlinx.collections.immutable.b bVar, pb pbVar, in.swiggy.android.widget.list.paging.j jVar, androidx.compose.runtime.y2 y2Var, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.y2 y2Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34318c = bVar;
        this.f34319d = pbVar;
        this.f34320e = jVar;
        this.f34321f = y2Var;
        this.f34322g = h1Var;
        this.f34323h = y2Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuComposeScreenKt$MenuWidgetList$5$1(this.f34318c, this.f34319d, this.f34320e, this.f34321f, this.f34322g, this.f34323h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuComposeScreenKt$MenuWidgetList$5$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:67:0x010a  */
    /* JADX WARN: Code duplicated, block: B:69:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0110  */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0104, code lost:
    
        if (r1.f(r7, 0, r17) == r2) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0107, code lost:
    
        r0 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x011c, code lost:
    
        if (r1.j(r7, 0, r17) == r2) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x011e, code lost:
    
        return r2;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i2;
        in.swiggy.android.widget.compose.kit.r0 r0Var;
        int i3;
        int i4;
        int i5;
        in.swiggy.android.widget.compose.kit.r0 r0Var2;
        Object next;
        String str;
        androidx.compose.foundation.lazy.grid.y yVar = this.f34320e.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i6 = this.b;
        pb pbVar = this.f34319d;
        int i7 = 1;
        if (i6 == 0) {
            kotlin.l.b(obj);
            kd kdVar = (kd) this.f34321f.getValue();
            if (kdVar == null) {
                return Unit.f87273a;
            }
            in.swiggy.android.widget.compose.kit.a0 a0Var = kdVar.f35163a;
            androidx.compose.runtime.z2 z2Var = in.swiggy.android.widget.compose.kit.z.f70004a;
            kotlinx.collections.immutable.b bVar = this.f34318c;
            bVar.getClass();
            Iterator<E> it = bVar.iterator();
            int i8 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = i7;
                    r0Var = null;
                    break;
                }
                Object next2 = it.next();
                int i9 = i8 + 1;
                if (i8 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                in.swiggy.android.widget.compose.kit.h0 h0Var = (in.swiggy.android.widget.compose.kit.h0) next2;
                Iterator it2 = h0Var.f69897j.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        i2 = i7;
                        next = null;
                        break;
                    }
                    next = it2.next();
                    in.swiggy.android.widget.compose.kit.b0 b0Var = (in.swiggy.android.widget.compose.kit.b0) next;
                    i2 = i7;
                    if (Intrinsics.e(b0Var.f69848a, a0Var.b) && ((str = a0Var.f69845c) == null || b0Var.b.contains(str))) {
                        break;
                    }
                    i7 = i2;
                }
                in.swiggy.android.widget.compose.kit.b0 b0Var2 = (in.swiggy.android.widget.compose.kit.b0) next;
                if (b0Var2 != null) {
                    r0Var = new in.swiggy.android.widget.compose.kit.r0(a0Var, i8, h0Var.f69896i, b0Var2.f69849c);
                    break;
                }
                i8 = i9;
                i7 = i2;
            }
            if (r0Var == null) {
                if (!bVar.isEmpty()) {
                    pbVar.e4(null);
                }
                return Unit.f87273a;
            }
            pbVar.O.a(jg.f35138a);
            String str2 = r0Var.f69953d;
            this.f34322g.setValue(str2 != null ? new in.swiggy.android.widget.compose.kit.m0(a0Var.f69844a, r0Var.f69952c, str2, a0Var.f69846d) : null);
            int i10 = r0Var.b - 1;
            if (i10 < 0) {
                i10 = 0;
            }
            in.swiggy.android.widget.menu.cross.sell.compose.factory.f fVar = (in.swiggy.android.widget.menu.cross.sell.compose.factory.f) this.f34323h.getValue();
            if (fVar != null) {
                i3 = i2;
                i4 = fVar.f75083d == i3 ? i3 : 0;
                i5 = ib.f35066a[a0Var.f69846d.ordinal()];
                if (i5 != i3) {
                    if (i4 == 0) {
                        this.f34317a = r0Var;
                        this.b = 1;
                        androidx.work.impl.model.e eVar = androidx.compose.foundation.lazy.grid.y.w;
                    }
                    pbVar.e4(r0Var);
                    return Unit.f87273a;
                }
                if (i5 == 2) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                if (i4 == 0) {
                    this.f34317a = r0Var;
                    this.b = 2;
                    androidx.work.impl.model.e eVar2 = androidx.compose.foundation.lazy.grid.y.w;
                }
                pbVar.e4(r0Var);
                return Unit.f87273a;
            }
            i3 = i2;
            i5 = ib.f35066a[a0Var.f69846d.ordinal()];
            if (i5 != i3) {
                if (i4 == 0) {
                    this.f34317a = r0Var;
                    this.b = 1;
                    androidx.work.impl.model.e eVar3 = androidx.compose.foundation.lazy.grid.y.w;
                }
                pbVar.e4(r0Var);
                return Unit.f87273a;
            }
            if (i5 == 2) {
                androidx.work.impl.model.p.j();
                return null;
            }
            if (i4 == 0) {
                this.f34317a = r0Var;
                this.b = 2;
                androidx.work.impl.model.e eVar4 = androidx.compose.foundation.lazy.grid.y.w;
            }
            pbVar.e4(r0Var);
            return Unit.f87273a;
        }
        if (i6 != 1 && i6 != 2) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        r0Var2 = this.f34317a;
        kotlin.l.b(obj);
        r0Var = r0Var2;
        pbVar.e4(r0Var);
        return Unit.f87273a;
    }
}
