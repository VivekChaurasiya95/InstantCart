package in.swiggy.android.dodigitalmenu.viewmodel;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.data.RestaurantMenuConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.viewmodel.DoDigitalMenuActivityViewModel$loadMenuConfig$1", f = "DoDigitalMenuActivityViewModel.kt", l = {92, 93}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DoDigitalMenuActivityViewModel$loadMenuConfig$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.j0 f46299a;
    public in.swiggy.android.dodigitalmenu.lda.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RestaurantMenuConfig f46300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f46301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f46302e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l f46303f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f46304g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoDigitalMenuActivityViewModel$loadMenuConfig$1(l lVar, String str, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f46303f = lVar;
        this.f46304g = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DoDigitalMenuActivityViewModel$loadMenuConfig$1 doDigitalMenuActivityViewModel$loadMenuConfig$1 = new DoDigitalMenuActivityViewModel$loadMenuConfig$1(this.f46303f, this.f46304g, dVar);
        doDigitalMenuActivityViewModel$loadMenuConfig$1.f46302e = obj;
        return doDigitalMenuActivityViewModel$loadMenuConfig$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DoDigitalMenuActivityViewModel$loadMenuConfig$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0074 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:7:0x0019, B:25:0x006a, B:27:0x0074, B:29:0x007b, B:34:0x0083, B:38:0x0089, B:40:0x008d, B:41:0x008f, B:14:0x0028, B:21:0x0052, B:17:0x0044), top: B:46:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:7:0x0019, B:25:0x006a, B:27:0x0074, B:29:0x007b, B:34:0x0083, B:38:0x0089, B:40:0x008d, B:41:0x008f, B:14:0x0028, B:21:0x0052, B:17:0x0044), top: B:46:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:31:0x007f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x0083 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:7:0x0019, B:25:0x006a, B:27:0x0074, B:29:0x007b, B:34:0x0083, B:38:0x0089, B:40:0x008d, B:41:0x008f, B:14:0x0028, B:21:0x0052, B:17:0x0044), top: B:46:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:7:0x0019, B:25:0x006a, B:27:0x0074, B:29:0x007b, B:34:0x0083, B:38:0x0089, B:40:0x008d, B:41:0x008f, B:14:0x0028, B:21:0x0052, B:17:0x0044), top: B:46:0x000f }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.j0 j0Var;
        RestaurantMenuConfig restaurantMenuConfig;
        in.swiggy.android.dodigitalmenu.lda.d dVar;
        in.swiggy.android.dodigitalmenu.model.response.i iVar;
        l lVar = this.f46303f;
        MutableLiveData mutableLiveData = lVar.f46441i;
        kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) this.f46302e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46301d;
        boolean z = true;
        Boolean bool = null;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                String str = this.f46304g;
                kotlinx.coroutines.j0 j0VarE = kotlinx.coroutines.n.e(d0Var, null, null, new DoDigitalMenuActivityViewModel$loadMenuConfig$1$sessionState$1(lVar, str, null), 3);
                kotlinx.coroutines.j0 j0VarE2 = kotlinx.coroutines.n.e(d0Var, null, null, new DoDigitalMenuActivityViewModel$loadMenuConfig$1$config$1(lVar, str, null), 3);
                this.f46302e = null;
                this.f46299a = j0VarE;
                this.f46301d = 1;
                if (j0VarE2.w(this) != coroutineSingletons) {
                    j0Var = j0VarE;
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                j0Var = this.f46299a;
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                restaurantMenuConfig = this.f46300c;
                dVar = this.b;
                kotlin.l.b(obj);
            }
            iVar = (in.swiggy.android.dodigitalmenu.model.response.i) obj;
            dVar.t = restaurantMenuConfig;
            if (coil3.svg.internal.a.H(restaurantMenuConfig) == null) {
                dVar.x = true;
                dVar.s = null;
            } else {
                if (iVar != null) {
                    if (iVar.f46034a) {
                        iVar = null;
                    }
                    if (iVar != null) {
                        bool = iVar.b;
                    }
                }
                if (bool != null) {
                    z = false;
                }
                dVar.x = z;
                if (bool == null) {
                    bool = Boolean.TRUE;
                }
                dVar.s = bool;
            }
            mutableLiveData.postValue(Boolean.TRUE);
            return Unit.f87273a;
            in.swiggy.android.dodigitalmenu.lda.d dVar2 = lVar.f46438f;
            restaurantMenuConfig = lVar.f46443k;
            this.f46302e = null;
            this.f46299a = null;
            this.b = dVar2;
            this.f46300c = restaurantMenuConfig;
            this.f46301d = 2;
            Object objS = j0Var.s(this);
            if (objS != coroutineSingletons) {
                obj = objS;
                dVar = dVar2;
                iVar = (in.swiggy.android.dodigitalmenu.model.response.i) obj;
                dVar.t = restaurantMenuConfig;
                if (coil3.svg.internal.a.H(restaurantMenuConfig) == null) {
                    dVar.x = true;
                    dVar.s = null;
                } else {
                    if (iVar != null) {
                        if (iVar.f46034a) {
                            iVar = null;
                        }
                        if (iVar != null) {
                            bool = iVar.b;
                        }
                    }
                    if (bool != null) {
                        z = false;
                    }
                    dVar.x = z;
                    if (bool == null) {
                        bool = Boolean.TRUE;
                    }
                    dVar.s = bool;
                }
                mutableLiveData.postValue(Boolean.TRUE);
                return Unit.f87273a;
            }
            return coroutineSingletons;
        } catch (Throwable th) {
            mutableLiveData.postValue(Boolean.TRUE);
            throw th;
        }
    }
}
