package in.swiggy.android.feature.search.facets;

import android.view.View;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f50285a;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = (List) obj;
        View view = (View) obj2;
        list.getClass();
        view.getClass();
        f fVar = this.f50285a;
        fVar.D = null;
        fVar.F = false;
        in.swiggy.android.facets.a aVar = fVar.d2;
        if (aVar != null) {
            aVar.r(list, view, fVar.c0, fVar.c2);
        }
        return Unit.f87273a;
    }
}
