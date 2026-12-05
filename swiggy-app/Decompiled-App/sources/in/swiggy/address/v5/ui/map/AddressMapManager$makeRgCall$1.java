package in.swiggy.address.v5.ui.map;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.address.v5.ui.map.AddressMapManager$makeRgCall$1", f = "AddressMapManager.kt", l = {475, 477}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class AddressMapManager$makeRgCall$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29104a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f29105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f29106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f29107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function1 f29108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f29109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f29110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f29111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f29112j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddressMapManager$makeRgCall$1(boolean z, b bVar, long j2, Function0 function0, Function1 function1, in.swiggy.koordinates.core.e eVar, boolean z2, String str, boolean z3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f29105c = bVar;
        this.f29106d = j2;
        this.f29107e = function0;
        this.f29108f = function1;
        this.f29109g = eVar;
        this.f29110h = z2;
        this.f29111i = str;
        this.f29112j = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new AddressMapManager$makeRgCall$1(this.b, this.f29105c, this.f29106d, this.f29107e, this.f29108f, this.f29109g, this.f29110h, this.f29111i, this.f29112j, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AddressMapManager$makeRgCall$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (r13 == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f29104a;
        in.swiggy.koordinates.core.e eVar = this.f29109g;
        Function0 function0 = this.f29107e;
        long j2 = this.f29106d;
        b bVar = this.f29105c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                if (this.b) {
                    this.f29104a = 1;
                    if (kotlinx.coroutines.n.l(300L, this) != coroutineSingletons) {
                    }
                }
                return coroutineSingletons;
            }
            if (i2 == 1) {
                kotlin.l.b(obj);
            } else {
                if (i2 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            List list = (List) obj;
            if (j2 != bVar.E) {
                return Unit.f87273a;
            }
            if (CollectionsKt.firstOrNull(list) == null) {
                bVar.D = null;
                function0.invoke();
                return Unit.f87273a;
            }
            bVar.j(this.f29108f, eVar, (in.swiggy.android.compass.reverseGeocode.p) CollectionsKt.firstOrNull(list), this.f29110h, null, this.f29111i);
            return Unit.f87273a;
            z zVar = bVar.b;
            AddressMapManager$makeRgCall$1$geocodeData$1 addressMapManager$makeRgCall$1$geocodeData$1 = new AddressMapManager$makeRgCall$1$geocodeData$1(bVar, eVar, null);
            this.f29104a = 2;
            obj = kotlinx.coroutines.n.D(zVar, addressMapManager$makeRgCall$1$geocodeData$1, this);
        } catch (CancellationException e2) {
            throw e2;
        } catch (Exception e3) {
            if (j2 != bVar.E) {
                throw e3;
            }
            bVar.D = null;
            function0.invoke();
            throw e3;
        }
    }
}
