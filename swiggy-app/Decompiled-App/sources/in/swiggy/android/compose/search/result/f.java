package in.swiggy.android.compose.search.result;

import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36588a = 1;
    public final /* synthetic */ androidx.camera.core.imagecapture.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f36589c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.compose.search.result.filters.i0 f36590d;

    public /* synthetic */ f(androidx.camera.core.imagecapture.k kVar, m mVar, in.swiggy.android.compose.search.result.filters.i0 i0Var) {
        this.b = kVar;
        this.f36589c = mVar;
        this.f36590d = i0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f36588a;
        in.swiggy.android.compose.search.result.filters.i0 i0Var = this.f36590d;
        m mVar = this.f36589c;
        androidx.camera.core.imagecapture.k kVar = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.compose.search.result.filters.b) obj).getClass();
                in.swiggy.android.compose.search.result.filters.h0 h0Var = (in.swiggy.android.compose.search.result.filters.h0) i0Var.f36747i.f87960a.getValue();
                kVar.getClass();
                in.swiggy.android.compose.search.result.filters.h0 h0VarB = h0Var.b("more_filter");
                if (h0VarB != null && mVar.D(i0Var)) {
                    List listJ = mVar.j();
                    if (!listJ.isEmpty()) {
                        Iterator it = listJ.iterator();
                        while (it.hasNext()) {
                            if (((in.swiggy.android.compose.search.result.filters.i0) it.next()) == i0Var) {
                                in.swiggy.android.commonapp.search.compose.result.filters.l lVar = mVar.f36925k;
                                if (lVar.a()) {
                                    lVar.f31538c.f64476m.a();
                                }
                            }
                        }
                    }
                    i0Var.d(in.swiggy.android.compose.search.result.filters.h0.a(h0VarB, h0Var.f36726a, null, null, null, p0.c(), null, null, false, 958));
                    mVar.a(i0Var, h0VarB, true);
                }
                break;
            default:
                String str = (String) obj;
                str.getClass();
                if (((io.ktor.client.plugins.api.c) kVar.b) != null && mVar.D(i0Var)) {
                    in.swiggy.android.commonapp.search.compose.result.filters.l lVar2 = mVar.f36925k;
                    lVar2.getClass();
                    if (lVar2.a()) {
                        in.swiggy.android.smart_filters.g gVar = lVar2.b;
                        gVar.getClass();
                        gVar.f64447c = str;
                    }
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ f(in.swiggy.android.compose.search.result.filters.i0 i0Var, androidx.camera.core.imagecapture.k kVar, m mVar) {
        this.f36590d = i0Var;
        this.b = kVar;
        this.f36589c = mVar;
    }
}
