package in.swiggy.android.imPdp.giftcard;

import androidx.camera.camera2.internal.t1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import in.swiggy.android.compose.instamart.giftcard.customization.GiftCardCustomizationLaunchParams;
import in.swiggy.android.compose.instamart.giftcard.customization.ui.n;
import in.swiggy.android.compose.instamart.giftcard.customization.viewmodel.j;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52759a;
    public final /* synthetic */ GiftCardCustomizationHybridFragment b;

    public /* synthetic */ f(GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment, int i2) {
        this.f52759a = i2;
        this.b = giftCardCustomizationHybridFragment;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f52759a;
        Object obj3 = l.f6605a;
        GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment = this.b;
        boolean z = false;
        int i3 = 1;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i4 = GiftCardCustomizationHybridFragment.c1;
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    GiftCardCustomizationHybridFragment giftCardCustomizationHybridFragment2 = this.b;
                    j jVar = (j) giftCardCustomizationHybridFragment2.u1();
                    boolean zI = i0Var.i(giftCardCustomizationHybridFragment2);
                    Object objU = i0Var.U();
                    if (zI || objU == obj3) {
                        Object giftCardCustomizationHybridFragment$onViewCreated$4$1$1$1 = new GiftCardCustomizationHybridFragment$onViewCreated$4$1$1$1(0, giftCardCustomizationHybridFragment2, GiftCardCustomizationHybridFragment.class, "closeSelf", "closeSelf()V", 0);
                        i0Var.t0(giftCardCustomizationHybridFragment$onViewCreated$4$1$1$1);
                        objU = giftCardCustomizationHybridFragment$onViewCreated$4$1$1$1;
                    }
                    Function0 function0 = (Function0) ((kotlin.reflect.f) objU);
                    Object obj4 = (j) giftCardCustomizationHybridFragment2.u1();
                    boolean zI2 = i0Var.i(obj4);
                    Object objU2 = i0Var.U();
                    if (zI2 || objU2 == obj3) {
                        objU2 = new GiftCardCustomizationHybridFragment$onViewCreated$4$1$2$1(0, obj4, j.class, "save", "save()V", 0);
                        i0Var.t0(objU2);
                    }
                    Function0 function1 = (Function0) ((kotlin.reflect.f) objU2);
                    GiftCardCustomizationLaunchParams giftCardCustomizationLaunchParamsF = t1.f(giftCardCustomizationHybridFragment2.getArguments());
                    if (giftCardCustomizationLaunchParamsF == null) {
                        defpackage.e.f("GiftCardCustomizationHybridFragment requires valid launch params");
                        return null;
                    }
                    n.f(jVar, function0, function1, giftCardCustomizationLaunchParamsF.b, true, false, null, i0Var, 221192);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                m mVar2 = (m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i5 = GiftCardCustomizationHybridFragment.c1;
                i0 i0Var2 = (i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    j jVar2 = (j) giftCardCustomizationHybridFragment.u1();
                    j jVar3 = (j) giftCardCustomizationHybridFragment.u1();
                    boolean zI3 = i0Var2.i(jVar3);
                    Object objU3 = i0Var2.U();
                    if (zI3 || objU3 == obj3) {
                        Object giftCardCustomizationHybridFragment$onViewCreated$5$1$1$1 = new GiftCardCustomizationHybridFragment$onViewCreated$5$1$1$1(0, jVar3, j.class, "save", "save()V", 0);
                        i0Var2.t0(giftCardCustomizationHybridFragment$onViewCreated$5$1$1$1);
                        objU3 = giftCardCustomizationHybridFragment$onViewCreated$5$1$1$1;
                    }
                    n.e(jVar2, (Function0) ((kotlin.reflect.f) objU3), null, i0Var2, 8);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 2:
                m mVar3 = (m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i6 = GiftCardCustomizationHybridFragment.c1;
                i0 i0Var3 = (i0) mVar3;
                if (i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(-273992902, new f(giftCardCustomizationHybridFragment, z ? 1 : 0), i0Var3), i0Var3, 48, 1);
                } else {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            default:
                m mVar4 = (m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                int i7 = GiftCardCustomizationHybridFragment.c1;
                i0 i0Var4 = (i0) mVar4;
                if (i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(1550818737, new f(giftCardCustomizationHybridFragment, i3), i0Var4), i0Var4, 48, 1);
                } else {
                    i0Var4.c0();
                }
                return Unit.f87273a;
        }
    }
}
