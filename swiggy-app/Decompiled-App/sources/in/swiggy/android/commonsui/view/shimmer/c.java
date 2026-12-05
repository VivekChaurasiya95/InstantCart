package in.swiggy.android.commonsui.view.shimmer;

import android.content.res.TypedArray;
import androidx.compose.animation.core.v1;
import in.swiggy.android.commonsui.ui.p;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends v1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32936c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i2) {
        super(4);
        this.f32936c = i2;
        switch (i2) {
            case 1:
                super(4);
                break;
            default:
                ((in.swiggy.android.commonsui.view.plainshimmer.b) this.b).q = true;
                break;
        }
    }

    @Override // androidx.compose.animation.core.v1
    public v1 g(TypedArray typedArray) {
        switch (this.f32936c) {
            case 1:
                in.swiggy.android.commonsui.view.plainshimmer.b bVar = (in.swiggy.android.commonsui.view.plainshimmer.b) this.b;
                super.g(typedArray);
                if (typedArray.hasValue(p.CommonShimmerLayout_shimmer_base_color)) {
                    bVar.f32894f = (typedArray.getColor(p.CommonShimmerLayout_shimmer_base_color, bVar.f32894f) & 16777215) | (bVar.f32894f & (-16777216));
                }
                if (typedArray.hasValue(p.CommonShimmerLayout_shimmer_highlight_color)) {
                    bVar.f32893e = typedArray.getColor(p.CommonShimmerLayout_shimmer_highlight_color, bVar.f32893e);
                }
                return this;
            default:
                return super.g(typedArray);
        }
    }

    @Override // androidx.compose.animation.core.v1
    public final v1 k() {
        int i2 = this.f32936c;
        return this;
    }
}
