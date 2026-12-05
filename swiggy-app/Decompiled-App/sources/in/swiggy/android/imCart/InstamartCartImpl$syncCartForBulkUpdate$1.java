package in.swiggy.android.imCart;

import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.InstamartCartImpl$syncCartForBulkUpdate$1", f = "InstamartCartImpl.kt", l = {548, 558, 562, 569, 570, 571, 572, 576, 580, 584}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartImpl$syncCartForBulkUpdate$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.imCart.data.e f51965a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f51966c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.imCart.operations.b f51967d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashMap f51968e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartImpl$syncCartForBulkUpdate$1(b0 b0Var, in.swiggy.android.imCart.operations.b bVar, HashMap map, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f51966c = b0Var;
        this.f51967d = bVar;
        this.f51968e = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCartImpl$syncCartForBulkUpdate$1(this.f51966c, this.f51967d, this.f51968e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartImpl$syncCartForBulkUpdate$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f1 A[PHI: r0 r11
  0x00f1: PHI (r0v33 in.swiggy.android.imCart.b0) = (r0v26 in.swiggy.android.imCart.b0), (r0v35 in.swiggy.android.imCart.b0) binds: [B:45:0x00ed, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r11v5 in.swiggy.android.imCart.data.f) = (r11v3 in.swiggy.android.imCart.data.f), (r11v7 in.swiggy.android.imCart.data.f) binds: [B:45:0x00ed, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:49:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:52:0x0106 A[PHI: r0
  0x0106: PHI (r0v36 in.swiggy.android.imCart.b0) = (r0v33 in.swiggy.android.imCart.b0), (r0v33 in.swiggy.android.imCart.b0), (r0v37 in.swiggy.android.imCart.b0) binds: [B:48:0x00f5, B:50:0x0102, B:8:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:55:0x0114 A[PHI: r0
  0x0114: PHI (r0v38 in.swiggy.android.imCart.b0) = (r0v36 in.swiggy.android.imCart.b0), (r0v41 in.swiggy.android.imCart.b0) binds: [B:53:0x0111, B:7:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x0124  */
    /* JADX WARN: Code duplicated, block: B:60:0x0129  */
    /* JADX WARN: Code duplicated, block: B:63:0x0138  */
    /* JADX WARN: Code duplicated, block: B:65:0x013c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0150 A[PHI: r0
  0x0150: PHI (r0v43 in.swiggy.android.imCart.b0) = (r0v19 in.swiggy.android.imCart.b0), (r0v47 in.swiggy.android.imCart.b0) binds: [B:66:0x014d, B:6:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x0168  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c0, code lost:
    
        if (r7.emit(r1, r13) == r8) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0121, code lost:
    
        if (r0.emit(in.swiggy.android.imCart.operations.a.f52409a, r13) == r8) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0135, code lost:
    
        if (r7.emit(in.swiggy.android.imCart.d.f52208a, r13) == r8) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0162, code lost:
    
        if (r7.emit(in.swiggy.android.imCart.a.f52001a, r13) == r8) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0179, code lost:
    
        if (r7.emit(r0, r13) == r8) goto L77;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        in.swiggy.android.imCart.data.i iVarA;
        Object objE;
        in.swiggy.android.imCart.operations.b bVar;
        in.swiggy.android.imCart.data.f fVar;
        b0 b0Var;
        EmptyList emptyList;
        List list;
        String str;
        b0 b0Var2;
        String string;
        OfferToastInfo offerToastInfo;
        kotlinx.coroutines.flow.j0 j0Var;
        b0 b0Var3 = this.f51966c;
        kotlinx.coroutines.flow.j0 j0Var2 = b0Var3.E;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        in.swiggy.android.imCart.operations.b bVar2 = this.f51967d;
        switch (i2) {
            case 0:
                kotlin.l.b(obj);
                e0 cart = b0Var3.getCart();
                in.swiggy.android.imCart.models.b bVar3 = b0Var3.f52015m;
                in.swiggy.koordinates.compass.core.dataModels.j jVar = bVar3 != null ? bVar3.b : null;
                if (jVar != null && (cart instanceof c0)) {
                    int i3 = a0.f52002a[bVar2.b.ordinal()];
                    if (i3 == 1) {
                        iVarA = in.swiggy.android.imCart.data.i.a(((c0) cart).f52017a, EmptyList.f87280a, null, 16381);
                    } else if (i3 == 2) {
                        iVarA = ((c0) cart).f52017a;
                    } else {
                        if (i3 != 3) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        iVarA = in.swiggy.android.imCart.data.i.a(((c0) cart).f52017a, bVar2.f52410a, null, 16381);
                    }
                    in.swiggy.android.imCart.data.a aVar = b0Var3.f52004a;
                    this.b = 2;
                    objE = aVar.e(iVarA, jVar, this.f51968e, bVar2, this);
                    bVar = bVar2;
                    if (objE != coroutineSingletons) {
                        fVar = (in.swiggy.android.imCart.data.f) objE;
                        if (!(fVar instanceof in.swiggy.android.imCart.data.c)) {
                            string = ((in.swiggy.android.imCart.data.c) fVar).f52247a;
                            if (string == null) {
                                string = b0Var3.f52006d.getString(p0.bulk_addition_default_error);
                            }
                            b bVar4 = new b(string);
                            this.f51965a = null;
                            this.b = 3;
                        } else if (!(fVar instanceof in.swiggy.android.imCart.data.e)) {
                            in.swiggy.android.imCart.data.e eVar = (in.swiggy.android.imCart.data.e) fVar;
                            b0Var3.p = eVar.f52252e;
                            b0Var3.q = eVar.f52253f;
                            b0Var3.r = eVar.f52254g;
                            b0Var3.s = eVar.f52255h;
                            list = eVar.f52249a;
                            str = bVar.f52411c;
                            this.f51965a = eVar;
                            this.b = 4;
                            b0Var2 = b0Var3;
                            if (b0.M(b0Var2, list, false, str, this, 8) != coroutineSingletons) {
                                offerToastInfo = ((in.swiggy.android.imCart.data.e) fVar).f52256i;
                                if (offerToastInfo != null) {
                                    this.f51965a = null;
                                    this.b = 6;
                                    if (j0Var2.emit(e.f52336a, this) != coroutineSingletons) {
                                        kotlinx.coroutines.flow.j0 j0Var3 = b0Var2.F;
                                        this.f51965a = null;
                                        this.b = 7;
                                    }
                                } else {
                                    j0Var = b0Var2.R;
                                    this.f51965a = null;
                                    this.b = 5;
                                    if (j0Var.emit(offerToastInfo, this) != coroutineSingletons) {
                                        this.f51965a = null;
                                        this.b = 6;
                                        if (j0Var2.emit(e.f52336a, this) != coroutineSingletons) {
                                            kotlinx.coroutines.flow.j0 j0Var4 = b0Var2.F;
                                            this.f51965a = null;
                                            this.b = 7;
                                        }
                                    }
                                }
                            }
                        } else {
                            b0Var = b0Var3;
                            if (fVar instanceof in.swiggy.android.imCart.data.d) {
                                this.f51965a = null;
                                this.b = 8;
                            } else {
                                if (fVar instanceof in.swiggy.android.imCart.data.b) {
                                    androidx.work.impl.model.p.j();
                                    return null;
                                }
                                emptyList = EmptyList.f87280a;
                                this.f51965a = null;
                                this.b = 9;
                                if (b0.M(b0Var, emptyList, true, null, this, 12) != coroutineSingletons) {
                                    b0Var.q = null;
                                    b0Var.r = null;
                                    b0Var.s = null;
                                    this.f51965a = null;
                                    this.b = 10;
                                }
                            }
                        }
                    }
                    break;
                } else {
                    b bVar5 = new b("Oops, something went wrong. Try again later");
                    this.b = 1;
                    break;
                }
                return coroutineSingletons;
            case 1:
                kotlin.l.b(obj);
                return Unit.f87273a;
            case 2:
                kotlin.l.b(obj);
                objE = obj;
                bVar = bVar2;
                fVar = (in.swiggy.android.imCart.data.f) objE;
                if (!(fVar instanceof in.swiggy.android.imCart.data.c)) {
                    if (!(fVar instanceof in.swiggy.android.imCart.data.e)) {
                        b0Var = b0Var3;
                        if (fVar instanceof in.swiggy.android.imCart.data.d) {
                            this.f51965a = null;
                            this.b = 8;
                        } else {
                            if (fVar instanceof in.swiggy.android.imCart.data.b) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            emptyList = EmptyList.f87280a;
                            this.f51965a = null;
                            this.b = 9;
                            if (b0.M(b0Var, emptyList, true, null, this, 12) != coroutineSingletons) {
                                b0Var.q = null;
                                b0Var.r = null;
                                b0Var.s = null;
                                this.f51965a = null;
                                this.b = 10;
                            }
                        }
                        break;
                    } else {
                        in.swiggy.android.imCart.data.e eVar2 = (in.swiggy.android.imCart.data.e) fVar;
                        b0Var3.p = eVar2.f52252e;
                        b0Var3.q = eVar2.f52253f;
                        b0Var3.r = eVar2.f52254g;
                        b0Var3.s = eVar2.f52255h;
                        list = eVar2.f52249a;
                        str = bVar.f52411c;
                        this.f51965a = eVar2;
                        this.b = 4;
                        b0Var2 = b0Var3;
                        if (b0.M(b0Var2, list, false, str, this, 8) != coroutineSingletons) {
                            offerToastInfo = ((in.swiggy.android.imCart.data.e) fVar).f52256i;
                            if (offerToastInfo != null) {
                                this.f51965a = null;
                                this.b = 6;
                                if (j0Var2.emit(e.f52336a, this) != coroutineSingletons) {
                                    kotlinx.coroutines.flow.j0 j0Var5 = b0Var2.F;
                                    this.f51965a = null;
                                    this.b = 7;
                                }
                            } else {
                                j0Var = b0Var2.R;
                                this.f51965a = null;
                                this.b = 5;
                                if (j0Var.emit(offerToastInfo, this) != coroutineSingletons) {
                                    this.f51965a = null;
                                    this.b = 6;
                                    if (j0Var2.emit(e.f52336a, this) != coroutineSingletons) {
                                        kotlinx.coroutines.flow.j0 j0Var6 = b0Var2.F;
                                        this.f51965a = null;
                                        this.b = 7;
                                    }
                                }
                            }
                        }
                        break;
                    }
                    return coroutineSingletons;
                }
                string = ((in.swiggy.android.imCart.data.c) fVar).f52247a;
                if (string == null) {
                    string = b0Var3.f52006d.getString(p0.bulk_addition_default_error);
                }
                b bVar6 = new b(string);
                this.f51965a = null;
                this.b = 3;
                break;
                break;
            case 3:
            case 7:
            case 8:
            case 10:
                kotlin.l.b(obj);
                return Unit.f87273a;
            case 4:
                in.swiggy.android.imCart.data.e eVar3 = this.f51965a;
                kotlin.l.b(obj);
                fVar = eVar3;
                b0Var2 = b0Var3;
                offerToastInfo = ((in.swiggy.android.imCart.data.e) fVar).f52256i;
                if (offerToastInfo != null) {
                    j0Var = b0Var2.R;
                    this.f51965a = null;
                    this.b = 5;
                    if (j0Var.emit(offerToastInfo, this) != coroutineSingletons) {
                        this.f51965a = null;
                        this.b = 6;
                        if (j0Var2.emit(e.f52336a, this) != coroutineSingletons) {
                            kotlinx.coroutines.flow.j0 j0Var7 = b0Var2.F;
                            this.f51965a = null;
                            this.b = 7;
                        }
                    }
                    break;
                } else {
                    this.f51965a = null;
                    this.b = 6;
                    if (j0Var2.emit(e.f52336a, this) != coroutineSingletons) {
                        kotlinx.coroutines.flow.j0 j0Var8 = b0Var2.F;
                        this.f51965a = null;
                        this.b = 7;
                    }
                    break;
                }
                return coroutineSingletons;
            case 5:
                kotlin.l.b(obj);
                b0Var2 = b0Var3;
                this.f51965a = null;
                this.b = 6;
                if (j0Var2.emit(e.f52336a, this) != coroutineSingletons) {
                    kotlinx.coroutines.flow.j0 j0Var9 = b0Var2.F;
                    this.f51965a = null;
                    this.b = 7;
                    break;
                }
                return coroutineSingletons;
            case 6:
                kotlin.l.b(obj);
                b0Var2 = b0Var3;
                kotlinx.coroutines.flow.j0 j0Var10 = b0Var2.F;
                this.f51965a = null;
                this.b = 7;
                break;
            case 9:
                kotlin.l.b(obj);
                b0Var = b0Var3;
                b0Var.q = null;
                b0Var.r = null;
                b0Var.s = null;
                this.f51965a = null;
                this.b = 10;
                break;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
