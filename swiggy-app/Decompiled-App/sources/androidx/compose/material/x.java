package androidx.compose.material;

import androidx.compose.runtime.i0;
import defpackage.w;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6055a = 1;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f6056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f6057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6059f;

    public /* synthetic */ x(androidx.compose.ui.q qVar, in.swiggy.address.v5.ui.k kVar, boolean z, in.swiggy.address.v5.actionHandler.a aVar, boolean z2) {
        this.b = qVar;
        this.f6058e = kVar;
        this.f6056c = z;
        this.f6059f = aVar;
        this.f6057d = z2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f6055a;
        Object obj3 = this.b;
        Object obj4 = this.f6059f;
        Object obj5 = this.f6058e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                f0.e(this.f6056c, (Function1) obj5, (androidx.compose.ui.q) obj3, this.f6057d, (n0) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(385));
                break;
            case 1:
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj3;
                final in.swiggy.address.v5.ui.k kVar = (in.swiggy.address.v5.ui.k) obj5;
                final in.swiggy.address.v5.actionHandler.a aVar = (in.swiggy.address.v5.actionHandler.a) obj4;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.foundation.layout.a0 a0VarA = androidx.compose.foundation.layout.z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVar);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    Boolean boolValueOf = Boolean.valueOf(kVar.f29059c);
                    Object objU = i0Var.U();
                    if (objU == androidx.compose.runtime.l.f6605a) {
                        objU = new com.mixpanel.android.sessionreplay.models.a(25);
                        i0Var.t0(objU);
                    }
                    final boolean z = this.f6056c;
                    final boolean z2 = this.f6057d;
                    androidx.compose.animation.f.b(boolValueOf, null, (Function1) objU, null, "Info card Animation", null, androidx.compose.runtime.internal.g.d(-1482644663, new kotlin.jvm.functions.d() { // from class: in.swiggy.address.v5.ui.map.e
                        @Override // kotlin.jvm.functions.d
                        public final Object invoke(Object obj6, Object obj7, Object obj8, Object obj9) {
                            boolean zBooleanValue = ((Boolean) obj7).booleanValue();
                            androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj8;
                            ((Integer) obj9).getClass();
                            ((androidx.compose.animation.h) obj6).getClass();
                            boolean z3 = z;
                            if (zBooleanValue) {
                                i0 i0Var2 = (i0) mVar2;
                                i0Var2.j0(1107623020);
                                c.e(0, i0Var2, z3);
                                i0Var2.s(false);
                            } else {
                                if (zBooleanValue) {
                                    throw w.y(1107622112, (i0) mVar2, false);
                                }
                                i0 i0Var3 = (i0) mVar2;
                                i0Var3.j0(1107625380);
                                c.d(kVar, aVar, z2, z3, i0Var3, 0);
                                i0Var3.s(false);
                            }
                            return Unit.f87273a;
                        }
                    }, i0Var), i0Var, 1597824, 42);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.compose.instamart.giftcard.customization.ui.n.a((String) obj5, this.f6056c, this.f6057d, (Function0) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.discovery.facets.compose.q.a((String) obj5, this.f6056c, (Integer) obj3, (in.swiggy.android.widget.discovery.facets.compose.kit.e) obj4, this.f6057d, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rdg.compose.f.e((String) obj5, (String) obj4, this.f6056c, this.f6057d, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.stacked.widget.compose.v.e((in.swiggy.android.widget.stacked.widget.compose.kit.g) obj5, this.f6056c, (Function0) obj4, (androidx.compose.ui.q) obj3, this.f6057d, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.dls.im.componentkit.items.compose.c.e((String) obj5, (TextColor) obj4, (androidx.compose.ui.q) obj3, this.f6056c, this.f6057d, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(24625));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ x(in.swiggy.android.widget.stacked.widget.compose.kit.g gVar, boolean z, Function0 function0, androidx.compose.ui.q qVar, boolean z2, int i2) {
        this.f6058e = gVar;
        this.f6056c = z;
        this.f6059f = function0;
        this.b = qVar;
        this.f6057d = z2;
    }

    public /* synthetic */ x(String str, TextColor textColor, androidx.compose.ui.q qVar, boolean z, boolean z2, int i2) {
        this.f6058e = str;
        this.f6059f = textColor;
        this.b = qVar;
        this.f6056c = z;
        this.f6057d = z2;
    }

    public /* synthetic */ x(String str, String str2, boolean z, boolean z2, androidx.compose.ui.q qVar, int i2) {
        this.f6058e = str;
        this.f6059f = str2;
        this.f6056c = z;
        this.f6057d = z2;
        this.b = qVar;
    }

    public /* synthetic */ x(String str, boolean z, Integer num, in.swiggy.android.widget.discovery.facets.compose.kit.e eVar, boolean z2, int i2) {
        this.f6058e = str;
        this.f6056c = z;
        this.b = num;
        this.f6059f = eVar;
        this.f6057d = z2;
    }

    public /* synthetic */ x(String str, boolean z, boolean z2, Function0 function0, androidx.compose.ui.q qVar, int i2) {
        this.f6058e = str;
        this.f6056c = z;
        this.f6057d = z2;
        this.f6059f = function0;
        this.b = qVar;
    }

    public /* synthetic */ x(boolean z, Function1 function1, androidx.compose.ui.q qVar, boolean z2, n0 n0Var, int i2) {
        this.f6056c = z;
        this.f6058e = function1;
        this.b = qVar;
        this.f6057d = z2;
        this.f6059f = n0Var;
    }
}
