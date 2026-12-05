package in.swiggy.android.dochatbot.shimmer;

import android.content.res.TypedArray;
import androidx.compose.foundation.lazy.layout.v0;
import in.swiggy.android.dochatbot.h;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends v0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f45540c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(int i2) {
        super(6);
        this.f45540c = i2;
        switch (i2) {
            case 1:
                super(6);
                break;
            default:
                ((b) this.b).q = true;
                break;
        }
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public final v0 E() {
        int i2 = this.f45540c;
        return this;
    }

    @Override // androidx.compose.foundation.lazy.layout.v0
    public v0 v(TypedArray typedArray) {
        switch (this.f45540c) {
            case 1:
                b bVar = (b) this.b;
                super.v(typedArray);
                if (typedArray.hasValue(h.PlainShimmerLayout_shimmer_base_color)) {
                    bVar.f45544e = typedArray.getColor(h.PlainShimmerLayout_shimmer_base_color, bVar.f45544e);
                }
                if (typedArray.hasValue(h.PlainShimmerLayout_shimmer_highlight_color)) {
                    bVar.f45543d = typedArray.getColor(h.PlainShimmerLayout_shimmer_highlight_color, bVar.f45543d);
                }
                return this;
            default:
                return super.v(typedArray);
        }
    }
}
