package in.swiggy.android.widget.discovery.facets.compose;

import androidx.compose.animation.core.a0;
import androidx.compose.animation.core.w1;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import com.google.mlkit.common.MlKitException;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class n implements kotlin.jvm.functions.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f70706a;
    public final /* synthetic */ Function2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.discovery.facets.compose.kit.k f70707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f70708d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.f f70709e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d0 f70710f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h1 f70711g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Function2 f70712h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.c f70713i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f70714j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dls.imageloading.a f70715k;

    public n(List list, Function2 function2, in.swiggy.android.widget.discovery.facets.compose.kit.k kVar, boolean z, kotlin.jvm.functions.f fVar, d0 d0Var, h1 h1Var, Function2 function3, kotlin.jvm.functions.c cVar, float f2, in.swiggy.android.dls.imageloading.a aVar) {
        this.f70706a = list;
        this.b = function2;
        this.f70707c = kVar;
        this.f70708d = z;
        this.f70709e = fVar;
        this.f70710f = d0Var;
        this.f70711g = h1Var;
        this.f70712h = function3;
        this.f70713i = cVar;
        this.f70714j = f2;
        this.f70715k = aVar;
    }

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
    @Override // kotlin.jvm.functions.d
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i2;
        androidx.compose.foundation.lazy.d dVar = (androidx.compose.foundation.lazy.d) obj;
        int iIntValue = ((Number) obj2).intValue();
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i2 = (((i0) mVar).g(dVar) ? 4 : 2) | iIntValue2;
        } else {
            i2 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i2 |= ((i0) mVar).e(iIntValue) ? 32 : 16;
        }
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(i2 & 1, (i2 & 147) != 146)) {
            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = (in.swiggy.android.widget.discovery.facets.compose.kit.b) this.f70706a.get(iIntValue);
            i0Var.j0(514420530);
            w1 w1VarI = ((Boolean) this.f70711g.getValue()).booleanValue() ? androidx.compose.animation.core.c.i(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE, 0, a0.f2462a, 2) : null;
            dVar.getClass();
            androidx.compose.ui.q qVarC = androidx.compose.ui.n.b;
            androidx.compose.ui.q nVar = w1VarI == null ? qVarC : new androidx.compose.foundation.lazy.layout.n(null, w1VarI, null);
            in.swiggy.android.widget.discovery.facets.compose.kit.k kVar = this.f70707c;
            Function2 function2 = this.b;
            if (function2 != null) {
                i0Var.j0(514722221);
                String str = bVar.f70641a;
                boolean zG = i0Var.g(function2) | i0Var.g(kVar) | i0Var.g(bVar);
                Object objU = i0Var.U();
                if (zG || objU == androidx.compose.runtime.l.f6605a) {
                    objU = new l(function2, kVar, bVar, 0);
                    i0Var.t0(objU);
                }
                qVarC = in.swiggy.android.widget.compose.kit.d0.c(qVarC, str, null, (Function0) objU, 6);
                i0Var.s(false);
            } else {
                i0Var.j0(-1645960216);
                i0Var.s(false);
            }
            androidx.compose.ui.q qVarThen = nVar.then(qVarC);
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(638947346, new m(bVar, qVarThen, this.f70712h, kVar, this.f70713i, this.f70714j, this.f70715k), i0Var);
            boolean z = this.f70708d;
            kotlin.jvm.functions.f fVar = this.f70709e;
            if (z) {
                i0Var.j0(515869624);
                p0 p0Var = kVar.f70687e;
                String str2 = bVar.y;
                if (str2 == null) {
                    str2 = bVar.f70641a;
                }
                i0Var.g0(-1645920224, i0Var.L(p0Var, str2));
                if (fVar != null) {
                    i0Var.j0(-1645916967);
                    this.f70709e.z(bVar, qVarThen, this.f70710f, fVarD, i0Var, 3072);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1645914352);
                    fVarD.invoke(i0Var, 6);
                    i0Var.s(false);
                }
                i0Var.s(false);
                i0Var.s(false);
            } else {
                i0Var.j0(516320426);
                if (fVar != null) {
                    i0Var.j0(-1645911207);
                    this.f70709e.z(bVar, qVarThen, this.f70710f, fVarD, i0Var, 3072);
                    i0Var.s(false);
                } else {
                    i0Var.j0(-1645908720);
                    fVarD.invoke(i0Var, 6);
                    i0Var.s(false);
                }
                i0Var.s(false);
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
