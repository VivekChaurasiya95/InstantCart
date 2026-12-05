package in.swiggy.android.instamartcommons.imReels.usecase;

import androidx.work.impl.model.p;
import in.swiggy.android.instamart.models.f;
import in.swiggy.android.instamart.repository.e;
import in.swiggy.android.tejas.feature.restaurant.model.d;
import in.swiggy.android.tejas.g;
import in.swiggy.android.tejas.h;
import in.swiggy.android.tejas.im.userPrefrence.ReelEntity;
import in.swiggy.android.tejas.im.userPrefrence.ReelPreferenceEntity;
import in.swiggy.android.tejas.im.userPrefrence.c;
import in.swiggy.android.tejas.im.userPrefrence.j;
import in.swiggy.android.tejas.im.userPrefrence.k;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.l;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f55240a;
    public final k b;

    public a(e eVar, k kVar) {
        eVar.getClass();
        this.f55240a = eVar;
        this.b = kVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object a(f fVar, ContinuationImpl continuationImpl) {
        IMReelsUseCase$invoke$1 iMReelsUseCase$invoke$1;
        if (continuationImpl instanceof IMReelsUseCase$invoke$1) {
            iMReelsUseCase$invoke$1 = (IMReelsUseCase$invoke$1) continuationImpl;
            int i2 = iMReelsUseCase$invoke$1.f55237c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iMReelsUseCase$invoke$1.f55237c = i2 - Integer.MIN_VALUE;
            } else {
                iMReelsUseCase$invoke$1 = new IMReelsUseCase$invoke$1(this, continuationImpl);
            }
        } else {
            iMReelsUseCase$invoke$1 = new IMReelsUseCase$invoke$1(this, continuationImpl);
        }
        Object objK = iMReelsUseCase$invoke$1.f55236a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = iMReelsUseCase$invoke$1.f55237c;
        if (i3 == 0) {
            l.b(objK);
            String str = null;
            Map map = null;
            HashMap map2 = null;
            Map map3 = null;
            Map map4 = null;
            HashMap map5 = null;
            boolean z = false;
            String str2 = null;
            String str3 = null;
            String str4 = null;
            String str5 = null;
            Long l2 = null;
            String str6 = null;
            String str7 = null;
            Integer num = null;
            Boolean bool = null;
            String str8 = null;
            d dVar = new d(fVar.f53986d, str, map, map2, map3, map4, map5, z, str2, str3, str4, str5, l2, str6, str7, num, bool, str8, p0.g(new Pair("sec_pod_id", String.valueOf(fVar.f53988f)), new Pair("metainfo", String.valueOf(fVar.f53992j))), null, null, null, null, null, null, null, false, null, false, null, null, null, null, null, null, null, -262146, 15);
            n nVarD = e.d(this.f55240a, fVar.f53984a, fVar.b, fVar.f53985c, dVar, fVar.f53987e, null, fVar.f53989g, null, fVar.f53990h, 512);
            iMReelsUseCase$invoke$1.f55237c = 1;
            objK = i.k(nVarD, iMReelsUseCase$invoke$1);
            if (objK == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(objK);
        }
        in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) objK;
        if (fVar2 instanceof h) {
            return new h(6, (Integer) null, ((h) fVar2).c());
        }
        if (fVar2 instanceof g) {
            return fVar2;
        }
        p.j();
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(List list, double d2, double d3, ContinuationImpl continuationImpl) {
        IMReelsUseCase$markReelsSeen$1 iMReelsUseCase$markReelsSeen$1;
        if (continuationImpl instanceof IMReelsUseCase$markReelsSeen$1) {
            iMReelsUseCase$markReelsSeen$1 = (IMReelsUseCase$markReelsSeen$1) continuationImpl;
            int i2 = iMReelsUseCase$markReelsSeen$1.f55239c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iMReelsUseCase$markReelsSeen$1.f55239c = i2 - Integer.MIN_VALUE;
            } else {
                iMReelsUseCase$markReelsSeen$1 = new IMReelsUseCase$markReelsSeen$1(this, continuationImpl);
            }
        } else {
            iMReelsUseCase$markReelsSeen$1 = new IMReelsUseCase$markReelsSeen$1(this, continuationImpl);
        }
        Object objA = iMReelsUseCase$markReelsSeen$1.f55238a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = iMReelsUseCase$markReelsSeen$1.f55239c;
        try {
            if (i3 == 0) {
                l.b(objA);
                if (list.isEmpty()) {
                    return Unit.f87273a;
                }
                kotlin.k kVar = Result.b;
                j.INSTANCE.getClass();
                in.swiggy.android.tejas.im.userPrefrence.l lVar = new in.swiggy.android.tejas.im.userPrefrence.l(z.c(new ReelPreferenceEntity("ENTITY_TYPE_REEL", new ReelEntity(list))), new in.swiggy.android.tejas.im.userPrefrence.d(new c(d2, d3)));
                k kVar2 = this.b;
                iMReelsUseCase$markReelsSeen$1.f55239c = 1;
                objA = kVar2.a(lVar, iMReelsUseCase$markReelsSeen$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(objA);
            }
            kotlin.k kVar3 = Result.b;
        } catch (Throwable th) {
            kotlin.k kVar4 = Result.b;
            new Result.Failure(th);
        }
        return Unit.f87273a;
    }
}
