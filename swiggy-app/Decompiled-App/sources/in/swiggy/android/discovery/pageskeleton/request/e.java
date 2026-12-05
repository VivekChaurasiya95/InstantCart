package in.swiggy.android.discovery.pageskeleton.request;

import androidx.work.impl.model.p;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.l;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.h f42058a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f42059c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f42060d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f42061e;

    public e(kotlinx.coroutines.flow.h hVar, f fVar, String str, boolean z, long j2) {
        this.f42058a = hVar;
        this.b = fVar;
        this.f42059c = str;
        this.f42060d = z;
        this.f42061e = j2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        SkeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1 skeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1;
        Object gVar;
        if (dVar instanceof SkeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1) {
            skeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1 = (SkeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1) dVar;
            int i2 = skeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                skeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1.b = i2 - Integer.MIN_VALUE;
            } else {
                skeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1 = new SkeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1(this, dVar);
            }
        } else {
            skeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1 = new SkeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1(this, dVar);
        }
        Object obj2 = skeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1.f42042a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = skeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1.b;
        if (i3 == 0) {
            l.b(obj2);
            in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
            Set set = f.f42062f;
            if (fVar instanceof in.swiggy.android.tejas.g) {
                in.swiggy.android.tejas.g gVar2 = (in.swiggy.android.tejas.g) fVar;
                gVar = new g(gVar2.a(), gVar2.b());
            } else {
                if (!(fVar instanceof in.swiggy.android.tejas.h)) {
                    p.j();
                    return null;
                }
                in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
                in.swiggy.android.tejas.f skeletonResponse = ((in.swiggy.android.tejas.feature.discovery.pageskeleton.model.a) hVar.c()).getSkeletonResponse();
                if (skeletonResponse instanceof in.swiggy.android.tejas.h) {
                    gVar = new h((in.swiggy.android.tejas.feature.discovery.pageskeleton.model.i) ((in.swiggy.android.tejas.h) skeletonResponse).c(), ((in.swiggy.android.tejas.feature.discovery.pageskeleton.model.a) hVar.c()).getPreferredBl(), ((in.swiggy.android.tejas.feature.discovery.pageskeleton.model.a) hVar.c()).getSelectedTab(), this.f42059c);
                } else if (skeletonResponse instanceof in.swiggy.android.tejas.g) {
                    in.swiggy.android.tejas.g gVar3 = (in.swiggy.android.tejas.g) skeletonResponse;
                    gVar = new g(gVar3.a(), gVar3.b());
                } else {
                    if (skeletonResponse != null) {
                        p.j();
                        return null;
                    }
                    gVar = new g((String) null, 3);
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("time_lapsed", String.valueOf(System.currentTimeMillis() - this.f42061e));
            linkedHashMap.put("bl_preferred", String.valueOf(this.f42060d));
            linkedHashMap.put("is_success", String.valueOf(gVar instanceof h));
            if (fVar instanceof in.swiggy.android.tejas.h) {
                String selectedTab = ((in.swiggy.android.tejas.feature.discovery.pageskeleton.model.a) ((in.swiggy.android.tejas.h) fVar).c()).getSelectedTab();
                linkedHashMap.put("bl_requested", selectedTab != null ? selectedTab : "");
            } else {
                if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                    p.j();
                    return null;
                }
                String strB = ((in.swiggy.android.tejas.g) fVar).b();
                linkedHashMap.put("error_message", strB != null ? strB : "");
            }
            this.b.f42065c.a("aggregated_skeleton_api", linkedHashMap);
            skeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1.b = 1;
            if (this.f42058a.emit(gVar, skeletonRequester$unifiedLeg$1$invokeSuspend$$inlined$map$1$2$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj2);
        }
        return Unit.f87273a;
    }
}
