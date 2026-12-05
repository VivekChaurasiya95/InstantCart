package androidx.work.impl.model;

import android.R;
import android.app.Application;
import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.foundation.text.c0;
import androidx.compose.ui.node.LayoutNode$LayoutState;
import androidx.compose.ui.node.c1;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.l1;
import androidx.recyclerview.widget.i2;
import androidx.recyclerview.widget.j2;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.moengage.core.internal.model.data.g0;
import com.moengage.core.model.IntegrationPartner;
import in.juspay.airborne.ota.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;

/* JADX INFO: loaded from: classes.dex */
public final class e implements androidx.compose.runtime.saveable.j, OnCompleteListener, com.google.android.play.integrity.internal.i, kotlin.properties.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12622a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f12623c;

    public e(int i2) {
        this.f12622a = i2;
        switch (i2) {
            case 6:
                this.b = new com.bumptech.glide.util.j(1000L);
                this.f12623c = com.bumptech.glide.util.pool.d.a(10, new com.moengage.firebase.a(12));
                break;
            case 7:
            default:
                this.b = new androidx.compose.runtime.collection.c(new f0[16]);
                break;
            case 8:
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [androidx.compose.runtime.collection.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static void g(f0 f0Var) {
        if (f0Var.Q > 0) {
            if (f0Var.H.f7821d == LayoutNode$LayoutState.Idle && !f0Var.p() && !f0Var.q() && !f0Var.R && f0Var.I()) {
                androidx.compose.ui.p pVar = (androidx.compose.ui.p) f0Var.G.f7783g;
                if ((pVar.f7913d & 256) != 0) {
                    while (pVar != null) {
                        if ((pVar.f7912c & 256) != 0) {
                            ?? C = pVar;
                            ?? cVar = 0;
                            while (C != 0) {
                                if (C instanceof androidx.compose.ui.node.p) {
                                    androidx.compose.ui.node.p pVar2 = (androidx.compose.ui.node.p) C;
                                    pVar2.M0(androidx.compose.ui.node.k.g(pVar2, 256));
                                } else if ((C.f7912c & 256) != 0 && (C instanceof androidx.compose.ui.node.j)) {
                                    androidx.compose.ui.p pVar3 = ((androidx.compose.ui.node.j) C).p;
                                    int i2 = 0;
                                    C = C;
                                    cVar = cVar;
                                    while (pVar3 != null) {
                                        if ((pVar3.f7912c & 256) != 0) {
                                            i2++;
                                            cVar = cVar;
                                            if (i2 == 1) {
                                                C = pVar3;
                                            } else {
                                                if (cVar == 0) {
                                                    cVar = new androidx.compose.runtime.collection.c(new androidx.compose.ui.p[16]);
                                                }
                                                if (C != 0) {
                                                    cVar.b(C);
                                                    C = 0;
                                                }
                                                cVar.b(pVar3);
                                            }
                                        }
                                        pVar3 = pVar3.f7915f;
                                        C = C;
                                        cVar = cVar;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                C = androidx.compose.ui.node.k.c(cVar);
                            }
                        }
                        if ((pVar.f7913d & 256) == 0) {
                            break;
                        } else {
                            pVar = pVar.f7915f;
                        }
                    }
                }
            }
            f0Var.P = false;
            androidx.compose.runtime.collection.c cVarZ = f0Var.z();
            Object[] objArr = cVarZ.f6310a;
            int i3 = cVarZ.f6311c;
            for (int i4 = 0; i4 < i3; i4++) {
                g((f0) objArr[i4]);
            }
        }
    }

    @Override // com.google.android.play.integrity.internal.k
    public Object a() {
        return new com.google.android.play.core.integrity.h(((com.bumptech.glide.manager.n) this.b).f15511a, (com.google.android.play.integrity.internal.t) ((com.google.android.play.integrity.internal.h) this.f12623c).a(), new com.google.android.material.shape.e(26));
    }

    @Override // androidx.compose.runtime.saveable.j
    public Object b(Object obj) {
        return ((Function1) this.f12623c).invoke(obj);
    }

    public boolean c(k kVar) {
        boolean zContainsKey;
        synchronized (this.f12623c) {
            zContainsKey = ((androidx.work.impl.l) this.b).f12611a.containsKey(kVar);
        }
        return zContainsKey;
    }

    public void d(Context context, com.moengage.core.internal.model.analytics.d dVar, boolean z) {
        boolean z2;
        context.getClass();
        synchronized (this.f12623c) {
            try {
                com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.b).a(), 0, null, null, new c0(this, z), 7);
                com.moengage.core.internal.repository.c cVarQ = com.facebook.appevents.j.q(context, (com.moengage.core.internal.model.t) this.b);
                c1 c1Var = cVarQ.b;
                com.moengage.core.internal.model.t tVar = (com.moengage.core.internal.model.t) c1Var.f7782f;
                final int i2 = 1;
                final int i3 = 0;
                try {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.repository.local.f(c1Var, 5), 7);
                    z2 = ((com.moengage.core.internal.storage.database.g) c1Var.f7786j).c("DATAPOINTS") != 0;
                } catch (Throwable th) {
                    com.moengage.core.internal.logger.g.a(tVar.a(), 1, th, null, new com.moengage.core.internal.repository.local.f(c1Var, 6), 4);
                }
                if (z2 || ((com.moengage.core.internal.repository.local.c) cVarQ.b.f7779c).t()) {
                    com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.b).a(), 0, null, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.c
                        public final /* synthetic */ androidx.work.impl.model.e b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i4 = i3;
                            androidx.work.impl.model.e eVar = this.b;
                            switch (i4) {
                                case 0:
                                    eVar.getClass();
                                    return "Core_BatchHelper createAndSaveBatches() : creating batch with data points";
                                case 1:
                                    eVar.getClass();
                                    return "Core_BatchHelper createAndSaveBatches() : need not to continue the loop";
                                case 2:
                                    eVar.getClass();
                                    return "Core_BatchHelper createAndSaveBatches() : creating empty data point batch";
                                case 3:
                                    eVar.getClass();
                                    return "Core_BatchHelper createAndSaveBatches() : batch creation completed";
                                default:
                                    eVar.getClass();
                                    return "Core_BatchHelper createAndSaveBatches() : ";
                            }
                        }
                    }, 7);
                    while (true) {
                        List listJ = cVarQ.b.J();
                        ArrayList arrayListA = cVarQ.A();
                        if (listJ.isEmpty() && arrayListA.isEmpty()) {
                            break;
                        } else if (!e(context, dVar, listJ, arrayListA)) {
                            com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.b).a(), 0, null, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.c
                                public final /* synthetic */ androidx.work.impl.model.e b;

                                {
                                    this.b = this;
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    int i4 = i2;
                                    androidx.work.impl.model.e eVar = this.b;
                                    switch (i4) {
                                        case 0:
                                            eVar.getClass();
                                            return "Core_BatchHelper createAndSaveBatches() : creating batch with data points";
                                        case 1:
                                            eVar.getClass();
                                            return "Core_BatchHelper createAndSaveBatches() : need not to continue the loop";
                                        case 2:
                                            eVar.getClass();
                                            return "Core_BatchHelper createAndSaveBatches() : creating empty data point batch";
                                        case 3:
                                            eVar.getClass();
                                            return "Core_BatchHelper createAndSaveBatches() : batch creation completed";
                                        default:
                                            eVar.getClass();
                                            return "Core_BatchHelper createAndSaveBatches() : ";
                                    }
                                }
                            }, 7);
                            break;
                        }
                    }
                } else if (z) {
                    final int i4 = 2;
                    com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.b).a(), 0, null, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.c
                        public final /* synthetic */ androidx.work.impl.model.e b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i4;
                            androidx.work.impl.model.e eVar = this.b;
                            switch (i5) {
                                case 0:
                                    eVar.getClass();
                                    return "Core_BatchHelper createAndSaveBatches() : creating batch with data points";
                                case 1:
                                    eVar.getClass();
                                    return "Core_BatchHelper createAndSaveBatches() : need not to continue the loop";
                                case 2:
                                    eVar.getClass();
                                    return "Core_BatchHelper createAndSaveBatches() : creating empty data point batch";
                                case 3:
                                    eVar.getClass();
                                    return "Core_BatchHelper createAndSaveBatches() : batch creation completed";
                                default:
                                    eVar.getClass();
                                    return "Core_BatchHelper createAndSaveBatches() : ";
                            }
                        }
                    }, 7);
                    List list = EmptyList.f87280a;
                    e(context, dVar, list, list);
                }
                final int i5 = 3;
                com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.b).a(), 0, null, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.c
                    public final /* synthetic */ androidx.work.impl.model.e b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i6 = i5;
                        androidx.work.impl.model.e eVar = this.b;
                        switch (i6) {
                            case 0:
                                eVar.getClass();
                                return "Core_BatchHelper createAndSaveBatches() : creating batch with data points";
                            case 1:
                                eVar.getClass();
                                return "Core_BatchHelper createAndSaveBatches() : need not to continue the loop";
                            case 2:
                                eVar.getClass();
                                return "Core_BatchHelper createAndSaveBatches() : creating empty data point batch";
                            case 3:
                                eVar.getClass();
                                return "Core_BatchHelper createAndSaveBatches() : batch creation completed";
                            default:
                                eVar.getClass();
                                return "Core_BatchHelper createAndSaveBatches() : ";
                        }
                    }
                }, 7);
            } catch (Throwable th2) {
                final int i6 = 4;
                com.moengage.core.internal.logger.g.a(((com.moengage.core.internal.model.t) this.b).a(), 1, th2, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.c
                    public final /* synthetic */ androidx.work.impl.model.e b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i7 = i6;
                        androidx.work.impl.model.e eVar = this.b;
                        switch (i7) {
                            case 0:
                                eVar.getClass();
                                return "Core_BatchHelper createAndSaveBatches() : creating batch with data points";
                            case 1:
                                eVar.getClass();
                                return "Core_BatchHelper createAndSaveBatches() : need not to continue the loop";
                            case 2:
                                eVar.getClass();
                                return "Core_BatchHelper createAndSaveBatches() : creating empty data point batch";
                            case 3:
                                eVar.getClass();
                                return "Core_BatchHelper createAndSaveBatches() : batch creation completed";
                            default:
                                eVar.getClass();
                                return "Core_BatchHelper createAndSaveBatches() : ";
                        }
                    }
                }, 4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02d1 A[Catch: all -> 0x02cd, TRY_LEAVE, TryCatch #1 {all -> 0x02cd, blocks: (B:93:0x0295, B:97:0x02b2, B:100:0x02d1), top: B:203:0x0295 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0315  */
    /* JADX WARN: Code duplicated, block: B:108:0x031a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0356  */
    /* JADX WARN: Code duplicated, block: B:119:0x0374  */
    /* JADX WARN: Code duplicated, block: B:121:0x0377  */
    /* JADX WARN: Code duplicated, block: B:122:0x037e  */
    /* JADX WARN: Code duplicated, block: B:126:0x0387  */
    /* JADX WARN: Code duplicated, block: B:128:0x038a  */
    /* JADX WARN: Code duplicated, block: B:129:0x0391  */
    /* JADX WARN: Code duplicated, block: B:138:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:141:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:142:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:146:0x0423  */
    /* JADX WARN: Code duplicated, block: B:152:0x0452  */
    /* JADX WARN: Code duplicated, block: B:154:0x0459  */
    /* JADX WARN: Code duplicated, block: B:158:0x047e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0484  */
    /* JADX WARN: Code duplicated, block: B:161:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:163:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:166:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:205:0x022c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0407 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x04e0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x04dc A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0138 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:33:0x010a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0111  */
    /* JADX WARN: Code duplicated, block: B:39:0x0115  */
    /* JADX WARN: Code duplicated, block: B:40:0x011e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0122  */
    /* JADX WARN: Code duplicated, block: B:45:0x013e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0158  */
    /* JADX WARN: Code duplicated, block: B:53:0x0175  */
    /* JADX WARN: Code duplicated, block: B:57:0x0185  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:63:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:67:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:72:0x0201  */
    /* JADX WARN: Code duplicated, block: B:73:0x020d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0261  */
    /* JADX WARN: Code duplicated, block: B:85:0x0266  */
    /* JADX WARN: Code duplicated, block: B:88:0x0278  */
    /* JADX WARN: Code duplicated, block: B:89:0x027b  */
    /* JADX WARN: Code duplicated, block: B:92:0x0281  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r26v1 */
    /* JADX WARN: Type inference failed for: r26v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1, types: [com.moengage.core.internal.model.data.m] */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [com.moengage.core.internal.model.network.data.k] */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r32v0 */
    /* JADX WARN: Type inference failed for: r32v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r9v8, types: [com.moengage.core.internal.storage.preference.c] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean e(Context context, com.moengage.core.internal.model.analytics.d dVar, List list, List list2) throws Throwable {
        Throwable th;
        List listC;
        ?? mVar;
        boolean z;
        Object obj;
        ?? kVar;
        com.moengage.core.internal.repository.local.c cVar;
        boolean z2;
        ?? r31;
        ArrayList arrayList;
        ?? r32;
        int i2;
        final int i3;
        ?? r33;
        String strV;
        c1 c1Var;
        ?? r11;
        String string;
        ?? r26;
        IntegrationPartner integrationPartner;
        String strQ;
        IntegrationPartner integrationPartner2;
        String strQ2;
        com.moengage.core.internal.model.data.d dVar2;
        com.moengage.core.internal.model.data.d dVar3;
        List list3;
        com.moengage.core.internal.model.data.s sVar;
        com.moengage.core.internal.model.data.j jVar;
        com.moengage.core.internal.model.data.i iVar;
        int length;
        int i4;
        List list4;
        List list5;
        com.moengage.core.internal.model.data.j jVar2;
        long jA;
        List listQ;
        List listQ2;
        com.moengage.core.internal.featureusage.c cVarX;
        LinkedHashMap linkedHashMap;
        com.moengage.core.internal.model.t tVar;
        Map mapC;
        boolean zIsEmpty;
        Object obj2;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.p pVarA;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int iA;
        LinkedHashMap linkedHashMap2;
        Iterator it;
        boolean zIsEmpty2;
        Object obj3;
        String str;
        String str2;
        boolean z3;
        String str3;
        ArrayList arrayList4;
        Iterator it2;
        int i5;
        boolean z4;
        com.moengage.core.internal.model.p pVar;
        Object next;
        int i6;
        String string2;
        char cCharAt;
        String strValueOf;
        com.moengage.core.internal.model.analytics.c cVar2;
        com.moengage.core.internal.model.t tVar2 = (com.moengage.core.internal.model.t) this.b;
        com.moengage.core.internal.repository.c cVarQ = com.facebook.appevents.j.q(context, tVar2);
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        List list6 = list;
        List list7 = list2;
        while (true) {
            list6.getClass();
            list7.getClass();
            c1 c1Var2 = com.moengage.core.internal.h.f(context, tVar2).b;
            com.moengage.core.internal.repository.local.c cVar3 = (com.moengage.core.internal.repository.local.c) c1Var2.f7779c;
            com.moengage.core.internal.model.f fVarN = c1Var2.N();
            boolean z5 = com.moengage.core.internal.global.a.a(context).f6494a != cVar3.m();
            int size = list6.size();
            List list8 = list6;
            List list9 = list6;
            ArrayList arrayList7 = new ArrayList(b0.q(list8, 10));
            for (Iterator it3 = list8.iterator(); it3.hasNext(); it3 = it3) {
                com.moengage.core.internal.model.database.entity.d dVar4 = (com.moengage.core.internal.model.database.entity.d) it3.next();
                kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                String str4 = dVar4.f24323c;
                aVar.getClass();
                arrayList7.add((g0) aVar.b(str4, g0.Companion.serializer()));
            }
            String strK = com.moengage.core.internal.utils.d.k();
            String strG = in.swiggy.android.feature.logout.a.G(System.currentTimeMillis());
            long j2 = ((com.moengage.core.internal.model.database.a) c1Var2.f7781e).f24296a.getLong("events_batch_number");
            if (j2 == Long.MAX_VALUE) {
                j2 = 0;
            }
            long j3 = j2 + 1;
            if (dVar == 0 || (cVar2 = dVar.f24210c) == null) {
                th = null;
            } else {
                if (in.swiggy.android.feature.logout.a.J(cVar2)) {
                    th = null;
                    listC = null;
                } else {
                    String str5 = cVar2.f24202a;
                    String str6 = cVar2.b;
                    th = null;
                    String str7 = cVar2.f24203c;
                    String str8 = cVar2.f24204d;
                    String str9 = cVar2.f24205e;
                    String str10 = cVar2.f24206f;
                    String str11 = cVar2.f24207g;
                    Map map = cVar2.f24208h;
                    listC = kotlin.collections.z.c(new com.moengage.core.internal.model.data.p(str5, str6, str7, str8, str9, str10, str11, map.isEmpty() ? null : map));
                }
                if (listC == null) {
                }
                List list10 = listC;
                if (dVar != 0) {
                    mVar = new com.moengage.core.internal.model.data.m(dVar.f24209a, dVar.b);
                } else {
                    mVar = th;
                }
                z = fVarN.f24338a;
                obj = fVarN;
                if (!z) {
                    obj = th;
                }
                if (obj != null) {
                    kVar = new com.moengage.core.internal.model.network.data.k(false);
                } else {
                    kVar = th;
                }
                if (z5) {
                    List listF = com.moengage.core.internal.utils.d.f();
                    pVarA = com.moengage.core.internal.global.a.a(context);
                    listF.getClass();
                    arrayList2 = new ArrayList();
                    for (Object obj4 : listF) {
                        if (!((com.moengage.core.internal.model.p) obj4).f24428c) {
                            arrayList2.add(obj4);
                        }
                    }
                    arrayList3 = new ArrayList(arrayList2);
                    if (!arrayList3.isEmpty()) {
                        arrayList3.add(new com.moengage.core.internal.model.p(Constants.APP_DIR, (String) pVarA.b, false));
                    }
                    iA = o0.a(b0.q(arrayList3, 10));
                    if (iA < 16) {
                        iA = 16;
                    }
                    linkedHashMap2 = new LinkedHashMap(iA);
                    it = arrayList3.iterator();
                    while (it.hasNext()) {
                        com.moengage.core.internal.model.p pVar2 = (com.moengage.core.internal.model.p) it.next();
                        Map map2 = com.moengage.core.internal.data.reports.e.f24028a;
                        pVar2.getClass();
                        str = pVar2.f24427a;
                        Iterator it4 = it;
                        str2 = pVar2.b;
                        map2.getClass();
                        z3 = pVar2.f24428c;
                        str3 = (String) map2.get(str);
                        if (str3 != null) {
                            pVar = new com.moengage.core.internal.model.p(str3, str2, z3);
                            z4 = z5;
                        } else {
                            List listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{"-"}, false, 0, 6, null);
                            arrayList4 = new ArrayList(b0.q(listSplit$default, 10));
                            i5 = 0;
                            for (it2 = listSplit$default.iterator(); it2.hasNext(); it2 = it2) {
                                next = it2.next();
                                i6 = i5 + 1;
                                if (i5 >= 0) {
                                    kotlin.collections.a0.p();
                                    throw th;
                                }
                                string2 = (String) next;
                                if (i5 != 0 && string2.length() > 0) {
                                    StringBuilder sb = new StringBuilder();
                                    cCharAt = string2.charAt(0);
                                    if (Character.isLowerCase(cCharAt)) {
                                        Locale locale = Locale.getDefault();
                                        locale.getClass();
                                        strValueOf = CharsKt.d(cCharAt, locale);
                                    } else {
                                        strValueOf = String.valueOf(cCharAt);
                                    }
                                    sb.append((Object) strValueOf);
                                    sb.append(string2.substring(1));
                                    string2 = sb.toString();
                                }
                                arrayList4.add(string2);
                                z5 = z5;
                                i5 = i6;
                            }
                            z4 = z5;
                            pVar = new com.moengage.core.internal.model.p(CollectionsKt.b0(arrayList4, "", null, null, null, 62), str2, z3);
                        }
                        linkedHashMap2.put(pVar.f24427a, str2);
                        z5 = z4;
                        it = it4;
                        cVar3 = cVar3;
                    }
                    cVar = cVar3;
                    z2 = z5;
                    zIsEmpty2 = linkedHashMap2.isEmpty();
                    obj3 = linkedHashMap2;
                    if (zIsEmpty2) {
                        obj3 = th;
                    }
                    r31 = obj3;
                } else {
                    cVar = cVar3;
                    z2 = z5;
                    r31 = th;
                }
                arrayList = com.moengage.core.internal.h.b(tVar2).f24570a;
                if (arrayList.isEmpty()) {
                    r32 = th;
                } else {
                    r32 = arrayList;
                }
                i2 = 3;
                i3 = 2;
                if (z2) {
                    com.google.android.play.core.integrity.d dVar5 = com.moengage.core.internal.featureusage.c.f24106e;
                    cVarX = kotlin.jvm.internal.m.x(context, tVar2);
                    int iM = cVar.m();
                    int i7 = com.moengage.core.internal.global.a.a(context).f6494a;
                    linkedHashMap = cVarX.f24108c;
                    tVar = cVarX.f24107a;
                    try {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.featureusage.a(cVarX, i3), 7);
                        if (cVarX.f24109d && iM == i7) {
                            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.featureusage.a(cVarX, i2), 7);
                            mapC = p0.c();
                        } else {
                            com.moengage.core.internal.h.f(cVarX.b, tVar).u(linkedHashMap);
                            cVarX.f24109d = false;
                            com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.l(cVarX, i2), 7);
                            mapC = linkedHashMap;
                        }
                    } catch (Throwable th2) {
                        com.moengage.core.internal.logger.g.a(tVar.a(), 1, th2, null, new com.moengage.core.internal.data.userattributes.f(cVarX, 27), 4);
                        mapC = p0.c();
                    }
                    zIsEmpty = mapC.isEmpty();
                    obj2 = mapC;
                    if (zIsEmpty) {
                        obj2 = th;
                    }
                    r33 = obj2;
                } else {
                    r33 = th;
                }
                com.moengage.core.internal.model.data.g gVar = new com.moengage.core.internal.model.data.g(strK, strG, j3, list10, mVar, kVar, r31, r32, r33);
                com.moengage.core.internal.repository.c cVarF = com.moengage.core.internal.h.f(context, tVar2);
                com.moengage.core.internal.initialisation.d dVar6 = tVar2.b;
                strV = com.moengage.core.internal.h.f(context, tVar2).b.V();
                Map mapU = com.moengage.core.internal.h.f(context, tVar2).b.U();
                c1Var = cVarF.b;
                r11 = th;
                string = ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a.getString("core_previous_user_identifiers", r11);
                if (string == null && !StringsKt.T(string)) {
                    kotlinx.serialization.json.a aVar2 = kotlinx.serialization.json.b.f88604d;
                    aVar2.getClass();
                    z1 z1Var = z1.f88597a;
                    r26 = (Map) aVar2.b(string, new r0(z1Var, z1Var));
                } else {
                    r26 = r11;
                }
                integrationPartner = dVar6.f24141j;
                if (integrationPartner != IntegrationPartner.SEGMENT) {
                    integrationPartner = null;
                }
                if (integrationPartner != null) {
                    strQ = c1Var.Q(integrationPartner);
                } else {
                    strQ = null;
                }
                integrationPartner2 = dVar6.f24141j;
                if (integrationPartner2 != IntegrationPartner.M_PARTICLE) {
                    integrationPartner2 = null;
                }
                if (integrationPartner2 != null) {
                    strQ2 = c1Var.Q(integrationPartner2);
                } else {
                    strQ2 = null;
                }
                dVar2 = new com.moengage.core.internal.model.data.d(strV, mapU, r26, strQ, strQ2);
                if (strV != null && mapU == null && r26 == 0 && strQ == null && strQ2 == null) {
                    dVar3 = null;
                } else {
                    dVar3 = dVar2;
                }
                list3 = list7;
                if (list3.isEmpty()) {
                    sVar = null;
                } else {
                    sVar = new com.moengage.core.internal.model.data.s(list7);
                }
                jVar = new com.moengage.core.internal.model.data.j(size, arrayList7, gVar, dVar3, sVar);
                kotlinx.serialization.json.b bVarA = com.moengage.core.internal.data.reports.e.a();
                bVarA.getClass();
                iVar = com.moengage.core.internal.model.data.j.Companion;
                String strD = bVarA.d(iVar.serializer(), jVar);
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new androidx.navigation.internal.i(strD, 6, this), 7);
                length = kotlin.text.x.o(strD).length;
                i4 = 0;
                com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.a(this, length, 0), 7);
                if (length > 199680) {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, i4), 7);
                    list4 = list7;
                    list5 = list9;
                    jVar2 = jVar;
                    break;
                }
                int i8 = 1;
                if (list9.size() == 1 || !list7.isEmpty()) {
                    if (list7.size() == 1 || !list9.isEmpty()) {
                        if (!list3.isEmpty()) {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, 3), 7);
                            listQ2 = CollectionsKt.Q(list7);
                        } else if (list9.isEmpty()) {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 2, null, null, new com.moengage.core.internal.data.reports.b(this, 5), 6);
                            list4 = list7;
                            list5 = list9;
                        } else {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, 4), 7);
                            listQ = CollectionsKt.Q(list9);
                        }
                        jVar2 = null;
                        break;
                    }
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, i3), 7);
                    arrayList6.addAll(list3);
                    listQ2 = EmptyList.f87280a;
                    list7 = listQ2;
                    list6 = list9;
                    if (!list6.isEmpty() && list7.isEmpty()) {
                        list5 = list6;
                        list4 = list7;
                        jVar2 = null;
                        break;
                    }
                } else {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, i8), 7);
                    arrayList5.addAll(list9);
                    listQ = EmptyList.f87280a;
                }
                list6 = listQ;
                if (!list6.isEmpty()) {
                }
            }
            listC = EmptyList.f87280a;
            List list11 = listC;
            if (dVar != 0) {
                mVar = new com.moengage.core.internal.model.data.m(dVar.f24209a, dVar.b);
            } else {
                mVar = th;
            }
            z = fVarN.f24338a;
            obj = fVarN;
            if (!z) {
                obj = th;
            }
            if (obj != null) {
                kVar = new com.moengage.core.internal.model.network.data.k(false);
            } else {
                kVar = th;
            }
            if (z5) {
                List listF2 = com.moengage.core.internal.utils.d.f();
                pVarA = com.moengage.core.internal.global.a.a(context);
                listF2.getClass();
                arrayList2 = new ArrayList();
                while (r0.hasNext()) {
                    if (!((com.moengage.core.internal.model.p) obj4).f24428c) {
                        arrayList2.add(obj4);
                    }
                }
                arrayList3 = new ArrayList(arrayList2);
                if (!arrayList3.isEmpty()) {
                    arrayList3.add(new com.moengage.core.internal.model.p(Constants.APP_DIR, (String) pVarA.b, false));
                }
                iA = o0.a(b0.q(arrayList3, 10));
                if (iA < 16) {
                    iA = 16;
                }
                linkedHashMap2 = new LinkedHashMap(iA);
                it = arrayList3.iterator();
                while (it.hasNext()) {
                    com.moengage.core.internal.model.p pVar3 = (com.moengage.core.internal.model.p) it.next();
                    Map map3 = com.moengage.core.internal.data.reports.e.f24028a;
                    pVar3.getClass();
                    str = pVar3.f24427a;
                    Iterator it5 = it;
                    str2 = pVar3.b;
                    map3.getClass();
                    z3 = pVar3.f24428c;
                    str3 = (String) map3.get(str);
                    if (str3 != null) {
                        pVar = new com.moengage.core.internal.model.p(str3, str2, z3);
                        z4 = z5;
                    } else {
                        List listSplit$default2 = StringsKt__StringsKt.split$default(str, new String[]{"-"}, false, 0, 6, null);
                        arrayList4 = new ArrayList(b0.q(listSplit$default2, 10));
                        i5 = 0;
                        while (it2.hasNext()) {
                            next = it2.next();
                            i6 = i5 + 1;
                            if (i5 >= 0) {
                                kotlin.collections.a0.p();
                                throw th;
                            }
                            string2 = (String) next;
                            if (i5 != 0) {
                                StringBuilder sb2 = new StringBuilder();
                                cCharAt = string2.charAt(0);
                                if (Character.isLowerCase(cCharAt)) {
                                    Locale locale2 = Locale.getDefault();
                                    locale2.getClass();
                                    strValueOf = CharsKt.d(cCharAt, locale2);
                                } else {
                                    strValueOf = String.valueOf(cCharAt);
                                }
                                sb2.append((Object) strValueOf);
                                sb2.append(string2.substring(1));
                                string2 = sb2.toString();
                            }
                            arrayList4.add(string2);
                            z5 = z5;
                            i5 = i6;
                        }
                        z4 = z5;
                        pVar = new com.moengage.core.internal.model.p(CollectionsKt.b0(arrayList4, "", null, null, null, 62), str2, z3);
                    }
                    linkedHashMap2.put(pVar.f24427a, str2);
                    z5 = z4;
                    it = it5;
                    cVar3 = cVar3;
                }
                cVar = cVar3;
                z2 = z5;
                zIsEmpty2 = linkedHashMap2.isEmpty();
                obj3 = linkedHashMap2;
                if (zIsEmpty2) {
                    obj3 = th;
                }
                r31 = obj3;
            } else {
                cVar = cVar3;
                z2 = z5;
                r31 = th;
            }
            arrayList = com.moengage.core.internal.h.b(tVar2).f24570a;
            if (arrayList.isEmpty()) {
                r32 = arrayList;
            } else {
                r32 = th;
            }
            i2 = 3;
            i3 = 2;
            if (z2) {
                com.google.android.play.core.integrity.d dVar7 = com.moengage.core.internal.featureusage.c.f24106e;
                cVarX = kotlin.jvm.internal.m.x(context, tVar2);
                int iM2 = cVar.m();
                int i9 = com.moengage.core.internal.global.a.a(context).f6494a;
                linkedHashMap = cVarX.f24108c;
                tVar = cVarX.f24107a;
                com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.featureusage.a(cVarX, i3), 7);
                if (cVarX.f24109d) {
                    com.moengage.core.internal.h.f(cVarX.b, tVar).u(linkedHashMap);
                    cVarX.f24109d = false;
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.l(cVarX, i2), 7);
                    mapC = linkedHashMap;
                } else {
                    com.moengage.core.internal.h.f(cVarX.b, tVar).u(linkedHashMap);
                    cVarX.f24109d = false;
                    com.moengage.core.internal.logger.g.a(tVar.a(), 0, null, null, new com.moengage.core.internal.data.reports.l(cVarX, i2), 7);
                    mapC = linkedHashMap;
                }
                zIsEmpty = mapC.isEmpty();
                obj2 = mapC;
                if (zIsEmpty) {
                    obj2 = th;
                }
                r33 = obj2;
            } else {
                r33 = th;
            }
            com.moengage.core.internal.model.data.g gVar2 = new com.moengage.core.internal.model.data.g(strK, strG, j3, list11, mVar, kVar, r31, r32, r33);
            com.moengage.core.internal.repository.c cVarF2 = com.moengage.core.internal.h.f(context, tVar2);
            com.moengage.core.internal.initialisation.d dVar8 = tVar2.b;
            strV = com.moengage.core.internal.h.f(context, tVar2).b.V();
            Map mapU2 = com.moengage.core.internal.h.f(context, tVar2).b.U();
            c1Var = cVarF2.b;
            r11 = th;
            string = ((com.moengage.core.internal.model.database.a) c1Var.f7781e).f24296a.getString("core_previous_user_identifiers", r11);
            if (string == null) {
                r26 = r11;
            } else {
                kotlinx.serialization.json.a aVar3 = kotlinx.serialization.json.b.f88604d;
                aVar3.getClass();
                z1 z1Var2 = z1.f88597a;
                r26 = (Map) aVar3.b(string, new r0(z1Var2, z1Var2));
            }
            integrationPartner = dVar8.f24141j;
            if (integrationPartner != IntegrationPartner.SEGMENT) {
                integrationPartner = null;
            }
            if (integrationPartner != null) {
                strQ = c1Var.Q(integrationPartner);
            } else {
                strQ = null;
            }
            integrationPartner2 = dVar8.f24141j;
            if (integrationPartner2 != IntegrationPartner.M_PARTICLE) {
                integrationPartner2 = null;
            }
            if (integrationPartner2 != null) {
                strQ2 = c1Var.Q(integrationPartner2);
            } else {
                strQ2 = null;
            }
            dVar2 = new com.moengage.core.internal.model.data.d(strV, mapU2, r26, strQ, strQ2);
            if (strV != null) {
                dVar3 = dVar2;
            } else {
                dVar3 = dVar2;
            }
            list3 = list7;
            if (list3.isEmpty()) {
                sVar = new com.moengage.core.internal.model.data.s(list7);
            } else {
                sVar = null;
            }
            jVar = new com.moengage.core.internal.model.data.j(size, arrayList7, gVar2, dVar3, sVar);
            kotlinx.serialization.json.b bVarA2 = com.moengage.core.internal.data.reports.e.a();
            bVarA2.getClass();
            iVar = com.moengage.core.internal.model.data.j.Companion;
            String strD2 = bVarA2.d(iVar.serializer(), jVar);
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new androidx.navigation.internal.i(strD2, 6, this), 7);
            length = kotlin.text.x.o(strD2).length;
            i4 = 0;
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.a(this, length, 0), 7);
            if (length > 199680) {
                int i10 = 1;
                if (list9.size() == 1) {
                    if (list7.size() == 1) {
                        if (!list3.isEmpty()) {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, 3), 7);
                            listQ2 = CollectionsKt.Q(list7);
                            list7 = listQ2;
                            list6 = list9;
                            if (!list6.isEmpty()) {
                            }
                        } else if (list9.isEmpty()) {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, 4), 7);
                            listQ = CollectionsKt.Q(list9);
                            list6 = listQ;
                            if (!list6.isEmpty()) {
                            }
                        } else {
                            com.moengage.core.internal.logger.g.a(tVar2.a(), 2, null, null, new com.moengage.core.internal.data.reports.b(this, 5), 6);
                            list4 = list7;
                            list5 = list9;
                        }
                    } else if (!list3.isEmpty()) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, 3), 7);
                        listQ2 = CollectionsKt.Q(list7);
                        list7 = listQ2;
                        list6 = list9;
                        if (!list6.isEmpty()) {
                        }
                    } else if (list9.isEmpty()) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, 4), 7);
                        listQ = CollectionsKt.Q(list9);
                        list6 = listQ;
                        if (!list6.isEmpty()) {
                        }
                    } else {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 2, null, null, new com.moengage.core.internal.data.reports.b(this, 5), 6);
                        list4 = list7;
                        list5 = list9;
                    }
                } else if (list7.size() == 1) {
                    if (!list3.isEmpty()) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, 3), 7);
                        listQ2 = CollectionsKt.Q(list7);
                        list7 = listQ2;
                        list6 = list9;
                        if (!list6.isEmpty()) {
                        }
                    } else if (list9.isEmpty()) {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, 4), 7);
                        listQ = CollectionsKt.Q(list9);
                        list6 = listQ;
                        if (!list6.isEmpty()) {
                        }
                    } else {
                        com.moengage.core.internal.logger.g.a(tVar2.a(), 2, null, null, new com.moengage.core.internal.data.reports.b(this, 5), 6);
                        list4 = list7;
                        list5 = list9;
                    }
                } else if (!list3.isEmpty()) {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, 3), 7);
                    listQ2 = CollectionsKt.Q(list7);
                    list7 = listQ2;
                    list6 = list9;
                    if (!list6.isEmpty()) {
                    }
                } else if (list9.isEmpty()) {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, 4), 7);
                    listQ = CollectionsKt.Q(list9);
                    list6 = listQ;
                    if (!list6.isEmpty()) {
                    }
                } else {
                    com.moengage.core.internal.logger.g.a(tVar2.a(), 2, null, null, new com.moengage.core.internal.data.reports.b(this, 5), 6);
                    list4 = list7;
                    list5 = list9;
                }
                jVar2 = null;
                break;
            }
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, i4), 7);
            list4 = list7;
            list5 = list9;
            jVar2 = jVar;
            break;
        }
        final com.moengage.core.internal.model.reports.a aVar4 = new com.moengage.core.internal.model.reports.a(jVar2, arrayList5, list5, arrayList6, list4);
        if (!arrayList5.isEmpty()) {
            final int i11 = 0;
            com.moengage.core.internal.logger.g.a(tVar2.a(), 2, null, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i12 = i11;
                    com.moengage.core.internal.model.reports.a aVar5 = aVar4;
                    switch (i12) {
                        case 0:
                            return androidx.activity.a.l(" due of size limitation", new StringBuilder("Core_BatchHelper createBatchesForDataPoints() : dropping event "), aVar5.b);
                        case 1:
                            return androidx.activity.a.l(" due of size limitation", new StringBuilder("Core_BatchHelper createBatchesForDataPoints() : dropping device attributes "), aVar5.f24454d);
                        default:
                            return "Core_BatchHelper createBatchesForDataPoints() : storing batch number " + aVar5.f24452a.f24266c.f24250c;
                    }
                }
            }, 6);
            cVarQ.r(arrayList5);
            return true;
        }
        final int i12 = 1;
        if (!arrayList6.isEmpty()) {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 2, null, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i13 = i12;
                    com.moengage.core.internal.model.reports.a aVar5 = aVar4;
                    switch (i13) {
                        case 0:
                            return androidx.activity.a.l(" due of size limitation", new StringBuilder("Core_BatchHelper createBatchesForDataPoints() : dropping event "), aVar5.b);
                        case 1:
                            return androidx.activity.a.l(" due of size limitation", new StringBuilder("Core_BatchHelper createBatchesForDataPoints() : dropping device attributes "), aVar5.f24454d);
                        default:
                            return "Core_BatchHelper createBatchesForDataPoints() : storing batch number " + aVar5.f24452a.f24266c.f24250c;
                    }
                }
            }, 6);
            cVarQ.N(arrayList6);
            return true;
        }
        if (jVar2 == null) {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new com.moengage.core.internal.data.reports.b(this, 6), 7);
            return true;
        }
        com.moengage.core.internal.model.data.g gVar3 = jVar2.f24266c;
        com.moengage.core.internal.logger.g.a(tVar2.a(), 0, null, null, new Function0(this) { // from class: com.moengage.core.internal.data.reports.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i13 = i3;
                com.moengage.core.internal.model.reports.a aVar5 = aVar4;
                switch (i13) {
                    case 0:
                        return androidx.activity.a.l(" due of size limitation", new StringBuilder("Core_BatchHelper createBatchesForDataPoints() : dropping event "), aVar5.b);
                    case 1:
                        return androidx.activity.a.l(" due of size limitation", new StringBuilder("Core_BatchHelper createBatchesForDataPoints() : dropping device attributes "), aVar5.f24454d);
                    default:
                        return "Core_BatchHelper createBatchesForDataPoints() : storing batch number " + aVar5.f24452a.f24266c.f24250c;
                }
            }
        }, 7);
        cVarQ.E(gVar3.f24250c);
        if (gVar3.f24254g != null) {
            cVarQ.k(com.moengage.core.internal.global.a.a(context).f6494a);
        }
        kotlinx.serialization.json.d dVar9 = new kotlinx.serialization.json.d(EmptyList.f87280a);
        kotlinx.serialization.json.b bVarA3 = com.moengage.core.internal.data.reports.e.a();
        bVarA3.getClass();
        com.moengage.core.internal.model.database.entity.b bVar = new com.moengage.core.internal.model.database.entity.b(bVarA3.d(iVar.serializer(), jVar2), dVar9.toString(), 0, -1L);
        c1 c1Var3 = cVarQ.b;
        com.moengage.core.internal.model.t tVar3 = (com.moengage.core.internal.model.t) c1Var3.f7782f;
        try {
            com.moengage.core.internal.logger.g.a(tVar3.a(), 0, null, null, new androidx.compose.animation.core.d(12, c1Var3, bVar), 7);
            jA = ((com.moengage.core.internal.storage.database.g) c1Var3.f7786j).a("BATCH_DATA", ((com.moengage.core.internal.repository.local.j) c1Var3.f7785i).d(bVar));
        } catch (Throwable th3) {
            com.moengage.core.internal.logger.g.a(tVar3.a(), 1, th3, null, new com.moengage.core.internal.repository.local.f(c1Var3, 17), 4);
            jA = -1;
        }
        if (jA == -1) {
            com.moengage.core.internal.logger.g.a(tVar2.a(), 1, null, null, new com.moengage.core.internal.campaignscore.a(this, 28), 6);
            return false;
        }
        cVarQ.N(list4);
        ((com.moengage.core.internal.model.database.a) cVarQ.b.f7781e).f24296a.e("core_previous_user_identifiers");
        if (cVarQ.r(list5) != -1) {
            return true;
        }
        com.moengage.core.internal.logger.g.a(tVar2.a(), 1, null, null, new com.moengage.core.internal.campaignscore.a(this, 29), 6);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    public void f() {
        Object[] objArr;
        androidx.compose.runtime.collection.c cVar = (androidx.compose.runtime.collection.c) this.b;
        Arrays.sort(cVar.f6310a, 0, cVar.f6311c, l1.b);
        int i2 = cVar.f6311c;
        f0[] f0VarArr = (f0[]) this.f12623c;
        if (f0VarArr != null) {
            int length = f0VarArr.length;
            objArr = f0VarArr;
            if (length < i2) {
                objArr = new f0[Math.max(16, i2)];
            }
        } else {
            objArr = new f0[Math.max(16, i2)];
        }
        this.f12623c = null;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = cVar.f6310a[i3];
        }
        cVar.g();
        while (true) {
            i2--;
            if (-1 >= i2) {
                this.f12623c = objArr;
                return;
            }
            f0 f0Var = objArr[i2];
            f0Var.getClass();
            if (f0Var.P) {
                g(f0Var);
            }
            objArr[i2] = 0;
        }
    }

    @Override // kotlin.properties.d
    public Object getValue(Object obj, kotlin.reflect.k kVar) {
        AppCompatActivity appCompatActivity = (AppCompatActivity) this.f12623c;
        ((AppCompatActivity) obj).getClass();
        kVar.getClass();
        androidx.databinding.z zVar = (androidx.databinding.z) this.b;
        if (zVar != null) {
            return zVar;
        }
        View childAt = ((ViewGroup) appCompatActivity.findViewById(R.id.content)).getChildAt(0);
        if (childAt == null) {
            defpackage.e.f("Call setContentView or Use Activity's secondary constructor passing layout res id.");
            return null;
        }
        androidx.databinding.z zVarA = androidx.databinding.h.a(childAt);
        zVarA.getClass();
        zVarA.J(appCompatActivity);
        this.b = zVarA;
        return zVarA;
    }

    public View h(int i2, int i3, int i4, int i5) {
        i2 i2Var = (i2) this.f12623c;
        j2 j2Var = (j2) this.b;
        int iE = j2Var.e();
        int iJ = j2Var.j();
        int i6 = i3 > i2 ? 1 : -1;
        View view = null;
        while (i2 != i3) {
            View viewK = j2Var.k(i2);
            int iC = j2Var.c(viewK);
            int iL = j2Var.l(viewK);
            i2Var.b = iE;
            i2Var.f11479c = iJ;
            i2Var.f11480d = iC;
            i2Var.f11481e = iL;
            if (i4 != 0) {
                i2Var.f11478a = i4;
                if (i2Var.a()) {
                    return viewK;
                }
            }
            if (i5 != 0) {
                i2Var.f11478a = i5;
                if (i2Var.a()) {
                    view = viewK;
                }
            }
            i2 += i6;
        }
        return view;
    }

    public Long i(String str) {
        androidx.room.x xVarA = androidx.room.x.a(1, "SELECT long_value FROM Preference where `key`=?");
        xVarA.n0(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        workDatabase_Impl.b();
        Cursor cursorG = androidx.room.util.a.g(workDatabase_Impl, xVarA, false);
        try {
            Long lValueOf = null;
            if (cursorG.moveToFirst() && !cursorG.isNull(0)) {
                lValueOf = Long.valueOf(cursorG.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorG.close();
            xVarA.k();
        }
    }

    public String j(com.bumptech.glide.load.d dVar) {
        String str;
        synchronized (((com.bumptech.glide.util.j) this.b)) {
            str = (String) ((com.bumptech.glide.util.j) this.b).a(dVar);
        }
        if (str == null) {
            com.bumptech.glide.load.engine.cache.i iVar = (com.bumptech.glide.load.engine.cache.i) ((z) this.f12623c).acquire();
            try {
                dVar.b(iVar.f15196a);
                byte[] bArrDigest = iVar.f15196a.digest();
                char[] cArr = com.bumptech.glide.util.n.b;
                synchronized (cArr) {
                    for (int i2 = 0; i2 < bArrDigest.length; i2++) {
                        byte b = bArrDigest[i2];
                        int i3 = i2 * 2;
                        char[] cArr2 = com.bumptech.glide.util.n.f15618a;
                        cArr[i3] = cArr2[(b & 255) >>> 4];
                        cArr[i3 + 1] = cArr2[b & 15];
                    }
                    str = new String(cArr);
                }
                ((z) this.f12623c).a(iVar);
            } catch (Throwable th) {
                ((z) this.f12623c).a(iVar);
                throw th;
            }
        }
        synchronized (((com.bumptech.glide.util.j) this.b)) {
            ((com.bumptech.glide.util.j) this.b).d(dVar, str);
        }
        return str;
    }

    public void k(d dVar) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        workDatabase_Impl.b();
        workDatabase_Impl.c();
        try {
            ((b) this.f12623c).s(dVar);
            workDatabase_Impl.v();
        } finally {
            workDatabase_Impl.r();
        }
    }

    public boolean l(View view) {
        i2 i2Var = (i2) this.f12623c;
        j2 j2Var = (j2) this.b;
        int iE = j2Var.e();
        int iJ = j2Var.j();
        int iC = j2Var.c(view);
        int iL = j2Var.l(view);
        i2Var.b = iE;
        i2Var.f11479c = iJ;
        i2Var.f11480d = iC;
        i2Var.f11481e = iL;
        i2Var.f11478a = 24579;
        return i2Var.a();
    }

    public void m(String str) {
        if (str == null || StringsKt.T(str)) {
            return;
        }
        coil.request.i iVar = new coil.request.i((Context) this.b);
        iVar.e(str);
        iVar.a();
        ((coil.g) ((Lazy) this.f12623c).getF87262a()).b(iVar.b());
    }

    public androidx.work.impl.k n(k kVar) {
        androidx.work.impl.k kVarE;
        kVar.getClass();
        synchronized (this.f12623c) {
            kVarE = ((androidx.work.impl.l) this.b).e(kVar);
        }
        return kVarE;
    }

    public List o(String str) {
        List listF;
        str.getClass();
        synchronized (this.f12623c) {
            listF = ((androidx.work.impl.l) this.b).f(str);
        }
        return listF;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        ((Map) ((c) this.f12623c).b).remove((com.google.android.gms.tasks.i) this.b);
    }

    public androidx.work.impl.k p(k kVar) {
        androidx.work.impl.k kVarG;
        synchronized (this.f12623c) {
            kVarG = ((androidx.work.impl.l) this.b).g(kVar);
        }
        return kVarG;
    }

    public String toString() {
        switch (this.f12622a) {
            case 3:
                String strH = "[ ";
                if (((androidx.constraintlayout.core.g) this.b) != null) {
                    for (int i2 = 0; i2 < 9; i2++) {
                        strH = androidx.activity.a.h(((androidx.constraintlayout.core.g) this.b).f8998h[i2], " ", androidx.camera.camera2.internal.l.y(strH));
                    }
                }
                StringBuilder sbZ = androidx.camera.camera2.internal.l.z(strH, "] ");
                sbZ.append((androidx.constraintlayout.core.g) this.b);
                return sbZ.toString();
            default:
                return super.toString();
        }
    }

    @Override // androidx.compose.runtime.saveable.j
    public Object a(androidx.compose.runtime.saveable.l lVar, Object obj) {
        return ((Function2) this.b).invoke(lVar, obj);
    }

    public e(c cVar, com.google.android.gms.tasks.i iVar) {
        this.f12622a = 9;
        this.b = iVar;
        this.f12623c = cVar;
    }

    public e(com.bumptech.glide.manager.n nVar, com.google.android.play.integrity.internal.h hVar, com.moengage.pushbase.a aVar) {
        this.f12622a = 10;
        this.b = nVar;
        this.f12623c = hVar;
    }

    public e(Application application) {
        this.f12622a = 15;
        application.getClass();
        this.b = application;
        this.f12623c = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 6));
    }

    public e(Context context) {
        this.f12622a = 16;
        context.getClass();
        this.b = context;
        this.f12623c = LazyKt.lazy(new in.swiggy.android.feature.bottombar.c(this, 7));
    }

    public /* synthetic */ e(int i2, Object obj, Object obj2) {
        this.f12622a = i2;
        this.b = obj;
        this.f12623c = obj2;
    }

    public e(com.moengage.core.internal.rest.h hVar, com.moengage.core.internal.rest.g gVar) {
        this.f12622a = 13;
        hVar.getClass();
        this.b = hVar;
        this.f12623c = gVar;
    }

    public e(AppCompatActivity appCompatActivity) {
        this.f12622a = 17;
        this.f12623c = appCompatActivity;
        appCompatActivity.getLifecycle().addObserver(new in.swiggy.android.commonsui.ui.arch.g(this));
    }

    public e(WorkDatabase_Impl workDatabase_Impl) {
        this.f12622a = 0;
        this.b = workDatabase_Impl;
        this.f12623c = new b(workDatabase_Impl, 1);
    }

    public e(androidx.constraintlayout.core.f fVar) {
        this.f12622a = 3;
        this.f12623c = fVar;
    }

    public e(com.moengage.core.internal.model.t tVar, Map map) {
        this.f12622a = 14;
        tVar.getClass();
        this.b = tVar;
        this.f12623c = map;
    }

    public e(androidx.work.impl.l lVar) {
        this.f12622a = 5;
        this.b = lVar;
        this.f12623c = new Object();
    }

    public e(com.moengage.core.internal.model.t tVar) {
        this.f12622a = 11;
        tVar.getClass();
        this.b = tVar;
        this.f12623c = new Object();
    }

    public e(j2 j2Var) {
        this.f12622a = 4;
        this.b = j2Var;
        i2 i2Var = new i2();
        i2Var.f11478a = 0;
        this.f12623c = i2Var;
    }
}
