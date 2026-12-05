package in.swiggy.android.commonsui.view.plainshimmer;

import android.content.res.TypedArray;
import androidx.compose.foundation.lazy.layout.v0;
import in.swiggy.android.commonsui.ui.p;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f32889c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i2) {
        super(4);
        this.f32889c = i2;
        switch (i2) {
            case 1:
                super(4);
                break;
            default:
                ((b) this.b).q = true;
                break;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final v0 D() {
        int i2 = this.f32889c;
        return this;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public v0 u(TypedArray typedArray) {
        switch (this.f32889c) {
            case 1:
                b bVar = (b) this.b;
                super.u(typedArray);
                if (typedArray.hasValue(p.PlainShimmerLayout_shimmer_base_color)) {
                    bVar.f32894f = (typedArray.getColor(p.PlainShimmerLayout_shimmer_base_color, bVar.f32894f) & 16777215) | (bVar.f32894f & (-16777216));
                }
                if (typedArray.hasValue(p.PlainShimmerLayout_shimmer_highlight_color)) {
                    bVar.f32893e = typedArray.getColor(p.PlainShimmerLayout_shimmer_highlight_color, bVar.f32893e);
                }
                return this;
            default:
                return super.u(typedArray);
        }
    }
}
