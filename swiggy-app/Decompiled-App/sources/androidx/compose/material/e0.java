package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e0 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5542a;

    public /* synthetic */ e0(int i2) {
        this.f5542a = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f5542a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (!i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (!i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            case 2:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var3 = (androidx.compose.runtime.i0) mVar3;
                if (!i0Var3.Z(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    i0Var3.c0();
                }
                return Unit.f87273a;
            case 3:
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var4 = (androidx.compose.runtime.i0) mVar4;
                if (!i0Var4.Z(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    i0Var4.c0();
                }
                return Unit.f87273a;
            case 4:
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var5 = (androidx.compose.runtime.i0) mVar5;
                if (!i0Var5.Z(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    i0Var5.c0();
                }
                return Unit.f87273a;
            case 5:
                androidx.compose.runtime.m mVar6 = (androidx.compose.runtime.m) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var6 = (androidx.compose.runtime.i0) mVar6;
                if (!i0Var6.Z(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    i0Var6.c0();
                }
                return Unit.f87273a;
            case 6:
                return (DrawerValue) ((androidx.compose.runtime.w2) ((c1) obj2).f5487a.f5861g).getValue();
            case 7:
                return (ModalBottomSheetValue) ((androidx.compose.runtime.w2) ((g2) obj2).f5608a.f5861g).getValue();
            case 8:
                return Integer.valueOf(((androidx.compose.ui.layout.y0) obj).y(((Integer) obj2).intValue()));
            case 9:
                return Integer.valueOf(((androidx.compose.ui.layout.y0) obj).O(((Integer) obj2).intValue()));
            case 10:
                return Integer.valueOf(((androidx.compose.ui.layout.y0) obj).H(((Integer) obj2).intValue()));
            case 11:
                return Integer.valueOf(((androidx.compose.ui.layout.y0) obj).b(((Integer) obj2).intValue()));
            case 12:
                return Integer.valueOf(((androidx.compose.ui.layout.y0) obj).O(((Integer) obj2).intValue()));
            case 13:
                return Integer.valueOf(((androidx.compose.ui.layout.y0) obj).y(((Integer) obj2).intValue()));
            case 14:
                return Integer.valueOf(((androidx.compose.ui.layout.y0) obj).b(((Integer) obj2).intValue()));
            default:
                return Integer.valueOf(((androidx.compose.ui.layout.y0) obj).H(((Integer) obj2).intValue()));
        }
    }
}
