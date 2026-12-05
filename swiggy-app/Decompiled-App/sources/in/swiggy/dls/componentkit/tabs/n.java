package in.swiggy.dls.componentkit.tabs;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.q;
import androidx.recyclerview.widget.v0;
import androidx.recyclerview.widget.w1;
import com.google.android.material.card.MaterialCardView;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends v0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f82164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.jvm.functions.c f82165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f82166f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f82167g = new b(200);

    public n(ArrayList arrayList, kotlin.jvm.functions.c cVar) {
        this.f82164d = arrayList;
        this.f82165e = cVar;
    }

    @Override // androidx.recyclerview.widget.v0
    public final int e() {
        return this.f82164d.size();
    }

    @Override // androidx.recyclerview.widget.v0
    public final int g(int i2) {
        return this.f82164d.get(i2) instanceof i ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.v0
    public final void n(w1 w1Var, int i2) {
        com.google.net.cronet.okhttptransport.b bVar;
        String str;
        in.swiggy.dls.componentkit.tabs.viewholders.a aVar = (in.swiggy.dls.componentkit.tabs.viewholders.a) w1Var;
        boolean z = i2 == this.f82166f;
        switch (aVar.u) {
            case 0:
                i iVar = (i) aVar.v.get(i2);
                in.swiggy.android.blpathways.databinding.h hVar = (in.swiggy.android.blpathways.databinding.h) aVar.y;
                DlsTextView dlsTextView = (DlsTextView) hVar.f30564c;
                DlsTextView dlsTextView2 = (DlsTextView) hVar.f30564c;
                ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } else {
                    int i3 = iVar.f82156a;
                    l lVar = iVar.f82142c;
                    o oVar = iVar.b;
                    com.google.net.cronet.okhttptransport.b bVar2 = oVar.b;
                    com.google.net.cronet.okhttptransport.b bVar3 = oVar.f82169c;
                    if (i3 > 0) {
                        layoutParams.width = i3;
                    }
                    dlsTextView.setLayoutParams(layoutParams);
                    in.swiggy.android.dls.a aVar2 = lVar.f82162g;
                    in.swiggy.android.discovery.b.O(dlsTextView2, aVar2 != null ? aVar2.b : null, Boolean.valueOf(z), null, aVar2 != null ? aVar2.f43904a : null, null, 82);
                    dlsTextView2.setText(oVar.f82168a);
                    if (!z) {
                        dlsTextView2.setTextStyleV2((TextStyleV2) bVar3.b);
                        dlsTextView2.setTextColor((TextColor) bVar2.b);
                    } else {
                        dlsTextView2.setTextStyleV2((TextStyleV2) bVar3.f23455a);
                        dlsTextView2.setTextColor((TextColor) bVar2.f23455a);
                    }
                }
                break;
            case 1:
                i iVar2 = (i) aVar.v.get(i2);
                in.swiggy.android.clusterwidget.databinding.g gVar = (in.swiggy.android.clusterwidget.databinding.g) aVar.y;
                DlsTextView dlsTextView3 = (DlsTextView) gVar.f31141c;
                MaterialCardView materialCardView = (MaterialCardView) gVar.f31142d;
                DlsTextView dlsTextView4 = (DlsTextView) gVar.f31141c;
                ViewGroup.LayoutParams layoutParams2 = dlsTextView3.getLayoutParams();
                if (layoutParams2 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } else {
                    int i4 = iVar2.f82156a;
                    l lVar2 = iVar2.f82142c;
                    o oVar2 = iVar2.b;
                    com.google.net.cronet.okhttptransport.b bVar4 = oVar2.b;
                    com.google.net.cronet.okhttptransport.b bVar5 = oVar2.f82169c;
                    if (i4 > 0) {
                        layoutParams2.width = i4;
                    }
                    dlsTextView3.setLayoutParams(layoutParams2);
                    in.swiggy.android.dls.a aVar3 = lVar2.f82162g;
                    String str2 = aVar3 != null ? aVar3.f43904a : null;
                    if (aVar3 != null) {
                        str = aVar3.b;
                        bVar = bVar5;
                    } else {
                        bVar = bVar5;
                        str = null;
                    }
                    in.swiggy.android.discovery.b.O(dlsTextView4, str, Boolean.valueOf(z), null, str2, null, 82);
                    TextColor textColor = z ? lVar2.f82157a : lVar2.f82158c;
                    CardThemeColor cardThemeColor = z ? lVar2.f82160e : lVar2.f82161f;
                    materialCardView.setVisibility(0);
                    Context context = materialCardView.getContext();
                    context.getClass();
                    materialCardView.setBackgroundTintList(ColorStateList.valueOf(in.swiggy.android.foodcartcommons.services.c.h0(context, textColor, 0)));
                    in.swiggy.android.feature.home.bookinghud.f.Z(materialCardView, cardThemeColor, materialCardView.getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp));
                    dlsTextView4.setText(oVar2.f82168a);
                    materialCardView.setVisibility(z ? 0 : 4);
                    if (!z) {
                        dlsTextView4.setTextStyleV2((TextStyleV2) bVar.b);
                        dlsTextView4.setTextColor((TextColor) bVar4.b);
                    } else {
                        dlsTextView4.setTextStyleV2((TextStyleV2) bVar.f23455a);
                        dlsTextView4.setTextColor((TextColor) bVar4.f23455a);
                    }
                }
                break;
            default:
                j jVar = (j) aVar.v.get(i2);
                in.swiggy.android.commonsui.ui.databinding.j jVar2 = (in.swiggy.android.commonsui.ui.databinding.j) aVar.y;
                ConstraintLayout constraintLayout = (ConstraintLayout) jVar2.f32422e;
                MediaItemView mediaItemView = (MediaItemView) jVar2.f32423f;
                MaterialCardView materialCardView2 = (MaterialCardView) jVar2.f32420c;
                DlsTextView dlsTextView5 = (DlsTextView) jVar2.f32424g;
                DlsTextView dlsTextView6 = (DlsTextView) jVar2.f32421d;
                ViewGroup.LayoutParams layoutParams3 = constraintLayout.getLayoutParams();
                if (layoutParams3 == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                } else {
                    int i5 = jVar.f82156a;
                    l lVar3 = jVar.f82149d;
                    o oVar3 = jVar.f82148c;
                    com.google.net.cronet.okhttptransport.b bVar6 = oVar3.b;
                    com.google.net.cronet.okhttptransport.b bVar7 = oVar3.f82169c;
                    String str3 = oVar3.f82168a;
                    o oVar4 = jVar.b;
                    com.google.net.cronet.okhttptransport.b bVar8 = oVar4.b;
                    String str4 = oVar4.f82168a;
                    if (i5 > 0) {
                        layoutParams3.width = i5;
                    }
                    constraintLayout.setLayoutParams(layoutParams3);
                    dlsTextView5.setText(str4);
                    dlsTextView6.setText(str3);
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) jVar2.b;
                    constraintLayout2.getClass();
                    in.swiggy.android.dls.a aVar4 = lVar3.f82162g;
                    in.swiggy.android.discovery.b.O(constraintLayout2, aVar4 != null ? aVar4.b : null, Boolean.valueOf(z), null, aVar4 != null ? aVar4.f43904a : null, null, 82);
                    TextColor textColor2 = z ? lVar3.f82157a : lVar3.f82158c;
                    Context context2 = materialCardView2.getContext();
                    context2.getClass();
                    materialCardView2.setBackgroundTintList(ColorStateList.valueOf(in.swiggy.android.foodcartcommons.services.c.h0(context2, textColor2, 0)));
                    materialCardView2.setVisibility(z ? 0 : 4);
                    if (z) {
                        dlsTextView5.setTextColor((TextColor) bVar8.f23455a);
                        TextStyleV2 textStyleV2 = (TextStyleV2) bVar7.f23455a;
                        TextColor textColor3 = (TextColor) bVar6.f23455a;
                        dlsTextView6.setTextStyleV2(textStyleV2);
                        dlsTextView6.setTextColor(textColor3);
                        mediaItemView.setDataModel(jVar.f82150e);
                    } else {
                        dlsTextView5.setTextColor((TextColor) bVar8.b);
                        TextStyleV2 textStyleV3 = (TextStyleV2) bVar7.b;
                        TextColor textColor4 = (TextColor) bVar6.b;
                        dlsTextView6.setTextStyleV2(textStyleV3);
                        dlsTextView6.setTextColor(textColor4);
                        mediaItemView.setDataModel(jVar.f82151f);
                    }
                    p pVar = jVar.f82155j;
                    if (pVar != null) {
                        Integer num = pVar.f82170a;
                        if (num != null) {
                            in.swiggy.android.feature.home.bookinghud.f.Z(materialCardView2, z ? lVar3.f82160e : lVar3.f82161f, num.intValue());
                        }
                        ConstraintLayout constraintLayout3 = (ConstraintLayout) jVar2.f32422e;
                        q qVar = new q();
                        qVar.g(constraintLayout3);
                        qVar.h(in.swiggy.dls.componentkit.g.tabTitle, 3, 0, 3);
                        qVar.h(in.swiggy.dls.componentkit.g.tabTitle, 4, in.swiggy.dls.componentkit.g.tabSubTitle, 3);
                        qVar.h(in.swiggy.dls.componentkit.g.tabSubTitle, 3, in.swiggy.dls.componentkit.g.tabTitle, 4);
                        qVar.h(in.swiggy.dls.componentkit.g.tabSubTitle, 4, 0, 4);
                        qVar.n(in.swiggy.dls.componentkit.g.tabTitle).f9491e.X = 2;
                        qVar.n(in.swiggy.dls.componentkit.g.tabSubTitle).f9491e.X = 2;
                        qVar.b(constraintLayout3);
                        dlsTextView5.setVisibility(str4.length() > 0 ? 0 : 8);
                        dlsTextView6.setVisibility(str3.length() > 0 ? 0 : 8);
                    }
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.v0
    public final w1 p(int i2, ViewGroup viewGroup) {
        ArrayList arrayList = this.f82164d;
        if (i2 != 1) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.dls.componentkit.i.dls_ck_sliding_tab_item_with_image, viewGroup, false);
            int i3 = in.swiggy.dls.componentkit.g.sliding_strip;
            MaterialCardView materialCardView = (MaterialCardView) com.facebook.appevents.c.u(viewInflate, i3);
            if (materialCardView != null) {
                i3 = in.swiggy.dls.componentkit.g.tabContent;
                ConstraintLayout constraintLayout = (ConstraintLayout) com.facebook.appevents.c.u(viewInflate, i3);
                if (constraintLayout != null) {
                    i3 = in.swiggy.dls.componentkit.g.tabIcon;
                    MediaItemView mediaItemView = (MediaItemView) com.facebook.appevents.c.u(viewInflate, i3);
                    if (mediaItemView != null) {
                        i3 = in.swiggy.dls.componentkit.g.tabSubTitle;
                        DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
                        if (dlsTextView != null) {
                            i3 = in.swiggy.dls.componentkit.g.tabTitle;
                            DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(viewInflate, i3);
                            if (dlsTextView2 != null) {
                                in.swiggy.android.commonsui.ui.databinding.j jVar = new in.swiggy.android.commonsui.ui.databinding.j((ConstraintLayout) viewInflate, materialCardView, constraintLayout, mediaItemView, dlsTextView, dlsTextView2);
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj : arrayList) {
                                    if (obj instanceof j) {
                                        arrayList2.add(obj);
                                    }
                                }
                                return new in.swiggy.dls.componentkit.tabs.viewholders.a(jVar, arrayList2, this.f82165e, new m(this, 2), this.f82167g);
                            }
                        }
                    }
                }
            }
            com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (obj2 instanceof i) {
                arrayList3.add(obj2);
            }
        }
        if (!arrayList3.isEmpty()) {
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                if (((i) it.next()).f82147h) {
                    View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.dls.componentkit.i.dls_ck_sliding_tab_item_v2, viewGroup, false);
                    int i4 = in.swiggy.dls.componentkit.g.label;
                    DlsTextView dlsTextView3 = (DlsTextView) com.facebook.appevents.c.u(viewInflate2, i4);
                    if (dlsTextView3 == null) {
                        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i4)));
                        return null;
                    }
                    in.swiggy.android.blpathways.databinding.h hVar = new in.swiggy.android.blpathways.databinding.h((ConstraintLayout) viewInflate2, dlsTextView3, 5);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : arrayList) {
                        if (obj3 instanceof i) {
                            arrayList4.add(obj3);
                        }
                    }
                    return new in.swiggy.dls.componentkit.tabs.viewholders.a(hVar, arrayList4, this.f82165e, new m(this, 0), this.f82167g);
                }
            }
        }
        View viewInflate3 = LayoutInflater.from(viewGroup.getContext()).inflate(in.swiggy.dls.componentkit.i.dls_ck_sliding_tab_item, viewGroup, false);
        int i5 = in.swiggy.dls.componentkit.g.label;
        DlsTextView dlsTextView4 = (DlsTextView) com.facebook.appevents.c.u(viewInflate3, i5);
        if (dlsTextView4 != null) {
            i5 = in.swiggy.dls.componentkit.g.sliding_strip;
            MaterialCardView materialCardView2 = (MaterialCardView) com.facebook.appevents.c.u(viewInflate3, i5);
            if (materialCardView2 != null) {
                in.swiggy.android.clusterwidget.databinding.g gVar = new in.swiggy.android.clusterwidget.databinding.g((ConstraintLayout) viewInflate3, dlsTextView4, materialCardView2, 6);
                ArrayList arrayList5 = new ArrayList();
                for (Object obj4 : arrayList) {
                    if (obj4 instanceof i) {
                        arrayList5.add(obj4);
                    }
                }
                return new in.swiggy.dls.componentkit.tabs.viewholders.a(gVar, arrayList5, this.f82165e, new m(this, 1), this.f82167g);
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate3.getResources().getResourceName(i5)));
        return null;
    }
}
