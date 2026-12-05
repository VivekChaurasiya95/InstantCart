package in.swiggy.android.dagger;

import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class b9 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39375a;
    public final /* synthetic */ kotlinx.coroutines.m b;

    public /* synthetic */ b9(kotlinx.coroutines.m mVar, int i2) {
        this.f39375a = i2;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f39375a;
        kotlinx.coroutines.m mVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) obj;
                if (mVar.x()) {
                    kotlin.k kVar = Result.b;
                    mVar.resumeWith(fVar);
                }
                return Unit.f87273a;
            case 1:
                Throwable th = (Throwable) obj;
                if (mVar.x()) {
                    kotlin.k kVar2 = Result.b;
                    th.getClass();
                    mVar.resumeWith(new Result.Failure(th));
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.tejas.f fVar2 = (in.swiggy.android.tejas.f) obj;
                if (mVar.x()) {
                    kotlin.k kVar3 = Result.b;
                    mVar.resumeWith(fVar2);
                }
                return Unit.f87273a;
            case 3:
                Throwable th2 = (Throwable) obj;
                if (mVar.x()) {
                    kotlin.k kVar4 = Result.b;
                    th2.getClass();
                    mVar.resumeWith(new Result.Failure(th2));
                }
                return Unit.f87273a;
            case 4:
                kotlin.k kVar5 = Result.b;
                mVar.resumeWith(obj);
                return Unit.f87273a;
            case 5:
                Throwable th3 = (Throwable) obj;
                kotlin.k kVar6 = Result.b;
                th3.getClass();
                mVar.resumeWith(new Result.Failure(th3));
                return Unit.f87273a;
            case 6:
                kotlin.k kVar7 = Result.b;
                Unit unit = Unit.f87273a;
                mVar.resumeWith(unit);
                return unit;
            case 7:
                Throwable th4 = (Throwable) obj;
                kotlin.k kVar8 = Result.b;
                th4.getClass();
                mVar.resumeWith(new Result.Failure(th4));
                return Unit.f87273a;
            case 8:
                if (mVar.x()) {
                    kotlin.k kVar9 = Result.b;
                    mVar.resumeWith(obj);
                }
                return Unit.f87273a;
            case 9:
                Throwable th5 = (Throwable) obj;
                if (mVar.x()) {
                    kotlin.k kVar10 = Result.b;
                    th5.getClass();
                    mVar.resumeWith(new Result.Failure(th5));
                }
                return Unit.f87273a;
            case 10:
                if (mVar.x()) {
                    kotlin.k kVar11 = Result.b;
                    mVar.resumeWith(obj);
                }
                return Unit.f87273a;
            case 11:
                Throwable th6 = (Throwable) obj;
                if (mVar.x()) {
                    kotlin.k kVar12 = Result.b;
                    th6.getClass();
                    mVar.resumeWith(new Result.Failure(th6));
                }
                return Unit.f87273a;
            default:
                String str = (String) obj;
                if (mVar.x()) {
                    kotlin.k kVar13 = Result.b;
                    mVar.resumeWith(str);
                }
                return Unit.f87273a;
        }
    }
}
