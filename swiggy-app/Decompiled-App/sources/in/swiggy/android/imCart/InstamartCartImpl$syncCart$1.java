package in.swiggy.android.imCart;

import in.swiggy.android.imCart.data.CartSyncSource;
import in.swiggy.android.imCart.data.network.PostCartSource;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.InstamartCartImpl$syncCart$1", f = "InstamartCartImpl.kt", l = {939, 947, 950, 951, 955, 960, 962, 970, 971, 972, 973, 974, 976, 979, 982, 983}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartImpl$syncCart$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.imCart.data.f f51959a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f51960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.models.b f51961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PostCartSource f51962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f51963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f51964g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartImpl$syncCart$1(b0 b0Var, in.swiggy.android.imCart.models.b bVar, PostCartSource postCartSource, HashMap map, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f51960c = b0Var;
        this.f51961d = bVar;
        this.f51962e = postCartSource;
        this.f51963f = map;
        this.f51964g = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCartImpl$syncCart$1(this.f51960c, this.f51961d, this.f51962e, this.f51963f, this.f51964g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartImpl$syncCart$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0097  */
    /* JADX WARN: Code duplicated, block: B:27:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bc A[PHI: r4
  0x00bc: PHI (r4v4 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1) = 
  (r4v3 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
 binds: [B:30:0x00b8, B:16:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d0 A[PHI: r0 r4
  0x00d0: PHI (r0v15 in.swiggy.android.imCart.b0) = (r0v14 in.swiggy.android.imCart.b0), (r0v19 in.swiggy.android.imCart.b0) binds: [B:33:0x00cc, B:15:0x0060] A[DONT_GENERATE, DONT_INLINE]
  0x00d0: PHI (r4v5 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1) = 
  (r4v4 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
 binds: [B:33:0x00cc, B:15:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:45:0x0101 A[PHI: r4
  0x0101: PHI (r4v6 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1) = 
  (r4v3 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
  (r4v3 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
 binds: [B:41:0x00ec, B:43:0x00fd, B:14:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x010e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0112  */
    /* JADX WARN: Code duplicated, block: B:53:0x0139 A[PHI: r0 r4 r13
  0x0139: PHI (r0v22 in.swiggy.android.imCart.b0) = (r0v6 in.swiggy.android.imCart.b0), (r0v24 in.swiggy.android.imCart.b0) binds: [B:51:0x0135, B:13:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0139: PHI (r4v7 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1) = 
  (r4v3 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
 binds: [B:51:0x0135, B:13:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0139: PHI (r13v2 in.swiggy.android.imCart.data.f) = (r13v1 in.swiggy.android.imCart.data.f), (r13v3 in.swiggy.android.imCart.data.f) binds: [B:51:0x0135, B:13:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:56:0x014b A[PHI: r0 r4 r13
  0x014b: PHI (r0v25 in.swiggy.android.imCart.b0) = (r0v22 in.swiggy.android.imCart.b0), (r0v27 in.swiggy.android.imCart.b0) binds: [B:54:0x0147, B:12:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x014b: PHI (r4v8 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1) = 
  (r4v7 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
 binds: [B:54:0x0147, B:12:0x0049] A[DONT_GENERATE, DONT_INLINE]
  0x014b: PHI (r13v4 in.swiggy.android.imCart.data.f) = (r13v2 in.swiggy.android.imCart.data.f), (r13v5 in.swiggy.android.imCart.data.f) binds: [B:54:0x0147, B:12:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x0168 A[PHI: r0 r4 r13
  0x0168: PHI (r0v28 in.swiggy.android.imCart.b0) = (r0v25 in.swiggy.android.imCart.b0), (r0v30 in.swiggy.android.imCart.b0) binds: [B:57:0x0164, B:11:0x0040] A[DONT_GENERATE, DONT_INLINE]
  0x0168: PHI (r4v9 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1) = 
  (r4v8 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
 binds: [B:57:0x0164, B:11:0x0040] A[DONT_GENERATE, DONT_INLINE]
  0x0168: PHI (r13v6 in.swiggy.android.imCart.data.f) = (r13v4 in.swiggy.android.imCart.data.f), (r13v7 in.swiggy.android.imCart.data.f) binds: [B:57:0x0164, B:11:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:62:0x017e A[PHI: r0 r4 r13
  0x017e: PHI (r0v31 in.swiggy.android.imCart.b0) = (r0v28 in.swiggy.android.imCart.b0), (r0v33 in.swiggy.android.imCart.b0) binds: [B:60:0x017a, B:10:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x017e: PHI (r4v10 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1) = 
  (r4v9 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
 binds: [B:60:0x017a, B:10:0x0037] A[DONT_GENERATE, DONT_INLINE]
  0x017e: PHI (r13v8 in.swiggy.android.imCart.data.f) = (r13v6 in.swiggy.android.imCart.data.f), (r13v9 in.swiggy.android.imCart.data.f) binds: [B:60:0x017a, B:10:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:65:0x0194 A[PHI: r0 r4 r13
  0x0194: PHI (r0v34 in.swiggy.android.imCart.b0) = (r0v31 in.swiggy.android.imCart.b0), (r0v36 in.swiggy.android.imCart.b0) binds: [B:63:0x0190, B:9:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x0194: PHI (r4v11 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1) = 
  (r4v10 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
 binds: [B:63:0x0190, B:9:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x0194: PHI (r13v10 in.swiggy.android.imCart.data.f) = (r13v8 in.swiggy.android.imCart.data.f), (r13v11 in.swiggy.android.imCart.data.f) binds: [B:63:0x0190, B:9:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:67:0x019d  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bb A[PHI: r0 r4 r13
  0x01bb: PHI (r0v37 in.swiggy.android.imCart.b0) = (r0v34 in.swiggy.android.imCart.b0), (r0v34 in.swiggy.android.imCart.b0), (r0v39 in.swiggy.android.imCart.b0) binds: [B:66:0x019b, B:73:0x01b8, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x01bb: PHI (r4v12 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1) = 
  (r4v11 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
  (r4v11 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
 binds: [B:66:0x019b, B:73:0x01b8, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x01bb: PHI (r13v12 in.swiggy.android.imCart.data.f) = 
  (r13v10 in.swiggy.android.imCart.data.f)
  (r13v10 in.swiggy.android.imCart.data.f)
  (r13v14 in.swiggy.android.imCart.data.f)
 binds: [B:66:0x019b, B:73:0x01b8, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ef A[PHI: r0 r4
  0x01ef: PHI (r0v40 in.swiggy.android.imCart.b0) = (r0v37 in.swiggy.android.imCart.b0), (r0v37 in.swiggy.android.imCart.b0), (r0v41 in.swiggy.android.imCart.b0) binds: [B:76:0x01bf, B:78:0x01ec, B:7:0x001f] A[DONT_GENERATE, DONT_INLINE]
  0x01ef: PHI (r4v13 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1) = 
  (r4v12 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
  (r4v12 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
 binds: [B:76:0x01bf, B:78:0x01ec, B:7:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x01ff A[PHI: r0 r4
  0x01ff: PHI (r0v43 in.swiggy.android.imCart.b0) = (r0v40 in.swiggy.android.imCart.b0), (r0v46 in.swiggy.android.imCart.b0) binds: [B:81:0x01fc, B:6:0x0019] A[DONT_GENERATE, DONT_INLINE]
  0x01ff: PHI (r4v14 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1) = 
  (r4v13 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
  (r4v0 in.swiggy.android.imCart.InstamartCartImpl$syncCart$1)
 binds: [B:81:0x01fc, B:6:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:88:0x0216  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a4, code lost:
    
        if (r0.emit(in.swiggy.android.imCart.l.f52373a, r4) == r8) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e1, code lost:
    
        if (r7.emit(in.swiggy.android.imCart.j.f52371a, r4) == r8) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010a, code lost:
    
        if (r7.emit(r9, r4) == r8) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0210, code lost:
    
        if (r0.emit(r1, r4) == r8) goto L85;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objD;
        in.swiggy.android.imCart.data.f fVar;
        b0 b0Var;
        List list;
        EmptyList emptyList;
        EmptyList emptyList2;
        b0 b0Var2;
        kotlinx.coroutines.flow.j0 j0Var;
        in.swiggy.android.imCart.data.e eVar;
        List list2;
        Object objI0;
        in.swiggy.android.imCart.data.e eVar2;
        OfferToastInfo offerToastInfo;
        kotlinx.coroutines.flow.j0 j0Var2;
        OfferToastInfo offerToastInfoCopy$default;
        InstamartCartImpl$syncCart$1 instamartCartImpl$syncCart$1 = this;
        b0 b0Var3 = instamartCartImpl$syncCart$1.f51960c;
        kotlinx.coroutines.flow.j0 j0Var3 = b0Var3.A;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = instamartCartImpl$syncCart$1.b;
        k kVar = k.f52372a;
        in.swiggy.android.imCart.models.b bVar = instamartCartImpl$syncCart$1.f51961d;
        switch (i2) {
            case 0:
                kotlin.l.b(obj);
                in.swiggy.android.imCart.data.a aVar = b0Var3.f52004a;
                in.swiggy.android.instamart_base.store.m mVar = bVar.f52395a;
                in.swiggy.koordinates.compass.core.dataModels.j jVar = bVar.b;
                instamartCartImpl$syncCart$1.b = 1;
                objD = aVar.d(mVar, jVar, instamartCartImpl$syncCart$1.f51962e, instamartCartImpl$syncCart$1.f51963f, instamartCartImpl$syncCart$1);
                instamartCartImpl$syncCart$1 = instamartCartImpl$syncCart$1;
                if (objD != coroutineSingletons) {
                    fVar = (in.swiggy.android.imCart.data.f) objD;
                    b0Var3.f52015m = bVar;
                    if (!(fVar instanceof in.swiggy.android.imCart.data.d)) {
                        kotlinx.coroutines.flow.j0 j0Var4 = b0Var3.A;
                        instamartCartImpl$syncCart$1.f51959a = null;
                        instamartCartImpl$syncCart$1.b = 2;
                    } else if (fVar instanceof in.swiggy.android.imCart.data.b) {
                        kotlinx.coroutines.flow.q0 q0Var = b0Var3.V;
                        instamartCartImpl$syncCart$1.f51959a = null;
                        instamartCartImpl$syncCart$1.b = 3;
                        q0Var.k(null);
                        if (Unit.f87273a != coroutineSingletons) {
                            emptyList2 = EmptyList.f87280a;
                            instamartCartImpl$syncCart$1.f51959a = null;
                            instamartCartImpl$syncCart$1.b = 4;
                            b0Var2 = b0Var3;
                            if (b0.M(b0Var2, emptyList2, true, null, instamartCartImpl$syncCart$1, 12) != coroutineSingletons) {
                                b0Var2.q = null;
                                b0Var2.r = null;
                                b0Var2.s = null;
                                instamartCartImpl$syncCart$1.f51959a = null;
                                instamartCartImpl$syncCart$1.b = 5;
                            }
                        }
                    } else {
                        b0Var = b0Var3;
                        if (fVar instanceof in.swiggy.android.imCart.data.c) {
                            if (fVar instanceof in.swiggy.android.imCart.data.e) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            in.swiggy.android.imCart.data.e eVar3 = (in.swiggy.android.imCart.data.e) fVar;
                            b0Var.p = eVar3.f52252e;
                            b0Var.q = eVar3.f52253f;
                            b0Var.r = eVar3.f52254g;
                            b0Var.s = eVar3.f52255h;
                            list = eVar3.f52249a;
                            instamartCartImpl$syncCart$1.f51959a = fVar;
                            instamartCartImpl$syncCart$1.b = 8;
                            if (b0.M(b0Var, list, true, null, instamartCartImpl$syncCart$1, 12) != coroutineSingletons) {
                                j0Var = b0Var.F;
                                instamartCartImpl$syncCart$1.f51959a = fVar;
                                instamartCartImpl$syncCart$1.b = 9;
                                if (j0Var.emit(in.swiggy.android.imCart.operations.a.f52409a, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                    kotlinx.coroutines.flow.q0 q0Var2 = b0Var.M;
                                    Boolean boolValueOf = Boolean.valueOf(((in.swiggy.android.imCart.data.e) fVar).b);
                                    instamartCartImpl$syncCart$1.f51959a = fVar;
                                    instamartCartImpl$syncCart$1.b = 10;
                                    q0Var2.getClass();
                                    q0Var2.l(null, boolValueOf);
                                    if (Unit.f87273a != coroutineSingletons) {
                                        kotlinx.coroutines.flow.q0 q0Var3 = b0Var.T;
                                        in.swiggy.android.imCart.models.discount.e eVar4 = ((in.swiggy.android.imCart.data.e) fVar).f52250c;
                                        instamartCartImpl$syncCart$1.f51959a = fVar;
                                        instamartCartImpl$syncCart$1.b = 11;
                                        q0Var3.k(eVar4);
                                        if (Unit.f87273a != coroutineSingletons) {
                                            kotlinx.coroutines.flow.q0 q0Var4 = b0Var.V;
                                            Map map = ((in.swiggy.android.imCart.data.e) fVar).f52251d;
                                            instamartCartImpl$syncCart$1.f51959a = fVar;
                                            instamartCartImpl$syncCart$1.b = 12;
                                            q0Var4.k(map);
                                            if (Unit.f87273a != coroutineSingletons) {
                                                eVar = (in.swiggy.android.imCart.data.e) fVar;
                                                if (eVar.f52258k != CartSyncSource.ClearCart) {
                                                    eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                                                    offerToastInfo = eVar2.f52256i;
                                                    if (offerToastInfo != null) {
                                                        b0.c1 = false;
                                                        instamartCartImpl$syncCart$1.f51959a = null;
                                                        instamartCartImpl$syncCart$1.b = 15;
                                                        if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                            kotlinx.coroutines.flow.j0 j0Var5 = b0Var.C;
                                                            in.swiggy.android.imCart.operations.j jVar2 = new in.swiggy.android.imCart.operations.j(null, true);
                                                            instamartCartImpl$syncCart$1.f51959a = null;
                                                            instamartCartImpl$syncCart$1.b = 16;
                                                        }
                                                    } else {
                                                        j0Var2 = b0Var.R;
                                                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                                                        instamartCartImpl$syncCart$1.f51959a = null;
                                                        instamartCartImpl$syncCart$1.b = 14;
                                                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                            b0.c1 = false;
                                                            instamartCartImpl$syncCart$1.f51959a = null;
                                                            instamartCartImpl$syncCart$1.b = 15;
                                                            if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                                kotlinx.coroutines.flow.j0 j0Var6 = b0Var.C;
                                                                in.swiggy.android.imCart.operations.j jVar3 = new in.swiggy.android.imCart.operations.j(null, true);
                                                                instamartCartImpl$syncCart$1.f51959a = null;
                                                                instamartCartImpl$syncCart$1.b = 16;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    kotlinx.coroutines.flow.q0 q0Var5 = b0Var.X;
                                                    list2 = eVar.f52257j;
                                                    if (list2 != null || (objI0 = CollectionsKt.I0(list2)) == null) {
                                                        objI0 = EmptySet.f87282a;
                                                    }
                                                    instamartCartImpl$syncCart$1.f51959a = fVar;
                                                    instamartCartImpl$syncCart$1.b = 13;
                                                    q0Var5.k(objI0);
                                                    if (Unit.f87273a != coroutineSingletons) {
                                                        eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                                                        offerToastInfo = eVar2.f52256i;
                                                        if (offerToastInfo != null) {
                                                            b0.c1 = false;
                                                            instamartCartImpl$syncCart$1.f51959a = null;
                                                            instamartCartImpl$syncCart$1.b = 15;
                                                            if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                                kotlinx.coroutines.flow.j0 j0Var7 = b0Var.C;
                                                                in.swiggy.android.imCart.operations.j jVar4 = new in.swiggy.android.imCart.operations.j(null, true);
                                                                instamartCartImpl$syncCart$1.f51959a = null;
                                                                instamartCartImpl$syncCart$1.b = 16;
                                                            }
                                                        } else {
                                                            j0Var2 = b0Var.R;
                                                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                                                            instamartCartImpl$syncCart$1.f51959a = null;
                                                            instamartCartImpl$syncCart$1.b = 14;
                                                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                                b0.c1 = false;
                                                                instamartCartImpl$syncCart$1.f51959a = null;
                                                                instamartCartImpl$syncCart$1.b = 15;
                                                                if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                                    kotlinx.coroutines.flow.j0 j0Var8 = b0Var.C;
                                                                    in.swiggy.android.imCart.operations.j jVar5 = new in.swiggy.android.imCart.operations.j(null, true);
                                                                    instamartCartImpl$syncCart$1.f51959a = null;
                                                                    instamartCartImpl$syncCart$1.b = 16;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (instamartCartImpl$syncCart$1.f51964g) {
                            emptyList = EmptyList.f87280a;
                            instamartCartImpl$syncCart$1.f51959a = null;
                            instamartCartImpl$syncCart$1.b = 6;
                            if (b0.M(b0Var, emptyList, true, null, instamartCartImpl$syncCart$1, 12) != coroutineSingletons) {
                                instamartCartImpl$syncCart$1.f51959a = null;
                                instamartCartImpl$syncCart$1.b = 7;
                            }
                        } else {
                            instamartCartImpl$syncCart$1.f51959a = null;
                            instamartCartImpl$syncCart$1.b = 7;
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 1:
                kotlin.l.b(obj);
                objD = obj;
                fVar = (in.swiggy.android.imCart.data.f) objD;
                b0Var3.f52015m = bVar;
                if (!(fVar instanceof in.swiggy.android.imCart.data.d)) {
                    if (fVar instanceof in.swiggy.android.imCart.data.b) {
                        kotlinx.coroutines.flow.q0 q0Var6 = b0Var3.V;
                        instamartCartImpl$syncCart$1.f51959a = null;
                        instamartCartImpl$syncCart$1.b = 3;
                        q0Var6.k(null);
                        if (Unit.f87273a != coroutineSingletons) {
                            emptyList2 = EmptyList.f87280a;
                            instamartCartImpl$syncCart$1.f51959a = null;
                            instamartCartImpl$syncCart$1.b = 4;
                            b0Var2 = b0Var3;
                            if (b0.M(b0Var2, emptyList2, true, null, instamartCartImpl$syncCart$1, 12) != coroutineSingletons) {
                                b0Var2.q = null;
                                b0Var2.r = null;
                                b0Var2.s = null;
                                instamartCartImpl$syncCart$1.f51959a = null;
                                instamartCartImpl$syncCart$1.b = 5;
                            }
                        }
                    } else {
                        b0Var = b0Var3;
                        if (fVar instanceof in.swiggy.android.imCart.data.c) {
                            if (fVar instanceof in.swiggy.android.imCart.data.e) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            in.swiggy.android.imCart.data.e eVar5 = (in.swiggy.android.imCart.data.e) fVar;
                            b0Var.p = eVar5.f52252e;
                            b0Var.q = eVar5.f52253f;
                            b0Var.r = eVar5.f52254g;
                            b0Var.s = eVar5.f52255h;
                            list = eVar5.f52249a;
                            instamartCartImpl$syncCart$1.f51959a = fVar;
                            instamartCartImpl$syncCart$1.b = 8;
                            if (b0.M(b0Var, list, true, null, instamartCartImpl$syncCart$1, 12) != coroutineSingletons) {
                                j0Var = b0Var.F;
                                instamartCartImpl$syncCart$1.f51959a = fVar;
                                instamartCartImpl$syncCart$1.b = 9;
                                if (j0Var.emit(in.swiggy.android.imCart.operations.a.f52409a, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                    kotlinx.coroutines.flow.q0 q0Var7 = b0Var.M;
                                    Boolean boolValueOf2 = Boolean.valueOf(((in.swiggy.android.imCart.data.e) fVar).b);
                                    instamartCartImpl$syncCart$1.f51959a = fVar;
                                    instamartCartImpl$syncCart$1.b = 10;
                                    q0Var7.getClass();
                                    q0Var7.l(null, boolValueOf2);
                                    if (Unit.f87273a != coroutineSingletons) {
                                        kotlinx.coroutines.flow.q0 q0Var8 = b0Var.T;
                                        in.swiggy.android.imCart.models.discount.e eVar6 = ((in.swiggy.android.imCart.data.e) fVar).f52250c;
                                        instamartCartImpl$syncCart$1.f51959a = fVar;
                                        instamartCartImpl$syncCart$1.b = 11;
                                        q0Var8.k(eVar6);
                                        if (Unit.f87273a != coroutineSingletons) {
                                            kotlinx.coroutines.flow.q0 q0Var9 = b0Var.V;
                                            Map map2 = ((in.swiggy.android.imCart.data.e) fVar).f52251d;
                                            instamartCartImpl$syncCart$1.f51959a = fVar;
                                            instamartCartImpl$syncCart$1.b = 12;
                                            q0Var9.k(map2);
                                            if (Unit.f87273a != coroutineSingletons) {
                                                eVar = (in.swiggy.android.imCart.data.e) fVar;
                                                if (eVar.f52258k != CartSyncSource.ClearCart) {
                                                    eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                                                    offerToastInfo = eVar2.f52256i;
                                                    if (offerToastInfo != null) {
                                                        b0.c1 = false;
                                                        instamartCartImpl$syncCart$1.f51959a = null;
                                                        instamartCartImpl$syncCart$1.b = 15;
                                                        if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                            kotlinx.coroutines.flow.j0 j0Var9 = b0Var.C;
                                                            in.swiggy.android.imCart.operations.j jVar6 = new in.swiggy.android.imCart.operations.j(null, true);
                                                            instamartCartImpl$syncCart$1.f51959a = null;
                                                            instamartCartImpl$syncCart$1.b = 16;
                                                        }
                                                    } else {
                                                        j0Var2 = b0Var.R;
                                                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                                                        instamartCartImpl$syncCart$1.f51959a = null;
                                                        instamartCartImpl$syncCart$1.b = 14;
                                                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                            b0.c1 = false;
                                                            instamartCartImpl$syncCart$1.f51959a = null;
                                                            instamartCartImpl$syncCart$1.b = 15;
                                                            if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                                kotlinx.coroutines.flow.j0 j0Var10 = b0Var.C;
                                                                in.swiggy.android.imCart.operations.j jVar7 = new in.swiggy.android.imCart.operations.j(null, true);
                                                                instamartCartImpl$syncCart$1.f51959a = null;
                                                                instamartCartImpl$syncCart$1.b = 16;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    kotlinx.coroutines.flow.q0 q0Var10 = b0Var.X;
                                                    list2 = eVar.f52257j;
                                                    if (list2 != null) {
                                                        objI0 = EmptySet.f87282a;
                                                    } else {
                                                        objI0 = EmptySet.f87282a;
                                                    }
                                                    instamartCartImpl$syncCart$1.f51959a = fVar;
                                                    instamartCartImpl$syncCart$1.b = 13;
                                                    q0Var10.k(objI0);
                                                    if (Unit.f87273a != coroutineSingletons) {
                                                        eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                                                        offerToastInfo = eVar2.f52256i;
                                                        if (offerToastInfo != null) {
                                                            b0.c1 = false;
                                                            instamartCartImpl$syncCart$1.f51959a = null;
                                                            instamartCartImpl$syncCart$1.b = 15;
                                                            if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                                kotlinx.coroutines.flow.j0 j0Var11 = b0Var.C;
                                                                in.swiggy.android.imCart.operations.j jVar8 = new in.swiggy.android.imCart.operations.j(null, true);
                                                                instamartCartImpl$syncCart$1.f51959a = null;
                                                                instamartCartImpl$syncCart$1.b = 16;
                                                            }
                                                        } else {
                                                            j0Var2 = b0Var.R;
                                                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                                                            instamartCartImpl$syncCart$1.f51959a = null;
                                                            instamartCartImpl$syncCart$1.b = 14;
                                                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                                b0.c1 = false;
                                                                instamartCartImpl$syncCart$1.f51959a = null;
                                                                instamartCartImpl$syncCart$1.b = 15;
                                                                if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                                    kotlinx.coroutines.flow.j0 j0Var12 = b0Var.C;
                                                                    in.swiggy.android.imCart.operations.j jVar9 = new in.swiggy.android.imCart.operations.j(null, true);
                                                                    instamartCartImpl$syncCart$1.f51959a = null;
                                                                    instamartCartImpl$syncCart$1.b = 16;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (instamartCartImpl$syncCart$1.f51964g) {
                            instamartCartImpl$syncCart$1.f51959a = null;
                            instamartCartImpl$syncCart$1.b = 7;
                        } else {
                            emptyList = EmptyList.f87280a;
                            instamartCartImpl$syncCart$1.f51959a = null;
                            instamartCartImpl$syncCart$1.b = 6;
                            if (b0.M(b0Var, emptyList, true, null, instamartCartImpl$syncCart$1, 12) != coroutineSingletons) {
                                instamartCartImpl$syncCart$1.f51959a = null;
                                instamartCartImpl$syncCart$1.b = 7;
                            }
                        }
                    }
                    break;
                } else {
                    kotlinx.coroutines.flow.j0 j0Var13 = b0Var3.A;
                    instamartCartImpl$syncCart$1.f51959a = null;
                    instamartCartImpl$syncCart$1.b = 2;
                    break;
                }
                return coroutineSingletons;
            case 2:
            case 5:
            case 7:
            case 16:
                kotlin.l.b(obj);
                return Unit.f87273a;
            case 3:
                kotlin.l.b(obj);
                emptyList2 = EmptyList.f87280a;
                instamartCartImpl$syncCart$1.f51959a = null;
                instamartCartImpl$syncCart$1.b = 4;
                b0Var2 = b0Var3;
                if (b0.M(b0Var2, emptyList2, true, null, instamartCartImpl$syncCart$1, 12) != coroutineSingletons) {
                    b0Var2.q = null;
                    b0Var2.r = null;
                    b0Var2.s = null;
                    instamartCartImpl$syncCart$1.f51959a = null;
                    instamartCartImpl$syncCart$1.b = 5;
                    break;
                }
                return coroutineSingletons;
            case 4:
                kotlin.l.b(obj);
                b0Var2 = b0Var3;
                b0Var2.q = null;
                b0Var2.r = null;
                b0Var2.s = null;
                instamartCartImpl$syncCart$1.f51959a = null;
                instamartCartImpl$syncCart$1.b = 5;
                break;
            case 6:
                kotlin.l.b(obj);
                instamartCartImpl$syncCart$1.f51959a = null;
                instamartCartImpl$syncCart$1.b = 7;
                break;
            case 8:
                in.swiggy.android.imCart.data.f fVar2 = instamartCartImpl$syncCart$1.f51959a;
                kotlin.l.b(obj);
                fVar = fVar2;
                b0Var = b0Var3;
                j0Var = b0Var.F;
                instamartCartImpl$syncCart$1.f51959a = fVar;
                instamartCartImpl$syncCart$1.b = 9;
                if (j0Var.emit(in.swiggy.android.imCart.operations.a.f52409a, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                    kotlinx.coroutines.flow.q0 q0Var11 = b0Var.M;
                    Boolean boolValueOf3 = Boolean.valueOf(((in.swiggy.android.imCart.data.e) fVar).b);
                    instamartCartImpl$syncCart$1.f51959a = fVar;
                    instamartCartImpl$syncCart$1.b = 10;
                    q0Var11.getClass();
                    q0Var11.l(null, boolValueOf3);
                    if (Unit.f87273a != coroutineSingletons) {
                        kotlinx.coroutines.flow.q0 q0Var12 = b0Var.T;
                        in.swiggy.android.imCart.models.discount.e eVar7 = ((in.swiggy.android.imCart.data.e) fVar).f52250c;
                        instamartCartImpl$syncCart$1.f51959a = fVar;
                        instamartCartImpl$syncCart$1.b = 11;
                        q0Var12.k(eVar7);
                        if (Unit.f87273a != coroutineSingletons) {
                            kotlinx.coroutines.flow.q0 q0Var13 = b0Var.V;
                            Map map3 = ((in.swiggy.android.imCart.data.e) fVar).f52251d;
                            instamartCartImpl$syncCart$1.f51959a = fVar;
                            instamartCartImpl$syncCart$1.b = 12;
                            q0Var13.k(map3);
                            if (Unit.f87273a != coroutineSingletons) {
                                eVar = (in.swiggy.android.imCart.data.e) fVar;
                                if (eVar.f52258k != CartSyncSource.ClearCart) {
                                    eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                                    offerToastInfo = eVar2.f52256i;
                                    if (offerToastInfo != null) {
                                        b0.c1 = false;
                                        instamartCartImpl$syncCart$1.f51959a = null;
                                        instamartCartImpl$syncCart$1.b = 15;
                                        if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                            kotlinx.coroutines.flow.j0 j0Var14 = b0Var.C;
                                            in.swiggy.android.imCart.operations.j jVar10 = new in.swiggy.android.imCart.operations.j(null, true);
                                            instamartCartImpl$syncCart$1.f51959a = null;
                                            instamartCartImpl$syncCart$1.b = 16;
                                        }
                                    } else {
                                        j0Var2 = b0Var.R;
                                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                                        instamartCartImpl$syncCart$1.f51959a = null;
                                        instamartCartImpl$syncCart$1.b = 14;
                                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                            b0.c1 = false;
                                            instamartCartImpl$syncCart$1.f51959a = null;
                                            instamartCartImpl$syncCart$1.b = 15;
                                            if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                kotlinx.coroutines.flow.j0 j0Var15 = b0Var.C;
                                                in.swiggy.android.imCart.operations.j jVar11 = new in.swiggy.android.imCart.operations.j(null, true);
                                                instamartCartImpl$syncCart$1.f51959a = null;
                                                instamartCartImpl$syncCart$1.b = 16;
                                            }
                                        }
                                    }
                                } else {
                                    kotlinx.coroutines.flow.q0 q0Var14 = b0Var.X;
                                    list2 = eVar.f52257j;
                                    if (list2 != null) {
                                        objI0 = EmptySet.f87282a;
                                    } else {
                                        objI0 = EmptySet.f87282a;
                                    }
                                    instamartCartImpl$syncCart$1.f51959a = fVar;
                                    instamartCartImpl$syncCart$1.b = 13;
                                    q0Var14.k(objI0);
                                    if (Unit.f87273a != coroutineSingletons) {
                                        eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                                        offerToastInfo = eVar2.f52256i;
                                        if (offerToastInfo != null) {
                                            b0.c1 = false;
                                            instamartCartImpl$syncCart$1.f51959a = null;
                                            instamartCartImpl$syncCart$1.b = 15;
                                            if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                kotlinx.coroutines.flow.j0 j0Var16 = b0Var.C;
                                                in.swiggy.android.imCart.operations.j jVar12 = new in.swiggy.android.imCart.operations.j(null, true);
                                                instamartCartImpl$syncCart$1.f51959a = null;
                                                instamartCartImpl$syncCart$1.b = 16;
                                            }
                                        } else {
                                            j0Var2 = b0Var.R;
                                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                                            instamartCartImpl$syncCart$1.f51959a = null;
                                            instamartCartImpl$syncCart$1.b = 14;
                                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                b0.c1 = false;
                                                instamartCartImpl$syncCart$1.f51959a = null;
                                                instamartCartImpl$syncCart$1.b = 15;
                                                if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                    kotlinx.coroutines.flow.j0 j0Var17 = b0Var.C;
                                                    in.swiggy.android.imCart.operations.j jVar13 = new in.swiggy.android.imCart.operations.j(null, true);
                                                    instamartCartImpl$syncCart$1.f51959a = null;
                                                    instamartCartImpl$syncCart$1.b = 16;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 9:
                in.swiggy.android.imCart.data.f fVar3 = instamartCartImpl$syncCart$1.f51959a;
                kotlin.l.b(obj);
                fVar = fVar3;
                b0Var = b0Var3;
                kotlinx.coroutines.flow.q0 q0Var15 = b0Var.M;
                Boolean boolValueOf4 = Boolean.valueOf(((in.swiggy.android.imCart.data.e) fVar).b);
                instamartCartImpl$syncCart$1.f51959a = fVar;
                instamartCartImpl$syncCart$1.b = 10;
                q0Var15.getClass();
                q0Var15.l(null, boolValueOf4);
                if (Unit.f87273a != coroutineSingletons) {
                    kotlinx.coroutines.flow.q0 q0Var16 = b0Var.T;
                    in.swiggy.android.imCart.models.discount.e eVar8 = ((in.swiggy.android.imCart.data.e) fVar).f52250c;
                    instamartCartImpl$syncCart$1.f51959a = fVar;
                    instamartCartImpl$syncCart$1.b = 11;
                    q0Var16.k(eVar8);
                    if (Unit.f87273a != coroutineSingletons) {
                        kotlinx.coroutines.flow.q0 q0Var17 = b0Var.V;
                        Map map4 = ((in.swiggy.android.imCart.data.e) fVar).f52251d;
                        instamartCartImpl$syncCart$1.f51959a = fVar;
                        instamartCartImpl$syncCart$1.b = 12;
                        q0Var17.k(map4);
                        if (Unit.f87273a != coroutineSingletons) {
                            eVar = (in.swiggy.android.imCart.data.e) fVar;
                            if (eVar.f52258k != CartSyncSource.ClearCart) {
                                eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                                offerToastInfo = eVar2.f52256i;
                                if (offerToastInfo != null) {
                                    b0.c1 = false;
                                    instamartCartImpl$syncCart$1.f51959a = null;
                                    instamartCartImpl$syncCart$1.b = 15;
                                    if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                        kotlinx.coroutines.flow.j0 j0Var18 = b0Var.C;
                                        in.swiggy.android.imCart.operations.j jVar14 = new in.swiggy.android.imCart.operations.j(null, true);
                                        instamartCartImpl$syncCart$1.f51959a = null;
                                        instamartCartImpl$syncCart$1.b = 16;
                                    }
                                } else {
                                    j0Var2 = b0Var.R;
                                    offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                                    instamartCartImpl$syncCart$1.f51959a = null;
                                    instamartCartImpl$syncCart$1.b = 14;
                                    if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                        b0.c1 = false;
                                        instamartCartImpl$syncCart$1.f51959a = null;
                                        instamartCartImpl$syncCart$1.b = 15;
                                        if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                            kotlinx.coroutines.flow.j0 j0Var19 = b0Var.C;
                                            in.swiggy.android.imCart.operations.j jVar15 = new in.swiggy.android.imCart.operations.j(null, true);
                                            instamartCartImpl$syncCart$1.f51959a = null;
                                            instamartCartImpl$syncCart$1.b = 16;
                                        }
                                    }
                                }
                            } else {
                                kotlinx.coroutines.flow.q0 q0Var18 = b0Var.X;
                                list2 = eVar.f52257j;
                                if (list2 != null) {
                                    objI0 = EmptySet.f87282a;
                                } else {
                                    objI0 = EmptySet.f87282a;
                                }
                                instamartCartImpl$syncCart$1.f51959a = fVar;
                                instamartCartImpl$syncCart$1.b = 13;
                                q0Var18.k(objI0);
                                if (Unit.f87273a != coroutineSingletons) {
                                    eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                                    offerToastInfo = eVar2.f52256i;
                                    if (offerToastInfo != null) {
                                        b0.c1 = false;
                                        instamartCartImpl$syncCart$1.f51959a = null;
                                        instamartCartImpl$syncCart$1.b = 15;
                                        if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                            kotlinx.coroutines.flow.j0 j0Var110 = b0Var.C;
                                            in.swiggy.android.imCart.operations.j jVar16 = new in.swiggy.android.imCart.operations.j(null, true);
                                            instamartCartImpl$syncCart$1.f51959a = null;
                                            instamartCartImpl$syncCart$1.b = 16;
                                        }
                                    } else {
                                        j0Var2 = b0Var.R;
                                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                                        instamartCartImpl$syncCart$1.f51959a = null;
                                        instamartCartImpl$syncCart$1.b = 14;
                                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                            b0.c1 = false;
                                            instamartCartImpl$syncCart$1.f51959a = null;
                                            instamartCartImpl$syncCart$1.b = 15;
                                            if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                                kotlinx.coroutines.flow.j0 j0Var111 = b0Var.C;
                                                in.swiggy.android.imCart.operations.j jVar17 = new in.swiggy.android.imCart.operations.j(null, true);
                                                instamartCartImpl$syncCart$1.f51959a = null;
                                                instamartCartImpl$syncCart$1.b = 16;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 10:
                in.swiggy.android.imCart.data.f fVar4 = instamartCartImpl$syncCart$1.f51959a;
                kotlin.l.b(obj);
                fVar = fVar4;
                b0Var = b0Var3;
                kotlinx.coroutines.flow.q0 q0Var19 = b0Var.T;
                in.swiggy.android.imCart.models.discount.e eVar9 = ((in.swiggy.android.imCart.data.e) fVar).f52250c;
                instamartCartImpl$syncCart$1.f51959a = fVar;
                instamartCartImpl$syncCart$1.b = 11;
                q0Var19.k(eVar9);
                if (Unit.f87273a != coroutineSingletons) {
                    kotlinx.coroutines.flow.q0 q0Var110 = b0Var.V;
                    Map map5 = ((in.swiggy.android.imCart.data.e) fVar).f52251d;
                    instamartCartImpl$syncCart$1.f51959a = fVar;
                    instamartCartImpl$syncCart$1.b = 12;
                    q0Var110.k(map5);
                    if (Unit.f87273a != coroutineSingletons) {
                        eVar = (in.swiggy.android.imCart.data.e) fVar;
                        if (eVar.f52258k != CartSyncSource.ClearCart) {
                            eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                            offerToastInfo = eVar2.f52256i;
                            if (offerToastInfo != null) {
                                b0.c1 = false;
                                instamartCartImpl$syncCart$1.f51959a = null;
                                instamartCartImpl$syncCart$1.b = 15;
                                if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                    kotlinx.coroutines.flow.j0 j0Var112 = b0Var.C;
                                    in.swiggy.android.imCart.operations.j jVar18 = new in.swiggy.android.imCart.operations.j(null, true);
                                    instamartCartImpl$syncCart$1.f51959a = null;
                                    instamartCartImpl$syncCart$1.b = 16;
                                }
                            } else {
                                j0Var2 = b0Var.R;
                                offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                                instamartCartImpl$syncCart$1.f51959a = null;
                                instamartCartImpl$syncCart$1.b = 14;
                                if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                    b0.c1 = false;
                                    instamartCartImpl$syncCart$1.f51959a = null;
                                    instamartCartImpl$syncCart$1.b = 15;
                                    if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                        kotlinx.coroutines.flow.j0 j0Var113 = b0Var.C;
                                        in.swiggy.android.imCart.operations.j jVar19 = new in.swiggy.android.imCart.operations.j(null, true);
                                        instamartCartImpl$syncCart$1.f51959a = null;
                                        instamartCartImpl$syncCart$1.b = 16;
                                    }
                                }
                            }
                        } else {
                            kotlinx.coroutines.flow.q0 q0Var111 = b0Var.X;
                            list2 = eVar.f52257j;
                            if (list2 != null) {
                                objI0 = EmptySet.f87282a;
                            } else {
                                objI0 = EmptySet.f87282a;
                            }
                            instamartCartImpl$syncCart$1.f51959a = fVar;
                            instamartCartImpl$syncCart$1.b = 13;
                            q0Var111.k(objI0);
                            if (Unit.f87273a != coroutineSingletons) {
                                eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                                offerToastInfo = eVar2.f52256i;
                                if (offerToastInfo != null) {
                                    b0.c1 = false;
                                    instamartCartImpl$syncCart$1.f51959a = null;
                                    instamartCartImpl$syncCart$1.b = 15;
                                    if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                        kotlinx.coroutines.flow.j0 j0Var114 = b0Var.C;
                                        in.swiggy.android.imCart.operations.j jVar110 = new in.swiggy.android.imCart.operations.j(null, true);
                                        instamartCartImpl$syncCart$1.f51959a = null;
                                        instamartCartImpl$syncCart$1.b = 16;
                                    }
                                } else {
                                    j0Var2 = b0Var.R;
                                    offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                                    instamartCartImpl$syncCart$1.f51959a = null;
                                    instamartCartImpl$syncCart$1.b = 14;
                                    if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                        b0.c1 = false;
                                        instamartCartImpl$syncCart$1.f51959a = null;
                                        instamartCartImpl$syncCart$1.b = 15;
                                        if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                            kotlinx.coroutines.flow.j0 j0Var115 = b0Var.C;
                                            in.swiggy.android.imCart.operations.j jVar111 = new in.swiggy.android.imCart.operations.j(null, true);
                                            instamartCartImpl$syncCart$1.f51959a = null;
                                            instamartCartImpl$syncCart$1.b = 16;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 11:
                in.swiggy.android.imCart.data.f fVar5 = instamartCartImpl$syncCart$1.f51959a;
                kotlin.l.b(obj);
                fVar = fVar5;
                b0Var = b0Var3;
                kotlinx.coroutines.flow.q0 q0Var112 = b0Var.V;
                Map map6 = ((in.swiggy.android.imCart.data.e) fVar).f52251d;
                instamartCartImpl$syncCart$1.f51959a = fVar;
                instamartCartImpl$syncCart$1.b = 12;
                q0Var112.k(map6);
                if (Unit.f87273a != coroutineSingletons) {
                    eVar = (in.swiggy.android.imCart.data.e) fVar;
                    if (eVar.f52258k != CartSyncSource.ClearCart) {
                        eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                        offerToastInfo = eVar2.f52256i;
                        if (offerToastInfo != null) {
                            b0.c1 = false;
                            instamartCartImpl$syncCart$1.f51959a = null;
                            instamartCartImpl$syncCart$1.b = 15;
                            if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                kotlinx.coroutines.flow.j0 j0Var116 = b0Var.C;
                                in.swiggy.android.imCart.operations.j jVar112 = new in.swiggy.android.imCart.operations.j(null, true);
                                instamartCartImpl$syncCart$1.f51959a = null;
                                instamartCartImpl$syncCart$1.b = 16;
                            }
                        } else {
                            j0Var2 = b0Var.R;
                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                            instamartCartImpl$syncCart$1.f51959a = null;
                            instamartCartImpl$syncCart$1.b = 14;
                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                b0.c1 = false;
                                instamartCartImpl$syncCart$1.f51959a = null;
                                instamartCartImpl$syncCart$1.b = 15;
                                if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                    kotlinx.coroutines.flow.j0 j0Var117 = b0Var.C;
                                    in.swiggy.android.imCart.operations.j jVar113 = new in.swiggy.android.imCart.operations.j(null, true);
                                    instamartCartImpl$syncCart$1.f51959a = null;
                                    instamartCartImpl$syncCart$1.b = 16;
                                }
                            }
                        }
                    } else {
                        kotlinx.coroutines.flow.q0 q0Var113 = b0Var.X;
                        list2 = eVar.f52257j;
                        if (list2 != null) {
                            objI0 = EmptySet.f87282a;
                        } else {
                            objI0 = EmptySet.f87282a;
                        }
                        instamartCartImpl$syncCart$1.f51959a = fVar;
                        instamartCartImpl$syncCart$1.b = 13;
                        q0Var113.k(objI0);
                        if (Unit.f87273a != coroutineSingletons) {
                            eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                            offerToastInfo = eVar2.f52256i;
                            if (offerToastInfo != null) {
                                b0.c1 = false;
                                instamartCartImpl$syncCart$1.f51959a = null;
                                instamartCartImpl$syncCart$1.b = 15;
                                if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                    kotlinx.coroutines.flow.j0 j0Var118 = b0Var.C;
                                    in.swiggy.android.imCart.operations.j jVar114 = new in.swiggy.android.imCart.operations.j(null, true);
                                    instamartCartImpl$syncCart$1.f51959a = null;
                                    instamartCartImpl$syncCart$1.b = 16;
                                }
                            } else {
                                j0Var2 = b0Var.R;
                                offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                                instamartCartImpl$syncCart$1.f51959a = null;
                                instamartCartImpl$syncCart$1.b = 14;
                                if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                    b0.c1 = false;
                                    instamartCartImpl$syncCart$1.f51959a = null;
                                    instamartCartImpl$syncCart$1.b = 15;
                                    if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                        kotlinx.coroutines.flow.j0 j0Var119 = b0Var.C;
                                        in.swiggy.android.imCart.operations.j jVar115 = new in.swiggy.android.imCart.operations.j(null, true);
                                        instamartCartImpl$syncCart$1.f51959a = null;
                                        instamartCartImpl$syncCart$1.b = 16;
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 12:
                in.swiggy.android.imCart.data.f fVar6 = instamartCartImpl$syncCart$1.f51959a;
                kotlin.l.b(obj);
                fVar = fVar6;
                b0Var = b0Var3;
                eVar = (in.swiggy.android.imCart.data.e) fVar;
                if (eVar.f52258k != CartSyncSource.ClearCart) {
                    kotlinx.coroutines.flow.q0 q0Var114 = b0Var.X;
                    list2 = eVar.f52257j;
                    if (list2 != null) {
                        objI0 = EmptySet.f87282a;
                    } else {
                        objI0 = EmptySet.f87282a;
                    }
                    instamartCartImpl$syncCart$1.f51959a = fVar;
                    instamartCartImpl$syncCart$1.b = 13;
                    q0Var114.k(objI0);
                    if (Unit.f87273a != coroutineSingletons) {
                        eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                        offerToastInfo = eVar2.f52256i;
                        if (offerToastInfo != null) {
                            b0.c1 = false;
                            instamartCartImpl$syncCart$1.f51959a = null;
                            instamartCartImpl$syncCart$1.b = 15;
                            if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                kotlinx.coroutines.flow.j0 j0Var1110 = b0Var.C;
                                in.swiggy.android.imCart.operations.j jVar116 = new in.swiggy.android.imCart.operations.j(null, true);
                                instamartCartImpl$syncCart$1.f51959a = null;
                                instamartCartImpl$syncCart$1.b = 16;
                            }
                        } else {
                            j0Var2 = b0Var.R;
                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                            instamartCartImpl$syncCart$1.f51959a = null;
                            instamartCartImpl$syncCart$1.b = 14;
                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                b0.c1 = false;
                                instamartCartImpl$syncCart$1.f51959a = null;
                                instamartCartImpl$syncCart$1.b = 15;
                                if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                    kotlinx.coroutines.flow.j0 j0Var1111 = b0Var.C;
                                    in.swiggy.android.imCart.operations.j jVar117 = new in.swiggy.android.imCart.operations.j(null, true);
                                    instamartCartImpl$syncCart$1.f51959a = null;
                                    instamartCartImpl$syncCart$1.b = 16;
                                }
                            }
                        }
                    }
                    break;
                } else {
                    eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                    offerToastInfo = eVar2.f52256i;
                    if (offerToastInfo != null) {
                        b0.c1 = false;
                        instamartCartImpl$syncCart$1.f51959a = null;
                        instamartCartImpl$syncCart$1.b = 15;
                        if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                            kotlinx.coroutines.flow.j0 j0Var1112 = b0Var.C;
                            in.swiggy.android.imCart.operations.j jVar118 = new in.swiggy.android.imCart.operations.j(null, true);
                            instamartCartImpl$syncCart$1.f51959a = null;
                            instamartCartImpl$syncCart$1.b = 16;
                        }
                    } else {
                        j0Var2 = b0Var.R;
                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                        instamartCartImpl$syncCart$1.f51959a = null;
                        instamartCartImpl$syncCart$1.b = 14;
                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                            b0.c1 = false;
                            instamartCartImpl$syncCart$1.f51959a = null;
                            instamartCartImpl$syncCart$1.b = 15;
                            if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                                kotlinx.coroutines.flow.j0 j0Var1113 = b0Var.C;
                                in.swiggy.android.imCart.operations.j jVar119 = new in.swiggy.android.imCart.operations.j(null, true);
                                instamartCartImpl$syncCart$1.f51959a = null;
                                instamartCartImpl$syncCart$1.b = 16;
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 13:
                in.swiggy.android.imCart.data.f fVar7 = instamartCartImpl$syncCart$1.f51959a;
                kotlin.l.b(obj);
                fVar = fVar7;
                b0Var = b0Var3;
                eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                offerToastInfo = eVar2.f52256i;
                if (offerToastInfo != null) {
                    j0Var2 = b0Var.R;
                    offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfo, null, null, null, null, null, null, eVar2.b, null, null, null, 0, 1983, null);
                    instamartCartImpl$syncCart$1.f51959a = null;
                    instamartCartImpl$syncCart$1.b = 14;
                    if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                        b0.c1 = false;
                        instamartCartImpl$syncCart$1.f51959a = null;
                        instamartCartImpl$syncCart$1.b = 15;
                        if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                            kotlinx.coroutines.flow.j0 j0Var1114 = b0Var.C;
                            in.swiggy.android.imCart.operations.j jVar1110 = new in.swiggy.android.imCart.operations.j(null, true);
                            instamartCartImpl$syncCart$1.f51959a = null;
                            instamartCartImpl$syncCart$1.b = 16;
                        }
                    }
                    break;
                } else {
                    b0.c1 = false;
                    instamartCartImpl$syncCart$1.f51959a = null;
                    instamartCartImpl$syncCart$1.b = 15;
                    if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                        kotlinx.coroutines.flow.j0 j0Var1115 = b0Var.C;
                        in.swiggy.android.imCart.operations.j jVar1111 = new in.swiggy.android.imCart.operations.j(null, true);
                        instamartCartImpl$syncCart$1.f51959a = null;
                        instamartCartImpl$syncCart$1.b = 16;
                    }
                    break;
                }
                return coroutineSingletons;
            case 14:
                kotlin.l.b(obj);
                b0Var = b0Var3;
                b0.c1 = false;
                instamartCartImpl$syncCart$1.f51959a = null;
                instamartCartImpl$syncCart$1.b = 15;
                if (j0Var3.emit(kVar, instamartCartImpl$syncCart$1) != coroutineSingletons) {
                    kotlinx.coroutines.flow.j0 j0Var1116 = b0Var.C;
                    in.swiggy.android.imCart.operations.j jVar1112 = new in.swiggy.android.imCart.operations.j(null, true);
                    instamartCartImpl$syncCart$1.f51959a = null;
                    instamartCartImpl$syncCart$1.b = 16;
                    break;
                }
                return coroutineSingletons;
            case 15:
                kotlin.l.b(obj);
                b0Var = b0Var3;
                kotlinx.coroutines.flow.j0 j0Var1117 = b0Var.C;
                in.swiggy.android.imCart.operations.j jVar1113 = new in.swiggy.android.imCart.operations.j(null, true);
                instamartCartImpl$syncCart$1.f51959a = null;
                instamartCartImpl$syncCart$1.b = 16;
                break;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
