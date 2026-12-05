package in.swiggy.android.imCart;

import in.swiggy.android.imCart.data.CartSyncSource;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.q1;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1", f = "InstamartCartImpl.kt", l = {603, 621, 622, 627, 632, 633, 634, 636, 639, 644, 646, 647, 648, 649, 653, 665, 665}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartImpl$syncUpdateCartOps$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$BooleanRef f51970a;
    public Ref$ObjectRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Serializable f51971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f51972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f51973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f51974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.koordinates.compass.core.dataModels.j f51975g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ HashMap f51976h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.operations.i f51977i;

    /* JADX INFO: renamed from: in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1$2, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1$2", f = "InstamartCartImpl.kt", l = {666}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f51978a;
        public final /* synthetic */ b0 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ in.swiggy.android.imCart.operations.i f51979c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Ref$BooleanRef f51980d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(b0 b0Var, in.swiggy.android.imCart.operations.i iVar, Ref$BooleanRef ref$BooleanRef, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = b0Var;
            this.f51979c = iVar;
            this.f51980d = ref$BooleanRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass2(this.b, this.f51979c, this.f51980d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f51978a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                kotlinx.coroutines.flow.j0 j0Var = this.b.C;
                in.swiggy.android.imCart.operations.j jVar = new in.swiggy.android.imCart.operations.j(this.f51979c, this.f51980d.f87424a);
                this.f51978a = 1;
                if (j0Var.emit(jVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartImpl$syncUpdateCartOps$1(b0 b0Var, c0 c0Var, in.swiggy.koordinates.compass.core.dataModels.j jVar, HashMap map, in.swiggy.android.imCart.operations.i iVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f51973e = b0Var;
        this.f51974f = c0Var;
        this.f51975g = jVar;
        this.f51976h = map;
        this.f51977i = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCartImpl$syncUpdateCartOps$1(this.f51973e, this.f51974f, this.f51975g, this.f51976h, this.f51977i, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartImpl$syncUpdateCartOps$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x024b  */
    /* JADX WARN: Code duplicated, block: B:102:0x024e A[Catch: all -> 0x0182, CancellationException -> 0x0188, TRY_LEAVE, TryCatch #20 {CancellationException -> 0x0188, all -> 0x0182, blocks: (B:70:0x017e, B:77:0x0191, B:79:0x01a4, B:81:0x01b2, B:93:0x01ec, B:99:0x0247, B:102:0x024e, B:84:0x01bc, B:85:0x01c0, B:87:0x01c6), top: B:244:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0253  */
    /* JADX WARN: Code duplicated, block: B:112:0x0274  */
    /* JADX WARN: Code duplicated, block: B:115:0x0289  */
    /* JADX WARN: Code duplicated, block: B:116:0x028b A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, PHI: r1 r2 r12 r14 r15
  0x028b: PHI (r1v26 in.swiggy.android.imCart.b0) = (r1v23 in.swiggy.android.imCart.b0), (r1v28 in.swiggy.android.imCart.b0) binds: [B:114:0x0287, B:53:0x00f5] A[DONT_GENERATE, DONT_INLINE]
  0x028b: PHI (r2v19 kotlin.jvm.internal.Ref$BooleanRef) = (r2v17 kotlin.jvm.internal.Ref$BooleanRef), (r2v20 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:114:0x0287, B:53:0x00f5] A[DONT_GENERATE, DONT_INLINE]
  0x028b: PHI (r12v21 in.swiggy.android.imCart.operations.i) = (r12v19 in.swiggy.android.imCart.operations.i), (r12v22 in.swiggy.android.imCart.operations.i) binds: [B:114:0x0287, B:53:0x00f5] A[DONT_GENERATE, DONT_INLINE]
  0x028b: PHI (r14v12 kotlin.jvm.internal.Ref$ObjectRef) = (r14v10 kotlin.jvm.internal.Ref$ObjectRef), (r14v13 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:114:0x0287, B:53:0x00f5] A[DONT_GENERATE, DONT_INLINE]
  0x028b: PHI (r15v19 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1) = 
  (r15v17 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
  (r15v20 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
 binds: [B:114:0x0287, B:53:0x00f5] A[DONT_GENERATE, DONT_INLINE], TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x028f A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:120:0x029e A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:128:0x02bc A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, PHI: r1 r2 r12 r14 r15
  0x02bc: PHI (r1v29 in.swiggy.android.imCart.b0) = (r1v26 in.swiggy.android.imCart.b0), (r1v30 in.swiggy.android.imCart.b0) binds: [B:117:0x028d, B:127:0x02ba] A[DONT_GENERATE, DONT_INLINE]
  0x02bc: PHI (r2v21 kotlin.jvm.internal.Ref$BooleanRef) = (r2v19 kotlin.jvm.internal.Ref$BooleanRef), (r2v22 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:117:0x028d, B:127:0x02ba] A[DONT_GENERATE, DONT_INLINE]
  0x02bc: PHI (r12v23 in.swiggy.android.imCart.operations.i) = (r12v21 in.swiggy.android.imCart.operations.i), (r12v24 in.swiggy.android.imCart.operations.i) binds: [B:117:0x028d, B:127:0x02ba] A[DONT_GENERATE, DONT_INLINE]
  0x02bc: PHI (r14v14 kotlin.jvm.internal.Ref$ObjectRef) = (r14v12 kotlin.jvm.internal.Ref$ObjectRef), (r14v15 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:117:0x028d, B:127:0x02ba] A[DONT_GENERATE, DONT_INLINE]
  0x02bc: PHI (r15v21 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1) = 
  (r15v19 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
  (r15v22 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
 binds: [B:117:0x028d, B:127:0x02ba] A[DONT_GENERATE, DONT_INLINE], TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e2 A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, PHI: r1 r2 r12 r14 r15
  0x02e2: PHI (r1v33 in.swiggy.android.imCart.b0) = (r1v29 in.swiggy.android.imCart.b0), (r1v35 in.swiggy.android.imCart.b0) binds: [B:129:0x02de, B:47:0x00d3] A[DONT_GENERATE, DONT_INLINE]
  0x02e2: PHI (r2v24 kotlin.jvm.internal.Ref$BooleanRef) = (r2v21 kotlin.jvm.internal.Ref$BooleanRef), (r2v25 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:129:0x02de, B:47:0x00d3] A[DONT_GENERATE, DONT_INLINE]
  0x02e2: PHI (r12v26 in.swiggy.android.imCart.operations.i) = (r12v23 in.swiggy.android.imCart.operations.i), (r12v27 in.swiggy.android.imCart.operations.i) binds: [B:129:0x02de, B:47:0x00d3] A[DONT_GENERATE, DONT_INLINE]
  0x02e2: PHI (r14v17 kotlin.jvm.internal.Ref$ObjectRef) = (r14v14 kotlin.jvm.internal.Ref$ObjectRef), (r14v18 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:129:0x02de, B:47:0x00d3] A[DONT_GENERATE, DONT_INLINE]
  0x02e2: PHI (r15v24 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1) = 
  (r15v21 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
  (r15v25 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
 binds: [B:129:0x02de, B:47:0x00d3] A[DONT_GENERATE, DONT_INLINE], TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:134:0x02fb A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, PHI: r1 r2 r12 r14 r15
  0x02fb: PHI (r1v36 in.swiggy.android.imCart.b0) = (r1v33 in.swiggy.android.imCart.b0), (r1v38 in.swiggy.android.imCart.b0) binds: [B:132:0x02f7, B:44:0x00c2] A[DONT_GENERATE, DONT_INLINE]
  0x02fb: PHI (r2v26 kotlin.jvm.internal.Ref$BooleanRef) = (r2v24 kotlin.jvm.internal.Ref$BooleanRef), (r2v27 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:132:0x02f7, B:44:0x00c2] A[DONT_GENERATE, DONT_INLINE]
  0x02fb: PHI (r12v28 in.swiggy.android.imCart.operations.i) = (r12v26 in.swiggy.android.imCart.operations.i), (r12v29 in.swiggy.android.imCart.operations.i) binds: [B:132:0x02f7, B:44:0x00c2] A[DONT_GENERATE, DONT_INLINE]
  0x02fb: PHI (r14v19 kotlin.jvm.internal.Ref$ObjectRef) = (r14v17 kotlin.jvm.internal.Ref$ObjectRef), (r14v20 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:132:0x02f7, B:44:0x00c2] A[DONT_GENERATE, DONT_INLINE]
  0x02fb: PHI (r15v26 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1) = 
  (r15v24 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
  (r15v27 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
 binds: [B:132:0x02f7, B:44:0x00c2] A[DONT_GENERATE, DONT_INLINE], TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:136:0x0310  */
    /* JADX WARN: Code duplicated, block: B:137:0x0312 A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, PHI: r1 r2 r12 r14 r15
  0x0312: PHI (r1v39 in.swiggy.android.imCart.b0) = (r1v36 in.swiggy.android.imCart.b0), (r1v41 in.swiggy.android.imCart.b0) binds: [B:135:0x030e, B:41:0x00b1] A[DONT_GENERATE, DONT_INLINE]
  0x0312: PHI (r2v28 kotlin.jvm.internal.Ref$BooleanRef) = (r2v26 kotlin.jvm.internal.Ref$BooleanRef), (r2v29 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:135:0x030e, B:41:0x00b1] A[DONT_GENERATE, DONT_INLINE]
  0x0312: PHI (r12v30 in.swiggy.android.imCart.operations.i) = (r12v28 in.swiggy.android.imCart.operations.i), (r12v31 in.swiggy.android.imCart.operations.i) binds: [B:135:0x030e, B:41:0x00b1] A[DONT_GENERATE, DONT_INLINE]
  0x0312: PHI (r14v21 kotlin.jvm.internal.Ref$ObjectRef) = (r14v19 kotlin.jvm.internal.Ref$ObjectRef), (r14v22 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:135:0x030e, B:41:0x00b1] A[DONT_GENERATE, DONT_INLINE]
  0x0312: PHI (r15v28 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1) = 
  (r15v26 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
  (r15v29 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
 binds: [B:135:0x030e, B:41:0x00b1] A[DONT_GENERATE, DONT_INLINE], TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:139:0x031e A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0328 A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0330 A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0342  */
    /* JADX WARN: Code duplicated, block: B:147:0x0344 A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, PHI: r1 r2 r12 r14 r15
  0x0344: PHI (r1v42 in.swiggy.android.imCart.b0) = (r1v39 in.swiggy.android.imCart.b0), (r1v39 in.swiggy.android.imCart.b0), (r1v44 in.swiggy.android.imCart.b0) binds: [B:138:0x031c, B:145:0x0340, B:38:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x0344: PHI (r2v30 kotlin.jvm.internal.Ref$BooleanRef) = 
  (r2v28 kotlin.jvm.internal.Ref$BooleanRef)
  (r2v28 kotlin.jvm.internal.Ref$BooleanRef)
  (r2v31 kotlin.jvm.internal.Ref$BooleanRef)
 binds: [B:138:0x031c, B:145:0x0340, B:38:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x0344: PHI (r12v32 in.swiggy.android.imCart.operations.i) = 
  (r12v30 in.swiggy.android.imCart.operations.i)
  (r12v30 in.swiggy.android.imCart.operations.i)
  (r12v33 in.swiggy.android.imCart.operations.i)
 binds: [B:138:0x031c, B:145:0x0340, B:38:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x0344: PHI (r14v23 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r14v21 kotlin.jvm.internal.Ref$ObjectRef)
  (r14v21 kotlin.jvm.internal.Ref$ObjectRef)
  (r14v24 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:138:0x031c, B:145:0x0340, B:38:0x00a0] A[DONT_GENERATE, DONT_INLINE]
  0x0344: PHI (r15v30 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1) = 
  (r15v28 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
  (r15v28 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
  (r15v31 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
 binds: [B:138:0x031c, B:145:0x0340, B:38:0x00a0] A[DONT_GENERATE, DONT_INLINE], TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x034e A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0384  */
    /* JADX WARN: Code duplicated, block: B:169:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:172:0x03bf A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:175:0x03d3 A[PHI: r1 r2 r12 r14 r15
  0x03d3: PHI (r1v49 in.swiggy.android.imCart.b0) = (r1v45 in.swiggy.android.imCart.b0), (r1v45 in.swiggy.android.imCart.b0), (r1v51 in.swiggy.android.imCart.b0) binds: [B:177:0x03d8, B:173:0x03cf, B:32:0x007e] A[DONT_GENERATE, DONT_INLINE]
  0x03d3: PHI (r2v35 kotlin.jvm.internal.Ref$BooleanRef) = 
  (r2v32 kotlin.jvm.internal.Ref$BooleanRef)
  (r2v32 kotlin.jvm.internal.Ref$BooleanRef)
  (r2v36 kotlin.jvm.internal.Ref$BooleanRef)
 binds: [B:177:0x03d8, B:173:0x03cf, B:32:0x007e] A[DONT_GENERATE, DONT_INLINE]
  0x03d3: PHI (r12v37 in.swiggy.android.imCart.operations.i) = 
  (r12v34 in.swiggy.android.imCart.operations.i)
  (r12v34 in.swiggy.android.imCart.operations.i)
  (r12v38 in.swiggy.android.imCart.operations.i)
 binds: [B:177:0x03d8, B:173:0x03cf, B:32:0x007e] A[DONT_GENERATE, DONT_INLINE]
  0x03d3: PHI (r14v28 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r14v25 kotlin.jvm.internal.Ref$ObjectRef)
  (r14v25 kotlin.jvm.internal.Ref$ObjectRef)
  (r14v29 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:177:0x03d8, B:173:0x03cf, B:32:0x007e] A[DONT_GENERATE, DONT_INLINE]
  0x03d3: PHI (r15v35 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1) = 
  (r15v32 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
  (r15v32 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
  (r15v36 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
 binds: [B:177:0x03d8, B:173:0x03cf, B:32:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:176:0x03d6 A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x03da A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:180:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:181:0x03f0 A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, PHI: r1 r2 r12 r14 r15
  0x03f0: PHI (r1v52 in.swiggy.android.imCart.b0) = (r1v45 in.swiggy.android.imCart.b0), (r1v54 in.swiggy.android.imCart.b0) binds: [B:179:0x03ec, B:29:0x0071] A[DONT_GENERATE, DONT_INLINE]
  0x03f0: PHI (r2v37 kotlin.jvm.internal.Ref$BooleanRef) = (r2v32 kotlin.jvm.internal.Ref$BooleanRef), (r2v38 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:179:0x03ec, B:29:0x0071] A[DONT_GENERATE, DONT_INLINE]
  0x03f0: PHI (r12v39 in.swiggy.android.imCart.operations.i) = (r12v34 in.swiggy.android.imCart.operations.i), (r12v40 in.swiggy.android.imCart.operations.i) binds: [B:179:0x03ec, B:29:0x0071] A[DONT_GENERATE, DONT_INLINE]
  0x03f0: PHI (r14v30 kotlin.jvm.internal.Ref$ObjectRef) = (r14v25 kotlin.jvm.internal.Ref$ObjectRef), (r14v31 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:179:0x03ec, B:29:0x0071] A[DONT_GENERATE, DONT_INLINE]
  0x03f0: PHI (r15v37 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1) = 
  (r15v32 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
  (r15v38 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
 binds: [B:179:0x03ec, B:29:0x0071] A[DONT_GENERATE, DONT_INLINE], TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:184:0x0400 A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, PHI: r1 r2 r12 r14 r15
  0x0400: PHI (r1v55 in.swiggy.android.imCart.b0) = (r1v52 in.swiggy.android.imCart.b0), (r1v57 in.swiggy.android.imCart.b0) binds: [B:182:0x03fc, B:26:0x0064] A[DONT_GENERATE, DONT_INLINE]
  0x0400: PHI (r2v39 kotlin.jvm.internal.Ref$BooleanRef) = (r2v37 kotlin.jvm.internal.Ref$BooleanRef), (r2v40 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:182:0x03fc, B:26:0x0064] A[DONT_GENERATE, DONT_INLINE]
  0x0400: PHI (r12v41 in.swiggy.android.imCart.operations.i) = (r12v39 in.swiggy.android.imCart.operations.i), (r12v42 in.swiggy.android.imCart.operations.i) binds: [B:182:0x03fc, B:26:0x0064] A[DONT_GENERATE, DONT_INLINE]
  0x0400: PHI (r14v32 kotlin.jvm.internal.Ref$ObjectRef) = (r14v30 kotlin.jvm.internal.Ref$ObjectRef), (r14v33 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:182:0x03fc, B:26:0x0064] A[DONT_GENERATE, DONT_INLINE]
  0x0400: PHI (r15v39 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1) = 
  (r15v37 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
  (r15v40 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
 binds: [B:182:0x03fc, B:26:0x0064] A[DONT_GENERATE, DONT_INLINE], TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x0408 A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0410 A[Catch: all -> 0x02b2, CancellationException -> 0x02b6, TryCatch #13 {CancellationException -> 0x02b6, all -> 0x02b2, blocks: (B:184:0x0400, B:186:0x0408, B:189:0x0412, B:188:0x0410, B:181:0x03f0, B:152:0x0386, B:170:0x03b9, B:172:0x03bf, B:176:0x03d6, B:178:0x03da, B:147:0x0344, B:149:0x034e, B:137:0x0312, B:139:0x031e, B:141:0x0328, B:144:0x0332, B:143:0x0330, B:134:0x02fb, B:131:0x02e2, B:127:0x02ba, B:128:0x02bc, B:116:0x028b, B:118:0x028f, B:120:0x029e, B:113:0x0276), top: B:257:0x0276 }] */
    /* JADX WARN: Code duplicated, block: B:197:0x043b  */
    /* JADX WARN: Code duplicated, block: B:213:0x0466 A[PHI: r1 r2 r5 r12 r14
  0x0466: PHI (r1v65 in.swiggy.android.imCart.b0) = (r1v49 in.swiggy.android.imCart.b0), (r1v62 in.swiggy.android.imCart.b0), (r1v68 in.swiggy.android.imCart.b0) binds: [B:175:0x03d3, B:199:0x0450, B:10:0x0032] A[DONT_GENERATE, DONT_INLINE]
  0x0466: PHI (r2v50 kotlin.jvm.internal.Ref$BooleanRef) = 
  (r2v35 kotlin.jvm.internal.Ref$BooleanRef)
  (r2v48 kotlin.jvm.internal.Ref$BooleanRef)
  (r2v51 kotlin.jvm.internal.Ref$BooleanRef)
 binds: [B:175:0x03d3, B:199:0x0450, B:10:0x0032] A[DONT_GENERATE, DONT_INLINE]
  0x0466: PHI (r5v39 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1) = 
  (r5v32 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
  (r5v38 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
  (r5v0 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
 binds: [B:175:0x03d3, B:199:0x0450, B:10:0x0032] A[DONT_GENERATE, DONT_INLINE]
  0x0466: PHI (r12v48 in.swiggy.android.imCart.operations.i) = 
  (r12v37 in.swiggy.android.imCart.operations.i)
  (r12v46 in.swiggy.android.imCart.operations.i)
  (r12v49 in.swiggy.android.imCart.operations.i)
 binds: [B:175:0x03d3, B:199:0x0450, B:10:0x0032] A[DONT_GENERATE, DONT_INLINE]
  0x0466: PHI (r14v39 kotlin.jvm.internal.Ref$ObjectRef) = 
  (r14v28 kotlin.jvm.internal.Ref$ObjectRef)
  (r14v37 kotlin.jvm.internal.Ref$ObjectRef)
  (r14v40 kotlin.jvm.internal.Ref$ObjectRef)
 binds: [B:175:0x03d3, B:199:0x0450, B:10:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:215:0x046c  */
    /* JADX WARN: Code duplicated, block: B:232:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:235:0x04c6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x005a A[PHI: r1 r2 r12 r14 r15
  0x005a: PHI (r1v58 in.swiggy.android.imCart.b0) = (r1v55 in.swiggy.android.imCart.b0), (r1v60 in.swiggy.android.imCart.b0) binds: [B:190:0x041e, B:22:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x005a: PHI (r2v41 kotlin.jvm.internal.Ref$BooleanRef) = (r2v39 kotlin.jvm.internal.Ref$BooleanRef), (r2v46 kotlin.jvm.internal.Ref$BooleanRef) binds: [B:190:0x041e, B:22:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x005a: PHI (r12v43 in.swiggy.android.imCart.operations.i) = (r12v41 in.swiggy.android.imCart.operations.i), (r12v44 in.swiggy.android.imCart.operations.i) binds: [B:190:0x041e, B:22:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x005a: PHI (r14v34 kotlin.jvm.internal.Ref$ObjectRef) = (r14v32 kotlin.jvm.internal.Ref$ObjectRef), (r14v35 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:190:0x041e, B:22:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x005a: PHI (r15v41 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1) = 
  (r15v39 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
  (r15v42 in.swiggy.android.imCart.InstamartCartImpl$syncUpdateCartOps$1)
 binds: [B:190:0x041e, B:22:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:244:0x017e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x0154 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x01e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:? A[LOOP:0: B:85:0x01c0->B:260:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x018e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0191 A[Catch: all -> 0x0182, CancellationException -> 0x0188, TryCatch #20 {CancellationException -> 0x0188, all -> 0x0182, blocks: (B:70:0x017e, B:77:0x0191, B:79:0x01a4, B:81:0x01b2, B:93:0x01ec, B:99:0x0247, B:102:0x024e, B:84:0x01bc, B:85:0x01c0, B:87:0x01c6), top: B:244:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01a4 A[Catch: all -> 0x0182, CancellationException -> 0x0188, TryCatch #20 {CancellationException -> 0x0188, all -> 0x0182, blocks: (B:70:0x017e, B:77:0x0191, B:79:0x01a4, B:81:0x01b2, B:93:0x01ec, B:99:0x0247, B:102:0x024e, B:84:0x01bc, B:85:0x01c0, B:87:0x01c6), top: B:244:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01bc A[Catch: all -> 0x0182, CancellationException -> 0x0188, TryCatch #20 {CancellationException -> 0x0188, all -> 0x0182, blocks: (B:70:0x017e, B:77:0x0191, B:79:0x01a4, B:81:0x01b2, B:93:0x01ec, B:99:0x0247, B:102:0x024e, B:84:0x01bc, B:85:0x01c0, B:87:0x01c6), top: B:244:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:87:0x01c6 A[Catch: all -> 0x0182, CancellationException -> 0x0188, TryCatch #20 {CancellationException -> 0x0188, all -> 0x0182, blocks: (B:70:0x017e, B:77:0x0191, B:79:0x01a4, B:81:0x01b2, B:93:0x01ec, B:99:0x0247, B:102:0x024e, B:84:0x01bc, B:85:0x01c0, B:87:0x01c6), top: B:244:0x017e }] */
    /* JADX WARN: Code duplicated, block: B:91:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:96:0x022f A[Catch: all -> 0x03a4, CancellationException -> 0x03ab, TRY_ENTER, TryCatch #19 {CancellationException -> 0x03ab, all -> 0x03a4, blocks: (B:68:0x0154, B:97:0x0233, B:105:0x0254, B:96:0x022f), top: B:246:0x0154 }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0247 A[Catch: all -> 0x0182, CancellationException -> 0x0188, TRY_ENTER, TryCatch #20 {CancellationException -> 0x0188, all -> 0x0182, blocks: (B:70:0x017e, B:77:0x0191, B:79:0x01a4, B:81:0x01b2, B:93:0x01ec, B:99:0x0247, B:102:0x024e, B:84:0x01bc, B:85:0x01c0, B:87:0x01c6), top: B:244:0x017e }] */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0484, code lost:
    
        if (kotlinx.coroutines.n.D(r0, r3, r5) == r11) goto L235;
     */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0038: MOVE (r14 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:57), block:B:12:0x0038 */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x003e: MOVE (r14 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:63), block:B:15:0x003e */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Ref$ObjectRef ref$ObjectRef;
        Ref$ObjectRef ref$ObjectRef2;
        b0 b0Var;
        Ref$BooleanRef ref$BooleanRef;
        q1 q1Var;
        AnonymousClass2 anonymousClass2;
        Ref$ObjectRef ref$ObjectRef3;
        Object objE;
        Ref$BooleanRef ref$BooleanRef2;
        Ref$BooleanRef ref$BooleanRef3;
        Object obj2;
        InstamartCartImpl$syncUpdateCartOps$1 instamartCartImpl$syncUpdateCartOps$1;
        in.swiggy.android.imCart.operations.c cVar;
        Iterable iterableG;
        ArrayList arrayListJ0;
        in.swiggy.android.imCart.operations.f fVar;
        String strD;
        in.swiggy.android.imCart.data.l lVarA;
        in.swiggy.android.imCart.data.l lVar;
        List listE;
        Iterator it;
        kotlinx.coroutines.flow.j0 j0Var;
        in.swiggy.android.imCart.operations.a aVar;
        kotlinx.coroutines.flow.q0 q0Var;
        Boolean boolF;
        in.swiggy.android.imCart.models.discount.e eVarH;
        Map map;
        List listF;
        Object objI0;
        OfferToastInfo offerToastInfoD;
        kotlinx.coroutines.flow.j0 j0Var2;
        OfferToastInfo offerToastInfoCopy$default;
        Object obj3;
        in.swiggy.android.imCart.models.discount.e eVar;
        l lVar2;
        List list;
        Object objI1;
        Ref$BooleanRef ref$BooleanRef4;
        EmptyList emptyListG;
        j jVar;
        InstamartCartImpl$syncUpdateCartOps$1 instamartCartImpl$syncUpdateCartOps$2 = this;
        b0 b0Var2 = instamartCartImpl$syncUpdateCartOps$2.f51973e;
        kotlinx.coroutines.flow.j0 j0Var3 = b0Var2.A;
        kotlinx.coroutines.flow.q0 q0Var2 = b0Var2.X;
        kotlinx.coroutines.flow.q0 q0Var3 = b0Var2.V;
        kotlinx.coroutines.flow.q0 q0Var4 = b0Var2.T;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = instamartCartImpl$syncUpdateCartOps$2.f51972d;
        in.swiggy.android.imCart.operations.i iVar = instamartCartImpl$syncUpdateCartOps$2.f51977i;
        try {
            switch (i2) {
                case 0:
                    kotlin.l.b(obj);
                    Ref$BooleanRef ref$BooleanRef5 = new Ref$BooleanRef();
                    ref$ObjectRef3 = new Ref$ObjectRef();
                    try {
                        in.swiggy.android.imCart.data.a aVar2 = b0Var2.f52004a;
                        in.swiggy.android.imCart.data.i iVarA = instamartCartImpl$syncUpdateCartOps$2.f51974f.a();
                        in.swiggy.koordinates.compass.core.dataModels.j jVar2 = instamartCartImpl$syncUpdateCartOps$2.f51975g;
                        HashMap map2 = instamartCartImpl$syncUpdateCartOps$2.f51976h;
                        instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef5;
                        instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef3;
                        instamartCartImpl$syncUpdateCartOps$2.f51971c = ref$ObjectRef3;
                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 1;
                        objE = aVar2.e(iVarA, jVar2, map2, iVar, instamartCartImpl$syncUpdateCartOps$2);
                        if (objE != coroutineSingletons) {
                            ref$BooleanRef2 = ref$BooleanRef5;
                            ref$ObjectRef2 = ref$ObjectRef3;
                            try {
                                ref$ObjectRef3.f87429a = objE;
                                obj2 = ref$ObjectRef2.f87429a;
                                if (obj2 instanceof in.swiggy.android.imCart.data.e) {
                                    try {
                                        b0Var2.p = ((in.swiggy.android.imCart.data.e) obj2).b();
                                        b0Var2.q = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).i();
                                        b0Var2.r = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).a();
                                        b0Var2.s = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).j();
                                        if (iVar instanceof in.swiggy.android.imCart.operations.c) {
                                            try {
                                                cVar = (in.swiggy.android.imCart.operations.c) iVar;
                                            } catch (CancellationException e2) {
                                                e = e2;
                                                throw e;
                                            } catch (Throwable th) {
                                                th = th;
                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$2;
                                                ref$BooleanRef = ref$BooleanRef2;
                                                b0Var = b0Var2;
                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                    b0Var.T(iVar);
                                                }
                                                q1Var = q1.f88180a;
                                                anonymousClass2 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = th;
                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 17;
                                                if (kotlinx.coroutines.n.D(q1Var, anonymousClass2, instamartCartImpl$syncUpdateCartOps$2) == coroutineSingletons) {
                                                    return coroutineSingletons;
                                                }
                                                throw th;
                                            }
                                        } else {
                                            cVar = null;
                                        }
                                        if (cVar != null) {
                                            lVarA = cVar.a();
                                            if (Intrinsics.e(b0Var2.L, ((in.swiggy.android.imCart.operations.c) iVar).c())) {
                                                listE = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).e();
                                                if ((listE instanceof Collection) || !listE.isEmpty()) {
                                                    it = listE.iterator();
                                                    while (true) {
                                                        if (it.hasNext()) {
                                                            if (Intrinsics.e(((in.swiggy.android.imCart.operations.f) it.next()).b().i().getSpinId(), lVarA.i().getSpinId())) {
                                                                lVar = null;
                                                            }
                                                        }
                                                    }
                                                }
                                                lVar = lVarA;
                                            } else {
                                                lVar = null;
                                            }
                                            if (lVar != null || (iterableG = kotlin.collections.z.c(new in.swiggy.android.imCart.operations.f(lVar.e(), in.swiggy.android.imCart.data.l.a(lVar, 0, null, null, null, 0, null, null, null, null, null, 65533), lVar.f(), null, false, false, null, false, false, null, 2040))) == null) {
                                                iterableG = kotlin.collections.a0.g();
                                            }
                                        } else {
                                            iterableG = kotlin.collections.a0.g();
                                        }
                                        arrayListJ0 = CollectionsKt.j0(iterableG, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).e());
                                        if (iVar instanceof in.swiggy.android.imCart.operations.f) {
                                            fVar = (in.swiggy.android.imCart.operations.f) iVar;
                                        } else {
                                            fVar = null;
                                        }
                                        if (fVar != null) {
                                            strD = fVar.d();
                                        } else {
                                            strD = null;
                                        }
                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef2;
                                        instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 2;
                                        b0Var = b0Var2;
                                        try {
                                            iVar = iVar;
                                            ref$BooleanRef3 = ref$BooleanRef2;
                                            instamartCartImpl$syncUpdateCartOps$1 = this;
                                            try {
                                                if (b0Var.n(arrayListJ0, false, strD, true, this) != coroutineSingletons) {
                                                    ref$BooleanRef = ref$BooleanRef3;
                                                    try {
                                                        j0Var = b0Var.F;
                                                        aVar = in.swiggy.android.imCart.operations.a.f52409a;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 3;
                                                        if (j0Var.emit(aVar, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                            if (iVar instanceof in.swiggy.android.imCart.operations.c) {
                                                                b0Var.R((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a);
                                                                q0Var = b0Var.M;
                                                                boolF = in.swiggy.android.feature.logout.a.f(((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c());
                                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 5;
                                                                if (q0Var.emit(boolF, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                    eVarH = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).h();
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 6;
                                                                    if (q0Var4.emit(eVarH, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                        map = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f52251d;
                                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 7;
                                                                        if (q0Var3.emit(map, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                            if (((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).g() == CartSyncSource.ClearCart) {
                                                                                listF = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f();
                                                                                if (listF != null || (objI0 = CollectionsKt.I0(listF)) == null) {
                                                                                    objI0 = EmptySet.f87282a;
                                                                                }
                                                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 8;
                                                                                if (q0Var2.emit(objI0, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                                    offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                                                                    if (offerToastInfoD != null) {
                                                                                        j0Var2 = b0Var.R;
                                                                                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                                                                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                                        }
                                                                                    }
                                                                                    ref$BooleanRef.f87424a = true;
                                                                                    obj3 = ref$ObjectRef2.f87429a;
                                                                                    if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                                                                        lVar2 = l.f52373a;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                                                                        if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                                b0Var.T(iVar);
                                                                                            }
                                                                                            q1 q1Var2 = q1.f88180a;
                                                                                            AnonymousClass2 anonymousClass3 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                                            break;
                                                                                        }
                                                                                    } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                                                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                            b0Var.T(iVar);
                                                                                        }
                                                                                        q1 q1Var3 = q1.f88180a;
                                                                                        AnonymousClass2 anonymousClass4 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                                        break;
                                                                                    } else {
                                                                                        eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                                                                        if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                                                            if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                                                list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                                                                if (list != null) {
                                                                                                    objI1 = EmptySet.f87282a;
                                                                                                } else {
                                                                                                    objI1 = EmptySet.f87282a;
                                                                                                }
                                                                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                                                                if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                                                    ref$BooleanRef4 = ref$BooleanRef;
                                                                                                    emptyListG = kotlin.collections.a0.g();
                                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                                                    if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                                                                        ref$BooleanRef = ref$BooleanRef4;
                                                                                                        b0Var.q = null;
                                                                                                        b0Var.r = null;
                                                                                                        b0Var.s = null;
                                                                                                        jVar = j.f52371a;
                                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                                                                        instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                                                                        if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                                                b0Var.T(iVar);
                                                                                                            }
                                                                                                            q1 q1Var4 = q1.f88180a;
                                                                                                            AnonymousClass2 anonymousClass5 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                                                                if (offerToastInfoD != null) {
                                                                                    j0Var2 = b0Var.R;
                                                                                    offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                                                                    if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                                    }
                                                                                }
                                                                                ref$BooleanRef.f87424a = true;
                                                                                obj3 = ref$ObjectRef2.f87429a;
                                                                                if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                                                                    lVar2 = l.f52373a;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                                                                    if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                            b0Var.T(iVar);
                                                                                        }
                                                                                        q1 q1Var5 = q1.f88180a;
                                                                                        AnonymousClass2 anonymousClass6 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                                        break;
                                                                                    }
                                                                                } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                        b0Var.T(iVar);
                                                                                    }
                                                                                    q1 q1Var6 = q1.f88180a;
                                                                                    AnonymousClass2 anonymousClass7 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                                    break;
                                                                                } else {
                                                                                    eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                                                                    if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                                                        if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                                            list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                                                            if (list != null || (objI1 = CollectionsKt.I0(list)) == null) {
                                                                                                objI1 = EmptySet.f87282a;
                                                                                            }
                                                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                                                            if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                                                ref$BooleanRef4 = ref$BooleanRef;
                                                                                                try {
                                                                                                    emptyListG = kotlin.collections.a0.g();
                                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                                                    try {
                                                                                                        if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                                                                            ref$BooleanRef = ref$BooleanRef4;
                                                                                                            try {
                                                                                                                try {
                                                                                                                    b0Var.q = null;
                                                                                                                    b0Var.r = null;
                                                                                                                    b0Var.s = null;
                                                                                                                    jVar = j.f52371a;
                                                                                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                                                                                    instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                                                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                                                                                    if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                                                            b0Var.T(iVar);
                                                                                                                        }
                                                                                                                        q1 q1Var7 = q1.f88180a;
                                                                                                                        AnonymousClass2 anonymousClass8 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                                                                    }
                                                                                                                } catch (CancellationException e3) {
                                                                                                                    throw e3;
                                                                                                                }
                                                                                                            } catch (Throwable th2) {
                                                                                                                th = th2;
                                                                                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                                                    b0Var.T(iVar);
                                                                                                                }
                                                                                                                q1Var = q1.f88180a;
                                                                                                                anonymousClass2 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = th;
                                                                                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 17;
                                                                                                                if (kotlinx.coroutines.n.D(q1Var, anonymousClass2, instamartCartImpl$syncUpdateCartOps$2) == coroutineSingletons) {
                                                                                                                    throw th;
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    } catch (CancellationException e4) {
                                                                                                        e = e4;
                                                                                                        throw e;
                                                                                                    } catch (Throwable th3) {
                                                                                                        th = th3;
                                                                                                        ref$BooleanRef = ref$BooleanRef4;
                                                                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                                            b0Var.T(iVar);
                                                                                                        }
                                                                                                        q1Var = q1.f88180a;
                                                                                                        anonymousClass2 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = th;
                                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 17;
                                                                                                        if (kotlinx.coroutines.n.D(q1Var, anonymousClass2, instamartCartImpl$syncUpdateCartOps$2) == coroutineSingletons) {
                                                                                                            throw th;
                                                                                                        }
                                                                                                    }
                                                                                                } catch (CancellationException e5) {
                                                                                                    e = e5;
                                                                                                } catch (Throwable th4) {
                                                                                                    th = th4;
                                                                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                if (!Intrinsics.e(b0Var.L, ((in.swiggy.android.imCart.operations.c) iVar).c())) {
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 4;
                                                                    if (b0.g(b0Var, (in.swiggy.android.imCart.operations.c) iVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                    }
                                                                }
                                                                b0Var.L = null;
                                                                b0Var.R((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a);
                                                                q0Var = b0Var.M;
                                                                boolF = in.swiggy.android.feature.logout.a.f(((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c());
                                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 5;
                                                                if (q0Var.emit(boolF, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                    eVarH = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).h();
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 6;
                                                                    if (q0Var4.emit(eVarH, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                        map = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f52251d;
                                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 7;
                                                                        if (q0Var3.emit(map, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                            if (((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).g() == CartSyncSource.ClearCart) {
                                                                                listF = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f();
                                                                                if (listF != null) {
                                                                                    objI0 = EmptySet.f87282a;
                                                                                } else {
                                                                                    objI0 = EmptySet.f87282a;
                                                                                }
                                                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 8;
                                                                                if (q0Var2.emit(objI0, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                                    offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                                                                    if (offerToastInfoD != null) {
                                                                                        j0Var2 = b0Var.R;
                                                                                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                                                                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                                        }
                                                                                    }
                                                                                    ref$BooleanRef.f87424a = true;
                                                                                    obj3 = ref$ObjectRef2.f87429a;
                                                                                    if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                                                                        lVar2 = l.f52373a;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                                                                        if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                                b0Var.T(iVar);
                                                                                            }
                                                                                            q1 q1Var8 = q1.f88180a;
                                                                                            AnonymousClass2 anonymousClass9 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                                            break;
                                                                                        }
                                                                                    } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                                                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                            b0Var.T(iVar);
                                                                                        }
                                                                                        q1 q1Var9 = q1.f88180a;
                                                                                        AnonymousClass2 anonymousClass10 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                                        break;
                                                                                    } else {
                                                                                        eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                                                                        if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                                                            if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                                                list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                                                                if (list != null) {
                                                                                                    objI1 = EmptySet.f87282a;
                                                                                                } else {
                                                                                                    objI1 = EmptySet.f87282a;
                                                                                                }
                                                                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                                                                if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                                                    ref$BooleanRef4 = ref$BooleanRef;
                                                                                                    emptyListG = kotlin.collections.a0.g();
                                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                                                    if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                                                                        ref$BooleanRef = ref$BooleanRef4;
                                                                                                        b0Var.q = null;
                                                                                                        b0Var.r = null;
                                                                                                        b0Var.s = null;
                                                                                                        jVar = j.f52371a;
                                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                                                                        instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                                                                        if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                                                b0Var.T(iVar);
                                                                                                            }
                                                                                                            q1 q1Var10 = q1.f88180a;
                                                                                                            AnonymousClass2 anonymousClass11 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                                                                if (offerToastInfoD != null) {
                                                                                    j0Var2 = b0Var.R;
                                                                                    offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                                                                    if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                                    }
                                                                                }
                                                                                ref$BooleanRef.f87424a = true;
                                                                                obj3 = ref$ObjectRef2.f87429a;
                                                                                if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                                                                    lVar2 = l.f52373a;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                                                                    if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                            b0Var.T(iVar);
                                                                                        }
                                                                                        q1 q1Var11 = q1.f88180a;
                                                                                        AnonymousClass2 anonymousClass12 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                                        break;
                                                                                    }
                                                                                } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                        b0Var.T(iVar);
                                                                                    }
                                                                                    q1 q1Var12 = q1.f88180a;
                                                                                    AnonymousClass2 anonymousClass13 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                                    break;
                                                                                } else {
                                                                                    eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                                                                    if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                                                        if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                                            list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                                                            if (list != null) {
                                                                                                objI1 = EmptySet.f87282a;
                                                                                            } else {
                                                                                                objI1 = EmptySet.f87282a;
                                                                                            }
                                                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                                                            if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                                                ref$BooleanRef4 = ref$BooleanRef;
                                                                                                emptyListG = kotlin.collections.a0.g();
                                                                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                                                if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                                                                    ref$BooleanRef = ref$BooleanRef4;
                                                                                                    b0Var.q = null;
                                                                                                    b0Var.r = null;
                                                                                                    b0Var.s = null;
                                                                                                    jVar = j.f52371a;
                                                                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                                                                    instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                                                                    if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                                            b0Var.T(iVar);
                                                                                                        }
                                                                                                        q1 q1Var13 = q1.f88180a;
                                                                                                        AnonymousClass2 anonymousClass14 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } catch (CancellationException e6) {
                                                        throw e6;
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                            b0Var.T(iVar);
                                                        }
                                                        q1Var = q1.f88180a;
                                                        anonymousClass2 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = th;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 17;
                                                        if (kotlinx.coroutines.n.D(q1Var, anonymousClass2, instamartCartImpl$syncUpdateCartOps$2) == coroutineSingletons) {
                                                            return coroutineSingletons;
                                                        }
                                                        throw th;
                                                    }
                                                }
                                            } catch (CancellationException e7) {
                                                e = e7;
                                                throw e;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                ref$BooleanRef = ref$BooleanRef3;
                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                    b0Var.T(iVar);
                                                }
                                                q1Var = q1.f88180a;
                                                anonymousClass2 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = th;
                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 17;
                                                if (kotlinx.coroutines.n.D(q1Var, anonymousClass2, instamartCartImpl$syncUpdateCartOps$2) == coroutineSingletons) {
                                                    return coroutineSingletons;
                                                }
                                                throw th;
                                            }
                                        } catch (CancellationException e8) {
                                            e = e8;
                                            instamartCartImpl$syncUpdateCartOps$1 = this;
                                            ref$BooleanRef3 = ref$BooleanRef2;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            instamartCartImpl$syncUpdateCartOps$1 = this;
                                            iVar = iVar;
                                            ref$BooleanRef3 = ref$BooleanRef2;
                                        }
                                    } catch (CancellationException e9) {
                                        e = e9;
                                        instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                                        ref$BooleanRef3 = ref$BooleanRef2;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                                        iVar = iVar;
                                        ref$BooleanRef3 = ref$BooleanRef2;
                                        b0Var = b0Var2;
                                    }
                                    break;
                                } else {
                                    instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                                    iVar = iVar;
                                    b0Var = b0Var2;
                                    ref$BooleanRef = ref$BooleanRef2;
                                    obj3 = ref$ObjectRef2.f87429a;
                                    if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                        lVar2 = l.f52373a;
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                        if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                b0Var.T(iVar);
                                            }
                                            q1 q1Var14 = q1.f88180a;
                                            AnonymousClass2 anonymousClass15 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                            break;
                                        }
                                    } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                            b0Var.T(iVar);
                                        }
                                        q1 q1Var15 = q1.f88180a;
                                        AnonymousClass2 anonymousClass16 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                        break;
                                    } else {
                                        eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                        if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                            if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                if (list != null) {
                                                    objI1 = EmptySet.f87282a;
                                                } else {
                                                    objI1 = EmptySet.f87282a;
                                                }
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                    ref$BooleanRef4 = ref$BooleanRef;
                                                    emptyListG = kotlin.collections.a0.g();
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                    if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                        ref$BooleanRef = ref$BooleanRef4;
                                                        b0Var.q = null;
                                                        b0Var.r = null;
                                                        b0Var.s = null;
                                                        jVar = j.f52371a;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                        if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                b0Var.T(iVar);
                                                            }
                                                            q1 q1Var16 = q1.f88180a;
                                                            AnonymousClass2 anonymousClass17 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                        }
                                                    }
                                                }
                                                break;
                                            }
                                        }
                                    }
                                }
                            } catch (CancellationException e10) {
                                e = e10;
                                ref$BooleanRef3 = ref$BooleanRef2;
                            } catch (Throwable th9) {
                                th = th9;
                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$2;
                                iVar = iVar;
                                ref$BooleanRef3 = ref$BooleanRef2;
                                b0Var = b0Var2;
                            }
                        }
                    } catch (CancellationException e11) {
                        iVar = iVar;
                        b0Var = b0Var2;
                        ref$BooleanRef = ref$BooleanRef5;
                        ref$ObjectRef2 = ref$ObjectRef3;
                        throw e11;
                    } catch (Throwable th10) {
                        th = th10;
                        iVar = iVar;
                        b0Var = b0Var2;
                        ref$BooleanRef = ref$BooleanRef5;
                        ref$ObjectRef2 = ref$ObjectRef3;
                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                            b0Var.T(iVar);
                        }
                        q1Var = q1.f88180a;
                        anonymousClass2 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                        instamartCartImpl$syncUpdateCartOps$2.f51971c = th;
                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 17;
                        if (kotlinx.coroutines.n.D(q1Var, anonymousClass2, instamartCartImpl$syncUpdateCartOps$2) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        throw th;
                    }
                    return coroutineSingletons;
                case 1:
                    Ref$ObjectRef ref$ObjectRef4 = (Ref$ObjectRef) instamartCartImpl$syncUpdateCartOps$2.f51971c;
                    Ref$ObjectRef ref$ObjectRef5 = instamartCartImpl$syncUpdateCartOps$2.b;
                    Ref$BooleanRef ref$BooleanRef6 = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef3 = ref$ObjectRef4;
                    ref$ObjectRef2 = ref$ObjectRef5;
                    ref$BooleanRef2 = ref$BooleanRef6;
                    objE = obj;
                    ref$ObjectRef3.f87429a = objE;
                    obj2 = ref$ObjectRef2.f87429a;
                    if (obj2 instanceof in.swiggy.android.imCart.data.e) {
                        b0Var2.p = ((in.swiggy.android.imCart.data.e) obj2).b();
                        b0Var2.q = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).i();
                        b0Var2.r = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).a();
                        b0Var2.s = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).j();
                        if (iVar instanceof in.swiggy.android.imCart.operations.c) {
                            cVar = (in.swiggy.android.imCart.operations.c) iVar;
                        } else {
                            cVar = null;
                        }
                        if (cVar != null) {
                            lVarA = cVar.a();
                            if (Intrinsics.e(b0Var2.L, ((in.swiggy.android.imCart.operations.c) iVar).c())) {
                                listE = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).e();
                                if (listE instanceof Collection) {
                                    it = listE.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (Intrinsics.e(((in.swiggy.android.imCart.operations.f) it.next()).b().i().getSpinId(), lVarA.i().getSpinId())) {
                                                lVar = null;
                                            }
                                        }
                                    }
                                } else {
                                    it = listE.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (Intrinsics.e(((in.swiggy.android.imCart.operations.f) it.next()).b().i().getSpinId(), lVarA.i().getSpinId())) {
                                                lVar = null;
                                            }
                                        }
                                    }
                                }
                                lVar = lVarA;
                            } else {
                                lVar = null;
                            }
                            if (lVar != null) {
                                iterableG = kotlin.collections.a0.g();
                            } else {
                                iterableG = kotlin.collections.a0.g();
                            }
                        } else {
                            iterableG = kotlin.collections.a0.g();
                        }
                        arrayListJ0 = CollectionsKt.j0(iterableG, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).e());
                        if (iVar instanceof in.swiggy.android.imCart.operations.f) {
                            fVar = (in.swiggy.android.imCart.operations.f) iVar;
                        } else {
                            fVar = null;
                        }
                        if (fVar != null) {
                            strD = fVar.d();
                        } else {
                            strD = null;
                        }
                        instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef2;
                        instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 2;
                        b0Var = b0Var2;
                        iVar = iVar;
                        ref$BooleanRef3 = ref$BooleanRef2;
                        instamartCartImpl$syncUpdateCartOps$1 = this;
                        if (b0Var.n(arrayListJ0, false, strD, true, this) != coroutineSingletons) {
                            ref$BooleanRef = ref$BooleanRef3;
                            j0Var = b0Var.F;
                            aVar = in.swiggy.android.imCart.operations.a.f52409a;
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 3;
                            if (j0Var.emit(aVar, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                if (iVar instanceof in.swiggy.android.imCart.operations.c) {
                                    if (!Intrinsics.e(b0Var.L, ((in.swiggy.android.imCart.operations.c) iVar).c())) {
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 4;
                                        if (b0.g(b0Var, (in.swiggy.android.imCart.operations.c) iVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                        }
                                    }
                                    b0Var.L = null;
                                    b0Var.R((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a);
                                    q0Var = b0Var.M;
                                    boolF = in.swiggy.android.feature.logout.a.f(((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c());
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 5;
                                    if (q0Var.emit(boolF, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                        eVarH = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).h();
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 6;
                                        if (q0Var4.emit(eVarH, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                            map = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f52251d;
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 7;
                                            if (q0Var3.emit(map, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                if (((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).g() == CartSyncSource.ClearCart) {
                                                    listF = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f();
                                                    if (listF != null) {
                                                        objI0 = EmptySet.f87282a;
                                                    } else {
                                                        objI0 = EmptySet.f87282a;
                                                    }
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 8;
                                                    if (q0Var2.emit(objI0, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                        offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                                        if (offerToastInfoD != null) {
                                                            j0Var2 = b0Var.R;
                                                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                            }
                                                        }
                                                        ref$BooleanRef.f87424a = true;
                                                        obj3 = ref$ObjectRef2.f87429a;
                                                        if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                                            lVar2 = l.f52373a;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                                            if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                    b0Var.T(iVar);
                                                                }
                                                                q1 q1Var17 = q1.f88180a;
                                                                AnonymousClass2 anonymousClass18 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                break;
                                                            }
                                                        } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                b0Var.T(iVar);
                                                            }
                                                            q1 q1Var18 = q1.f88180a;
                                                            AnonymousClass2 anonymousClass19 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                            break;
                                                        } else {
                                                            eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                                            if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                                if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                    list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                                    if (list != null) {
                                                                        objI1 = EmptySet.f87282a;
                                                                    } else {
                                                                        objI1 = EmptySet.f87282a;
                                                                    }
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                                    if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                        ref$BooleanRef4 = ref$BooleanRef;
                                                                        emptyListG = kotlin.collections.a0.g();
                                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                        if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                                            ref$BooleanRef = ref$BooleanRef4;
                                                                            b0Var.q = null;
                                                                            b0Var.r = null;
                                                                            b0Var.s = null;
                                                                            jVar = j.f52371a;
                                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                                            instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                                            if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                    b0Var.T(iVar);
                                                                                }
                                                                                q1 q1Var19 = q1.f88180a;
                                                                                AnonymousClass2 anonymousClass110 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                            }
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                                    if (offerToastInfoD != null) {
                                                        j0Var2 = b0Var.R;
                                                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                        }
                                                    }
                                                    ref$BooleanRef.f87424a = true;
                                                    obj3 = ref$ObjectRef2.f87429a;
                                                    if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                                        lVar2 = l.f52373a;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                                        if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                b0Var.T(iVar);
                                                            }
                                                            q1 q1Var110 = q1.f88180a;
                                                            AnonymousClass2 anonymousClass111 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                            break;
                                                        }
                                                    } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                            b0Var.T(iVar);
                                                        }
                                                        q1 q1Var111 = q1.f88180a;
                                                        AnonymousClass2 anonymousClass112 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                        break;
                                                    } else {
                                                        eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                                        if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                            if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                                if (list != null) {
                                                                    objI1 = EmptySet.f87282a;
                                                                } else {
                                                                    objI1 = EmptySet.f87282a;
                                                                }
                                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                                if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                    ref$BooleanRef4 = ref$BooleanRef;
                                                                    emptyListG = kotlin.collections.a0.g();
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                    if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                                        ref$BooleanRef = ref$BooleanRef4;
                                                                        b0Var.q = null;
                                                                        b0Var.r = null;
                                                                        b0Var.s = null;
                                                                        jVar = j.f52371a;
                                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                                        instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                                        if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                b0Var.T(iVar);
                                                                            }
                                                                            q1 q1Var112 = q1.f88180a;
                                                                            AnonymousClass2 anonymousClass113 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                        }
                                                                    }
                                                                }
                                                                break;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    b0Var.R((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a);
                                    q0Var = b0Var.M;
                                    boolF = in.swiggy.android.feature.logout.a.f(((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c());
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 5;
                                    if (q0Var.emit(boolF, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                        eVarH = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).h();
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 6;
                                        if (q0Var4.emit(eVarH, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                            map = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f52251d;
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 7;
                                            if (q0Var3.emit(map, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                if (((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).g() == CartSyncSource.ClearCart) {
                                                    listF = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f();
                                                    if (listF != null) {
                                                        objI0 = EmptySet.f87282a;
                                                    } else {
                                                        objI0 = EmptySet.f87282a;
                                                    }
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 8;
                                                    if (q0Var2.emit(objI0, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                        offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                                        if (offerToastInfoD != null) {
                                                            j0Var2 = b0Var.R;
                                                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                            }
                                                        }
                                                        ref$BooleanRef.f87424a = true;
                                                        obj3 = ref$ObjectRef2.f87429a;
                                                        if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                                            lVar2 = l.f52373a;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                                            if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                    b0Var.T(iVar);
                                                                }
                                                                q1 q1Var113 = q1.f88180a;
                                                                AnonymousClass2 anonymousClass114 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                break;
                                                            }
                                                        } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                b0Var.T(iVar);
                                                            }
                                                            q1 q1Var114 = q1.f88180a;
                                                            AnonymousClass2 anonymousClass115 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                            break;
                                                        } else {
                                                            eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                                            if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                                if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                    list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                                    if (list != null) {
                                                                        objI1 = EmptySet.f87282a;
                                                                    } else {
                                                                        objI1 = EmptySet.f87282a;
                                                                    }
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                                    if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                        ref$BooleanRef4 = ref$BooleanRef;
                                                                        emptyListG = kotlin.collections.a0.g();
                                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                        if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                                            ref$BooleanRef = ref$BooleanRef4;
                                                                            b0Var.q = null;
                                                                            b0Var.r = null;
                                                                            b0Var.s = null;
                                                                            jVar = j.f52371a;
                                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                                            instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                                            if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                    b0Var.T(iVar);
                                                                                }
                                                                                q1 q1Var115 = q1.f88180a;
                                                                                AnonymousClass2 anonymousClass116 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                            }
                                                                        }
                                                                    }
                                                                    break;
                                                                }
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                                    if (offerToastInfoD != null) {
                                                        j0Var2 = b0Var.R;
                                                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                        }
                                                    }
                                                    ref$BooleanRef.f87424a = true;
                                                    obj3 = ref$ObjectRef2.f87429a;
                                                    if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                                        lVar2 = l.f52373a;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                                        if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                b0Var.T(iVar);
                                                            }
                                                            q1 q1Var116 = q1.f88180a;
                                                            AnonymousClass2 anonymousClass117 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                            break;
                                                        }
                                                    } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                            b0Var.T(iVar);
                                                        }
                                                        q1 q1Var117 = q1.f88180a;
                                                        AnonymousClass2 anonymousClass118 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                        break;
                                                    } else {
                                                        eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                                        if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                            if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                                if (list != null) {
                                                                    objI1 = EmptySet.f87282a;
                                                                } else {
                                                                    objI1 = EmptySet.f87282a;
                                                                }
                                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                                if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                    ref$BooleanRef4 = ref$BooleanRef;
                                                                    emptyListG = kotlin.collections.a0.g();
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                    if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                                        ref$BooleanRef = ref$BooleanRef4;
                                                                        b0Var.q = null;
                                                                        b0Var.r = null;
                                                                        b0Var.s = null;
                                                                        jVar = j.f52371a;
                                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                                        instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                                        if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                                b0Var.T(iVar);
                                                                            }
                                                                            q1 q1Var118 = q1.f88180a;
                                                                            AnonymousClass2 anonymousClass119 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                        }
                                                                    }
                                                                }
                                                                break;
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
                        break;
                    } else {
                        instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                        iVar = iVar;
                        b0Var = b0Var2;
                        ref$BooleanRef = ref$BooleanRef2;
                        obj3 = ref$ObjectRef2.f87429a;
                        if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                            lVar2 = l.f52373a;
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                            if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                    b0Var.T(iVar);
                                }
                                q1 q1Var119 = q1.f88180a;
                                AnonymousClass2 anonymousClass1110 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                break;
                            }
                        } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                b0Var.T(iVar);
                            }
                            q1 q1Var1110 = q1.f88180a;
                            AnonymousClass2 anonymousClass1111 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                            break;
                        } else {
                            eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                            if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                    list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                    if (list != null) {
                                        objI1 = EmptySet.f87282a;
                                    } else {
                                        objI1 = EmptySet.f87282a;
                                    }
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                    if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                        ref$BooleanRef4 = ref$BooleanRef;
                                        emptyListG = kotlin.collections.a0.g();
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                        if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                            ref$BooleanRef = ref$BooleanRef4;
                                            b0Var.q = null;
                                            b0Var.r = null;
                                            b0Var.s = null;
                                            jVar = j.f52371a;
                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                            if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                    b0Var.T(iVar);
                                                }
                                                q1 q1Var1111 = q1.f88180a;
                                                AnonymousClass2 anonymousClass1112 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                            }
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 2:
                    Ref$ObjectRef ref$ObjectRef6 = instamartCartImpl$syncUpdateCartOps$2.b;
                    ref$BooleanRef = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef2 = ref$ObjectRef6;
                    iVar = iVar;
                    instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                    b0Var = b0Var2;
                    j0Var = b0Var.F;
                    aVar = in.swiggy.android.imCart.operations.a.f52409a;
                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 3;
                    if (j0Var.emit(aVar, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                        if (iVar instanceof in.swiggy.android.imCart.operations.c) {
                            if (!Intrinsics.e(b0Var.L, ((in.swiggy.android.imCart.operations.c) iVar).c())) {
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 4;
                                if (b0.g(b0Var, (in.swiggy.android.imCart.operations.c) iVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                }
                            }
                            b0Var.L = null;
                            b0Var.R((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a);
                            q0Var = b0Var.M;
                            boolF = in.swiggy.android.feature.logout.a.f(((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c());
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 5;
                            if (q0Var.emit(boolF, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                eVarH = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).h();
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 6;
                                if (q0Var4.emit(eVarH, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                    map = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f52251d;
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 7;
                                    if (q0Var3.emit(map, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                        if (((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).g() == CartSyncSource.ClearCart) {
                                            listF = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f();
                                            if (listF != null) {
                                                objI0 = EmptySet.f87282a;
                                            } else {
                                                objI0 = EmptySet.f87282a;
                                            }
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 8;
                                            if (q0Var2.emit(objI0, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                                if (offerToastInfoD != null) {
                                                    j0Var2 = b0Var.R;
                                                    offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                                    if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                    }
                                                }
                                                ref$BooleanRef.f87424a = true;
                                                obj3 = ref$ObjectRef2.f87429a;
                                                if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                                    lVar2 = l.f52373a;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                                    if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                            b0Var.T(iVar);
                                                        }
                                                        q1 q1Var1112 = q1.f88180a;
                                                        AnonymousClass2 anonymousClass1113 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                        break;
                                                    }
                                                } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                        b0Var.T(iVar);
                                                    }
                                                    q1 q1Var1113 = q1.f88180a;
                                                    AnonymousClass2 anonymousClass1114 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                    break;
                                                } else {
                                                    eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                                    if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                        if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                            list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                            if (list != null) {
                                                                objI1 = EmptySet.f87282a;
                                                            } else {
                                                                objI1 = EmptySet.f87282a;
                                                            }
                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                            if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                ref$BooleanRef4 = ref$BooleanRef;
                                                                emptyListG = kotlin.collections.a0.g();
                                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                                    ref$BooleanRef = ref$BooleanRef4;
                                                                    b0Var.q = null;
                                                                    b0Var.r = null;
                                                                    b0Var.s = null;
                                                                    jVar = j.f52371a;
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                                    instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                                    if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                            b0Var.T(iVar);
                                                                        }
                                                                        q1 q1Var1114 = q1.f88180a;
                                                                        AnonymousClass2 anonymousClass1115 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                    }
                                                                }
                                                            }
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                            if (offerToastInfoD != null) {
                                                j0Var2 = b0Var.R;
                                                offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                                if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                }
                                            }
                                            ref$BooleanRef.f87424a = true;
                                            obj3 = ref$ObjectRef2.f87429a;
                                            if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                                lVar2 = l.f52373a;
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                                if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                        b0Var.T(iVar);
                                                    }
                                                    q1 q1Var1115 = q1.f88180a;
                                                    AnonymousClass2 anonymousClass1116 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                    break;
                                                }
                                            } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                    b0Var.T(iVar);
                                                }
                                                q1 q1Var1116 = q1.f88180a;
                                                AnonymousClass2 anonymousClass1117 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                break;
                                            } else {
                                                eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                                if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                    if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                        list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                        if (list != null) {
                                                            objI1 = EmptySet.f87282a;
                                                        } else {
                                                            objI1 = EmptySet.f87282a;
                                                        }
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                        if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                            ref$BooleanRef4 = ref$BooleanRef;
                                                            emptyListG = kotlin.collections.a0.g();
                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                            if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                                ref$BooleanRef = ref$BooleanRef4;
                                                                b0Var.q = null;
                                                                b0Var.r = null;
                                                                b0Var.s = null;
                                                                jVar = j.f52371a;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                                instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                                if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                        b0Var.T(iVar);
                                                                    }
                                                                    q1 q1Var1117 = q1.f88180a;
                                                                    AnonymousClass2 anonymousClass1118 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            b0Var.R((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a);
                            q0Var = b0Var.M;
                            boolF = in.swiggy.android.feature.logout.a.f(((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c());
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 5;
                            if (q0Var.emit(boolF, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                eVarH = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).h();
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 6;
                                if (q0Var4.emit(eVarH, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                    map = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f52251d;
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 7;
                                    if (q0Var3.emit(map, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                        if (((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).g() == CartSyncSource.ClearCart) {
                                            listF = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f();
                                            if (listF != null) {
                                                objI0 = EmptySet.f87282a;
                                            } else {
                                                objI0 = EmptySet.f87282a;
                                            }
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 8;
                                            if (q0Var2.emit(objI0, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                                if (offerToastInfoD != null) {
                                                    j0Var2 = b0Var.R;
                                                    offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                                    if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                    }
                                                }
                                                ref$BooleanRef.f87424a = true;
                                                obj3 = ref$ObjectRef2.f87429a;
                                                if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                                    lVar2 = l.f52373a;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                                    if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                            b0Var.T(iVar);
                                                        }
                                                        q1 q1Var1118 = q1.f88180a;
                                                        AnonymousClass2 anonymousClass1119 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                        break;
                                                    }
                                                } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                        b0Var.T(iVar);
                                                    }
                                                    q1 q1Var1119 = q1.f88180a;
                                                    AnonymousClass2 anonymousClass11110 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                    break;
                                                } else {
                                                    eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                                    if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                        if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                            list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                            if (list != null) {
                                                                objI1 = EmptySet.f87282a;
                                                            } else {
                                                                objI1 = EmptySet.f87282a;
                                                            }
                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                            if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                                ref$BooleanRef4 = ref$BooleanRef;
                                                                emptyListG = kotlin.collections.a0.g();
                                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                                if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                                    ref$BooleanRef = ref$BooleanRef4;
                                                                    b0Var.q = null;
                                                                    b0Var.r = null;
                                                                    b0Var.s = null;
                                                                    jVar = j.f52371a;
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                                    instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                                    if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                            b0Var.T(iVar);
                                                                        }
                                                                        q1 q1Var11110 = q1.f88180a;
                                                                        AnonymousClass2 anonymousClass11111 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                    }
                                                                }
                                                            }
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                            if (offerToastInfoD != null) {
                                                j0Var2 = b0Var.R;
                                                offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                                if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                }
                                            }
                                            ref$BooleanRef.f87424a = true;
                                            obj3 = ref$ObjectRef2.f87429a;
                                            if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                                lVar2 = l.f52373a;
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                                if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                        b0Var.T(iVar);
                                                    }
                                                    q1 q1Var11111 = q1.f88180a;
                                                    AnonymousClass2 anonymousClass11112 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                    break;
                                                }
                                            } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                    b0Var.T(iVar);
                                                }
                                                q1 q1Var11112 = q1.f88180a;
                                                AnonymousClass2 anonymousClass11113 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                break;
                                            } else {
                                                eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                                if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                    if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                        list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                        if (list != null) {
                                                            objI1 = EmptySet.f87282a;
                                                        } else {
                                                            objI1 = EmptySet.f87282a;
                                                        }
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                        if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                            ref$BooleanRef4 = ref$BooleanRef;
                                                            emptyListG = kotlin.collections.a0.g();
                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                            if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                                ref$BooleanRef = ref$BooleanRef4;
                                                                b0Var.q = null;
                                                                b0Var.r = null;
                                                                b0Var.s = null;
                                                                jVar = j.f52371a;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                                instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                                if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                        b0Var.T(iVar);
                                                                    }
                                                                    q1 q1Var11113 = q1.f88180a;
                                                                    AnonymousClass2 anonymousClass11114 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 3:
                    Ref$ObjectRef ref$ObjectRef7 = instamartCartImpl$syncUpdateCartOps$2.b;
                    ref$BooleanRef = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef2 = ref$ObjectRef7;
                    iVar = iVar;
                    instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                    b0Var = b0Var2;
                    if (iVar instanceof in.swiggy.android.imCart.operations.c) {
                        if (!Intrinsics.e(b0Var.L, ((in.swiggy.android.imCart.operations.c) iVar).c())) {
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 4;
                            if (b0.g(b0Var, (in.swiggy.android.imCart.operations.c) iVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                            }
                        }
                        b0Var.L = null;
                        b0Var.R((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a);
                        q0Var = b0Var.M;
                        boolF = in.swiggy.android.feature.logout.a.f(((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c());
                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 5;
                        if (q0Var.emit(boolF, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                            eVarH = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).h();
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 6;
                            if (q0Var4.emit(eVarH, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                map = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f52251d;
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 7;
                                if (q0Var3.emit(map, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                    if (((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).g() == CartSyncSource.ClearCart) {
                                        listF = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f();
                                        if (listF != null) {
                                            objI0 = EmptySet.f87282a;
                                        } else {
                                            objI0 = EmptySet.f87282a;
                                        }
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 8;
                                        if (q0Var2.emit(objI0, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                            offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                            if (offerToastInfoD != null) {
                                                j0Var2 = b0Var.R;
                                                offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                                if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                }
                                            }
                                            ref$BooleanRef.f87424a = true;
                                            obj3 = ref$ObjectRef2.f87429a;
                                            if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                                lVar2 = l.f52373a;
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                                if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                        b0Var.T(iVar);
                                                    }
                                                    q1 q1Var11114 = q1.f88180a;
                                                    AnonymousClass2 anonymousClass11115 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                    break;
                                                }
                                            } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                    b0Var.T(iVar);
                                                }
                                                q1 q1Var11115 = q1.f88180a;
                                                AnonymousClass2 anonymousClass11116 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                break;
                                            } else {
                                                eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                                if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                    if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                        list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                        if (list != null) {
                                                            objI1 = EmptySet.f87282a;
                                                        } else {
                                                            objI1 = EmptySet.f87282a;
                                                        }
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                        if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                            ref$BooleanRef4 = ref$BooleanRef;
                                                            emptyListG = kotlin.collections.a0.g();
                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                            if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                                ref$BooleanRef = ref$BooleanRef4;
                                                                b0Var.q = null;
                                                                b0Var.r = null;
                                                                b0Var.s = null;
                                                                jVar = j.f52371a;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                                instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                                if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                        b0Var.T(iVar);
                                                                    }
                                                                    q1 q1Var11116 = q1.f88180a;
                                                                    AnonymousClass2 anonymousClass11117 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                        if (offerToastInfoD != null) {
                                            j0Var2 = b0Var.R;
                                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                            }
                                        }
                                        ref$BooleanRef.f87424a = true;
                                        obj3 = ref$ObjectRef2.f87429a;
                                        if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                            lVar2 = l.f52373a;
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                            if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                    b0Var.T(iVar);
                                                }
                                                q1 q1Var11117 = q1.f88180a;
                                                AnonymousClass2 anonymousClass11118 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                break;
                                            }
                                        } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                b0Var.T(iVar);
                                            }
                                            q1 q1Var11118 = q1.f88180a;
                                            AnonymousClass2 anonymousClass11119 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                            break;
                                        } else {
                                            eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                            if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                    list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                    if (list != null) {
                                                        objI1 = EmptySet.f87282a;
                                                    } else {
                                                        objI1 = EmptySet.f87282a;
                                                    }
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                    if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                        ref$BooleanRef4 = ref$BooleanRef;
                                                        emptyListG = kotlin.collections.a0.g();
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                        if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                            ref$BooleanRef = ref$BooleanRef4;
                                                            b0Var.q = null;
                                                            b0Var.r = null;
                                                            b0Var.s = null;
                                                            jVar = j.f52371a;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                            instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                            if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                    b0Var.T(iVar);
                                                                }
                                                                q1 q1Var11119 = q1.f88180a;
                                                                AnonymousClass2 anonymousClass111110 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        b0Var.R((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a);
                        q0Var = b0Var.M;
                        boolF = in.swiggy.android.feature.logout.a.f(((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c());
                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 5;
                        if (q0Var.emit(boolF, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                            eVarH = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).h();
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 6;
                            if (q0Var4.emit(eVarH, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                map = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f52251d;
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 7;
                                if (q0Var3.emit(map, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                    if (((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).g() == CartSyncSource.ClearCart) {
                                        listF = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f();
                                        if (listF != null) {
                                            objI0 = EmptySet.f87282a;
                                        } else {
                                            objI0 = EmptySet.f87282a;
                                        }
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 8;
                                        if (q0Var2.emit(objI0, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                            offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                            if (offerToastInfoD != null) {
                                                j0Var2 = b0Var.R;
                                                offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                                if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                }
                                            }
                                            ref$BooleanRef.f87424a = true;
                                            obj3 = ref$ObjectRef2.f87429a;
                                            if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                                lVar2 = l.f52373a;
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                                if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                        b0Var.T(iVar);
                                                    }
                                                    q1 q1Var111110 = q1.f88180a;
                                                    AnonymousClass2 anonymousClass111111 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                    break;
                                                }
                                            } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                    b0Var.T(iVar);
                                                }
                                                q1 q1Var111111 = q1.f88180a;
                                                AnonymousClass2 anonymousClass111112 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                break;
                                            } else {
                                                eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                                if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                    if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                        list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                        if (list != null) {
                                                            objI1 = EmptySet.f87282a;
                                                        } else {
                                                            objI1 = EmptySet.f87282a;
                                                        }
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                        if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                            ref$BooleanRef4 = ref$BooleanRef;
                                                            emptyListG = kotlin.collections.a0.g();
                                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                            if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                                ref$BooleanRef = ref$BooleanRef4;
                                                                b0Var.q = null;
                                                                b0Var.r = null;
                                                                b0Var.s = null;
                                                                jVar = j.f52371a;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                                instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                                if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                        b0Var.T(iVar);
                                                                    }
                                                                    q1 q1Var111112 = q1.f88180a;
                                                                    AnonymousClass2 anonymousClass111113 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                                }
                                                            }
                                                        }
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                        if (offerToastInfoD != null) {
                                            j0Var2 = b0Var.R;
                                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                            }
                                        }
                                        ref$BooleanRef.f87424a = true;
                                        obj3 = ref$ObjectRef2.f87429a;
                                        if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                            lVar2 = l.f52373a;
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                            if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                    b0Var.T(iVar);
                                                }
                                                q1 q1Var111113 = q1.f88180a;
                                                AnonymousClass2 anonymousClass111114 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                break;
                                            }
                                        } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                b0Var.T(iVar);
                                            }
                                            q1 q1Var111114 = q1.f88180a;
                                            AnonymousClass2 anonymousClass111115 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                            break;
                                        } else {
                                            eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                            if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                    list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                    if (list != null) {
                                                        objI1 = EmptySet.f87282a;
                                                    } else {
                                                        objI1 = EmptySet.f87282a;
                                                    }
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                    if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                        ref$BooleanRef4 = ref$BooleanRef;
                                                        emptyListG = kotlin.collections.a0.g();
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                        if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                            ref$BooleanRef = ref$BooleanRef4;
                                                            b0Var.q = null;
                                                            b0Var.r = null;
                                                            b0Var.s = null;
                                                            jVar = j.f52371a;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                            instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                            if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                    b0Var.T(iVar);
                                                                }
                                                                q1 q1Var111115 = q1.f88180a;
                                                                AnonymousClass2 anonymousClass111116 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 4:
                    Ref$ObjectRef ref$ObjectRef8 = instamartCartImpl$syncUpdateCartOps$2.b;
                    ref$BooleanRef = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef2 = ref$ObjectRef8;
                    iVar = iVar;
                    instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                    b0Var = b0Var2;
                    b0Var.L = null;
                    b0Var.R((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a);
                    q0Var = b0Var.M;
                    boolF = in.swiggy.android.feature.logout.a.f(((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c());
                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 5;
                    if (q0Var.emit(boolF, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                        eVarH = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).h();
                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 6;
                        if (q0Var4.emit(eVarH, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                            map = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f52251d;
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 7;
                            if (q0Var3.emit(map, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                if (((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).g() == CartSyncSource.ClearCart) {
                                    listF = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f();
                                    if (listF != null) {
                                        objI0 = EmptySet.f87282a;
                                    } else {
                                        objI0 = EmptySet.f87282a;
                                    }
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 8;
                                    if (q0Var2.emit(objI0, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                        offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                        if (offerToastInfoD != null) {
                                            j0Var2 = b0Var.R;
                                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                            }
                                        }
                                        ref$BooleanRef.f87424a = true;
                                        obj3 = ref$ObjectRef2.f87429a;
                                        if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                            lVar2 = l.f52373a;
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                            if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                    b0Var.T(iVar);
                                                }
                                                q1 q1Var111116 = q1.f88180a;
                                                AnonymousClass2 anonymousClass111117 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                break;
                                            }
                                        } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                b0Var.T(iVar);
                                            }
                                            q1 q1Var111117 = q1.f88180a;
                                            AnonymousClass2 anonymousClass111118 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                            break;
                                        } else {
                                            eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                            if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                                if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                    list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                    if (list != null) {
                                                        objI1 = EmptySet.f87282a;
                                                    } else {
                                                        objI1 = EmptySet.f87282a;
                                                    }
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                    if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                        ref$BooleanRef4 = ref$BooleanRef;
                                                        emptyListG = kotlin.collections.a0.g();
                                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                        if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                            ref$BooleanRef = ref$BooleanRef4;
                                                            b0Var.q = null;
                                                            b0Var.r = null;
                                                            b0Var.s = null;
                                                            jVar = j.f52371a;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                            instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                            if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                    b0Var.T(iVar);
                                                                }
                                                                q1 q1Var111118 = q1.f88180a;
                                                                AnonymousClass2 anonymousClass111119 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                            }
                                                        }
                                                    }
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                    if (offerToastInfoD != null) {
                                        j0Var2 = b0Var.R;
                                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                        }
                                    }
                                    ref$BooleanRef.f87424a = true;
                                    obj3 = ref$ObjectRef2.f87429a;
                                    if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                        lVar2 = l.f52373a;
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                        if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                b0Var.T(iVar);
                                            }
                                            q1 q1Var111119 = q1.f88180a;
                                            AnonymousClass2 anonymousClass1111110 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                            break;
                                        }
                                    } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                            b0Var.T(iVar);
                                        }
                                        q1 q1Var1111110 = q1.f88180a;
                                        AnonymousClass2 anonymousClass1111111 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                        break;
                                    } else {
                                        eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                        if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                            if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                if (list != null) {
                                                    objI1 = EmptySet.f87282a;
                                                } else {
                                                    objI1 = EmptySet.f87282a;
                                                }
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                    ref$BooleanRef4 = ref$BooleanRef;
                                                    emptyListG = kotlin.collections.a0.g();
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                    if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                        ref$BooleanRef = ref$BooleanRef4;
                                                        b0Var.q = null;
                                                        b0Var.r = null;
                                                        b0Var.s = null;
                                                        jVar = j.f52371a;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                        if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                b0Var.T(iVar);
                                                            }
                                                            q1 q1Var1111111 = q1.f88180a;
                                                            AnonymousClass2 anonymousClass1111112 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                        }
                                                    }
                                                }
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 5:
                    Ref$ObjectRef ref$ObjectRef9 = instamartCartImpl$syncUpdateCartOps$2.b;
                    ref$BooleanRef = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef2 = ref$ObjectRef9;
                    iVar = iVar;
                    instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                    b0Var = b0Var2;
                    eVarH = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).h();
                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 6;
                    if (q0Var4.emit(eVarH, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                        map = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f52251d;
                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 7;
                        if (q0Var3.emit(map, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                            if (((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).g() == CartSyncSource.ClearCart) {
                                listF = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f();
                                if (listF != null) {
                                    objI0 = EmptySet.f87282a;
                                } else {
                                    objI0 = EmptySet.f87282a;
                                }
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 8;
                                if (q0Var2.emit(objI0, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                    offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                    if (offerToastInfoD != null) {
                                        j0Var2 = b0Var.R;
                                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                        }
                                    }
                                    ref$BooleanRef.f87424a = true;
                                    obj3 = ref$ObjectRef2.f87429a;
                                    if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                        lVar2 = l.f52373a;
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                        if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                b0Var.T(iVar);
                                            }
                                            q1 q1Var1111112 = q1.f88180a;
                                            AnonymousClass2 anonymousClass1111113 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                            break;
                                        }
                                    } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                            b0Var.T(iVar);
                                        }
                                        q1 q1Var1111113 = q1.f88180a;
                                        AnonymousClass2 anonymousClass1111114 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                        break;
                                    } else {
                                        eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                        if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                            if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                                if (list != null) {
                                                    objI1 = EmptySet.f87282a;
                                                } else {
                                                    objI1 = EmptySet.f87282a;
                                                }
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                                if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                    ref$BooleanRef4 = ref$BooleanRef;
                                                    emptyListG = kotlin.collections.a0.g();
                                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                    if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                        ref$BooleanRef = ref$BooleanRef4;
                                                        b0Var.q = null;
                                                        b0Var.r = null;
                                                        b0Var.s = null;
                                                        jVar = j.f52371a;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                        instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                        if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                                b0Var.T(iVar);
                                                            }
                                                            q1 q1Var1111114 = q1.f88180a;
                                                            AnonymousClass2 anonymousClass1111115 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                        }
                                                    }
                                                }
                                                break;
                                            }
                                        }
                                    }
                                }
                            } else {
                                offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                if (offerToastInfoD != null) {
                                    j0Var2 = b0Var.R;
                                    offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                    if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                    }
                                }
                                ref$BooleanRef.f87424a = true;
                                obj3 = ref$ObjectRef2.f87429a;
                                if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                    lVar2 = l.f52373a;
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                    if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                            b0Var.T(iVar);
                                        }
                                        q1 q1Var1111115 = q1.f88180a;
                                        AnonymousClass2 anonymousClass1111116 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                        break;
                                    }
                                } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                        b0Var.T(iVar);
                                    }
                                    q1 q1Var1111116 = q1.f88180a;
                                    AnonymousClass2 anonymousClass1111117 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                    break;
                                } else {
                                    eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                    if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                        if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                            list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                            if (list != null) {
                                                objI1 = EmptySet.f87282a;
                                            } else {
                                                objI1 = EmptySet.f87282a;
                                            }
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                            if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                ref$BooleanRef4 = ref$BooleanRef;
                                                emptyListG = kotlin.collections.a0.g();
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                    ref$BooleanRef = ref$BooleanRef4;
                                                    b0Var.q = null;
                                                    b0Var.r = null;
                                                    b0Var.s = null;
                                                    jVar = j.f52371a;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                    if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                            b0Var.T(iVar);
                                                        }
                                                        q1 q1Var1111117 = q1.f88180a;
                                                        AnonymousClass2 anonymousClass1111118 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 6:
                    Ref$ObjectRef ref$ObjectRef10 = instamartCartImpl$syncUpdateCartOps$2.b;
                    ref$BooleanRef = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef2 = ref$ObjectRef10;
                    iVar = iVar;
                    instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                    b0Var = b0Var2;
                    map = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f52251d;
                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 7;
                    if (q0Var3.emit(map, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                        if (((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).g() == CartSyncSource.ClearCart) {
                            listF = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f();
                            if (listF != null) {
                                objI0 = EmptySet.f87282a;
                            } else {
                                objI0 = EmptySet.f87282a;
                            }
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 8;
                            if (q0Var2.emit(objI0, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                                if (offerToastInfoD != null) {
                                    j0Var2 = b0Var.R;
                                    offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                    if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                    }
                                }
                                ref$BooleanRef.f87424a = true;
                                obj3 = ref$ObjectRef2.f87429a;
                                if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                    lVar2 = l.f52373a;
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                    if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                            b0Var.T(iVar);
                                        }
                                        q1 q1Var1111118 = q1.f88180a;
                                        AnonymousClass2 anonymousClass1111119 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                        break;
                                    }
                                } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                        b0Var.T(iVar);
                                    }
                                    q1 q1Var1111119 = q1.f88180a;
                                    AnonymousClass2 anonymousClass11111110 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                    break;
                                } else {
                                    eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                    if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                        if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                            list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                            if (list != null) {
                                                objI1 = EmptySet.f87282a;
                                            } else {
                                                objI1 = EmptySet.f87282a;
                                            }
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                            if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                                ref$BooleanRef4 = ref$BooleanRef;
                                                emptyListG = kotlin.collections.a0.g();
                                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                                if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                    ref$BooleanRef = ref$BooleanRef4;
                                                    b0Var.q = null;
                                                    b0Var.r = null;
                                                    b0Var.s = null;
                                                    jVar = j.f52371a;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                    instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                    if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                            b0Var.T(iVar);
                                                        }
                                                        q1 q1Var11111110 = q1.f88180a;
                                                        AnonymousClass2 anonymousClass11111111 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                    }
                                                }
                                            }
                                            break;
                                        }
                                    }
                                }
                            }
                        } else {
                            offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                            if (offerToastInfoD != null) {
                                j0Var2 = b0Var.R;
                                offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                }
                            }
                            ref$BooleanRef.f87424a = true;
                            obj3 = ref$ObjectRef2.f87429a;
                            if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                lVar2 = l.f52373a;
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                        b0Var.T(iVar);
                                    }
                                    q1 q1Var11111111 = q1.f88180a;
                                    AnonymousClass2 anonymousClass11111112 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                    break;
                                }
                            } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                    b0Var.T(iVar);
                                }
                                q1 q1Var11111112 = q1.f88180a;
                                AnonymousClass2 anonymousClass11111113 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                break;
                            } else {
                                eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                    if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                        list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                        if (list != null) {
                                            objI1 = EmptySet.f87282a;
                                        } else {
                                            objI1 = EmptySet.f87282a;
                                        }
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                        if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                            ref$BooleanRef4 = ref$BooleanRef;
                                            emptyListG = kotlin.collections.a0.g();
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                            if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                ref$BooleanRef = ref$BooleanRef4;
                                                b0Var.q = null;
                                                b0Var.r = null;
                                                b0Var.s = null;
                                                jVar = j.f52371a;
                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                        b0Var.T(iVar);
                                                    }
                                                    q1 q1Var11111113 = q1.f88180a;
                                                    AnonymousClass2 anonymousClass11111114 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                }
                                            }
                                        }
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 7:
                    Ref$ObjectRef ref$ObjectRef11 = instamartCartImpl$syncUpdateCartOps$2.b;
                    ref$BooleanRef = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef2 = ref$ObjectRef11;
                    iVar = iVar;
                    instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                    b0Var = b0Var2;
                    if (((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).g() == CartSyncSource.ClearCart) {
                        listF = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).f();
                        if (listF != null) {
                            objI0 = EmptySet.f87282a;
                        } else {
                            objI0 = EmptySet.f87282a;
                        }
                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 8;
                        if (q0Var2.emit(objI0, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                            offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                            if (offerToastInfoD != null) {
                                j0Var2 = b0Var.R;
                                offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                                if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                }
                            }
                            ref$BooleanRef.f87424a = true;
                            obj3 = ref$ObjectRef2.f87429a;
                            if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                                lVar2 = l.f52373a;
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                                if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                        b0Var.T(iVar);
                                    }
                                    q1 q1Var11111114 = q1.f88180a;
                                    AnonymousClass2 anonymousClass11111115 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                    break;
                                }
                            } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                    b0Var.T(iVar);
                                }
                                q1 q1Var11111115 = q1.f88180a;
                                AnonymousClass2 anonymousClass11111116 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                break;
                            } else {
                                eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                                if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                    if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                        list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                        if (list != null) {
                                            objI1 = EmptySet.f87282a;
                                        } else {
                                            objI1 = EmptySet.f87282a;
                                        }
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                        if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                            ref$BooleanRef4 = ref$BooleanRef;
                                            emptyListG = kotlin.collections.a0.g();
                                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                            if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                                ref$BooleanRef = ref$BooleanRef4;
                                                b0Var.q = null;
                                                b0Var.r = null;
                                                b0Var.s = null;
                                                jVar = j.f52371a;
                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                                instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                                if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                        b0Var.T(iVar);
                                                    }
                                                    q1 q1Var11111116 = q1.f88180a;
                                                    AnonymousClass2 anonymousClass11111117 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                                }
                                            }
                                        }
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                        if (offerToastInfoD != null) {
                            j0Var2 = b0Var.R;
                            offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                            if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                            }
                        }
                        ref$BooleanRef.f87424a = true;
                        obj3 = ref$ObjectRef2.f87429a;
                        if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                            lVar2 = l.f52373a;
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                            if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                    b0Var.T(iVar);
                                }
                                q1 q1Var11111117 = q1.f88180a;
                                AnonymousClass2 anonymousClass11111118 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                break;
                            }
                        } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                b0Var.T(iVar);
                            }
                            q1 q1Var11111118 = q1.f88180a;
                            AnonymousClass2 anonymousClass11111119 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                            break;
                        } else {
                            eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                            if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                                if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                    list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                    if (list != null) {
                                        objI1 = EmptySet.f87282a;
                                    } else {
                                        objI1 = EmptySet.f87282a;
                                    }
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                    if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                        ref$BooleanRef4 = ref$BooleanRef;
                                        emptyListG = kotlin.collections.a0.g();
                                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                        if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                            ref$BooleanRef = ref$BooleanRef4;
                                            b0Var.q = null;
                                            b0Var.r = null;
                                            b0Var.s = null;
                                            jVar = j.f52371a;
                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                            instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                            if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                    b0Var.T(iVar);
                                                }
                                                q1 q1Var11111119 = q1.f88180a;
                                                AnonymousClass2 anonymousClass111111110 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                            }
                                        }
                                    }
                                    break;
                                }
                            }
                        }
                    }
                    return coroutineSingletons;
                case 8:
                    Ref$ObjectRef ref$ObjectRef12 = instamartCartImpl$syncUpdateCartOps$2.b;
                    ref$BooleanRef = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef2 = ref$ObjectRef12;
                    iVar = iVar;
                    instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                    b0Var = b0Var2;
                    offerToastInfoD = ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).d();
                    if (offerToastInfoD != null) {
                        j0Var2 = b0Var.R;
                        offerToastInfoCopy$default = OfferToastInfo.copy$default(offerToastInfoD, null, null, null, null, null, null, ((in.swiggy.android.imCart.data.e) ref$ObjectRef2.f87429a).c(), null, null, null, 0, 1983, null);
                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 9;
                        if (j0Var2.emit(offerToastInfoCopy$default, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    ref$BooleanRef.f87424a = true;
                    obj3 = ref$ObjectRef2.f87429a;
                    if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                        lVar2 = l.f52373a;
                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                        if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                b0Var.T(iVar);
                            }
                            q1 q1Var111111110 = q1.f88180a;
                            AnonymousClass2 anonymousClass111111111 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                            break;
                        }
                    } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                            b0Var.T(iVar);
                        }
                        q1 q1Var111111111 = q1.f88180a;
                        AnonymousClass2 anonymousClass111111112 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                        break;
                    } else {
                        eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                        if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                            if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                if (list != null) {
                                    objI1 = EmptySet.f87282a;
                                } else {
                                    objI1 = EmptySet.f87282a;
                                }
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                    ref$BooleanRef4 = ref$BooleanRef;
                                    emptyListG = kotlin.collections.a0.g();
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                    if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                        ref$BooleanRef = ref$BooleanRef4;
                                        b0Var.q = null;
                                        b0Var.r = null;
                                        b0Var.s = null;
                                        jVar = j.f52371a;
                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                        if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                b0Var.T(iVar);
                                            }
                                            q1 q1Var111111112 = q1.f88180a;
                                            AnonymousClass2 anonymousClass111111113 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                        }
                                    }
                                }
                                break;
                            }
                        }
                    }
                    return coroutineSingletons;
                case 9:
                    Ref$ObjectRef ref$ObjectRef13 = instamartCartImpl$syncUpdateCartOps$2.b;
                    ref$BooleanRef = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef2 = ref$ObjectRef13;
                    iVar = iVar;
                    instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                    b0Var = b0Var2;
                    ref$BooleanRef.f87424a = true;
                    obj3 = ref$ObjectRef2.f87429a;
                    if (obj3 instanceof in.swiggy.android.imCart.data.d) {
                        lVar2 = l.f52373a;
                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 10;
                        if (j0Var3.emit(lVar2, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                b0Var.T(iVar);
                            }
                            q1 q1Var111111113 = q1.f88180a;
                            AnonymousClass2 anonymousClass111111114 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                            break;
                        }
                    } else if (obj3 instanceof in.swiggy.android.imCart.data.b) {
                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                            b0Var.T(iVar);
                        }
                        q1 q1Var111111114 = q1.f88180a;
                        AnonymousClass2 anonymousClass111111115 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                        break;
                    } else {
                        eVar = ((in.swiggy.android.imCart.data.b) obj3).b;
                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                        instamartCartImpl$syncUpdateCartOps$1.f51971c = null;
                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 11;
                        if (q0Var4.emit(eVar, instamartCartImpl$syncUpdateCartOps$1) == coroutineSingletons) {
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                            if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                                if (list != null) {
                                    objI1 = EmptySet.f87282a;
                                } else {
                                    objI1 = EmptySet.f87282a;
                                }
                                instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                                if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                                    ref$BooleanRef4 = ref$BooleanRef;
                                    emptyListG = kotlin.collections.a0.g();
                                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                                    if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                        ref$BooleanRef = ref$BooleanRef4;
                                        b0Var.q = null;
                                        b0Var.r = null;
                                        b0Var.s = null;
                                        jVar = j.f52371a;
                                        instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                        instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                        if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                                b0Var.T(iVar);
                                            }
                                            q1 q1Var111111115 = q1.f88180a;
                                            AnonymousClass2 anonymousClass111111116 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                        }
                                    }
                                }
                                break;
                            }
                        }
                    }
                    return coroutineSingletons;
                case 10:
                    Ref$ObjectRef ref$ObjectRef14 = instamartCartImpl$syncUpdateCartOps$2.b;
                    ref$BooleanRef = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef2 = ref$ObjectRef14;
                    iVar = iVar;
                    instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                    b0Var = b0Var2;
                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                        b0Var.T(iVar);
                    }
                    q1 q1Var111111116 = q1.f88180a;
                    AnonymousClass2 anonymousClass111111117 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                    break;
                case 11:
                    Ref$ObjectRef ref$ObjectRef15 = instamartCartImpl$syncUpdateCartOps$2.b;
                    ref$BooleanRef = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef2 = ref$ObjectRef15;
                    iVar = iVar;
                    instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                    b0Var = b0Var2;
                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 12;
                    if (q0Var3.emit(null, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                        list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                        if (list != null) {
                            objI1 = EmptySet.f87282a;
                        } else {
                            objI1 = EmptySet.f87282a;
                        }
                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                        if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                            ref$BooleanRef4 = ref$BooleanRef;
                            emptyListG = kotlin.collections.a0.g();
                            instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                            instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                            instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                            if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                                ref$BooleanRef = ref$BooleanRef4;
                                b0Var.q = null;
                                b0Var.r = null;
                                b0Var.s = null;
                                jVar = j.f52371a;
                                instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                                instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                                if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                        b0Var.T(iVar);
                                    }
                                    q1 q1Var111111117 = q1.f88180a;
                                    AnonymousClass2 anonymousClass111111118 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                                }
                            }
                        }
                        break;
                    }
                    return coroutineSingletons;
                case 12:
                    Ref$ObjectRef ref$ObjectRef16 = instamartCartImpl$syncUpdateCartOps$2.b;
                    ref$BooleanRef = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef2 = ref$ObjectRef16;
                    iVar = iVar;
                    instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                    b0Var = b0Var2;
                    list = ((in.swiggy.android.imCart.data.b) ref$ObjectRef2.f87429a).f52246c;
                    if (list != null) {
                        objI1 = EmptySet.f87282a;
                    } else {
                        objI1 = EmptySet.f87282a;
                    }
                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef;
                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 13;
                    if (q0Var2.emit(objI1, instamartCartImpl$syncUpdateCartOps$1) != coroutineSingletons) {
                        ref$BooleanRef4 = ref$BooleanRef;
                        emptyListG = kotlin.collections.a0.g();
                        instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                        instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                        instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                        instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                        if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                            ref$BooleanRef = ref$BooleanRef4;
                            b0Var.q = null;
                            b0Var.r = null;
                            b0Var.s = null;
                            jVar = j.f52371a;
                            instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                            instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                            if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                                if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                    b0Var.T(iVar);
                                }
                                q1 q1Var111111118 = q1.f88180a;
                                AnonymousClass2 anonymousClass111111119 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                                instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                                instamartCartImpl$syncUpdateCartOps$2.b = null;
                                instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                                instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                            }
                        }
                        break;
                    }
                    return coroutineSingletons;
                case 13:
                    Ref$ObjectRef ref$ObjectRef17 = instamartCartImpl$syncUpdateCartOps$2.b;
                    ref$BooleanRef = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef2 = ref$ObjectRef17;
                    iVar = iVar;
                    instamartCartImpl$syncUpdateCartOps$1 = instamartCartImpl$syncUpdateCartOps$2;
                    b0Var = b0Var2;
                    ref$BooleanRef4 = ref$BooleanRef;
                    emptyListG = kotlin.collections.a0.g();
                    instamartCartImpl$syncUpdateCartOps$1.f51970a = ref$BooleanRef4;
                    instamartCartImpl$syncUpdateCartOps$1.b = ref$ObjectRef2;
                    instamartCartImpl$syncUpdateCartOps$1.f51972d = 14;
                    instamartCartImpl$syncUpdateCartOps$2 = instamartCartImpl$syncUpdateCartOps$1;
                    if (b0.M(b0Var, emptyListG, true, null, instamartCartImpl$syncUpdateCartOps$2, 12) != coroutineSingletons) {
                        ref$BooleanRef = ref$BooleanRef4;
                        b0Var.q = null;
                        b0Var.r = null;
                        b0Var.s = null;
                        jVar = j.f52371a;
                        instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                        instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                        if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                            if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                                b0Var.T(iVar);
                            }
                            q1 q1Var111111119 = q1.f88180a;
                            AnonymousClass2 anonymousClass1111111110 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                            instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                            instamartCartImpl$syncUpdateCartOps$2.b = null;
                            instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                            instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                        }
                        break;
                    }
                    return coroutineSingletons;
                case 14:
                    Ref$ObjectRef ref$ObjectRef18 = instamartCartImpl$syncUpdateCartOps$2.b;
                    ref$BooleanRef = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef2 = ref$ObjectRef18;
                    iVar = iVar;
                    b0Var = b0Var2;
                    b0Var.q = null;
                    b0Var.r = null;
                    b0Var.s = null;
                    jVar = j.f52371a;
                    instamartCartImpl$syncUpdateCartOps$2.f51970a = ref$BooleanRef;
                    instamartCartImpl$syncUpdateCartOps$2.b = ref$ObjectRef2;
                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 15;
                    if (j0Var3.emit(jVar, instamartCartImpl$syncUpdateCartOps$2) != coroutineSingletons) {
                        if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                            b0Var.T(iVar);
                        }
                        q1 q1Var1111111110 = q1.f88180a;
                        AnonymousClass2 anonymousClass1111111111 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                        instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                        instamartCartImpl$syncUpdateCartOps$2.b = null;
                        instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                        instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                        break;
                    }
                    return coroutineSingletons;
                case 15:
                    Ref$ObjectRef ref$ObjectRef19 = instamartCartImpl$syncUpdateCartOps$2.b;
                    ref$BooleanRef = instamartCartImpl$syncUpdateCartOps$2.f51970a;
                    kotlin.l.b(obj);
                    ref$ObjectRef2 = ref$ObjectRef19;
                    iVar = iVar;
                    b0Var = b0Var2;
                    if (!(ref$ObjectRef2.f87429a instanceof in.swiggy.android.imCart.data.e)) {
                        b0Var.T(iVar);
                    }
                    q1 q1Var1111111111 = q1.f88180a;
                    AnonymousClass2 anonymousClass1111111112 = new AnonymousClass2(b0Var, iVar, ref$BooleanRef, null);
                    instamartCartImpl$syncUpdateCartOps$2.f51970a = null;
                    instamartCartImpl$syncUpdateCartOps$2.b = null;
                    instamartCartImpl$syncUpdateCartOps$2.f51971c = null;
                    instamartCartImpl$syncUpdateCartOps$2.f51972d = 16;
                    break;
                case 16:
                    kotlin.l.b(obj);
                    return Unit.f87273a;
                case 17:
                    Throwable th11 = (Throwable) instamartCartImpl$syncUpdateCartOps$2.f51971c;
                    kotlin.l.b(obj);
                    throw th11;
                default:
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (CancellationException e12) {
            e = e12;
        } catch (Throwable th12) {
            th = th12;
            ref$ObjectRef2 = ref$ObjectRef;
        }
    }
}
