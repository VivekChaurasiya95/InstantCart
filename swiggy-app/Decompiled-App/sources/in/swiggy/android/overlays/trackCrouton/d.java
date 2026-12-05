package in.swiggy.android.overlays.trackCrouton;

import com.swiggy.platform.shared.marketplace.v2.BusinessLine;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonOrderStatus;
import in.swiggy.android.overlays.trackCrouton.dataSource.CroutonSource;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements h, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f61457a;

    public d(e eVar) {
        this.f61457a = eVar;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) throws Throwable {
        e eVar = this.f61457a;
        eVar.getClass();
        List list = (List) obj;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it = list.iterator();
        while (true) {
            CroutonSource croutonSource = null;
            if (!it.hasNext()) {
                break;
            }
            in.swiggy.android.overlays.trackCrouton.dataSource.a aVar = (in.swiggy.android.overlays.trackCrouton.dataSource.a) it.next();
            String str = aVar.f61458a;
            String str2 = aVar.b;
            String str3 = aVar.f61459c;
            String str4 = aVar.f61460d;
            String str5 = aVar.f61461e;
            CroutonOrderStatus croutonOrderStatus = (16383 & 32) != 0 ? aVar.f61462f : null;
            BusinessLine businessLine = aVar.f61463g;
            if ((16383 & 128) != 0) {
                croutonSource = aVar.f61464h;
            }
            CroutonSource croutonSource2 = croutonSource;
            String str6 = aVar.f61465i;
            long j2 = aVar.f61466j;
            String str7 = aVar.f61467k;
            Iterator it2 = it;
            LinearGradientWithOrientation linearGradientWithOrientation = aVar.f61468l;
            String str8 = aVar.f61469m;
            String str9 = aVar.n;
            aVar.getClass();
            str.getClass();
            str2.getClass();
            str3.getClass();
            croutonOrderStatus.getClass();
            croutonSource2.getClass();
            str6.getClass();
            arrayList.add(new in.swiggy.android.overlays.trackCrouton.dataSource.a(str, str2, str3, str4, str5, croutonOrderStatus, businessLine, croutonSource2, str6, j2, str7, linearGradientWithOrientation, str8, str9));
            it = it2;
        }
        Object objD = n.D(eVar.f61474f, new TrackCroutonViewModel$processCroutonDataList$2(eVar, arrayList, null), dVar);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (objD != coroutineSingletons) {
            objD = Unit.f87273a;
        }
        return objD == coroutineSingletons ? objD : Unit.f87273a;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof h) && (obj instanceof j)) {
            return Intrinsics.e(getFunctionDelegate(), ((j) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        return new FunctionReferenceImpl(2, this.f61457a, e.class, "processCroutonDataList", "processCroutonDataList(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
