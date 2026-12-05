package androidx.compose.material;

import android.content.Context;
import coil.request.CachePolicy;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i2 implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5648a = 1;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f5649c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f5650d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f5651e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f5652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f5653g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f5654h;

    public /* synthetic */ i2(androidx.compose.runtime.h1 h1Var, Integer num, Context context, String str, boolean z, String str2, androidx.compose.ui.layout.p pVar) {
        this.f5650d = h1Var;
        this.f5651e = num;
        this.f5652f = context;
        this.b = str;
        this.f5649c = z;
        this.f5653g = str2;
        this.f5654h = pVar;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f5648a;
        Object obj4 = this.f5654h;
        Object obj5 = this.f5653g;
        Object obj6 = this.f5652f;
        Object obj7 = this.f5651e;
        Object obj8 = this.f5650d;
        int i3 = 1;
        switch (i2) {
            case 0:
                androidx.compose.ui.graphics.a aVar = (androidx.compose.ui.graphics.a) obj8;
                androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) obj7;
                Function2 function2 = (Function2) obj6;
                androidx.compose.ui.graphics.z0 z0Var = (androidx.compose.ui.graphics.z0) obj5;
                r0 r0Var = (r0) obj4;
                Function2 function3 = (Function2) obj;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.i0) mVar).i(function3) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 19) != 18)) {
                    x4 x4Var = x4.f6075a;
                    boolean z = this.f5649c;
                    x4Var.b(this.b, function3, z, aVar, lVar, null, function2, z0Var, r0Var, null, androidx.compose.runtime.internal.g.d(-1118701585, new defpackage.o(z, lVar, r0Var, z0Var, 1), i0Var), i0Var, (iIntValue << 3) & 112, 8192);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj8;
                Integer num = (Integer) obj7;
                Context context = (Context) obj6;
                String str = (String) obj5;
                androidx.compose.ui.layout.p pVar = (androidx.compose.ui.layout.p) obj4;
                androidx.compose.foundation.layout.y yVar = (androidx.compose.foundation.layout.y) obj;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                yVar.getClass();
                long j2 = yVar.b;
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((androidx.compose.runtime.i0) mVar2).g(yVar) ? 4 : 2;
                }
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    int i4 = androidx.compose.ui.unit.b.i(j2);
                    if (i4 < 1) {
                        i4 = 1;
                    }
                    int iH = androidx.compose.ui.unit.b.h(j2);
                    if (iH < 1) {
                        iH = 1;
                    }
                    if (((Boolean) h1Var.getValue()).booleanValue()) {
                        i0Var2.j0(-1583069149);
                        if (num == null) {
                            i0Var2.j0(-1830503362);
                        } else {
                            i0Var2.j0(-1830503361);
                            androidx.compose.foundation.p.a(com.google.android.play.core.appupdate.b.A0(num.intValue(), i0Var2, 0), null, androidx.compose.foundation.layout.n2.f3607c, null, pVar, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, i0Var2, 440, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                            pVar = pVar;
                        }
                        i0Var2.s(false);
                    } else {
                        i0Var2.j0(-1833358368);
                    }
                    i0Var2.s(false);
                    coil.request.i iVar = new coil.request.i(context);
                    int i5 = i4;
                    int i6 = iH;
                    iVar.f13340c = in.swiggy.android.widget.compose.kit.r.a(i5, i6, 248, null, this.b, false, false, false, false);
                    iVar.d(this.f5649c);
                    iVar.n = Boolean.TRUE;
                    iVar.j(i5, i6);
                    CachePolicy cachePolicy = CachePolicy.ENABLED;
                    iVar.q = cachePolicy;
                    iVar.p = cachePolicy;
                    coil.request.k kVarB = iVar.b();
                    androidx.compose.foundation.layout.k0 k0Var = androidx.compose.foundation.layout.n2.f3607c;
                    boolean zG = i0Var2.g(h1Var);
                    Object objU = i0Var2.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new in.swiggy.android.widget.horizontal.menu.item.v2.compose.b(i3, h1Var);
                        i0Var2.t0(objU);
                    }
                    coil.compose.l.a(kVarB, str, k0Var, (Function1) objU, null, pVar, null, i0Var2, 384, 936);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ i2(String str, boolean z, androidx.compose.ui.graphics.a aVar, androidx.compose.foundation.interaction.l lVar, Function2 function2, androidx.compose.ui.graphics.z0 z0Var, r0 r0Var) {
        this.b = str;
        this.f5649c = z;
        this.f5650d = aVar;
        this.f5651e = lVar;
        this.f5652f = function2;
        this.f5653g = z0Var;
        this.f5654h = r0Var;
    }
}
