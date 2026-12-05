package in.swiggy.android.widget.page.section.navigator.compose;

import android.view.View;
import androidx.compose.material.r0;
import androidx.compose.material.x4;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import androidx.transition.h;
import com.facebook.appevents.codeless.i;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.utils.toolargetool.d;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.page.section.navigator.compose.kit.e;
import in.swiggy.android.widget.presearchquery.compose.PreSearchQueryPresentation;
import in.swiggy.android.widget.presearchquery.compose.b0;
import in.swiggy.android.widget.presearchquery.compose.d0;
import in.swiggy.android.widget.presearchquery.compose.f0;
import in.swiggy.android.widget.presearchquery.compose.n;
import in.swiggy.android.widget.rig.compose.i1;
import in.swiggy.android.widget.rig.compose.kit.RigRestaurantCardCarouselChangeSource;
import in.swiggy.android.widget.rig.compose.kit.b1;
import in.swiggy.android.widget.rig.compose.kit.c1;
import in.swiggy.android.widget.rig.compose.kit.g;
import in.swiggy.android.widget.rig.compose.kit.v1;
import in.swiggy.android.widget.rig.compose.kit.z;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.android.widget.rig.compose.t0;
import in.swiggy.android.widget.searchsuggestion.loading.compose.k;
import in.swiggy.android.widget.stacked.widget.compose.o;
import in.swiggy.android.widget.stacked.widget.compose.v;
import java.util.List;
import kotlin.Unit;
import kotlin.f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f76029a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f76030c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f76031d;

    public /* synthetic */ c(int i2, int i3, q qVar, Object obj, f fVar) {
        this.f76029a = i3;
        this.f76030c = obj;
        this.b = qVar;
        this.f76031d = fVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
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
        int i2 = this.f76029a;
        Object obj3 = l.f6605a;
        Object[] objArr = 0;
        Object obj4 = this.b;
        Object obj5 = this.f76031d;
        Object obj6 = this.f76030c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                d.e((e) obj6, (y) obj5, (q) obj4, (m) obj, j.t(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.discovery.viewmodels.l.c((in.swiggy.android.widget.presearchquery.compose.b) obj6, (Function0) obj5, (q) obj4, (m) obj, j.t(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.griddishfirst.view.di.a.h((Function0) obj6, (f0) obj5, (q) obj4, (m) obj, j.t(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                b0.c((n) obj6, (PreSearchQueryPresentation) obj5, (Function0) obj4, (m) obj, j.t(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                b0.i((n) obj6, (Function0) obj5, (q) obj4, (m) obj, j.t(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                b0.h((d0) obj6, (q) obj4, (Function2) obj5, (m) obj, j.t(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rating.item.compose.b.a((in.swiggy.android.widget.rating.item.compose.kit.d) obj6, (Function1) obj5, (q) obj4, (m) obj, j.t(1));
                break;
            case 7:
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) obj6;
                r0 r0Var = (r0) obj5;
                androidx.compose.foundation.shape.f fVar = (androidx.compose.foundation.shape.f) obj4;
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    x4 x4Var = x4.f6075a;
                    float f2 = in.swiggy.android.widget.rating.item.compose.b.b;
                    x4Var.a(true, false, lVar, r0Var, fVar, f2, f2, i0Var, 14352822, 0);
                } else {
                    i0Var.c0();
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                in.swiggy.android.instamart_widgets.di.b.g((in.swiggy.android.widget.rdp.footer.compose.kit.c) obj6, (y) obj5, (q) obj4, (m) obj, j.t(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.restaurant.license.compose.c.f((in.swiggy.android.widget.restaurant.license.compose.kit.b) obj6, (q) obj4, (Function0) obj5, (m) obj, j.t(1));
                break;
            case 10:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rig.compose.q.d((in.swiggy.android.widget.rig.compose.kit.c) obj6, (Function0) obj5, (Function0) obj4, (m) obj, j.t(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rig.compose.q.f((in.swiggy.android.widget.rig.compose.kit.l) obj6, (String) obj5, (q) obj4, (m) obj, j.t(385));
                break;
            case 12:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rig.compose.q.c((g) obj6, (k0) obj5, (Function0) obj4, (m) obj, j.t(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                t0.b((in.swiggy.android.widget.rig.compose.kit.d0) obj6, (Function1) obj5, (q) obj4, (m) obj, j.t(1));
                break;
            case 14:
                Integer num = (Integer) obj;
                int iIntValue2 = num.intValue();
                RigRestaurantCardCarouselChangeSource rigRestaurantCardCarouselChangeSource = (RigRestaurantCardCarouselChangeSource) obj2;
                rigRestaurantCardCarouselChangeSource.getClass();
                ((h1) obj4).setValue(num);
                ((Function1) obj6).invoke(new in.swiggy.android.widget.rig.compose.kit.y(iIntValue2, rigRestaurantCardCarouselChangeSource));
                ((c1) obj5).f77668l.invoke(new z(iIntValue2, rigRestaurantCardCarouselChangeSource));
                break;
            case 15:
                in.swiggy.android.widget.rig.compose.kit.k0 k0Var = (in.swiggy.android.widget.rig.compose.kit.k0) obj6;
                View view = (View) obj5;
                Function1 function1 = (Function1) obj4;
                m mVar2 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    boolean zI = i0Var2.i(view) | i0Var2.g(function1);
                    Object objU = i0Var2.U();
                    if (zI || objU == obj3) {
                        objU = new q0(objArr == true ? 1 : 0, view, function1);
                        i0Var2.t0(objU);
                    }
                    t0.q(k0Var, (Function1) objU, i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
            case 16:
                b1 b1Var = (b1) obj6;
                View view2 = (View) obj5;
                Function1 function2 = (Function1) obj4;
                m mVar3 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    boolean zI2 = i0Var3.i(view2) | i0Var3.g(function2);
                    Object objU2 = i0Var3.U();
                    if (zI2 || objU2 == obj3) {
                        objU2 = new in.swiggy.android.widget.compact.item.compose.e(15, view2, function2);
                        i0Var3.t0(objU2);
                    }
                    t0.s(b1Var, (Function0) objU2, i0Var3, 0);
                } else {
                    i0Var3.c0();
                }
                break;
            case 17:
                ((Integer) obj2).getClass();
                i1.e((v1) obj6, (k0) obj5, (Function0) obj4, (m) obj, j.t(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                i.j((in.swiggy.android.widget.search.error.compose.a) obj6, (Function0) obj5, (q) obj4, (m) obj, j.t(1));
                break;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.searchlanding.loading.compose.j.d((in.swiggy.android.widget.searchlanding.loading.compose.f) obj6, (Function1) obj5, (q) obj4, (m) obj, j.t(385));
                break;
            case 20:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.m((in.swiggy.android.widget.searchsuggestion.itemnew.compose.l) obj6, (Function0) obj5, (q) obj4, (m) obj, j.t(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.rxcards.view.di.b.s((in.swiggy.android.widget.searchsuggestion.itemnew.compose.l) obj6, (String) obj5, (q) obj4, (m) obj, j.t(1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.searchsuggestion.loading.compose.l.d((k) obj6, (Function1) obj5, (q) obj4, (m) obj, j.t(385));
                break;
            case 23:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.searchsuggestion.nudge.compose.g.c((in.swiggy.android.widget.searchsuggestion.nudge.compose.b) obj6, (Function0) obj5, (q) obj4, (m) obj, j.t(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.list.expandable.cta.di.a.h((in.swiggy.android.widget.searchsuggestion.showall.v2.compose.c) obj6, (Function0) obj5, (q) obj4, (m) obj, j.t(1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.f.a((in.swiggy.android.widget.searchsuggestion.tooltip.v2.compose.c) obj6, (Function0) obj5, (q) obj4, (m) obj, j.t(1));
                break;
            case 26:
                List<in.swiggy.android.widget.stacked.widget.compose.kit.g> list = (List) obj6;
                String str = (String) obj5;
                Function1 function3 = (Function1) obj4;
                m mVar4 = (m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    for (in.swiggy.android.widget.stacked.widget.compose.kit.g gVar : list) {
                        boolean zE = Intrinsics.e(gVar.f78464a, str);
                        boolean zG = i0Var4.g(function3) | i0Var4.g(gVar);
                        Object objU3 = i0Var4.U();
                        if (zG || objU3 == obj3) {
                            objU3 = new o(function3, gVar, 0);
                            i0Var4.t0(objU3);
                        }
                        v.h(gVar, zE, (Function0) objU3, null, false, i0Var4, 0, 24);
                    }
                } else {
                    i0Var4.c0();
                }
                break;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                in.swiggy.android.widget.stacked.widget.compose.kit.q qVar = (in.swiggy.android.widget.stacked.widget.compose.kit.q) obj6;
                y yVar = (y) obj5;
                in.swiggy.android.widget.masthead.compose.a aVar = (in.swiggy.android.widget.masthead.compose.a) obj4;
                m mVar5 = (m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                i0 i0Var5 = (i0) mVar5;
                if (i0Var5.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    v.v(qVar, yVar, aVar.b, i0Var5, 0);
                } else {
                    i0Var5.c0();
                }
                break;
            case 28:
                ((Integer) obj2).getClass();
                h.o((in.swiggy.android.widget.staggered.grid.compose.kit.h) obj6, (y) obj5, (q) obj4, (m) obj, j.t(1));
                break;
            default:
                ((Integer) obj2).getClass();
                h.n((in.swiggy.android.widget.staggered.grid.compose.kit.d) obj6, (BusinessLine) obj5, (q) obj4, (m) obj, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(int i2, Object obj, Object obj2, Object obj3) {
        this.f76029a = i2;
        this.f76030c = obj;
        this.f76031d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f76029a = i3;
        this.f76030c = obj;
        this.f76031d = obj2;
        this.b = obj3;
    }
}
