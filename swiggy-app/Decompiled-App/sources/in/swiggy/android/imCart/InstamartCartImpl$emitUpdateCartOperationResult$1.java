package in.swiggy.android.imCart;

import android.content.SharedPreferences;
import in.swiggy.android.instamart_base.product.LpgCallout;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.InstamartCartImpl$emitUpdateCartOperationResult$1", f = "InstamartCartImpl.kt", l = {455, 457, 484, 492, 500, 515}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartImpl$emitUpdateCartOperationResult$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f51941a;
    public final /* synthetic */ in.swiggy.android.imCart.operations.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.rxcards.viewmodels.rig.o f51942c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f51943d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartImpl$emitUpdateCartOperationResult$1(in.swiggy.android.imCart.operations.i iVar, in.swiggy.android.widget.rxcards.viewmodels.rig.o oVar, b0 b0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = iVar;
        this.f51942c = oVar;
        this.f51943d = b0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCartImpl$emitUpdateCartOperationResult$1(this.b, this.f51942c, this.f51943d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartImpl$emitUpdateCartOperationResult$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:118:0x0212  */
    /* JADX WARN: Code duplicated, block: B:67:0x0146  */
    /* JADX WARN: Code duplicated, block: B:69:0x0149 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x014c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0150  */
    /* JADX WARN: Code duplicated, block: B:78:0x015b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0165  */
    /* JADX WARN: Code duplicated, block: B:84:0x0178  */
    /* JADX WARN: Code duplicated, block: B:86:0x017b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x017e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0182  */
    /* JADX WARN: Code duplicated, block: B:91:0x0194  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c7  */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0219, code lost:
    
        if (r6.emit(r8, r28) == r7) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r2.emit(in.swiggy.android.imCart.l.f52373a, r28) == r7) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0068, code lost:
    
        if (r2.emit(r0, r28) == r7) goto L120;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object obj2;
        String str;
        String str2;
        in.swiggy.android.imCart.data.l lVar;
        int i2;
        LpgCallout lpgCallout;
        int[] iArr;
        int i3;
        int i4;
        Object fVar;
        b0 b0Var = this.f51943d;
        kotlinx.coroutines.flow.j0 j0Var = b0Var.w;
        SharedPreferences sharedPreferences = b0Var.f52014l;
        kotlinx.coroutines.flow.j0 j0Var2 = b0Var.A;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = this.f51941a;
        in.swiggy.android.imCart.operations.i iVar = this.b;
        switch (i5) {
            case 0:
                kotlin.l.b(obj);
                boolean z2 = iVar instanceof in.swiggy.android.imCart.operations.f;
                String str3 = z2 ? ((in.swiggy.android.imCart.operations.f) iVar).f52423d : null;
                String itemId = z2 ? ((in.swiggy.android.imCart.operations.f) iVar).b.f52274c.getItemId() : null;
                in.swiggy.android.widget.rxcards.viewmodels.rig.o oVar = this.f51942c;
                if (!(oVar instanceof in.swiggy.android.imCart.listeners.c)) {
                    if (!(oVar instanceof in.swiggy.android.imCart.listeners.i) && !(oVar instanceof in.swiggy.android.imCart.listeners.d) && !(oVar instanceof in.swiggy.android.imCart.listeners.h)) {
                        androidx.work.impl.model.p.j();
                        return null;
                    }
                    if ((oVar instanceof in.swiggy.android.imCart.listeners.d) && z2) {
                        b0Var.O.g(iVar);
                    }
                    if ((oVar instanceof in.swiggy.android.imCart.listeners.h) && z2) {
                        androidx.work.impl.model.z zVar = b0Var.Q;
                        in.swiggy.android.imCart.operations.f fVar2 = (in.swiggy.android.imCart.operations.f) iVar;
                        obj2 = null;
                        String str4 = fVar2.f52423d;
                        in.swiggy.android.imCart.data.l lVar2 = fVar2.b;
                        LinkedHashMap linkedHashMap = b0Var.o;
                        zVar.getClass();
                        linkedHashMap.getClass();
                        z = z2;
                        String spinId = lVar2.f52274c.getSpinId();
                        str = str3;
                        LinkedHashSet linkedHashSet = (LinkedHashSet) zVar.f12685c;
                        if (!linkedHashSet.contains(spinId)) {
                            str2 = itemId;
                            if (oVar instanceof in.swiggy.android.imCart.listeners.e) {
                                in.swiggy.android.imCart.listeners.e eVar = (in.swiggy.android.imCart.listeners.e) oVar;
                                fVar = new in.swiggy.android.imCart.halfcard.flashSale.e(eVar.f52379e, eVar.f52377c, eVar.f52378d, eVar.f52380f, eVar.f52381g, fVar2.f52423d);
                            } else if (oVar instanceof in.swiggy.android.imCart.listeners.g) {
                                in.swiggy.android.imCart.listeners.g gVar = (in.swiggy.android.imCart.listeners.g) oVar;
                                fVar = new in.swiggy.android.imCart.halfcard.flashSale.g(gVar.f52383c, gVar.f52384d, gVar.f52385e, str4);
                            } else if (oVar instanceof in.swiggy.android.imCart.listeners.f) {
                                in.swiggy.android.imCart.data.l lVar3 = (in.swiggy.android.imCart.data.l) linkedHashMap.get(lVar2.f52274c.getItemId());
                                if (lVar3 != null) {
                                    fVar = new in.swiggy.android.imCart.halfcard.flashSale.f(lVar3, str4);
                                }
                            } else {
                                fVar = null;
                            }
                            if (fVar != null) {
                                linkedHashSet.add(spinId);
                                ((kotlinx.coroutines.channels.b) zVar.b).g(fVar);
                            }
                        }
                        if (z && (lpgCallout = ((in.swiggy.android.imCart.operations.f) iVar).f52429j) != null) {
                            LpgCallout.LpgType lpgType = lpgCallout.getLpgType();
                            sharedPreferences.getClass();
                            lpgType.getClass();
                            iArr = in.swiggy.android.imCart.capping.a.f52018a;
                            i3 = iArr[lpgType.ordinal()];
                            if (i3 != 1) {
                                if (i3 != 2) {
                                    if (i3 != 3) {
                                        androidx.work.impl.model.p.j();
                                        return obj2;
                                    }
                                } else if (!in.swiggy.android.imCart.capping.b.b && sharedPreferences.getInt("lpg_kyc_popup_refill_shown_count", 0) < 3) {
                                    LpgCallout.LpgType lpgType2 = lpgCallout.getLpgType();
                                    sharedPreferences.getClass();
                                    lpgType2.getClass();
                                    i4 = iArr[lpgType2.ordinal()];
                                    if (i4 != 1) {
                                        in.swiggy.android.imCart.capping.b.f52019a = true;
                                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                        editorEdit.putInt("lpg_kyc_popup_new_shown_count", sharedPreferences.getInt("lpg_kyc_popup_new_shown_count", 0) + 1);
                                        editorEdit.apply();
                                    } else if (i4 != 2) {
                                        in.swiggy.android.imCart.capping.b.b = true;
                                        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                                        editorEdit2.putInt("lpg_kyc_popup_refill_shown_count", sharedPreferences.getInt("lpg_kyc_popup_refill_shown_count", 0) + 1);
                                        editorEdit2.apply();
                                    } else if (i4 != 3) {
                                        androidx.work.impl.model.p.j();
                                        return obj2;
                                    }
                                    b0Var.P.g(iVar);
                                }
                            } else if (!in.swiggy.android.imCart.capping.b.f52019a && sharedPreferences.getInt("lpg_kyc_popup_new_shown_count", 0) < 3) {
                                LpgCallout.LpgType lpgType3 = lpgCallout.getLpgType();
                                sharedPreferences.getClass();
                                lpgType3.getClass();
                                i4 = iArr[lpgType3.ordinal()];
                                if (i4 != 1) {
                                    in.swiggy.android.imCart.capping.b.f52019a = true;
                                    SharedPreferences.Editor editorEdit3 = sharedPreferences.edit();
                                    editorEdit3.putInt("lpg_kyc_popup_new_shown_count", sharedPreferences.getInt("lpg_kyc_popup_new_shown_count", 0) + 1);
                                    editorEdit3.apply();
                                } else if (i4 != 2) {
                                    in.swiggy.android.imCart.capping.b.b = true;
                                    SharedPreferences.Editor editorEdit4 = sharedPreferences.edit();
                                    editorEdit4.putInt("lpg_kyc_popup_refill_shown_count", sharedPreferences.getInt("lpg_kyc_popup_refill_shown_count", 0) + 1);
                                    editorEdit4.apply();
                                } else if (i4 != 3) {
                                    androidx.work.impl.model.p.j();
                                    return obj2;
                                }
                                b0Var.P.g(iVar);
                            }
                        }
                        if (z) {
                            in.swiggy.android.imCart.operations.f fVar3 = (in.swiggy.android.imCart.operations.f) iVar;
                            lVar = fVar3.b;
                            i2 = fVar3.f52422c;
                            this.f51941a = 3;
                            if (b0.f(b0Var, lVar, i2, str, str2, this) != coroutineSingletons) {
                                this.f51941a = 6;
                            }
                        } else if (iVar instanceof in.swiggy.android.imCart.operations.d) {
                            this.f51941a = 4;
                            if (j0Var2.emit(k.f52372a, this) != coroutineSingletons) {
                                this.f51941a = 6;
                            }
                        } else if ((iVar instanceof in.swiggy.android.imCart.operations.e) || (iVar instanceof in.swiggy.android.imCart.operations.g) || (iVar instanceof in.swiggy.android.imCart.operations.b)) {
                            this.f51941a = 6;
                        } else {
                            if (iVar instanceof in.swiggy.android.imCart.operations.c) {
                                in.swiggy.android.imCart.operations.c cVar = (in.swiggy.android.imCart.operations.c) iVar;
                                in.swiggy.android.imCart.data.l lVar4 = cVar.f52415e;
                                in.swiggy.android.imCart.operations.f fVar4 = new in.swiggy.android.imCart.operations.f(lVar4.f52273a, lVar4, lVar4.b, cVar.f52413c, false, false, null, true, false, null, 1824);
                                this.f51941a = 5;
                                if (j0Var.emit(fVar4, this) != coroutineSingletons) {
                                }
                            } else if (!(iVar instanceof in.swiggy.android.imCart.operations.h)) {
                                androidx.work.impl.model.p.j();
                                return obj2;
                            }
                            this.f51941a = 6;
                        }
                    } else {
                        z = z2;
                        obj2 = null;
                        str = str3;
                    }
                    str2 = itemId;
                    if (z) {
                        LpgCallout.LpgType lpgType4 = lpgCallout.getLpgType();
                        sharedPreferences.getClass();
                        lpgType4.getClass();
                        iArr = in.swiggy.android.imCart.capping.a.f52018a;
                        i3 = iArr[lpgType4.ordinal()];
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    androidx.work.impl.model.p.j();
                                    return obj2;
                                }
                            } else if (!in.swiggy.android.imCart.capping.b.b) {
                                LpgCallout.LpgType lpgType5 = lpgCallout.getLpgType();
                                sharedPreferences.getClass();
                                lpgType5.getClass();
                                i4 = iArr[lpgType5.ordinal()];
                                if (i4 != 1) {
                                    in.swiggy.android.imCart.capping.b.f52019a = true;
                                    SharedPreferences.Editor editorEdit5 = sharedPreferences.edit();
                                    editorEdit5.putInt("lpg_kyc_popup_new_shown_count", sharedPreferences.getInt("lpg_kyc_popup_new_shown_count", 0) + 1);
                                    editorEdit5.apply();
                                } else if (i4 != 2) {
                                    in.swiggy.android.imCart.capping.b.b = true;
                                    SharedPreferences.Editor editorEdit6 = sharedPreferences.edit();
                                    editorEdit6.putInt("lpg_kyc_popup_refill_shown_count", sharedPreferences.getInt("lpg_kyc_popup_refill_shown_count", 0) + 1);
                                    editorEdit6.apply();
                                } else if (i4 != 3) {
                                    androidx.work.impl.model.p.j();
                                    return obj2;
                                }
                                b0Var.P.g(iVar);
                            }
                        } else if (!in.swiggy.android.imCart.capping.b.f52019a) {
                            LpgCallout.LpgType lpgType6 = lpgCallout.getLpgType();
                            sharedPreferences.getClass();
                            lpgType6.getClass();
                            i4 = iArr[lpgType6.ordinal()];
                            if (i4 != 1) {
                                in.swiggy.android.imCart.capping.b.f52019a = true;
                                SharedPreferences.Editor editorEdit7 = sharedPreferences.edit();
                                editorEdit7.putInt("lpg_kyc_popup_new_shown_count", sharedPreferences.getInt("lpg_kyc_popup_new_shown_count", 0) + 1);
                                editorEdit7.apply();
                            } else if (i4 != 2) {
                                in.swiggy.android.imCart.capping.b.b = true;
                                SharedPreferences.Editor editorEdit8 = sharedPreferences.edit();
                                editorEdit8.putInt("lpg_kyc_popup_refill_shown_count", sharedPreferences.getInt("lpg_kyc_popup_refill_shown_count", 0) + 1);
                                editorEdit8.apply();
                            } else if (i4 != 3) {
                                androidx.work.impl.model.p.j();
                                return obj2;
                            }
                            b0Var.P.g(iVar);
                        }
                    }
                    if (z) {
                        in.swiggy.android.imCart.operations.f fVar5 = (in.swiggy.android.imCart.operations.f) iVar;
                        lVar = fVar5.b;
                        i2 = fVar5.f52422c;
                        this.f51941a = 3;
                        if (b0.f(b0Var, lVar, i2, str, str2, this) != coroutineSingletons) {
                            this.f51941a = 6;
                        }
                    } else if (iVar instanceof in.swiggy.android.imCart.operations.d) {
                        this.f51941a = 4;
                        if (j0Var2.emit(k.f52372a, this) != coroutineSingletons) {
                            this.f51941a = 6;
                        }
                    } else if (iVar instanceof in.swiggy.android.imCart.operations.e) {
                        this.f51941a = 6;
                    } else {
                        this.f51941a = 6;
                    }
                    break;
                } else {
                    in.swiggy.android.imCart.listeners.c cVar2 = (in.swiggy.android.imCart.listeners.c) oVar;
                    if (!cVar2.f52375d) {
                        m mVar = new m(cVar2.f52374c, str3, itemId);
                        this.f51941a = 2;
                    } else {
                        this.f51941a = 1;
                    }
                    break;
                }
                return coroutineSingletons;
            case 1:
            case 2:
            case 6:
                kotlin.l.b(obj);
                return Unit.f87273a;
            case 3:
            case 4:
            case 5:
                kotlin.l.b(obj);
                this.f51941a = 6;
                break;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
