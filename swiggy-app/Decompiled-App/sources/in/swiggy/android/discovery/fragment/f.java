package in.swiggy.android.discovery.fragment;

import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.z;
import com.google.android.material.textview.MaterialTextView;
import in.swiggy.android.commonapp.databinding.a1;
import in.swiggy.android.commonapp.databinding.q0;
import in.swiggy.android.commonapp.databinding.r0;
import in.swiggy.android.commonapp.databinding.s0;
import in.swiggy.android.commonapp.databinding.u0;
import in.swiggy.android.commonapp.databinding.w0;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.DlsStrikethroughTextView;
import in.swiggy.android.view.ContextualTriggerView;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItem;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemV2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements ViewStub.OnInflateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41913a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f41914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f41915d;

    public /* synthetic */ f(int i2, Object obj, Object obj2, Object obj3) {
        this.f41913a = i2;
        this.b = obj;
        this.f41914c = obj2;
        this.f41915d = obj3;
    }

    @Override // android.view.ViewStub.OnInflateListener
    public final void onInflate(ViewStub viewStub, View view) {
        ContextualTriggerView contextualTriggerView;
        ContextualTriggerView contextualTriggerView2;
        int i2 = this.f41913a;
        Object obj = this.f41915d;
        Object obj2 = this.f41914c;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                q0 q0Var = (q0) obj;
                int i3 = DiscoveryFragment.v2;
                ((DiscoveryFragment) obj3).N1();
                z zVar = (z) ((a1) obj2).y.b;
                w0 w0Var = zVar instanceof w0 ? (w0) zVar : null;
                if (w0Var != null && (contextualTriggerView = w0Var.w) != null) {
                    SwiggyCommonRecyclerView swiggyCommonRecyclerView = q0Var.D.w;
                    swiggyCommonRecyclerView.getClass();
                    contextualTriggerView.setupWithRecyclerView(swiggyCommonRecyclerView);
                    break;
                }
                break;
            case 1:
                r0 r0Var = (r0) obj;
                int i4 = DiscoveryFragment.v2;
                ((DiscoveryFragment) obj3).N1();
                z zVar2 = (z) ((a1) obj2).y.b;
                w0 w0Var2 = zVar2 instanceof w0 ? (w0) zVar2 : null;
                ContextualTriggerView contextualTriggerView3 = w0Var2 != null ? w0Var2.w : null;
                if (contextualTriggerView3 != null) {
                    SwiggyCommonRecyclerView swiggyCommonRecyclerView2 = r0Var.A.w;
                    swiggyCommonRecyclerView2.getClass();
                    contextualTriggerView3.setupWithRecyclerView(swiggyCommonRecyclerView2);
                }
                break;
            case 2:
                u0 u0Var = (u0) obj;
                int i5 = DiscoveryFragment.v2;
                ((DiscoveryFragment) obj3).N1();
                z zVar3 = (z) ((a1) obj2).y.b;
                w0 w0Var3 = zVar3 instanceof w0 ? (w0) zVar3 : null;
                ContextualTriggerView contextualTriggerView4 = w0Var3 != null ? w0Var3.w : null;
                if (contextualTriggerView4 != null) {
                    SwiggyCommonRecyclerView swiggyCommonRecyclerView3 = u0Var.A.w;
                    swiggyCommonRecyclerView3.getClass();
                    contextualTriggerView4.setupWithRecyclerView(swiggyCommonRecyclerView3);
                }
                break;
            case 3:
                s0 s0Var = (s0) obj;
                int i6 = DiscoveryFragment.v2;
                ((DiscoveryFragment) obj3).N1();
                z zVar4 = (z) ((a1) obj2).y.b;
                w0 w0Var4 = zVar4 instanceof w0 ? (w0) zVar4 : null;
                if (w0Var4 != null && (contextualTriggerView2 = w0Var4.w) != null) {
                    SwiggyCommonRecyclerView swiggyCommonRecyclerView4 = s0Var.C.w;
                    swiggyCommonRecyclerView4.getClass();
                    contextualTriggerView2.setupWithRecyclerView(swiggyCommonRecyclerView4);
                    break;
                }
                break;
            case 4:
                in.swiggy.android.discovery.services.y yVar = (in.swiggy.android.discovery.services.y) obj2;
                in.swiggy.android.tejas.feature.instamart.pathways.model.b bVar = (in.swiggy.android.tejas.feature.instamart.pathways.model.b) obj;
                z zVar5 = (z) ((androidx.compose.runtime.internal.b) obj3).b;
                if (zVar5 != null) {
                    zVar5.J(yVar.f42432a);
                }
                in.swiggy.android.mxn.instamart.pathways.a aVar = new in.swiggy.android.mxn.instamart.pathways.a(bVar);
                if (zVar5 != null) {
                    zVar5.N(225, aVar);
                }
                if (zVar5 != null) {
                    zVar5.j();
                }
                break;
            case 5:
                HorizontalMenuItem horizontalMenuItem = (HorizontalMenuItem) obj3;
                in.swiggy.dls.componentkit.menuitem.a aVar2 = (in.swiggy.dls.componentkit.menuitem.a) obj2;
                Integer num = (Integer) obj;
                int i7 = HorizontalMenuItem.n;
                horizontalMenuItem.f80932d = in.swiggy.dls.componentkit.databinding.b.b(view);
                horizontalMenuItem.q(aVar2, num != null ? num.intValue() : 0);
                horizontalMenuItem.s();
                break;
            case 6:
                HorizontalMenuItem horizontalMenuItem2 = (HorizontalMenuItem) obj3;
                String str = (String) obj2;
                String str2 = (String) obj;
                int i8 = HorizontalMenuItem.n;
                int i9 = in.swiggy.dls.componentkit.g.final_price_colored_toing;
                MaterialTextView materialTextView = (MaterialTextView) com.facebook.appevents.c.u(view, i9);
                if (materialTextView != null) {
                    i9 = in.swiggy.dls.componentkit.g.strikethrough_price_toing;
                    DlsStrikethroughTextView dlsStrikethroughTextView = (DlsStrikethroughTextView) com.facebook.appevents.c.u(view, i9);
                    if (dlsStrikethroughTextView != null) {
                        horizontalMenuItem2.f80930a = new in.swiggy.android.blpathways.databinding.h((ConstraintLayout) view, materialTextView, dlsStrikethroughTextView);
                        dlsStrikethroughTextView.setText(str);
                        in.swiggy.android.blpathways.databinding.h hVar = horizontalMenuItem2.f80930a;
                        if (hVar != null) {
                            ((MaterialTextView) hVar.f30564c).setText(str2);
                        }
                    }
                }
                com.google.gson.internal.c.s("Missing required view with ID: ".concat(view.getResources().getResourceName(i9)));
                break;
            default:
                HorizontalMenuItemV2 horizontalMenuItemV2 = (HorizontalMenuItemV2) obj3;
                in.swiggy.dls.componentkit.menuitem.a aVar3 = (in.swiggy.dls.componentkit.menuitem.a) obj2;
                Integer num2 = (Integer) obj;
                int i10 = HorizontalMenuItemV2.f80945g;
                horizontalMenuItemV2.f80948d = in.swiggy.dls.componentkit.databinding.b.b(view);
                horizontalMenuItemV2.l(aVar3, num2 != null ? num2.intValue() : 0);
                horizontalMenuItemV2.n();
                break;
        }
    }
}
