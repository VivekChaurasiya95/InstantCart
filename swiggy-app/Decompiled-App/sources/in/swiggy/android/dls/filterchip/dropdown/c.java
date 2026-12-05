package in.swiggy.android.dls.filterchip.dropdown;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends androidx.recyclerview.widget.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f45049c;

    public /* synthetic */ c(int i2) {
        this.f45049c = i2;
    }

    public static boolean c(in.swiggy.android.instamartcommons.imReels.adapter.g gVar, in.swiggy.android.instamartcommons.imReels.adapter.g gVar2) {
        if (!(gVar instanceof in.swiggy.android.instamartcommons.imReels.adapter.f) || !(gVar2 instanceof in.swiggy.android.instamartcommons.imReels.adapter.f)) {
            return gVar.getClass() == gVar2.getClass();
        }
        in.swiggy.android.instamartcommons.imReels.model.a aVar = ((in.swiggy.android.instamartcommons.imReels.adapter.f) gVar).f55136a;
        String str = aVar.f55177a;
        in.swiggy.android.instamartcommons.imReels.model.a aVar2 = ((in.swiggy.android.instamartcommons.imReels.adapter.f) gVar2).f55136a;
        return Intrinsics.e(str, aVar2.f55177a) && Intrinsics.e(aVar.b, aVar2.b);
    }

    @Override // androidx.recyclerview.widget.b
    public final boolean a(Object obj, Object obj2) {
        switch (this.f45049c) {
            case 0:
                return ((e) obj).equals((e) obj2);
            case 1:
                return ((in.swiggy.android.dochatbot.model.d) obj).equals((in.swiggy.android.dochatbot.model.d) obj2);
            case 2:
                return Intrinsics.e(((in.swiggy.android.mxn.feature.reels.a) obj).f59117c, ((in.swiggy.android.mxn.feature.reels.a) obj2).f59117c);
            case 3:
                return c((in.swiggy.android.instamartcommons.imReels.adapter.g) obj, (in.swiggy.android.instamartcommons.imReels.adapter.g) obj2);
            case 4:
                return Intrinsics.e(((in.swiggy.android.mxn.feature.reels.a) obj).f59117c, ((in.swiggy.android.mxn.feature.reels.a) obj2).f59117c);
            case 5:
                return Intrinsics.e(((in.swiggy.dls.componentkit.reels.a) obj).f81670c, ((in.swiggy.dls.componentkit.reels.a) obj2).f81670c);
            case 6:
                return ((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) obj).equals((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) obj2);
            default:
                return ((in.swiggy.dls.do_component_kit.toptoolbarwidget.model.d) obj).equals((in.swiggy.dls.do_component_kit.toptoolbarwidget.model.d) obj2);
        }
    }

    @Override // androidx.recyclerview.widget.b
    public final boolean b(Object obj, Object obj2) {
        switch (this.f45049c) {
            case 0:
                return Intrinsics.e(((e) obj).f45052a, ((e) obj2).f45052a);
            case 1:
                return Intrinsics.e(((in.swiggy.android.dochatbot.model.d) obj).f45537a, ((in.swiggy.android.dochatbot.model.d) obj2).f45537a);
            case 2:
                return Intrinsics.e(((in.swiggy.android.mxn.feature.reels.a) obj).f59117c, ((in.swiggy.android.mxn.feature.reels.a) obj2).f59117c);
            case 3:
                return c((in.swiggy.android.instamartcommons.imReels.adapter.g) obj, (in.swiggy.android.instamartcommons.imReels.adapter.g) obj2);
            case 4:
                return Intrinsics.e(((in.swiggy.android.mxn.feature.reels.a) obj).f59117c, ((in.swiggy.android.mxn.feature.reels.a) obj2).f59117c);
            case 5:
                return Intrinsics.e(((in.swiggy.dls.componentkit.reels.a) obj).f81670c, ((in.swiggy.dls.componentkit.reels.a) obj2).f81670c);
            case 6:
                return Intrinsics.e(((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) obj).f83207a, ((in.swiggy.dls.do_component_kit.sideNavigationMenuBarWidget.model.b) obj2).f83207a);
            default:
                return Intrinsics.e(((in.swiggy.dls.do_component_kit.toptoolbarwidget.model.d) obj).f83247a, ((in.swiggy.dls.do_component_kit.toptoolbarwidget.model.d) obj2).f83247a);
        }
    }
}
