package in.swiggy.android.widget.grid.compose.factory;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.grid.compose.GridContentAlignmentUi;
import in.swiggy.android.widget.grid.compose.a0;
import in.swiggy.android.widget.grid.compose.c0;
import in.swiggy.android.widget.grid.compose.h0;
import in.swiggy.android.widget.grid.compose.i1;
import in.swiggy.android.widget.grid.compose.k1;
import in.swiggy.android.widget.grid.compose.o;
import in.swiggy.android.widget.grid.compose.p;
import in.swiggy.android.widget.grid.compose.q;
import in.swiggy.android.widget.grid.compose.r;
import in.swiggy.android.widget.grid.compose.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class GridComposeWidgetFactory$createItemSlot$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.compose.kit.b, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        c0 c0Var;
        boolean z;
        in.swiggy.android.widget.compose.kit.b bVar = (in.swiggy.android.widget.compose.kit.b) obj;
        bVar.getClass();
        w wVar = (w) this.receiver;
        q0 q0Var = wVar.o;
        if (!wVar.f71776m && ((Boolean) wVar.f71768e.f69887l.invoke()).booleanValue()) {
            if (bVar.equals(r.f71731a)) {
                Object value = q0Var.getValue();
                i1 i1Var = value instanceof i1 ? (i1) value : null;
                if (i1Var != null && (c0Var = i1Var.I) != null && (z = c0Var.v)) {
                    boolean z2 = !c0Var.w;
                    String str = c0Var.f71526a;
                    String str2 = c0Var.b;
                    String str3 = c0Var.f71527c;
                    String str4 = c0Var.f71528d;
                    String str5 = c0Var.f71529e;
                    in.swiggy.android.widget.griddishfirst.view.di.a aVar = c0Var.f71530f;
                    in.swiggy.android.widget.griddishfirst.view.di.a aVar2 = c0Var.f71531g;
                    String str6 = c0Var.f71532h;
                    String str7 = c0Var.f71533i;
                    String str8 = c0Var.f71534j;
                    String str9 = c0Var.f71535k;
                    TextStyleV2 textStyleV2 = c0Var.f71536l;
                    TextStyleV2 textStyleV3 = c0Var.f71537m;
                    TextColor textColor = c0Var.n;
                    TextColor textColor2 = c0Var.o;
                    h0 h0Var = c0Var.p;
                    float f2 = c0Var.q;
                    String str10 = c0Var.r;
                    GridContentAlignmentUi gridContentAlignmentUi = c0Var.s;
                    boolean z3 = c0Var.t;
                    a0 a0Var = c0Var.u;
                    String str11 = c0Var.x;
                    k1 k1Var = c0Var.y;
                    boolean z4 = c0Var.z;
                    boolean z5 = c0Var.A;
                    String str12 = c0Var.B;
                    boolean z6 = c0Var.C;
                    textStyleV2.getClass();
                    textStyleV3.getClass();
                    textColor.getClass();
                    textColor2.getClass();
                    gridContentAlignmentUi.getClass();
                    q0Var.l(null, i1.n(i1Var, null, new c0(str, str2, str3, str4, str5, aVar, aVar2, str6, str7, str8, str9, textStyleV2, textStyleV3, textColor, textColor2, h0Var, f2, str10, gridContentAlignmentUi, z3, a0Var, z, z2, str11, k1Var, z4, z5, str12, z6), null, -1, 59));
                }
            } else if (bVar instanceof q) {
                wVar.g(((q) bVar).f71717a);
            } else if (bVar instanceof o) {
                wVar.g(((o) bVar).f71687a);
            } else if (bVar instanceof p) {
                wVar.g(((p) bVar).f71700a);
            }
        }
        return Unit.f87273a;
    }
}
