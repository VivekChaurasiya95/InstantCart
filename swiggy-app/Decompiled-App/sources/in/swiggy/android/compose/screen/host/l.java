package in.swiggy.android.compose.screen.host;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class l {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [int] */
    public static final void a(final j1 j1Var, final in.swiggy.android.foodcart.partialcart.d dVar, androidx.compose.runtime.m mVar, final int i2) {
        androidx.compose.runtime.i0 i0Var;
        final ?? r4;
        androidx.compose.ui.c cVar;
        boolean z;
        dVar.getClass();
        androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
        i0Var2.l0(632328829);
        int i3 = (i0Var2.i(j1Var) ? 4 : 2) | i2 | (i0Var2.i(dVar) ? 32 : 16);
        final int i4 = 0;
        if (!i0Var2.Z(i3 & 1, (i3 & 19) != 18)) {
            i0Var = i0Var2;
            r4 = 1;
            i0Var.c0();
        } else {
            if (!j1Var.N2) {
                androidx.compose.runtime.y1 y1VarW = i0Var2.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new Function2(j1Var, dVar, i2, i4) { // from class: in.swiggy.android.compose.screen.host.f

                        /* JADX INFO: renamed from: a, reason: collision with root package name */
                        public final /* synthetic */ int f34888a;
                        public final /* synthetic */ j1 b;

                        /* JADX INFO: renamed from: c, reason: collision with root package name */
                        public final /* synthetic */ in.swiggy.android.foodcart.partialcart.d f34889c;

                        {
                            this.f34888a = i4;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            int i5 = this.f34888a;
                            in.swiggy.android.foodcart.partialcart.d dVar2 = this.f34889c;
                            j1 j1Var2 = this.b;
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                            ((Integer) obj2).getClass();
                            switch (i5) {
                                case 0:
                                    l.a(j1Var2, dVar2, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                                default:
                                    l.a(j1Var2, dVar2, mVar2, androidx.compose.runtime.j.t(1));
                                    break;
                            }
                            return Unit.f87273a;
                        }
                    };
                    return;
                }
                return;
            }
            Context context = (Context) i0Var2.k(AndroidCompositionLocals_androidKt.b);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) i0Var2.k(LocalLifecycleOwnerKt.getLocalLifecycleOwner());
            boolean zG = i0Var2.g(j1Var) | i0Var2.g(dVar);
            Object objU = i0Var2.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (zG || objU == w0Var) {
                k kVar = new k(j1Var);
                SharedPreferences sharedPreferences = dVar.f51180a;
                in.swiggy.android.repositories.interfaces.b bVar = dVar.b;
                IFeatureFlags iFeatureFlags = dVar.f51181c;
                Object obj = dVar.f51182d.get();
                obj.getClass();
                in.swiggy.android.repositories.cart.interfaces.c cVar2 = (in.swiggy.android.repositories.cart.interfaces.c) obj;
                Object obj2 = dVar.f51183e.get();
                obj2.getClass();
                in.swiggy.android.repositories.cart.interfaces.f fVar = (in.swiggy.android.repositories.cart.interfaces.f) obj2;
                Object obj3 = dVar.f51184f.get();
                obj3.getClass();
                in.swiggy.android.foodcart.partialcart.e eVar = new in.swiggy.android.foodcart.partialcart.e(sharedPreferences, bVar, iFeatureFlags, cVar2, fVar, (IFoodCartMetadataService) obj3, dVar.f51185g, dVar.f51186h, dVar.f51187i, dVar.f51188j);
                eVar.f51198k = kVar;
                i0Var2.t0(eVar);
                objU = eVar;
            }
            in.swiggy.android.partialcart.z zVar = (in.swiggy.android.partialcart.z) objU;
            zVar.getClass();
            in.swiggy.android.foodcart.partialcart.e eVar2 = (in.swiggy.android.foodcart.partialcart.e) zVar;
            boolean zI = i0Var2.i(j1Var) | i0Var2.i(eVar2) | i0Var2.i(zVar);
            Object objU2 = i0Var2.U();
            if (zI || objU2 == w0Var) {
                objU2 = new g(0, j1Var, eVar2, zVar);
                i0Var2.t0(objU2);
            }
            int i5 = i3 & 14;
            androidx.compose.runtime.j.d(j1Var, lifecycleOwner, (Function1) objU2, i0Var2);
            boolean zI2 = i0Var2.i(j1Var) | i0Var2.i(lifecycleOwner);
            Object objU3 = i0Var2.U();
            if (zI2 || objU3 == w0Var) {
                objU3 = new AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$3$1(j1Var, lifecycleOwner, null);
                i0Var2.t0(objU3);
            }
            androidx.compose.runtime.j.i(j1Var, lifecycleOwner, (Function2) objU3, i0Var2);
            boolean zI3 = i0Var2.i(context) | i0Var2.i(j1Var);
            Object objU4 = i0Var2.U();
            if (zI3 || objU4 == w0Var) {
                objU4 = new AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$4$1(context, j1Var, null);
                i0Var2.t0(objU4);
            }
            androidx.compose.runtime.j.g(i0Var2, context, (Function2) objU4);
            androidx.compose.foundation.layout.k0 k0Var = androidx.compose.foundation.layout.n2.f3607c;
            Object objU5 = i0Var2.U();
            if (objU5 == w0Var) {
                objU5 = new in.swiggy.android.commonsui.ui.arch.b(16);
                i0Var2.t0(objU5);
            }
            Function1 function1 = (Function1) objU5;
            boolean zI4 = i0Var2.i(context) | i0Var2.i(zVar);
            Object objU6 = i0Var2.U();
            if (zI4 || objU6 == w0Var) {
                objU6 = new t7(3, context, zVar);
                i0Var2.t0(objU6);
            }
            androidx.compose.ui.viewinterop.g.a(function1, k0Var, (Function1) objU6, i0Var2, 54, 0);
            androidx.compose.runtime.w2 w2Var = (androidx.compose.runtime.w2) j1Var.d2;
            q7 q7Var = (q7) w2Var.getValue();
            boolean zG2 = i0Var2.g(w2Var) | i0Var2.i(zVar) | i0Var2.i(j1Var);
            Object objU7 = i0Var2.U();
            if (zG2 || objU7 == w0Var) {
                objU7 = new g(zVar, j1Var, w2Var);
                i0Var2.t0(objU7);
            }
            androidx.compose.runtime.j.e(q7Var, (Function1) objU7, i0Var2);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(j1Var.S2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            androidx.compose.runtime.y2 y2VarCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(j1Var.U2, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var2, 0, 7);
            i0Var = i0Var2;
            a1 a1Var = (a1) y2VarCollectAsStateWithLifecycle.getValue();
            in.swiggy.android.partialcart.b0 b0Var = (in.swiggy.android.partialcart.b0) y2VarCollectAsStateWithLifecycle2.getValue();
            q7 q7Var2 = (q7) w2Var.getValue();
            boolean zG3 = i0Var.g(w2Var) | i0Var.g(y2VarCollectAsStateWithLifecycle) | i0Var.i(zVar) | i0Var.g(y2VarCollectAsStateWithLifecycle2);
            Object objU8 = i0Var.U();
            if (zG3 || objU8 == w0Var) {
                cVar = null;
                objU8 = new AipPartialCartWebOverlaySlotKt$AipPartialCartWebOverlaySlot$8$1(zVar, w2Var, y2VarCollectAsStateWithLifecycle, y2VarCollectAsStateWithLifecycle2, null);
                i0Var.t0(objU8);
            } else {
                cVar = null;
            }
            androidx.compose.runtime.j.h(a1Var, b0Var, q7Var2, (Function2) objU8, i0Var);
            boolean zI5 = i0Var.i(j1Var) | i0Var.i(eVar2);
            Object objU9 = i0Var.U();
            if (zI5 || objU9 == w0Var) {
                z = true;
                objU9 = new lc(1, j1Var, eVar2);
                i0Var.t0(objU9);
            } else {
                z = true;
            }
            coil3.svg.internal.a.a(z, (Function0) objU9, i0Var, 6, 0);
            e.a(j1Var, cVar, i0Var, i5);
            r4 = z;
        }
        androidx.compose.runtime.y1 y1VarW2 = i0Var.w();
        if (y1VarW2 != null) {
            y1VarW2.f6839d = new Function2(j1Var, dVar, i2, r4) { // from class: in.swiggy.android.compose.screen.host.f

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f34888a;
                public final /* synthetic */ j1 b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ in.swiggy.android.foodcart.partialcart.d f34889c;

                {
                    this.f34888a = r4;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    int i6 = this.f34888a;
                    in.swiggy.android.foodcart.partialcart.d dVar2 = this.f34889c;
                    j1 j1Var2 = this.b;
                    androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj4;
                    ((Integer) obj5).getClass();
                    switch (i6) {
                        case 0:
                            l.a(j1Var2, dVar2, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                        default:
                            l.a(j1Var2, dVar2, mVar2, androidx.compose.runtime.j.t(1));
                            break;
                    }
                    return Unit.f87273a;
                }
            };
        }
    }
}
