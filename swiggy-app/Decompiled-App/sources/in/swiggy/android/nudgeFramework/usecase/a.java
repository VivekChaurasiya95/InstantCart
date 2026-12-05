package in.swiggy.android.nudgeFramework.usecase;

import defpackage.w;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.l;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;
import kotlinx.coroutines.scheduling.e;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.nudgeFramework.network.api.a f60544a;

    public /* synthetic */ a(in.swiggy.android.nudgeFramework.network.api.a aVar, Object obj) {
        this.f60544a = aVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(ContinuationImpl continuationImpl) {
        GetAllNudgeUseCase$invoke$1 getAllNudgeUseCase$invoke$1;
        Ref$ObjectRef ref$ObjectRef;
        if (continuationImpl instanceof GetAllNudgeUseCase$invoke$1) {
            getAllNudgeUseCase$invoke$1 = (GetAllNudgeUseCase$invoke$1) continuationImpl;
            int i2 = getAllNudgeUseCase$invoke$1.f60541d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                getAllNudgeUseCase$invoke$1.f60541d = i2 - Integer.MIN_VALUE;
            } else {
                getAllNudgeUseCase$invoke$1 = new GetAllNudgeUseCase$invoke$1(this, continuationImpl);
            }
        } else {
            getAllNudgeUseCase$invoke$1 = new GetAllNudgeUseCase$invoke$1(this, continuationImpl);
        }
        Object obj = getAllNudgeUseCase$invoke$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = getAllNudgeUseCase$invoke$1.f60541d;
        if (i3 == 0) {
            Ref$ObjectRef ref$ObjectRefZ = w.z(obj);
            e eVar = o0.f88175a;
            d dVar = d.f88225a;
            GetAllNudgeUseCase$invoke$2 getAllNudgeUseCase$invoke$2 = new GetAllNudgeUseCase$invoke$2(this, ref$ObjectRefZ, null);
            getAllNudgeUseCase$invoke$1.f60539a = ref$ObjectRefZ;
            getAllNudgeUseCase$invoke$1.f60541d = 1;
            if (n.D(dVar, getAllNudgeUseCase$invoke$2, getAllNudgeUseCase$invoke$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            ref$ObjectRef = ref$ObjectRefZ;
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$ObjectRef = getAllNudgeUseCase$invoke$1.f60539a;
            l.b(obj);
        }
        return ref$ObjectRef.f87429a;
    }
}
