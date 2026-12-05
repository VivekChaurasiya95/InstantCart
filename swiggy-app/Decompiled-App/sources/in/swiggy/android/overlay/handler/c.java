package in.swiggy.android.overlay.handler;

import androidx.work.impl.model.p;
import com.google.android.gms.dynamite.f;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.overlay.data.g;
import in.swiggy.android.overlay.data.i;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.m;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes.dex */
public final class c implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61324a;
    public final /* synthetic */ e b;

    public /* synthetic */ c(e eVar, int i2) {
        this.f61324a = i2;
        this.b = eVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) throws Throwable {
        int i2 = this.f61324a;
        e eVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.overlay.data.h hVar = (in.swiggy.android.overlay.data.h) obj;
                w.e(e.f61326j, "Consuming-" + Thread.currentThread().getName() + "--" + hVar);
                f.A0(eVar, "consuming", hVar, System.currentTimeMillis());
                if (hVar instanceof in.swiggy.android.overlay.data.d) {
                    eVar.f61330e = true;
                    return Unit.f87273a;
                }
                if (hVar instanceof in.swiggy.android.overlay.data.e) {
                    Object objD = eVar.d((in.swiggy.android.overlay.data.e) hVar, dVar);
                    return objD == CoroutineSingletons.COROUTINE_SUSPENDED ? objD : Unit.f87273a;
                }
                if (hVar instanceof in.swiggy.android.overlay.data.c) {
                    Object objA = e.a(eVar, (in.swiggy.android.overlay.data.c) hVar, dVar);
                    return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f87273a;
                }
                if (hVar instanceof g) {
                    Object objC = e.c(eVar, (g) hVar, dVar);
                    return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f87273a;
                }
                if (hVar instanceof in.swiggy.android.overlay.data.f) {
                    Object objB = e.b(eVar, dVar);
                    return objB == CoroutineSingletons.COROUTINE_SUSPENDED ? objB : Unit.f87273a;
                }
                p.j();
                return null;
            default:
                i iVar = (i) obj;
                int i3 = d.f61325a[iVar.b().ordinal()];
                if (i3 == 1) {
                    w.e(e.f61326j, "ShowOverlay-" + Thread.currentThread().getName() + "--" + iVar);
                    for (in.swiggy.android.overlay.data.b bVar : iVar.a()) {
                        Function0 function0E = bVar.e();
                        if (function0E != null) {
                            function0E.invoke();
                        }
                        in.swiggy.android.overlay.data.a aVar = new in.swiggy.android.overlay.data.a("ShowOverlay Add Overlay", System.currentTimeMillis(), bVar.d(), bVar);
                        ArrayList arrayList = eVar.f61328c;
                        String strC = m.t().c(aVar);
                        strC.getClass();
                        arrayList.add(strC);
                    }
                } else {
                    if (i3 != 2) {
                        p.j();
                        return null;
                    }
                    w.e(e.f61326j, "RemoveOverlay-" + iVar);
                    Iterator it = iVar.a().iterator();
                    while (it.hasNext()) {
                        ((in.swiggy.android.overlay.data.b) it.next()).a().invoke();
                    }
                }
                return Unit.f87273a;
        }
    }
}
