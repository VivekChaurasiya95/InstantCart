package androidx.room.util;

import androidx.room.Transactor$SQLiteTransactionType;
import androidx.room.c0;
import androidx.room.coroutines.n;
import androidx.room.d0;
import androidx.room.i;
import androidx.room.u;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import org.bouncycastle.crypto.agreement.jpake.JPAKEParticipant;

/* JADX INFO: loaded from: classes.dex */
@kotlin.coroutines.jvm.internal.c(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1", f = "DBUtil.android.kt", l = {56, 57, 59, JPAKEParticipant.STATE_ROUND_3_CREATED}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"R", "Landroidx/room/d0;", "transactor", "<anonymous>"}, k = 3, mv = {2, 0, 0})
public final class DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Transactor$SQLiteTransactionType f11871a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f11872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f11873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f11874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f11875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function1 f11876g;

    /* JADX INFO: renamed from: androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", l = {}, m = "invokeSuspend")
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"R", "Landroidx/room/c0;", "<anonymous>"}, k = 3, mv = {2, 0, 0})
    public final class AnonymousClass1 extends SuspendLambda implements Function2<c0, kotlin.coroutines.d<Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f11877a;
        public final /* synthetic */ Function1 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function1 function1, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.b, dVar);
            anonymousClass1.f11877a = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((c0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            c0 c0Var = (c0) this.f11877a;
            c0Var.getClass();
            return this.b.invoke(((n) c0Var).d());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1(u uVar, kotlin.coroutines.d dVar, Function1 function1, boolean z, boolean z2) {
        super(2, dVar);
        this.f11873d = z;
        this.f11874e = z2;
        this.f11875f = uVar;
        this.f11876g = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1 dBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1 = new DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1(this.f11875f, dVar, this.f11876g, this.f11873d, this.f11874e);
        dBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1.f11872c = obj;
        return dBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009c A[DONT_INVERT, PHI: r1 r12
  0x009c: PHI (r1v11 androidx.room.d0) = (r1v8 androidx.room.d0), (r1v16 androidx.room.d0) binds: [B:34:0x0099, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]
  0x009c: PHI (r12v15 java.lang.Object) = (r12v13 java.lang.Object), (r12v0 java.lang.Object) binds: [B:34:0x0099, B:11:0x0026] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c2 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Transactor$SQLiteTransactionType transactor$SQLiteTransactionType;
        d0 d0Var;
        Transactor$SQLiteTransactionType transactor$SQLiteTransactionType2;
        d0 d0Var2;
        d0 d0Var3;
        Object objC;
        Object obj2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        Function1 function1 = this.f11876g;
        u uVar = this.f11875f;
        boolean z = this.f11874e;
        if (i2 == 0) {
            l.b(obj);
            d0 d0Var4 = (d0) this.f11872c;
            if (!this.f11873d) {
                d0Var4.getClass();
                return function1.invoke(((n) d0Var4).d());
            }
            transactor$SQLiteTransactionType = z ? Transactor$SQLiteTransactionType.DEFERRED : Transactor$SQLiteTransactionType.IMMEDIATE;
            if (z) {
                Transactor$SQLiteTransactionType transactor$SQLiteTransactionType3 = transactor$SQLiteTransactionType;
                d0Var = d0Var4;
                transactor$SQLiteTransactionType2 = transactor$SQLiteTransactionType3;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(function1, null);
                this.f11872c = d0Var;
                this.f11871a = null;
                this.b = 3;
                obj = d0Var.a(transactor$SQLiteTransactionType2, anonymousClass1, this);
                if (obj != coroutineSingletons) {
                    if (z) {
                        return obj;
                    }
                    this.f11872c = obj;
                    this.b = 4;
                    objC = d0Var.c(this);
                    if (objC != coroutineSingletons) {
                        Object obj3 = obj;
                        obj = objC;
                        obj2 = obj3;
                        if (!((Boolean) obj).booleanValue()) {
                            i iVarJ = uVar.j();
                            iVarJ.b.e(iVarJ.f11820e, iVarJ.f11821f);
                        }
                        return obj2;
                    }
                }
            } else {
                this.f11872c = d0Var4;
                this.f11871a = transactor$SQLiteTransactionType;
                this.b = 1;
                Object objC2 = d0Var4.c(this);
                if (objC2 != coroutineSingletons) {
                    d0Var2 = d0Var4;
                    obj = objC2;
                }
            }
            return coroutineSingletons;
        }
        if (i2 == 1) {
            transactor$SQLiteTransactionType = this.f11871a;
            d0Var2 = (d0) this.f11872c;
            l.b(obj);
        } else {
            if (i2 == 2) {
                transactor$SQLiteTransactionType = this.f11871a;
                d0Var3 = (d0) this.f11872c;
                l.b(obj);
                transactor$SQLiteTransactionType2 = transactor$SQLiteTransactionType;
                d0Var = d0Var3;
                AnonymousClass1 anonymousClass2 = new AnonymousClass1(function1, null);
                this.f11872c = d0Var;
                this.f11871a = null;
                this.b = 3;
                obj = d0Var.a(transactor$SQLiteTransactionType2, anonymousClass2, this);
                if (obj != coroutineSingletons) {
                    if (z) {
                        return obj;
                    }
                    this.f11872c = obj;
                    this.b = 4;
                    objC = d0Var.c(this);
                    if (objC != coroutineSingletons) {
                        Object obj4 = obj;
                        obj = objC;
                        obj2 = obj4;
                    }
                }
                return coroutineSingletons;
            }
            if (i2 == 3) {
                d0Var = (d0) this.f11872c;
                l.b(obj);
                if (z) {
                    return obj;
                }
                this.f11872c = obj;
                this.b = 4;
                objC = d0Var.c(this);
                if (objC != coroutineSingletons) {
                    Object obj5 = obj;
                    obj = objC;
                    obj2 = obj5;
                }
                return coroutineSingletons;
            }
            if (i2 != 4) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = this.f11872c;
            l.b(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            i iVarJ2 = uVar.j();
            iVarJ2.b.e(iVarJ2.f11820e, iVarJ2.f11821f);
        }
        return obj2;
        if (((Boolean) obj).booleanValue()) {
            transactor$SQLiteTransactionType2 = transactor$SQLiteTransactionType;
            d0Var = d0Var2;
            AnonymousClass1 anonymousClass3 = new AnonymousClass1(function1, null);
            this.f11872c = d0Var;
            this.f11871a = null;
            this.b = 3;
            obj = d0Var.a(transactor$SQLiteTransactionType2, anonymousClass3, this);
            if (obj != coroutineSingletons) {
                if (z) {
                    return obj;
                }
                this.f11872c = obj;
                this.b = 4;
                objC = d0Var.c(this);
                if (objC != coroutineSingletons) {
                    Object obj6 = obj;
                    obj = objC;
                    obj2 = obj6;
                    if (!((Boolean) obj).booleanValue()) {
                        i iVarJ3 = uVar.j();
                        iVarJ3.b.e(iVarJ3.f11820e, iVarJ3.f11821f);
                    }
                    return obj2;
                }
            }
        } else {
            i iVarJ4 = uVar.j();
            this.f11872c = d0Var2;
            this.f11871a = transactor$SQLiteTransactionType;
            this.b = 2;
            if (iVarJ4.a(this) != coroutineSingletons) {
                d0Var3 = d0Var2;
                transactor$SQLiteTransactionType2 = transactor$SQLiteTransactionType;
                d0Var = d0Var3;
                AnonymousClass1 anonymousClass4 = new AnonymousClass1(function1, null);
                this.f11872c = d0Var;
                this.f11871a = null;
                this.b = 3;
                obj = d0Var.a(transactor$SQLiteTransactionType2, anonymousClass4, this);
                if (obj != coroutineSingletons) {
                    if (z) {
                        return obj;
                    }
                    this.f11872c = obj;
                    this.b = 4;
                    objC = d0Var.c(this);
                    if (objC != coroutineSingletons) {
                        Object obj7 = obj;
                        obj = objC;
                        obj2 = obj7;
                        if (!((Boolean) obj).booleanValue()) {
                            i iVarJ5 = uVar.j();
                            iVarJ5.b.e(iVarJ5.f11820e, iVarJ5.f11821f);
                        }
                        return obj2;
                    }
                }
            }
        }
        return coroutineSingletons;
    }
}
