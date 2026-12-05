package in.swiggy.android.searchlandingkit.repository;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.searchlandingkit.repository.RecentSearchRepository$clearAllRecentItems$2", f = "RecentSearchRepository.kt", l = {SkeinParameters.PARAM_TYPE_MESSAGE}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RecentSearchRepository$clearAllRecentItems$2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f63804a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f63805c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentSearchRepository$clearAllRecentItems$2(a aVar, String str, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f63805c = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new RecentSearchRepository$clearAllRecentItems$2(this.b, this.f63805c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RecentSearchRepository$clearAllRecentItems$2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f63804a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.searchlandingkit.db.a aVar = this.b.f63814a;
            this.f63804a = 1;
            Object objF = androidx.room.util.a.f(aVar.f63785a, this, new in.swiggy.android.header_widget.c(this.f63805c, 10), false, true);
            if (objF != obj2) {
                objF = Unit.f87273a;
            }
            if (objF == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
