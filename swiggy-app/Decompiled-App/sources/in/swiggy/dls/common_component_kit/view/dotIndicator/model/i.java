package in.swiggy.dls.common_component_kit.view.dotIndicator.model;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.extractor.ts.d0;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f79885d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final f f79886e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(String str, f fVar) {
        super(fVar);
        fVar.getClass();
        this.f79885d = str;
        this.f79886e = fVar;
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.model.b
    public final View a(Context context) {
        in.swiggy.dls.common_component_kit.view.dotIndicator.view.d dVar = new in.swiggy.dls.common_component_kit.view.dotIndicator.view.d(context);
        dVar.setText(this.f79885d);
        c(this.b).c(dVar);
        dVar.setColor(b(this.b));
        f fVar = this.f79886e;
        dVar.setTextColor(fVar.f79876g);
        dVar.setTextStyle(fVar.f79877h);
        h(dVar, this.b, 1.0f);
        return dVar;
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.model.b
    public final d0 c(DotState dotState) {
        dotState.getClass();
        if (h.f79884a[dotState.ordinal()] != 1) {
            return super.c(dotState);
        }
        f fVar = this.f79886e;
        int i2 = (int) fVar.f79878i.f79867a;
        int i3 = ((int) fVar.f79872c) / 2;
        return new d0(i2 * 2, i2, new c(i3, i3, 10));
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.model.b
    public final f d() {
        return this.f79886e;
    }

    @Override // in.swiggy.dls.common_component_kit.view.dotIndicator.model.b
    public final void h(View view, DotState dotState, float f2) {
        dotState.getClass();
        super.h(view, dotState, f2);
        if (view instanceof in.swiggy.dls.common_component_kit.view.dotIndicator.view.d) {
            DotState dotState2 = this.b;
            int[] iArr = h.f79884a;
            int i2 = iArr[dotState2.ordinal()];
            float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float f4 = i2 == 1 ? 255.0f : 0.0f;
            in.swiggy.dls.common_component_kit.view.dotIndicator.view.d dVar = (in.swiggy.dls.common_component_kit.view.dotIndicator.view.d) view;
            ColorStateList colorStateListWithAlpha = dVar.getTextColors().withAlpha((int) a1.a(iArr[dotState.ordinal()] != 1 ? 0.0f : 255.0f, f4, f2, f4));
            colorStateListWithAlpha.getClass();
            dVar.setTextColor(colorStateListWithAlpha);
            int i3 = iArr[this.b.ordinal()];
            f fVar = this.f79886e;
            float f5 = i3 == 1 ? fVar.f79875f : 0.0f;
            if (iArr[dotState.ordinal()] == 1) {
                f3 = fVar.f79875f;
            }
            dVar.b.setTextSize(0, a1.a(f3, f5, f2, f5));
        }
    }
}
