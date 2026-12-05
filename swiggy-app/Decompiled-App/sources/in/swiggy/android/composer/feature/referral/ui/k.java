package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.z2;
import in.swiggy.android.composer.feature.referral.data.a1;
import in.swiggy.android.composer.feature.referral.data.e1;
import in.swiggy.android.composer.feature.referral.data.y0;
import in.swiggy.android.composer.feature.referral.data.z0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38444a = 1;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f38445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f38446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f38447e;

    public /* synthetic */ k(in.swiggy.android.composer.feature.referral.data.b0 b0Var, Function1 function1, Function0 function0, h1 h1Var, int i2) {
        this.f38445c = b0Var;
        this.b = function1;
        this.f38446d = function0;
        this.f38447e = h1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38444a;
        Object obj3 = this.f38446d;
        Object obj4 = this.b;
        Object obj5 = this.f38447e;
        Object obj6 = this.f38445c;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                c.c((ArrayList) obj6, (String) obj3, (a1) obj5, (Function1) obj4, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                e.D((in.swiggy.android.composer.feature.referral.data.b0) obj6, (Function1) obj4, (Function0) obj3, (h1) obj5, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1));
                break;
            default:
                y0 y0Var = (y0) obj6;
                z0 z0Var = (z0) obj5;
                h1 h1Var = (h1) obj4;
                String str = (String) obj3;
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    String str2 = y0Var.f38316a;
                    i0Var.j0(1043118094);
                    z2 z2Var = in.swiggy.android.dls.compose.theme.e0.f44707a;
                    in.swiggy.android.dls.compose.theme.d0 d0Var = (in.swiggy.android.dls.compose.theme.d0) com.google.android.gms.internal.mlkit_genai_prompt.a.e(i0Var, false, (in.swiggy.android.dls.compose.theme.d0) i0Var.k(z2Var), 1043118094, z2Var);
                    i0Var.s(false);
                    d0Var.getClass();
                    e1 e1Var = z0Var.f38318a;
                    Function1 function1 = e1Var != null ? e1Var.o : null;
                    e1 e1Var2 = z0Var.b;
                    e.J(h1Var, str2, str, function1, e1Var2 != null ? e1Var2.q : null, "search-referral-landing", 16.0f, 16.0f, i0Var, 196608, 0);
                } else {
                    i0Var.c0();
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ k(y0 y0Var, z0 z0Var, h1 h1Var, String str) {
        this.f38445c = y0Var;
        this.f38447e = z0Var;
        this.b = h1Var;
        this.f38446d = str;
    }

    public /* synthetic */ k(ArrayList arrayList, String str, a1 a1Var, Function1 function1, int i2) {
        this.f38445c = arrayList;
        this.f38446d = str;
        this.f38447e = a1Var;
        this.b = function1;
    }
}
