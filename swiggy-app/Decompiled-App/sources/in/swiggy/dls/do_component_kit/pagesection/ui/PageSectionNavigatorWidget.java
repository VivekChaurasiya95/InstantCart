package in.swiggy.dls.do_component_kit.pagesection.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.databinding.h;
import com.google.android.material.tabs.l;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.do_component_kit.databinding.z0;
import in.swiggy.dls.do_component_kit.g;
import in.swiggy.dls.do_component_kit.offerwidget.model.i;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferTabLayoutV2;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0011J)\u0010\u0016\u001a\u00020\u000b2\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\r¨\u0006\u001b"}, d2 = {"Lin/swiggy/dls/do_component_kit/pagesection/ui/PageSectionNavigatorWidget;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/dls/do_component_kit/pagesection/model/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "model", "", "setupTabs", "(Lin/swiggy/dls/do_component_kit/pagesection/model/b;)V", "", "selectedTabPos", "setSelectedTabPos", "(I)V", "scrollX", "setTabScrollX", "Lkotlin/Function2;", "scrollListener", "setScrollListener", "(Lkotlin/jvm/functions/Function2;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/pagesection/model/b;", "setDataModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PageSectionNavigatorWidget extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f83194d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.pagesection.model.b f83195a;
    public final OfferTabLayoutV2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f83196c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageSectionNavigatorWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        z0 z0Var = (z0) h.d(LayoutInflater.from(context), g.dls_ck_layout_page_section_navigator, this, true, null);
        OfferTabLayoutV2 offerTabLayoutV2 = z0Var.x;
        offerTabLayoutV2.getClass();
        this.b = offerTabLayoutV2;
        View view = z0Var.w;
        view.getClass();
        this.f83196c = view;
    }

    private final void setupTabs(in.swiggy.dls.do_component_kit.pagesection.model.b model) {
        ArrayList<in.swiggy.dls.do_component_kit.pagesection.model.a> arrayList = model.f83191a;
        CornerRadius cornerRadius = model.b;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (in.swiggy.dls.do_component_kit.pagesection.model.a aVar : arrayList) {
            arrayList2.add(new in.swiggy.dls.do_component_kit.offerwidget.model.h(aVar.f83187a, aVar.b, aVar.f83188c, (e) null, (e) null, (e) null, 120));
        }
        Float f2 = cornerRadius.f79598a;
        Float fValueOf = f2 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f2.floatValue(), getContext())) : null;
        Float f3 = cornerRadius.b;
        Float fValueOf2 = f3 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f3.floatValue(), getContext())) : null;
        Float f4 = cornerRadius.f79599c;
        Float fValueOf3 = f4 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f4.floatValue(), getContext())) : null;
        Float f5 = cornerRadius.f79600d;
        this.b.setDataModel(new i(arrayList2, null, new CornerRadius(fValueOf, fValueOf2, fValueOf3, f5 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f5.floatValue(), getContext())) : null), model.f83192c, new a(this, model), model.f83193d, true, null, 128));
    }

    public void setDataModel(in.swiggy.dls.do_component_kit.pagesection.model.b model) {
        this.f83195a = model;
        if (model != null) {
            setupTabs(model);
        }
    }

    public final void setScrollListener(Function2<? super Integer, ? super Integer, Unit> scrollListener) {
        this.b.setScrollListener(scrollListener);
    }

    public final void setSelectedTabPos(int selectedTabPos) {
        if (selectedTabPos == -1) {
            return;
        }
        OfferTabLayoutV2 offerTabLayoutV2 = this.b;
        com.google.android.material.tabs.h hVarG = selectedTabPos != offerTabLayoutV2.getSelectedTabPosition() ? offerTabLayoutV2.g(offerTabLayoutV2.getSelectedTabPosition()) : null;
        com.google.android.material.tabs.h hVarG2 = offerTabLayoutV2.g(selectedTabPos);
        if (hVarG2 != null) {
            l lVar = offerTabLayoutV2.A0;
            if (hVarG != null) {
                int i2 = hVarG.f22451a;
                View view = hVarG.b;
                if (view != null) {
                    offerTabLayoutV2.t(view, i2, false);
                }
            }
            offerTabLayoutV2.k(lVar);
            hVarG2.a();
            int i3 = hVarG2.f22451a;
            View view2 = hVarG2.b;
            if (view2 != null) {
                offerTabLayoutV2.t(view2, i3, true);
            }
            offerTabLayoutV2.a(lVar);
        }
        int tabCount = offerTabLayoutV2.getTabCount() - 1;
        View view3 = this.f83196c;
        if (selectedTabPos == tabCount) {
            in.swiggy.android.nux.fragments.b.P(view3, false);
        } else {
            in.swiggy.android.nux.fragments.b.n0(view3, false);
        }
    }

    public final void setTabScrollX(int scrollX) {
        OfferTabLayoutV2 offerTabLayoutV2 = this.b;
        offerTabLayoutV2.scrollTo(scrollX, offerTabLayoutV2.getScrollY());
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.pagesection.model.b m463getDataModel() {
        return this.f83195a;
    }
}
