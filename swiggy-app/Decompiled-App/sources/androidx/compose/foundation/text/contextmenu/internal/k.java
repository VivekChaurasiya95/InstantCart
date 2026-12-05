package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.runtime.i0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.internal.f f4625a;
    public static final androidx.compose.runtime.internal.f b;

    static {
        final int i2 = 0;
        f4625a = new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.e() { // from class: androidx.compose.foundation.text.contextmenu.internal.j
            @Override // kotlin.jvm.functions.e
            public final Object c0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                int i3;
                int i4;
                androidx.compose.foundation.text.contextmenu.data.g gVar = (androidx.compose.foundation.text.contextmenu.data.g) obj;
                androidx.compose.foundation.text.contextmenu.provider.e eVar = (androidx.compose.foundation.text.contextmenu.provider.e) obj2;
                Function0 function0 = (Function0) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj4;
                Integer num = (Integer) obj5;
                switch (i2) {
                    case 0:
                        int iIntValue = num.intValue();
                        if ((iIntValue & 6) == 0) {
                            i3 = iIntValue | ((iIntValue & 8) == 0 ? ((i0) mVar).g(gVar) : ((i0) mVar).i(gVar) ? 4 : 2);
                        } else {
                            i3 = iIntValue;
                        }
                        if ((iIntValue & 48) == 0) {
                            i3 |= (iIntValue & 64) == 0 ? ((i0) mVar).g(eVar) : ((i0) mVar).i(eVar) ? 32 : 16;
                        }
                        if ((iIntValue & 384) == 0) {
                            i3 |= ((i0) mVar).i(function0) ? 256 : 128;
                        }
                        i0 i0Var = (i0) mVar;
                        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
                            o.c(gVar, eVar, function0, i0Var, i3 & 1022);
                        } else {
                            i0Var.c0();
                        }
                        break;
                    default:
                        int iIntValue2 = num.intValue();
                        if ((iIntValue2 & 6) == 0) {
                            i4 = iIntValue2 | ((iIntValue2 & 8) == 0 ? ((i0) mVar).g(gVar) : ((i0) mVar).i(gVar) ? 4 : 2);
                        } else {
                            i4 = iIntValue2;
                        }
                        if ((iIntValue2 & 48) == 0) {
                            i4 |= (iIntValue2 & 64) == 0 ? ((i0) mVar).g(eVar) : ((i0) mVar).i(eVar) ? 32 : 16;
                        }
                        if ((iIntValue2 & 384) == 0) {
                            i4 |= ((i0) mVar).i(function0) ? 256 : 128;
                        }
                        i0 i0Var2 = (i0) mVar;
                        if (i0Var2.Z(i4 & 1, (i4 & 1171) != 1170)) {
                            o.c(gVar, eVar, function0, i0Var2, i4 & 1022);
                        } else {
                            i0Var2.c0();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }, false, 636288403);
        final int i3 = 1;
        b = new androidx.compose.runtime.internal.f(new kotlin.jvm.functions.e() { // from class: androidx.compose.foundation.text.contextmenu.internal.j
            @Override // kotlin.jvm.functions.e
            public final Object c0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                int i4;
                int i5;
                androidx.compose.foundation.text.contextmenu.data.g gVar = (androidx.compose.foundation.text.contextmenu.data.g) obj;
                androidx.compose.foundation.text.contextmenu.provider.e eVar = (androidx.compose.foundation.text.contextmenu.provider.e) obj2;
                Function0 function0 = (Function0) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj4;
                Integer num = (Integer) obj5;
                switch (i3) {
                    case 0:
                        int iIntValue = num.intValue();
                        if ((iIntValue & 6) == 0) {
                            i4 = iIntValue | ((iIntValue & 8) == 0 ? ((i0) mVar).g(gVar) : ((i0) mVar).i(gVar) ? 4 : 2);
                        } else {
                            i4 = iIntValue;
                        }
                        if ((iIntValue & 48) == 0) {
                            i4 |= (iIntValue & 64) == 0 ? ((i0) mVar).g(eVar) : ((i0) mVar).i(eVar) ? 32 : 16;
                        }
                        if ((iIntValue & 384) == 0) {
                            i4 |= ((i0) mVar).i(function0) ? 256 : 128;
                        }
                        i0 i0Var = (i0) mVar;
                        if (i0Var.Z(i4 & 1, (i4 & 1171) != 1170)) {
                            o.c(gVar, eVar, function0, i0Var, i4 & 1022);
                        } else {
                            i0Var.c0();
                        }
                        break;
                    default:
                        int iIntValue2 = num.intValue();
                        if ((iIntValue2 & 6) == 0) {
                            i5 = iIntValue2 | ((iIntValue2 & 8) == 0 ? ((i0) mVar).g(gVar) : ((i0) mVar).i(gVar) ? 4 : 2);
                        } else {
                            i5 = iIntValue2;
                        }
                        if ((iIntValue2 & 48) == 0) {
                            i5 |= (iIntValue2 & 64) == 0 ? ((i0) mVar).g(eVar) : ((i0) mVar).i(eVar) ? 32 : 16;
                        }
                        if ((iIntValue2 & 384) == 0) {
                            i5 |= ((i0) mVar).i(function0) ? 256 : 128;
                        }
                        i0 i0Var2 = (i0) mVar;
                        if (i0Var2.Z(i5 & 1, (i5 & 1171) != 1170)) {
                            o.c(gVar, eVar, function0, i0Var2, i5 & 1022);
                        } else {
                            i0Var2.c0();
                        }
                        break;
                }
                return Unit.f87273a;
            }
        }, false, -1357803046);
    }
}
