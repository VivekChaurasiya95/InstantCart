package in.swiggy.android.discovery.usecases;

import android.animation.ValueAnimator;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.ViewModelKt;
import com.payu.threeDS2.constants.LoggingConstants;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.instamart.utils.InstamartCacheMissReason;
import in.swiggy.android.instamart.utils.InstamartPrecacheTriggerStatus;
import in.swiggy.android.mndutils.navigation.s3;
import in.swiggy.android.tejas.commons.cache.CacheEvaluateResponseInfo;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1", f = "DiscoveryListingUseCase.kt", l = {167}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42672a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o0 f42673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.tejas.f f42674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ApiSource f42675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f42676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f42677g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InstamartCacheMissReason f42678h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InstamartPrecacheTriggerStatus f42679i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ String f42680j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(kotlin.coroutines.d dVar, o0 o0Var, in.swiggy.android.tejas.f fVar, ApiSource apiSource, int i2, Ref$BooleanRef ref$BooleanRef, InstamartCacheMissReason instamartCacheMissReason, InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus, String str) {
        super(2, dVar);
        this.f42673c = o0Var;
        this.f42674d = fVar;
        this.f42675e = apiSource;
        this.f42676f = i2;
        this.f42677g = ref$BooleanRef;
        this.f42678h = instamartCacheMissReason;
        this.f42679i = instamartPrecacheTriggerStatus;
        this.f42680j = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1 discoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1 = new DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(dVar, this.f42673c, this.f42674d, this.f42675e, this.f42676f, this.f42677g, this.f42678h, this.f42679i, this.f42680j);
        discoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1.b = obj;
        return discoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:107:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:136:0x024c  */
    /* JADX WARN: Code duplicated, block: B:139:0x0251  */
    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x0105  */
    /* JADX WARN: Code duplicated, block: B:67:0x0114  */
    /* JADX WARN: Code duplicated, block: B:69:0x0117  */
    /* JADX WARN: Code duplicated, block: B:71:0x011d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0127  */
    /* JADX WARN: Code duplicated, block: B:76:0x012b  */
    /* JADX WARN: Code duplicated, block: B:78:0x012f  */
    /* JADX WARN: Code duplicated, block: B:85:0x0143  */
    /* JADX WARN: Code duplicated, block: B:90:0x0154  */
    /* JADX WARN: Code duplicated, block: B:92:0x015a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0180  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        in.swiggy.android.tejas.f fVar;
        o0 o0Var;
        kotlinx.coroutines.u1 u1Var;
        o0 o0Var2;
        boolean z;
        o0 o0Var3;
        kotlinx.coroutines.u1 u1Var2;
        in.swiggy.android.mndutils.litemode.e eVar;
        in.swiggy.android.mndutils.litemode.e eVar2;
        in.swiggy.android.mndutils.litemode.e eVar3;
        int i2;
        ObservableInt observableInt;
        ValueAnimator valueAnimator;
        boolean z2;
        in.swiggy.android.discovery.pageviewmodels.k kVar;
        in.swiggy.android.locationhalfcard.handler.c cVar;
        String str;
        Long lJ;
        boolean z3;
        ApiSource apiSource;
        in.swiggy.android.mndutils.litemode.a aVar = in.swiggy.android.mndutils.litemode.a.f57155a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.f42672a;
        if (i3 == 0) {
            kotlin.l.b(obj);
            this.f42673c.h4().f(this.f42673c.r.c());
            if (in.swiggy.android.dish.dishviewmodels.s.H(this.f42673c.f42908d) && ((in.swiggy.android.discovery.datamanager.c) this.f42673c.v4()).s("dineoutLiteEnabled") && in.swiggy.android.mndutils.litemode.a.b && !in.swiggy.android.mndutils.litemode.a.f57157d) {
                in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) this.f42673c.r4().get())).f85010f.getValue()).b;
                if (in.swiggy.android.mndutils.litemode.a.f57161h || (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) || (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.p) || !(this.f42674d instanceof in.swiggy.android.tejas.h)) {
                    fVar = this.f42674d;
                    if (fVar instanceof in.swiggy.android.tejas.g) {
                        o0Var2 = this.f42673c;
                        in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                        if (in.swiggy.android.dish.dishviewmodels.s.H(o0Var2.f42908d)) {
                            in.swiggy.koordinates.compass.core.dataModels.q qVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) o0Var2.r4().get())).f85010f.getValue()).b;
                            if (in.swiggy.android.mndutils.litemode.a.f57161h) {
                                z = false;
                            } else {
                                z = false;
                            }
                        } else {
                            z = false;
                        }
                        if (z) {
                            o0Var3 = this.f42673c;
                            if (o0Var3.J2 < 3) {
                                aVar.f();
                                if (in.swiggy.android.mndutils.litemode.a.d()) {
                                    eVar2 = in.swiggy.android.mndutils.litemode.a.f57159f;
                                    if (eVar2 != null) {
                                        valueAnimator = eVar2.f57175m;
                                        if (valueAnimator != null) {
                                            valueAnimator.cancel();
                                        }
                                        eVar2.f57175m = null;
                                        eVar2.r = false;
                                    }
                                    int i4 = in.swiggy.android.mndutils.litemode.a.f57160g;
                                    eVar3 = in.swiggy.android.mndutils.litemode.a.f57159f;
                                    if (eVar3 != null) {
                                        i2 = in.swiggy.android.mndutils.litemode.a.f57160g;
                                    } else {
                                        i2 = in.swiggy.android.mndutils.litemode.a.f57160g;
                                    }
                                    in.swiggy.android.mndutils.litemode.a.f57160g = Math.max(i4, i2);
                                    in.swiggy.android.mndutils.litemode.a.f57156c = false;
                                }
                                if (in.swiggy.android.mndutils.litemode.a.d()) {
                                    in.swiggy.android.mndutils.litemode.a.f57156c = true;
                                    eVar = in.swiggy.android.mndutils.litemode.a.f57159f;
                                    if (eVar != null) {
                                        eVar.U3(new in.swiggy.android.mndutils.litemode.b(eVar, in.swiggy.android.mndutils.litemode.a.f57160g, 0));
                                    }
                                }
                                o0Var3.x2 = false;
                                o0Var3.g3.f(true);
                                o0Var3.A.setValue(new in.swiggy.android.commons.utils.l(s3.f57379a));
                                o0Var3.J2++;
                                u1Var2 = o0Var3.K2;
                                if (u1Var2 != null) {
                                    u1Var2.e(null);
                                }
                                o0Var3.K2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(o0Var3), null, null, new DiscoveryListingUseCase$scheduleLiteModeHomeRetry$1(o0Var3, null), 3);
                            }
                        }
                    }
                    if (this.f42674d instanceof in.swiggy.android.tejas.g) {
                        o0Var = this.f42673c;
                        if (o0Var.J2 >= 3) {
                            u1Var = o0Var.K2;
                            if (u1Var != null) {
                                u1Var.e(null);
                            }
                            o0 o0Var4 = this.f42673c;
                            o0Var4.K2 = null;
                            o0Var4.J2 = 0;
                            aVar.c();
                        }
                    }
                } else {
                    kotlinx.coroutines.u1 u1Var3 = this.f42673c.K2;
                    if (u1Var3 != null) {
                        u1Var3.e(null);
                    }
                    o0 o0Var5 = this.f42673c;
                    o0Var5.K2 = null;
                    o0Var5.J2 = 0;
                    this.b = null;
                    this.f42672a = 1;
                    if (aVar.b(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                fVar = this.f42674d;
                if (fVar instanceof in.swiggy.android.tejas.g) {
                    o0Var2 = this.f42673c;
                    in.swiggy.android.tejas.g gVar2 = (in.swiggy.android.tejas.g) fVar;
                    if (in.swiggy.android.dish.dishviewmodels.s.H(o0Var2.f42908d) && ((in.swiggy.android.discovery.datamanager.c) o0Var2.v4()).s("dineoutLiteEnabled") && o0Var2.y2 && !in.swiggy.android.mndutils.litemode.a.f57157d) {
                        in.swiggy.koordinates.compass.core.dataModels.q qVar3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) o0Var2.r4().get())).f85010f.getValue()).b;
                        if (in.swiggy.android.mndutils.litemode.a.f57161h || (qVar3 instanceof in.swiggy.koordinates.compass.core.dataModels.l) || (qVar3 instanceof in.swiggy.koordinates.compass.core.dataModels.p)) {
                            z = false;
                        } else {
                            in.swiggy.android.tejas.commons.error.s sVarA = gVar2.a();
                            if (sVarA instanceof in.swiggy.android.tejas.commons.error.l) {
                                z = true;
                            } else {
                                if (sVarA instanceof in.swiggy.android.tejas.commons.error.r) {
                                    Throwable thA = ((in.swiggy.android.tejas.commons.error.r) sVarA).a();
                                    if (thA != null && !(thA instanceof CancellationException) && (thA instanceof IOException)) {
                                        z = true;
                                    }
                                } else if (sVarA instanceof in.swiggy.android.tejas.commons.error.q) {
                                    z = ((in.swiggy.android.tejas.commons.error.q) sVarA).b() instanceof IOException;
                                }
                                z = false;
                            }
                        }
                    } else {
                        z = false;
                    }
                    if (z) {
                        o0Var3 = this.f42673c;
                        if (o0Var3.J2 < 3) {
                            aVar.f();
                            if (in.swiggy.android.mndutils.litemode.a.d()) {
                                eVar2 = in.swiggy.android.mndutils.litemode.a.f57159f;
                                if (eVar2 != null) {
                                    valueAnimator = eVar2.f57175m;
                                    if (valueAnimator != null) {
                                        valueAnimator.cancel();
                                    }
                                    eVar2.f57175m = null;
                                    eVar2.r = false;
                                }
                                int i5 = in.swiggy.android.mndutils.litemode.a.f57160g;
                                eVar3 = in.swiggy.android.mndutils.litemode.a.f57159f;
                                if (eVar3 != null || (observableInt = eVar3.f57168f) == null) {
                                    i2 = in.swiggy.android.mndutils.litemode.a.f57160g;
                                } else {
                                    i2 = observableInt.b;
                                }
                                in.swiggy.android.mndutils.litemode.a.f57160g = Math.max(i5, i2);
                                in.swiggy.android.mndutils.litemode.a.f57156c = false;
                            }
                            if (in.swiggy.android.mndutils.litemode.a.d()) {
                                in.swiggy.android.mndutils.litemode.a.f57156c = true;
                                eVar = in.swiggy.android.mndutils.litemode.a.f57159f;
                                if (eVar != null) {
                                    eVar.U3(new in.swiggy.android.mndutils.litemode.b(eVar, in.swiggy.android.mndutils.litemode.a.f57160g, 0));
                                }
                            }
                            o0Var3.x2 = false;
                            o0Var3.g3.f(true);
                            o0Var3.A.setValue(new in.swiggy.android.commons.utils.l(s3.f57379a));
                            o0Var3.J2++;
                            u1Var2 = o0Var3.K2;
                            if (u1Var2 != null) {
                                u1Var2.e(null);
                            }
                            o0Var3.K2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(o0Var3), null, null, new DiscoveryListingUseCase$scheduleLiteModeHomeRetry$1(o0Var3, null), 3);
                        }
                    }
                }
                if ((this.f42674d instanceof in.swiggy.android.tejas.g) && in.swiggy.android.dish.dishviewmodels.s.H(this.f42673c.f42908d) && in.swiggy.android.mndutils.litemode.a.d()) {
                    o0Var = this.f42673c;
                    if (o0Var.J2 >= 3) {
                        u1Var = o0Var.K2;
                        if (u1Var != null) {
                            u1Var.e(null);
                        }
                        o0 o0Var6 = this.f42673c;
                        o0Var6.K2 = null;
                        o0Var6.J2 = 0;
                        aVar.c();
                    }
                }
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        o0 o0Var7 = this.f42673c;
        AtomicBoolean atomicBoolean = o0.T4;
        o0Var7.n3.f(o0Var7.l5());
        o0 o0Var8 = this.f42673c;
        o0Var8.x2 = false;
        boolean z4 = in.swiggy.android.dish.dishviewmodels.s.H(o0Var8.f42908d) && (apiSource = this.f42675e) != ApiSource.Filters && apiSource != ApiSource.SilentRefresh && (this.f42674d instanceof in.swiggy.android.tejas.h);
        o0 o0Var9 = this.f42673c;
        boolean z5 = o0Var9.y2;
        if (z4) {
            y0 y0Var = o0Var9.f42909e;
            if (y0Var != null) {
                List listF = ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) this.f42674d).c()).f();
                String strH = ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) this.f42674d).c()).h();
                ApiSource apiSource2 = this.f42675e;
                in.swiggy.android.discovery.pageviewmodels.k kVar2 = (in.swiggy.android.discovery.pageviewmodels.k) y0Var;
                apiSource2.getClass();
                if ((in.swiggy.android.dish.dishviewmodels.s.H(kVar2.f42242d) && kVar2.d5() && apiSource2 != ApiSource.SilentRefresh && kVar2.x4().n(listF, strH, kVar2.O5(), z5, in.swiggy.android.menu.header.s.x(apiSource2), new in.swiggy.android.discovery.pageviewmodels.e(kVar2, 10))) ? z5 : false) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            if (z3) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        boolean z6 = z2 && z5;
        dagger.a aVar2 = this.f42673c.F;
        if (aVar2 == null) {
            Intrinsics.l("interactivityTimeLogger");
            throw null;
        }
        ((in.swiggy.android.feature.launch.b) aVar2.get()).a(this.f42673c.z4());
        o0 o0Var10 = this.f42673c;
        if (z6) {
            o0Var10.h3 = true;
            o0Var10.s3.f(true);
            o0Var10.i3.f(true);
            o0Var10.w5(-1);
            y0 y0Var2 = this.f42673c.f42909e;
            if (y0Var2 != null && (cVar = (kVar = (in.swiggy.android.discovery.pageviewmodels.k) y0Var2).a4) != null) {
                if (cVar.t || cVar.s) {
                    kVar.A5();
                }
            }
        } else {
            o0Var10.z5();
        }
        o0 o0Var11 = this.f42673c;
        o0Var11.f42908d.f42944k = true;
        in.swiggy.android.tejas.f fVar2 = this.f42674d;
        if (fVar2 instanceof in.swiggy.android.tejas.h) {
            lJ = ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar2).c()).j();
            this.f42673c.W4((in.swiggy.android.tejas.h) this.f42674d, this.f42676f, this.f42675e);
            o0 o0Var12 = this.f42673c;
            boolean z7 = this.f42677g.f87424a;
            InstamartCacheMissReason instamartCacheMissReason = this.f42678h;
            InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus = this.f42679i;
            str = "success";
            if (o0Var12.h5() && com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) o0Var12.Z3().get())).a()) && o0.T4.compareAndSet(false, true)) {
                in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
                Pair pair = new Pair("im_cache_used", Boolean.valueOf(z7));
                Pair pair2 = new Pair("status", "success");
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                in.swiggy.android.perfmetrics.h.c("im_icon_to_home_rendered", kotlin.collections.p0.i(pair, pair2, new Pair("cache_call_triggered_type", in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.h()), new Pair("precache_enabled", Boolean.valueOf(in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.k())), new Pair("im_cache_miss_reason", instamartCacheMissReason.name()), new Pair("im_precache_trigger_status", instamartPrecacheTriggerStatus.name())));
            }
        } else {
            if (fVar2 instanceof in.swiggy.android.tejas.g) {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(o0Var11), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$handleFailureResponse$$inlined$uiScope$1(null, o0Var11, (in.swiggy.android.tejas.g) fVar2, this.f42675e), 2);
                this.f42673c.I2 = true;
            }
            str = LoggingConstants.FAILURE;
            lJ = null;
        }
        o0 o0Var13 = this.f42673c;
        CacheEvaluateResponseInfo cacheEvaluateResponseInfoA4 = o0Var13.a4();
        if (cacheEvaluateResponseInfoA4 != null && cacheEvaluateResponseInfoA4.getEnableCaching() && cacheEvaluateResponseInfoA4.getPerformRemoteCaching() && cacheEvaluateResponseInfoA4.getByteArray() != null) {
            kotlinx.coroutines.d0 d0Var = o0Var13.p;
            kotlinx.coroutines.scheduling.e eVar4 = kotlinx.coroutines.o0.f88175a;
            kotlinx.coroutines.n.w(d0Var, kotlinx.coroutines.scheduling.d.f88225a, null, new DiscoveryListingUseCase$checkForCachedResponse$1$1(o0Var13, cacheEvaluateResponseInfoA4, lJ, null), 2);
        }
        if (!this.f42673c.X3) {
            in.swiggy.android.commoninterfaces.e eVar5 = in.swiggy.android.discovery.utils.o.f43217a;
            in.swiggy.android.discovery.utils.o.c(this.f42680j, "ListingUCToEndTrace");
        }
        o0 o0Var14 = this.f42673c;
        boolean z8 = this.f42677g.f87424a;
        q qVar4 = o0Var14.f42908d;
        if (!o0Var14.X3) {
            o0Var14.X3 = true;
            String strE = qVar4.e();
            if (StringsKt.T(strE)) {
                strE = "-";
            }
            HashMap mapE = kotlin.collections.p0.e(new Pair("status", str), new Pair("collid", strE));
            String strConcat = "discovery-fragment-".concat(qVar4.s());
            if (qVar4.s().equals("store-menu-instamart")) {
                mapE.put("im_cache_used", Boolean.valueOf(o0Var14.u2));
            }
            if (in.swiggy.android.dish.dishviewmodels.s.R(qVar4)) {
                Boolean bool = (Boolean) o0Var14.K3.getF87262a();
                bool.getClass();
                mapE.put("im_gd_enabled", bool);
            }
            if (com.bumptech.glide.d.Z(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) o0Var14.Z3().get())).a()) && in.swiggy.android.dish.dishviewmodels.s.H(qVar4)) {
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                mapE.put("cache_call_triggered_type", in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.d());
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d dVarE = in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.e();
                mapE.put("precache_enabled", Boolean.valueOf(dVarE != null ? dVarE.getDineoutShellEarlyFetchEnable() : false));
            } else if (in.swiggy.android.dish.dishviewmodels.s.H(qVar4)) {
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                mapE.put("cache_call_triggered_type", in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.d());
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d dVarE2 = in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.e();
                mapE.put("precache_enabled", Boolean.valueOf(dVarE2 != null ? dVarE2.getDineoutEarlyFetchEnable() : false));
            }
            if (in.swiggy.android.dish.dishviewmodels.s.K(qVar4)) {
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                mapE.put("cache_call_triggered_type", in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.g());
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.d dVarE3 = in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.e();
                mapE.put("precache_enabled", Boolean.valueOf(dVarE3 != null ? dVarE3.getGiftingEarlyFetchEnable() : false));
            }
            if (in.swiggy.android.dish.dishviewmodels.s.O(qVar4)) {
                in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.INSTANCE.getClass();
                mapE.put("cache_call_triggered_type", in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.h());
                mapE.put("precache_enabled", Boolean.valueOf(in.swiggy.android.tejas.feature.discovery.pageskeleton.usecase.c.k()));
            }
            mapE.put("used_cached_response", Boolean.valueOf(z8));
            mapE.put("is_external_flow", Boolean.valueOf(in.swiggy.android.widget.list.label.di.a.f74606a));
            in.swiggy.android.perfmetrics.b bVar2 = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f(strConcat, (Map) mapE, false));
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.e(qVar4.s(), o0Var14.F4().f64512d));
            if (qVar4.k() == DiscoveryType.LANDING) {
                in.swiggy.android.perfmetrics.h.c("event-time-to-interactive", kotlin.collections.p0.e(new Pair("screen_name", strConcat)));
            }
        }
        o0 o0Var15 = this.f42673c;
        if (o0Var15.r.u) {
            o0Var15.H4.invoke(new Integer(0), new Integer(this.f42673c.r.n.b));
            this.f42673c.r.u = false;
        }
        return Unit.f87273a;
    }
}
