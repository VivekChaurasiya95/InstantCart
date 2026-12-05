package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class u4 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6004a = 1;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f6005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.graphics.a f6006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2 f6007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function2 f6008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f6009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.interaction.l f6010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.layout.a2 f6011i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.graphics.z0 f6012j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ r0 f6013k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f6014l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f6015m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Function2 o;

    public /* synthetic */ u4(x4 x4Var, String str, Function2 function2, boolean z, androidx.compose.ui.graphics.a aVar, androidx.compose.foundation.interaction.l lVar, Function2 function3, Function2 function4, androidx.compose.ui.graphics.z0 z0Var, r0 r0Var, androidx.compose.foundation.layout.a2 a2Var, androidx.compose.runtime.internal.f fVar, int i2, int i3) {
        this.n = x4Var;
        this.b = str;
        this.f6005c = function2;
        this.f6009g = z;
        this.f6006d = aVar;
        this.f6010h = lVar;
        this.f6007e = function3;
        this.f6008f = function4;
        this.f6012j = z0Var;
        this.f6013k = r0Var;
        this.f6011i = a2Var;
        this.o = fVar;
        this.f6014l = i2;
        this.f6015m = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f6004a;
        int i3 = this.f6014l;
        Object obj3 = this.n;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                ((x4) obj3).b(this.b, this.f6005c, this.f6009g, this.f6006d, this.f6010h, this.f6007e, this.f6008f, this.f6012j, this.f6013k, this.f6011i, (androidx.compose.runtime.internal.f) this.o, (androidx.compose.runtime.m) obj, iT, this.f6015m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                int iT3 = androidx.compose.runtime.j.t(this.f6015m);
                l.b((TextFieldType) obj3, this.b, this.f6005c, this.f6006d, this.f6007e, this.f6008f, this.f6009g, this.f6010h, this.f6011i, this.f6012j, this.f6013k, this.o, (androidx.compose.runtime.m) obj, iT2, iT3);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ u4(TextFieldType textFieldType, String str, Function2 function2, androidx.compose.ui.graphics.a aVar, Function2 function3, Function2 function4, boolean z, androidx.compose.foundation.interaction.l lVar, androidx.compose.foundation.layout.a2 a2Var, androidx.compose.ui.graphics.z0 z0Var, r0 r0Var, Function2 function5, int i2, int i3) {
        this.n = textFieldType;
        this.b = str;
        this.f6005c = function2;
        this.f6006d = aVar;
        this.f6007e = function3;
        this.f6008f = function4;
        this.f6009g = z;
        this.f6010h = lVar;
        this.f6011i = a2Var;
        this.f6012j = z0Var;
        this.f6013k = r0Var;
        this.o = function5;
        this.f6014l = i2;
        this.f6015m = i3;
    }
}
