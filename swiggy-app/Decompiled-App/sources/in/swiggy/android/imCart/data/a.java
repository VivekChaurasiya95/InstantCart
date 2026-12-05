package in.swiggy.android.imCart.data;

import androidx.work.impl.model.p;
import in.swiggy.android.couponless_offers_kit.data.discount.CouponLessCroutonData;
import in.swiggy.android.imCart.data.network.PostCartSource;
import in.swiggy.android.imCart.models.discount.StealDealDataSource;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.NudgeComms;
import in.swiggy.dls.im.componentkit.croutons.cart.d0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.imCart.data.network.a f52237a;
    public final in.swiggy.android.imCart.data.persistance.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.imCart.usecase.b f52238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f52239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f52240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q0 f52241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j0 f52242g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j0 f52243h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.dls.im.componentkit.croutons.cart.a f52244i;

    public a(in.swiggy.android.imCart.data.network.a aVar, in.swiggy.android.imCart.data.persistance.a aVar2, in.swiggy.android.imCart.usecase.b bVar) {
        this.f52237a = aVar;
        this.b = aVar2;
        this.f52238c = bVar;
        q0 q0VarA = kotlinx.coroutines.flow.i.a(null);
        this.f52239d = q0VarA;
        this.f52240e = q0VarA;
        this.f52241f = kotlinx.coroutines.flow.i.a(null);
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 0, null, 7);
        this.f52242g = j0VarB;
        this.f52243h = j0VarB;
        new HashMap();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0081  */
    /* JADX WARN: Code duplicated, block: B:38:0x0091 A[PHI: r2
  0x0091: PHI (r2v5 boolean) = (r2v4 boolean), (r2v9 boolean) binds: [B:36:0x008e, B:19:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x009f A[PHI: r2
  0x009f: PHI (r2v6 boolean) = (r2v5 boolean), (r2v10 boolean) binds: [B:39:0x009c, B:18:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:44:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        CartRepositoryImpl$clearCartIfExpiredOnForeground$1 cartRepositoryImpl$clearCartIfExpiredOnForeground$1;
        boolean zBooleanValue;
        boolean z;
        if (continuationImpl instanceof CartRepositoryImpl$clearCartIfExpiredOnForeground$1) {
            cartRepositoryImpl$clearCartIfExpiredOnForeground$1 = (CartRepositoryImpl$clearCartIfExpiredOnForeground$1) continuationImpl;
            int i2 = cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52212d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52212d = i2 - Integer.MIN_VALUE;
            } else {
                cartRepositoryImpl$clearCartIfExpiredOnForeground$1 = new CartRepositoryImpl$clearCartIfExpiredOnForeground$1(this, continuationImpl);
            }
        } else {
            cartRepositoryImpl$clearCartIfExpiredOnForeground$1 = new CartRepositoryImpl$clearCartIfExpiredOnForeground$1(this, continuationImpl);
        }
        Object objB = cartRepositoryImpl$clearCartIfExpiredOnForeground$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52212d;
        if (i3 == 0) {
            kotlin.l.b(objB);
            cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52212d = 1;
            objB = this.b.f52324a.b();
            if (objB != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            kotlin.l.b(objB);
        } else {
            if (i3 == 2) {
                kotlin.l.b(objB);
                zBooleanValue = ((Boolean) objB).booleanValue();
                if (zBooleanValue) {
                    in.swiggy.dls.im.componentkit.croutons.cart.a aVar = this.f52244i;
                    cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52210a = zBooleanValue;
                    cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52212d = 3;
                    this.f52239d.k(aVar);
                    if (Unit.f87273a != coroutineSingletons) {
                        cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52210a = zBooleanValue;
                        cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52212d = 4;
                        this.f52241f.k(null);
                        if (Unit.f87273a != coroutineSingletons) {
                            cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52210a = zBooleanValue;
                            cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52212d = 5;
                            if (this.f52242g.emit(null, cartRepositoryImpl$clearCartIfExpiredOnForeground$1) != coroutineSingletons) {
                                z = zBooleanValue;
                            }
                        }
                    }
                    return coroutineSingletons;
                }
                return Boolean.valueOf(zBooleanValue);
            }
            if (i3 == 3) {
                zBooleanValue = cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52210a;
                kotlin.l.b(objB);
                cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52210a = zBooleanValue;
                cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52212d = 4;
                this.f52241f.k(null);
                if (Unit.f87273a != coroutineSingletons) {
                    cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52210a = zBooleanValue;
                    cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52212d = 5;
                    if (this.f52242g.emit(null, cartRepositoryImpl$clearCartIfExpiredOnForeground$1) != coroutineSingletons) {
                        z = zBooleanValue;
                    }
                }
                return coroutineSingletons;
            }
            if (i3 == 4) {
                zBooleanValue = cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52210a;
                kotlin.l.b(objB);
                cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52210a = zBooleanValue;
                cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52212d = 5;
                if (this.f52242g.emit(null, cartRepositoryImpl$clearCartIfExpiredOnForeground$1) != coroutineSingletons) {
                    z = zBooleanValue;
                }
                return coroutineSingletons;
            }
            if (i3 != 5) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52210a;
            kotlin.l.b(objB);
        }
        zBooleanValue = z;
        return Boolean.valueOf(zBooleanValue);
        i iVar = (i) objB;
        if (iVar == null || iVar.b.isEmpty()) {
            return Boolean.FALSE;
        }
        cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52212d = 2;
        objB = this.f52238c.a(iVar, true, cartRepositoryImpl$clearCartIfExpiredOnForeground$1);
        if (objB != coroutineSingletons) {
            zBooleanValue = ((Boolean) objB).booleanValue();
            if (zBooleanValue) {
                in.swiggy.dls.im.componentkit.croutons.cart.a aVar2 = this.f52244i;
                cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52210a = zBooleanValue;
                cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52212d = 3;
                this.f52239d.k(aVar2);
                if (Unit.f87273a != coroutineSingletons) {
                    cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52210a = zBooleanValue;
                    cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52212d = 4;
                    this.f52241f.k(null);
                    if (Unit.f87273a != coroutineSingletons) {
                        cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52210a = zBooleanValue;
                        cartRepositoryImpl$clearCartIfExpiredOnForeground$1.f52212d = 5;
                        if (this.f52242g.emit(null, cartRepositoryImpl$clearCartIfExpiredOnForeground$1) != coroutineSingletons) {
                            z = zBooleanValue;
                            zBooleanValue = z;
                        }
                    }
                }
            }
            return Boolean.valueOf(zBooleanValue);
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007b A[PHI: r2 r8
  0x007b: PHI (r2v3 in.swiggy.android.imCart.data.i) = (r2v2 in.swiggy.android.imCart.data.i), (r2v4 in.swiggy.android.imCart.data.i) binds: [B:26:0x0077, B:20:0x004c] A[DONT_GENERATE, DONT_INLINE]
  0x007b: PHI (r8v10 java.lang.Object) = (r8v9 java.lang.Object), (r8v1 java.lang.Object) binds: [B:26:0x0077, B:20:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0085  */
    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d7 A[PHI: r7
  0x00d7: PHI (r7v12 in.swiggy.android.imCart.data.i) = (r7v10 in.swiggy.android.imCart.data.i), (r7v13 in.swiggy.android.imCart.data.i) binds: [B:50:0x00d4, B:14:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00e4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) {
        CartRepositoryImpl$getLocalCart$1 cartRepositoryImpl$getLocalCart$1;
        i iVar;
        boolean zBooleanValue;
        q0 q0Var;
        i iVar2;
        if (continuationImpl instanceof CartRepositoryImpl$getLocalCart$1) {
            cartRepositoryImpl$getLocalCart$1 = (CartRepositoryImpl$getLocalCart$1) continuationImpl;
            int i2 = cartRepositoryImpl$getLocalCart$1.f52215d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cartRepositoryImpl$getLocalCart$1.f52215d = i2 - Integer.MIN_VALUE;
            } else {
                cartRepositoryImpl$getLocalCart$1 = new CartRepositoryImpl$getLocalCart$1(this, continuationImpl);
            }
        } else {
            cartRepositoryImpl$getLocalCart$1 = new CartRepositoryImpl$getLocalCart$1(this, continuationImpl);
        }
        Object objB = cartRepositoryImpl$getLocalCart$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cartRepositoryImpl$getLocalCart$1.f52215d;
        j0 j0Var = this.f52242g;
        q0 q0Var2 = this.f52241f;
        switch (i3) {
            case 0:
                kotlin.l.b(objB);
                cartRepositoryImpl$getLocalCart$1.f52215d = 1;
                objB = this.b.f52324a.b();
                if (objB != coroutineSingletons) {
                    iVar = (i) objB;
                    cartRepositoryImpl$getLocalCart$1.f52213a = iVar;
                    cartRepositoryImpl$getLocalCart$1.f52215d = 2;
                    objB = this.f52238c.a(iVar, false, cartRepositoryImpl$getLocalCart$1);
                    if (objB != coroutineSingletons) {
                        zBooleanValue = ((Boolean) objB).booleanValue();
                        q0Var = this.f52239d;
                        if (!zBooleanValue) {
                            in.swiggy.dls.im.componentkit.croutons.cart.a aVar = this.f52244i;
                            cartRepositoryImpl$getLocalCart$1.f52213a = null;
                            cartRepositoryImpl$getLocalCart$1.f52215d = 3;
                            q0Var.k(aVar);
                            if (Unit.f87273a != coroutineSingletons) {
                                cartRepositoryImpl$getLocalCart$1.f52213a = null;
                                cartRepositoryImpl$getLocalCart$1.f52215d = 4;
                                q0Var2.k(null);
                                if (Unit.f87273a != coroutineSingletons) {
                                    cartRepositoryImpl$getLocalCart$1.f52213a = null;
                                    cartRepositoryImpl$getLocalCart$1.f52215d = 5;
                                    if (j0Var.emit(null, cartRepositoryImpl$getLocalCart$1) == coroutineSingletons) {
                                        return null;
                                    }
                                }
                            }
                        } else {
                            if (iVar == null && !iVar.b.isEmpty()) {
                                return iVar;
                            }
                            in.swiggy.dls.im.componentkit.croutons.cart.a aVar2 = this.f52244i;
                            cartRepositoryImpl$getLocalCart$1.f52213a = iVar;
                            cartRepositoryImpl$getLocalCart$1.f52215d = 6;
                            q0Var.k(aVar2);
                            if (Unit.f87273a != coroutineSingletons) {
                                iVar2 = iVar;
                                cartRepositoryImpl$getLocalCart$1.f52213a = iVar2;
                                cartRepositoryImpl$getLocalCart$1.f52215d = 7;
                                q0Var2.k(null);
                                if (Unit.f87273a != coroutineSingletons) {
                                    cartRepositoryImpl$getLocalCart$1.f52213a = iVar2;
                                    cartRepositoryImpl$getLocalCart$1.f52215d = 8;
                                    if (j0Var.emit(null, cartRepositoryImpl$getLocalCart$1) == coroutineSingletons) {
                                        return iVar2;
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutineSingletons;
            case 1:
                kotlin.l.b(objB);
                iVar = (i) objB;
                cartRepositoryImpl$getLocalCart$1.f52213a = iVar;
                cartRepositoryImpl$getLocalCart$1.f52215d = 2;
                objB = this.f52238c.a(iVar, false, cartRepositoryImpl$getLocalCart$1);
                if (objB != coroutineSingletons) {
                    zBooleanValue = ((Boolean) objB).booleanValue();
                    q0Var = this.f52239d;
                    if (!zBooleanValue) {
                        in.swiggy.dls.im.componentkit.croutons.cart.a aVar3 = this.f52244i;
                        cartRepositoryImpl$getLocalCart$1.f52213a = null;
                        cartRepositoryImpl$getLocalCart$1.f52215d = 3;
                        q0Var.k(aVar3);
                        if (Unit.f87273a != coroutineSingletons) {
                            cartRepositoryImpl$getLocalCart$1.f52213a = null;
                            cartRepositoryImpl$getLocalCart$1.f52215d = 4;
                            q0Var2.k(null);
                            if (Unit.f87273a != coroutineSingletons) {
                                cartRepositoryImpl$getLocalCart$1.f52213a = null;
                                cartRepositoryImpl$getLocalCart$1.f52215d = 5;
                                if (j0Var.emit(null, cartRepositoryImpl$getLocalCart$1) == coroutineSingletons) {
                                    return null;
                                }
                            }
                        }
                    } else {
                        if (iVar == null) {
                        }
                        in.swiggy.dls.im.componentkit.croutons.cart.a aVar4 = this.f52244i;
                        cartRepositoryImpl$getLocalCart$1.f52213a = iVar;
                        cartRepositoryImpl$getLocalCart$1.f52215d = 6;
                        q0Var.k(aVar4);
                        if (Unit.f87273a != coroutineSingletons) {
                            iVar2 = iVar;
                            cartRepositoryImpl$getLocalCart$1.f52213a = iVar2;
                            cartRepositoryImpl$getLocalCart$1.f52215d = 7;
                            q0Var2.k(null);
                            if (Unit.f87273a != coroutineSingletons) {
                                cartRepositoryImpl$getLocalCart$1.f52213a = iVar2;
                                cartRepositoryImpl$getLocalCart$1.f52215d = 8;
                                if (j0Var.emit(null, cartRepositoryImpl$getLocalCart$1) == coroutineSingletons) {
                                    return iVar2;
                                }
                            }
                        }
                    }
                }
                return coroutineSingletons;
            case 2:
                iVar = cartRepositoryImpl$getLocalCart$1.f52213a;
                kotlin.l.b(objB);
                zBooleanValue = ((Boolean) objB).booleanValue();
                q0Var = this.f52239d;
                if (!zBooleanValue) {
                    if (iVar == null) {
                    }
                    in.swiggy.dls.im.componentkit.croutons.cart.a aVar5 = this.f52244i;
                    cartRepositoryImpl$getLocalCart$1.f52213a = iVar;
                    cartRepositoryImpl$getLocalCart$1.f52215d = 6;
                    q0Var.k(aVar5);
                    if (Unit.f87273a != coroutineSingletons) {
                        iVar2 = iVar;
                        cartRepositoryImpl$getLocalCart$1.f52213a = iVar2;
                        cartRepositoryImpl$getLocalCart$1.f52215d = 7;
                        q0Var2.k(null);
                        if (Unit.f87273a != coroutineSingletons) {
                            cartRepositoryImpl$getLocalCart$1.f52213a = iVar2;
                            cartRepositoryImpl$getLocalCart$1.f52215d = 8;
                            if (j0Var.emit(null, cartRepositoryImpl$getLocalCart$1) == coroutineSingletons) {
                                return iVar2;
                            }
                        }
                    }
                    break;
                } else {
                    in.swiggy.dls.im.componentkit.croutons.cart.a aVar6 = this.f52244i;
                    cartRepositoryImpl$getLocalCart$1.f52213a = null;
                    cartRepositoryImpl$getLocalCart$1.f52215d = 3;
                    q0Var.k(aVar6);
                    if (Unit.f87273a != coroutineSingletons) {
                        cartRepositoryImpl$getLocalCart$1.f52213a = null;
                        cartRepositoryImpl$getLocalCart$1.f52215d = 4;
                        q0Var2.k(null);
                        if (Unit.f87273a != coroutineSingletons) {
                            cartRepositoryImpl$getLocalCart$1.f52213a = null;
                            cartRepositoryImpl$getLocalCart$1.f52215d = 5;
                            if (j0Var.emit(null, cartRepositoryImpl$getLocalCart$1) == coroutineSingletons) {
                                return null;
                            }
                        }
                    }
                }
                return coroutineSingletons;
            case 3:
                kotlin.l.b(objB);
                cartRepositoryImpl$getLocalCart$1.f52213a = null;
                cartRepositoryImpl$getLocalCart$1.f52215d = 4;
                q0Var2.k(null);
                if (Unit.f87273a != coroutineSingletons) {
                    cartRepositoryImpl$getLocalCart$1.f52213a = null;
                    cartRepositoryImpl$getLocalCart$1.f52215d = 5;
                    if (j0Var.emit(null, cartRepositoryImpl$getLocalCart$1) == coroutineSingletons) {
                        return null;
                    }
                }
                return coroutineSingletons;
            case 4:
                kotlin.l.b(objB);
                cartRepositoryImpl$getLocalCart$1.f52213a = null;
                cartRepositoryImpl$getLocalCart$1.f52215d = 5;
                if (j0Var.emit(null, cartRepositoryImpl$getLocalCart$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return null;
            case 5:
                kotlin.l.b(objB);
                return null;
            case 6:
                iVar2 = cartRepositoryImpl$getLocalCart$1.f52213a;
                kotlin.l.b(objB);
                cartRepositoryImpl$getLocalCart$1.f52213a = iVar2;
                cartRepositoryImpl$getLocalCart$1.f52215d = 7;
                q0Var2.k(null);
                if (Unit.f87273a != coroutineSingletons) {
                    cartRepositoryImpl$getLocalCart$1.f52213a = iVar2;
                    cartRepositoryImpl$getLocalCart$1.f52215d = 8;
                    if (j0Var.emit(null, cartRepositoryImpl$getLocalCart$1) == coroutineSingletons) {
                        return iVar2;
                    }
                }
                return coroutineSingletons;
            case 7:
                iVar2 = cartRepositoryImpl$getLocalCart$1.f52213a;
                kotlin.l.b(objB);
                cartRepositoryImpl$getLocalCart$1.f52213a = iVar2;
                cartRepositoryImpl$getLocalCart$1.f52215d = 8;
                if (j0Var.emit(null, cartRepositoryImpl$getLocalCart$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return iVar2;
            case 8:
                i iVar3 = cartRepositoryImpl$getLocalCart$1.f52213a;
                kotlin.l.b(objB);
                return iVar3;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0292  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:50:0x017c A[PHI: r0 r1 r2
  0x017c: PHI (r0v14 boolean) = (r0v12 boolean), (r0v15 boolean) binds: [B:48:0x0178, B:20:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x017c: PHI (r1v11 in.swiggy.android.imCart.data.i) = (r1v8 in.swiggy.android.imCart.data.i), (r1v13 in.swiggy.android.imCart.data.i) binds: [B:48:0x0178, B:20:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x017c: PHI (r2v8 in.swiggy.android.imCart.data.network.g) = (r2v6 in.swiggy.android.imCart.data.network.g), (r2v9 in.swiggy.android.imCart.data.network.g) binds: [B:48:0x0178, B:20:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x0199 A[PHI: r0 r1 r2
  0x0199: PHI (r0v16 boolean) = (r0v14 boolean), (r0v17 boolean) binds: [B:51:0x0195, B:19:0x009a] A[DONT_GENERATE, DONT_INLINE]
  0x0199: PHI (r1v14 in.swiggy.android.imCart.data.i) = (r1v11 in.swiggy.android.imCart.data.i), (r1v16 in.swiggy.android.imCart.data.i) binds: [B:51:0x0195, B:19:0x009a] A[DONT_GENERATE, DONT_INLINE]
  0x0199: PHI (r2v10 in.swiggy.android.imCart.data.network.g) = (r2v8 in.swiggy.android.imCart.data.network.g), (r2v11 in.swiggy.android.imCart.data.network.g) binds: [B:51:0x0195, B:19:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:80:0x022c A[PHI: r1 r2 r3
  0x022c: PHI (r1v27 in.swiggy.android.imCart.data.network.g) = 
  (r1v0 in.swiggy.android.imCart.data.network.g)
  (r1v0 in.swiggy.android.imCart.data.network.g)
  (r1v30 in.swiggy.android.imCart.data.network.g)
 binds: [B:76:0x0215, B:78:0x0228, B:17:0x007d] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r2v16 boolean) = (r2v0 boolean), (r2v0 boolean), (r2v20 boolean) binds: [B:76:0x0215, B:78:0x0228, B:17:0x007d] A[DONT_GENERATE, DONT_INLINE]
  0x022c: PHI (r3v37 in.swiggy.android.imCart.data.network.h) = 
  (r3v9 in.swiggy.android.imCart.data.network.h)
  (r3v9 in.swiggy.android.imCart.data.network.h)
  (r3v38 in.swiggy.android.imCart.data.network.h)
 binds: [B:76:0x0215, B:78:0x0228, B:17:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x0239  */
    /* JADX WARN: Code duplicated, block: B:89:0x025a A[PHI: r1 r2 r3
  0x025a: PHI (r1v31 in.swiggy.android.imCart.data.network.g) = 
  (r1v27 in.swiggy.android.imCart.data.network.g)
  (r1v27 in.swiggy.android.imCart.data.network.g)
  (r1v34 in.swiggy.android.imCart.data.network.g)
 binds: [B:81:0x0237, B:83:0x023d, B:88:0x0257] A[DONT_GENERATE, DONT_INLINE]
  0x025a: PHI (r2v21 boolean) = (r2v16 boolean), (r2v16 boolean), (r2v24 boolean) binds: [B:81:0x0237, B:83:0x023d, B:88:0x0257] A[DONT_GENERATE, DONT_INLINE]
  0x025a: PHI (r3v39 in.swiggy.android.imCart.data.network.h) = 
  (r3v37 in.swiggy.android.imCart.data.network.h)
  (r3v37 in.swiggy.android.imCart.data.network.h)
  (r3v40 in.swiggy.android.imCart.data.network.h)
 binds: [B:81:0x0237, B:83:0x023d, B:88:0x0257] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:92:0x0270  */
    /* JADX WARN: Code duplicated, block: B:96:0x0286 A[PHI: r1 r2 r3 r6
  0x0286: PHI (r1v38 boolean) = (r1v36 boolean), (r1v40 boolean) binds: [B:94:0x0283, B:14:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x0286: PHI (r2v30 in.swiggy.android.imCart.data.network.h) = (r2v27 in.swiggy.android.imCart.data.network.h), (r2v33 in.swiggy.android.imCart.data.network.h) binds: [B:94:0x0283, B:14:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x0286: PHI (r3v44 java.lang.Object) = (r3v43 java.lang.Object), (r3v1 java.lang.Object) binds: [B:94:0x0283, B:14:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x0286: PHI (r6v24 in.swiggy.android.imCart.data.network.g) = (r6v22 in.swiggy.android.imCart.data.network.g), (r6v25 in.swiggy.android.imCart.data.network.g) binds: [B:94:0x0283, B:14:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:98:0x028a  */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x02bf, code lost:
    
        if (r8.emit(r3, r4) == r5) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0129, code lost:
    
        if (r12.a(r0) == r5) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0156, code lost:
    
        if (r12.b(r3) == r5) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x01b1, code lost:
    
        if (r8.emit(r3, r4) == r5) goto L107;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v34, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r3v35, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v36, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v8, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(in.swiggy.android.imCart.data.network.g gVar, boolean z, ContinuationImpl continuationImpl) {
        CartRepositoryImpl$processRemoteCartResponse$1 cartRepositoryImpl$processRemoteCartResponse$1;
        in.swiggy.android.imCart.data.network.h hVarA;
        i iVar;
        boolean z2;
        in.swiggy.dls.im.componentkit.croutons.cart.a aVarE;
        in.swiggy.android.imCart.data.network.g gVar2;
        i iVar2;
        d0 d0VarA;
        ?? arrayList;
        List list;
        in.swiggy.dls.im.componentkit.croutons.cart.a aVarE2;
        d0 d0VarA2;
        in.swiggy.android.imCart.data.network.g gVar3;
        boolean z3;
        in.swiggy.android.imCart.data.network.h hVar;
        in.swiggy.android.imCart.data.network.g gVar4;
        boolean z4;
        in.swiggy.android.imCart.data.network.h hVar2;
        i iVar3;
        boolean z5;
        in.swiggy.android.imCart.data.network.h hVar3;
        in.swiggy.android.imCart.data.network.g gVar5;
        ?? arrayList2;
        String str;
        List list2;
        in.swiggy.android.imCart.data.network.g gVar6 = gVar;
        boolean z6 = z;
        if (continuationImpl instanceof CartRepositoryImpl$processRemoteCartResponse$1) {
            cartRepositoryImpl$processRemoteCartResponse$1 = (CartRepositoryImpl$processRemoteCartResponse$1) continuationImpl;
            int i2 = cartRepositoryImpl$processRemoteCartResponse$1.f52220f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = i2 - Integer.MIN_VALUE;
            } else {
                cartRepositoryImpl$processRemoteCartResponse$1 = new CartRepositoryImpl$processRemoteCartResponse$1(this, continuationImpl);
            }
        } else {
            cartRepositoryImpl$processRemoteCartResponse$1 = new CartRepositoryImpl$processRemoteCartResponse$1(this, continuationImpl);
        }
        Object objB = cartRepositoryImpl$processRemoteCartResponse$1.f52218d;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cartRepositoryImpl$processRemoteCartResponse$1.f52220f;
        j0 j0Var = this.f52242g;
        q0 q0Var = this.f52241f;
        q0 q0Var2 = this.f52239d;
        in.swiggy.android.imCart.data.persistance.a aVar = this.b;
        switch (i3) {
            case 0:
                kotlin.l.b(objB);
                if (gVar6 instanceof in.swiggy.android.imCart.data.network.b) {
                    return new c(((in.swiggy.android.imCart.data.network.b) gVar6).a());
                }
                if (Intrinsics.e(gVar6, in.swiggy.android.imCart.data.network.d.f52305a)) {
                    return new e(EmptyList.f87280a, false, null, null, null, null, null, null, null, null, CartSyncSource.ClearCart, 1020);
                }
                if (!(gVar6 instanceof in.swiggy.android.imCart.data.network.c)) {
                    if (!(gVar6 instanceof in.swiggy.android.imCart.data.network.f)) {
                        if (Intrinsics.e(gVar6, in.swiggy.android.imCart.data.network.e.f52306a)) {
                            return d.f52248a;
                        }
                        p.j();
                        return null;
                    }
                    hVarA = ((in.swiggy.android.imCart.data.network.f) gVar6).a();
                    if (hVarA.b() == null) {
                        aVarE2 = ((in.swiggy.android.imCart.data.network.f) gVar6).a().e();
                        if (aVarE2 != null) {
                            in.swiggy.dls.im.componentkit.croutons.cart.a aVarE3 = hVarA.e();
                            cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar6;
                            cartRepositoryImpl$processRemoteCartResponse$1.b = hVarA;
                            cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z6;
                            cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 8;
                            q0Var2.k(aVarE3);
                            if (Unit.f87273a != obj) {
                                gVar4 = gVar6;
                                z4 = z6;
                                hVar2 = hVarA;
                                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                                cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 9;
                                objB = aVar.f52324a.b();
                                if (objB != obj) {
                                    iVar3 = (i) objB;
                                    if (iVar3 != null) {
                                        this.f52244i = hVar2.e();
                                    } else {
                                        this.f52244i = hVar2.e();
                                    }
                                    in.swiggy.android.imCart.models.discount.d dVarD = hVar2.d();
                                    cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                                    cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                                    cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                                    cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 10;
                                    q0Var.k(dVarD);
                                    if (Unit.f87273a != obj) {
                                        z5 = z4;
                                        hVar3 = hVar2;
                                        gVar5 = gVar4;
                                        CouponLessCroutonData couponLessCroutonDataC = hVar3.c();
                                        cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar5;
                                        cartRepositoryImpl$processRemoteCartResponse$1.b = hVar3;
                                        cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z5;
                                        cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 11;
                                    }
                                }
                            }
                        } else {
                            in.swiggy.dls.im.componentkit.croutons.cart.a aVarE4 = hVarA.e();
                            cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar6;
                            cartRepositoryImpl$processRemoteCartResponse$1.b = hVarA;
                            cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z6;
                            cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 8;
                            q0Var2.k(aVarE4);
                            if (Unit.f87273a != obj) {
                                gVar4 = gVar6;
                                z4 = z6;
                                hVar2 = hVarA;
                                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                                cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 9;
                                objB = aVar.f52324a.b();
                                if (objB != obj) {
                                    iVar3 = (i) objB;
                                    if (iVar3 != null) {
                                        this.f52244i = hVar2.e();
                                    } else {
                                        this.f52244i = hVar2.e();
                                    }
                                    in.swiggy.android.imCart.models.discount.d dVarD2 = hVar2.d();
                                    cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                                    cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                                    cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                                    cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 10;
                                    q0Var.k(dVarD2);
                                    if (Unit.f87273a != obj) {
                                        z5 = z4;
                                        hVar3 = hVar2;
                                        gVar5 = gVar4;
                                        CouponLessCroutonData couponLessCroutonDataC2 = hVar3.c();
                                        cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar5;
                                        cartRepositoryImpl$processRemoteCartResponse$1.b = hVar3;
                                        cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z5;
                                        cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 11;
                                    }
                                }
                            }
                        }
                    } else {
                        i iVarB = hVarA.b();
                        cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar6;
                        cartRepositoryImpl$processRemoteCartResponse$1.b = hVarA;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z6;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 6;
                        if (aVar.a(iVarB) != obj) {
                            aVarE2 = ((in.swiggy.android.imCart.data.network.f) gVar6).a().e();
                            if (aVarE2 != null && (d0VarA2 = aVarE2.a()) != null) {
                                NudgeComms nudgeCommsJ = in.swiggy.android.imCart.data.network.utils.a.j(d0VarA2);
                                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar6;
                                cartRepositoryImpl$processRemoteCartResponse$1.b = hVarA;
                                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z6;
                                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 7;
                                if (aVar.b(nudgeCommsJ) != obj) {
                                    gVar3 = gVar6;
                                    z3 = z6;
                                    hVar = hVarA;
                                    hVarA = hVar;
                                    z6 = z3;
                                    gVar6 = gVar3;
                                    in.swiggy.dls.im.componentkit.croutons.cart.a aVarE5 = hVarA.e();
                                    cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar6;
                                    cartRepositoryImpl$processRemoteCartResponse$1.b = hVarA;
                                    cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z6;
                                    cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 8;
                                    q0Var2.k(aVarE5);
                                    if (Unit.f87273a != obj) {
                                        gVar4 = gVar6;
                                        z4 = z6;
                                        hVar2 = hVarA;
                                        cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                                        cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                                        cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                                        cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 9;
                                        objB = aVar.f52324a.b();
                                        if (objB != obj) {
                                            iVar3 = (i) objB;
                                            if (iVar3 != null) {
                                                this.f52244i = hVar2.e();
                                            } else {
                                                this.f52244i = hVar2.e();
                                            }
                                            in.swiggy.android.imCart.models.discount.d dVarD3 = hVar2.d();
                                            cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                                            cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                                            cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                                            cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 10;
                                            q0Var.k(dVarD3);
                                            if (Unit.f87273a != obj) {
                                                z5 = z4;
                                                hVar3 = hVar2;
                                                gVar5 = gVar4;
                                                CouponLessCroutonData couponLessCroutonDataC3 = hVar3.c();
                                                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar5;
                                                cartRepositoryImpl$processRemoteCartResponse$1.b = hVar3;
                                                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z5;
                                                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 11;
                                            }
                                        }
                                    }
                                }
                            } else {
                                in.swiggy.dls.im.componentkit.croutons.cart.a aVarE6 = hVarA.e();
                                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar6;
                                cartRepositoryImpl$processRemoteCartResponse$1.b = hVarA;
                                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z6;
                                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 8;
                                q0Var2.k(aVarE6);
                                if (Unit.f87273a != obj) {
                                    gVar4 = gVar6;
                                    z4 = z6;
                                    hVar2 = hVarA;
                                    cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                                    cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                                    cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                                    cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 9;
                                    objB = aVar.f52324a.b();
                                    if (objB != obj) {
                                        iVar3 = (i) objB;
                                        if (iVar3 != null || iVar3.b.isEmpty()) {
                                            this.f52244i = hVar2.e();
                                        }
                                        in.swiggy.android.imCart.models.discount.d dVarD4 = hVar2.d();
                                        cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                                        cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                                        cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                                        cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 10;
                                        q0Var.k(dVarD4);
                                        if (Unit.f87273a != obj) {
                                            z5 = z4;
                                            hVar3 = hVar2;
                                            gVar5 = gVar4;
                                            CouponLessCroutonData couponLessCroutonDataC4 = hVar3.c();
                                            cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar5;
                                            cartRepositoryImpl$processRemoteCartResponse$1.b = hVar3;
                                            cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z5;
                                            cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 11;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                } else {
                    i iVarB2 = ((in.swiggy.android.imCart.data.network.c) gVar6).a().b();
                    if (iVarB2 != null) {
                        cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar6;
                        cartRepositoryImpl$processRemoteCartResponse$1.b = iVarB2;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z6;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 1;
                    }
                    iVar = iVarB2;
                    z2 = z6;
                    aVarE = ((in.swiggy.android.imCart.data.network.c) gVar6).a().e();
                    if (aVarE != null && (d0VarA = aVarE.a()) != null) {
                        NudgeComms nudgeCommsJ2 = in.swiggy.android.imCart.data.network.utils.a.j(d0VarA);
                        cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar6;
                        cartRepositoryImpl$processRemoteCartResponse$1.b = iVar;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z2;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 2;
                    }
                    i iVar4 = iVar;
                    gVar2 = gVar6;
                    iVar2 = iVar4;
                    in.swiggy.dls.im.componentkit.croutons.cart.a aVarE7 = ((in.swiggy.android.imCart.data.network.c) gVar2).a().e();
                    cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar2;
                    cartRepositoryImpl$processRemoteCartResponse$1.b = iVar2;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z2;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 3;
                    q0Var2.k(aVarE7);
                    if (Unit.f87273a != obj) {
                        in.swiggy.android.imCart.models.discount.d dVarD5 = ((in.swiggy.android.imCart.data.network.c) gVar2).a().d();
                        cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar2;
                        cartRepositoryImpl$processRemoteCartResponse$1.b = iVar2;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z2;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 4;
                        q0Var.k(dVarD5);
                        if (Unit.f87273a != obj) {
                            CouponLessCroutonData couponLessCroutonDataC5 = ((in.swiggy.android.imCart.data.network.c) gVar2).a().c();
                            cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar2;
                            cartRepositoryImpl$processRemoteCartResponse$1.b = iVar2;
                            cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z2;
                            cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 5;
                        }
                    }
                    break;
                }
                return obj;
            case 1:
                z2 = cartRepositoryImpl$processRemoteCartResponse$1.f52217c;
                i iVar5 = (i) cartRepositoryImpl$processRemoteCartResponse$1.b;
                in.swiggy.android.imCart.data.network.g gVar7 = cartRepositoryImpl$processRemoteCartResponse$1.f52216a;
                kotlin.l.b(objB);
                iVar = iVar5;
                gVar6 = gVar7;
                aVarE = ((in.swiggy.android.imCart.data.network.c) gVar6).a().e();
                if (aVarE != null) {
                    NudgeComms nudgeCommsJ3 = in.swiggy.android.imCart.data.network.utils.a.j(d0VarA);
                    cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar6;
                    cartRepositoryImpl$processRemoteCartResponse$1.b = iVar;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z2;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 2;
                    break;
                }
                i iVar6 = iVar;
                gVar2 = gVar6;
                iVar2 = iVar6;
                in.swiggy.dls.im.componentkit.croutons.cart.a aVarE8 = ((in.swiggy.android.imCart.data.network.c) gVar2).a().e();
                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar2;
                cartRepositoryImpl$processRemoteCartResponse$1.b = iVar2;
                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z2;
                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 3;
                q0Var2.k(aVarE8);
                if (Unit.f87273a != obj) {
                    in.swiggy.android.imCart.models.discount.d dVarD6 = ((in.swiggy.android.imCart.data.network.c) gVar2).a().d();
                    cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar2;
                    cartRepositoryImpl$processRemoteCartResponse$1.b = iVar2;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z2;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 4;
                    q0Var.k(dVarD6);
                    if (Unit.f87273a != obj) {
                        CouponLessCroutonData couponLessCroutonDataC6 = ((in.swiggy.android.imCart.data.network.c) gVar2).a().c();
                        cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar2;
                        cartRepositoryImpl$processRemoteCartResponse$1.b = iVar2;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z2;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 5;
                    }
                    break;
                }
                return obj;
            case 2:
                z2 = cartRepositoryImpl$processRemoteCartResponse$1.f52217c;
                iVar2 = (i) cartRepositoryImpl$processRemoteCartResponse$1.b;
                gVar2 = cartRepositoryImpl$processRemoteCartResponse$1.f52216a;
                kotlin.l.b(objB);
                in.swiggy.dls.im.componentkit.croutons.cart.a aVarE9 = ((in.swiggy.android.imCart.data.network.c) gVar2).a().e();
                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar2;
                cartRepositoryImpl$processRemoteCartResponse$1.b = iVar2;
                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z2;
                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 3;
                q0Var2.k(aVarE9);
                if (Unit.f87273a != obj) {
                    in.swiggy.android.imCart.models.discount.d dVarD7 = ((in.swiggy.android.imCart.data.network.c) gVar2).a().d();
                    cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar2;
                    cartRepositoryImpl$processRemoteCartResponse$1.b = iVar2;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z2;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 4;
                    q0Var.k(dVarD7);
                    if (Unit.f87273a != obj) {
                        CouponLessCroutonData couponLessCroutonDataC7 = ((in.swiggy.android.imCart.data.network.c) gVar2).a().c();
                        cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar2;
                        cartRepositoryImpl$processRemoteCartResponse$1.b = iVar2;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z2;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 5;
                    }
                    break;
                }
                return obj;
            case 3:
                z2 = cartRepositoryImpl$processRemoteCartResponse$1.f52217c;
                iVar2 = (i) cartRepositoryImpl$processRemoteCartResponse$1.b;
                gVar2 = cartRepositoryImpl$processRemoteCartResponse$1.f52216a;
                kotlin.l.b(objB);
                in.swiggy.android.imCart.models.discount.d dVarD8 = ((in.swiggy.android.imCart.data.network.c) gVar2).a().d();
                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar2;
                cartRepositoryImpl$processRemoteCartResponse$1.b = iVar2;
                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z2;
                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 4;
                q0Var.k(dVarD8);
                if (Unit.f87273a != obj) {
                    CouponLessCroutonData couponLessCroutonDataC8 = ((in.swiggy.android.imCart.data.network.c) gVar2).a().c();
                    cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar2;
                    cartRepositoryImpl$processRemoteCartResponse$1.b = iVar2;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z2;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 5;
                    break;
                }
                return obj;
            case 4:
                z2 = cartRepositoryImpl$processRemoteCartResponse$1.f52217c;
                iVar2 = (i) cartRepositoryImpl$processRemoteCartResponse$1.b;
                gVar2 = cartRepositoryImpl$processRemoteCartResponse$1.f52216a;
                kotlin.l.b(objB);
                CouponLessCroutonData couponLessCroutonDataC9 = ((in.swiggy.android.imCart.data.network.c) gVar2).a().c();
                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar2;
                cartRepositoryImpl$processRemoteCartResponse$1.b = iVar2;
                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z2;
                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 5;
                break;
            case 5:
                z2 = cartRepositoryImpl$processRemoteCartResponse$1.f52217c;
                iVar2 = (i) cartRepositoryImpl$processRemoteCartResponse$1.b;
                gVar2 = cartRepositoryImpl$processRemoteCartResponse$1.f52216a;
                kotlin.l.b(objB);
                if (iVar2 == null || (list = iVar2.b) == null) {
                    arrayList = EmptyList.f87280a;
                } else {
                    List list3 = list;
                    arrayList = new ArrayList(b0.q(list3, 10));
                    Iterator it = list3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(in.swiggy.android.imCart.utils.a.e((l) it.next()));
                    }
                }
                in.swiggy.android.imCart.data.network.c cVar = (in.swiggy.android.imCart.data.network.c) gVar2;
                in.swiggy.android.imCart.models.discount.e eVarI = cVar.a().i();
                if (eVarI == null) {
                    eVarI = new in.swiggy.android.imCart.models.discount.e(null, null, z2 ? StealDealDataSource.GET_CART : StealDealDataSource.OTHER, 11);
                }
                return new b(arrayList, eVarI, cVar.a().h());
            case 6:
                boolean z7 = cartRepositoryImpl$processRemoteCartResponse$1.f52217c;
                in.swiggy.android.imCart.data.network.h hVar4 = (in.swiggy.android.imCart.data.network.h) cartRepositoryImpl$processRemoteCartResponse$1.b;
                in.swiggy.android.imCart.data.network.g gVar8 = cartRepositoryImpl$processRemoteCartResponse$1.f52216a;
                kotlin.l.b(objB);
                hVarA = hVar4;
                z6 = z7;
                gVar6 = gVar8;
                aVarE2 = ((in.swiggy.android.imCart.data.network.f) gVar6).a().e();
                if (aVarE2 != null) {
                    in.swiggy.dls.im.componentkit.croutons.cart.a aVarE10 = hVarA.e();
                    cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar6;
                    cartRepositoryImpl$processRemoteCartResponse$1.b = hVarA;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z6;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 8;
                    q0Var2.k(aVarE10);
                    if (Unit.f87273a != obj) {
                        gVar4 = gVar6;
                        z4 = z6;
                        hVar2 = hVarA;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                        cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 9;
                        objB = aVar.f52324a.b();
                        if (objB != obj) {
                            iVar3 = (i) objB;
                            if (iVar3 != null) {
                                this.f52244i = hVar2.e();
                            } else {
                                this.f52244i = hVar2.e();
                            }
                            in.swiggy.android.imCart.models.discount.d dVarD9 = hVar2.d();
                            cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                            cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                            cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                            cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 10;
                            q0Var.k(dVarD9);
                            if (Unit.f87273a != obj) {
                                z5 = z4;
                                hVar3 = hVar2;
                                gVar5 = gVar4;
                                CouponLessCroutonData couponLessCroutonDataC10 = hVar3.c();
                                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar5;
                                cartRepositoryImpl$processRemoteCartResponse$1.b = hVar3;
                                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z5;
                                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 11;
                            }
                        }
                    }
                    break;
                } else {
                    in.swiggy.dls.im.componentkit.croutons.cart.a aVarE11 = hVarA.e();
                    cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar6;
                    cartRepositoryImpl$processRemoteCartResponse$1.b = hVarA;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z6;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 8;
                    q0Var2.k(aVarE11);
                    if (Unit.f87273a != obj) {
                        gVar4 = gVar6;
                        z4 = z6;
                        hVar2 = hVarA;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                        cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 9;
                        objB = aVar.f52324a.b();
                        if (objB != obj) {
                            iVar3 = (i) objB;
                            if (iVar3 != null) {
                                this.f52244i = hVar2.e();
                            } else {
                                this.f52244i = hVar2.e();
                            }
                            in.swiggy.android.imCart.models.discount.d dVarD10 = hVar2.d();
                            cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                            cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                            cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                            cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 10;
                            q0Var.k(dVarD10);
                            if (Unit.f87273a != obj) {
                                z5 = z4;
                                hVar3 = hVar2;
                                gVar5 = gVar4;
                                CouponLessCroutonData couponLessCroutonDataC11 = hVar3.c();
                                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar5;
                                cartRepositoryImpl$processRemoteCartResponse$1.b = hVar3;
                                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z5;
                                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 11;
                            }
                        }
                    }
                    break;
                }
                return obj;
            case 7:
                z3 = cartRepositoryImpl$processRemoteCartResponse$1.f52217c;
                hVar = (in.swiggy.android.imCart.data.network.h) cartRepositoryImpl$processRemoteCartResponse$1.b;
                gVar3 = cartRepositoryImpl$processRemoteCartResponse$1.f52216a;
                kotlin.l.b(objB);
                hVarA = hVar;
                z6 = z3;
                gVar6 = gVar3;
                in.swiggy.dls.im.componentkit.croutons.cart.a aVarE12 = hVarA.e();
                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar6;
                cartRepositoryImpl$processRemoteCartResponse$1.b = hVarA;
                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z6;
                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 8;
                q0Var2.k(aVarE12);
                if (Unit.f87273a != obj) {
                    gVar4 = gVar6;
                    z4 = z6;
                    hVar2 = hVarA;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                    cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 9;
                    objB = aVar.f52324a.b();
                    if (objB != obj) {
                        iVar3 = (i) objB;
                        if (iVar3 != null) {
                            this.f52244i = hVar2.e();
                        } else {
                            this.f52244i = hVar2.e();
                        }
                        in.swiggy.android.imCart.models.discount.d dVarD11 = hVar2.d();
                        cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                        cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 10;
                        q0Var.k(dVarD11);
                        if (Unit.f87273a != obj) {
                            z5 = z4;
                            hVar3 = hVar2;
                            gVar5 = gVar4;
                            CouponLessCroutonData couponLessCroutonDataC12 = hVar3.c();
                            cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar5;
                            cartRepositoryImpl$processRemoteCartResponse$1.b = hVar3;
                            cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z5;
                            cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 11;
                        }
                    }
                    break;
                }
                return obj;
            case 8:
                z4 = cartRepositoryImpl$processRemoteCartResponse$1.f52217c;
                hVar2 = (in.swiggy.android.imCart.data.network.h) cartRepositoryImpl$processRemoteCartResponse$1.b;
                gVar4 = cartRepositoryImpl$processRemoteCartResponse$1.f52216a;
                kotlin.l.b(objB);
                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 9;
                objB = aVar.f52324a.b();
                if (objB != obj) {
                    iVar3 = (i) objB;
                    if (iVar3 != null) {
                        this.f52244i = hVar2.e();
                    } else {
                        this.f52244i = hVar2.e();
                    }
                    in.swiggy.android.imCart.models.discount.d dVarD12 = hVar2.d();
                    cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                    cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 10;
                    q0Var.k(dVarD12);
                    if (Unit.f87273a != obj) {
                        z5 = z4;
                        hVar3 = hVar2;
                        gVar5 = gVar4;
                        CouponLessCroutonData couponLessCroutonDataC13 = hVar3.c();
                        cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar5;
                        cartRepositoryImpl$processRemoteCartResponse$1.b = hVar3;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z5;
                        cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 11;
                    }
                    break;
                }
                return obj;
            case 9:
                z4 = cartRepositoryImpl$processRemoteCartResponse$1.f52217c;
                hVar2 = (in.swiggy.android.imCart.data.network.h) cartRepositoryImpl$processRemoteCartResponse$1.b;
                gVar4 = cartRepositoryImpl$processRemoteCartResponse$1.f52216a;
                kotlin.l.b(objB);
                iVar3 = (i) objB;
                if (iVar3 != null) {
                    this.f52244i = hVar2.e();
                } else {
                    this.f52244i = hVar2.e();
                }
                in.swiggy.android.imCart.models.discount.d dVarD13 = hVar2.d();
                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar4;
                cartRepositoryImpl$processRemoteCartResponse$1.b = hVar2;
                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z4;
                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 10;
                q0Var.k(dVarD13);
                if (Unit.f87273a != obj) {
                    z5 = z4;
                    hVar3 = hVar2;
                    gVar5 = gVar4;
                    CouponLessCroutonData couponLessCroutonDataC14 = hVar3.c();
                    cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar5;
                    cartRepositoryImpl$processRemoteCartResponse$1.b = hVar3;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z5;
                    cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 11;
                    break;
                }
                return obj;
            case 10:
                z5 = cartRepositoryImpl$processRemoteCartResponse$1.f52217c;
                hVar3 = (in.swiggy.android.imCart.data.network.h) cartRepositoryImpl$processRemoteCartResponse$1.b;
                gVar5 = cartRepositoryImpl$processRemoteCartResponse$1.f52216a;
                kotlin.l.b(objB);
                CouponLessCroutonData couponLessCroutonDataC15 = hVar3.c();
                cartRepositoryImpl$processRemoteCartResponse$1.f52216a = gVar5;
                cartRepositoryImpl$processRemoteCartResponse$1.b = hVar3;
                cartRepositoryImpl$processRemoteCartResponse$1.f52217c = z5;
                cartRepositoryImpl$processRemoteCartResponse$1.f52220f = 11;
                break;
            case 11:
                z5 = cartRepositoryImpl$processRemoteCartResponse$1.f52217c;
                hVar3 = (in.swiggy.android.imCart.data.network.h) cartRepositoryImpl$processRemoteCartResponse$1.b;
                gVar5 = cartRepositoryImpl$processRemoteCartResponse$1.f52216a;
                kotlin.l.b(objB);
                i iVarB3 = hVar3.b();
                if (iVarB3 == null || (list2 = iVarB3.b) == null) {
                    arrayList2 = EmptyList.f87280a;
                } else {
                    List list4 = list2;
                    arrayList2 = new ArrayList(b0.q(list4, 10));
                    Iterator it2 = list4.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(in.swiggy.android.imCart.utils.a.e((l) it2.next()));
                    }
                }
                ?? r15 = arrayList2;
                boolean zF = ((in.swiggy.android.imCart.data.network.f) gVar5).a().f();
                in.swiggy.android.imCart.models.discount.e eVarI2 = hVar3.i();
                if (eVarI2 == null) {
                    eVarI2 = new in.swiggy.android.imCart.models.discount.e(null, null, z5 ? StealDealDataSource.GET_CART : StealDealDataSource.OTHER, 11);
                }
                in.swiggy.android.imCart.models.discount.e eVar = eVarI2;
                Map mapA = hVar3.a();
                i iVarB4 = hVar3.b();
                if (iVarB4 == null || (str = iVarB4.f52265g) == null) {
                    str = "INSTANT";
                }
                String str2 = str;
                i iVarB5 = hVar3.b();
                String str3 = iVarB5 != null ? iVarB5.f52262d : null;
                i iVarB6 = hVar3.b();
                String str4 = iVarB6 != null ? iVarB6.f52261c : null;
                i iVarB7 = hVar3.b();
                return new e(r15, zF, eVar, mapA, str2, str3, str4, iVarB7 != null ? iVarB7.f52271m : null, hVar3.g(), hVar3.h(), null, 1024);
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:35:0x010d A[PHI: r3 r5 r6 r7 r8 r9
  0x010d: PHI (r3v7 boolean) = (r3v5 boolean), (r3v8 boolean) binds: [B:33:0x0109, B:20:0x0073] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r5v7 in.swiggy.android.imCart.data.i) = (r5v4 in.swiggy.android.imCart.data.i), (r5v8 in.swiggy.android.imCart.data.i) binds: [B:33:0x0109, B:20:0x0073] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r6v7 java.util.HashMap) = (r6v4 java.util.HashMap), (r6v8 java.util.HashMap) binds: [B:33:0x0109, B:20:0x0073] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r7v11 in.swiggy.android.imCart.data.network.PostCartSource) = 
  (r7v8 in.swiggy.android.imCart.data.network.PostCartSource)
  (r7v12 in.swiggy.android.imCart.data.network.PostCartSource)
 binds: [B:33:0x0109, B:20:0x0073] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r8v7 in.swiggy.koordinates.compass.core.dataModels.j) = (r8v4 in.swiggy.koordinates.compass.core.dataModels.j), (r8v8 in.swiggy.koordinates.compass.core.dataModels.j) binds: [B:33:0x0109, B:20:0x0073] A[DONT_GENERATE, DONT_INLINE]
  0x010d: PHI (r9v4 in.swiggy.android.instamart_base.store.m) = (r9v2 in.swiggy.android.instamart_base.store.m), (r9v5 in.swiggy.android.instamart_base.store.m) binds: [B:33:0x0109, B:20:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:38:0x0127 A[PHI: r3 r5 r6 r7 r8 r9
  0x0127: PHI (r3v9 boolean) = (r3v7 boolean), (r3v10 boolean) binds: [B:36:0x0123, B:19:0x0062] A[DONT_GENERATE, DONT_INLINE]
  0x0127: PHI (r5v9 in.swiggy.android.imCart.data.i) = (r5v7 in.swiggy.android.imCart.data.i), (r5v10 in.swiggy.android.imCart.data.i) binds: [B:36:0x0123, B:19:0x0062] A[DONT_GENERATE, DONT_INLINE]
  0x0127: PHI (r6v9 java.util.HashMap) = (r6v7 java.util.HashMap), (r6v10 java.util.HashMap) binds: [B:36:0x0123, B:19:0x0062] A[DONT_GENERATE, DONT_INLINE]
  0x0127: PHI (r7v13 in.swiggy.android.imCart.data.network.PostCartSource) = 
  (r7v11 in.swiggy.android.imCart.data.network.PostCartSource)
  (r7v14 in.swiggy.android.imCart.data.network.PostCartSource)
 binds: [B:36:0x0123, B:19:0x0062] A[DONT_GENERATE, DONT_INLINE]
  0x0127: PHI (r8v9 in.swiggy.koordinates.compass.core.dataModels.j) = (r8v7 in.swiggy.koordinates.compass.core.dataModels.j), (r8v10 in.swiggy.koordinates.compass.core.dataModels.j) binds: [B:36:0x0123, B:19:0x0062] A[DONT_GENERATE, DONT_INLINE]
  0x0127: PHI (r9v6 in.swiggy.android.instamart_base.store.m) = (r9v4 in.swiggy.android.instamart_base.store.m), (r9v7 in.swiggy.android.instamart_base.store.m) binds: [B:36:0x0123, B:19:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:41:0x0140 A[PHI: r3 r5 r6 r7 r8 r9
  0x0140: PHI (r3v11 boolean) = (r3v5 boolean), (r3v9 boolean), (r3v16 boolean) binds: [B:31:0x00ef, B:39:0x013c, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x0140: PHI (r5v11 in.swiggy.android.imCart.data.i) = (r5v4 in.swiggy.android.imCart.data.i), (r5v9 in.swiggy.android.imCart.data.i), (r5v13 in.swiggy.android.imCart.data.i) binds: [B:31:0x00ef, B:39:0x013c, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x0140: PHI (r6v11 java.util.HashMap) = (r6v4 java.util.HashMap), (r6v9 java.util.HashMap), (r6v13 java.util.HashMap) binds: [B:31:0x00ef, B:39:0x013c, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x0140: PHI (r7v15 in.swiggy.android.imCart.data.network.PostCartSource) = 
  (r7v8 in.swiggy.android.imCart.data.network.PostCartSource)
  (r7v13 in.swiggy.android.imCart.data.network.PostCartSource)
  (r7v16 in.swiggy.android.imCart.data.network.PostCartSource)
 binds: [B:31:0x00ef, B:39:0x013c, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x0140: PHI (r8v11 in.swiggy.koordinates.compass.core.dataModels.j) = 
  (r8v4 in.swiggy.koordinates.compass.core.dataModels.j)
  (r8v9 in.swiggy.koordinates.compass.core.dataModels.j)
  (r8v13 in.swiggy.koordinates.compass.core.dataModels.j)
 binds: [B:31:0x00ef, B:39:0x013c, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x0140: PHI (r9v8 in.swiggy.android.instamart_base.store.m) = 
  (r9v2 in.swiggy.android.instamart_base.store.m)
  (r9v6 in.swiggy.android.instamart_base.store.m)
  (r9v10 in.swiggy.android.instamart_base.store.m)
 binds: [B:31:0x00ef, B:39:0x013c, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:43:0x0148  */
    /* JADX WARN: Code duplicated, block: B:45:0x0150  */
    /* JADX WARN: Code duplicated, block: B:48:0x015a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0164  */
    /* JADX WARN: Code duplicated, block: B:55:0x0173  */
    /* JADX WARN: Code duplicated, block: B:58:0x018c  */
    /* JADX WARN: Code duplicated, block: B:62:0x01aa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c3 A[PHI: r0 r1 r3
  0x01c3: PHI (r0v1 in.swiggy.android.imCart.data.a) = (r0v0 in.swiggy.android.imCart.data.a), (r0v3 in.swiggy.android.imCart.data.a) binds: [B:64:0x01c0, B:17:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x01c3: PHI (r1v19 boolean) = (r1v17 boolean), (r1v22 boolean) binds: [B:64:0x01c0, B:17:0x0044] A[DONT_GENERATE, DONT_INLINE]
  0x01c3: PHI (r3v17 java.lang.Object) = (r3v13 java.lang.Object), (r3v20 java.lang.Object) binds: [B:64:0x01c0, B:17:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[LOOP:0: B:49:0x015e->B:76:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01da, code lost:
    
        if (r1 == r2) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(in.swiggy.android.instamart_base.store.m mVar, in.swiggy.koordinates.compass.core.dataModels.j jVar, PostCartSource postCartSource, HashMap map, ContinuationImpl continuationImpl) {
        CartRepositoryImpl$syncRemoteCart$1 cartRepositoryImpl$syncRemoteCart$1;
        in.swiggy.android.instamart_base.store.m mVar2;
        in.swiggy.koordinates.compass.core.dataModels.j jVar2;
        PostCartSource postCartSource2;
        HashMap map2;
        Object objB;
        i iVar;
        Object objA;
        PostCartSource postCartSource3;
        i iVar2;
        in.swiggy.android.instamart_base.store.m mVar3;
        in.swiggy.koordinates.compass.core.dataModels.j jVar3;
        boolean zBooleanValue;
        in.swiggy.koordinates.compass.core.dataModels.j jVar4;
        HashMap map3;
        boolean z;
        in.swiggy.android.imCart.data.network.a aVar;
        Object objA2;
        List list;
        Iterator it;
        Object objD;
        boolean z2;
        Object objC;
        a aVar2 = this;
        if (continuationImpl instanceof CartRepositoryImpl$syncRemoteCart$1) {
            cartRepositoryImpl$syncRemoteCart$1 = (CartRepositoryImpl$syncRemoteCart$1) continuationImpl;
            int i2 = cartRepositoryImpl$syncRemoteCart$1.f52229j;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cartRepositoryImpl$syncRemoteCart$1.f52229j = i2 - Integer.MIN_VALUE;
            } else {
                cartRepositoryImpl$syncRemoteCart$1 = new CartRepositoryImpl$syncRemoteCart$1(aVar2, continuationImpl);
            }
        } else {
            cartRepositoryImpl$syncRemoteCart$1 = new CartRepositoryImpl$syncRemoteCart$1(aVar2, continuationImpl);
        }
        CartRepositoryImpl$syncRemoteCart$1 cartRepositoryImpl$syncRemoteCart$2 = cartRepositoryImpl$syncRemoteCart$1;
        Object objC2 = cartRepositoryImpl$syncRemoteCart$2.f52227h;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        switch (cartRepositoryImpl$syncRemoteCart$2.f52229j) {
            case 0:
                kotlin.l.b(objC2);
                mVar2 = mVar;
                cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar2;
                jVar2 = jVar;
                cartRepositoryImpl$syncRemoteCart$2.b = jVar2;
                postCartSource2 = postCartSource;
                cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource2;
                map2 = map;
                cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                cartRepositoryImpl$syncRemoteCart$2.f52229j = 1;
                objB = aVar2.b.f52324a.b();
                if (objB != coroutineSingletons) {
                    iVar = (i) objB;
                    cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar2;
                    cartRepositoryImpl$syncRemoteCart$2.b = jVar2;
                    cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource2;
                    cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                    cartRepositoryImpl$syncRemoteCart$2.f52224e = iVar;
                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 2;
                    objA = aVar2.f52238c.a(iVar, false, cartRepositoryImpl$syncRemoteCart$2);
                    if (objA != coroutineSingletons) {
                        postCartSource3 = postCartSource2;
                        iVar2 = iVar;
                        mVar3 = mVar2;
                        objC2 = objA;
                        jVar3 = jVar2;
                        zBooleanValue = ((Boolean) objC2).booleanValue();
                        if (zBooleanValue) {
                            jVar4 = jVar3;
                            map3 = map2;
                            z = zBooleanValue;
                            aVar = aVar2.f52237a;
                            if (iVar2 != null) {
                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                if (objA2 != coroutineSingletons) {
                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                    objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                }
                            } else {
                                list = iVar2.b;
                                if (list instanceof Collection) {
                                    it = list.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (!((l) it.next()).b()) {
                                                if (!z) {
                                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                                    objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                                    if (objD != coroutineSingletons) {
                                                        z2 = z;
                                                        objC2 = objD;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                        objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                        if (objC != coroutineSingletons) {
                                                            return objC;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                        objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                        if (objA2 != coroutineSingletons) {
                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                            objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                        }
                                    }
                                } else {
                                    it = list.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            if (!((l) it.next()).b()) {
                                                if (!z) {
                                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                                    objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                                    if (objD != coroutineSingletons) {
                                                        z2 = z;
                                                        objC2 = objD;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                        objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                        if (objC != coroutineSingletons) {
                                                            return objC;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                        objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                        if (objA2 != coroutineSingletons) {
                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                            objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                        }
                                    }
                                }
                            }
                        } else {
                            in.swiggy.dls.im.componentkit.croutons.cart.a aVar3 = aVar2.f52244i;
                            cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar3;
                            cartRepositoryImpl$syncRemoteCart$2.b = jVar3;
                            cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource3;
                            cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                            cartRepositoryImpl$syncRemoteCart$2.f52224e = iVar2;
                            cartRepositoryImpl$syncRemoteCart$2.f52226g = zBooleanValue;
                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 3;
                            aVar2.f52239d.k(aVar3);
                            if (Unit.f87273a != coroutineSingletons) {
                                cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar3;
                                cartRepositoryImpl$syncRemoteCart$2.b = jVar3;
                                cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource3;
                                cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                                cartRepositoryImpl$syncRemoteCart$2.f52224e = iVar2;
                                cartRepositoryImpl$syncRemoteCart$2.f52226g = zBooleanValue;
                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 4;
                                aVar2.f52241f.k(null);
                                if (Unit.f87273a != coroutineSingletons) {
                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar3;
                                    cartRepositoryImpl$syncRemoteCart$2.b = jVar3;
                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource3;
                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = iVar2;
                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = zBooleanValue;
                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 5;
                                    if (aVar2.f52242g.emit(null, cartRepositoryImpl$syncRemoteCart$2) != coroutineSingletons) {
                                        jVar4 = jVar3;
                                        map3 = map2;
                                        z = zBooleanValue;
                                        aVar = aVar2.f52237a;
                                        if (iVar2 != null) {
                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                            objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                            if (objA2 != coroutineSingletons) {
                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                                objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                            }
                                        } else {
                                            list = iVar2.b;
                                            if ((list instanceof Collection) || !list.isEmpty()) {
                                                it = list.iterator();
                                                while (true) {
                                                    if (it.hasNext()) {
                                                        if (!((l) it.next()).b()) {
                                                            if (!z) {
                                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                                                objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                                                if (objD != coroutineSingletons) {
                                                                    z2 = z;
                                                                    objC2 = objD;
                                                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                                    objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                                    if (objC != coroutineSingletons) {
                                                                        return objC;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                                    objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                                    if (objA2 != coroutineSingletons) {
                                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                                        objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                                    }
                                                }
                                            } else {
                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                                objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                                if (objA2 != coroutineSingletons) {
                                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                                    objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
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
            case 1:
                HashMap map4 = cartRepositoryImpl$syncRemoteCart$2.f52223d;
                postCartSource2 = cartRepositoryImpl$syncRemoteCart$2.f52222c;
                in.swiggy.koordinates.compass.core.dataModels.j jVar5 = cartRepositoryImpl$syncRemoteCart$2.b;
                in.swiggy.android.instamart_base.store.m mVar4 = cartRepositoryImpl$syncRemoteCart$2.f52221a;
                kotlin.l.b(objC2);
                objB = objC2;
                mVar2 = mVar4;
                map2 = map4;
                jVar2 = jVar5;
                iVar = (i) objB;
                cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar2;
                cartRepositoryImpl$syncRemoteCart$2.b = jVar2;
                cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource2;
                cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                cartRepositoryImpl$syncRemoteCart$2.f52224e = iVar;
                cartRepositoryImpl$syncRemoteCart$2.f52229j = 2;
                objA = aVar2.f52238c.a(iVar, false, cartRepositoryImpl$syncRemoteCart$2);
                if (objA != coroutineSingletons) {
                    postCartSource3 = postCartSource2;
                    iVar2 = iVar;
                    mVar3 = mVar2;
                    objC2 = objA;
                    jVar3 = jVar2;
                    zBooleanValue = ((Boolean) objC2).booleanValue();
                    if (zBooleanValue) {
                        jVar4 = jVar3;
                        map3 = map2;
                        z = zBooleanValue;
                        aVar = aVar2.f52237a;
                        if (iVar2 != null) {
                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                            objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                            if (objA2 != coroutineSingletons) {
                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                            }
                        } else {
                            list = iVar2.b;
                            if (list instanceof Collection) {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!((l) it.next()).b()) {
                                            if (!z) {
                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                                objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                                if (objD != coroutineSingletons) {
                                                    z2 = z;
                                                    objC2 = objD;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                    objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                    if (objC != coroutineSingletons) {
                                                        return objC;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                    objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                    if (objA2 != coroutineSingletons) {
                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                        objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                    }
                                }
                            } else {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!((l) it.next()).b()) {
                                            if (!z) {
                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                                objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                                if (objD != coroutineSingletons) {
                                                    z2 = z;
                                                    objC2 = objD;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                    objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                    if (objC != coroutineSingletons) {
                                                        return objC;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                    objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                    if (objA2 != coroutineSingletons) {
                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                        objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                    }
                                }
                            }
                        }
                    } else {
                        in.swiggy.dls.im.componentkit.croutons.cart.a aVar4 = aVar2.f52244i;
                        cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar3;
                        cartRepositoryImpl$syncRemoteCart$2.b = jVar3;
                        cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource3;
                        cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                        cartRepositoryImpl$syncRemoteCart$2.f52224e = iVar2;
                        cartRepositoryImpl$syncRemoteCart$2.f52226g = zBooleanValue;
                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 3;
                        aVar2.f52239d.k(aVar4);
                        if (Unit.f87273a != coroutineSingletons) {
                            cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar3;
                            cartRepositoryImpl$syncRemoteCart$2.b = jVar3;
                            cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource3;
                            cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                            cartRepositoryImpl$syncRemoteCart$2.f52224e = iVar2;
                            cartRepositoryImpl$syncRemoteCart$2.f52226g = zBooleanValue;
                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 4;
                            aVar2.f52241f.k(null);
                            if (Unit.f87273a != coroutineSingletons) {
                                cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar3;
                                cartRepositoryImpl$syncRemoteCart$2.b = jVar3;
                                cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource3;
                                cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                                cartRepositoryImpl$syncRemoteCart$2.f52224e = iVar2;
                                cartRepositoryImpl$syncRemoteCart$2.f52226g = zBooleanValue;
                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 5;
                                if (aVar2.f52242g.emit(null, cartRepositoryImpl$syncRemoteCart$2) != coroutineSingletons) {
                                    jVar4 = jVar3;
                                    map3 = map2;
                                    z = zBooleanValue;
                                    aVar = aVar2.f52237a;
                                    if (iVar2 != null) {
                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                        objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                        if (objA2 != coroutineSingletons) {
                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                            objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                        }
                                    } else {
                                        list = iVar2.b;
                                        if (list instanceof Collection) {
                                            it = list.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    if (!((l) it.next()).b()) {
                                                        if (!z) {
                                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                                            objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                                            if (objD != coroutineSingletons) {
                                                                z2 = z;
                                                                objC2 = objD;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                                objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                                if (objC != coroutineSingletons) {
                                                                    return objC;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                                objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                                if (objA2 != coroutineSingletons) {
                                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                                    objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                                }
                                            }
                                        } else {
                                            it = list.iterator();
                                            while (true) {
                                                if (it.hasNext()) {
                                                    if (!((l) it.next()).b()) {
                                                        if (!z) {
                                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                                            objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                                            if (objD != coroutineSingletons) {
                                                                z2 = z;
                                                                objC2 = objD;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                                objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                                if (objC != coroutineSingletons) {
                                                                    return objC;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                                objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                                if (objA2 != coroutineSingletons) {
                                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                                    objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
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
            case 2:
                i iVar3 = cartRepositoryImpl$syncRemoteCart$2.f52224e;
                HashMap map5 = cartRepositoryImpl$syncRemoteCart$2.f52223d;
                PostCartSource postCartSource4 = cartRepositoryImpl$syncRemoteCart$2.f52222c;
                in.swiggy.koordinates.compass.core.dataModels.j jVar6 = cartRepositoryImpl$syncRemoteCart$2.b;
                in.swiggy.android.instamart_base.store.m mVar5 = cartRepositoryImpl$syncRemoteCart$2.f52221a;
                kotlin.l.b(objC2);
                mVar3 = mVar5;
                jVar3 = jVar6;
                postCartSource3 = postCartSource4;
                map2 = map5;
                iVar2 = iVar3;
                zBooleanValue = ((Boolean) objC2).booleanValue();
                if (zBooleanValue) {
                    in.swiggy.dls.im.componentkit.croutons.cart.a aVar5 = aVar2.f52244i;
                    cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar3;
                    cartRepositoryImpl$syncRemoteCart$2.b = jVar3;
                    cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource3;
                    cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                    cartRepositoryImpl$syncRemoteCart$2.f52224e = iVar2;
                    cartRepositoryImpl$syncRemoteCart$2.f52226g = zBooleanValue;
                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 3;
                    aVar2.f52239d.k(aVar5);
                    if (Unit.f87273a != coroutineSingletons) {
                        cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar3;
                        cartRepositoryImpl$syncRemoteCart$2.b = jVar3;
                        cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource3;
                        cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                        cartRepositoryImpl$syncRemoteCart$2.f52224e = iVar2;
                        cartRepositoryImpl$syncRemoteCart$2.f52226g = zBooleanValue;
                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 4;
                        aVar2.f52241f.k(null);
                        if (Unit.f87273a != coroutineSingletons) {
                            cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar3;
                            cartRepositoryImpl$syncRemoteCart$2.b = jVar3;
                            cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource3;
                            cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                            cartRepositoryImpl$syncRemoteCart$2.f52224e = iVar2;
                            cartRepositoryImpl$syncRemoteCart$2.f52226g = zBooleanValue;
                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 5;
                            if (aVar2.f52242g.emit(null, cartRepositoryImpl$syncRemoteCart$2) != coroutineSingletons) {
                                jVar4 = jVar3;
                                map3 = map2;
                                z = zBooleanValue;
                                aVar = aVar2.f52237a;
                                if (iVar2 != null) {
                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                    objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                    if (objA2 != coroutineSingletons) {
                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                        objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                    }
                                } else {
                                    list = iVar2.b;
                                    if (list instanceof Collection) {
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (!((l) it.next()).b()) {
                                                    if (!z) {
                                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                                        objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                                        if (objD != coroutineSingletons) {
                                                            z2 = z;
                                                            objC2 = objD;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                            objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                            if (objC != coroutineSingletons) {
                                                                return objC;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                            objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                            if (objA2 != coroutineSingletons) {
                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                                objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                            }
                                        }
                                    } else {
                                        it = list.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                if (!((l) it.next()).b()) {
                                                    if (!z) {
                                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                                        objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                                        if (objD != coroutineSingletons) {
                                                            z2 = z;
                                                            objC2 = objD;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                            objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                            if (objC != coroutineSingletons) {
                                                                return objC;
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                            objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                            if (objA2 != coroutineSingletons) {
                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                                objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    break;
                } else {
                    jVar4 = jVar3;
                    map3 = map2;
                    z = zBooleanValue;
                    aVar = aVar2.f52237a;
                    if (iVar2 != null) {
                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                        cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                        objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                        if (objA2 != coroutineSingletons) {
                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                            objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                        }
                    } else {
                        list = iVar2.b;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (!((l) it.next()).b()) {
                                        if (!z) {
                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                            objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                            if (objD != coroutineSingletons) {
                                                z2 = z;
                                                objC2 = objD;
                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                if (objC != coroutineSingletons) {
                                                    return objC;
                                                }
                                            }
                                        }
                                    }
                                }
                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                if (objA2 != coroutineSingletons) {
                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                    objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (!((l) it.next()).b()) {
                                        if (!z) {
                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                            objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                            if (objD != coroutineSingletons) {
                                                z2 = z;
                                                objC2 = objD;
                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                if (objC != coroutineSingletons) {
                                                    return objC;
                                                }
                                            }
                                        }
                                    }
                                }
                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                if (objA2 != coroutineSingletons) {
                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                    objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 3:
                zBooleanValue = cartRepositoryImpl$syncRemoteCart$2.f52226g;
                iVar2 = cartRepositoryImpl$syncRemoteCart$2.f52224e;
                map2 = cartRepositoryImpl$syncRemoteCart$2.f52223d;
                postCartSource3 = cartRepositoryImpl$syncRemoteCart$2.f52222c;
                jVar3 = cartRepositoryImpl$syncRemoteCart$2.b;
                mVar3 = cartRepositoryImpl$syncRemoteCart$2.f52221a;
                kotlin.l.b(objC2);
                cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar3;
                cartRepositoryImpl$syncRemoteCart$2.b = jVar3;
                cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource3;
                cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                cartRepositoryImpl$syncRemoteCart$2.f52224e = iVar2;
                cartRepositoryImpl$syncRemoteCart$2.f52226g = zBooleanValue;
                cartRepositoryImpl$syncRemoteCart$2.f52229j = 4;
                aVar2.f52241f.k(null);
                if (Unit.f87273a != coroutineSingletons) {
                    cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar3;
                    cartRepositoryImpl$syncRemoteCart$2.b = jVar3;
                    cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource3;
                    cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                    cartRepositoryImpl$syncRemoteCart$2.f52224e = iVar2;
                    cartRepositoryImpl$syncRemoteCart$2.f52226g = zBooleanValue;
                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 5;
                    if (aVar2.f52242g.emit(null, cartRepositoryImpl$syncRemoteCart$2) != coroutineSingletons) {
                        jVar4 = jVar3;
                        map3 = map2;
                        z = zBooleanValue;
                        aVar = aVar2.f52237a;
                        if (iVar2 != null) {
                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                            objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                            if (objA2 != coroutineSingletons) {
                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                            }
                        } else {
                            list = iVar2.b;
                            if (list instanceof Collection) {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!((l) it.next()).b()) {
                                            if (!z) {
                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                                objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                                if (objD != coroutineSingletons) {
                                                    z2 = z;
                                                    objC2 = objD;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                    objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                    if (objC != coroutineSingletons) {
                                                        return objC;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                    objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                    if (objA2 != coroutineSingletons) {
                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                        objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                    }
                                }
                            } else {
                                it = list.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        if (!((l) it.next()).b()) {
                                            if (!z) {
                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                                objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                                if (objD != coroutineSingletons) {
                                                    z2 = z;
                                                    objC2 = objD;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                    objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                    if (objC != coroutineSingletons) {
                                                        return objC;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                    objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                    if (objA2 != coroutineSingletons) {
                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                        objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                    }
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 4:
                zBooleanValue = cartRepositoryImpl$syncRemoteCart$2.f52226g;
                iVar2 = cartRepositoryImpl$syncRemoteCart$2.f52224e;
                map2 = cartRepositoryImpl$syncRemoteCart$2.f52223d;
                postCartSource3 = cartRepositoryImpl$syncRemoteCart$2.f52222c;
                jVar3 = cartRepositoryImpl$syncRemoteCart$2.b;
                mVar3 = cartRepositoryImpl$syncRemoteCart$2.f52221a;
                kotlin.l.b(objC2);
                cartRepositoryImpl$syncRemoteCart$2.f52221a = mVar3;
                cartRepositoryImpl$syncRemoteCart$2.b = jVar3;
                cartRepositoryImpl$syncRemoteCart$2.f52222c = postCartSource3;
                cartRepositoryImpl$syncRemoteCart$2.f52223d = map2;
                cartRepositoryImpl$syncRemoteCart$2.f52224e = iVar2;
                cartRepositoryImpl$syncRemoteCart$2.f52226g = zBooleanValue;
                cartRepositoryImpl$syncRemoteCart$2.f52229j = 5;
                if (aVar2.f52242g.emit(null, cartRepositoryImpl$syncRemoteCart$2) != coroutineSingletons) {
                    jVar4 = jVar3;
                    map3 = map2;
                    z = zBooleanValue;
                    aVar = aVar2.f52237a;
                    if (iVar2 != null) {
                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                        cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                        objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                        if (objA2 != coroutineSingletons) {
                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                            objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                        }
                    } else {
                        list = iVar2.b;
                        if (list instanceof Collection) {
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (!((l) it.next()).b()) {
                                        if (!z) {
                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                            objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                            if (objD != coroutineSingletons) {
                                                z2 = z;
                                                objC2 = objD;
                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                if (objC != coroutineSingletons) {
                                                    return objC;
                                                }
                                            }
                                        }
                                    }
                                }
                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                if (objA2 != coroutineSingletons) {
                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                    objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                }
                            }
                        } else {
                            it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (!((l) it.next()).b()) {
                                        if (!z) {
                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                            objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                            if (objD != coroutineSingletons) {
                                                z2 = z;
                                                objC2 = objD;
                                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                                objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                                if (objC != coroutineSingletons) {
                                                    return objC;
                                                }
                                            }
                                        }
                                    }
                                }
                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                                objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                                if (objA2 != coroutineSingletons) {
                                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                    objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                                }
                            }
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 5:
                zBooleanValue = cartRepositoryImpl$syncRemoteCart$2.f52226g;
                iVar2 = cartRepositoryImpl$syncRemoteCart$2.f52224e;
                map2 = cartRepositoryImpl$syncRemoteCart$2.f52223d;
                postCartSource3 = cartRepositoryImpl$syncRemoteCart$2.f52222c;
                jVar3 = cartRepositoryImpl$syncRemoteCart$2.b;
                mVar3 = cartRepositoryImpl$syncRemoteCart$2.f52221a;
                kotlin.l.b(objC2);
                jVar4 = jVar3;
                map3 = map2;
                z = zBooleanValue;
                aVar = aVar2.f52237a;
                if (iVar2 != null) {
                    list = iVar2.b;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!((l) it.next()).b()) {
                                    if (!z) {
                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                        objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                        if (objD != coroutineSingletons) {
                                            z2 = z;
                                            objC2 = objD;
                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                            objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                            if (objC != coroutineSingletons) {
                                                return objC;
                                            }
                                        }
                                    }
                                }
                            }
                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                            objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                            if (objA2 != coroutineSingletons) {
                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!((l) it.next()).b()) {
                                    if (!z) {
                                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 8;
                                        objD = aVar.d(mVar3, iVar2, jVar4, postCartSource3, map3, null, cartRepositoryImpl$syncRemoteCart$2);
                                        if (objD != coroutineSingletons) {
                                            z2 = z;
                                            objC2 = objD;
                                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                                            objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                                            if (objC != coroutineSingletons) {
                                                return objC;
                                            }
                                        }
                                    }
                                }
                            }
                            cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                            cartRepositoryImpl$syncRemoteCart$2.b = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                            cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                            cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                            cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                            objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                            if (objA2 != coroutineSingletons) {
                                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                                cartRepositoryImpl$syncRemoteCart$2.b = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                                cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                                objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                            }
                        }
                    }
                    break;
                } else {
                    cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                    cartRepositoryImpl$syncRemoteCart$2.b = null;
                    cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                    cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                    cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                    cartRepositoryImpl$syncRemoteCart$2.f52225f = aVar2;
                    cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                    cartRepositoryImpl$syncRemoteCart$2.f52229j = 6;
                    objA2 = aVar.a(cartRepositoryImpl$syncRemoteCart$2);
                    if (objA2 != coroutineSingletons) {
                        cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                        cartRepositoryImpl$syncRemoteCart$2.b = null;
                        cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                        cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                        cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                        cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                        cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                        cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                        objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                    }
                    break;
                }
                return coroutineSingletons;
            case 6:
                boolean z3 = cartRepositoryImpl$syncRemoteCart$2.f52226g;
                a aVar6 = cartRepositoryImpl$syncRemoteCart$2.f52225f;
                kotlin.l.b(objC2);
                z = z3;
                aVar2 = aVar6;
                objA2 = objC2;
                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                cartRepositoryImpl$syncRemoteCart$2.b = null;
                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                cartRepositoryImpl$syncRemoteCart$2.f52226g = z;
                cartRepositoryImpl$syncRemoteCart$2.f52229j = 7;
                objC2 = aVar2.c((in.swiggy.android.imCart.data.network.g) objA2, true, cartRepositoryImpl$syncRemoteCart$2);
                break;
            case 7:
                kotlin.l.b(objC2);
                f fVar = (f) objC2;
                return fVar instanceof b ? new e(((b) fVar).a(), false, null, null, null, null, null, null, null, null, null, 2044) : fVar;
            case 8:
                z2 = cartRepositoryImpl$syncRemoteCart$2.f52226g;
                kotlin.l.b(objC2);
                cartRepositoryImpl$syncRemoteCart$2.f52221a = null;
                cartRepositoryImpl$syncRemoteCart$2.b = null;
                cartRepositoryImpl$syncRemoteCart$2.f52222c = null;
                cartRepositoryImpl$syncRemoteCart$2.f52223d = null;
                cartRepositoryImpl$syncRemoteCart$2.f52224e = null;
                cartRepositoryImpl$syncRemoteCart$2.f52225f = null;
                cartRepositoryImpl$syncRemoteCart$2.f52226g = z2;
                cartRepositoryImpl$syncRemoteCart$2.f52229j = 9;
                objC = aVar2.c((in.swiggy.android.imCart.data.network.g) objC2, false, cartRepositoryImpl$syncRemoteCart$2);
                if (objC != coroutineSingletons) {
                    return coroutineSingletons;
                }
                return objC;
            case 9:
                kotlin.l.b(objC2);
                return objC2;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005c A[PHI: r3 r4 r5 r14
  0x005c: PHI (r3v8 java.util.HashMap) = (r3v6 java.util.HashMap), (r3v10 java.util.HashMap) binds: [B:47:0x0116, B:19:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x005c: PHI (r4v10 in.swiggy.koordinates.compass.core.dataModels.j) = (r4v8 in.swiggy.koordinates.compass.core.dataModels.j), (r4v12 in.swiggy.koordinates.compass.core.dataModels.j) binds: [B:47:0x0116, B:19:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x005c: PHI (r5v9 in.swiggy.android.imCart.data.i) = (r5v7 in.swiggy.android.imCart.data.i), (r5v11 in.swiggy.android.imCart.data.i) binds: [B:47:0x0116, B:19:0x0051] A[DONT_GENERATE, DONT_INLINE]
  0x005c: PHI (r14v9 in.swiggy.android.imCart.operations.i) = (r14v7 in.swiggy.android.imCart.operations.i), (r14v27 in.swiggy.android.imCart.operations.i) binds: [B:47:0x0116, B:19:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:51:0x011e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0122  */
    /* JADX WARN: Code duplicated, block: B:54:0x0125  */
    /* JADX WARN: Code duplicated, block: B:55:0x012a  */
    /* JADX WARN: Code duplicated, block: B:59:0x013d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0147  */
    /* JADX WARN: Code duplicated, block: B:67:0x0170 A[PHI: r0 r13
  0x0170: PHI (r0v23 java.lang.Object) = (r0v19 java.lang.Object), (r0v1 java.lang.Object) binds: [B:65:0x016d, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]
  0x0170: PHI (r13v8 'this' in.swiggy.android.imCart.data.a) = (r13v0 'this' in.swiggy.android.imCart.data.a A[IMMUTABLE_TYPE, THIS]), (r13v10 'this' in.swiggy.android.imCart.data.a) binds: [B:65:0x016d, B:15:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0188 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0189  */
    /* JADX WARN: Code duplicated, block: B:74:0x019e  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Code duplicated, block: B:90:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0153 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:? A[LOOP:0: B:60:0x0141->B:92:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0105 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:? A[LOOP:1: B:38:0x00da->B:95:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01d0, code lost:
    
        if (r14 == r1) goto L84;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(i iVar, in.swiggy.koordinates.compass.core.dataModels.j jVar, HashMap map, in.swiggy.android.imCart.operations.i iVar2, ContinuationImpl continuationImpl) {
        CartRepositoryImpl$updateCart$1 cartRepositoryImpl$updateCart$1;
        HashMap map2;
        in.swiggy.android.imCart.operations.i iVar3;
        in.swiggy.koordinates.compass.core.dataModels.j jVar2;
        i iVar4;
        in.swiggy.android.imCart.operations.i iVar5;
        in.swiggy.koordinates.compass.core.dataModels.j jVar3;
        List list;
        Iterator it;
        i iVar6;
        in.swiggy.koordinates.compass.core.dataModels.j jVar4;
        in.swiggy.android.imCart.operations.i iVar7;
        HashMap map3;
        in.swiggy.android.imCart.operations.b bVar;
        List listA;
        ArrayList arrayListJ0;
        i iVar8;
        Iterator it2;
        i iVar9;
        Object objT;
        Object objC;
        if (continuationImpl instanceof CartRepositoryImpl$updateCart$1) {
            cartRepositoryImpl$updateCart$1 = (CartRepositoryImpl$updateCart$1) continuationImpl;
            int i2 = cartRepositoryImpl$updateCart$1.f52236h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cartRepositoryImpl$updateCart$1.f52236h = i2 - Integer.MIN_VALUE;
            } else {
                cartRepositoryImpl$updateCart$1 = new CartRepositoryImpl$updateCart$1(this, continuationImpl);
            }
        } else {
            cartRepositoryImpl$updateCart$1 = new CartRepositoryImpl$updateCart$1(this, continuationImpl);
        }
        CartRepositoryImpl$updateCart$1 cartRepositoryImpl$updateCart$2 = cartRepositoryImpl$updateCart$1;
        Object objD = cartRepositoryImpl$updateCart$2.f52234f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = cartRepositoryImpl$updateCart$2.f52236h;
        in.swiggy.android.imCart.data.network.a aVar = this.f52237a;
        in.swiggy.android.imCart.data.persistance.a aVar2 = this.b;
        switch (i3) {
            case 0:
                kotlin.l.b(objD);
                cartRepositoryImpl$updateCart$2.f52230a = iVar;
                cartRepositoryImpl$updateCart$2.b = jVar;
                map2 = map;
                cartRepositoryImpl$updateCart$2.f52231c = map2;
                iVar3 = iVar2;
                cartRepositoryImpl$updateCart$2.f52232d = iVar3;
                cartRepositoryImpl$updateCart$2.f52236h = 1;
                if (aVar2.a(iVar) != coroutineSingletons) {
                    jVar2 = jVar;
                    cartRepositoryImpl$updateCart$2.f52230a = iVar;
                    cartRepositoryImpl$updateCart$2.b = jVar2;
                    cartRepositoryImpl$updateCart$2.f52231c = map2;
                    cartRepositoryImpl$updateCart$2.f52232d = iVar3;
                    cartRepositoryImpl$updateCart$2.f52236h = 2;
                    androidx.compose.ui.unit.a.s(aVar2.f52324a.f52325a, "im_offer_data");
                    if (Unit.f87273a != coroutineSingletons) {
                        in.swiggy.android.imCart.operations.i iVar10 = iVar3;
                        iVar4 = iVar;
                        iVar5 = iVar10;
                        jVar3 = jVar2;
                        list = iVar4.b;
                        if ((list instanceof Collection) || !list.isEmpty()) {
                            it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    in.swiggy.dls.im.componentkit.croutons.cart.a aVar3 = this.f52244i;
                                    cartRepositoryImpl$updateCart$2.f52230a = iVar4;
                                    cartRepositoryImpl$updateCart$2.b = jVar3;
                                    cartRepositoryImpl$updateCart$2.f52231c = map2;
                                    cartRepositoryImpl$updateCart$2.f52232d = iVar5;
                                    cartRepositoryImpl$updateCart$2.f52236h = 3;
                                    this.f52239d.k(aVar3);
                                    if (Unit.f87273a != coroutineSingletons) {
                                    }
                                } else if (!((l) it.next()).b()) {
                                }
                                cartRepositoryImpl$updateCart$2.f52230a = iVar4;
                                cartRepositoryImpl$updateCart$2.b = jVar3;
                                cartRepositoryImpl$updateCart$2.f52231c = map2;
                                cartRepositoryImpl$updateCart$2.f52232d = iVar5;
                                cartRepositoryImpl$updateCart$2.f52236h = 4;
                                if (kotlinx.coroutines.n.l(500L, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                                    iVar6 = iVar4;
                                    jVar4 = jVar3;
                                    iVar7 = iVar5;
                                    map3 = map2;
                                    if (iVar7 instanceof in.swiggy.android.imCart.operations.b) {
                                        bVar = (in.swiggy.android.imCart.operations.b) iVar7;
                                    } else {
                                        bVar = null;
                                    }
                                    if (bVar != null) {
                                        listA = bVar.a();
                                    } else {
                                        listA = EmptyList.f87280a;
                                    }
                                    arrayListJ0 = CollectionsKt.j0(listA, iVar6.b);
                                    if (arrayListJ0.isEmpty()) {
                                        cartRepositoryImpl$updateCart$2.f52230a = iVar6;
                                        cartRepositoryImpl$updateCart$2.b = null;
                                        cartRepositoryImpl$updateCart$2.f52231c = null;
                                        cartRepositoryImpl$updateCart$2.f52232d = null;
                                        cartRepositoryImpl$updateCart$2.f52236h = 5;
                                        this.f52241f.k(null);
                                        if (Unit.f87273a != coroutineSingletons) {
                                            iVar8 = iVar6;
                                            cartRepositoryImpl$updateCart$2.f52230a = iVar8;
                                            cartRepositoryImpl$updateCart$2.b = null;
                                            cartRepositoryImpl$updateCart$2.f52231c = null;
                                            cartRepositoryImpl$updateCart$2.f52232d = null;
                                            cartRepositoryImpl$updateCart$2.f52236h = 6;
                                            if (this.f52242g.emit(null, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                                                iVar9 = iVar8;
                                                cartRepositoryImpl$updateCart$2.f52230a = iVar9;
                                                cartRepositoryImpl$updateCart$2.b = null;
                                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                                cartRepositoryImpl$updateCart$2.f52236h = 7;
                                                objT = kotlinx.coroutines.flow.i.t(aVar.f52293a.clearInstamartCart(), cartRepositoryImpl$updateCart$2);
                                                if (objT != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                                    objT = Unit.f87273a;
                                                }
                                            }
                                        }
                                        break;
                                    } else {
                                        it2 = arrayListJ0.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                cartRepositoryImpl$updateCart$2.f52230a = iVar6;
                                                cartRepositoryImpl$updateCart$2.b = null;
                                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                                cartRepositoryImpl$updateCart$2.f52236h = 5;
                                                this.f52241f.k(null);
                                                if (Unit.f87273a != coroutineSingletons) {
                                                    iVar8 = iVar6;
                                                    cartRepositoryImpl$updateCart$2.f52230a = iVar8;
                                                    cartRepositoryImpl$updateCart$2.b = null;
                                                    cartRepositoryImpl$updateCart$2.f52231c = null;
                                                    cartRepositoryImpl$updateCart$2.f52232d = null;
                                                    cartRepositoryImpl$updateCart$2.f52236h = 6;
                                                    if (this.f52242g.emit(null, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                                                        iVar9 = iVar8;
                                                        cartRepositoryImpl$updateCart$2.f52230a = iVar9;
                                                        cartRepositoryImpl$updateCart$2.b = null;
                                                        cartRepositoryImpl$updateCart$2.f52231c = null;
                                                        cartRepositoryImpl$updateCart$2.f52232d = null;
                                                        cartRepositoryImpl$updateCart$2.f52236h = 7;
                                                        objT = kotlinx.coroutines.flow.i.t(aVar.f52293a.clearInstamartCart(), cartRepositoryImpl$updateCart$2);
                                                        if (objT != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                                            objT = Unit.f87273a;
                                                        }
                                                    }
                                                }
                                                break;
                                            } else if (!((l) it2.next()).b()) {
                                                in.swiggy.android.instamart_base.store.m mVarL = in.swiggy.android.discovery.viewmodels.l.L(iVar6.f52260a);
                                                PostCartSource postCartSource = PostCartSource.USER_INITIATED;
                                                cartRepositoryImpl$updateCart$2.f52230a = null;
                                                cartRepositoryImpl$updateCart$2.b = null;
                                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                                cartRepositoryImpl$updateCart$2.f52233e = this;
                                                cartRepositoryImpl$updateCart$2.f52236h = 8;
                                                objD = aVar.d(mVarL, iVar6, jVar4, postCartSource, map3, iVar7, cartRepositoryImpl$updateCart$2);
                                                if (objD != coroutineSingletons) {
                                                    cartRepositoryImpl$updateCart$2.f52230a = null;
                                                    cartRepositoryImpl$updateCart$2.b = null;
                                                    cartRepositoryImpl$updateCart$2.f52231c = null;
                                                    cartRepositoryImpl$updateCart$2.f52232d = null;
                                                    cartRepositoryImpl$updateCart$2.f52233e = null;
                                                    cartRepositoryImpl$updateCart$2.f52236h = 9;
                                                    objC = this.c((in.swiggy.android.imCart.data.network.g) objD, false, cartRepositoryImpl$updateCart$2);
                                                    if (objC == coroutineSingletons) {
                                                        return objC;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            in.swiggy.dls.im.componentkit.croutons.cart.a aVar4 = this.f52244i;
                            cartRepositoryImpl$updateCart$2.f52230a = iVar4;
                            cartRepositoryImpl$updateCart$2.b = jVar3;
                            cartRepositoryImpl$updateCart$2.f52231c = map2;
                            cartRepositoryImpl$updateCart$2.f52232d = iVar5;
                            cartRepositoryImpl$updateCart$2.f52236h = 3;
                            this.f52239d.k(aVar4);
                            if (Unit.f87273a != coroutineSingletons) {
                                cartRepositoryImpl$updateCart$2.f52230a = iVar4;
                                cartRepositoryImpl$updateCart$2.b = jVar3;
                                cartRepositoryImpl$updateCart$2.f52231c = map2;
                                cartRepositoryImpl$updateCart$2.f52232d = iVar5;
                                cartRepositoryImpl$updateCart$2.f52236h = 4;
                                if (kotlinx.coroutines.n.l(500L, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                                    iVar6 = iVar4;
                                    jVar4 = jVar3;
                                    iVar7 = iVar5;
                                    map3 = map2;
                                    if (iVar7 instanceof in.swiggy.android.imCart.operations.b) {
                                        bVar = (in.swiggy.android.imCart.operations.b) iVar7;
                                    } else {
                                        bVar = null;
                                    }
                                    if (bVar != null) {
                                        listA = bVar.a();
                                    } else {
                                        listA = EmptyList.f87280a;
                                    }
                                    arrayListJ0 = CollectionsKt.j0(listA, iVar6.b);
                                    if (arrayListJ0.isEmpty()) {
                                        cartRepositoryImpl$updateCart$2.f52230a = iVar6;
                                        cartRepositoryImpl$updateCart$2.b = null;
                                        cartRepositoryImpl$updateCart$2.f52231c = null;
                                        cartRepositoryImpl$updateCart$2.f52232d = null;
                                        cartRepositoryImpl$updateCart$2.f52236h = 5;
                                        this.f52241f.k(null);
                                        if (Unit.f87273a != coroutineSingletons) {
                                            iVar8 = iVar6;
                                            cartRepositoryImpl$updateCart$2.f52230a = iVar8;
                                            cartRepositoryImpl$updateCart$2.b = null;
                                            cartRepositoryImpl$updateCart$2.f52231c = null;
                                            cartRepositoryImpl$updateCart$2.f52232d = null;
                                            cartRepositoryImpl$updateCart$2.f52236h = 6;
                                            if (this.f52242g.emit(null, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                                                iVar9 = iVar8;
                                                cartRepositoryImpl$updateCart$2.f52230a = iVar9;
                                                cartRepositoryImpl$updateCart$2.b = null;
                                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                                cartRepositoryImpl$updateCart$2.f52236h = 7;
                                                objT = kotlinx.coroutines.flow.i.t(aVar.f52293a.clearInstamartCart(), cartRepositoryImpl$updateCart$2);
                                                if (objT != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                                    objT = Unit.f87273a;
                                                }
                                            }
                                        }
                                        break;
                                    } else {
                                        it2 = arrayListJ0.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                cartRepositoryImpl$updateCart$2.f52230a = iVar6;
                                                cartRepositoryImpl$updateCart$2.b = null;
                                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                                cartRepositoryImpl$updateCart$2.f52236h = 5;
                                                this.f52241f.k(null);
                                                if (Unit.f87273a != coroutineSingletons) {
                                                    iVar8 = iVar6;
                                                    cartRepositoryImpl$updateCart$2.f52230a = iVar8;
                                                    cartRepositoryImpl$updateCart$2.b = null;
                                                    cartRepositoryImpl$updateCart$2.f52231c = null;
                                                    cartRepositoryImpl$updateCart$2.f52232d = null;
                                                    cartRepositoryImpl$updateCart$2.f52236h = 6;
                                                    if (this.f52242g.emit(null, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                                                        iVar9 = iVar8;
                                                        cartRepositoryImpl$updateCart$2.f52230a = iVar9;
                                                        cartRepositoryImpl$updateCart$2.b = null;
                                                        cartRepositoryImpl$updateCart$2.f52231c = null;
                                                        cartRepositoryImpl$updateCart$2.f52232d = null;
                                                        cartRepositoryImpl$updateCart$2.f52236h = 7;
                                                        objT = kotlinx.coroutines.flow.i.t(aVar.f52293a.clearInstamartCart(), cartRepositoryImpl$updateCart$2);
                                                        if (objT != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                                            objT = Unit.f87273a;
                                                        }
                                                    }
                                                }
                                                break;
                                            } else if (!((l) it2.next()).b()) {
                                                in.swiggy.android.instamart_base.store.m mVarL2 = in.swiggy.android.discovery.viewmodels.l.L(iVar6.f52260a);
                                                PostCartSource postCartSource2 = PostCartSource.USER_INITIATED;
                                                cartRepositoryImpl$updateCart$2.f52230a = null;
                                                cartRepositoryImpl$updateCart$2.b = null;
                                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                                cartRepositoryImpl$updateCart$2.f52233e = this;
                                                cartRepositoryImpl$updateCart$2.f52236h = 8;
                                                objD = aVar.d(mVarL2, iVar6, jVar4, postCartSource2, map3, iVar7, cartRepositoryImpl$updateCart$2);
                                                if (objD != coroutineSingletons) {
                                                    cartRepositoryImpl$updateCart$2.f52230a = null;
                                                    cartRepositoryImpl$updateCart$2.b = null;
                                                    cartRepositoryImpl$updateCart$2.f52231c = null;
                                                    cartRepositoryImpl$updateCart$2.f52232d = null;
                                                    cartRepositoryImpl$updateCart$2.f52233e = null;
                                                    cartRepositoryImpl$updateCart$2.f52236h = 9;
                                                    objC = this.c((in.swiggy.android.imCart.data.network.g) objD, false, cartRepositoryImpl$updateCart$2);
                                                    if (objC == coroutineSingletons) {
                                                        return objC;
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
                return coroutineSingletons;
            case 1:
                in.swiggy.android.imCart.operations.i iVar11 = cartRepositoryImpl$updateCart$2.f52232d;
                map2 = cartRepositoryImpl$updateCart$2.f52231c;
                in.swiggy.koordinates.compass.core.dataModels.j jVar5 = cartRepositoryImpl$updateCart$2.b;
                i iVar12 = cartRepositoryImpl$updateCart$2.f52230a;
                kotlin.l.b(objD);
                jVar2 = jVar5;
                iVar3 = iVar11;
                iVar = iVar12;
                cartRepositoryImpl$updateCart$2.f52230a = iVar;
                cartRepositoryImpl$updateCart$2.b = jVar2;
                cartRepositoryImpl$updateCart$2.f52231c = map2;
                cartRepositoryImpl$updateCart$2.f52232d = iVar3;
                cartRepositoryImpl$updateCart$2.f52236h = 2;
                androidx.compose.ui.unit.a.s(aVar2.f52324a.f52325a, "im_offer_data");
                if (Unit.f87273a != coroutineSingletons) {
                    in.swiggy.android.imCart.operations.i iVar13 = iVar3;
                    iVar4 = iVar;
                    iVar5 = iVar13;
                    jVar3 = jVar2;
                    list = iVar4.b;
                    if (list instanceof Collection) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                in.swiggy.dls.im.componentkit.croutons.cart.a aVar5 = this.f52244i;
                                cartRepositoryImpl$updateCart$2.f52230a = iVar4;
                                cartRepositoryImpl$updateCart$2.b = jVar3;
                                cartRepositoryImpl$updateCart$2.f52231c = map2;
                                cartRepositoryImpl$updateCart$2.f52232d = iVar5;
                                cartRepositoryImpl$updateCart$2.f52236h = 3;
                                this.f52239d.k(aVar5);
                                if (Unit.f87273a != coroutineSingletons) {
                                }
                            } else if (!((l) it.next()).b()) {
                            }
                        }
                    } else {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                in.swiggy.dls.im.componentkit.croutons.cart.a aVar6 = this.f52244i;
                                cartRepositoryImpl$updateCart$2.f52230a = iVar4;
                                cartRepositoryImpl$updateCart$2.b = jVar3;
                                cartRepositoryImpl$updateCart$2.f52231c = map2;
                                cartRepositoryImpl$updateCart$2.f52232d = iVar5;
                                cartRepositoryImpl$updateCart$2.f52236h = 3;
                                this.f52239d.k(aVar6);
                                if (Unit.f87273a != coroutineSingletons) {
                                }
                            } else if (!((l) it.next()).b()) {
                            }
                        }
                    }
                    cartRepositoryImpl$updateCart$2.f52230a = iVar4;
                    cartRepositoryImpl$updateCart$2.b = jVar3;
                    cartRepositoryImpl$updateCart$2.f52231c = map2;
                    cartRepositoryImpl$updateCart$2.f52232d = iVar5;
                    cartRepositoryImpl$updateCart$2.f52236h = 4;
                    if (kotlinx.coroutines.n.l(500L, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                        iVar6 = iVar4;
                        jVar4 = jVar3;
                        iVar7 = iVar5;
                        map3 = map2;
                        if (iVar7 instanceof in.swiggy.android.imCart.operations.b) {
                            bVar = (in.swiggy.android.imCart.operations.b) iVar7;
                        } else {
                            bVar = null;
                        }
                        if (bVar != null) {
                            listA = bVar.a();
                        } else {
                            listA = EmptyList.f87280a;
                        }
                        arrayListJ0 = CollectionsKt.j0(listA, iVar6.b);
                        if (arrayListJ0.isEmpty()) {
                            cartRepositoryImpl$updateCart$2.f52230a = iVar6;
                            cartRepositoryImpl$updateCart$2.b = null;
                            cartRepositoryImpl$updateCart$2.f52231c = null;
                            cartRepositoryImpl$updateCart$2.f52232d = null;
                            cartRepositoryImpl$updateCart$2.f52236h = 5;
                            this.f52241f.k(null);
                            if (Unit.f87273a != coroutineSingletons) {
                                iVar8 = iVar6;
                                cartRepositoryImpl$updateCart$2.f52230a = iVar8;
                                cartRepositoryImpl$updateCart$2.b = null;
                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                cartRepositoryImpl$updateCart$2.f52236h = 6;
                                if (this.f52242g.emit(null, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                                    iVar9 = iVar8;
                                    cartRepositoryImpl$updateCart$2.f52230a = iVar9;
                                    cartRepositoryImpl$updateCart$2.b = null;
                                    cartRepositoryImpl$updateCart$2.f52231c = null;
                                    cartRepositoryImpl$updateCart$2.f52232d = null;
                                    cartRepositoryImpl$updateCart$2.f52236h = 7;
                                    objT = kotlinx.coroutines.flow.i.t(aVar.f52293a.clearInstamartCart(), cartRepositoryImpl$updateCart$2);
                                    if (objT != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                        objT = Unit.f87273a;
                                    }
                                }
                            }
                            break;
                        } else {
                            it2 = arrayListJ0.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    cartRepositoryImpl$updateCart$2.f52230a = iVar6;
                                    cartRepositoryImpl$updateCart$2.b = null;
                                    cartRepositoryImpl$updateCart$2.f52231c = null;
                                    cartRepositoryImpl$updateCart$2.f52232d = null;
                                    cartRepositoryImpl$updateCart$2.f52236h = 5;
                                    this.f52241f.k(null);
                                    if (Unit.f87273a != coroutineSingletons) {
                                        iVar8 = iVar6;
                                        cartRepositoryImpl$updateCart$2.f52230a = iVar8;
                                        cartRepositoryImpl$updateCart$2.b = null;
                                        cartRepositoryImpl$updateCart$2.f52231c = null;
                                        cartRepositoryImpl$updateCart$2.f52232d = null;
                                        cartRepositoryImpl$updateCart$2.f52236h = 6;
                                        if (this.f52242g.emit(null, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                                            iVar9 = iVar8;
                                            cartRepositoryImpl$updateCart$2.f52230a = iVar9;
                                            cartRepositoryImpl$updateCart$2.b = null;
                                            cartRepositoryImpl$updateCart$2.f52231c = null;
                                            cartRepositoryImpl$updateCart$2.f52232d = null;
                                            cartRepositoryImpl$updateCart$2.f52236h = 7;
                                            objT = kotlinx.coroutines.flow.i.t(aVar.f52293a.clearInstamartCart(), cartRepositoryImpl$updateCart$2);
                                            if (objT != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                                objT = Unit.f87273a;
                                            }
                                        }
                                    }
                                    break;
                                } else if (!((l) it2.next()).b()) {
                                    in.swiggy.android.instamart_base.store.m mVarL3 = in.swiggy.android.discovery.viewmodels.l.L(iVar6.f52260a);
                                    PostCartSource postCartSource3 = PostCartSource.USER_INITIATED;
                                    cartRepositoryImpl$updateCart$2.f52230a = null;
                                    cartRepositoryImpl$updateCart$2.b = null;
                                    cartRepositoryImpl$updateCart$2.f52231c = null;
                                    cartRepositoryImpl$updateCart$2.f52232d = null;
                                    cartRepositoryImpl$updateCart$2.f52233e = this;
                                    cartRepositoryImpl$updateCart$2.f52236h = 8;
                                    objD = aVar.d(mVarL3, iVar6, jVar4, postCartSource3, map3, iVar7, cartRepositoryImpl$updateCart$2);
                                    if (objD != coroutineSingletons) {
                                        cartRepositoryImpl$updateCart$2.f52230a = null;
                                        cartRepositoryImpl$updateCart$2.b = null;
                                        cartRepositoryImpl$updateCart$2.f52231c = null;
                                        cartRepositoryImpl$updateCart$2.f52232d = null;
                                        cartRepositoryImpl$updateCart$2.f52233e = null;
                                        cartRepositoryImpl$updateCart$2.f52236h = 9;
                                        objC = this.c((in.swiggy.android.imCart.data.network.g) objD, false, cartRepositoryImpl$updateCart$2);
                                        if (objC == coroutineSingletons) {
                                            return objC;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutineSingletons;
            case 2:
                iVar5 = cartRepositoryImpl$updateCart$2.f52232d;
                map2 = cartRepositoryImpl$updateCart$2.f52231c;
                jVar3 = cartRepositoryImpl$updateCart$2.b;
                iVar4 = cartRepositoryImpl$updateCart$2.f52230a;
                kotlin.l.b(objD);
                list = iVar4.b;
                if (list instanceof Collection) {
                    it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            in.swiggy.dls.im.componentkit.croutons.cart.a aVar7 = this.f52244i;
                            cartRepositoryImpl$updateCart$2.f52230a = iVar4;
                            cartRepositoryImpl$updateCart$2.b = jVar3;
                            cartRepositoryImpl$updateCart$2.f52231c = map2;
                            cartRepositoryImpl$updateCart$2.f52232d = iVar5;
                            cartRepositoryImpl$updateCart$2.f52236h = 3;
                            this.f52239d.k(aVar7);
                            if (Unit.f87273a != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        }
                        if (!((l) it.next()).b()) {
                        }
                    }
                } else {
                    it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            in.swiggy.dls.im.componentkit.croutons.cart.a aVar8 = this.f52244i;
                            cartRepositoryImpl$updateCart$2.f52230a = iVar4;
                            cartRepositoryImpl$updateCart$2.b = jVar3;
                            cartRepositoryImpl$updateCart$2.f52231c = map2;
                            cartRepositoryImpl$updateCart$2.f52232d = iVar5;
                            cartRepositoryImpl$updateCart$2.f52236h = 3;
                            this.f52239d.k(aVar8);
                            if (Unit.f87273a != coroutineSingletons) {
                            }
                            return coroutineSingletons;
                        }
                        if (!((l) it.next()).b()) {
                        }
                    }
                }
                cartRepositoryImpl$updateCart$2.f52230a = iVar4;
                cartRepositoryImpl$updateCart$2.b = jVar3;
                cartRepositoryImpl$updateCart$2.f52231c = map2;
                cartRepositoryImpl$updateCart$2.f52232d = iVar5;
                cartRepositoryImpl$updateCart$2.f52236h = 4;
                if (kotlinx.coroutines.n.l(500L, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                    iVar6 = iVar4;
                    jVar4 = jVar3;
                    iVar7 = iVar5;
                    map3 = map2;
                    if (iVar7 instanceof in.swiggy.android.imCart.operations.b) {
                        bVar = (in.swiggy.android.imCart.operations.b) iVar7;
                    } else {
                        bVar = null;
                    }
                    if (bVar != null) {
                        listA = bVar.a();
                    } else {
                        listA = EmptyList.f87280a;
                    }
                    arrayListJ0 = CollectionsKt.j0(listA, iVar6.b);
                    if (arrayListJ0.isEmpty()) {
                        cartRepositoryImpl$updateCart$2.f52230a = iVar6;
                        cartRepositoryImpl$updateCart$2.b = null;
                        cartRepositoryImpl$updateCart$2.f52231c = null;
                        cartRepositoryImpl$updateCart$2.f52232d = null;
                        cartRepositoryImpl$updateCart$2.f52236h = 5;
                        this.f52241f.k(null);
                        if (Unit.f87273a != coroutineSingletons) {
                            iVar8 = iVar6;
                            cartRepositoryImpl$updateCart$2.f52230a = iVar8;
                            cartRepositoryImpl$updateCart$2.b = null;
                            cartRepositoryImpl$updateCart$2.f52231c = null;
                            cartRepositoryImpl$updateCart$2.f52232d = null;
                            cartRepositoryImpl$updateCart$2.f52236h = 6;
                            if (this.f52242g.emit(null, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                                iVar9 = iVar8;
                                cartRepositoryImpl$updateCart$2.f52230a = iVar9;
                                cartRepositoryImpl$updateCart$2.b = null;
                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                cartRepositoryImpl$updateCart$2.f52236h = 7;
                                objT = kotlinx.coroutines.flow.i.t(aVar.f52293a.clearInstamartCart(), cartRepositoryImpl$updateCart$2);
                                if (objT != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                    objT = Unit.f87273a;
                                }
                            }
                        }
                        break;
                    } else {
                        it2 = arrayListJ0.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                cartRepositoryImpl$updateCart$2.f52230a = iVar6;
                                cartRepositoryImpl$updateCart$2.b = null;
                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                cartRepositoryImpl$updateCart$2.f52236h = 5;
                                this.f52241f.k(null);
                                if (Unit.f87273a != coroutineSingletons) {
                                    iVar8 = iVar6;
                                    cartRepositoryImpl$updateCart$2.f52230a = iVar8;
                                    cartRepositoryImpl$updateCart$2.b = null;
                                    cartRepositoryImpl$updateCart$2.f52231c = null;
                                    cartRepositoryImpl$updateCart$2.f52232d = null;
                                    cartRepositoryImpl$updateCart$2.f52236h = 6;
                                    if (this.f52242g.emit(null, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                                        iVar9 = iVar8;
                                        cartRepositoryImpl$updateCart$2.f52230a = iVar9;
                                        cartRepositoryImpl$updateCart$2.b = null;
                                        cartRepositoryImpl$updateCart$2.f52231c = null;
                                        cartRepositoryImpl$updateCart$2.f52232d = null;
                                        cartRepositoryImpl$updateCart$2.f52236h = 7;
                                        objT = kotlinx.coroutines.flow.i.t(aVar.f52293a.clearInstamartCart(), cartRepositoryImpl$updateCart$2);
                                        if (objT != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                            objT = Unit.f87273a;
                                        }
                                    }
                                }
                                break;
                            } else if (!((l) it2.next()).b()) {
                                in.swiggy.android.instamart_base.store.m mVarL4 = in.swiggy.android.discovery.viewmodels.l.L(iVar6.f52260a);
                                PostCartSource postCartSource4 = PostCartSource.USER_INITIATED;
                                cartRepositoryImpl$updateCart$2.f52230a = null;
                                cartRepositoryImpl$updateCart$2.b = null;
                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                cartRepositoryImpl$updateCart$2.f52233e = this;
                                cartRepositoryImpl$updateCart$2.f52236h = 8;
                                objD = aVar.d(mVarL4, iVar6, jVar4, postCartSource4, map3, iVar7, cartRepositoryImpl$updateCart$2);
                                if (objD != coroutineSingletons) {
                                    cartRepositoryImpl$updateCart$2.f52230a = null;
                                    cartRepositoryImpl$updateCart$2.b = null;
                                    cartRepositoryImpl$updateCart$2.f52231c = null;
                                    cartRepositoryImpl$updateCart$2.f52232d = null;
                                    cartRepositoryImpl$updateCart$2.f52233e = null;
                                    cartRepositoryImpl$updateCart$2.f52236h = 9;
                                    objC = this.c((in.swiggy.android.imCart.data.network.g) objD, false, cartRepositoryImpl$updateCart$2);
                                    if (objC == coroutineSingletons) {
                                        return objC;
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutineSingletons;
            case 3:
                iVar5 = cartRepositoryImpl$updateCart$2.f52232d;
                map2 = cartRepositoryImpl$updateCart$2.f52231c;
                jVar3 = cartRepositoryImpl$updateCart$2.b;
                iVar4 = cartRepositoryImpl$updateCart$2.f52230a;
                kotlin.l.b(objD);
                cartRepositoryImpl$updateCart$2.f52230a = iVar4;
                cartRepositoryImpl$updateCart$2.b = jVar3;
                cartRepositoryImpl$updateCart$2.f52231c = map2;
                cartRepositoryImpl$updateCart$2.f52232d = iVar5;
                cartRepositoryImpl$updateCart$2.f52236h = 4;
                if (kotlinx.coroutines.n.l(500L, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                    iVar6 = iVar4;
                    jVar4 = jVar3;
                    iVar7 = iVar5;
                    map3 = map2;
                    if (iVar7 instanceof in.swiggy.android.imCart.operations.b) {
                        bVar = (in.swiggy.android.imCart.operations.b) iVar7;
                    } else {
                        bVar = null;
                    }
                    if (bVar != null) {
                        listA = bVar.a();
                    } else {
                        listA = EmptyList.f87280a;
                    }
                    arrayListJ0 = CollectionsKt.j0(listA, iVar6.b);
                    if (arrayListJ0.isEmpty()) {
                        cartRepositoryImpl$updateCart$2.f52230a = iVar6;
                        cartRepositoryImpl$updateCart$2.b = null;
                        cartRepositoryImpl$updateCart$2.f52231c = null;
                        cartRepositoryImpl$updateCart$2.f52232d = null;
                        cartRepositoryImpl$updateCart$2.f52236h = 5;
                        this.f52241f.k(null);
                        if (Unit.f87273a != coroutineSingletons) {
                            iVar8 = iVar6;
                            cartRepositoryImpl$updateCart$2.f52230a = iVar8;
                            cartRepositoryImpl$updateCart$2.b = null;
                            cartRepositoryImpl$updateCart$2.f52231c = null;
                            cartRepositoryImpl$updateCart$2.f52232d = null;
                            cartRepositoryImpl$updateCart$2.f52236h = 6;
                            if (this.f52242g.emit(null, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                                iVar9 = iVar8;
                                cartRepositoryImpl$updateCart$2.f52230a = iVar9;
                                cartRepositoryImpl$updateCart$2.b = null;
                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                cartRepositoryImpl$updateCart$2.f52236h = 7;
                                objT = kotlinx.coroutines.flow.i.t(aVar.f52293a.clearInstamartCart(), cartRepositoryImpl$updateCart$2);
                                if (objT != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                    objT = Unit.f87273a;
                                }
                            }
                        }
                        break;
                    } else {
                        it2 = arrayListJ0.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                cartRepositoryImpl$updateCart$2.f52230a = iVar6;
                                cartRepositoryImpl$updateCart$2.b = null;
                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                cartRepositoryImpl$updateCart$2.f52236h = 5;
                                this.f52241f.k(null);
                                if (Unit.f87273a != coroutineSingletons) {
                                    iVar8 = iVar6;
                                    cartRepositoryImpl$updateCart$2.f52230a = iVar8;
                                    cartRepositoryImpl$updateCart$2.b = null;
                                    cartRepositoryImpl$updateCart$2.f52231c = null;
                                    cartRepositoryImpl$updateCart$2.f52232d = null;
                                    cartRepositoryImpl$updateCart$2.f52236h = 6;
                                    if (this.f52242g.emit(null, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                                        iVar9 = iVar8;
                                        cartRepositoryImpl$updateCart$2.f52230a = iVar9;
                                        cartRepositoryImpl$updateCart$2.b = null;
                                        cartRepositoryImpl$updateCart$2.f52231c = null;
                                        cartRepositoryImpl$updateCart$2.f52232d = null;
                                        cartRepositoryImpl$updateCart$2.f52236h = 7;
                                        objT = kotlinx.coroutines.flow.i.t(aVar.f52293a.clearInstamartCart(), cartRepositoryImpl$updateCart$2);
                                        if (objT != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                            objT = Unit.f87273a;
                                        }
                                    }
                                }
                                break;
                            } else if (!((l) it2.next()).b()) {
                                in.swiggy.android.instamart_base.store.m mVarL5 = in.swiggy.android.discovery.viewmodels.l.L(iVar6.f52260a);
                                PostCartSource postCartSource5 = PostCartSource.USER_INITIATED;
                                cartRepositoryImpl$updateCart$2.f52230a = null;
                                cartRepositoryImpl$updateCart$2.b = null;
                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                cartRepositoryImpl$updateCart$2.f52233e = this;
                                cartRepositoryImpl$updateCart$2.f52236h = 8;
                                objD = aVar.d(mVarL5, iVar6, jVar4, postCartSource5, map3, iVar7, cartRepositoryImpl$updateCart$2);
                                if (objD != coroutineSingletons) {
                                    cartRepositoryImpl$updateCart$2.f52230a = null;
                                    cartRepositoryImpl$updateCart$2.b = null;
                                    cartRepositoryImpl$updateCart$2.f52231c = null;
                                    cartRepositoryImpl$updateCart$2.f52232d = null;
                                    cartRepositoryImpl$updateCart$2.f52233e = null;
                                    cartRepositoryImpl$updateCart$2.f52236h = 9;
                                    objC = this.c((in.swiggy.android.imCart.data.network.g) objD, false, cartRepositoryImpl$updateCart$2);
                                    if (objC == coroutineSingletons) {
                                        return objC;
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutineSingletons;
            case 4:
                iVar5 = cartRepositoryImpl$updateCart$2.f52232d;
                map2 = cartRepositoryImpl$updateCart$2.f52231c;
                jVar3 = cartRepositoryImpl$updateCart$2.b;
                iVar4 = cartRepositoryImpl$updateCart$2.f52230a;
                kotlin.l.b(objD);
                iVar6 = iVar4;
                jVar4 = jVar3;
                iVar7 = iVar5;
                map3 = map2;
                if (iVar7 instanceof in.swiggy.android.imCart.operations.b) {
                    bVar = (in.swiggy.android.imCart.operations.b) iVar7;
                } else {
                    bVar = null;
                }
                if (bVar != null) {
                    listA = bVar.a();
                } else {
                    listA = EmptyList.f87280a;
                }
                arrayListJ0 = CollectionsKt.j0(listA, iVar6.b);
                if (arrayListJ0.isEmpty()) {
                    cartRepositoryImpl$updateCart$2.f52230a = iVar6;
                    cartRepositoryImpl$updateCart$2.b = null;
                    cartRepositoryImpl$updateCart$2.f52231c = null;
                    cartRepositoryImpl$updateCart$2.f52232d = null;
                    cartRepositoryImpl$updateCart$2.f52236h = 5;
                    this.f52241f.k(null);
                    if (Unit.f87273a != coroutineSingletons) {
                        iVar8 = iVar6;
                        cartRepositoryImpl$updateCart$2.f52230a = iVar8;
                        cartRepositoryImpl$updateCart$2.b = null;
                        cartRepositoryImpl$updateCart$2.f52231c = null;
                        cartRepositoryImpl$updateCart$2.f52232d = null;
                        cartRepositoryImpl$updateCart$2.f52236h = 6;
                        if (this.f52242g.emit(null, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                            iVar9 = iVar8;
                            cartRepositoryImpl$updateCart$2.f52230a = iVar9;
                            cartRepositoryImpl$updateCart$2.b = null;
                            cartRepositoryImpl$updateCart$2.f52231c = null;
                            cartRepositoryImpl$updateCart$2.f52232d = null;
                            cartRepositoryImpl$updateCart$2.f52236h = 7;
                            objT = kotlinx.coroutines.flow.i.t(aVar.f52293a.clearInstamartCart(), cartRepositoryImpl$updateCart$2);
                            if (objT != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                objT = Unit.f87273a;
                            }
                        }
                    }
                    break;
                } else {
                    it2 = arrayListJ0.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            cartRepositoryImpl$updateCart$2.f52230a = iVar6;
                            cartRepositoryImpl$updateCart$2.b = null;
                            cartRepositoryImpl$updateCart$2.f52231c = null;
                            cartRepositoryImpl$updateCart$2.f52232d = null;
                            cartRepositoryImpl$updateCart$2.f52236h = 5;
                            this.f52241f.k(null);
                            if (Unit.f87273a != coroutineSingletons) {
                                iVar8 = iVar6;
                                cartRepositoryImpl$updateCart$2.f52230a = iVar8;
                                cartRepositoryImpl$updateCart$2.b = null;
                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                cartRepositoryImpl$updateCart$2.f52236h = 6;
                                if (this.f52242g.emit(null, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                                    iVar9 = iVar8;
                                    cartRepositoryImpl$updateCart$2.f52230a = iVar9;
                                    cartRepositoryImpl$updateCart$2.b = null;
                                    cartRepositoryImpl$updateCart$2.f52231c = null;
                                    cartRepositoryImpl$updateCart$2.f52232d = null;
                                    cartRepositoryImpl$updateCart$2.f52236h = 7;
                                    objT = kotlinx.coroutines.flow.i.t(aVar.f52293a.clearInstamartCart(), cartRepositoryImpl$updateCart$2);
                                    if (objT != CoroutineSingletons.COROUTINE_SUSPENDED) {
                                        objT = Unit.f87273a;
                                    }
                                }
                            }
                            break;
                        } else if (!((l) it2.next()).b()) {
                            in.swiggy.android.instamart_base.store.m mVarL6 = in.swiggy.android.discovery.viewmodels.l.L(iVar6.f52260a);
                            PostCartSource postCartSource6 = PostCartSource.USER_INITIATED;
                            cartRepositoryImpl$updateCart$2.f52230a = null;
                            cartRepositoryImpl$updateCart$2.b = null;
                            cartRepositoryImpl$updateCart$2.f52231c = null;
                            cartRepositoryImpl$updateCart$2.f52232d = null;
                            cartRepositoryImpl$updateCart$2.f52233e = this;
                            cartRepositoryImpl$updateCart$2.f52236h = 8;
                            objD = aVar.d(mVarL6, iVar6, jVar4, postCartSource6, map3, iVar7, cartRepositoryImpl$updateCart$2);
                            if (objD != coroutineSingletons) {
                                cartRepositoryImpl$updateCart$2.f52230a = null;
                                cartRepositoryImpl$updateCart$2.b = null;
                                cartRepositoryImpl$updateCart$2.f52231c = null;
                                cartRepositoryImpl$updateCart$2.f52232d = null;
                                cartRepositoryImpl$updateCart$2.f52233e = null;
                                cartRepositoryImpl$updateCart$2.f52236h = 9;
                                objC = this.c((in.swiggy.android.imCart.data.network.g) objD, false, cartRepositoryImpl$updateCart$2);
                                if (objC == coroutineSingletons) {
                                    return objC;
                                }
                            }
                        }
                    }
                }
                return coroutineSingletons;
            case 5:
                iVar8 = cartRepositoryImpl$updateCart$2.f52230a;
                kotlin.l.b(objD);
                cartRepositoryImpl$updateCart$2.f52230a = iVar8;
                cartRepositoryImpl$updateCart$2.b = null;
                cartRepositoryImpl$updateCart$2.f52231c = null;
                cartRepositoryImpl$updateCart$2.f52232d = null;
                cartRepositoryImpl$updateCart$2.f52236h = 6;
                if (this.f52242g.emit(null, cartRepositoryImpl$updateCart$2) != coroutineSingletons) {
                    iVar9 = iVar8;
                    cartRepositoryImpl$updateCart$2.f52230a = iVar9;
                    cartRepositoryImpl$updateCart$2.b = null;
                    cartRepositoryImpl$updateCart$2.f52231c = null;
                    cartRepositoryImpl$updateCart$2.f52232d = null;
                    cartRepositoryImpl$updateCart$2.f52236h = 7;
                    objT = kotlinx.coroutines.flow.i.t(aVar.f52293a.clearInstamartCart(), cartRepositoryImpl$updateCart$2);
                    if (objT != CoroutineSingletons.COROUTINE_SUSPENDED) {
                        objT = Unit.f87273a;
                    }
                    break;
                }
                return coroutineSingletons;
            case 6:
                iVar9 = cartRepositoryImpl$updateCart$2.f52230a;
                kotlin.l.b(objD);
                cartRepositoryImpl$updateCart$2.f52230a = iVar9;
                cartRepositoryImpl$updateCart$2.b = null;
                cartRepositoryImpl$updateCart$2.f52231c = null;
                cartRepositoryImpl$updateCart$2.f52232d = null;
                cartRepositoryImpl$updateCart$2.f52236h = 7;
                objT = kotlinx.coroutines.flow.i.t(aVar.f52293a.clearInstamartCart(), cartRepositoryImpl$updateCart$2);
                if (objT != CoroutineSingletons.COROUTINE_SUSPENDED) {
                    objT = Unit.f87273a;
                }
                break;
            case 7:
                iVar9 = cartRepositoryImpl$updateCart$2.f52230a;
                kotlin.l.b(objD);
                EmptyList emptyList = EmptyList.f87280a;
                String str = iVar9.f52265g;
                if (str == null) {
                    str = "INSTANT";
                }
                return new e(emptyList, false, null, null, str, iVar9.f52262d, iVar9.f52261c, iVar9.f52271m, null, null, CartSyncSource.ClearCart, 776);
            case 8:
                this = cartRepositoryImpl$updateCart$2.f52233e;
                kotlin.l.b(objD);
                cartRepositoryImpl$updateCart$2.f52230a = null;
                cartRepositoryImpl$updateCart$2.b = null;
                cartRepositoryImpl$updateCart$2.f52231c = null;
                cartRepositoryImpl$updateCart$2.f52232d = null;
                cartRepositoryImpl$updateCart$2.f52233e = null;
                cartRepositoryImpl$updateCart$2.f52236h = 9;
                objC = this.c((in.swiggy.android.imCart.data.network.g) objD, false, cartRepositoryImpl$updateCart$2);
                if (objC == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return objC;
            case 9:
                kotlin.l.b(objD);
                return objD;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
