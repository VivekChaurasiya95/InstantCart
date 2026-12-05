package in.swiggy.android.dobookinglist.usecases;

import androidx.appcompat.widget.h3;
import androidx.camera.camera2.internal.f2;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.dependencyconfig.d;
import in.swiggy.android.tejas.r;
import in.swiggy.koordinates.compass.core.b;
import in.swiggy.koordinates.compass.core.dataModels.j;
import java.util.LinkedHashMap;
import kotlin.collections.p0;
import kotlinx.coroutines.flow.n;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f45354d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f45355e;

    public a(c cVar, f2 f2Var) {
        cVar.getClass();
        this.f45355e = f2Var;
    }

    public n R3(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        androidx.compose.ui.unit.a.w(str, str2, str3, str4, str5);
        str6.getClass();
        h3 h3Var = (h3) this.f45355e;
        h3Var.getClass();
        in.swiggy.koordinates.compass.impl.c cVar = (in.swiggy.koordinates.compass.impl.c) ((b) h3Var.b);
        double d2 = ((j) cVar.f85010f.getValue()).f84864a.f85061a;
        double d3 = ((j) cVar.f85010f.getValue()).f84864a.b;
        boolean zG = ((d) ((in.swiggy.android.commons.utils.a) h3Var.f710c)).g();
        in.swiggy.android.docombinedinventory.api.a aVar = (in.swiggy.android.docombinedinventory.api.a) h3Var.f709a;
        return r.d(r.INSTANCE, zG ? aVar.b(str, str2, str3, str4, String.valueOf(d2), String.valueOf(d3), str5, str6, str7) : aVar.a(str, str2, str3, str4, String.valueOf(d2), String.valueOf(d3), str5, str6, str7), (in.swiggy.android.tejas.api.c) h3Var.f712e, (in.swiggy.android.donetwork.transformers.c) h3Var.f711d, (in.swiggy.android.donetwork.transformers.a) h3Var.f713f, (in.swiggy.android.dodigitalmenu.transformers.c) h3Var.f714g, null, 66);
    }

    public n S3(LinkedHashMap linkedHashMap) {
        linkedHashMap.getClass();
        f2 f2Var = (f2) this.f45355e;
        f2Var.getClass();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        String str = (String) linkedHashMap2.remove("subPage");
        boolean zG = ((d) ((in.swiggy.android.commons.utils.a) f2Var.b)).g();
        in.swiggy.android.dobookinglist.api.a aVar = (in.swiggy.android.dobookinglist.api.a) f2Var.f1067a;
        return r.d(r.INSTANCE, zG ? aVar.a(str, p0.c(), linkedHashMap2) : aVar.b(str, p0.c(), linkedHashMap2), (in.swiggy.android.tejas.api.c) f2Var.f1069d, (in.swiggy.android.donetwork.transformers.c) f2Var.f1068c, (in.swiggy.android.donetwork.transformers.a) f2Var.f1070e, (in.swiggy.android.dodigitalmenu.transformers.c) f2Var.f1071f, null, 66);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public void init() {
        int i2 = this.f45354d;
    }

    public a(f2 f2Var) {
        this.f45355e = f2Var;
    }

    public a(c cVar, h3 h3Var) {
        cVar.getClass();
        this.f45355e = h3Var;
    }

    private final void T3() {
    }

    private final void U3() {
    }
}
