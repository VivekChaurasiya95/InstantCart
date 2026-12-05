package in.swiggy.android.blpathways.view;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class BlPathwaysView extends i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlPathwaysView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 16, in.swiggy.android.blpathways.h.bl_pathways_top_spacing);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, BlPathwaysView$binding$1.b);
        aVarO.getClass();
        in.swiggy.android.blpathways.databinding.b bVar = (in.swiggy.android.blpathways.databinding.b) aVarO;
        AppCompatImageView appCompatImageView = bVar.b;
        this.f30695a = new h(appCompatImageView, appCompatImageView, bVar.f30552e, bVar.f30551d, bVar.f30550c);
        in.swiggy.android.blpathways.datamodel.g gVar = this.b;
        if (gVar != null) {
            i(gVar);
        }
    }
}
