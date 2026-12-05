package in.swiggy.android.mxn.instamart.grid.viewModel.items;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dls.imageloading.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.im.multicategory.models.c;
import in.swiggy.android.widget.instamart.item.component.p;
import in.swiggy.android.widget.instamart.item.component.shoppingList.e;
import in.swiggy.android.widget.instamart.item.component.shoppingList.h;
import in.swiggy.android.widget.instamart.item.grid.viewModel.y0;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.d;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends y0 {
    public final in.swiggy.android.tejas.im.analytics.b q;
    public final Function0 r;
    public final int s;
    public final int t;
    public final String u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(in.swiggy.android.tejas.im.analytics.b bVar, Map map, d dVar, in.swiggy.android.analytics.interfaces.a aVar, String str, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar2, Function0 function0, int i2, int i3, String str2, j jVar, i iVar, k kVar, String str3) {
        super(bVar, map, dVar, aVar, str, businessLine, bVar2, function0, i2, i3, str2, jVar, iVar, kVar, str3);
        aVar.getClass();
        str.getClass();
        businessLine.getClass();
        str2.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        this.q = bVar;
        this.r = function0;
        this.s = i2;
        this.t = i3;
        this.u = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.y0
    public final h F0() {
        ?? arrayList;
        in.swiggy.android.tejas.commons.gradient.b bVarA;
        List listW0;
        in.swiggy.android.tejas.im.analytics.b bVar = this.q;
        List listD = bVar.c().d();
        if (listD == null || (listW0 = CollectionsKt.w0(listD, 2)) == null) {
            arrayList = EmptyList.f87280a;
        } else {
            List<in.swiggy.android.tejas.im.multicategory.models.a> list = listW0;
            arrayList = new ArrayList(b0.q(list, 10));
            for (in.swiggy.android.tejas.im.multicategory.models.a aVar : list) {
                arrayList.add(new e(aVar.e(), new in.swiggy.android.dls.imageloading.e(String.valueOf(aVar.a()), (in.swiggy.android.dls.imageloading.h) this.p.getF87262a(), (g) this.o.getF87262a()), null));
            }
        }
        ?? r13 = arrayList;
        String strH = bVar.c().h();
        String strG = bVar.c().g();
        MultiCategoryYmalDynamicViewModel$asDataModel$1$1 multiCategoryYmalDynamicViewModel$asDataModel$1$1 = new MultiCategoryYmalDynamicViewModel$asDataModel$1$1(0, this, b.class, "ctaHandler", "ctaHandler()V", 0);
        c cVarB = bVar.c().b();
        p pVarU = (cVarB == null || (bVarA = cVarB.a()) == null) ? null : androidx.camera.core.impl.utils.p.U(bVarA);
        in.swiggy.android.tejas.commons.gradient.b bVarC = bVar.c().c();
        return new h(this.s, this.t, null, pVarU, bVarC != null ? androidx.camera.core.impl.utils.p.U(bVarC) : null, strH, strG, this.u, r13, multiCategoryYmalDynamicViewModel$asDataModel$1$1);
    }
}
