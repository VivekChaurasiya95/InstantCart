package in.swiggy.android.discovery.splash;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.discovery.interfaces.h;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.splashcommon.models.InitialSplashPage;
import in.swiggy.dls.componentkit.addressSelector.AddressSelectorItem;
import in.swiggy.dls.componentkit.addressSelector.ImAddressSelectorItem;
import in.swiggy.dls.do_component_kit.databinding.m1;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b;
import in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.ui.SideNavigationMenuBarWidget;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42468a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f42470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f42471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f42472f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a(View view, int[] iArr, h hVar, InitialSplashPage initialSplashPage, boolean z) {
        this.f42469c = view;
        this.f42470d = iArr;
        this.f42471e = hVar;
        this.f42472f = initialSplashPage;
        this.b = z;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0055  */
    /* JADX WARN: Code duplicated, block: B:26:0x005d  */
    @Override // java.lang.Runnable
    public final void run() {
        b bVar;
        int i2 = this.f42468a;
        Object obj = this.f42472f;
        Object obj2 = this.f42471e;
        boolean z = this.b;
        Object obj3 = this.f42470d;
        Object obj4 = this.f42469c;
        switch (i2) {
            case 0:
                View view = (View) obj4;
                int[] iArr = (int[]) obj3;
                h hVar = (h) obj2;
                InitialSplashPage initialSplashPage = (InitialSplashPage) obj;
                if (view instanceof ImAddressSelectorItem) {
                    DlsIcon addressIcon = ((ImAddressSelectorItem) view).getAddressIcon();
                    addressIcon.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    addressIcon.getLocationOnScreen(iArr);
                    ((HomeActivity) hVar).G1(iArr, initialSplashPage);
                } else if (view instanceof AddressSelectorItem) {
                    AddressSelectorItem addressSelectorItem = (AddressSelectorItem) view;
                    View sla = z ? addressSelectorItem.getSla() : addressSelectorItem.getIconIvBinding();
                    sla.setAlpha(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    sla.getLocationOnScreen(iArr);
                    ((HomeActivity) hVar).G1(iArr, initialSplashPage);
                }
                break;
            default:
                List list = (List) obj4;
                String str = (String) obj3;
                in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.adapter.b bVar2 = (in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.adapter.b) obj2;
                SideNavigationMenuBarWidget sideNavigationMenuBarWidget = (SideNavigationMenuBarWidget) obj;
                m1 m1Var = sideNavigationMenuBarWidget.f83234i;
                int i3 = SideNavigationMenuBarWidget.f83226j;
                if (!list.isEmpty()) {
                    String str2 = null;
                    if (str != null) {
                        List list2 = list;
                        if ((list2 instanceof Collection) && list2.isEmpty()) {
                            str = null;
                        } else {
                            Iterator it = list2.iterator();
                            do {
                                if (!it.hasNext()) {
                                    str = null;
                                }
                            } while (!Intrinsics.e(((b) it.next()).f83207a, str));
                        }
                        if (str == null) {
                            bVar = (b) CollectionsKt.firstOrNull(list);
                            if (bVar != null) {
                                str2 = bVar.f83207a;
                            }
                        } else {
                            str2 = str;
                        }
                    } else {
                        bVar = (b) CollectionsKt.firstOrNull(list);
                        if (bVar != null) {
                            str2 = bVar.f83207a;
                        }
                    }
                    if (z) {
                        if (str2 != null) {
                            bVar2.x(str2);
                        }
                        RecyclerView recyclerView = m1Var.x;
                        recyclerView.getClass();
                        if (recyclerView.getVisibility() == 0) {
                            m1Var.x.setVisibility(4);
                            sideNavigationMenuBarWidget.i();
                        }
                    } else if (str2 != null) {
                        bVar2.x(str2);
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ a(List list, String str, boolean z, in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.adapter.b bVar, SideNavigationMenuBarWidget sideNavigationMenuBarWidget) {
        this.f42469c = list;
        this.f42470d = str;
        this.b = z;
        this.f42471e = bVar;
        this.f42472f = sideNavigationMenuBarWidget;
    }
}
