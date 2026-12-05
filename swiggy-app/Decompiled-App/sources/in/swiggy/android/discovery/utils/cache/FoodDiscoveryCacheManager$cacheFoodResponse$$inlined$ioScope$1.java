package in.swiggy.android.discovery.utils.cache;

import com.google.mlkit.common.MlKitException;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.commons.utils.w;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.utils.cache.FoodDiscoveryCacheManager$cacheFoodResponse$$inlined$ioScope$1", f = "FoodDiscoveryCacheManager.kt", l = {161, MlKitException.CODE_SCANNER_CANCELLED, 211}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class FoodDiscoveryCacheManager$cacheFoodResponse$$inlined$ioScope$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43065a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f43066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.core.e f43067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f43068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Boolean f43069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.home.model.configs.b f43070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f43071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f43072i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f43073j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FoodDiscoveryCacheManager$cacheFoodResponse$$inlined$ioScope$1(kotlin.coroutines.d dVar, d dVar2, in.swiggy.koordinates.core.e eVar, boolean z, Boolean bool) {
        super(2, dVar);
        this.f43066c = dVar2;
        this.f43067d = eVar;
        this.f43068e = z;
        this.f43069f = bool;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        FoodDiscoveryCacheManager$cacheFoodResponse$$inlined$ioScope$1 foodDiscoveryCacheManager$cacheFoodResponse$$inlined$ioScope$1 = new FoodDiscoveryCacheManager$cacheFoodResponse$$inlined$ioScope$1(dVar, this.f43066c, this.f43067d, this.f43068e, this.f43069f);
        foodDiscoveryCacheManager$cacheFoodResponse$$inlined$ioScope$1.b = obj;
        return foodDiscoveryCacheManager$cacheFoodResponse$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FoodDiscoveryCacheManager$cacheFoodResponse$$inlined$ioScope$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x01d4, code lost:
    
        if (kotlinx.coroutines.flow.i.h(r12, r8, r33) == r7) goto L45;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jB;
        boolean zA;
        Object objA;
        int i2;
        in.swiggy.android.tejas.feature.restaurant.model.h hVar;
        int i3;
        boolean z;
        long j2;
        Object objC;
        in.swiggy.android.tejas.feature.home.model.configs.b bVar;
        boolean z2;
        d dVar = this.f43066c;
        Lazy lazy = dVar.f43138m;
        dagger.a aVar = dVar.f43136k;
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar2 = dVar.f43134i;
        f fVar = dVar.f43129d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f43065a;
        try {
            if (i4 == 0) {
                kotlin.l.b(obj);
                jB = fVar.b();
                zA = fVar.a();
                dVar.S3().b(zA);
                w.e("FoodDiscoveryCacheManager", "cacheFoodResponse : " + zA);
                in.swiggy.android.tejas.feature.discovery.food.d dVarS3 = dVar.S3();
                this.b = null;
                this.f43071h = 0;
                this.f43072i = jB;
                this.f43073j = zA;
                this.f43065a = 1;
                objA = dVarS3.a(jB);
                if (objA != coroutineSingletons) {
                    i2 = 0;
                }
                return coroutineSingletons;
            }
            if (i4 == 1) {
                zA = this.f43073j;
                jB = this.f43072i;
                int i5 = this.f43071h;
                kotlin.l.b(obj);
                i2 = i5;
                objA = obj;
            } else if (i4 == 2) {
                z2 = this.f43073j;
                j2 = this.f43072i;
                int i6 = this.f43071h;
                bVar = this.f43070g;
                kotlin.l.b(obj);
                i2 = i6;
                i3 = 1;
                objC = obj;
                kotlinx.coroutines.flow.n nVar = new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.n(kotlinx.coroutines.flow.i.n((kotlinx.coroutines.flow.g) objC, in.swiggy.android.commons.utils.f.b().R0()), new FoodDiscoveryCacheManager$cacheFoodResponse$1$1(dVar, null), 0), new FoodDiscoveryCacheManager$cacheFoodResponse$1$2(dVar, null), i3);
                FoodDiscoveryCacheManager$cacheFoodResponse$1$3 foodDiscoveryCacheManager$cacheFoodResponse$1$3 = new FoodDiscoveryCacheManager$cacheFoodResponse$1$3(bVar, dVar, null);
                this.b = null;
                this.f43070g = null;
                this.f43071h = i2;
                this.f43072i = j2;
                this.f43073j = z2;
                this.f43065a = 3;
            } else {
                if (i4 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
            long j3 = jB;
            if (((Boolean) objA).booleanValue()) {
                if (((in.swiggy.android.discovery.datamanager.c) bVar2).t()) {
                    RequestMode.REQUEST_MODE_BL_LAUNCH.INSTANCE.getClass();
                    hVar = new in.swiggy.android.tejas.feature.restaurant.model.h("", "REQUEST_MODE_BL_LAUNCH", "", ((in.swiggy.android.blpathways.b) aVar.get()).e(), ((in.swiggy.android.blpathways.b) aVar.get()).d(), ((in.swiggy.android.blpathways.b) aVar.get()).f());
                } else {
                    hVar = null;
                }
                in.swiggy.android.tejas.feature.restaurant.model.d dVarA = ((in.swiggy.android.discovery.utils.j) lazy.getF87262a()).a(false, true, hVar);
                fVar.f43141d = in.swiggy.android.discovery.utils.j.o;
                in.swiggy.android.discovery.utils.j jVar = (in.swiggy.android.discovery.utils.j) lazy.getF87262a();
                in.swiggy.koordinates.core.e eVar = this.f43067d;
                double d2 = eVar.f85061a;
                i3 = 1;
                double d3 = eVar.b;
                boolean zB = dVar.f43130e.b();
                boolean z3 = !dVar.f43131f.e();
                boolean zU = ((in.swiggy.android.discovery.datamanager.c) bVar2).u();
                String str = this.f43068e ? "enabled" : "disabled";
                in.swiggy.android.discovery.utils.i iVarA = dVar.f43133h.a();
                if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) iVarA.f43191d.get())).a())) {
                    z = true;
                } else if (iVarA.a()) {
                    z = false;
                } else {
                    ((Boolean) iVarA.f43195h.getF87262a()).booleanValue();
                    z = true;
                }
                boolean zT = ((in.swiggy.android.discovery.datamanager.c) bVar2).t();
                jVar.getClass();
                in.swiggy.android.tejas.feature.home.model.configs.b bVar3 = new in.swiggy.android.tejas.feature.home.model.configs.b(d2, d3, dVarA, j3, zB, z, z3, this.f43069f, zU, str, true, zT, null);
                j2 = j3;
                w.e("DISCOVERY_CACHING", "food api call triggered: " + System.currentTimeMillis());
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.f(true);
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.p("preload");
                in.swiggy.android.tejas.feature.discovery.food.d dVarS4 = dVar.S3();
                this.b = null;
                this.f43070g = bVar3;
                this.f43071h = i2;
                this.f43072i = j2;
                this.f43073j = zA;
                this.f43065a = 2;
                objC = dVarS4.c(bVar3, this);
                if (objC != coroutineSingletons) {
                    bVar = bVar3;
                    z2 = zA;
                    kotlinx.coroutines.flow.n nVar2 = new kotlinx.coroutines.flow.n(new kotlinx.coroutines.flow.n(kotlinx.coroutines.flow.i.n((kotlinx.coroutines.flow.g) objC, in.swiggy.android.commons.utils.f.b().R0()), new FoodDiscoveryCacheManager$cacheFoodResponse$1$1(dVar, null), 0), new FoodDiscoveryCacheManager$cacheFoodResponse$1$2(dVar, null), i3);
                    FoodDiscoveryCacheManager$cacheFoodResponse$1$3 foodDiscoveryCacheManager$cacheFoodResponse$1$4 = new FoodDiscoveryCacheManager$cacheFoodResponse$1$3(bVar, dVar, null);
                    this.b = null;
                    this.f43070g = null;
                    this.f43071h = i2;
                    this.f43072i = j2;
                    this.f43073j = z2;
                    this.f43065a = 3;
                }
                return coroutineSingletons;
            }
        } catch (Exception unused) {
            dVar.S3().b(false);
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.INSTANCE.getClass();
            in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.e.f(false);
        }
        return Unit.f87273a;
    }
}
