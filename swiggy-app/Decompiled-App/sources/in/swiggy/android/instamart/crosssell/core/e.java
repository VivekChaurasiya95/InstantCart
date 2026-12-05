package in.swiggy.android.instamart.crosssell.core;

import androidx.camera.core.imagecapture.k;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart.config.s;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.h;
import in.swiggy.android.tejas.im.crossitems.data.CrossSellItemsEntity;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.a0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.n;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f53497a;
    public final y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f53498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f53499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.im.cross.sell.compose.factory.b f53500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f53501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j0 f53502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d0 f53503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f53504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.widget.instamart.item.kit.interfaces.c f53505j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u1 f53506k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.widget.instamart.item.kit.interfaces.c f53507l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f53508m;
    public final Lazy n;

    public e(k kVar, y yVar, in.swiggy.android.instamart.repository.k kVar2, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.widget.im.cross.sell.compose.factory.b bVar2, String str) {
        yVar.getClass();
        kVar2.getClass();
        bVar.getClass();
        bVar2.getClass();
        str.getClass();
        this.f53497a = kVar;
        this.b = yVar;
        this.f53498c = kVar2;
        this.f53499d = bVar;
        this.f53500e = bVar2;
        this.f53501f = str;
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.f53502g = j0VarB;
        this.f53503h = i.c(j0VarB);
        this.n = LazyKt.lazy(new s(1));
    }

    public static /* synthetic */ Object e(e eVar, String str, String str2, Boolean bool, String str3, String str4, String str5, boolean z, in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar, SuspendLambda suspendLambda, int i2) {
        boolean z2 = (i2 & 32) == 0;
        if ((i2 & 256) != 0) {
            z = false;
        }
        if ((i2 & 512) != 0) {
            cVar = null;
        }
        return eVar.d(str, str2, bool, str3, str4, z2, str5, z, cVar, suspendLambda);
    }

    public final String a() {
        e0 cart = this.b.getCart();
        if (cart instanceof c0) {
            return l.L(((c0) cart).f52017a.f52260a).c(StoreType.PRIMARY);
        }
        return null;
    }

    public final Object b(String str, String str2, boolean z, SuspendLambda suspendLambda) {
        List list;
        int i2;
        if (Intrinsics.e(str, this.f53504i)) {
            e0 cart = this.b.getCart();
            in.swiggy.android.imCart.data.i iVar = cart instanceof c0 ? ((c0) cart).f52017a : null;
            boolean z2 = false;
            if (iVar != null && (list = iVar.b) != null) {
                List list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it = list2.iterator();
                    i2 = 0;
                    while (it.hasNext()) {
                        if (Intrinsics.e(((in.swiggy.android.imCart.data.l) it.next()).f52273a, str2) && (i2 = i2 + 1) < 0) {
                            a0.o();
                            throw null;
                        }
                    }
                }
                if (i2 == 0) {
                    z2 = true;
                }
            }
            if (z2 || z) {
                u1 u1Var = this.f53506k;
                if (u1Var != null) {
                    u1Var.e(null);
                }
                this.f53504i = null;
                this.f53505j = null;
                Object objEmit = this.f53502g.emit(b.f53492a, suspendLambda);
                return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f87273a;
            }
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:33:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x007e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x006b -> B:36:0x0080). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x007e -> B:35:0x007f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(java.lang.String r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof in.swiggy.android.instamart.crosssell.core.IMCrossSellCoordinator$resolveAnchorEventually$1
            if (r0 == 0) goto L13
            r0 = r13
            in.swiggy.android.instamart.crosssell.core.IMCrossSellCoordinator$resolveAnchorEventually$1 r0 = (in.swiggy.android.instamart.crosssell.core.IMCrossSellCoordinator$resolveAnchorEventually$1) r0
            int r1 = r0.f53461f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f53461f = r1
            goto L18
        L13:
            in.swiggy.android.instamart.crosssell.core.IMCrossSellCoordinator$resolveAnchorEventually$1 r0 = new in.swiggy.android.instamart.crosssell.core.IMCrossSellCoordinator$resolveAnchorEventually$1
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.f53459d
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.f53461f
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 == 0) goto L35
            if (r2 != r5) goto L2f
            int r12 = r0.f53458c
            int r2 = r0.b
            java.lang.String r6 = r0.f53457a
            kotlin.l.b(r13)
            goto L7f
        L2f:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.e.f(r11)
            return r3
        L35:
            kotlin.l.b(r13)
            r13 = 20
            r2 = r13
            r13 = r12
            r12 = r4
        L3d:
            if (r12 >= r2) goto L82
            in.swiggy.android.widget.im.cross.sell.compose.factory.b r6 = r11.f53500e
            r6.getClass()
            r13.getClass()
            java.util.HashMap r6 = r6.f73463a
            java.lang.Object r6 = r6.get(r13)
            in.swiggy.android.widget.im.cross.sell.compose.factory.a r6 = (in.swiggy.android.widget.im.cross.sell.compose.factory.a) r6
            if (r6 != 0) goto L53
            r7 = r3
            goto L66
        L53:
            in.swiggy.android.instamart.crosssell.core.a r7 = new in.swiggy.android.instamart.crosssell.core.a
            java.lang.String r8 = r6.f73461a
            int r6 = r6.b
            if (r6 != 0) goto L5d
            r9 = r5
            goto L5e
        L5d:
            r9 = r4
        L5e:
            if (r6 != r5) goto L62
            r10 = r5
            goto L63
        L62:
            r10 = r4
        L63:
            r7.<init>(r8, r6, r9, r10)
        L66:
            if (r7 == 0) goto L69
            return r7
        L69:
            r6 = 19
            if (r12 >= r6) goto L80
            r0.f53457a = r13
            r0.b = r2
            r0.f53458c = r12
            r0.f53461f = r5
            r6 = 100
            java.lang.Object r6 = kotlinx.coroutines.n.l(r6, r0)
            if (r6 != r1) goto L7e
            return r1
        L7e:
            r6 = r13
        L7f:
            r13 = r6
        L80:
            int r12 = r12 + r5
            goto L3d
        L82:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.instamart.crosssell.core.e.c(java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0200  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x01ca A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x010a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0193  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:84:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:86:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x01f8  */
    /* JADX WARN: Failed to calculate best type for var: r2v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v11 ??, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v11 ??, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v11 ??, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v11 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v11 ??, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v12 ??, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v12 ??, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v12 ??, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v12 ??, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v23 ??, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v23 ??, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v23 ??, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v23 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v23 ??, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v29 ??, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:681)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r2v29 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v29 ??, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryInsertAdditionalMove(FixTypesVisitor.java:678)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed. Error: jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r2v11 in.swiggy.android.imCart.data.i, new type: in.swiggy.android.imCart.data.i
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.applyResolvedVars(TypeSearch.java:100)
    	at jadx.core.dex.visitors.typeinference.TypeSearch.run(TypeSearch.java:76)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.runMultiVariableSearch(FixTypesVisitor.java:119)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    public final Object d(String str, String str2, Boolean bool, String str3, String str4, boolean z, String str5, boolean z2, in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar, ContinuationImpl continuationImpl) throws Exception {
        IMCrossSellCoordinator$showCrossSell$1 iMCrossSellCoordinator$showCrossSell$1;
        Boolean bool2;
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar2;
        boolean z3;
        boolean z4;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        boolean z5;
        in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar3;
        a aVar;
        String str11;
        boolean z6;
        List list;
        int i2;
        in.swiggy.android.tejas.f fVar;
        in.swiggy.android.tejas.feature.listing.l lVar;
        List listI;
        Iterator it;
        ListingCardEntity listingCardEntity;
        boolean z7;
        in.swiggy.koordinates.compass.core.b bVar = this.f53499d;
        in.swiggy.android.instamart.repository.k kVar = this.f53498c;
        if (continuationImpl instanceof IMCrossSellCoordinator$showCrossSell$1) {
            iMCrossSellCoordinator$showCrossSell$1 = (IMCrossSellCoordinator$showCrossSell$1) continuationImpl;
            int i3 = iMCrossSellCoordinator$showCrossSell$1.f53473m;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                iMCrossSellCoordinator$showCrossSell$1.f53473m = i3 - Integer.MIN_VALUE;
            } else {
                iMCrossSellCoordinator$showCrossSell$1 = new IMCrossSellCoordinator$showCrossSell$1(this, continuationImpl);
            }
        } else {
            iMCrossSellCoordinator$showCrossSell$1 = new IMCrossSellCoordinator$showCrossSell$1(this, continuationImpl);
        }
        Object objK = iMCrossSellCoordinator$showCrossSell$1.f53471k;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = iMCrossSellCoordinator$showCrossSell$1.f53473m;
        try {
            if (i4 == 0) {
                kotlin.l.b(objK);
                iMCrossSellCoordinator$showCrossSell$1.f53462a = str;
                iMCrossSellCoordinator$showCrossSell$1.b = str2;
                bool2 = bool;
                iMCrossSellCoordinator$showCrossSell$1.f53463c = bool2;
                iMCrossSellCoordinator$showCrossSell$1.f53464d = str3;
                iMCrossSellCoordinator$showCrossSell$1.f53465e = str4;
                iMCrossSellCoordinator$showCrossSell$1.f53466f = str5;
                cVar2 = cVar;
                iMCrossSellCoordinator$showCrossSell$1.f53467g = cVar2;
                z3 = z;
                iMCrossSellCoordinator$showCrossSell$1.f53469i = z3;
                z4 = z2;
                iMCrossSellCoordinator$showCrossSell$1.f53470j = z4;
                iMCrossSellCoordinator$showCrossSell$1.f53473m = 1;
                Object objC = c(str, iMCrossSellCoordinator$showCrossSell$1);
                if (objC != obj) {
                    str6 = str3;
                    str7 = str4;
                    str8 = str5;
                    str9 = str;
                    str10 = str2;
                    objK = objC;
                }
                return obj;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z6 = iMCrossSellCoordinator$showCrossSell$1.f53470j;
                aVar = iMCrossSellCoordinator$showCrossSell$1.f53468h;
                cVar3 = iMCrossSellCoordinator$showCrossSell$1.f53467g;
                str11 = iMCrossSellCoordinator$showCrossSell$1.f53462a;
                try {
                    kotlin.l.b(objK);
                    fVar = (in.swiggy.android.tejas.f) objK;
                    if (fVar instanceof h) {
                        lVar = (in.swiggy.android.tejas.feature.listing.l) ((h) fVar).c();
                        lVar.getClass();
                        listI = lVar.i();
                        if ((listI instanceof Collection) || !listI.isEmpty()) {
                            it = listI.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    listingCardEntity = (ListingCardEntity) it.next();
                                    if (!(listingCardEntity instanceof CrossSellItemsEntity) || (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.stackedwidget.e)) {
                                        this.f53504i = str11;
                                        this.f53505j = cVar3;
                                        this.f53502g.a(new c(lVar, aVar, str11, z6, cVar3));
                                        z7 = true;
                                    }
                                } else {
                                    if (cVar3 != null) {
                                        cVar3.a();
                                    }
                                    z7 = false;
                                }
                            }
                        } else {
                            if (cVar3 != null) {
                                cVar3.a();
                            }
                            z7 = false;
                        }
                        if (!z7 && cVar3 != null) {
                            cVar3.a();
                        }
                    } else if (cVar3 != null) {
                        cVar3.a();
                    }
                    return Unit.f87273a;
                } catch (Exception e2) {
                    e = e2;
                    if (cVar3 != null) {
                        cVar3.a();
                    }
                    throw e;
                }
            }
            boolean z8 = iMCrossSellCoordinator$showCrossSell$1.f53470j;
            boolean z9 = iMCrossSellCoordinator$showCrossSell$1.f53469i;
            cVar2 = iMCrossSellCoordinator$showCrossSell$1.f53467g;
            String str12 = iMCrossSellCoordinator$showCrossSell$1.f53466f;
            String str13 = iMCrossSellCoordinator$showCrossSell$1.f53465e;
            String str14 = iMCrossSellCoordinator$showCrossSell$1.f53464d;
            Boolean bool3 = iMCrossSellCoordinator$showCrossSell$1.f53463c;
            str10 = iMCrossSellCoordinator$showCrossSell$1.b;
            str9 = iMCrossSellCoordinator$showCrossSell$1.f53462a;
            kotlin.l.b(objK);
            str8 = str12;
            str7 = str13;
            str6 = str14;
            z4 = z8;
            z3 = z9;
            bool2 = bool3;
            a aVar2 = (a) objK;
            if (aVar2 == null || !Intrinsics.e(bool2, Boolean.TRUE)) {
                if (cVar2 != null) {
                    cVar2.a();
                }
                return Unit.f87273a;
            }
            if (Intrinsics.e(str9, this.f53504i)) {
                return Unit.f87273a;
            }
            e0 cart = this.b.getCart();
            in.swiggy.android.imCart.data.i iVar = cart instanceof c0 ? ((c0) cart).f52017a : r11;
            if (iVar == 0 || (list = iVar.b) == null) {
                z5 = false;
            } else {
                List list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    i2 = 0;
                } else {
                    Iterator it2 = list2.iterator();
                    i2 = 0;
                    while (it2.hasNext()) {
                        if (Intrinsics.e(((in.swiggy.android.imCart.data.l) it2.next()).f52273a, str10) && (i2 = i2 + 1) < 0) {
                            a0.o();
                            throw r11;
                        }
                    }
                }
                if (i2 == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
            if (z5 || z3) {
                try {
                    k kVar2 = this.f53497a;
                    double d2 = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a.f85061a;
                    String str15 = str9;
                    double d3 = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).f84864a.b;
                    String strF = kVar.f(StoreType.PRIMARY);
                    if (strF == null) {
                        strF = a();
                    }
                    n nVarS = kVar2.s(str10, d2, d3, strF, kVar.f(StoreType.SECONDARY), kVar.c(), this.f53501f, str6, str7, str8, null);
                    iMCrossSellCoordinator$showCrossSell$1.f53462a = str15;
                    iMCrossSellCoordinator$showCrossSell$1.b = null;
                    iMCrossSellCoordinator$showCrossSell$1.f53463c = null;
                    iMCrossSellCoordinator$showCrossSell$1.f53464d = null;
                    iMCrossSellCoordinator$showCrossSell$1.f53465e = null;
                    iMCrossSellCoordinator$showCrossSell$1.f53466f = null;
                    iMCrossSellCoordinator$showCrossSell$1.f53467g = cVar2;
                    iMCrossSellCoordinator$showCrossSell$1.f53468h = aVar2;
                    iMCrossSellCoordinator$showCrossSell$1.f53469i = z3;
                    iMCrossSellCoordinator$showCrossSell$1.f53470j = z4;
                    iMCrossSellCoordinator$showCrossSell$1.f53473m = 2;
                    objK = i.k(nVarS, iMCrossSellCoordinator$showCrossSell$1);
                    if (objK != obj) {
                        aVar = aVar2;
                        str11 = str15;
                        cVar3 = cVar2;
                        z6 = z4;
                        fVar = (in.swiggy.android.tejas.f) objK;
                        if (fVar instanceof h) {
                            lVar = (in.swiggy.android.tejas.feature.listing.l) ((h) fVar).c();
                            lVar.getClass();
                            listI = lVar.i();
                            if (listI instanceof Collection) {
                                it = listI.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        listingCardEntity = (ListingCardEntity) it.next();
                                        if (!(listingCardEntity instanceof CrossSellItemsEntity)) {
                                        }
                                        this.f53504i = str11;
                                        this.f53505j = cVar3;
                                        this.f53502g.a(new c(lVar, aVar, str11, z6, cVar3));
                                        z7 = true;
                                    } else {
                                        if (cVar3 != null) {
                                            cVar3.a();
                                        }
                                        z7 = false;
                                    }
                                }
                            } else {
                                it = listI.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        listingCardEntity = (ListingCardEntity) it.next();
                                        if (!(listingCardEntity instanceof CrossSellItemsEntity)) {
                                        }
                                        this.f53504i = str11;
                                        this.f53505j = cVar3;
                                        this.f53502g.a(new c(lVar, aVar, str11, z6, cVar3));
                                        z7 = true;
                                    } else {
                                        if (cVar3 != null) {
                                            cVar3.a();
                                        }
                                        z7 = false;
                                    }
                                }
                            }
                            if (!z7) {
                                cVar3.a();
                            }
                        } else if (cVar3 != null) {
                            cVar3.a();
                        }
                    }
                    return obj;
                } catch (Exception e3) {
                    e = e3;
                    cVar3 = cVar2;
                    if (cVar3 != null) {
                        cVar3.a();
                    }
                    throw e;
                }
            }
            if (cVar2 != null) {
                cVar2.a();
            }
            return Unit.f87273a;
        } catch (CancellationException e4) {
            throw e4;
        }
    }
}
