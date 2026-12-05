package in.swiggy.android.feature.dbbpopup.view.viewmodel;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends o implements in.swiggy.android.mvvm.base.a {
    public final String w;
    public final in.swiggy.android.dls.imageloading.h x;
    public final in.swiggy.android.dls.imageloading.g y;
    public final int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:10:0x003b  */
    public h(Context context, int i2, in.swiggy.android.feature.dbbpopup.datamodel.i iVar, kotlin.jvm.functions.c cVar, Function0 function0) {
        float fFloatValue;
        super(context, i2, iVar, cVar, function0);
        context.getClass();
        iVar.getClass();
        function0.getClass();
        in.swiggy.android.dls.imageloading.e eVar = iVar.f48332a;
        this.w = eVar.f45173a;
        this.x = eVar.b;
        this.y = eVar.f45174c;
        float f2 = context.getResources().getDisplayMetrics().widthPixels;
        Float f3 = iVar.f48340j;
        if (f3 == null) {
            fFloatValue = 0.5f;
        } else {
            f3 = f3.floatValue() <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO ? null : f3;
            if (f3 != null) {
                fFloatValue = f3.floatValue();
            } else {
                fFloatValue = 0.5f;
            }
        }
        this.z = (int) (f2 * fFloatValue);
    }

    @Override // in.swiggy.android.feature.dbbpopup.view.viewmodel.o
    public final void b() {
    }

    @Override // in.swiggy.android.feature.dbbpopup.view.viewmodel.o
    public final void c() {
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
