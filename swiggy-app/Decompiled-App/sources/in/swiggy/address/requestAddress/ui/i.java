package in.swiggy.address.requestAddress.ui;

import android.view.View;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import in.swiggy.address.searchLocation.sources.common.ItemBackground;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class i implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.requestAddress.data.f f28438a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f28439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.address.requestAddress.actionHandler.a f28440d;

    public i(in.swiggy.address.requestAddress.data.f fVar, String str, View view, in.swiggy.address.requestAddress.actionHandler.a aVar) {
        this.f28438a = fVar;
        this.b = str;
        this.f28439c = view;
        this.f28440d = aVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        m mVar = (m) obj2;
        int iIntValue = ((Number) obj3).intValue();
        in.swiggy.address.requestAddress.data.f fVar = this.f28438a;
        ItemBackground itemBackground = fVar.f28398g;
        ((v) obj).getClass();
        i0 i0Var = (i0) mVar;
        if (i0Var.Z(iIntValue & 1, (iIntValue & 17) != 16)) {
            String str = fVar.f28395d;
            String str2 = fVar.f28396e;
            String str3 = fVar.f28394c;
            boolean z = str3 != null && str3.equals(this.b);
            in.swiggy.android.dls.icon.compose.b bVar = fVar.f28397f;
            boolean z2 = fVar.f28399h;
            List list = in.swiggy.address.searchLocation.ui.utils.a.f28861a;
            float fB = in.swiggy.address.searchLocation.ui.utils.a.b(itemBackground);
            float f2 = in.swiggy.address.searchLocation.ui.utils.a.f(itemBackground);
            View view = this.f28439c;
            boolean zI = i0Var.i(view);
            in.swiggy.address.requestAddress.actionHandler.a aVar = this.f28440d;
            boolean zI2 = zI | i0Var.i(aVar) | i0Var.i(fVar);
            Object objU = i0Var.U();
            if (zI2 || objU == l.f6605a) {
                objU = new h(0, view, aVar, fVar);
                i0Var.t0(objU);
            }
            in.swiggy.android.discovery.viewmodels.l.g(str, str2, z, bVar, z2, fB, f2, (Function0) objU, i0Var, 0);
        } else {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
