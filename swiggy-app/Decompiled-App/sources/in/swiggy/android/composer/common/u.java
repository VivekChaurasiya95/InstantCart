package in.swiggy.android.composer.common;

import androidx.compose.runtime.s0;
import androidx.compose.ui.graphics.e1;
import androidx.compose.ui.graphics.m0;
import in.swiggy.android.repositories.cart.services.MroCartService;
import in.swiggy.android.repositories.cart.services.MroScopeMetadata;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class u implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37747a;
    public final /* synthetic */ List b;

    public /* synthetic */ u(List list, int i2) {
        this.f37747a = i2;
        this.b = list;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f37747a;
        String str = null;
        List list = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.graphics.drawscope.d dVar = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar.getClass();
                androidx.compose.ui.graphics.drawscope.d.u(dVar, new e1(9205357640488583168L, list, null), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 360.0f, 0L, new androidx.compose.ui.graphics.drawscope.h(dVar.v0(2.0f), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1, 0, null, 26), 880);
                return Unit.f87273a;
            case 1:
                return Integer.valueOf(((in.swiggy.android.composer.feature.referral.data.b) list.get(((Integer) obj).intValue())).f38146c);
            case 2:
                androidx.compose.ui.graphics.drawscope.d dVar2 = (androidx.compose.ui.graphics.drawscope.d) obj;
                dVar2.getClass();
                float fV0 = dVar2.v0(2.0f);
                float f2 = fV0 / 2.0f;
                m0 m0Var = new m0(0, (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)))) & 4294967295L), null, this.b);
                androidx.compose.ui.graphics.l lVarA = androidx.compose.ui.graphics.p.a();
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar2.h() >> 32)) - fV0;
                androidx.compose.ui.geometry.c cVarA = kotlin.jvm.internal.u.a(jFloatToRawIntBits, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (dVar2.h() & 4294967295L)) - fV0)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32));
                androidx.compose.ui.graphics.l.d(lVarA, com.bumptech.glide.d.q(cVarA.f6993a, cVarA.b, cVarA.f6994c, cVarA.f6995d, Float.MAX_VALUE, Float.MAX_VALUE));
                androidx.compose.ui.graphics.drawscope.d.i0(dVar2, lVarA, m0Var, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, new androidx.compose.ui.graphics.drawscope.h(fV0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0, 0, null, 30), 52);
                return Unit.f87273a;
            case 3:
                androidx.compose.foundation.lazy.l lVar = (androidx.compose.foundation.lazy.l) obj;
                lVar.getClass();
                lVar.n(list.size(), new s0(19, new in.swiggy.android.dosplitbill.presentation.ui.c(22), list), new in.swiggy.address.ui.editaddressV2.j(list, 13), new androidx.compose.runtime.internal.f(new in.swiggy.address.ui.editaddressV2.l(list, 4), true, 2039820996));
                return Unit.f87273a;
            case 4:
                return MroCartService.retainSelectedRestaurantIds$lambda$0$0(list, (MroScopeMetadata) obj);
            default:
                int iIntValue = ((Integer) obj).intValue();
                for (in.swiggy.android.widget.discovery.card.compose.n nVar : (Iterable) list.get(iIntValue)) {
                    String strA = nVar != null ? nVar.a() : null;
                    if (strA != null) {
                        str = strA;
                        if (str == null) {
                            return androidx.camera.camera2.internal.l.i(iIntValue, "empty-");
                        }
                        return str;
                    }
                }
                if (str == null) {
                    return androidx.camera.camera2.internal.l.i(iIntValue, "empty-");
                }
                return str;
        }
    }
}
