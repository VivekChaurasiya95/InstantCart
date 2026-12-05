package in.swiggy.android.compose.search.result.filters;

import androidx.compose.foundation.gestures.v0;
import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36757a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f36758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f36759d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f36760e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f36761f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f36762g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f36763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f36764i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f36765j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f36766k;

    public /* synthetic */ k(int i2, v0 v0Var, Ref$IntRef ref$IntRef, int i3, int i4, int i5, int i6, h1 h1Var, h1 h1Var2, h1 h1Var3) {
        this.b = i2;
        this.f36762g = v0Var;
        this.f36763h = ref$IntRef;
        this.f36758c = i3;
        this.f36759d = i4;
        this.f36760e = i5;
        this.f36761f = i6;
        this.f36764i = h1Var;
        this.f36765j = h1Var2;
        this.f36766k = h1Var3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f36757a;
        int i3 = this.f36761f;
        Object obj3 = this.f36766k;
        Object obj4 = this.f36765j;
        Object obj5 = this.f36764i;
        Object obj6 = this.f36763h;
        Object obj7 = this.f36762g;
        switch (i2) {
            case 0:
                v0 v0Var = (v0) obj7;
                Ref$IntRef ref$IntRef = (Ref$IntRef) obj6;
                h1 h1Var = (h1) obj4;
                h1 h1Var2 = (h1) obj3;
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                if (((Boolean) ((Function0) ((h1) obj5).getValue()).invoke()).booleanValue()) {
                    int iB = kotlin.math.c.b(this.b * fFloatValue);
                    v0Var.a(iB - ref$IntRef.f87427a);
                    ref$IntRef.f87427a = iB;
                    h1Var.setValue(Integer.valueOf(kotlin.math.c.b(this.f36759d * fFloatValue) + this.f36758c));
                    int i4 = this.f36760e;
                    h1Var2.setValue(Integer.valueOf(kotlin.math.c.b((i3 - i4) * fFloatValue) + i4));
                }
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.composer.common.g.f((String) obj7, this.b, this.f36758c, (androidx.compose.ui.layout.p) obj6, this.f36759d, this.f36760e, (String) obj5, (androidx.compose.ui.q) obj4, (String) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ k(String str, int i2, int i3, androidx.compose.ui.layout.p pVar, int i4, int i5, String str2, androidx.compose.ui.q qVar, String str3, int i6) {
        this.f36762g = str;
        this.b = i2;
        this.f36758c = i3;
        this.f36763h = pVar;
        this.f36759d = i4;
        this.f36760e = i5;
        this.f36764i = str2;
        this.f36765j = qVar;
        this.f36766k = str3;
        this.f36761f = i6;
    }
}
