package in.swiggy.android.compose.instamart.print.viewmodel;

import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.print.viewmodel.InstamartPrintViewModel$onFileUploadProgress$1", f = "InstamartPrintViewModel.kt", l = {824}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartPrintViewModel$onFileUploadProgress$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f33616a;
    public y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f33617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f33619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f33620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f33621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f33622h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartPrintViewModel$onFileUploadProgress$1(y yVar, int i2, int i3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33620f = yVar;
        this.f33621g = i2;
        this.f33622h = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartPrintViewModel$onFileUploadProgress$1(this.f33620f, this.f33621g, this.f33622h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartPrintViewModel$onFileUploadProgress$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        y yVar;
        int i2;
        kotlinx.coroutines.sync.c cVar;
        int i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f33619e;
        if (i4 == 0) {
            kotlin.l.b(obj);
            yVar = this.f33620f;
            kotlinx.coroutines.sync.c cVar2 = yVar.x;
            this.f33616a = cVar2;
            this.b = yVar;
            i2 = this.f33621g;
            this.f33617c = i2;
            int i5 = this.f33622h;
            this.f33618d = i5;
            this.f33619e = 1;
            if (cVar2.a(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            cVar = cVar2;
            i3 = i5;
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = this.f33618d;
            i2 = this.f33617c;
            yVar = this.b;
            cVar = this.f33616a;
            kotlin.l.b(obj);
        }
        try {
            int i6 = yVar.B;
            LinkedHashMap linkedHashMap = yVar.w;
            linkedHashMap.put(new Integer(i2), new Integer((int) (((double) (i3 * (70 / (i6 >= 1 ? i6 : 1)))) / 100.0d)));
            int iV0 = CollectionsKt.v0(linkedHashMap.values());
            if (iV0 > 89) {
                iV0 = 89;
            }
            yVar.q.M3(iV0);
            return Unit.f87273a;
        } finally {
            cVar.e(null);
        }
    }
}
