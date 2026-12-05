package in.swiggy.android.rive;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import app.rive.runtime.kotlin.core.File;
import app.rive.runtime.kotlin.core.Loop;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.feature.listing.v;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.rive.GridItemRemoteRiveViewModel$initRiveRemoteConfig$1", f = "GridItemRemoteRiveViewModel.kt", l = {715}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GridItemRemoteRiveViewModel$initRiveRemoteConfig$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f62887a;
    public final /* synthetic */ e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridItemRemoteRiveViewModel$initRiveRemoteConfig$1(e eVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GridItemRemoteRiveViewModel$initRiveRemoteConfig$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GridItemRemoteRiveViewModel$initRiveRemoteConfig$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00af  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objD;
        String str;
        coil3.svg.internal.a rVar;
        WeakReference<LifecycleOwner> lifecycleOwner;
        LifecycleOwner lifecycleOwner2;
        q qVar;
        LifecycleOwner lifecycleOwner3;
        String strF;
        e eVar = this.b;
        Lazy lazy = eVar.G;
        ObservableBoolean observableBoolean = eVar.P;
        q0 q0Var = eVar.M;
        in.swiggy.android.tejas.feature.home.grid.model.remoterive.a aVar = eVar.f62916k;
        q0 q0Var2 = eVar.e1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f62887a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            CoroutineContext coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
            GridItemRemoteRiveViewModel$initRiveRemoteConfig$1$invokeSuspend$$inlined$ioWith$1 gridItemRemoteRiveViewModel$initRiveRemoteConfig$1$invokeSuspend$$inlined$ioWith$1 = new GridItemRemoteRiveViewModel$initRiveRemoteConfig$1$invokeSuspend$$inlined$ioWith$1(eVar, null);
            this.f62887a = 1;
            objD = kotlinx.coroutines.n.D(coroutineContextI, gridItemRemoteRiveViewModel$initRiveRemoteConfig$1$invokeSuspend$$inlined$ioWith$1, this);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
            objD = obj;
        }
        in.swiggy.android.tejas.feature.home.grid.service.data.a aVar2 = (in.swiggy.android.tejas.feature.home.grid.service.data.a) objD;
        String str2 = eVar.H;
        in.swiggy.android.analytics.newrelic.b bVar = eVar.C;
        if (bVar == null) {
            Intrinsics.l("newrelicPerformanceUtils");
            throw null;
        }
        str2.getClass();
        aVar2.getClass();
        HashMap map = new HashMap();
        boolean z = aVar2 instanceof in.swiggy.android.tejas.feature.home.grid.service.data.b;
        if (z) {
            str = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
        } else {
            if (!(aVar2 instanceof in.swiggy.android.tejas.feature.home.grid.service.data.c)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            str = "true";
        }
        map.put("isSuccess", str);
        map.put("asset", str2);
        bVar.a("rive_download", map);
        boolean z2 = false;
        if (z) {
            w.k(((in.swiggy.android.tejas.feature.home.grid.service.data.b) aVar2).a());
            q0Var.k(null);
            Boolean bool = Boolean.FALSE;
            q0Var2.getClass();
            q0Var2.l(null, bool);
            ObservableField observableField = eVar.Q;
            String fallbackImage = aVar.a().getFallbackImage();
            if (fallbackImage == null) {
                strF = "";
            } else {
                strF = fallbackImage.length() > 0 ? in.swiggy.android.commons.utils.contextservice.c.f(eVar.r, eVar.f62918m, eVar.f62917l, fallbackImage, eVar.s, eVar.O, 96) : "";
                if (strF == null) {
                    strF = "";
                }
            }
            observableField.f(strF);
            CharSequence charSequence = (CharSequence) observableField.b;
            if (charSequence != null && charSequence.length() != 0 && !Intrinsics.e(observableField.b, "")) {
                z2 = true;
            }
            observableBoolean.f(z2);
            if (!z2) {
                observableBoolean.f(!((Boolean) q0Var2.getValue()).booleanValue());
            }
            eVar.m(null);
        } else {
            if (!(aVar2 instanceof in.swiggy.android.tejas.feature.home.grid.service.data.c)) {
                androidx.work.impl.model.p.j();
                return null;
            }
            boolean z3 = eVar.Q0() && ((Boolean) lazy.getF87262a()).booleanValue();
            in.swiggy.android.tejas.feature.home.grid.service.data.c cVar = (in.swiggy.android.tejas.feature.home.grid.service.data.c) aVar2;
            if (((Boolean) lazy.getF87262a()).booleanValue()) {
                WeakReference<LifecycleOwner> lifecycleOwner4 = eVar.getLifecycleOwner();
                LifecycleCoroutineScope lifecycleScope = (lifecycleOwner4 == null || (lifecycleOwner3 = lifecycleOwner4.get()) == null) ? null : LifecycleOwnerKt.getLifecycleScope(lifecycleOwner3);
                if (lifecycleScope != null) {
                    dagger.a aVar3 = eVar.z;
                    if (aVar3 == null) {
                        Intrinsics.l("riveCacheService");
                        throw null;
                    }
                    Object obj2 = aVar3.get();
                    obj2.getClass();
                    q qVar2 = new q((in.swiggy.android.tejas.feature.home.grid.service.a) obj2, lifecycleScope);
                    eVar.B = qVar2;
                    qVar = qVar2;
                } else {
                    qVar = null;
                }
                File file = new File(cVar.a(), null, qVar, 2, null);
                rVar = new s(file, (!eVar.Q0() || file.getViewModelCount() <= 0) ? null : file.getViewModelByIndex(0).createDefaultInstance());
            } else {
                rVar = new r(cVar.a());
            }
            coil3.svg.internal.a aVar4 = rVar;
            String str3 = eVar.K;
            String str4 = eVar.I;
            String str5 = eVar.J;
            Loop loop = eVar.T;
            List dynamicInfoV2 = aVar.a().getDynamicInfoV2();
            ArrayList<DynamicInfoV2> arrayList = new ArrayList();
            for (Object obj3 : dynamicInfoV2) {
                if (((DynamicInfoV2) obj3).getDynamicValue() instanceof DynamicValue.Value) {
                    arrayList.add(obj3);
                }
            }
            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
            for (DynamicInfoV2 dynamicInfoV3 : arrayList) {
                String key = dynamicInfoV3.getKey();
                DynamicValue dynamicValue = dynamicInfoV3.getDynamicValue();
                dynamicValue.getClass();
                arrayList2.add(new Pair(key, ((DynamicValue.Value) dynamicValue).getValue()));
            }
            in.swiggy.android.analytics.newrelic.b bVar2 = eVar.C;
            if (bVar2 == null) {
                Intrinsics.l("newrelicPerformanceUtils");
                throw null;
            }
            q0Var.k(new p(aVar4, str3, str4, str5, eVar.Q0(), loop, arrayList2, bVar2, aVar.a().e(), z3 ? (j) eVar.A1.getF87262a() : null, (!z3 || (lifecycleOwner = eVar.getLifecycleOwner()) == null || (lifecycleOwner2 = lifecycleOwner.get()) == null) ? null : LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2), new c(eVar, 1), new c(eVar, 2), 208));
            Boolean bool2 = Boolean.TRUE;
            q0Var2.getClass();
            q0Var2.l(null, bool2);
        }
        return Unit.f87273a;
    }
}
