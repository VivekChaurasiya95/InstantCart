package in.swiggy.android.dinersone.dineoutHalfCard;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import com.google.android.material.imageview.ShapeableImageView;
import in.swiggy.android.databinding.f1;
import in.swiggy.android.databinding.p1;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dodigitalmenu.model.m;
import in.swiggy.android.dodigitalmenu.viewmodel.l0;
import in.swiggy.android.dodigitalmenu.viewmodel.m0;
import in.swiggy.android.mxn.l;
import in.swiggy.android.t;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.widget.menu.header.compose.a0;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.ContentBlockV2;
import in.swiggy.dls.componentkit.rdpmasthead.datamodels.HalfCardDisplayType;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f41543d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List f41544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f41545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f41546g;

    public e(ArrayList arrayList, in.swiggy.android.dinersone.ui.scenes.a aVar) {
        this.f41543d = 1;
        arrayList.getClass();
        this.f41544e = arrayList;
        this.f41545f = aVar;
        this.f41546g = new HashSet();
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        switch (this.f41543d) {
            case 0:
                return this.f41544e.size();
            case 1:
                return ((ArrayList) this.f41544e).size();
            case 2:
                return this.f41544e.size();
            case 3:
                return ((ArrayList) this.f41545f).size();
            default:
                return this.f41544e.size();
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public int g(int i2) {
        switch (this.f41543d) {
            case 0:
                HalfCardDisplayType halfCardDisplayType = (HalfCardDisplayType) this.f41545f;
                return (halfCardDisplayType == null ? -1 : c.f41542a[halfCardDisplayType.ordinal()]) != 1 ? 0 : 1;
            default:
                return super.g(i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        AnalyticsData analyticsData;
        int i3 = this.f41543d;
        Object obj = this.f41546g;
        switch (i3) {
            case 0:
                List list = this.f41544e;
                ContentBlockV2 contentBlockV2 = (ContentBlockV2) CollectionsKt.W(i2, list);
                int i4 = 0;
                if (w1Var instanceof a) {
                    int size = list.size();
                    f1 f1Var = ((a) w1Var).u;
                    if (contentBlockV2 != null) {
                        f1Var.a0(new g(contentBlockV2));
                        f1Var.j();
                        f1Var.A.setAdapter(new j(i4, contentBlockV2.f81595c));
                    }
                    f1Var.Z(Boolean.valueOf((size - 1 == i2 ? 1 : 0) ^ 1));
                } else if (w1Var instanceof b) {
                    int size2 = list.size();
                    in.swiggy.android.commonsui.ui.view.quickfilter.d dVar = (in.swiggy.android.commonsui.ui.view.quickfilter.d) obj;
                    p1 p1Var = ((b) w1Var).u;
                    dVar.getClass();
                    if (contentBlockV2 != null) {
                        p1Var.a0(new g(contentBlockV2));
                        p1Var.z.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(3, contentBlockV2, dVar));
                        p1Var.j();
                    }
                    p1Var.Z(Boolean.valueOf((size2 - 1 == i2 ? 1 : 0) ^ 1));
                }
                break;
            case 1:
                in.swiggy.android.discovery.views.a aVar = (in.swiggy.android.discovery.views.a) w1Var;
                in.swiggy.android.tejas.feature.listing.facets.model.d dVar2 = (in.swiggy.android.tejas.feature.listing.facets.model.d) CollectionsKt.W(i2, (ArrayList) this.f41544e);
                Facet facetA = dVar2 != null ? dVar2.a() : null;
                String title = facetA != null ? facetA.getTitle() : null;
                DlsTextView dlsTextView = aVar.u;
                dlsTextView.setText(title);
                if (dVar2 == null || !dVar2.b()) {
                    dlsTextView.setTextColor(TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
                } else {
                    dlsTextView.setTextColor(TextColor.TEXT_COLOR_LOW_EMPHASIS_INVERSE);
                }
                aVar.v.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(4, facetA, this));
                if (((HashSet) obj).add(Integer.valueOf(i2))) {
                    View view = aVar.f11577a;
                    view.getClass();
                    view.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    view.setTranslationY(80.0f);
                    view.animate().alpha(1.0f).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setDuration(450L).setStartDelay(((long) i2) * 50).setInterpolator(new OvershootInterpolator(1.2f)).setListener(new in.swiggy.android.food.utils.c(view, 7)).start();
                }
                break;
            case 2:
                in.swiggy.android.dodigitalmenu.adapters.a aVar2 = (in.swiggy.android.dodigitalmenu.adapters.a) w1Var;
                m mVar = (m) this.f41544e.get(i2);
                mVar.getClass();
                in.swiggy.dls.dodigitalmenu.databinding.j jVar = aVar2.u;
                DlsTextView dlsTextView2 = jVar.y;
                String str = mVar.b;
                dlsTextView2.setText(str);
                jVar.Z(mVar);
                in.swiggy.android.dls.imageloading.e eVar = mVar.f45986e;
                int i5 = mVar.f45987f;
                int i6 = mVar.f45988g;
                ShapeableImageView shapeableImageView = jVar.x;
                shapeableImageView.getClass();
                Drawable drawable = shapeableImageView.getContext().getDrawable(in.swiggy.dls.dodigitalmenu.b.ic_parent_category_fallback);
                shapeableImageView.setImageDrawable(drawable);
                if (eVar != null) {
                    String strB = eVar.b.b(i6, i5, eVar.f45173a);
                    if (strB.length() > 0) {
                        eVar.f45174c.a(strB, shapeableImageView, new com.airbnb.lottie.network.f(18, shapeableImageView, drawable));
                    } else {
                        shapeableImageView.setImageDrawable(drawable);
                    }
                } else {
                    shapeableImageView.setImageDrawable(drawable);
                }
                jVar.j();
                jVar.f10142e.setOnClickListener(new in.swiggy.android.accounts.components.ui.screen.c(6, aVar2, mVar));
                l0 l0Var = (l0) obj;
                if (l0Var != null && (analyticsData = mVar.o) != null) {
                    m0 m0Var = l0Var.f46444a;
                    try {
                        String context = analyticsData.getContext();
                        if (context == null) {
                            context = "{}";
                        }
                        String strA = m0.a(m0Var, context);
                        in.swiggy.android.analytics.interfaces.a aVar3 = m0Var.f46455f;
                        String screenName = analyticsData.getScreenName();
                        String impressionObjectName = analyticsData.getImpressionObjectName();
                        if (impressionObjectName == null) {
                            impressionObjectName = "";
                        }
                        String str2 = impressionObjectName;
                        String value = analyticsData.getValue();
                        m0Var.f46455f.a(aVar3.f(mVar.p, screenName, str2, value == null ? str : value, strA));
                    } catch (Exception unused) {
                        return;
                    }
                    break;
                }
                break;
            case 3:
                Object obj2 = ((ArrayList) this.f41545f).get(i2);
                obj2.getClass();
                in.swiggy.dls.common_component_kit.model.m mVar2 = (in.swiggy.dls.common_component_kit.model.m) obj2;
                DlsTextView dlsTextView3 = ((in.swiggy.dls.common_component_kit.radialfilterwidget.adapter.a) w1Var).u;
                dlsTextView3.setText(mVar2.b);
                boolean zContains = this.f41544e.contains(mVar2.f79674a);
                dlsTextView3.setBackgroundResource(zContains ? in.swiggy.dls.common_component_kit.c.dls_ck_radial_item_shape_selected : in.swiggy.dls.common_component_kit.c.dls_ck_radial_item_shape_unselected);
                dlsTextView3.setTextColor(zContains ? TextColor.TEXT_COLOR_HIGHEST_EMPHASIS : TextColor.TEXT_COLOR_HIGHEST_EMPHASIS_INVERSE);
                break;
            default:
                View view2 = ((in.swiggy.dls.do_component_kit.utils.d) w1Var).f11577a;
                view2.getClass();
                Object objW = CollectionsKt.W(i2, this.f41544e);
                if (objW != null) {
                    ((Function2) obj).invoke(view2, objW);
                    break;
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        int i3 = this.f41543d;
        Object obj = this.f41545f;
        switch (i3) {
            case 0:
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                if (i2 == 0) {
                    int i4 = f1.D;
                    DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                    f1 f1Var = (f1) z.s(layoutInflaterFrom, t.item_outlet_timing_v2, viewGroup, false, null);
                    f1Var.getClass();
                    return new a(f1Var);
                }
                if (i2 != 1) {
                    View view = new View(viewGroup.getContext());
                    view.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
                    view.setVisibility(8);
                    return new d(view);
                }
                int i5 = p1.E;
                DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
                p1 p1Var = (p1) z.s(layoutInflaterFrom, t.item_venues_half_card, viewGroup, false, null);
                p1Var.getClass();
                return new b(p1Var);
            case 1:
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(l.events_dropdown_filter_item, viewGroup, false);
                viewInflate.getClass();
                return new in.swiggy.android.discovery.views.a(viewInflate);
            case 2:
                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(viewGroup.getContext());
                int i6 = in.swiggy.dls.dodigitalmenu.databinding.j.B;
                DataBinderMapperImpl dataBinderMapperImpl3 = androidx.databinding.h.f10124a;
                in.swiggy.dls.dodigitalmenu.databinding.j jVar = (in.swiggy.dls.dodigitalmenu.databinding.j) z.s(layoutInflaterFrom2, in.swiggy.dls.dodigitalmenu.d.item_parent_category, viewGroup, false, null);
                jVar.getClass();
                return new in.swiggy.android.dodigitalmenu.adapters.a(jVar, (in.swiggy.android.customisationsheets.sheets.viewmodels.h) obj, (l0) this.f41546g);
            case 3:
                View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.dls.common_component_kit.e.dls_ck_layout_radial_item, viewGroup, false);
                viewInflate2.getClass();
                return new in.swiggy.dls.common_component_kit.radialfilterwidget.adapter.a(this, viewInflate2);
            default:
                Context context = viewGroup.getContext();
                context.getClass();
                View view2 = (View) ((Function1) obj).invoke(context);
                view2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                return new in.swiggy.dls.do_component_kit.utils.d(view2);
        }
    }

    public e(ArrayList arrayList, a0 a0Var) {
        this.f41543d = 3;
        this.f41545f = arrayList;
        this.f41546g = a0Var;
        this.f41544e = EmptyList.f87280a;
    }

    public e(List list, HalfCardDisplayType halfCardDisplayType, in.swiggy.android.commonsui.ui.view.quickfilter.d dVar) {
        this.f41543d = 0;
        list.getClass();
        this.f41544e = list;
        this.f41545f = halfCardDisplayType;
        this.f41546g = dVar;
    }

    public e(in.swiggy.android.customisationsheets.sheets.viewmodels.h hVar, l0 l0Var) {
        this.f41543d = 2;
        this.f41545f = hVar;
        this.f41546g = l0Var;
        this.f41544e = EmptyList.f87280a;
    }

    public e(List list, Function1 function1, Function2 function2) {
        this.f41543d = 4;
        list.getClass();
        this.f41544e = list;
        this.f41545f = function1;
        this.f41546g = function2;
    }
}
