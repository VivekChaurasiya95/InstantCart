package in.swiggy.android.compose.search.result.filters;

import android.view.View;
import androidx.compose.runtime.h1;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class v implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36846a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f36847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f36848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f36849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f36850f;

    public /* synthetic */ v(View view, Haptic haptic, h1 h1Var, h1 h1Var2, h1 h1Var3) {
        this.f36846a = 21;
        this.b = view;
        this.f36847c = haptic;
        this.f36848d = h1Var;
        this.f36849e = h1Var2;
        this.f36850f = h1Var3;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x028e  */
    /* JADX WARN: Code duplicated, block: B:123:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:132:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:134:0x0301  */
    /* JADX WARN: Code duplicated, block: B:137:0x0308  */
    /* JADX WARN: Code duplicated, block: B:166:0x036a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0370  */
    /* JADX WARN: Code duplicated, block: B:171:0x037a  */
    /* JADX WARN: Code duplicated, block: B:180:0x0394  */
    /* JADX WARN: Code duplicated, block: B:183:0x039e  */
    /* JADX WARN: Code duplicated, block: B:185:0x03af  */
    /* JADX WARN: Code duplicated, block: B:186:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:188:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:200:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:276:0x053a A[PHI: r12
  0x053a: PHI (r12v40 java.lang.String) = (r12v30 java.lang.String), (r12v33 java.lang.String), (r12v36 java.lang.String), (r12v41 java.lang.String) binds: [B:283:0x054c, B:292:0x0563, B:301:0x057a, B:274:0x0537] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:277:0x053d  */
    /* JADX WARN: Code duplicated, block: B:282:0x054a  */
    /* JADX WARN: Code duplicated, block: B:284:0x054e  */
    /* JADX WARN: Code duplicated, block: B:291:0x0561  */
    /* JADX WARN: Code duplicated, block: B:293:0x0565  */
    /* JADX WARN: Code duplicated, block: B:300:0x0578  */
    /* JADX WARN: Code duplicated, block: B:302:0x057c  */
    /* JADX WARN: Code duplicated, block: B:325:0x0610  */
    /* JADX WARN: Code duplicated, block: B:327:0x061a  */
    /* JADX WARN: Code duplicated, block: B:330:0x0625  */
    /* JADX WARN: Code duplicated, block: B:333:0x0635  */
    /* JADX WARN: Code duplicated, block: B:563:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:565:0x0288 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:568:0x0641 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:580:0x038e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x03cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x03c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:591:0x0398 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x0648 A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v60 java.lang.Object, still in use, count: 2, list:
          (r13v60 java.lang.Object) from 0x0364: PHI (r13 I:??) = (r13v45 java.lang.Object), (r13v60 java.lang.Object) binds: [B:162:0x0363, B:577:0x0364] A[DONT_GENERATE, DONT_INLINE]
          (r13v60 java.lang.Object) from 0x035a: CHECK_CAST (in.swiggy.android.repositories.cart.services.MroCartEntry) (r13v60 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 2956
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.compose.search.result.filters.v.invoke():java.lang.Object");
    }

    public /* synthetic */ v(in.swiggy.android.composer.feature.referral.data.e0 e0Var, Function2 function2, h1 h1Var, String str, Function1 function1) {
        this.f36846a = 2;
        this.b = e0Var;
        this.f36847c = function2;
        this.f36848d = h1Var;
        this.f36850f = str;
        this.f36849e = function1;
    }

    public /* synthetic */ v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i2) {
        this.f36846a = i2;
        this.b = obj;
        this.f36847c = obj2;
        this.f36850f = obj3;
        this.f36848d = obj4;
        this.f36849e = obj5;
    }

    public /* synthetic */ v(Function0 function0, in.swiggy.android.widget.discovery.facets.compose.kit.c cVar, u uVar, h1 h1Var, h1 h1Var2) {
        this.f36846a = 1;
        this.b = function0;
        this.f36850f = cVar;
        this.f36847c = uVar;
        this.f36848d = h1Var;
        this.f36849e = h1Var2;
    }

    public /* synthetic */ v(Function1 function1, Function2 function2, in.swiggy.android.composer.feature.referral.data.b bVar, String str, h1 h1Var) {
        this.f36846a = 3;
        this.b = function1;
        this.f36847c = function2;
        this.f36850f = bVar;
        this.f36849e = str;
        this.f36848d = h1Var;
    }
}
