package in.swiggy.android.docart.cart;

import defpackage.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.dodigitalmenu.viewmodel.s;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DigitalMenuCartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.DineoutMenuCartData;
import in.swiggy.android.swiggylynx.plugin.dinersCart.cartData.Instructions;
import in.swiggy.android.swiggylynx.plugin.dinersCart.g;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItem;
import in.swiggy.android.swiggylynx.plugin.dinersCart.payLoad.CartItemMeta;
import in.swiggy.android.tejas.r;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.l;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.docart.cart.DineoutCartService$saveToDinersCartStorage$1", f = "DineoutCartService.kt", l = {557, r.ERROR_CODE_INTERNAL, 530}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class DineoutCartService$saveToDinersCartStorage$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.sync.a f45485a;
    public d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.repositories.cart.interfaces.cart.b f45486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f45487d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f45488e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f45489f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f45490g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DineoutCartService$saveToDinersCartStorage$1(d dVar, kotlin.coroutines.d dVar2) {
        super(2, dVar2);
        this.f45490g = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new DineoutCartService$saveToDinersCartStorage$1(this.f45490g, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DineoutCartService$saveToDinersCartStorage$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00af A[Catch: all -> 0x007f, Exception -> 0x0083, TryCatch #5 {Exception -> 0x0083, all -> 0x007f, blocks: (B:42:0x00ab, B:44:0x00af, B:47:0x00b5, B:49:0x00bb, B:52:0x00cc, B:53:0x00d5, B:55:0x00db, B:57:0x00ed, B:59:0x00f1, B:62:0x00f7, B:63:0x00fb, B:64:0x0116, B:66:0x011c, B:68:0x0164, B:70:0x016a, B:71:0x0175, B:73:0x017b, B:74:0x0187, B:76:0x018d, B:77:0x0194, B:56:0x00ea, B:28:0x0074, B:30:0x007a, B:37:0x008b, B:38:0x008f), top: B:94:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ea A[Catch: all -> 0x007f, Exception -> 0x0083, TryCatch #5 {Exception -> 0x0083, all -> 0x007f, blocks: (B:42:0x00ab, B:44:0x00af, B:47:0x00b5, B:49:0x00bb, B:52:0x00cc, B:53:0x00d5, B:55:0x00db, B:57:0x00ed, B:59:0x00f1, B:62:0x00f7, B:63:0x00fb, B:64:0x0116, B:66:0x011c, B:68:0x0164, B:70:0x016a, B:71:0x0175, B:73:0x017b, B:74:0x0187, B:76:0x018d, B:77:0x0194, B:56:0x00ea, B:28:0x0074, B:30:0x007a, B:37:0x008b, B:38:0x008f), top: B:94:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00f1 A[Catch: all -> 0x007f, Exception -> 0x0083, TryCatch #5 {Exception -> 0x0083, all -> 0x007f, blocks: (B:42:0x00ab, B:44:0x00af, B:47:0x00b5, B:49:0x00bb, B:52:0x00cc, B:53:0x00d5, B:55:0x00db, B:57:0x00ed, B:59:0x00f1, B:62:0x00f7, B:63:0x00fb, B:64:0x0116, B:66:0x011c, B:68:0x0164, B:70:0x016a, B:71:0x0175, B:73:0x017b, B:74:0x0187, B:76:0x018d, B:77:0x0194, B:56:0x00ea, B:28:0x0074, B:30:0x007a, B:37:0x008b, B:38:0x008f), top: B:94:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f7 A[Catch: all -> 0x007f, Exception -> 0x0083, TryCatch #5 {Exception -> 0x0083, all -> 0x007f, blocks: (B:42:0x00ab, B:44:0x00af, B:47:0x00b5, B:49:0x00bb, B:52:0x00cc, B:53:0x00d5, B:55:0x00db, B:57:0x00ed, B:59:0x00f1, B:62:0x00f7, B:63:0x00fb, B:64:0x0116, B:66:0x011c, B:68:0x0164, B:70:0x016a, B:71:0x0175, B:73:0x017b, B:74:0x0187, B:76:0x018d, B:77:0x0194, B:56:0x00ea, B:28:0x0074, B:30:0x007a, B:37:0x008b, B:38:0x008f), top: B:94:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb A[Catch: all -> 0x007f, Exception -> 0x0083, TryCatch #5 {Exception -> 0x0083, all -> 0x007f, blocks: (B:42:0x00ab, B:44:0x00af, B:47:0x00b5, B:49:0x00bb, B:52:0x00cc, B:53:0x00d5, B:55:0x00db, B:57:0x00ed, B:59:0x00f1, B:62:0x00f7, B:63:0x00fb, B:64:0x0116, B:66:0x011c, B:68:0x0164, B:70:0x016a, B:71:0x0175, B:73:0x017b, B:74:0x0187, B:76:0x018d, B:77:0x0194, B:56:0x00ea, B:28:0x0074, B:30:0x007a, B:37:0x008b, B:38:0x008f), top: B:94:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x011c A[Catch: all -> 0x007f, Exception -> 0x0083, LOOP:1: B:64:0x0116->B:66:0x011c, LOOP_END, TryCatch #5 {Exception -> 0x0083, all -> 0x007f, blocks: (B:42:0x00ab, B:44:0x00af, B:47:0x00b5, B:49:0x00bb, B:52:0x00cc, B:53:0x00d5, B:55:0x00db, B:57:0x00ed, B:59:0x00f1, B:62:0x00f7, B:63:0x00fb, B:64:0x0116, B:66:0x011c, B:68:0x0164, B:70:0x016a, B:71:0x0175, B:73:0x017b, B:74:0x0187, B:76:0x018d, B:77:0x0194, B:56:0x00ea, B:28:0x0074, B:30:0x007a, B:37:0x008b, B:38:0x008f), top: B:94:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0164 A[Catch: all -> 0x007f, Exception -> 0x0083, TryCatch #5 {Exception -> 0x0083, all -> 0x007f, blocks: (B:42:0x00ab, B:44:0x00af, B:47:0x00b5, B:49:0x00bb, B:52:0x00cc, B:53:0x00d5, B:55:0x00db, B:57:0x00ed, B:59:0x00f1, B:62:0x00f7, B:63:0x00fb, B:64:0x0116, B:66:0x011c, B:68:0x0164, B:70:0x016a, B:71:0x0175, B:73:0x017b, B:74:0x0187, B:76:0x018d, B:77:0x0194, B:56:0x00ea, B:28:0x0074, B:30:0x007a, B:37:0x008b, B:38:0x008f), top: B:94:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0169  */
    /* JADX WARN: Code duplicated, block: B:73:0x017b A[Catch: all -> 0x007f, Exception -> 0x0083, LOOP:2: B:71:0x0175->B:73:0x017b, LOOP_END, TryCatch #5 {Exception -> 0x0083, all -> 0x007f, blocks: (B:42:0x00ab, B:44:0x00af, B:47:0x00b5, B:49:0x00bb, B:52:0x00cc, B:53:0x00d5, B:55:0x00db, B:57:0x00ed, B:59:0x00f1, B:62:0x00f7, B:63:0x00fb, B:64:0x0116, B:66:0x011c, B:68:0x0164, B:70:0x016a, B:71:0x0175, B:73:0x017b, B:74:0x0187, B:76:0x018d, B:77:0x0194, B:56:0x00ea, B:28:0x0074, B:30:0x007a, B:37:0x008b, B:38:0x008f), top: B:94:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x018d A[Catch: all -> 0x007f, Exception -> 0x0083, TryCatch #5 {Exception -> 0x0083, all -> 0x007f, blocks: (B:42:0x00ab, B:44:0x00af, B:47:0x00b5, B:49:0x00bb, B:52:0x00cc, B:53:0x00d5, B:55:0x00db, B:57:0x00ed, B:59:0x00f1, B:62:0x00f7, B:63:0x00fb, B:64:0x0116, B:66:0x011c, B:68:0x0164, B:70:0x016a, B:71:0x0175, B:73:0x017b, B:74:0x0187, B:76:0x018d, B:77:0x0194, B:56:0x00ea, B:28:0x0074, B:30:0x007a, B:37:0x008b, B:38:0x008f), top: B:94:0x0074 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x01ae  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v4 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        d dVar;
        kotlinx.coroutines.sync.a aVar;
        int i2;
        d dVar2;
        kotlinx.coroutines.sync.a aVar2;
        Object objB;
        in.swiggy.android.repositories.cart.interfaces.cart.b bVar;
        int i3;
        DineoutMenuCartData dineoutMenuCartData;
        a aVar3;
        LinkedHashMap linkedHashMap;
        String specialInstructions;
        Iterator it;
        int quantity;
        s sVar;
        boolean z;
        List<DigitalMenuCartItem> cartItems;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r2 = this.f45489f;
        try {
            try {
                if (r2 == 0) {
                    l.b(obj);
                    dVar = this.f45490g;
                    aVar = dVar.f45506j;
                    this.f45485a = aVar;
                    this.b = dVar;
                    this.f45487d = 0;
                    this.f45489f = 1;
                    if (aVar.a(this) != coroutineSingletons) {
                        i2 = 0;
                    }
                    return coroutineSingletons;
                }
                if (r2 != 1) {
                    if (r2 != 2) {
                        if (r2 != 3) {
                            e.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        dVar2 = this.b;
                        aVar2 = this.f45485a;
                        try {
                            l.b(obj);
                            z = false;
                            dVar2.f45507k = z;
                        } catch (Exception e2) {
                            e = e2;
                            w.l("DineoutCartOpsWrapper", e);
                            dVar2.f45507k = false;
                        }
                        aVar = aVar2;
                        aVar.e(null);
                        return Unit.f87273a;
                    }
                    int i4 = this.f45488e;
                    int i5 = this.f45487d;
                    in.swiggy.android.repositories.cart.interfaces.cart.b bVar2 = this.f45486c;
                    d dVar3 = this.b;
                    kotlinx.coroutines.sync.a aVar4 = this.f45485a;
                    try {
                        l.b(obj);
                        bVar = bVar2;
                        i3 = i4;
                        dVar = dVar3;
                        aVar = aVar4;
                        i2 = i5;
                        objB = obj;
                        if (objB instanceof DineoutMenuCartData) {
                            dineoutMenuCartData = (DineoutMenuCartData) objB;
                        } else {
                            dineoutMenuCartData = null;
                        }
                        if (dineoutMenuCartData != null || (cartItems = dineoutMenuCartData.getCartItems()) == null) {
                            p0.c();
                        } else {
                            List<DigitalMenuCartItem> list = cartItems;
                            int iA = o0.a(b0.q(list, 10));
                            if (iA < 16) {
                                iA = 16;
                            }
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA);
                            for (Object obj2 : list) {
                                linkedHashMap2.put(((DigitalMenuCartItem) obj2).getMenuItemId(), obj2);
                            }
                        }
                        if (bVar instanceof a) {
                            aVar3 = (a) bVar;
                        } else {
                            aVar3 = null;
                        }
                        if (aVar3 != null) {
                            Collection collectionValues = aVar3.f45493a.values();
                            collectionValues.getClass();
                            List<DigitalMenuCartItem> listE0 = CollectionsKt.E0(collectionValues);
                            linkedHashMap = new LinkedHashMap();
                            for (DigitalMenuCartItem digitalMenuCartItem : listE0) {
                                linkedHashMap.put(digitalMenuCartItem.getMenuItemId(), new CartItem((String) null, digitalMenuCartItem.getMenuItemId(), (CartItemMeta) null, new Integer(digitalMenuCartItem.getQuantity()), (Integer) null, (Integer) null, Boolean.FALSE, (String) null, (String) null, (String) null, (List) null, (List) null, (Instructions) null, (String) null, (Integer) null, (Double) null, (String) null, 130997, (DefaultConstructorMarker) null));
                            }
                            if (dineoutMenuCartData != null) {
                                specialInstructions = dineoutMenuCartData.getSpecialInstructions();
                            } else {
                                specialInstructions = null;
                            }
                            DineoutMenuCartData dineoutMenuCartDataA = d.a(dVar, linkedHashMap, listE0, specialInstructions);
                            it = listE0.iterator();
                            quantity = 0;
                            while (it.hasNext()) {
                                quantity += ((DigitalMenuCartItem) it.next()).getQuantity();
                            }
                            sVar = dVar.f45504h.f46448e;
                            if (sVar != null) {
                                sVar.invoke(Integer.valueOf(quantity));
                            }
                            g gVar = dVar.f45498a;
                            String str = dVar.b;
                            this.f45485a = aVar;
                            this.b = dVar;
                            this.f45486c = null;
                            this.f45487d = i2;
                            this.f45488e = i3;
                            this.f45489f = 3;
                            ((in.swiggy.android.docart.persistance.a) gVar).d(str, dineoutMenuCartDataA);
                            if (Unit.f87273a != coroutineSingletons) {
                                dVar2 = dVar;
                                aVar2 = aVar;
                                z = false;
                                dVar2.f45507k = z;
                                aVar = aVar2;
                            }
                            return coroutineSingletons;
                        }
                        dVar.f45507k = false;
                    } catch (Exception e3) {
                        e = e3;
                        dVar2 = dVar3;
                        aVar2 = aVar4;
                        w.l("DineoutCartOpsWrapper", e);
                        dVar2.f45507k = false;
                    } catch (Throwable th) {
                        th = th;
                        r2 = aVar4;
                        r2.e(null);
                        throw th;
                    }
                    aVar.e(null);
                    return Unit.f87273a;
                }
                int i6 = this.f45487d;
                d dVar4 = this.b;
                kotlinx.coroutines.sync.a aVar5 = this.f45485a;
                l.b(obj);
                i2 = i6;
                dVar = dVar4;
                aVar = aVar5;
                dVar.f45507k = true;
                ICartService iCartService = dVar.f45502f;
                in.swiggy.android.repositories.cart.interfaces.cart.b dineoutCart = iCartService != null ? iCartService.getDineoutCart() : null;
                if (dineoutCart != null) {
                    g gVar2 = dVar.f45498a;
                    String str2 = dVar.b;
                    this.f45485a = aVar;
                    this.b = dVar;
                    this.f45486c = dineoutCart;
                    this.f45487d = i2;
                    this.f45488e = 0;
                    this.f45489f = 2;
                    objB = ((in.swiggy.android.docart.persistance.a) gVar2).b(str2);
                    if (objB != coroutineSingletons) {
                        bVar = dineoutCart;
                        i3 = 0;
                        if (objB instanceof DineoutMenuCartData) {
                            dineoutMenuCartData = (DineoutMenuCartData) objB;
                        } else {
                            dineoutMenuCartData = null;
                        }
                        if (dineoutMenuCartData != null) {
                            p0.c();
                        } else {
                            p0.c();
                        }
                        if (bVar instanceof a) {
                            aVar3 = (a) bVar;
                        } else {
                            aVar3 = null;
                        }
                        if (aVar3 != null) {
                            dVar.f45507k = false;
                        } else {
                            Collection collectionValues2 = aVar3.f45493a.values();
                            collectionValues2.getClass();
                            List<DigitalMenuCartItem> listE1 = CollectionsKt.E0(collectionValues2);
                            linkedHashMap = new LinkedHashMap();
                            while (r12.hasNext()) {
                                linkedHashMap.put(digitalMenuCartItem.getMenuItemId(), new CartItem((String) null, digitalMenuCartItem.getMenuItemId(), (CartItemMeta) null, new Integer(digitalMenuCartItem.getQuantity()), (Integer) null, (Integer) null, Boolean.FALSE, (String) null, (String) null, (String) null, (List) null, (List) null, (Instructions) null, (String) null, (Integer) null, (Double) null, (String) null, 130997, (DefaultConstructorMarker) null));
                            }
                            if (dineoutMenuCartData != null) {
                                specialInstructions = dineoutMenuCartData.getSpecialInstructions();
                            } else {
                                specialInstructions = null;
                            }
                            DineoutMenuCartData dineoutMenuCartDataA2 = d.a(dVar, linkedHashMap, listE1, specialInstructions);
                            it = listE1.iterator();
                            quantity = 0;
                            while (it.hasNext()) {
                                quantity += ((DigitalMenuCartItem) it.next()).getQuantity();
                            }
                            sVar = dVar.f45504h.f46448e;
                            if (sVar != null) {
                                sVar.invoke(Integer.valueOf(quantity));
                            }
                            g gVar3 = dVar.f45498a;
                            String str3 = dVar.b;
                            this.f45485a = aVar;
                            this.b = dVar;
                            this.f45486c = null;
                            this.f45487d = i2;
                            this.f45488e = i3;
                            this.f45489f = 3;
                            ((in.swiggy.android.docart.persistance.a) gVar3).d(str3, dineoutMenuCartDataA2);
                            if (Unit.f87273a != coroutineSingletons) {
                                dVar2 = dVar;
                                aVar2 = aVar;
                                z = false;
                                dVar2.f45507k = z;
                                aVar = aVar2;
                            }
                        }
                    }
                    return coroutineSingletons;
                }
                dVar.f45507k = false;
            } catch (Exception e4) {
                e = e4;
                dVar2 = dVar;
                aVar2 = aVar;
                w.l("DineoutCartOpsWrapper", e);
                dVar2.f45507k = false;
            } catch (Throwable th2) {
                th = th2;
                r2 = aVar;
                r2.e(null);
                throw th;
            }
            aVar.e(null);
            return Unit.f87273a;
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
