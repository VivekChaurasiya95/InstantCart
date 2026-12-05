package com.google.android.material.tabs;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.dls.do_component_kit.offerwidget.v1.OfferTabLayoutV1;
import in.swiggy.dls.do_component_kit.offerwidget.v2.OfferTabLayoutV2;
import in.swiggy.dls.do_component_kit.offerwidget.v3.OfferTabLayoutV3;
import in.swiggy.dls.do_component_kit.pagesection.ui.PageSectionNavigatorTabLayoutV2;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22469a;
    public final ViewGroup b;

    public /* synthetic */ l(int i2, ViewGroup viewGroup) {
        this.f22469a = i2;
        this.b = viewGroup;
    }

    @Override // com.google.android.material.tabs.c
    public final void a(h hVar) {
        Function1 function1;
        int i2 = this.f22469a;
        ViewGroup viewGroup = this.b;
        switch (i2) {
            case 0:
                ((ViewPager) viewGroup).setCurrentItem(hVar.f22451a);
                break;
            case 1:
                ((ViewPager2) viewGroup).i(hVar.f22451a, true);
                break;
            case 2:
                OfferTabLayoutV1 offerTabLayoutV1 = (OfferTabLayoutV1) viewGroup;
                View view = hVar.b;
                if (view != null) {
                    OfferTabLayoutV1.t(view, true);
                }
                in.swiggy.dls.do_component_kit.offerwidget.model.i iVar = offerTabLayoutV1.R;
                if (iVar != null) {
                    iVar.f83004e.invoke(Integer.valueOf(hVar.f22451a));
                }
                break;
            case 3:
                OfferTabLayoutV2 offerTabLayoutV2 = (OfferTabLayoutV2) viewGroup;
                int i3 = hVar.f22451a;
                in.swiggy.dls.do_component_kit.offerwidget.model.i iVar2 = offerTabLayoutV2.p0;
                in.swiggy.dls.do_component_kit.offerwidget.model.h hVar2 = iVar2 != null ? (in.swiggy.dls.do_component_kit.offerwidget.model.h) CollectionsKt.W(i3, iVar2.f83001a) : null;
                if (hVar2 == null || !hVar2.f83000g) {
                    View view2 = hVar.b;
                    if (view2 != null) {
                        offerTabLayoutV2.t(view2, i3, true);
                    }
                    in.swiggy.dls.do_component_kit.offerwidget.model.i iVar3 = offerTabLayoutV2.p0;
                    if (iVar3 != null) {
                        iVar3.f83004e.invoke(Integer.valueOf(i3));
                    }
                    break;
                } else {
                    in.swiggy.dls.do_component_kit.offerwidget.model.i iVar4 = offerTabLayoutV2.p0;
                    if (iVar4 != null && (function1 = iVar4.f83007h) != null) {
                        function1.invoke(Integer.valueOf(i3));
                        break;
                    }
                }
                break;
            case 4:
                OfferTabLayoutV3 offerTabLayoutV3 = (OfferTabLayoutV3) viewGroup;
                int i4 = hVar.f22451a;
                View view3 = hVar.b;
                if (view3 != null) {
                    OfferTabLayoutV3.t(view3, true);
                }
                in.swiggy.dls.do_component_kit.offerwidget.model.i iVar5 = offerTabLayoutV3.p0;
                if (iVar5 != null) {
                    iVar5.f83004e.invoke(Integer.valueOf(i4));
                }
                break;
            default:
                PageSectionNavigatorTabLayoutV2 pageSectionNavigatorTabLayoutV2 = (PageSectionNavigatorTabLayoutV2) viewGroup;
                int i5 = hVar.f22451a;
                View view4 = hVar.b;
                if (view4 != null) {
                    PageSectionNavigatorTabLayoutV2.t(view4, true);
                }
                in.swiggy.dls.do_component_kit.offerwidget.model.i iVar6 = pageSectionNavigatorTabLayoutV2.p0;
                if (iVar6 != null) {
                    iVar6.f83004e.invoke(Integer.valueOf(i5));
                }
                break;
        }
    }

    @Override // com.google.android.material.tabs.c
    public final void b(h hVar) {
        View view;
        View view2;
        View view3;
        switch (this.f22469a) {
            case 0:
            case 1:
                break;
            case 2:
                if (hVar != null && (view = hVar.b) != null) {
                    OfferTabLayoutV1.t(view, false);
                    break;
                }
                break;
            case 3:
                if (hVar != null) {
                    OfferTabLayoutV2 offerTabLayoutV2 = (OfferTabLayoutV2) this.b;
                    int i2 = hVar.f22451a;
                    View view4 = hVar.b;
                    if (view4 != null) {
                        int i3 = OfferTabLayoutV2.e1;
                        offerTabLayoutV2.t(view4, i2, false);
                    }
                }
                break;
            case 4:
                if (hVar != null && (view2 = hVar.b) != null) {
                    OfferTabLayoutV3.t(view2, false);
                    break;
                }
                break;
            default:
                if (hVar != null && (view3 = hVar.b) != null) {
                    PageSectionNavigatorTabLayoutV2.t(view3, false);
                    break;
                }
                break;
        }
    }

    private final void c(h hVar) {
    }

    private final void d(h hVar) {
    }
}
