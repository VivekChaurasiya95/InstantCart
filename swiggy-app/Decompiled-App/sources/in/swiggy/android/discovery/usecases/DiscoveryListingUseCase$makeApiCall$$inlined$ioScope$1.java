package in.swiggy.android.discovery.usecases;

import android.os.SystemClock;
import androidx.lifecycle.ViewModelKt;
import com.google.mlkit.common.MlKitException;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.instamart.utils.InstamartCacheMissReason;
import in.swiggy.android.instamart.utils.InstamartPrecacheTriggerStatus;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.usecases.DiscoveryListingUseCase$makeApiCall$$inlined$ioScope$1", f = "DiscoveryListingUseCase.kt", l = {163, 164, 179, 183, MlKitException.CODE_SCANNER_CANCELLED, 224, 228}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
public final class DiscoveryListingUseCase$makeApiCall$$inlined$ioScope$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f42660a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o0 f42661c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ApiSource f42662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f42663e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f42664f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.discovery.utils.cache.viewmodel.c f42665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.discovery.utils.cache.viewmodel.c f42666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Ref$BooleanRef f42667i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InstamartCacheMissReason f42668j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public InstamartPrecacheTriggerStatus f42669k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.tejas.f f42670l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f42671m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoveryListingUseCase$makeApiCall$$inlined$ioScope$1(kotlin.coroutines.d dVar, o0 o0Var, ApiSource apiSource, int i2) {
        super(2, dVar);
        this.f42661c = o0Var;
        this.f42662d = apiSource;
        this.f42663e = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DiscoveryListingUseCase$makeApiCall$$inlined$ioScope$1 discoveryListingUseCase$makeApiCall$$inlined$ioScope$1 = new DiscoveryListingUseCase$makeApiCall$$inlined$ioScope$1(dVar, this.f42661c, this.f42662d, this.f42663e);
        discoveryListingUseCase$makeApiCall$$inlined$ioScope$1.b = obj;
        return discoveryListingUseCase$makeApiCall$$inlined$ioScope$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DiscoveryListingUseCase$makeApiCall$$inlined$ioScope$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0260  */
    /* JADX WARN: Code duplicated, block: B:106:0x028b  */
    /* JADX WARN: Code duplicated, block: B:109:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:110:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:113:0x0332  */
    /* JADX WARN: Code duplicated, block: B:114:0x0334 A[Catch: all -> 0x0049, PHI: r2 r3 r4 r5
  0x0334: PHI (r2v18 int) = (r2v11 int), (r2v19 int) binds: [B:112:0x0330, B:10:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0334: PHI (r3v54 java.lang.Object) = (r3v35 java.lang.Object), (r3v56 java.lang.Object) binds: [B:112:0x0330, B:10:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0334: PHI (r4v20 kotlin.jvm.internal.Ref$BooleanRef) = (r4v12 kotlin.jvm.internal.Ref$BooleanRef), (r4v21 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:112:0x0330, B:10:0x0045] A[DONT_GENERATE, DONT_INLINE]
  0x0334: PHI (r5v21 ??) = (r5v29 ??), (r5v30 ??) binds: [B:112:0x0330, B:10:0x0045] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0049, blocks: (B:9:0x0042, B:114:0x0334, B:107:0x029a, B:111:0x02f0), top: B:140:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:118:0x034f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0377  */
    /* JADX WARN: Code duplicated, block: B:124:0x0393  */
    /* JADX WARN: Code duplicated, block: B:133:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:135:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:143:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0148 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00d1 A[PHI: r2 r7 r8 r9
  0x00d1: PHI (r2v9 int) = (r2v7 int), (r2v10 int) binds: [B:25:0x00cd, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x00d1: PHI (r7v11 in.swiggy.android.discovery.utils.cache.viewmodel.c) = (r7v8 in.swiggy.android.discovery.utils.cache.viewmodel.c), (r7v13 in.swiggy.android.discovery.utils.cache.viewmodel.c) binds: [B:25:0x00cd, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x00d1: PHI (r8v3 java.lang.String) = (r8v21 java.lang.String), (r8v22 java.lang.String) binds: [B:25:0x00cd, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]
  0x00d1: PHI (r9v2 java.lang.Object) = (r9v1 java.lang.Object), (r9v4 java.lang.Object) binds: [B:25:0x00cd, B:15:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x00de  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:34:0x0103  */
    /* JADX WARN: Code duplicated, block: B:36:0x0111  */
    /* JADX WARN: Code duplicated, block: B:38:0x011f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0122  */
    /* JADX WARN: Code duplicated, block: B:42:0x012c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0131  */
    /* JADX WARN: Code duplicated, block: B:47:0x0145  */
    /* JADX WARN: Code duplicated, block: B:53:0x0168  */
    /* JADX WARN: Code duplicated, block: B:54:0x016d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0177  */
    /* JADX WARN: Code duplicated, block: B:68:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:75:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x0208  */
    /* JADX WARN: Code duplicated, block: B:91:0x022c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0234  */
    /* JADX WARN: Code duplicated, block: B:95:0x0238  */
    /* JADX WARN: Code duplicated, block: B:96:0x0240  */
    /* JADX WARN: Code duplicated, block: B:98:0x0245  */
    /* JADX WARN: Code duplicated, block: B:99:0x024c  */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0222, code lost:
    
        if (r3 == r0) goto L132;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r27v0 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r6v61 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objR3;
        String str;
        int i2;
        in.swiggy.android.discovery.utils.cache.viewmodel.c cVar;
        Object objS3;
        String str2;
        in.swiggy.android.discovery.utils.cache.viewmodel.c cVar2;
        Ref$BooleanRef ref$BooleanRef;
        o0 o0Var;
        boolean z;
        in.swiggy.android.tejas.f fVarA;
        ?? r6;
        o0 o0Var2;
        Object objD;
        String str3;
        Ref$BooleanRef ref$BooleanRef2;
        in.swiggy.android.discovery.utils.cache.viewmodel.c cVar3;
        in.swiggy.android.discovery.utils.cache.viewmodel.c cVar4;
        in.swiggy.android.tejas.f fVar;
        String strI;
        dagger.a aVar;
        ArrayList arrayList;
        in.swiggy.android.tejas.f fVar2;
        BottomBarInfo bottomBarInfo;
        Object blIdentifier;
        boolean z2;
        BottomBarInfo bottomBarInfo2;
        in.swiggy.android.deeplink.interfaces.b bVar;
        String link;
        String str4;
        String strE;
        String str5;
        o0 o0Var3;
        IFeatureFlags iFeatureFlags;
        IFeatureFlags iFeatureFlags2;
        o0 o0Var4;
        in.swiggy.android.tejas.feature.search.request.srp.d dVar;
        in.swiggy.android.tejas.feature.search.request.srp.d dVar2;
        Object objU3;
        Long l2;
        dagger.a aVar2;
        Object objB;
        String str6;
        ?? r8;
        InstamartCacheMissReason instamartCacheMissReason;
        InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus;
        in.swiggy.android.tejas.f fVar3;
        InstamartCacheMissReason instamartCacheMissReason2;
        InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus2;
        ?? r27;
        Ref$BooleanRef ref$BooleanRef3;
        Object objW;
        InstamartCacheMissReason instamartCacheMissReason3;
        int i3;
        InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus3;
        Ref$BooleanRef ref$BooleanRef4;
        ?? r5;
        in.swiggy.android.tejas.f fVar4;
        ?? r9;
        in.swiggy.android.tejas.f fVar5;
        in.swiggy.android.tejas.f fVar6;
        InstamartCacheMissReason instamartCacheMissReason4;
        ?? r7;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        boolean z3 = false;
        ?? r10 = 1;
        boolean z4 = true;
        in.swiggy.android.tejas.f fVar7 = null;
        in.swiggy.android.tejas.f fVar8 = null;
        try {
            switch (this.f42660a) {
                case 0:
                    kotlin.l.b(obj);
                    LinkedHashMap linkedHashMap = in.swiggy.android.perfmetrics.utils.a.f62144a;
                    String strConcat = "discovery-fragment-".concat(this.f42661c.f42908d.s());
                    if (!this.f42661c.X3) {
                        in.swiggy.android.discovery.utils.o.c(strConcat, "FragmentToListingUC");
                        in.swiggy.android.discovery.utils.o.d(strConcat, "ListingUCToEndTrace");
                    }
                    o0 o0Var5 = this.f42661c;
                    this.b = null;
                    this.f42664f = strConcat;
                    this.f42671m = 0;
                    this.f42660a = 1;
                    objR3 = o0.R3(o0Var5, this);
                    if (objR3 != coroutineSingletons) {
                        str = strConcat;
                        i2 = 0;
                        cVar = (in.swiggy.android.discovery.utils.cache.viewmodel.c) objR3;
                        o0 o0Var6 = this.f42661c;
                        this.b = null;
                        this.f42664f = str;
                        this.f42665g = cVar;
                        this.f42671m = i2;
                        this.f42660a = 2;
                        objS3 = o0.S3(o0Var6, this);
                        str2 = str;
                        if (objS3 != coroutineSingletons) {
                            cVar2 = (in.swiggy.android.discovery.utils.cache.viewmodel.c) objS3;
                            ref$BooleanRef = new Ref$BooleanRef();
                            o0Var = this.f42661c;
                            if (o0Var.y2) {
                                strI = o0Var.f42908d.i();
                                aVar = o0Var.j2;
                                if (aVar == null) {
                                    Intrinsics.l("dynamicBottomBarHelper");
                                    throw null;
                                }
                                List listB = ((in.swiggy.android.apputils.bottombar.d) aVar.get()).b();
                                arrayList = new ArrayList();
                                for (Object obj2 : listB) {
                                    z2 = z3;
                                    bottomBarInfo2 = (BottomBarInfo) obj2;
                                    bVar = o0Var.k2;
                                    if (bVar == null) {
                                        ?? r17 = fVar8;
                                        Intrinsics.l("deeplinkPreProcessor");
                                        throw r17;
                                    }
                                    link = bottomBarInfo2.getCta().getLink();
                                    boolean z5 = z4;
                                    if (link == null) {
                                        str4 = "";
                                    } else {
                                        str4 = link;
                                    }
                                    strE = ((in.swiggy.android.deeplinks.a) bVar).e(str4);
                                    if (strI == null) {
                                        str5 = "";
                                    } else {
                                        str5 = strI;
                                    }
                                    in.swiggy.android.tejas.f fVar9 = fVar8;
                                    o0Var3 = o0Var;
                                    if (in.swiggy.android.widget.grid.meals.view.di.a.r(strE, str5, o0Var.f42911g, o0Var.v4(), o0Var3.Z3())) {
                                        arrayList.add(obj2);
                                    }
                                    z3 = z2;
                                    fVar8 = fVar9;
                                    o0Var = o0Var3;
                                    z4 = z5;
                                }
                                boolean z6 = z3;
                                z = z4;
                                fVar2 = fVar8;
                                bottomBarInfo = (BottomBarInfo) CollectionsKt.firstOrNull(arrayList);
                                if (bottomBarInfo != null) {
                                    blIdentifier = bottomBarInfo.getBlIdentifier();
                                } else {
                                    blIdentifier = fVar2;
                                }
                                if (Intrinsics.e(blIdentifier, in.swiggy.android.apputils.discovery.a.f30319c) || !in.swiggy.android.apputils.discovery.a.f30318a || in.swiggy.android.apputils.discovery.a.b == null || in.swiggy.android.apputils.discovery.a.f30320d == null) {
                                    fVar7 = fVar2;
                                } else {
                                    in.swiggy.android.tejas.f fVar10 = in.swiggy.android.apputils.discovery.a.b;
                                    in.swiggy.android.apputils.discovery.a.b = fVar2;
                                    in.swiggy.android.apputils.discovery.a.f30318a = z6;
                                    if (fVar10 == null) {
                                        ?? r11 = fVar2;
                                        fVarA = in.swiggy.android.tejas.f.a.a(in.swiggy.android.tejas.f.Companion, new in.swiggy.android.tejas.commons.error.g(3, 500, r11, r11), r11, 500, 22);
                                        r6 = r11;
                                    } else {
                                        r6 = fVar2;
                                        fVarA = fVar10;
                                    }
                                }
                                o0Var2 = this.f42661c;
                                if (fVarA != null) {
                                    o0Var2.v2 = InstamartCacheMissReason.NONE;
                                    fVar = fVarA;
                                    r8 = str2;
                                    instamartCacheMissReason = this.f42661c.v2;
                                    InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus4 = in.swiggy.android.discovery.utils.cache.j.f43160j;
                                    instamartPrecacheTriggerStatus = in.swiggy.android.discovery.utils.cache.j.f43160j;
                                    if (this.f42661c.F4().f64514f) {
                                        kotlinx.coroutines.t tVar = this.f42661c.F4().f64511c;
                                        this.b = null;
                                        this.f42664f = r8;
                                        this.f42665g = null;
                                        this.f42666h = null;
                                        this.f42667i = ref$BooleanRef;
                                        this.f42668j = instamartCacheMissReason;
                                        this.f42669k = instamartPrecacheTriggerStatus;
                                        this.f42670l = fVar;
                                        this.f42671m = i2;
                                        this.f42660a = 6;
                                        objW = tVar.w(this);
                                        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                        if (objW != coroutineSingletons) {
                                            instamartCacheMissReason3 = instamartCacheMissReason;
                                            i3 = i2;
                                            instamartPrecacheTriggerStatus3 = instamartPrecacheTriggerStatus;
                                            ref$BooleanRef4 = ref$BooleanRef;
                                            fVar5 = fVar;
                                            r9 = r8;
                                            if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f42661c.Z3().get())).a()) || com.facebook.appevents.j.C(Boolean.valueOf(this.f42661c.F4().b())) || com.facebook.appevents.j.C(Boolean.valueOf(this.f42661c.F4().a()))) {
                                                this.b = null;
                                                this.f42664f = r9;
                                                this.f42665g = null;
                                                this.f42666h = null;
                                                this.f42667i = ref$BooleanRef4;
                                                this.f42668j = instamartCacheMissReason3;
                                                this.f42669k = instamartPrecacheTriggerStatus3;
                                                this.f42670l = fVar5;
                                                this.f42671m = i3;
                                                this.f42660a = 7;
                                                if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                                                    fVar6 = fVar5;
                                                    instamartCacheMissReason4 = instamartCacheMissReason3;
                                                    r7 = r9;
                                                    fVar3 = fVar6;
                                                    instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus3;
                                                    instamartCacheMissReason2 = instamartCacheMissReason4;
                                                    ref$BooleanRef3 = ref$BooleanRef4;
                                                    r27 = r7;
                                                }
                                            } else {
                                                instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus3;
                                                fVar3 = fVar5;
                                                ref$BooleanRef3 = ref$BooleanRef4;
                                                instamartCacheMissReason2 = instamartCacheMissReason3;
                                                r27 = r9;
                                            }
                                        }
                                    } else {
                                        fVar3 = fVar;
                                        instamartCacheMissReason2 = instamartCacheMissReason;
                                        instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus;
                                        r27 = r8;
                                        ref$BooleanRef3 = ref$BooleanRef;
                                    }
                                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this.f42661c), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(null, this.f42661c, fVar3, this.f42662d, this.f42663e, ref$BooleanRef3, instamartCacheMissReason2, instamartPrecacheTriggerStatus2, r27), 2);
                                    return Unit.f87273a;
                                }
                                this.b = r6;
                                this.f42664f = str2;
                                this.f42665g = cVar;
                                this.f42666h = cVar2;
                                this.f42667i = ref$BooleanRef;
                                this.f42671m = i2;
                                this.f42660a = 3;
                                if (o0Var2.h5()) {
                                    kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
                                    objD = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new DiscoveryListingUseCase$shouldUseCacheResponse$2(o0Var2, null), this);
                                } else {
                                    objD = Boolean.FALSE;
                                }
                                if (objD != coroutineSingletons) {
                                    str3 = str2;
                                    ref$BooleanRef2 = ref$BooleanRef;
                                    cVar3 = cVar;
                                    cVar4 = cVar2;
                                    if (!((Boolean) objD).booleanValue()) {
                                        if (cVar3 instanceof in.swiggy.android.discovery.utils.cache.viewmodel.b) {
                                            ref$BooleanRef2.f87424a = true;
                                            fVar4 = ((in.swiggy.android.discovery.utils.cache.viewmodel.b) cVar3).f43184a;
                                            r5 = str3;
                                        } else if (cVar4 instanceof in.swiggy.android.discovery.utils.cache.viewmodel.b) {
                                            ref$BooleanRef2.f87424a = true;
                                            fVar4 = ((in.swiggy.android.discovery.utils.cache.viewmodel.b) cVar4).f43184a;
                                            r5 = str3;
                                        } else {
                                            o0 o0Var7 = this.f42661c;
                                            AtomicBoolean atomicBoolean = o0.T4;
                                            LinkedHashMap linkedHashMap2 = in.swiggy.android.perfmetrics.utils.a.f62144a;
                                            iFeatureFlags = o0Var7.f42911g;
                                            iFeatureFlags.getClass();
                                            str3.getClass();
                                            if (in.swiggy.android.perfmetrics.utils.a.c(iFeatureFlags) && (l2 = (Long) in.swiggy.android.perfmetrics.utils.a.b.remove("discovery_onViewCreated_to_landing_request")) != null) {
                                                in.swiggy.android.perfmetrics.utils.a.a(Long.valueOf(SystemClock.uptimeMillis() - l2.longValue()), str3, "discovery_onViewCreated_to_landing_request_ms");
                                            }
                                            iFeatureFlags2 = this.f42661c.f42911g;
                                            iFeatureFlags2.getClass();
                                            if (in.swiggy.android.perfmetrics.utils.a.c(iFeatureFlags2)) {
                                                in.swiggy.android.perfmetrics.utils.a.b.put("discovery_network_request", Long.valueOf(SystemClock.uptimeMillis()));
                                            }
                                            o0 o0Var8 = this.f42661c;
                                            DiscoveryType discoveryTypeK = o0Var8.f42908d.k();
                                            String strE2 = this.f42661c.f42908d.e();
                                            in.swiggy.android.tejas.feature.restaurant.model.d dVarT3 = o0.T3(this.f42661c, this.f42662d);
                                            CollectionType collectionTypeG = this.f42661c.f42908d.g();
                                            LayoutType layoutTypeO = this.f42661c.f42908d.o();
                                            in.swiggy.android.instamart.models.g gVarM = this.f42661c.f42908d.m();
                                            o0Var4 = this.f42661c;
                                            dVar = new in.swiggy.android.tejas.feature.search.request.srp.d(o0Var4.o4().O, o0Var4.o4().S3());
                                            if (o0Var4.f42908d.C()) {
                                                dVar2 = dVar;
                                            } else {
                                                dVar2 = null;
                                            }
                                            in.swiggy.android.discovery.e eVar2 = new in.swiggy.android.discovery.e(discoveryTypeK, strE2, dVarT3, collectionTypeG, layoutTypeO, new in.swiggy.android.instamart.models.g(gVarM.f53993a, gVarM.b, gVarM.f53994c, gVarM.f53995d, gVarM.f53996e, gVarM.f53997f, dVar2), this.f42661c.f42908d.t());
                                            this.b = null;
                                            this.f42664f = str3;
                                            this.f42665g = null;
                                            this.f42666h = null;
                                            this.f42667i = ref$BooleanRef2;
                                            this.f42671m = i2;
                                            this.f42660a = 5;
                                            objU3 = o0.U3(o0Var8, eVar2, this);
                                            r10 = str3;
                                            if (objU3 != coroutineSingletons) {
                                                in.swiggy.android.tejas.f fVar11 = (in.swiggy.android.tejas.f) objU3;
                                                o0.W3(this.f42661c, r10);
                                                fVar4 = fVar11;
                                                r5 = r10;
                                            }
                                        }
                                        ref$BooleanRef = ref$BooleanRef2;
                                        r8 = r5;
                                        fVar = fVar4;
                                        instamartCacheMissReason = this.f42661c.v2;
                                        InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus5 = in.swiggy.android.discovery.utils.cache.j.f43160j;
                                        instamartPrecacheTriggerStatus = in.swiggy.android.discovery.utils.cache.j.f43160j;
                                        if (this.f42661c.F4().f64514f) {
                                            kotlinx.coroutines.t tVar2 = this.f42661c.F4().f64511c;
                                            this.b = null;
                                            this.f42664f = r8;
                                            this.f42665g = null;
                                            this.f42666h = null;
                                            this.f42667i = ref$BooleanRef;
                                            this.f42668j = instamartCacheMissReason;
                                            this.f42669k = instamartPrecacheTriggerStatus;
                                            this.f42670l = fVar;
                                            this.f42671m = i2;
                                            this.f42660a = 6;
                                            objW = tVar2.w(this);
                                            CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                            if (objW != coroutineSingletons) {
                                                instamartCacheMissReason3 = instamartCacheMissReason;
                                                i3 = i2;
                                                instamartPrecacheTriggerStatus3 = instamartPrecacheTriggerStatus;
                                                ref$BooleanRef4 = ref$BooleanRef;
                                                fVar5 = fVar;
                                                r9 = r8;
                                                if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f42661c.Z3().get())).a())) {
                                                }
                                                this.b = null;
                                                this.f42664f = r9;
                                                this.f42665g = null;
                                                this.f42666h = null;
                                                this.f42667i = ref$BooleanRef4;
                                                this.f42668j = instamartCacheMissReason3;
                                                this.f42669k = instamartPrecacheTriggerStatus3;
                                                this.f42670l = fVar5;
                                                this.f42671m = i3;
                                                this.f42660a = 7;
                                                if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                                                    fVar6 = fVar5;
                                                    instamartCacheMissReason4 = instamartCacheMissReason3;
                                                    r7 = r9;
                                                    fVar3 = fVar6;
                                                    instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus3;
                                                    instamartCacheMissReason2 = instamartCacheMissReason4;
                                                    ref$BooleanRef3 = ref$BooleanRef4;
                                                    r27 = r7;
                                                }
                                            }
                                        } else {
                                            fVar3 = fVar;
                                            instamartCacheMissReason2 = instamartCacheMissReason;
                                            instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus;
                                            r27 = r8;
                                            ref$BooleanRef3 = ref$BooleanRef;
                                        }
                                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this.f42661c), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(null, this.f42661c, fVar3, this.f42662d, this.f42663e, ref$BooleanRef3, instamartCacheMissReason2, instamartPrecacheTriggerStatus2, r27), 2);
                                        return Unit.f87273a;
                                    }
                                    o0 o0Var9 = this.f42661c;
                                    AtomicBoolean atomicBoolean2 = o0.T4;
                                    in.swiggy.android.feature.egregiouscart.d.f48648a = z;
                                    boolean z7 = z;
                                    o0Var9.u2 = z7;
                                    ref$BooleanRef2.f87424a = z7;
                                    aVar2 = o0Var9.V1;
                                    if (aVar2 == null) {
                                        Intrinsics.l("instamartNavigationCacheHandler");
                                        throw null;
                                    }
                                    in.swiggy.android.instamart.utils.f fVar12 = (in.swiggy.android.instamart.utils.f) aVar2.get();
                                    this.b = null;
                                    this.f42664f = str3;
                                    this.f42665g = null;
                                    this.f42666h = null;
                                    this.f42667i = ref$BooleanRef2;
                                    this.f42671m = i2;
                                    this.f42660a = 4;
                                    objB = fVar12.b(this);
                                    str6 = str3;
                                }
                            } else {
                                z = true;
                            }
                            fVarA = fVar7;
                            r6 = fVar7;
                            o0Var2 = this.f42661c;
                            if (fVarA != null) {
                                o0Var2.v2 = InstamartCacheMissReason.NONE;
                                fVar = fVarA;
                                r8 = str2;
                                instamartCacheMissReason = this.f42661c.v2;
                                InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus6 = in.swiggy.android.discovery.utils.cache.j.f43160j;
                                instamartPrecacheTriggerStatus = in.swiggy.android.discovery.utils.cache.j.f43160j;
                                if (this.f42661c.F4().f64514f) {
                                    kotlinx.coroutines.t tVar3 = this.f42661c.F4().f64511c;
                                    this.b = null;
                                    this.f42664f = r8;
                                    this.f42665g = null;
                                    this.f42666h = null;
                                    this.f42667i = ref$BooleanRef;
                                    this.f42668j = instamartCacheMissReason;
                                    this.f42669k = instamartPrecacheTriggerStatus;
                                    this.f42670l = fVar;
                                    this.f42671m = i2;
                                    this.f42660a = 6;
                                    objW = tVar3.w(this);
                                    CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                    if (objW != coroutineSingletons) {
                                        instamartCacheMissReason3 = instamartCacheMissReason;
                                        i3 = i2;
                                        instamartPrecacheTriggerStatus3 = instamartPrecacheTriggerStatus;
                                        ref$BooleanRef4 = ref$BooleanRef;
                                        fVar5 = fVar;
                                        r9 = r8;
                                        if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f42661c.Z3().get())).a())) {
                                        }
                                        this.b = null;
                                        this.f42664f = r9;
                                        this.f42665g = null;
                                        this.f42666h = null;
                                        this.f42667i = ref$BooleanRef4;
                                        this.f42668j = instamartCacheMissReason3;
                                        this.f42669k = instamartPrecacheTriggerStatus3;
                                        this.f42670l = fVar5;
                                        this.f42671m = i3;
                                        this.f42660a = 7;
                                        if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                                            fVar6 = fVar5;
                                            instamartCacheMissReason4 = instamartCacheMissReason3;
                                            r7 = r9;
                                            fVar3 = fVar6;
                                            instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus3;
                                            instamartCacheMissReason2 = instamartCacheMissReason4;
                                            ref$BooleanRef3 = ref$BooleanRef4;
                                            r27 = r7;
                                        }
                                    }
                                } else {
                                    fVar3 = fVar;
                                    instamartCacheMissReason2 = instamartCacheMissReason;
                                    instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus;
                                    r27 = r8;
                                    ref$BooleanRef3 = ref$BooleanRef;
                                }
                                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this.f42661c), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(null, this.f42661c, fVar3, this.f42662d, this.f42663e, ref$BooleanRef3, instamartCacheMissReason2, instamartPrecacheTriggerStatus2, r27), 2);
                                return Unit.f87273a;
                            }
                            this.b = r6;
                            this.f42664f = str2;
                            this.f42665g = cVar;
                            this.f42666h = cVar2;
                            this.f42667i = ref$BooleanRef;
                            this.f42671m = i2;
                            this.f42660a = 3;
                            if (o0Var2.h5()) {
                                kotlinx.coroutines.scheduling.e eVar3 = kotlinx.coroutines.o0.f88175a;
                                objD = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new DiscoveryListingUseCase$shouldUseCacheResponse$2(o0Var2, null), this);
                            } else {
                                objD = Boolean.FALSE;
                            }
                            if (objD != coroutineSingletons) {
                                str3 = str2;
                                ref$BooleanRef2 = ref$BooleanRef;
                                cVar3 = cVar;
                                cVar4 = cVar2;
                                if (!((Boolean) objD).booleanValue()) {
                                    if (cVar3 instanceof in.swiggy.android.discovery.utils.cache.viewmodel.b) {
                                        ref$BooleanRef2.f87424a = true;
                                        fVar4 = ((in.swiggy.android.discovery.utils.cache.viewmodel.b) cVar3).f43184a;
                                        r5 = str3;
                                    } else if (cVar4 instanceof in.swiggy.android.discovery.utils.cache.viewmodel.b) {
                                        ref$BooleanRef2.f87424a = true;
                                        fVar4 = ((in.swiggy.android.discovery.utils.cache.viewmodel.b) cVar4).f43184a;
                                        r5 = str3;
                                    } else {
                                        o0 o0Var10 = this.f42661c;
                                        AtomicBoolean atomicBoolean3 = o0.T4;
                                        LinkedHashMap linkedHashMap3 = in.swiggy.android.perfmetrics.utils.a.f62144a;
                                        iFeatureFlags = o0Var10.f42911g;
                                        iFeatureFlags.getClass();
                                        str3.getClass();
                                        if (in.swiggy.android.perfmetrics.utils.a.c(iFeatureFlags)) {
                                            in.swiggy.android.perfmetrics.utils.a.a(Long.valueOf(SystemClock.uptimeMillis() - l2.longValue()), str3, "discovery_onViewCreated_to_landing_request_ms");
                                        }
                                        iFeatureFlags2 = this.f42661c.f42911g;
                                        iFeatureFlags2.getClass();
                                        if (in.swiggy.android.perfmetrics.utils.a.c(iFeatureFlags2)) {
                                            in.swiggy.android.perfmetrics.utils.a.b.put("discovery_network_request", Long.valueOf(SystemClock.uptimeMillis()));
                                        }
                                        o0 o0Var11 = this.f42661c;
                                        DiscoveryType discoveryTypeK2 = o0Var11.f42908d.k();
                                        String strE3 = this.f42661c.f42908d.e();
                                        in.swiggy.android.tejas.feature.restaurant.model.d dVarT4 = o0.T3(this.f42661c, this.f42662d);
                                        CollectionType collectionTypeG2 = this.f42661c.f42908d.g();
                                        LayoutType layoutTypeO2 = this.f42661c.f42908d.o();
                                        in.swiggy.android.instamart.models.g gVarM2 = this.f42661c.f42908d.m();
                                        o0Var4 = this.f42661c;
                                        dVar = new in.swiggy.android.tejas.feature.search.request.srp.d(o0Var4.o4().O, o0Var4.o4().S3());
                                        if (o0Var4.f42908d.C()) {
                                            dVar2 = dVar;
                                        } else {
                                            dVar2 = null;
                                        }
                                        in.swiggy.android.discovery.e eVar4 = new in.swiggy.android.discovery.e(discoveryTypeK2, strE3, dVarT4, collectionTypeG2, layoutTypeO2, new in.swiggy.android.instamart.models.g(gVarM2.f53993a, gVarM2.b, gVarM2.f53994c, gVarM2.f53995d, gVarM2.f53996e, gVarM2.f53997f, dVar2), this.f42661c.f42908d.t());
                                        this.b = null;
                                        this.f42664f = str3;
                                        this.f42665g = null;
                                        this.f42666h = null;
                                        this.f42667i = ref$BooleanRef2;
                                        this.f42671m = i2;
                                        this.f42660a = 5;
                                        objU3 = o0.U3(o0Var11, eVar4, this);
                                        r10 = str3;
                                        if (objU3 != coroutineSingletons) {
                                            in.swiggy.android.tejas.f fVar13 = (in.swiggy.android.tejas.f) objU3;
                                            o0.W3(this.f42661c, r10);
                                            fVar4 = fVar13;
                                            r5 = r10;
                                        }
                                    }
                                    ref$BooleanRef = ref$BooleanRef2;
                                    r8 = r5;
                                    fVar = fVar4;
                                    instamartCacheMissReason = this.f42661c.v2;
                                    InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus7 = in.swiggy.android.discovery.utils.cache.j.f43160j;
                                    instamartPrecacheTriggerStatus = in.swiggy.android.discovery.utils.cache.j.f43160j;
                                    if (this.f42661c.F4().f64514f) {
                                        kotlinx.coroutines.t tVar4 = this.f42661c.F4().f64511c;
                                        this.b = null;
                                        this.f42664f = r8;
                                        this.f42665g = null;
                                        this.f42666h = null;
                                        this.f42667i = ref$BooleanRef;
                                        this.f42668j = instamartCacheMissReason;
                                        this.f42669k = instamartPrecacheTriggerStatus;
                                        this.f42670l = fVar;
                                        this.f42671m = i2;
                                        this.f42660a = 6;
                                        objW = tVar4.w(this);
                                        CoroutineSingletons coroutineSingletons5 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                        if (objW != coroutineSingletons) {
                                            instamartCacheMissReason3 = instamartCacheMissReason;
                                            i3 = i2;
                                            instamartPrecacheTriggerStatus3 = instamartPrecacheTriggerStatus;
                                            ref$BooleanRef4 = ref$BooleanRef;
                                            fVar5 = fVar;
                                            r9 = r8;
                                            if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f42661c.Z3().get())).a())) {
                                            }
                                            this.b = null;
                                            this.f42664f = r9;
                                            this.f42665g = null;
                                            this.f42666h = null;
                                            this.f42667i = ref$BooleanRef4;
                                            this.f42668j = instamartCacheMissReason3;
                                            this.f42669k = instamartPrecacheTriggerStatus3;
                                            this.f42670l = fVar5;
                                            this.f42671m = i3;
                                            this.f42660a = 7;
                                            if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                                                fVar6 = fVar5;
                                                instamartCacheMissReason4 = instamartCacheMissReason3;
                                                r7 = r9;
                                                fVar3 = fVar6;
                                                instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus3;
                                                instamartCacheMissReason2 = instamartCacheMissReason4;
                                                ref$BooleanRef3 = ref$BooleanRef4;
                                                r27 = r7;
                                            }
                                        }
                                    } else {
                                        fVar3 = fVar;
                                        instamartCacheMissReason2 = instamartCacheMissReason;
                                        instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus;
                                        r27 = r8;
                                        ref$BooleanRef3 = ref$BooleanRef;
                                    }
                                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this.f42661c), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(null, this.f42661c, fVar3, this.f42662d, this.f42663e, ref$BooleanRef3, instamartCacheMissReason2, instamartPrecacheTriggerStatus2, r27), 2);
                                    return Unit.f87273a;
                                }
                                o0 o0Var12 = this.f42661c;
                                AtomicBoolean atomicBoolean4 = o0.T4;
                                in.swiggy.android.feature.egregiouscart.d.f48648a = z;
                                boolean z8 = z;
                                o0Var12.u2 = z8;
                                ref$BooleanRef2.f87424a = z8;
                                aVar2 = o0Var12.V1;
                                if (aVar2 == null) {
                                    Intrinsics.l("instamartNavigationCacheHandler");
                                    throw null;
                                }
                                in.swiggy.android.instamart.utils.f fVar14 = (in.swiggy.android.instamart.utils.f) aVar2.get();
                                this.b = null;
                                this.f42664f = str3;
                                this.f42665g = null;
                                this.f42666h = null;
                                this.f42667i = ref$BooleanRef2;
                                this.f42671m = i2;
                                this.f42660a = 4;
                                objB = fVar14.b(this);
                                str6 = str3;
                            }
                        }
                        break;
                    }
                    return coroutineSingletons;
                case 1:
                    i2 = this.f42671m;
                    String str7 = this.f42664f;
                    kotlin.l.b(obj);
                    str = str7;
                    objR3 = obj;
                    cVar = (in.swiggy.android.discovery.utils.cache.viewmodel.c) objR3;
                    o0 o0Var13 = this.f42661c;
                    this.b = null;
                    this.f42664f = str;
                    this.f42665g = cVar;
                    this.f42671m = i2;
                    this.f42660a = 2;
                    objS3 = o0.S3(o0Var13, this);
                    str2 = str;
                    if (objS3 != coroutineSingletons) {
                        cVar2 = (in.swiggy.android.discovery.utils.cache.viewmodel.c) objS3;
                        ref$BooleanRef = new Ref$BooleanRef();
                        o0Var = this.f42661c;
                        if (o0Var.y2) {
                            strI = o0Var.f42908d.i();
                            aVar = o0Var.j2;
                            if (aVar == null) {
                                Intrinsics.l("dynamicBottomBarHelper");
                                throw null;
                            }
                            List listB2 = ((in.swiggy.android.apputils.bottombar.d) aVar.get()).b();
                            arrayList = new ArrayList();
                            while (r14.hasNext()) {
                                z2 = z3;
                                bottomBarInfo2 = (BottomBarInfo) obj2;
                                bVar = o0Var.k2;
                                if (bVar == null) {
                                    ?? r18 = fVar8;
                                    Intrinsics.l("deeplinkPreProcessor");
                                    throw r18;
                                }
                                link = bottomBarInfo2.getCta().getLink();
                                boolean z9 = z4;
                                if (link == null) {
                                    str4 = "";
                                } else {
                                    str4 = link;
                                }
                                strE = ((in.swiggy.android.deeplinks.a) bVar).e(str4);
                                if (strI == null) {
                                    str5 = "";
                                } else {
                                    str5 = strI;
                                }
                                in.swiggy.android.tejas.f fVar15 = fVar8;
                                o0Var3 = o0Var;
                                if (in.swiggy.android.widget.grid.meals.view.di.a.r(strE, str5, o0Var.f42911g, o0Var.v4(), o0Var3.Z3())) {
                                    arrayList.add(obj2);
                                }
                                z3 = z2;
                                fVar8 = fVar15;
                                o0Var = o0Var3;
                                z4 = z9;
                            }
                            boolean z10 = z3;
                            z = z4;
                            fVar2 = fVar8;
                            bottomBarInfo = (BottomBarInfo) CollectionsKt.firstOrNull(arrayList);
                            if (bottomBarInfo != null) {
                                blIdentifier = bottomBarInfo.getBlIdentifier();
                            } else {
                                blIdentifier = fVar2;
                            }
                            if (Intrinsics.e(blIdentifier, in.swiggy.android.apputils.discovery.a.f30319c)) {
                            }
                            fVar7 = fVar2;
                        } else {
                            z = true;
                        }
                        fVarA = fVar7;
                        r6 = fVar7;
                        o0Var2 = this.f42661c;
                        if (fVarA != null) {
                            o0Var2.v2 = InstamartCacheMissReason.NONE;
                            fVar = fVarA;
                            r8 = str2;
                            instamartCacheMissReason = this.f42661c.v2;
                            InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus8 = in.swiggy.android.discovery.utils.cache.j.f43160j;
                            instamartPrecacheTriggerStatus = in.swiggy.android.discovery.utils.cache.j.f43160j;
                            if (this.f42661c.F4().f64514f) {
                                kotlinx.coroutines.t tVar5 = this.f42661c.F4().f64511c;
                                this.b = null;
                                this.f42664f = r8;
                                this.f42665g = null;
                                this.f42666h = null;
                                this.f42667i = ref$BooleanRef;
                                this.f42668j = instamartCacheMissReason;
                                this.f42669k = instamartPrecacheTriggerStatus;
                                this.f42670l = fVar;
                                this.f42671m = i2;
                                this.f42660a = 6;
                                objW = tVar5.w(this);
                                CoroutineSingletons coroutineSingletons6 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (objW != coroutineSingletons) {
                                    instamartCacheMissReason3 = instamartCacheMissReason;
                                    i3 = i2;
                                    instamartPrecacheTriggerStatus3 = instamartPrecacheTriggerStatus;
                                    ref$BooleanRef4 = ref$BooleanRef;
                                    fVar5 = fVar;
                                    r9 = r8;
                                    if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f42661c.Z3().get())).a())) {
                                    }
                                    this.b = null;
                                    this.f42664f = r9;
                                    this.f42665g = null;
                                    this.f42666h = null;
                                    this.f42667i = ref$BooleanRef4;
                                    this.f42668j = instamartCacheMissReason3;
                                    this.f42669k = instamartPrecacheTriggerStatus3;
                                    this.f42670l = fVar5;
                                    this.f42671m = i3;
                                    this.f42660a = 7;
                                    if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                                        fVar6 = fVar5;
                                        instamartCacheMissReason4 = instamartCacheMissReason3;
                                        r7 = r9;
                                        fVar3 = fVar6;
                                        instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus3;
                                        instamartCacheMissReason2 = instamartCacheMissReason4;
                                        ref$BooleanRef3 = ref$BooleanRef4;
                                        r27 = r7;
                                    }
                                }
                                break;
                            } else {
                                fVar3 = fVar;
                                instamartCacheMissReason2 = instamartCacheMissReason;
                                instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus;
                                r27 = r8;
                                ref$BooleanRef3 = ref$BooleanRef;
                            }
                            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this.f42661c), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(null, this.f42661c, fVar3, this.f42662d, this.f42663e, ref$BooleanRef3, instamartCacheMissReason2, instamartPrecacheTriggerStatus2, r27), 2);
                            return Unit.f87273a;
                        }
                        this.b = r6;
                        this.f42664f = str2;
                        this.f42665g = cVar;
                        this.f42666h = cVar2;
                        this.f42667i = ref$BooleanRef;
                        this.f42671m = i2;
                        this.f42660a = 3;
                        if (o0Var2.h5()) {
                            kotlinx.coroutines.scheduling.e eVar5 = kotlinx.coroutines.o0.f88175a;
                            objD = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new DiscoveryListingUseCase$shouldUseCacheResponse$2(o0Var2, null), this);
                        } else {
                            objD = Boolean.FALSE;
                        }
                        if (objD != coroutineSingletons) {
                            str3 = str2;
                            ref$BooleanRef2 = ref$BooleanRef;
                            cVar3 = cVar;
                            cVar4 = cVar2;
                            if (!((Boolean) objD).booleanValue()) {
                                if (cVar3 instanceof in.swiggy.android.discovery.utils.cache.viewmodel.b) {
                                    ref$BooleanRef2.f87424a = true;
                                    fVar4 = ((in.swiggy.android.discovery.utils.cache.viewmodel.b) cVar3).f43184a;
                                    r5 = str3;
                                } else if (cVar4 instanceof in.swiggy.android.discovery.utils.cache.viewmodel.b) {
                                    ref$BooleanRef2.f87424a = true;
                                    fVar4 = ((in.swiggy.android.discovery.utils.cache.viewmodel.b) cVar4).f43184a;
                                    r5 = str3;
                                } else {
                                    o0 o0Var14 = this.f42661c;
                                    AtomicBoolean atomicBoolean5 = o0.T4;
                                    LinkedHashMap linkedHashMap4 = in.swiggy.android.perfmetrics.utils.a.f62144a;
                                    iFeatureFlags = o0Var14.f42911g;
                                    iFeatureFlags.getClass();
                                    str3.getClass();
                                    if (in.swiggy.android.perfmetrics.utils.a.c(iFeatureFlags)) {
                                        in.swiggy.android.perfmetrics.utils.a.a(Long.valueOf(SystemClock.uptimeMillis() - l2.longValue()), str3, "discovery_onViewCreated_to_landing_request_ms");
                                    }
                                    iFeatureFlags2 = this.f42661c.f42911g;
                                    iFeatureFlags2.getClass();
                                    if (in.swiggy.android.perfmetrics.utils.a.c(iFeatureFlags2)) {
                                        in.swiggy.android.perfmetrics.utils.a.b.put("discovery_network_request", Long.valueOf(SystemClock.uptimeMillis()));
                                    }
                                    o0 o0Var15 = this.f42661c;
                                    DiscoveryType discoveryTypeK3 = o0Var15.f42908d.k();
                                    String strE4 = this.f42661c.f42908d.e();
                                    in.swiggy.android.tejas.feature.restaurant.model.d dVarT5 = o0.T3(this.f42661c, this.f42662d);
                                    CollectionType collectionTypeG3 = this.f42661c.f42908d.g();
                                    LayoutType layoutTypeO3 = this.f42661c.f42908d.o();
                                    in.swiggy.android.instamart.models.g gVarM3 = this.f42661c.f42908d.m();
                                    o0Var4 = this.f42661c;
                                    dVar = new in.swiggy.android.tejas.feature.search.request.srp.d(o0Var4.o4().O, o0Var4.o4().S3());
                                    if (o0Var4.f42908d.C()) {
                                        dVar2 = dVar;
                                    } else {
                                        dVar2 = null;
                                    }
                                    in.swiggy.android.discovery.e eVar6 = new in.swiggy.android.discovery.e(discoveryTypeK3, strE4, dVarT5, collectionTypeG3, layoutTypeO3, new in.swiggy.android.instamart.models.g(gVarM3.f53993a, gVarM3.b, gVarM3.f53994c, gVarM3.f53995d, gVarM3.f53996e, gVarM3.f53997f, dVar2), this.f42661c.f42908d.t());
                                    this.b = null;
                                    this.f42664f = str3;
                                    this.f42665g = null;
                                    this.f42666h = null;
                                    this.f42667i = ref$BooleanRef2;
                                    this.f42671m = i2;
                                    this.f42660a = 5;
                                    objU3 = o0.U3(o0Var15, eVar6, this);
                                    r10 = str3;
                                    if (objU3 != coroutineSingletons) {
                                        in.swiggy.android.tejas.f fVar16 = (in.swiggy.android.tejas.f) objU3;
                                        o0.W3(this.f42661c, r10);
                                        fVar4 = fVar16;
                                        r5 = r10;
                                    }
                                }
                                ref$BooleanRef = ref$BooleanRef2;
                                r8 = r5;
                                fVar = fVar4;
                                instamartCacheMissReason = this.f42661c.v2;
                                InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus9 = in.swiggy.android.discovery.utils.cache.j.f43160j;
                                instamartPrecacheTriggerStatus = in.swiggy.android.discovery.utils.cache.j.f43160j;
                                if (this.f42661c.F4().f64514f) {
                                    kotlinx.coroutines.t tVar6 = this.f42661c.F4().f64511c;
                                    this.b = null;
                                    this.f42664f = r8;
                                    this.f42665g = null;
                                    this.f42666h = null;
                                    this.f42667i = ref$BooleanRef;
                                    this.f42668j = instamartCacheMissReason;
                                    this.f42669k = instamartPrecacheTriggerStatus;
                                    this.f42670l = fVar;
                                    this.f42671m = i2;
                                    this.f42660a = 6;
                                    objW = tVar6.w(this);
                                    CoroutineSingletons coroutineSingletons7 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                    if (objW != coroutineSingletons) {
                                        instamartCacheMissReason3 = instamartCacheMissReason;
                                        i3 = i2;
                                        instamartPrecacheTriggerStatus3 = instamartPrecacheTriggerStatus;
                                        ref$BooleanRef4 = ref$BooleanRef;
                                        fVar5 = fVar;
                                        r9 = r8;
                                        if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f42661c.Z3().get())).a())) {
                                        }
                                        this.b = null;
                                        this.f42664f = r9;
                                        this.f42665g = null;
                                        this.f42666h = null;
                                        this.f42667i = ref$BooleanRef4;
                                        this.f42668j = instamartCacheMissReason3;
                                        this.f42669k = instamartPrecacheTriggerStatus3;
                                        this.f42670l = fVar5;
                                        this.f42671m = i3;
                                        this.f42660a = 7;
                                        if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                                            fVar6 = fVar5;
                                            instamartCacheMissReason4 = instamartCacheMissReason3;
                                            r7 = r9;
                                            fVar3 = fVar6;
                                            instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus3;
                                            instamartCacheMissReason2 = instamartCacheMissReason4;
                                            ref$BooleanRef3 = ref$BooleanRef4;
                                            r27 = r7;
                                        }
                                    }
                                    break;
                                } else {
                                    fVar3 = fVar;
                                    instamartCacheMissReason2 = instamartCacheMissReason;
                                    instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus;
                                    r27 = r8;
                                    ref$BooleanRef3 = ref$BooleanRef;
                                }
                                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this.f42661c), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(null, this.f42661c, fVar3, this.f42662d, this.f42663e, ref$BooleanRef3, instamartCacheMissReason2, instamartPrecacheTriggerStatus2, r27), 2);
                                return Unit.f87273a;
                            }
                            o0 o0Var16 = this.f42661c;
                            AtomicBoolean atomicBoolean6 = o0.T4;
                            in.swiggy.android.feature.egregiouscart.d.f48648a = z;
                            boolean z11 = z;
                            o0Var16.u2 = z11;
                            ref$BooleanRef2.f87424a = z11;
                            aVar2 = o0Var16.V1;
                            if (aVar2 == null) {
                                Intrinsics.l("instamartNavigationCacheHandler");
                                throw null;
                            }
                            in.swiggy.android.instamart.utils.f fVar17 = (in.swiggy.android.instamart.utils.f) aVar2.get();
                            this.b = null;
                            this.f42664f = str3;
                            this.f42665g = null;
                            this.f42666h = null;
                            this.f42667i = ref$BooleanRef2;
                            this.f42671m = i2;
                            this.f42660a = 4;
                            objB = fVar17.b(this);
                            str6 = str3;
                        }
                        break;
                    }
                    return coroutineSingletons;
                case 2:
                    i2 = this.f42671m;
                    cVar = this.f42665g;
                    String str8 = this.f42664f;
                    kotlin.l.b(obj);
                    objS3 = obj;
                    str2 = str8;
                    cVar2 = (in.swiggy.android.discovery.utils.cache.viewmodel.c) objS3;
                    ref$BooleanRef = new Ref$BooleanRef();
                    o0Var = this.f42661c;
                    if (o0Var.y2) {
                        strI = o0Var.f42908d.i();
                        aVar = o0Var.j2;
                        if (aVar == null) {
                            Intrinsics.l("dynamicBottomBarHelper");
                            throw null;
                        }
                        List listB3 = ((in.swiggy.android.apputils.bottombar.d) aVar.get()).b();
                        arrayList = new ArrayList();
                        while (r14.hasNext()) {
                            z2 = z3;
                            bottomBarInfo2 = (BottomBarInfo) obj2;
                            bVar = o0Var.k2;
                            if (bVar == null) {
                                ?? r19 = fVar8;
                                Intrinsics.l("deeplinkPreProcessor");
                                throw r19;
                            }
                            link = bottomBarInfo2.getCta().getLink();
                            boolean z12 = z4;
                            if (link == null) {
                                str4 = "";
                            } else {
                                str4 = link;
                            }
                            strE = ((in.swiggy.android.deeplinks.a) bVar).e(str4);
                            if (strI == null) {
                                str5 = "";
                            } else {
                                str5 = strI;
                            }
                            in.swiggy.android.tejas.f fVar18 = fVar8;
                            o0Var3 = o0Var;
                            if (in.swiggy.android.widget.grid.meals.view.di.a.r(strE, str5, o0Var.f42911g, o0Var.v4(), o0Var3.Z3())) {
                                arrayList.add(obj2);
                            }
                            z3 = z2;
                            fVar8 = fVar18;
                            o0Var = o0Var3;
                            z4 = z12;
                        }
                        boolean z13 = z3;
                        z = z4;
                        fVar2 = fVar8;
                        bottomBarInfo = (BottomBarInfo) CollectionsKt.firstOrNull(arrayList);
                        if (bottomBarInfo != null) {
                            blIdentifier = bottomBarInfo.getBlIdentifier();
                        } else {
                            blIdentifier = fVar2;
                        }
                        if (Intrinsics.e(blIdentifier, in.swiggy.android.apputils.discovery.a.f30319c)) {
                        }
                        fVar7 = fVar2;
                        break;
                    } else {
                        z = true;
                    }
                    fVarA = fVar7;
                    r6 = fVar7;
                    o0Var2 = this.f42661c;
                    if (fVarA != null) {
                        o0Var2.v2 = InstamartCacheMissReason.NONE;
                        fVar = fVarA;
                        r8 = str2;
                        instamartCacheMissReason = this.f42661c.v2;
                        InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus10 = in.swiggy.android.discovery.utils.cache.j.f43160j;
                        instamartPrecacheTriggerStatus = in.swiggy.android.discovery.utils.cache.j.f43160j;
                        if (this.f42661c.F4().f64514f) {
                            kotlinx.coroutines.t tVar7 = this.f42661c.F4().f64511c;
                            this.b = null;
                            this.f42664f = r8;
                            this.f42665g = null;
                            this.f42666h = null;
                            this.f42667i = ref$BooleanRef;
                            this.f42668j = instamartCacheMissReason;
                            this.f42669k = instamartPrecacheTriggerStatus;
                            this.f42670l = fVar;
                            this.f42671m = i2;
                            this.f42660a = 6;
                            objW = tVar7.w(this);
                            CoroutineSingletons coroutineSingletons8 = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (objW != coroutineSingletons) {
                                instamartCacheMissReason3 = instamartCacheMissReason;
                                i3 = i2;
                                instamartPrecacheTriggerStatus3 = instamartPrecacheTriggerStatus;
                                ref$BooleanRef4 = ref$BooleanRef;
                                fVar5 = fVar;
                                r9 = r8;
                                if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f42661c.Z3().get())).a())) {
                                }
                                this.b = null;
                                this.f42664f = r9;
                                this.f42665g = null;
                                this.f42666h = null;
                                this.f42667i = ref$BooleanRef4;
                                this.f42668j = instamartCacheMissReason3;
                                this.f42669k = instamartPrecacheTriggerStatus3;
                                this.f42670l = fVar5;
                                this.f42671m = i3;
                                this.f42660a = 7;
                                if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                                    fVar6 = fVar5;
                                    instamartCacheMissReason4 = instamartCacheMissReason3;
                                    r7 = r9;
                                    fVar3 = fVar6;
                                    instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus3;
                                    instamartCacheMissReason2 = instamartCacheMissReason4;
                                    ref$BooleanRef3 = ref$BooleanRef4;
                                    r27 = r7;
                                }
                            }
                            break;
                        } else {
                            fVar3 = fVar;
                            instamartCacheMissReason2 = instamartCacheMissReason;
                            instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus;
                            r27 = r8;
                            ref$BooleanRef3 = ref$BooleanRef;
                        }
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this.f42661c), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(null, this.f42661c, fVar3, this.f42662d, this.f42663e, ref$BooleanRef3, instamartCacheMissReason2, instamartPrecacheTriggerStatus2, r27), 2);
                        return Unit.f87273a;
                    }
                    this.b = r6;
                    this.f42664f = str2;
                    this.f42665g = cVar;
                    this.f42666h = cVar2;
                    this.f42667i = ref$BooleanRef;
                    this.f42671m = i2;
                    this.f42660a = 3;
                    if (o0Var2.h5()) {
                        kotlinx.coroutines.scheduling.e eVar7 = kotlinx.coroutines.o0.f88175a;
                        objD = kotlinx.coroutines.n.D(kotlinx.coroutines.scheduling.d.f88225a, new DiscoveryListingUseCase$shouldUseCacheResponse$2(o0Var2, null), this);
                    } else {
                        objD = Boolean.FALSE;
                    }
                    if (objD != coroutineSingletons) {
                        str3 = str2;
                        ref$BooleanRef2 = ref$BooleanRef;
                        cVar3 = cVar;
                        cVar4 = cVar2;
                        if (!((Boolean) objD).booleanValue()) {
                            if (cVar3 instanceof in.swiggy.android.discovery.utils.cache.viewmodel.b) {
                                ref$BooleanRef2.f87424a = true;
                                fVar4 = ((in.swiggy.android.discovery.utils.cache.viewmodel.b) cVar3).f43184a;
                                r5 = str3;
                            } else if (cVar4 instanceof in.swiggy.android.discovery.utils.cache.viewmodel.b) {
                                ref$BooleanRef2.f87424a = true;
                                fVar4 = ((in.swiggy.android.discovery.utils.cache.viewmodel.b) cVar4).f43184a;
                                r5 = str3;
                            } else {
                                o0 o0Var17 = this.f42661c;
                                AtomicBoolean atomicBoolean7 = o0.T4;
                                LinkedHashMap linkedHashMap5 = in.swiggy.android.perfmetrics.utils.a.f62144a;
                                iFeatureFlags = o0Var17.f42911g;
                                iFeatureFlags.getClass();
                                str3.getClass();
                                if (in.swiggy.android.perfmetrics.utils.a.c(iFeatureFlags)) {
                                    in.swiggy.android.perfmetrics.utils.a.a(Long.valueOf(SystemClock.uptimeMillis() - l2.longValue()), str3, "discovery_onViewCreated_to_landing_request_ms");
                                }
                                iFeatureFlags2 = this.f42661c.f42911g;
                                iFeatureFlags2.getClass();
                                if (in.swiggy.android.perfmetrics.utils.a.c(iFeatureFlags2)) {
                                    in.swiggy.android.perfmetrics.utils.a.b.put("discovery_network_request", Long.valueOf(SystemClock.uptimeMillis()));
                                }
                                o0 o0Var18 = this.f42661c;
                                DiscoveryType discoveryTypeK4 = o0Var18.f42908d.k();
                                String strE5 = this.f42661c.f42908d.e();
                                in.swiggy.android.tejas.feature.restaurant.model.d dVarT6 = o0.T3(this.f42661c, this.f42662d);
                                CollectionType collectionTypeG4 = this.f42661c.f42908d.g();
                                LayoutType layoutTypeO4 = this.f42661c.f42908d.o();
                                in.swiggy.android.instamart.models.g gVarM4 = this.f42661c.f42908d.m();
                                o0Var4 = this.f42661c;
                                dVar = new in.swiggy.android.tejas.feature.search.request.srp.d(o0Var4.o4().O, o0Var4.o4().S3());
                                if (o0Var4.f42908d.C()) {
                                    dVar2 = dVar;
                                } else {
                                    dVar2 = null;
                                }
                                in.swiggy.android.discovery.e eVar8 = new in.swiggy.android.discovery.e(discoveryTypeK4, strE5, dVarT6, collectionTypeG4, layoutTypeO4, new in.swiggy.android.instamart.models.g(gVarM4.f53993a, gVarM4.b, gVarM4.f53994c, gVarM4.f53995d, gVarM4.f53996e, gVarM4.f53997f, dVar2), this.f42661c.f42908d.t());
                                this.b = null;
                                this.f42664f = str3;
                                this.f42665g = null;
                                this.f42666h = null;
                                this.f42667i = ref$BooleanRef2;
                                this.f42671m = i2;
                                this.f42660a = 5;
                                objU3 = o0.U3(o0Var18, eVar8, this);
                                r10 = str3;
                                if (objU3 != coroutineSingletons) {
                                    in.swiggy.android.tejas.f fVar19 = (in.swiggy.android.tejas.f) objU3;
                                    o0.W3(this.f42661c, r10);
                                    fVar4 = fVar19;
                                    r5 = r10;
                                }
                            }
                            ref$BooleanRef = ref$BooleanRef2;
                            r8 = r5;
                            fVar = fVar4;
                            instamartCacheMissReason = this.f42661c.v2;
                            InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus11 = in.swiggy.android.discovery.utils.cache.j.f43160j;
                            instamartPrecacheTriggerStatus = in.swiggy.android.discovery.utils.cache.j.f43160j;
                            if (this.f42661c.F4().f64514f) {
                                kotlinx.coroutines.t tVar8 = this.f42661c.F4().f64511c;
                                this.b = null;
                                this.f42664f = r8;
                                this.f42665g = null;
                                this.f42666h = null;
                                this.f42667i = ref$BooleanRef;
                                this.f42668j = instamartCacheMissReason;
                                this.f42669k = instamartPrecacheTriggerStatus;
                                this.f42670l = fVar;
                                this.f42671m = i2;
                                this.f42660a = 6;
                                objW = tVar8.w(this);
                                CoroutineSingletons coroutineSingletons9 = CoroutineSingletons.COROUTINE_SUSPENDED;
                                if (objW != coroutineSingletons) {
                                    instamartCacheMissReason3 = instamartCacheMissReason;
                                    i3 = i2;
                                    instamartPrecacheTriggerStatus3 = instamartPrecacheTriggerStatus;
                                    ref$BooleanRef4 = ref$BooleanRef;
                                    fVar5 = fVar;
                                    r9 = r8;
                                    if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f42661c.Z3().get())).a())) {
                                    }
                                    this.b = null;
                                    this.f42664f = r9;
                                    this.f42665g = null;
                                    this.f42666h = null;
                                    this.f42667i = ref$BooleanRef4;
                                    this.f42668j = instamartCacheMissReason3;
                                    this.f42669k = instamartPrecacheTriggerStatus3;
                                    this.f42670l = fVar5;
                                    this.f42671m = i3;
                                    this.f42660a = 7;
                                    if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                                        fVar6 = fVar5;
                                        instamartCacheMissReason4 = instamartCacheMissReason3;
                                        r7 = r9;
                                        fVar3 = fVar6;
                                        instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus3;
                                        instamartCacheMissReason2 = instamartCacheMissReason4;
                                        ref$BooleanRef3 = ref$BooleanRef4;
                                        r27 = r7;
                                    }
                                }
                                break;
                            } else {
                                fVar3 = fVar;
                                instamartCacheMissReason2 = instamartCacheMissReason;
                                instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus;
                                r27 = r8;
                                ref$BooleanRef3 = ref$BooleanRef;
                            }
                            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this.f42661c), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(null, this.f42661c, fVar3, this.f42662d, this.f42663e, ref$BooleanRef3, instamartCacheMissReason2, instamartPrecacheTriggerStatus2, r27), 2);
                            return Unit.f87273a;
                        }
                        o0 o0Var19 = this.f42661c;
                        AtomicBoolean atomicBoolean8 = o0.T4;
                        in.swiggy.android.feature.egregiouscart.d.f48648a = z;
                        boolean z14 = z;
                        o0Var19.u2 = z14;
                        ref$BooleanRef2.f87424a = z14;
                        aVar2 = o0Var19.V1;
                        if (aVar2 == null) {
                            Intrinsics.l("instamartNavigationCacheHandler");
                            throw null;
                        }
                        in.swiggy.android.instamart.utils.f fVar110 = (in.swiggy.android.instamart.utils.f) aVar2.get();
                        this.b = null;
                        this.f42664f = str3;
                        this.f42665g = null;
                        this.f42666h = null;
                        this.f42667i = ref$BooleanRef2;
                        this.f42671m = i2;
                        this.f42660a = 4;
                        objB = fVar110.b(this);
                        str6 = str3;
                    }
                    break;
                    return coroutineSingletons;
                case 3:
                    i2 = this.f42671m;
                    ref$BooleanRef2 = this.f42667i;
                    cVar4 = this.f42666h;
                    cVar3 = this.f42665g;
                    String str9 = this.f42664f;
                    kotlin.l.b(obj);
                    objD = obj;
                    z = true;
                    str3 = str9;
                    if (!((Boolean) objD).booleanValue()) {
                        if (cVar3 instanceof in.swiggy.android.discovery.utils.cache.viewmodel.b) {
                            ref$BooleanRef2.f87424a = true;
                            fVar4 = ((in.swiggy.android.discovery.utils.cache.viewmodel.b) cVar3).f43184a;
                            r5 = str3;
                        } else if (cVar4 instanceof in.swiggy.android.discovery.utils.cache.viewmodel.b) {
                            ref$BooleanRef2.f87424a = true;
                            fVar4 = ((in.swiggy.android.discovery.utils.cache.viewmodel.b) cVar4).f43184a;
                            r5 = str3;
                        } else {
                            o0 o0Var110 = this.f42661c;
                            AtomicBoolean atomicBoolean9 = o0.T4;
                            LinkedHashMap linkedHashMap6 = in.swiggy.android.perfmetrics.utils.a.f62144a;
                            iFeatureFlags = o0Var110.f42911g;
                            iFeatureFlags.getClass();
                            str3.getClass();
                            if (in.swiggy.android.perfmetrics.utils.a.c(iFeatureFlags)) {
                                in.swiggy.android.perfmetrics.utils.a.a(Long.valueOf(SystemClock.uptimeMillis() - l2.longValue()), str3, "discovery_onViewCreated_to_landing_request_ms");
                            }
                            iFeatureFlags2 = this.f42661c.f42911g;
                            iFeatureFlags2.getClass();
                            if (in.swiggy.android.perfmetrics.utils.a.c(iFeatureFlags2)) {
                                in.swiggy.android.perfmetrics.utils.a.b.put("discovery_network_request", Long.valueOf(SystemClock.uptimeMillis()));
                            }
                            o0 o0Var111 = this.f42661c;
                            DiscoveryType discoveryTypeK5 = o0Var111.f42908d.k();
                            String strE6 = this.f42661c.f42908d.e();
                            in.swiggy.android.tejas.feature.restaurant.model.d dVarT7 = o0.T3(this.f42661c, this.f42662d);
                            CollectionType collectionTypeG5 = this.f42661c.f42908d.g();
                            LayoutType layoutTypeO5 = this.f42661c.f42908d.o();
                            in.swiggy.android.instamart.models.g gVarM5 = this.f42661c.f42908d.m();
                            o0Var4 = this.f42661c;
                            dVar = new in.swiggy.android.tejas.feature.search.request.srp.d(o0Var4.o4().O, o0Var4.o4().S3());
                            if (o0Var4.f42908d.C()) {
                                dVar2 = dVar;
                            } else {
                                dVar2 = null;
                            }
                            in.swiggy.android.discovery.e eVar9 = new in.swiggy.android.discovery.e(discoveryTypeK5, strE6, dVarT7, collectionTypeG5, layoutTypeO5, new in.swiggy.android.instamart.models.g(gVarM5.f53993a, gVarM5.b, gVarM5.f53994c, gVarM5.f53995d, gVarM5.f53996e, gVarM5.f53997f, dVar2), this.f42661c.f42908d.t());
                            this.b = null;
                            this.f42664f = str3;
                            this.f42665g = null;
                            this.f42666h = null;
                            this.f42667i = ref$BooleanRef2;
                            this.f42671m = i2;
                            this.f42660a = 5;
                            objU3 = o0.U3(o0Var111, eVar9, this);
                            r10 = str3;
                            if (objU3 != coroutineSingletons) {
                                in.swiggy.android.tejas.f fVar111 = (in.swiggy.android.tejas.f) objU3;
                                o0.W3(this.f42661c, r10);
                                fVar4 = fVar111;
                                r5 = r10;
                            }
                        }
                        ref$BooleanRef = ref$BooleanRef2;
                        r8 = r5;
                        fVar = fVar4;
                        instamartCacheMissReason = this.f42661c.v2;
                        InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus12 = in.swiggy.android.discovery.utils.cache.j.f43160j;
                        instamartPrecacheTriggerStatus = in.swiggy.android.discovery.utils.cache.j.f43160j;
                        if (this.f42661c.F4().f64514f) {
                            kotlinx.coroutines.t tVar9 = this.f42661c.F4().f64511c;
                            this.b = null;
                            this.f42664f = r8;
                            this.f42665g = null;
                            this.f42666h = null;
                            this.f42667i = ref$BooleanRef;
                            this.f42668j = instamartCacheMissReason;
                            this.f42669k = instamartPrecacheTriggerStatus;
                            this.f42670l = fVar;
                            this.f42671m = i2;
                            this.f42660a = 6;
                            objW = tVar9.w(this);
                            CoroutineSingletons coroutineSingletons10 = CoroutineSingletons.COROUTINE_SUSPENDED;
                            if (objW != coroutineSingletons) {
                                instamartCacheMissReason3 = instamartCacheMissReason;
                                i3 = i2;
                                instamartPrecacheTriggerStatus3 = instamartPrecacheTriggerStatus;
                                ref$BooleanRef4 = ref$BooleanRef;
                                fVar5 = fVar;
                                r9 = r8;
                                if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f42661c.Z3().get())).a())) {
                                }
                                this.b = null;
                                this.f42664f = r9;
                                this.f42665g = null;
                                this.f42666h = null;
                                this.f42667i = ref$BooleanRef4;
                                this.f42668j = instamartCacheMissReason3;
                                this.f42669k = instamartPrecacheTriggerStatus3;
                                this.f42670l = fVar5;
                                this.f42671m = i3;
                                this.f42660a = 7;
                                if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                                    fVar6 = fVar5;
                                    instamartCacheMissReason4 = instamartCacheMissReason3;
                                    r7 = r9;
                                    fVar3 = fVar6;
                                    instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus3;
                                    instamartCacheMissReason2 = instamartCacheMissReason4;
                                    ref$BooleanRef3 = ref$BooleanRef4;
                                    r27 = r7;
                                }
                            }
                            break;
                        } else {
                            fVar3 = fVar;
                            instamartCacheMissReason2 = instamartCacheMissReason;
                            instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus;
                            r27 = r8;
                            ref$BooleanRef3 = ref$BooleanRef;
                        }
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this.f42661c), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(null, this.f42661c, fVar3, this.f42662d, this.f42663e, ref$BooleanRef3, instamartCacheMissReason2, instamartPrecacheTriggerStatus2, r27), 2);
                        return Unit.f87273a;
                    }
                    o0 o0Var112 = this.f42661c;
                    AtomicBoolean atomicBoolean10 = o0.T4;
                    in.swiggy.android.feature.egregiouscart.d.f48648a = z;
                    boolean z15 = z;
                    o0Var112.u2 = z15;
                    ref$BooleanRef2.f87424a = z15;
                    aVar2 = o0Var112.V1;
                    if (aVar2 == null) {
                        Intrinsics.l("instamartNavigationCacheHandler");
                        throw null;
                    }
                    in.swiggy.android.instamart.utils.f fVar112 = (in.swiggy.android.instamart.utils.f) aVar2.get();
                    this.b = null;
                    this.f42664f = str3;
                    this.f42665g = null;
                    this.f42666h = null;
                    this.f42667i = ref$BooleanRef2;
                    this.f42671m = i2;
                    this.f42660a = 4;
                    objB = fVar112.b(this);
                    str6 = str3;
                    break;
                    return coroutineSingletons;
                case 4:
                    i2 = this.f42671m;
                    ref$BooleanRef2 = this.f42667i;
                    String str10 = this.f42664f;
                    kotlin.l.b(obj);
                    objB = obj;
                    str6 = str10;
                    fVar4 = (in.swiggy.android.tejas.f) objB;
                    r5 = str6;
                    ref$BooleanRef = ref$BooleanRef2;
                    r8 = r5;
                    fVar = fVar4;
                    instamartCacheMissReason = this.f42661c.v2;
                    InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus13 = in.swiggy.android.discovery.utils.cache.j.f43160j;
                    instamartPrecacheTriggerStatus = in.swiggy.android.discovery.utils.cache.j.f43160j;
                    if (this.f42661c.F4().f64514f) {
                        kotlinx.coroutines.t tVar10 = this.f42661c.F4().f64511c;
                        this.b = null;
                        this.f42664f = r8;
                        this.f42665g = null;
                        this.f42666h = null;
                        this.f42667i = ref$BooleanRef;
                        this.f42668j = instamartCacheMissReason;
                        this.f42669k = instamartPrecacheTriggerStatus;
                        this.f42670l = fVar;
                        this.f42671m = i2;
                        this.f42660a = 6;
                        objW = tVar10.w(this);
                        CoroutineSingletons coroutineSingletons11 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objW != coroutineSingletons) {
                            instamartCacheMissReason3 = instamartCacheMissReason;
                            i3 = i2;
                            instamartPrecacheTriggerStatus3 = instamartPrecacheTriggerStatus;
                            ref$BooleanRef4 = ref$BooleanRef;
                            fVar5 = fVar;
                            r9 = r8;
                            if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f42661c.Z3().get())).a())) {
                            }
                            this.b = null;
                            this.f42664f = r9;
                            this.f42665g = null;
                            this.f42666h = null;
                            this.f42667i = ref$BooleanRef4;
                            this.f42668j = instamartCacheMissReason3;
                            this.f42669k = instamartPrecacheTriggerStatus3;
                            this.f42670l = fVar5;
                            this.f42671m = i3;
                            this.f42660a = 7;
                            if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                                fVar6 = fVar5;
                                instamartCacheMissReason4 = instamartCacheMissReason3;
                                r7 = r9;
                                fVar3 = fVar6;
                                instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus3;
                                instamartCacheMissReason2 = instamartCacheMissReason4;
                                ref$BooleanRef3 = ref$BooleanRef4;
                                r27 = r7;
                            }
                            break;
                        }
                        return coroutineSingletons;
                    }
                    fVar3 = fVar;
                    instamartCacheMissReason2 = instamartCacheMissReason;
                    instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus;
                    r27 = r8;
                    ref$BooleanRef3 = ref$BooleanRef;
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this.f42661c), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(null, this.f42661c, fVar3, this.f42662d, this.f42663e, ref$BooleanRef3, instamartCacheMissReason2, instamartPrecacheTriggerStatus2, r27), 2);
                    return Unit.f87273a;
                case 5:
                    i2 = this.f42671m;
                    ref$BooleanRef2 = this.f42667i;
                    String str11 = this.f42664f;
                    kotlin.l.b(obj);
                    objU3 = obj;
                    r10 = str11;
                    in.swiggy.android.tejas.f fVar113 = (in.swiggy.android.tejas.f) objU3;
                    o0.W3(this.f42661c, r10);
                    fVar4 = fVar113;
                    r5 = r10;
                    ref$BooleanRef = ref$BooleanRef2;
                    r8 = r5;
                    fVar = fVar4;
                    instamartCacheMissReason = this.f42661c.v2;
                    InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus14 = in.swiggy.android.discovery.utils.cache.j.f43160j;
                    instamartPrecacheTriggerStatus = in.swiggy.android.discovery.utils.cache.j.f43160j;
                    if (this.f42661c.F4().f64514f) {
                        kotlinx.coroutines.t tVar11 = this.f42661c.F4().f64511c;
                        this.b = null;
                        this.f42664f = r8;
                        this.f42665g = null;
                        this.f42666h = null;
                        this.f42667i = ref$BooleanRef;
                        this.f42668j = instamartCacheMissReason;
                        this.f42669k = instamartPrecacheTriggerStatus;
                        this.f42670l = fVar;
                        this.f42671m = i2;
                        this.f42660a = 6;
                        objW = tVar11.w(this);
                        CoroutineSingletons coroutineSingletons12 = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (objW != coroutineSingletons) {
                            instamartCacheMissReason3 = instamartCacheMissReason;
                            i3 = i2;
                            instamartPrecacheTriggerStatus3 = instamartPrecacheTriggerStatus;
                            ref$BooleanRef4 = ref$BooleanRef;
                            fVar5 = fVar;
                            r9 = r8;
                            if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f42661c.Z3().get())).a())) {
                            }
                            this.b = null;
                            this.f42664f = r9;
                            this.f42665g = null;
                            this.f42666h = null;
                            this.f42667i = ref$BooleanRef4;
                            this.f42668j = instamartCacheMissReason3;
                            this.f42669k = instamartPrecacheTriggerStatus3;
                            this.f42670l = fVar5;
                            this.f42671m = i3;
                            this.f42660a = 7;
                            if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                                fVar6 = fVar5;
                                instamartCacheMissReason4 = instamartCacheMissReason3;
                                r7 = r9;
                                fVar3 = fVar6;
                                instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus3;
                                instamartCacheMissReason2 = instamartCacheMissReason4;
                                ref$BooleanRef3 = ref$BooleanRef4;
                                r27 = r7;
                            }
                            break;
                        }
                        return coroutineSingletons;
                    }
                    fVar3 = fVar;
                    instamartCacheMissReason2 = instamartCacheMissReason;
                    instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus;
                    r27 = r8;
                    ref$BooleanRef3 = ref$BooleanRef;
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this.f42661c), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(null, this.f42661c, fVar3, this.f42662d, this.f42663e, ref$BooleanRef3, instamartCacheMissReason2, instamartPrecacheTriggerStatus2, r27), 2);
                    return Unit.f87273a;
                case 6:
                    int i4 = this.f42671m;
                    in.swiggy.android.tejas.f fVar20 = this.f42670l;
                    InstamartPrecacheTriggerStatus instamartPrecacheTriggerStatus15 = this.f42669k;
                    instamartCacheMissReason3 = this.f42668j;
                    Ref$BooleanRef ref$BooleanRef5 = this.f42667i;
                    String str12 = this.f42664f;
                    kotlin.l.b(obj);
                    fVar5 = fVar20;
                    i3 = i4;
                    instamartPrecacheTriggerStatus3 = instamartPrecacheTriggerStatus15;
                    ref$BooleanRef4 = ref$BooleanRef5;
                    r9 = str12;
                    if (com.bumptech.glide.d.c0(((in.swiggy.android.dependencyconfig.d) ((in.swiggy.android.commons.utils.a) this.f42661c.Z3().get())).a())) {
                        break;
                    }
                    this.b = null;
                    this.f42664f = r9;
                    this.f42665g = null;
                    this.f42666h = null;
                    this.f42667i = ref$BooleanRef4;
                    this.f42668j = instamartCacheMissReason3;
                    this.f42669k = instamartPrecacheTriggerStatus3;
                    this.f42670l = fVar5;
                    this.f42671m = i3;
                    this.f42660a = 7;
                    if (kotlinx.coroutines.n.l(100L, this) != coroutineSingletons) {
                        fVar6 = fVar5;
                        instamartCacheMissReason4 = instamartCacheMissReason3;
                        r7 = r9;
                        fVar3 = fVar6;
                        instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus3;
                        instamartCacheMissReason2 = instamartCacheMissReason4;
                        ref$BooleanRef3 = ref$BooleanRef4;
                        r27 = r7;
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this.f42661c), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(null, this.f42661c, fVar3, this.f42662d, this.f42663e, ref$BooleanRef3, instamartCacheMissReason2, instamartPrecacheTriggerStatus2, r27), 2);
                        return Unit.f87273a;
                    }
                    return coroutineSingletons;
                case 7:
                    in.swiggy.android.tejas.f fVar21 = this.f42670l;
                    instamartPrecacheTriggerStatus3 = this.f42669k;
                    instamartCacheMissReason4 = this.f42668j;
                    ref$BooleanRef4 = this.f42667i;
                    String str13 = this.f42664f;
                    kotlin.l.b(obj);
                    fVar6 = fVar21;
                    r7 = str13;
                    fVar3 = fVar6;
                    instamartPrecacheTriggerStatus2 = instamartPrecacheTriggerStatus3;
                    instamartCacheMissReason2 = instamartCacheMissReason4;
                    ref$BooleanRef3 = ref$BooleanRef4;
                    r27 = r7;
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this.f42661c), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryListingUseCase$makeApiCall$lambda$0$$inlined$uiScope$1(null, this.f42661c, fVar3, this.f42662d, this.f42663e, ref$BooleanRef3, instamartCacheMissReason2, instamartPrecacheTriggerStatus2, r27), 2);
                    return Unit.f87273a;
                default:
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Throwable th) {
            o0.W3(this.f42661c, r10);
            throw th;
        }
    }
}
