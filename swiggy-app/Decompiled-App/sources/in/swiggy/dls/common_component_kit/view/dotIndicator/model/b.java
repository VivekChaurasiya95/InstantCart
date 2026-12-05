package in.swiggy.dls.common_component_kit.view.dotIndicator.model;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.a1;
import androidx.work.impl.model.p;
import com.google.android.exoplayer2.extractor.ts.d0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f79861a;
    public DotState b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f79862c;

    public b(f fVar) {
        fVar.getClass();
        this.f79861a = fVar;
        this.b = DotState.INACTIVE_SMALL;
    }

    public abstract View a(Context context);

    public final int b(DotState dotState) {
        dotState.getClass();
        e eVarE = e(dotState);
        if (eVarE != null) {
            return eVarE.f79868c;
        }
        return -1;
    }

    public d0 c(DotState dotState) {
        dotState.getClass();
        e eVarE = e(dotState);
        return new d0(eVarE != null ? (int) eVarE.f79867a : 0, eVarE != null ? (int) eVarE.f79867a : 0, new c(((int) d().f79872c) / 2, ((int) d().f79872c) / 2, 10));
    }

    public f d() {
        return this.f79861a;
    }

    public final e e(DotState dotState) {
        int i2 = a.f79860a[dotState.ordinal()];
        if (i2 == 1) {
            return d().f79878i;
        }
        if (i2 == 2) {
            return d().f79879j;
        }
        if (i2 == 3) {
            return d().f79880k;
        }
        p.j();
        return null;
    }

    public final View f() {
        View view = this.f79862c;
        if (view != null) {
            return view;
        }
        Intrinsics.l("view");
        throw null;
    }

    public final void g(DotState dotState, float f2) {
        dotState.getClass();
        if (this.b == dotState) {
            return;
        }
        if (f2 == 1.0f) {
            this.b = dotState;
        }
        h(f(), dotState, f2);
        View viewF = f();
        d0 d0VarC = c(this.b);
        d0 d0VarC2 = c(dotState);
        ViewGroup.LayoutParams layoutParams = viewF.getLayoutParams();
        float f3 = d0VarC.b;
        layoutParams.height = (int) a1.a(d0VarC2.b, f3, f2, f3);
        float f4 = d0VarC.f17578a;
        layoutParams.width = (int) a1.a(d0VarC2.f17578a, f4, f2, f4);
        viewF.setLayoutParams(layoutParams);
        viewF.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void h(View view, DotState dotState, float f2) {
        dotState.getClass();
        if (view instanceof in.swiggy.dls.common_component_kit.view.dotIndicator.view.c) {
            in.swiggy.dls.common_component_kit.view.dotIndicator.view.c cVar = (in.swiggy.dls.common_component_kit.view.dotIndicator.view.c) view;
            cVar.setColor(androidx.core.graphics.b.b(f2, b(this.b), b(dotState)));
            if ((view instanceof in.swiggy.dls.common_component_kit.view.dotIndicator.view.b) && dotState == DotState.ACTIVE) {
                ((in.swiggy.dls.common_component_kit.view.dotIndicator.view.b) view).setInactiveColor(b(DotState.INACTIVE_MEDIUM));
            }
            DotState dotState2 = this.b;
            dotState2.getClass();
            e eVarE = e(dotState2);
            cVar.setStrokeColor(eVarE != null ? eVarE.f79869d : null);
            DotState dotState3 = this.b;
            dotState3.getClass();
            e(dotState3);
            cVar.setDotShadow(null);
            cVar.setDrawShadow(d().f79874e);
        }
    }
}
