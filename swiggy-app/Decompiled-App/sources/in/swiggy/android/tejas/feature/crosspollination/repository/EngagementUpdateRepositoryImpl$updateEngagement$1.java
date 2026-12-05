package in.swiggy.android.tejas.feature.crosspollination.repository;

import defpackage.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.flow.h;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.tejas.feature.crosspollination.repository.EngagementUpdateRepositoryImpl$updateEngagement$1", f = "EngagementUpdateRepositoryImpl.kt", l = {20, Argon2Parameters.ARGON2_VERSION_13}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/flow/h;", "Lretrofit2/Response;", "Lin/swiggy/android/tejas/commons/api/models/b;", "", "<anonymous>", "(Lkotlinx/coroutines/flow/h;)V"}, k = 3, mv = {2, 2, 0})
final class EngagementUpdateRepositoryImpl$updateEngagement$1 extends SuspendLambda implements Function2<h, d<? super Unit>, Object> {
    final /* synthetic */ String $engagementId;
    final /* synthetic */ String $engagementType;
    final /* synthetic */ String $entityId;
    final /* synthetic */ String $status;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EngagementUpdateRepositoryImpl$updateEngagement$1(b bVar, String str, String str2, String str3, String str4, d dVar) {
        super(2, dVar);
        this.this$0 = bVar;
        this.$entityId = str;
        this.$engagementId = str2;
        this.$engagementType = str3;
        this.$status = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        EngagementUpdateRepositoryImpl$updateEngagement$1 engagementUpdateRepositoryImpl$updateEngagement$1 = new EngagementUpdateRepositoryImpl$updateEngagement$1(this.this$0, this.$entityId, this.$engagementId, this.$engagementType, this.$status, dVar);
        engagementUpdateRepositoryImpl$updateEngagement$1.L$0 = obj;
        return engagementUpdateRepositoryImpl$updateEngagement$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EngagementUpdateRepositoryImpl$updateEngagement$1) create((h) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
    
        if (r0.emit(r13, r11) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        EngagementUpdateRepositoryImpl$updateEngagement$1 engagementUpdateRepositoryImpl$updateEngagement$1;
        h hVar = (h) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                hVar = (h) this.L$1;
                l.b(obj);
                engagementUpdateRepositoryImpl$updateEngagement$1 = this;
            } else {
                if (i2 != 2) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        l.b(obj);
        in.swiggy.android.tejas.feature.crosspollination.a aVar = this.this$0.engagementUpdateApi;
        String str = this.$entityId;
        String str2 = this.$engagementId;
        String str3 = this.$engagementType;
        String str4 = this.$status;
        this.L$0 = null;
        this.L$1 = hVar;
        this.label = 1;
        engagementUpdateRepositoryImpl$updateEngagement$1 = this;
        obj = aVar.a(str, str2, str3, str4, engagementUpdateRepositoryImpl$updateEngagement$1);
        if (obj != coroutineSingletons) {
        }
        return coroutineSingletons;
        engagementUpdateRepositoryImpl$updateEngagement$1.L$0 = null;
        engagementUpdateRepositoryImpl$updateEngagement$1.L$1 = null;
        engagementUpdateRepositoryImpl$updateEngagement$1.label = 2;
    }
}
