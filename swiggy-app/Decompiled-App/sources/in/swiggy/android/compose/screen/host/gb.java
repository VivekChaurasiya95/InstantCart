package in.swiggy.android.compose.screen.host;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final class gb implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34976a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34977c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34978d;

    public gb(Function1 function1, Function0 function0, androidx.compose.runtime.h1 h1Var) {
        this.f34976a = 2;
        this.b = function1;
        this.f34978d = function0;
        this.f34977c = h1Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (((androidx.compose.animation.core.b) r11).f(r0, r9) == r3) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b1, code lost:
    
        if (androidx.compose.animation.core.b.c((androidx.compose.animation.core.b) r11, r5, r6, null, null, r9, 12) == r3) goto L35;
     */
    /* JADX WARN: Failed to calculate best type for var: r2v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v1 ??, new type: androidx.compose.runtime.h1
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v1 ??, new type: androidx.compose.runtime.h1
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v1 androidx.compose.runtime.h1, new type: androidx.compose.runtime.h1
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object b(MenuFilterResultsAnimation menuFilterResultsAnimation, kotlin.coroutines.d dVar) {
        MenuComposeScreenKt$MenuWidgetList$3$1$1$emit$1 menuComposeScreenKt$MenuWidgetList$3$1$1$emit$1;
        androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) this.f34978d;
        if (dVar instanceof MenuComposeScreenKt$MenuWidgetList$3$1$1$emit$1) {
            menuComposeScreenKt$MenuWidgetList$3$1$1$emit$1 = (MenuComposeScreenKt$MenuWidgetList$3$1$1$emit$1) dVar;
            int i2 = menuComposeScreenKt$MenuWidgetList$3$1$1$emit$1.f34297c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuComposeScreenKt$MenuWidgetList$3$1$1$emit$1.f34297c = i2 - Integer.MIN_VALUE;
            } else {
                menuComposeScreenKt$MenuWidgetList$3$1$1$emit$1 = new MenuComposeScreenKt$MenuWidgetList$3$1$1$emit$1(this, dVar);
            }
        } else {
            menuComposeScreenKt$MenuWidgetList$3$1$1$emit$1 = new MenuComposeScreenKt$MenuWidgetList$3$1$1$emit$1(this, dVar);
        }
        MenuComposeScreenKt$MenuWidgetList$3$1$1$emit$1 menuComposeScreenKt$MenuWidgetList$3$1$1$emit$2 = menuComposeScreenKt$MenuWidgetList$3$1$1$emit$1;
        Object obj = menuComposeScreenKt$MenuWidgetList$3$1$1$emit$2.f34296a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuComposeScreenKt$MenuWidgetList$3$1$1$emit$2.f34297c;
        Object obj2 = this.b;
        if (i3 != 0) {
            if (i3 == 1) {
                kotlin.l.b(obj);
                h1Var.setValue(r8);
                Float f2 = new Float(1.0f);
                androidx.compose.animation.core.w1 w1VarI = androidx.compose.animation.core.c.i(150, 0, 0, 6);
                menuComposeScreenKt$MenuWidgetList$3$1$1$emit$2.f34297c = 2;
            } else {
                if (i3 != 2) {
                    if (i3 == 3) {
                        kotlin.l.b(obj);
                        return Unit.f87273a;
                    }
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        int i4 = fb.f34925a[menuFilterResultsAnimation.ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                Float f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                androidx.compose.animation.core.w1 w1VarI2 = androidx.compose.animation.core.c.i(150, 0, null, 6);
                menuComposeScreenKt$MenuWidgetList$3$1$1$emit$2.f34297c = 1;
                if (androidx.compose.animation.core.b.c((androidx.compose.animation.core.b) obj2, f3, w1VarI2, null, null, menuComposeScreenKt$MenuWidgetList$3$1$1$emit$2, 12) != coroutineSingletons) {
                    h1Var.setValue(r8);
                    Float f4 = new Float(1.0f);
                    androidx.compose.animation.core.w1 w1VarI3 = androidx.compose.animation.core.c.i(150, 0, 0, 6);
                    menuComposeScreenKt$MenuWidgetList$3$1$1$emit$2.f34297c = 2;
                }
            } else {
                if (i4 != 3) {
                    androidx.work.impl.model.p.j();
                    return null;
                }
                h1Var.setValue(null);
                Float f5 = new Float(1.0f);
                menuComposeScreenKt$MenuWidgetList$3$1$1$emit$2.f34297c = 3;
            }
            return coroutineSingletons;
        }
        h1Var.setValue((kotlinx.collections.immutable.b) ((androidx.compose.runtime.h1) this.f34977c).getValue());
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x022e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bc  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 in.swiggy.android.compose.screen.host.ComposeHostRoute, still in use, count: 2, list:
          (r0v6 in.swiggy.android.compose.screen.host.ComposeHostRoute) from 0x0215: IF  (r0v6 in.swiggy.android.compose.screen.host.ComposeHostRoute) == (null in.swiggy.android.compose.screen.host.ComposeHostRoute)  -> B:147:? A[HIDDEN] (LINE:534)
          (r0v6 in.swiggy.android.compose.screen.host.ComposeHostRoute) from 0x0219: PHI (r0 I:??) = 
          (r0v2 in.swiggy.android.compose.screen.host.ComposeHostRoute)
          (r0v6 in.swiggy.android.compose.screen.host.ComposeHostRoute)
         binds: [B:127:0x0218, B:146:0x0219] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // kotlinx.coroutines.flow.h
    public final java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.d r15) {
        /*
            Method dump skipped, instruction units count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.screen.host.gb.emit(java.lang.Object, kotlin.coroutines.d):java.lang.Object");
    }

    public /* synthetic */ gb(int i2, Object obj, Object obj2, Object obj3) {
        this.f34976a = i2;
        this.b = obj;
        this.f34977c = obj2;
        this.f34978d = obj3;
    }
}
