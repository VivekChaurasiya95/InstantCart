package in.swiggy.android.widget.rig.compose;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.widget.rig.compose.kit.z1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class f1 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f77444a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f77445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f77446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f77447e;

    public /* synthetic */ f1(in.swiggy.android.widget.stores.compose.kit.d dVar, Function0 function0, androidx.compose.ui.q qVar, int i2) {
        this.f77444a = 2;
        this.f77446d = dVar;
        this.b = function0;
        this.f77447e = qVar;
        this.f77445c = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f77444a;
        int i3 = this.f77445c;
        Object obj3 = this.b;
        Object obj4 = this.f77447e;
        Object obj5 = this.f77446d;
        switch (i2) {
            case 0:
                ((Integer) obj2).intValue();
                i1.b((z1) obj5, (in.swiggy.android.widget.compose.kit.k0) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.stacked.widget.compose.v.o((in.swiggy.android.widget.stacked.widget.compose.kit.f) obj5, (BusinessLine) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.rxcards.viewmodels.rig.o.f((in.swiggy.android.widget.stores.compose.kit.d) obj5, (Function0) obj3, (androidx.compose.ui.q) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 3:
                ((Integer) obj2).intValue();
                in.swiggy.android.widgetlist.menufooter.di.a.e((String) obj5, (String) obj4, (Function0) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                in.swiggy.android.dish.dishviewmodels.h0.h((in.swiggy.android.widget.widget.grid.dynamic.fliptext.compose.c) obj5, (in.swiggy.android.widget.compose.kit.y) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.griddishfirst.view.di.a.b((in.swiggy.dls.componentkit.checkbox.a) obj5, (androidx.compose.ui.q) obj4, (in.swiggy.dls.componentkit.checkbox.c) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                androidx.camera.core.impl.utils.executor.i.h((com.google.android.gms.ads.y) obj5, (String) obj4, (androidx.compose.ui.q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ f1(Object obj, Object obj2, Object obj3, int i2, int i3) {
        this.f77444a = i3;
        this.f77446d = obj;
        this.f77447e = obj2;
        this.b = obj3;
        this.f77445c = i2;
    }
}
