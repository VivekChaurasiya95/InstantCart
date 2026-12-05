package in.swiggy.dls.common_component_kit.view.dotIndicator.model;

import android.content.Context;
import android.view.View;
import com.google.android.exoplayer2.extractor.ts.d0;

/* JADX INFO: loaded from: classes8.dex */
public final class d extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f79866d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(f fVar, int i2) {
        super(fVar);
        this.f79866d = i2;
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.model.b
    public final View a(Context context) {
        int i2 = this.f79866d;
        f fVar = this.f79861a;
        switch (i2) {
            case 0:
                in.swiggy.dls.common_component_kit.view.dotIndicator.view.a aVar = new in.swiggy.dls.common_component_kit.view.dotIndicator.view.a(context);
                c(this.b).c(aVar);
                aVar.setColor(b(this.b));
                DotState dotState = this.b;
                dotState.getClass();
                e eVarE = e(dotState);
                aVar.setStrokeColor(eVarE != null ? eVarE.f79869d : null);
                DotState dotState2 = this.b;
                dotState2.getClass();
                e(dotState2);
                aVar.setDotShadow(null);
                aVar.setDrawShadow(fVar.f79874e);
                h(aVar, this.b, 1.0f);
                return aVar;
            default:
                in.swiggy.dls.common_component_kit.view.dotIndicator.view.b bVar = new in.swiggy.dls.common_component_kit.view.dotIndicator.view.b(context);
                c(this.b).c(bVar);
                bVar.setColor(b(this.b));
                bVar.setInactiveColor(b(DotState.INACTIVE_MEDIUM));
                DotState dotState3 = this.b;
                dotState3.getClass();
                e eVarE2 = e(dotState3);
                bVar.setStrokeColor(eVarE2 != null ? eVarE2.f79869d : null);
                DotState dotState4 = this.b;
                dotState4.getClass();
                e(dotState4);
                bVar.setDotShadow(null);
                bVar.setDrawShadow(fVar.f79874e);
                h(bVar, this.b, 1.0f);
                return bVar;
        }
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.model.b
    public d0 c(DotState dotState) {
        switch (this.f79866d) {
            case 1:
                dotState.getClass();
                if (g.f79883a[dotState.ordinal()] != 1) {
                    return super.c(dotState);
                }
                f fVar = this.f79861a;
                int i2 = (int) fVar.f79878i.f79867a;
                int i3 = ((int) fVar.f79872c) / 2;
                return new d0(i2 * 3, i2, new c(i3, i3, 10));
            default:
                return super.c(dotState);
        }
    }
}
