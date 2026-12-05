package in.swiggy.android.view;

import android.view.ViewGroup;
import com.google.android.material.shape.y;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends com.google.android.material.shape.e {
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f68205c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i2, ViewGroup viewGroup) {
        super(0);
        this.b = i2;
        this.f68205c = viewGroup;
    }

    @Override // com.google.android.material.shape.e
    public final void p(float f2, float f3, float f4, y yVar) {
        int i2 = this.b;
        int i3 = 0;
        ViewGroup viewGroup = this.f68205c;
        yVar.getClass();
        switch (i2) {
            case 0:
                float dimension = ((DiscountRibbon) viewGroup).getContext().getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_4dp) * f4;
                float f5 = f2 / 6.0f;
                float f6 = 0.0f;
                while (i3 < 3) {
                    float f7 = f6 + f5;
                    yVar.d(f7, dimension);
                    f6 = f7 + f5;
                    yVar.d(f6, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i3++;
                }
                break;
            default:
                float dimension2 = ((in.swiggy.dls.im.componentkit.items.DiscountRibbon) viewGroup).getContext().getResources().getDimension(in.swiggy.dls.im.componentkit.b.im_ck_ribbon_triangle) * f4;
                float f8 = f2 / 6.0f;
                float f9 = 0.0f;
                while (i3 < 3) {
                    float f10 = f9 + f8;
                    yVar.d(f10, dimension2);
                    f9 = f10 + f8;
                    yVar.d(f9, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    i3++;
                }
                break;
        }
    }
}
