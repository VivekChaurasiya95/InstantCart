package in.swiggy.dls.do_component_kit.pagesection.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.camera.camera2.internal.m;
import androidx.databinding.h;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.imageloading.e;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.do_component_kit.databinding.a1;
import in.swiggy.dls.do_component_kit.g;
import in.swiggy.dls.do_component_kit.offerwidget.model.i;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0011J)\u0010\u0016\u001a\u00020\u000b2\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u001a\u0010\r¨\u0006\u001b"}, d2 = {"Lin/swiggy/dls/do_component_kit/pagesection/ui/PageSectionNavigatorWidgetV2;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/dls/do_component_kit/pagesection/model/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "model", "", "setupTabs", "(Lin/swiggy/dls/do_component_kit/pagesection/model/b;)V", "", "selectedTabPos", "setSelectedTabPos", "(I)V", "scrollX", "setTabScrollX", "Lkotlin/Function2;", "scrollListener", "setScrollListener", "(Lkotlin/jvm/functions/Function2;)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/pagesection/model/b;", "setDataModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PageSectionNavigatorWidgetV2 extends FrameLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f83197c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.pagesection.model.b f83198a;
    public final PageSectionNavigatorTabLayoutV2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageSectionNavigatorWidgetV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        PageSectionNavigatorTabLayoutV2 pageSectionNavigatorTabLayoutV2 = ((a1) h.d(LayoutInflater.from(context), g.dls_ck_layout_page_section_navigator_v2, this, true, null)).w;
        pageSectionNavigatorTabLayoutV2.getClass();
        this.b = pageSectionNavigatorTabLayoutV2;
    }

    private final void setupTabs(in.swiggy.dls.do_component_kit.pagesection.model.b model) {
        Context context = getContext();
        context.getClass();
        model.getClass();
        ArrayList<in.swiggy.dls.do_component_kit.pagesection.model.a> arrayList = model.f83191a;
        CornerRadius cornerRadius = model.b;
        ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
        for (in.swiggy.dls.do_component_kit.pagesection.model.a aVar : arrayList) {
            arrayList2.add(new in.swiggy.dls.do_component_kit.offerwidget.model.h(aVar.f83187a, aVar.b, aVar.f83188c, (e) null, (e) null, (e) null, 120));
        }
        Float f2 = cornerRadius.f79598a;
        Float fValueOf = f2 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f2.floatValue(), context)) : null;
        Float f3 = cornerRadius.b;
        Float fValueOf2 = f3 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f3.floatValue(), context)) : null;
        Float f4 = cornerRadius.f79599c;
        Float fValueOf3 = f4 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f4.floatValue(), context)) : null;
        Float f5 = cornerRadius.f79600d;
        this.b.setDataModel(new i(arrayList2, null, new CornerRadius(fValueOf, fValueOf2, fValueOf3, f5 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f5.floatValue(), context)) : null), model.f83192c, new a(model), model.f83193d, false, null, 128));
    }

    public void setDataModel(in.swiggy.dls.do_component_kit.pagesection.model.b model) {
        this.f83198a = model;
        if (model != null) {
            setupTabs(model);
        }
    }

    public final void setScrollListener(Function2<? super Integer, ? super Integer, Unit> scrollListener) {
        this.b.setScrollListener(scrollListener);
    }

    public final void setSelectedTabPos(int selectedTabPos) {
        PageSectionNavigatorTabLayoutV2 pageSectionNavigatorTabLayoutV2;
        com.google.android.material.tabs.h hVarG;
        if (selectedTabPos == -1 || (hVarG = (pageSectionNavigatorTabLayoutV2 = this.b).g(selectedTabPos)) == null) {
            return;
        }
        int selectedTabPosition = pageSectionNavigatorTabLayoutV2.getSelectedTabPosition();
        if (selectedTabPos != selectedTabPosition) {
            pageSectionNavigatorTabLayoutV2.u(hVarG, pageSectionNavigatorTabLayoutV2.g(selectedTabPosition));
        } else {
            pageSectionNavigatorTabLayoutV2.u(hVarG, null);
        }
        if (pageSectionNavigatorTabLayoutV2.getTabMode() != 0) {
            return;
        }
        pageSectionNavigatorTabLayoutV2.post(new m(selectedTabPos, this, 16));
    }

    public final void setTabScrollX(int scrollX) {
        PageSectionNavigatorTabLayoutV2 pageSectionNavigatorTabLayoutV2 = this.b;
        pageSectionNavigatorTabLayoutV2.scrollTo(scrollX, pageSectionNavigatorTabLayoutV2.getScrollY());
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.pagesection.model.b m464getDataModel() {
        return this.f83198a;
    }
}
