package in.swiggy.android.instamart_widgets.multivariant;

import dagger.b;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.view.decorations.d;
import in.swiggy.android.instamart_widgets.multivariant.viewmodel.f;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.c;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f54690a;

    public a(b bVar) {
        bVar.getClass();
        this.f54690a = bVar;
    }

    public final f a(c cVar, in.swiggy.android.instamart_widgets_kit.multivariant.a aVar, j jVar, boolean z, boolean z2, i iVar, k kVar, Function2 function2, Function1 function1, boolean z3, String str, HeaderStyling headerStyling, d dVar, in.swiggy.android.instamart_widgets.colorvariant.c cVar2, in.swiggy.android.instamart_widgets.imagevariant.c cVar3, in.swiggy.android.instamart_widgets.quantityvariant.c cVar4, in.swiggy.android.instamart_widgets.sizevariant.c cVar5) {
        cVar.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        f fVar = new f(cVar, aVar, jVar, z, z2, iVar, kVar, function2, function1, z3, str, headerStyling, dVar, cVar2, cVar3, cVar4, cVar5);
        this.f54690a.injectMembers(fVar);
        return fVar;
    }
}
