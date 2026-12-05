package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ d2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y f7931c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1(d2 d2Var, y yVar) {
        super(0);
        this.b = d2Var;
        this.f7931c = yVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        androidx.compose.ui.semantics.t tVar;
        androidx.compose.ui.node.f0 f0Var;
        d2 d2Var = this.b;
        androidx.compose.ui.semantics.l lVar = d2Var.f8022e;
        androidx.compose.ui.semantics.l lVar2 = d2Var.f8023f;
        Float f2 = d2Var.f8020c;
        Float f3 = d2Var.f8021d;
        float fFloatValue = (lVar == null || f2 == null) ? 0.0f : ((Number) lVar.f8228a.invoke()).floatValue() - f2.floatValue();
        float fFloatValue2 = (lVar2 == null || f3 == null) ? 0.0f : ((Number) lVar2.f8228a.invoke()).floatValue() - f3.floatValue();
        if (fFloatValue != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || fFloatValue2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            int i2 = d2Var.f8019a;
            y yVar = this.f7931c;
            int iR = yVar.r(i2);
            androidx.compose.ui.semantics.u uVar = (androidx.compose.ui.semantics.u) yVar.j().b(yVar.f8167h);
            if (uVar != null) {
                try {
                    androidx.core.view.accessibility.e eVar = yVar.f8169j;
                    if (eVar != null) {
                        eVar.f9883a.setBoundsInScreen(yVar.b(uVar));
                    }
                } catch (IllegalStateException unused) {
                }
            }
            androidx.compose.ui.semantics.u uVar2 = (androidx.compose.ui.semantics.u) yVar.j().b(yVar.f8168i);
            if (uVar2 != null) {
                try {
                    androidx.core.view.accessibility.e eVar2 = yVar.f8170k;
                    if (eVar2 != null) {
                        eVar2.f9883a.setBoundsInScreen(yVar.b(uVar2));
                    }
                } catch (IllegalStateException unused2) {
                }
            }
            yVar.f8161a.invalidate();
            androidx.compose.ui.semantics.u uVar3 = (androidx.compose.ui.semantics.u) yVar.j().b(iR);
            if (uVar3 != null && (tVar = uVar3.f8251a) != null && (f0Var = tVar.f8247c) != null) {
                if (lVar != null) {
                    yVar.f8172m.i(iR, lVar);
                }
                if (lVar2 != null) {
                    yVar.n.i(iR, lVar2);
                }
                yVar.n(f0Var);
            }
        }
        if (lVar != null) {
            d2Var.f8020c = (Float) lVar.f8228a.invoke();
        }
        if (lVar2 != null) {
            d2Var.f8021d = (Float) lVar2.f8228a.invoke();
        }
        return Unit.f87273a;
    }
}
