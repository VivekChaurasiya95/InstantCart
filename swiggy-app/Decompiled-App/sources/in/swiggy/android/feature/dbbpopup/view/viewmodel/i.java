package in.swiggy.android.feature.dbbpopup.view.viewmodel;

import android.content.Context;
import androidx.databinding.ObservableInt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends o implements in.swiggy.android.mvvm.base.a {
    public final String w;
    public final in.swiggy.android.dls.imageloading.h x;
    public final in.swiggy.android.dls.imageloading.g y;
    public final ObservableInt z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, int i2, in.swiggy.android.feature.dbbpopup.datamodel.i iVar, kotlin.jvm.functions.c cVar, Function0 function0) {
        super(context, i2, iVar, cVar, function0);
        context.getClass();
        iVar.getClass();
        function0.getClass();
        in.swiggy.android.dls.imageloading.e eVar = iVar.f48332a;
        String str = eVar.f45173a;
        this.w = str;
        this.x = eVar.b;
        this.y = eVar.f45174c;
        ObservableInt observableInt = new ObservableInt(8);
        this.z = observableInt;
        observableInt.f(str.length() > 0 ? 0 : 4);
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
