package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.foundation.layout.c2;
import androidx.compose.material.m1;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import java.io.IOException;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class r implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38581a;
    public final /* synthetic */ long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f38584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f38585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f38586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Serializable f38587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Serializable f38588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Serializable f38589j;

    public /* synthetic */ r(Ref$BooleanRef ref$BooleanRef, long j2, Ref$LongRef ref$LongRef, okio.k0 k0Var, Ref$LongRef ref$LongRef2, Ref$LongRef ref$LongRef3, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Ref$ObjectRef ref$ObjectRef3) {
        this.f38581a = 2;
        this.f38582c = ref$BooleanRef;
        this.b = j2;
        this.f38583d = ref$LongRef;
        this.f38584e = k0Var;
        this.f38587h = ref$LongRef2;
        this.f38585f = ref$LongRef3;
        this.f38586g = ref$ObjectRef;
        this.f38588i = ref$ObjectRef2;
        this.f38589j = ref$ObjectRef3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) throws IOException {
        int i2 = this.f38581a;
        Serializable serializable = this.f38589j;
        Serializable serializable2 = this.f38588i;
        Object obj3 = this.f38586g;
        Object obj4 = this.f38585f;
        Serializable serializable3 = this.f38587h;
        Object obj5 = this.f38584e;
        Object obj6 = this.f38583d;
        Object obj7 = this.f38582c;
        switch (i2) {
            case 0:
                Function0 function0 = (Function0) obj7;
                Function1 function1 = (Function1) obj6;
                String str = (String) obj5;
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj4;
                androidx.compose.foundation.shape.f fVar = (androidx.compose.foundation.shape.f) obj3;
                String str2 = (String) serializable3;
                TextStyle textStyle = (TextStyle) serializable2;
                TextColor textColor = (TextColor) serializable;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                boolean z = (iIntValue & 3) != 2;
                int i3 = iIntValue & 1;
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(i3, z)) {
                    androidx.compose.runtime.j.a(m1.b.a(Boolean.FALSE), androidx.compose.runtime.internal.g.d(-3165689, new r(1, this.b, fVar, qVar, textColor, textStyle, str, str2, function0, function1), i0Var), i0Var, 56);
                } else {
                    i0Var.c0();
                }
                return Unit.f87273a;
            case 1:
                Function0 function2 = (Function0) obj7;
                Function1 function3 = (Function1) obj6;
                String str3 = (String) obj5;
                androidx.compose.ui.q qVar2 = (androidx.compose.ui.q) obj4;
                androidx.compose.foundation.shape.f fVar2 = (androidx.compose.foundation.shape.f) obj3;
                String str4 = (String) serializable3;
                TextStyle textStyle2 = (TextStyle) serializable2;
                TextColor textColor2 = (TextColor) serializable;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(1 & iIntValue2, (iIntValue2 & 3) != 2)) {
                    c2 c2VarA = androidx.compose.foundation.layout.k.a();
                    androidx.compose.material.j0 j0VarA = androidx.compose.material.t.a(this.b, 0L, 0L, 0L, i0Var2, 0, 14);
                    boolean zG = i0Var2.g(function2) | i0Var2.g(function3) | i0Var2.g(str3);
                    Object objU = i0Var2.U();
                    if (zG || objU == androidx.compose.runtime.l.f6605a) {
                        objU = new t(0, function2, function3, str3);
                        i0Var2.t0(objU);
                    }
                    androidx.compose.material.l.a((Function0) objU, qVar2, false, null, fVar2, j0VarA, c2VarA, androidx.compose.runtime.internal.g.d(-1695713257, new in.swiggy.android.accounts.components.ui.screen.i(4, str4, textStyle2, textColor2), i0Var2), i0Var2, 905969664, 92);
                } else {
                    i0Var2.c0();
                }
                return Unit.f87273a;
            default:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) obj7;
                Ref$LongRef ref$LongRef = (Ref$LongRef) obj6;
                okio.k0 k0Var = (okio.k0) obj5;
                Ref$LongRef ref$LongRef2 = (Ref$LongRef) serializable3;
                Ref$LongRef ref$LongRef3 = (Ref$LongRef) obj4;
                Ref$ObjectRef ref$ObjectRef = (Ref$ObjectRef) obj3;
                Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) serializable2;
                Ref$ObjectRef ref$ObjectRef3 = (Ref$ObjectRef) serializable;
                int iIntValue3 = ((Integer) obj).intValue();
                long jLongValue = ((Long) obj2).longValue();
                if (iIntValue3 != 1) {
                    if (iIntValue3 == 10) {
                        if (jLongValue < 4) {
                            kotlinx.io.a.B("bad zip: NTFS extra too short");
                            return null;
                        }
                        k0Var.skip(4L);
                        okio.internal.l.g(k0Var, (int) (jLongValue - 4), new okio.internal.j(ref$ObjectRef, k0Var, ref$ObjectRef2, ref$ObjectRef3));
                    }
                } else {
                    if (ref$BooleanRef.f87424a) {
                        kotlinx.io.a.B("bad zip: zip64 extra repeated");
                        return null;
                    }
                    ref$BooleanRef.f87424a = true;
                    if (jLongValue < this.b) {
                        kotlinx.io.a.B("bad zip: zip64 extra too short");
                        return null;
                    }
                    long jC0 = ref$LongRef.f87428a;
                    if (jC0 == 4294967295L) {
                        jC0 = k0Var.c0();
                    }
                    ref$LongRef.f87428a = jC0;
                    ref$LongRef2.f87428a = ref$LongRef2.f87428a == 4294967295L ? k0Var.c0() : 0L;
                    ref$LongRef3.f87428a = ref$LongRef3.f87428a == 4294967295L ? k0Var.c0() : 0L;
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ r(int i2, long j2, androidx.compose.foundation.shape.f fVar, androidx.compose.ui.q qVar, TextColor textColor, TextStyle textStyle, String str, String str2, Function0 function0, Function1 function1) {
        this.f38581a = i2;
        this.b = j2;
        this.f38582c = function0;
        this.f38583d = function1;
        this.f38584e = str;
        this.f38585f = qVar;
        this.f38586g = fVar;
        this.f38587h = str2;
        this.f38588i = textStyle;
        this.f38589j = textColor;
    }
}
