package in.swiggy.android.dls.compose.addbutton;

import androidx.compose.material.q5;
import androidx.compose.runtime.i0;
import androidx.compose.ui.text.b1;
import in.swiggy.android.dls.addbutton.ItemButtonSize;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44127a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f44128c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f44129d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f44130e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f44131f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f44132g;

    public i(boolean z, String str, TextStyleV2 textStyleV2, b1 b1Var, int i2, Function1 function1) {
        this.f44127a = 4;
        this.f44131f = z;
        this.b = str;
        this.f44129d = textStyleV2;
        this.f44130e = b1Var;
        this.f44128c = i2;
        this.f44132g = function1;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    /* JADX WARN: Code duplicated, block: B:22:0x0095  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:40:0x011b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0168  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String strM0;
        boolean z;
        int i2 = this.f44127a;
        Object obj3 = this.f44132g;
        Object obj4 = this.f44130e;
        Object obj5 = this.b;
        Object obj6 = this.f44129d;
        switch (i2) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var = (i0) mVar;
                    if (i0Var.I()) {
                        i0Var.c0();
                    } else {
                        n.c((a) obj5, this.f44128c, (androidx.compose.ui.q) obj6, (ItemButtonSize) obj4, this.f44131f, (Haptic) obj3, mVar, 0);
                    }
                } else {
                    n.c((a) obj5, this.f44128c, (androidx.compose.ui.q) obj6, (ItemButtonSize) obj4, this.f44131f, (Haptic) obj3, mVar, 0);
                }
                break;
            case 1:
                a aVar = (a) obj5;
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var2 = (i0) mVar2;
                    if (i0Var2.I()) {
                        i0Var2.c0();
                    } else {
                        androidx.compose.runtime.j.a(in.swiggy.android.dls.compose.theme.v.f44894a.a(Boolean.valueOf(aVar.f44087h)), androidx.compose.runtime.internal.g.d(1061941463, new i(aVar, this.f44128c, (androidx.compose.ui.q) obj6, (ItemButtonSize) obj4, this.f44131f, (Haptic) obj3, 0), mVar2), mVar2, 56);
                    }
                } else {
                    androidx.compose.runtime.j.a(in.swiggy.android.dls.compose.theme.v.f44894a.a(Boolean.valueOf(aVar.f44087h)), androidx.compose.runtime.internal.g.d(1061941463, new i(aVar, this.f44128c, (androidx.compose.ui.q) obj6, (ItemButtonSize) obj4, this.f44131f, (Haptic) obj3, 0), mVar2), mVar2, 56);
                }
                break;
            case 2:
                androidx.compose.runtime.m mVar3 = (androidx.compose.runtime.m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var3 = (i0) mVar3;
                    if (i0Var3.I()) {
                        i0Var3.c0();
                    } else {
                        p.b((a) obj5, this.f44128c, (androidx.compose.ui.q) obj6, (ItemButtonSize) obj4, this.f44131f, (Haptic) obj3, mVar3, 0);
                    }
                } else {
                    p.b((a) obj5, this.f44128c, (androidx.compose.ui.q) obj6, (ItemButtonSize) obj4, this.f44131f, (Haptic) obj3, mVar3, 0);
                }
                break;
            case 3:
                a aVar2 = (a) obj5;
                androidx.compose.runtime.m mVar4 = (androidx.compose.runtime.m) obj;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var4 = (i0) mVar4;
                    if (i0Var4.I()) {
                        i0Var4.c0();
                    } else {
                        androidx.compose.runtime.j.a(in.swiggy.android.dls.compose.theme.v.f44894a.a(Boolean.valueOf(aVar2.f44087h)), androidx.compose.runtime.internal.g.d(-1499261435, new i(aVar2, this.f44128c, (androidx.compose.ui.q) obj6, (ItemButtonSize) obj4, this.f44131f, (Haptic) obj3, 2), mVar4), mVar4, 56);
                    }
                } else {
                    androidx.compose.runtime.j.a(in.swiggy.android.dls.compose.theme.v.f44894a.a(Boolean.valueOf(aVar2.f44087h)), androidx.compose.runtime.internal.g.d(-1499261435, new i(aVar2, this.f44128c, (androidx.compose.ui.q) obj6, (ItemButtonSize) obj4, this.f44131f, (Haptic) obj3, 2), mVar4), mVar4, 56);
                }
                break;
            default:
                androidx.compose.runtime.m mVar5 = (androidx.compose.runtime.m) obj;
                TextStyleV2 textStyleV2 = (TextStyleV2) obj6;
                if ((((Number) obj2).intValue() & 3) == 2) {
                    i0 i0Var5 = (i0) mVar5;
                    if (i0Var5.I()) {
                        i0Var5.c0();
                    } else {
                        strM0 = (String) obj5;
                        z = this.f44131f;
                        if (z) {
                            strM0 = com.facebook.internal.x.M0(strM0, textStyleV2);
                        }
                        androidx.compose.ui.q qVarM = com.facebook.internal.x.m(androidx.compose.ui.n.b, textStyleV2, z);
                        b1 b1VarP = com.facebook.internal.x.P((b1) obj4, true, z, mVar5, 0);
                        q5.b(strM0, qVarM, 0L, 0L, null, null, 0L, null, null, 0L, 1, false, this.f44128c, 0, (Function1) obj3, b1VarP, mVar5, 0, 0, 22012);
                    }
                } else {
                    strM0 = (String) obj5;
                    z = this.f44131f;
                    if (z) {
                        strM0 = com.facebook.internal.x.M0(strM0, textStyleV2);
                    }
                    androidx.compose.ui.q qVarM2 = com.facebook.internal.x.m(androidx.compose.ui.n.b, textStyleV2, z);
                    b1 b1VarP2 = com.facebook.internal.x.P((b1) obj4, true, z, mVar5, 0);
                    q5.b(strM0, qVarM2, 0L, 0L, null, null, 0L, null, null, 0L, 1, false, this.f44128c, 0, (Function1) obj3, b1VarP2, mVar5, 0, 0, 22012);
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ i(a aVar, int i2, androidx.compose.ui.q qVar, ItemButtonSize itemButtonSize, boolean z, Haptic haptic, int i3) {
        this.f44127a = i3;
        this.b = aVar;
        this.f44128c = i2;
        this.f44129d = qVar;
        this.f44130e = itemButtonSize;
        this.f44131f = z;
        this.f44132g = haptic;
    }
}
