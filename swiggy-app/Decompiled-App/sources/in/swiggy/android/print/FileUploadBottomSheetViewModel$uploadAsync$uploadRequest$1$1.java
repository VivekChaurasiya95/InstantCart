package in.swiggy.android.print;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.print.FileUploadBottomSheetViewModel$uploadAsync$uploadRequest$1$1", f = "FileUploadBottomSheetViewModel.kt", l = {777}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FileUploadBottomSheetViewModel$uploadAsync$uploadRequest$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.c f62283a;
    public o b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f62284c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f62285d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f62286e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o f62287f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f62288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f62289h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileUploadBottomSheetViewModel$uploadAsync$uploadRequest$1$1(o oVar, int i2, int i3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f62287f = oVar;
        this.f62288g = i2;
        this.f62289h = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FileUploadBottomSheetViewModel$uploadAsync$uploadRequest$1$1(this.f62287f, this.f62288g, this.f62289h, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FileUploadBottomSheetViewModel$uploadAsync$uploadRequest$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        o oVar;
        kotlinx.coroutines.sync.c cVar;
        int i2;
        int i3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f62286e;
        if (i4 == 0) {
            kotlin.l.b(obj);
            o oVar2 = this.f62287f;
            kotlinx.coroutines.sync.c cVar2 = oVar2.F;
            this.f62283a = cVar2;
            this.b = oVar2;
            int i5 = this.f62288g;
            this.f62284c = i5;
            int i6 = this.f62289h;
            this.f62285d = i6;
            this.f62286e = 1;
            if (cVar2.a(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            oVar = oVar2;
            cVar = cVar2;
            i2 = i5;
            i3 = i6;
        } else {
            if (i4 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = this.f62285d;
            i2 = this.f62284c;
            oVar = this.b;
            cVar = this.f62283a;
            kotlin.l.b(obj);
        }
        try {
            oVar.E.put(new Integer(i2), new Integer(i3));
            int iV0 = CollectionsKt.v0(oVar.E.values());
            if (iV0 > 89) {
                iV0 = 89;
            }
            oVar.f62342j.M3(iV0);
            return Unit.f87273a;
        } finally {
            cVar.e(null);
        }
    }
}
