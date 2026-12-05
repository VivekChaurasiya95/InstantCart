package in.swiggy.android.dagger;

import android.os.Bundle;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class t8 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40347a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t8(Object obj, int i2) {
        this.f40347a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX WARN: Code duplicated, block: B:12:0x0046  */
    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0057  */
    /* JADX WARN: Code duplicated, block: B:16:0x005c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0062  */
    /* JADX WARN: Code duplicated, block: B:21:0x0098  */
    /* JADX WARN: Code duplicated, block: B:22:0x009c  */
    /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:35:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:44:0x011b  */
    /* JADX WARN: Code duplicated, block: B:45:0x011e  */
    /* JADX WARN: Code duplicated, block: B:53:0x015e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0160  */
    /* JADX WARN: Code duplicated, block: B:59:0x0184  */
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
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.ui.n nVar;
        androidx.compose.ui.q qVarA;
        in.swiggy.android.dls.compose.minorActionButton.b bVar;
        boolean zEquals;
        Object obj3;
        Object obj4;
        androidx.compose.ui.q qVarL;
        int iHashCode;
        Function0 function0;
        androidx.compose.runtime.i0 i0Var;
        Function2 function2;
        in.swiggy.android.dls.compose.minorActionButton.i iVar;
        in.swiggy.android.dls.compose.minorActionButton.e eVar;
        boolean z;
        TextColor textColor;
        TextStyleV2 textStyleV2;
        in.swiggy.android.dls.compose.minorActionButton.i iVar2;
        boolean z2;
        int i2 = this.f40347a;
        Object obj5 = this.b;
        switch (i2) {
            case 0:
                Bundle bundle = (Bundle) obj2;
                ((String) obj).getClass();
                bundle.getClass();
                if (bundle.getBoolean("menu_refresh_request")) {
                    ((Function0) obj5).invoke();
                }
                return Unit.f87273a;
            default:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                in.swiggy.android.dls.compose.minorActionButton.a aVar = (in.swiggy.android.dls.compose.minorActionButton.a) obj5;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar;
                    if (i0Var2.I()) {
                        i0Var2.c0();
                    } else {
                        androidx.compose.foundation.text.contextmenu.internal.n nVar2 = new androidx.compose.foundation.text.contextmenu.internal.n(aVar, 5);
                        nVar = androidx.compose.ui.n.b;
                        qVarA = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), nVar2);
                        qVarA.getClass();
                        bVar = in.swiggy.android.dls.compose.minorActionButton.b.f44446a;
                        zEquals = bVar.equals(bVar);
                        obj3 = in.swiggy.android.dls.compose.minorActionButton.d.f44448a;
                        obj4 = in.swiggy.android.dls.compose.minorActionButton.c.f44447a;
                        if (zEquals) {
                            qVarL = androidx.compose.foundation.layout.k.l(qVarA, 12.0f, 14.0f);
                        } else {
                            if (bVar.equals(obj4)) {
                                if (bVar.equals(obj3)) {
                                    qVarL = androidx.compose.foundation.layout.k.l(qVarA, 8.0f, 6.0f);
                                } else {
                                    androidx.work.impl.model.p.j();
                                }
                                return null;
                            }
                            qVarL = androidx.compose.foundation.layout.k.l(qVarA, 8.0f, 8.0f);
                        }
                        androidx.compose.ui.q qVarThen = qVarA.then(qVarL);
                        androidx.compose.foundation.layout.i2 i2VarA = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, mVar, 54);
                        androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar;
                        iHashCode = Long.hashCode(i0Var3.T);
                        androidx.compose.runtime.internal.k kVarM = i0Var3.m();
                        androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(mVar, qVarThen);
                        androidx.compose.ui.node.g.N0.getClass();
                        function0 = androidx.compose.ui.node.f.b;
                        i0Var = (androidx.compose.runtime.i0) mVar;
                        i0Var.n0();
                        if (i0Var.S) {
                            i0Var.l(function0);
                        } else {
                            i0Var.w0();
                        }
                        androidx.compose.runtime.j.r(mVar, i2VarA, androidx.compose.ui.node.f.f7797g);
                        androidx.compose.runtime.j.r(mVar, kVarM, androidx.compose.ui.node.f.f7796f);
                        function2 = androidx.compose.ui.node.f.f7800j;
                        if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iHashCode))) {
                            defpackage.w.A(iHashCode, i0Var, iHashCode, function2);
                        }
                        androidx.compose.runtime.j.r(mVar, qVarD, androidx.compose.ui.node.f.f7794d);
                        iVar = aVar.f44442c;
                        eVar = aVar.f44441a;
                        i0Var.j0(-1083171645);
                        if (iVar == null) {
                            z = false;
                        } else {
                            z = false;
                            in.swiggy.android.discovery.services.b0.g(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.discovery.services.b0.n(mVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), iVar, eVar, mVar, 0);
                        }
                        i0Var.s(z);
                        String str = aVar.b;
                        if (eVar.equals(in.swiggy.android.dls.compose.minorActionButton.f.f44450c)) {
                            textColor = TextColor.TEXT_COLOR_DISABLED;
                        } else {
                            textColor = (eVar.equals(in.swiggy.android.dls.compose.minorActionButton.g.f44451c) && eVar.equals(in.swiggy.android.dls.compose.minorActionButton.h.f44452c)) ? TextColor.TEXT_COLOR_MED_EMPHASIS : TextColor.TEXT_COLOR_MED_EMPHASIS;
                        }
                        if (bVar.equals(bVar)) {
                            textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                        } else {
                            if (!bVar.equals(obj4) && !bVar.equals(obj3)) {
                                androidx.work.impl.model.p.j();
                                return null;
                            }
                            textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                        }
                        com.facebook.internal.x.g(str, textStyleV2, textColor, null, 1, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, mVar, 24576, 0, 8136);
                        iVar2 = aVar.f44443d;
                        i0Var.j0(-1083156507);
                        if (iVar2 == null) {
                            z2 = false;
                        } else {
                            z2 = false;
                            in.swiggy.android.discovery.services.b0.g(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.discovery.services.b0.n(mVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), iVar2, eVar, mVar, 0);
                        }
                        i0Var.s(z2);
                        i0Var.s(true);
                    }
                } else {
                    androidx.compose.foundation.text.contextmenu.internal.n nVar3 = new androidx.compose.foundation.text.contextmenu.internal.n(aVar, 5);
                    nVar = androidx.compose.ui.n.b;
                    qVarA = androidx.compose.ui.j.a(nVar, androidx.compose.ui.platform.t1.a(), nVar3);
                    qVarA.getClass();
                    bVar = in.swiggy.android.dls.compose.minorActionButton.b.f44446a;
                    zEquals = bVar.equals(bVar);
                    obj3 = in.swiggy.android.dls.compose.minorActionButton.d.f44448a;
                    obj4 = in.swiggy.android.dls.compose.minorActionButton.c.f44447a;
                    if (zEquals) {
                        qVarL = androidx.compose.foundation.layout.k.l(qVarA, 12.0f, 14.0f);
                    } else {
                        if (bVar.equals(obj4)) {
                            if (bVar.equals(obj3)) {
                                qVarL = androidx.compose.foundation.layout.k.l(qVarA, 8.0f, 6.0f);
                            } else {
                                androidx.work.impl.model.p.j();
                            }
                            return null;
                        }
                        qVarL = androidx.compose.foundation.layout.k.l(qVarA, 8.0f, 8.0f);
                    }
                    androidx.compose.ui.q qVarThen2 = qVarA.then(qVarL);
                    androidx.compose.foundation.layout.i2 i2VarA2 = androidx.compose.foundation.layout.g2.a(androidx.compose.foundation.layout.k.f3589e, androidx.compose.ui.b.f6888k, mVar, 54);
                    androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar;
                    iHashCode = Long.hashCode(i0Var4.T);
                    androidx.compose.runtime.internal.k kVarM2 = i0Var4.m();
                    androidx.compose.ui.q qVarD2 = androidx.compose.ui.j.d(mVar, qVarThen2);
                    androidx.compose.ui.node.g.N0.getClass();
                    function0 = androidx.compose.ui.node.f.b;
                    i0Var = (androidx.compose.runtime.i0) mVar;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(mVar, i2VarA2, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(mVar, kVarM2, androidx.compose.ui.node.f.f7796f);
                    function2 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S) {
                        defpackage.w.A(iHashCode, i0Var, iHashCode, function2);
                    } else {
                        defpackage.w.A(iHashCode, i0Var, iHashCode, function2);
                    }
                    androidx.compose.runtime.j.r(mVar, qVarD2, androidx.compose.ui.node.f.f7794d);
                    iVar = aVar.f44442c;
                    eVar = aVar.f44441a;
                    i0Var.j0(-1083171645);
                    if (iVar == null) {
                        z = false;
                    } else {
                        z = false;
                        in.swiggy.android.discovery.services.b0.g(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.discovery.services.b0.n(mVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 11), iVar, eVar, mVar, 0);
                    }
                    i0Var.s(z);
                    String str2 = aVar.b;
                    if (eVar.equals(in.swiggy.android.dls.compose.minorActionButton.f.f44450c)) {
                        textColor = TextColor.TEXT_COLOR_DISABLED;
                    } else if (eVar.equals(in.swiggy.android.dls.compose.minorActionButton.g.f44451c)) {
                        textColor = TextColor.TEXT_COLOR_MED_EMPHASIS;
                    }
                    if (bVar.equals(bVar)) {
                        textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                    } else {
                        if (!bVar.equals(obj4)) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        textStyleV2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                    }
                    com.facebook.internal.x.g(str2, textStyleV2, textColor, null, 1, new androidx.compose.ui.text.style.j(3), 0, false, null, false, null, null, null, mVar, 24576, 0, 8136);
                    iVar2 = aVar.f44443d;
                    i0Var.j0(-1083156507);
                    if (iVar2 == null) {
                        z2 = false;
                    } else {
                        z2 = false;
                        in.swiggy.android.discovery.services.b0.g(androidx.compose.foundation.layout.k.o(nVar, in.swiggy.android.discovery.services.b0.n(mVar), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14), iVar2, eVar, mVar, 0);
                    }
                    i0Var.s(z2);
                    i0Var.s(true);
                }
                return Unit.f87273a;
        }
    }
}
