package in.swiggy.android.cappingsdk.data.repo;

import androidx.compose.material.i1;
import defpackage.e;
import in.swiggy.android.cappingsdk.data.dao.d;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f30919a;
    public final in.swiggy.android.cappingsdk.data.models.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.cappingsdk.core.d f30920c;

    public a(d dVar, in.swiggy.android.cappingsdk.data.models.d dVar2, in.swiggy.android.cappingsdk.core.d dVar3) {
        dVar.getClass();
        dVar2.getClass();
        dVar3.getClass();
        this.f30919a = dVar;
        this.b = dVar2;
        this.f30920c = dVar3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d7, code lost:
    
        if (androidx.room.util.a.f(r9.f30873a, r3, new androidx.navigation.p0(r5, r9, r2), false, true) == r4) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x014d, code lost:
    
        if (androidx.room.util.a.f(r9.f30873a, r3, new androidx.navigation.p0(r5, r9, r12), false, true) == r4) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(in.swiggy.android.cappingsdk.data.models.a aVar, ContinuationImpl continuationImpl) throws Throwable {
        CappingSDKDatabaseRepo$addWidgetDetails$1 cappingSDKDatabaseRepo$addWidgetDetails$1;
        in.swiggy.android.cappingsdk.data.models.a aVar2 = aVar;
        if (continuationImpl instanceof CappingSDKDatabaseRepo$addWidgetDetails$1) {
            cappingSDKDatabaseRepo$addWidgetDetails$1 = (CappingSDKDatabaseRepo$addWidgetDetails$1) continuationImpl;
            int i2 = cappingSDKDatabaseRepo$addWidgetDetails$1.f30901d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cappingSDKDatabaseRepo$addWidgetDetails$1.f30901d = i2 - Integer.MIN_VALUE;
            } else {
                cappingSDKDatabaseRepo$addWidgetDetails$1 = new CappingSDKDatabaseRepo$addWidgetDetails$1(this, continuationImpl);
            }
        } else {
            cappingSDKDatabaseRepo$addWidgetDetails$1 = new CappingSDKDatabaseRepo$addWidgetDetails$1(this, continuationImpl);
        }
        Object objF = cappingSDKDatabaseRepo$addWidgetDetails$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cappingSDKDatabaseRepo$addWidgetDetails$1.f30901d;
        d dVar = this.f30919a;
        in.swiggy.android.cappingsdk.core.d dVar2 = this.f30920c;
        if (i3 == 0) {
            l.b(objF);
            String str = aVar2.f30886a;
            cappingSDKDatabaseRepo$addWidgetDetails$1.f30899a = aVar2;
            cappingSDKDatabaseRepo$addWidgetDetails$1.f30901d = 1;
            objF = androidx.room.util.a.f(dVar.f30873a, cappingSDKDatabaseRepo$addWidgetDetails$1, new i1(str, 13), true, false);
            if (objF != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                l.b(objF);
                dVar2.a("saved to database");
                return Unit.f87273a;
            }
            if (i3 != 3) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objF);
            dVar2.a("added to database");
            return Unit.f87273a;
        }
        aVar2 = cappingSDKDatabaseRepo$addWidgetDetails$1.f30899a;
        l.b(objF);
        in.swiggy.android.cappingsdk.data.entity.a aVar3 = (in.swiggy.android.cappingsdk.data.entity.a) objF;
        dVar2.a("Check if widget exists:" + (aVar3 != null));
        int i4 = 11;
        if (aVar3 != null) {
            String str2 = aVar3.f30875c;
            String str3 = aVar2.b;
            dVar2.a("check journey Id local:" + str2 + " remote:" + str3);
            if (!Intrinsics.e(aVar3.f30875c, str3) && !aVar3.f30881i) {
                aVar3.f30875c = str3;
                int i5 = aVar3.f30876d + 1;
                aVar3.f30876d = i5;
                aVar3.f30880h = false;
                aVar3.f30878f = aVar2.f30889e;
                dVar2.a("journey id is changed:" + i5);
                cappingSDKDatabaseRepo$addWidgetDetails$1.f30899a = null;
                cappingSDKDatabaseRepo$addWidgetDetails$1.f30901d = 2;
            } else if (Intrinsics.e(aVar3.f30875c, str3)) {
                dVar2.a("journey id is same:" + aVar3.f30875c + ". No need to update");
            } else {
                dVar2.a("threshold limit already reached in this jid: " + str3 + ": No need to update");
            }
            return Unit.f87273a;
        }
        in.swiggy.android.cappingsdk.data.entity.a aVar4 = new in.swiggy.android.cappingsdk.data.entity.a(aVar2.f30886a, aVar2.f30887c, aVar2.b, 1, aVar2.f30888d, aVar2.f30889e, System.currentTimeMillis(), false, false, null, null, null, null);
        cappingSDKDatabaseRepo$addWidgetDetails$1.f30899a = null;
        cappingSDKDatabaseRepo$addWidgetDetails$1.f30901d = 3;
        return coroutineSingletons;
    }
}
