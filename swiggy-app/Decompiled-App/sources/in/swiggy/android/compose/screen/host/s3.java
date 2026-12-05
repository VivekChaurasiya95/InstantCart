package in.swiggy.android.compose.screen.host;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class s3 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35553a;
    public final /* synthetic */ String b;

    public /* synthetic */ s3(String str, int i2) {
        this.f35553a = i2;
        this.b = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f35553a;
        String str = this.b;
        switch (i2) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return Boolean.valueOf(!Intrinsics.e((String) entry.getKey(), str));
            case 1:
                androidx.compose.ui.semantics.b0 b0Var = (androidx.compose.ui.semantics.b0) obj;
                b0Var.getClass();
                androidx.compose.ui.semantics.y.h(b0Var, str);
                androidx.compose.ui.semantics.y.l(b0Var, 0);
                return Unit.f87273a;
            case 2:
                androidx.compose.ui.semantics.b0 b0Var2 = (androidx.compose.ui.semantics.b0) obj;
                b0Var2.getClass();
                androidx.compose.ui.semantics.y.o(b0Var2, str);
                return Unit.f87273a;
            case 3:
                androidx.compose.ui.semantics.b0 b0Var3 = (androidx.compose.ui.semantics.b0) obj;
                b0Var3.getClass();
                androidx.compose.ui.semantics.y.h(b0Var3, str);
                return Unit.f87273a;
            case 4:
                androidx.compose.ui.semantics.b0 b0Var4 = (androidx.compose.ui.semantics.b0) obj;
                b0Var4.getClass();
                androidx.compose.ui.semantics.y.h(b0Var4, str);
                androidx.compose.ui.semantics.y.l(b0Var4, 0);
                androidx.compose.ui.semantics.y.k(b0Var4, 0);
                return Unit.f87273a;
            case 5:
                androidx.compose.ui.semantics.b0 b0Var5 = (androidx.compose.ui.semantics.b0) obj;
                b0Var5.getClass();
                androidx.compose.ui.semantics.y.h(b0Var5, str);
                androidx.compose.ui.semantics.y.l(b0Var5, 0);
                androidx.compose.ui.semantics.y.k(b0Var5, 1);
                return Unit.f87273a;
            case 6:
                androidx.compose.ui.semantics.b0 b0Var6 = (androidx.compose.ui.semantics.b0) obj;
                b0Var6.getClass();
                androidx.compose.ui.semantics.y.h(b0Var6, str);
                return Unit.f87273a;
            case 7:
                androidx.compose.ui.semantics.b0 b0Var7 = (androidx.compose.ui.semantics.b0) obj;
                b0Var7.getClass();
                androidx.compose.ui.semantics.y.h(b0Var7, str);
                return Unit.f87273a;
            case 8:
                androidx.compose.ui.semantics.b0 b0Var8 = (androidx.compose.ui.semantics.b0) obj;
                b0Var8.getClass();
                androidx.compose.ui.semantics.y.h(b0Var8, str);
                return Unit.f87273a;
            case 9:
                androidx.compose.ui.semantics.b0 b0Var9 = (androidx.compose.ui.semantics.b0) obj;
                b0Var9.getClass();
                androidx.compose.ui.semantics.y.h(b0Var9, str);
                androidx.compose.ui.semantics.y.l(b0Var9, 0);
                return Unit.f87273a;
            case 10:
                androidx.compose.ui.semantics.b0 b0Var10 = (androidx.compose.ui.semantics.b0) obj;
                b0Var10.getClass();
                androidx.compose.ui.semantics.y.h(b0Var10, str);
                androidx.compose.ui.semantics.y.l(b0Var10, 0);
                return Unit.f87273a;
            case 11:
                androidx.compose.ui.semantics.b0 b0Var11 = (androidx.compose.ui.semantics.b0) obj;
                b0Var11.getClass();
                androidx.compose.ui.semantics.y.h(b0Var11, str);
                androidx.compose.ui.semantics.y.l(b0Var11, 0);
                return Unit.f87273a;
            case 12:
                androidx.compose.ui.semantics.b0 b0Var12 = (androidx.compose.ui.semantics.b0) obj;
                b0Var12.getClass();
                androidx.compose.ui.semantics.y.h(b0Var12, str);
                androidx.compose.ui.semantics.y.l(b0Var12, 0);
                return Unit.f87273a;
            case 13:
                androidx.compose.ui.semantics.b0 b0Var13 = (androidx.compose.ui.semantics.b0) obj;
                b0Var13.getClass();
                androidx.compose.ui.semantics.y.h(b0Var13, str);
                androidx.compose.ui.semantics.y.l(b0Var13, 0);
                return Unit.f87273a;
            case 14:
                androidx.compose.ui.semantics.b0 b0Var14 = (androidx.compose.ui.semantics.b0) obj;
                b0Var14.getClass();
                androidx.compose.ui.semantics.y.h(b0Var14, str);
                androidx.compose.ui.semantics.y.l(b0Var14, 0);
                return Unit.f87273a;
            case 15:
                androidx.compose.ui.semantics.b0 b0Var15 = (androidx.compose.ui.semantics.b0) obj;
                b0Var15.getClass();
                androidx.compose.ui.semantics.y.h(b0Var15, str);
                androidx.compose.ui.semantics.y.l(b0Var15, 0);
                return Unit.f87273a;
            default:
                Map.Entry entry2 = (Map.Entry) obj;
                entry2.getClass();
                return Boolean.valueOf(Intrinsics.e(((fg) entry2.getKey()).f34941a, str));
        }
    }
}
