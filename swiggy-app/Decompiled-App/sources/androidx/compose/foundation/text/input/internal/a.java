package androidx.compose.foundation.text.input.internal;

import android.os.Build;
import android.view.View;
import androidx.compose.runtime.t1;
import androidx.compose.runtime.u1;
import androidx.datastore.core.DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1;
import androidx.datastore.core.x;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.feature.landing.viewmodel.k0;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4790a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.f4790a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0104  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) throws Throwable {
        DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1 dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1;
        int i2 = this.f4790a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                n nVar = (n) obj2;
                if (Build.VERSION.SDK_INT >= 34) {
                    androidx.activity.result.contract.c.c(nVar.b(), (View) nVar.b);
                }
                return Unit.f87273a;
            case 1:
                ((u1) ((t1) obj2)).setValue(obj);
                return Unit.f87273a;
            case 2:
                if (dVar instanceof DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1) {
                    dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1 = (DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1) dVar;
                    int i3 = dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1.b;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1.b = i3 - Integer.MIN_VALUE;
                    } else {
                        dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1 = new DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                    }
                } else {
                    dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1 = new DataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1(this, dVar);
                }
                Object obj3 = dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1.f10191a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i4 = dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1.b;
                if (i4 == 0) {
                    kotlin.l.b(obj3);
                    kotlinx.coroutines.flow.h hVar = (kotlinx.coroutines.flow.h) obj2;
                    androidx.datastore.core.u uVar = (androidx.datastore.core.u) obj;
                    if (uVar instanceof androidx.datastore.core.r) {
                        throw ((androidx.datastore.core.r) uVar).b;
                    }
                    if (!(uVar instanceof androidx.datastore.core.d)) {
                        if (uVar instanceof androidx.datastore.core.p ? true : uVar instanceof x) {
                            defpackage.e.f("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            return null;
                        }
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    Object obj4 = ((androidx.datastore.core.d) uVar).b;
                    dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1.b = 1;
                    if (hVar.emit(obj4, dataStoreImpl$data$1$invokeSuspend$$inlined$map$1$2$1) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i4 != 1) {
                        defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.l.b(obj3);
                }
                return Unit.f87273a;
            case 3:
                androidx.datastore.core.k kVar = (androidx.datastore.core.k) obj2;
                if (kVar.f10312h.r() instanceof androidx.datastore.core.p) {
                    return Unit.f87273a;
                }
                Object objE = androidx.datastore.core.k.e(kVar, true, dVar);
                return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f87273a;
            case 4:
                ((Boolean) obj).getClass();
                ((HomeActivity) obj2).Q1();
                return Unit.f87273a;
            case 5:
                List list = (List) obj;
                k0 k0Var = (k0) obj2;
                list.getClass();
                k0Var.h0(k0Var.f(list));
                return Unit.f87273a;
            case 6:
                in.swiggy.android.overlays.l lVar = (in.swiggy.android.overlays.l) obj;
                in.swiggy.android.overlays.b bVar = (in.swiggy.android.overlays.b) obj2;
                Function1 function1 = bVar.b;
                if (lVar instanceof in.swiggy.android.overlays.j) {
                    if (((in.swiggy.android.overlays.j) lVar).f61426a) {
                        Object objA = bVar.a(dVar);
                        return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
                    }
                    View view = (View) function1.invoke(Boolean.FALSE);
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    if (view != null) {
                        view.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                } else {
                    if (!(lVar instanceof in.swiggy.android.overlays.k)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    if (((in.swiggy.android.overlays.k) lVar).f61427a) {
                        Object objB = bVar.b(dVar);
                        return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f87273a;
                    }
                    View view2 = (View) function1.invoke(Boolean.TRUE);
                    if (view2 != null) {
                        view2.setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    }
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                }
                return Unit.f87273a;
            default:
                in.swiggy.dls.componentkit.basecrouton.ui.c cVar = (in.swiggy.dls.componentkit.basecrouton.ui.c) obj;
                in.swiggy.dls.componentkit.basecrouton.ui.j jVar = (in.swiggy.dls.componentkit.basecrouton.ui.j) obj2;
                if (Intrinsics.e(cVar, in.swiggy.dls.componentkit.basecrouton.ui.b.f80207a)) {
                    jVar.f80221c = true;
                    jVar.c();
                } else {
                    if (!(cVar instanceof in.swiggy.dls.componentkit.basecrouton.ui.a)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    boolean z = ((in.swiggy.dls.componentkit.basecrouton.ui.a) cVar).f80206a;
                    jVar.f80221c = false;
                    Function1 function2 = jVar.f80220a;
                    Boolean bool = Boolean.FALSE;
                    View view3 = (View) function2.invoke(bool);
                    if (view3 != null) {
                        if (z) {
                            in.swiggy.dls.componentkit.basecrouton.ui.j.a(view3);
                        } else {
                            in.swiggy.dls.componentkit.basecrouton.ui.j.b(view3);
                        }
                    }
                    View view4 = (View) jVar.b.invoke(bool);
                    if (view4 != null) {
                        if (z) {
                            in.swiggy.dls.componentkit.basecrouton.ui.j.a(view4);
                        } else {
                            in.swiggy.dls.componentkit.basecrouton.ui.j.b(view4);
                        }
                    }
                }
                return Unit.f87273a;
        }
    }
}
