package in.swiggy.android.composer.feature.referral.ui.pop;

import androidx.compose.ui.graphics.w;
import androidx.compose.ui.graphics.z0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class j implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38527a = 1;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f38528c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f38529d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f38530e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f38531f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f38532g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f38533h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f38534i;

    public /* synthetic */ j(w wVar, androidx.compose.ui.unit.g gVar, Float f2, float f3, float f4, z0 z0Var, int i2, int i3) {
        this.f38531f = wVar;
        this.f38532g = gVar;
        this.f38533h = f2;
        this.b = f3;
        this.f38528c = f4;
        this.f38534i = z0Var;
        this.f38529d = i2;
        this.f38530e = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f38527a) {
            case 0:
                ((Integer) obj2).getClass();
                m.l((String) this.f38531f, (androidx.compose.ui.q) this.f38532g, this.b, this.f38528c, (androidx.compose.ui.layout.p) this.f38533h, (BusinessLine) this.f38534i, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f38529d | 1), this.f38530e);
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.track.v4.ui.orderinfo.widgets.e.k((w) this.f38531f, (androidx.compose.ui.unit.g) this.f38532g, (Float) this.f38533h, this.b, this.f38528c, (z0) this.f38534i, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f38529d | 1), this.f38530e);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ j(String str, androidx.compose.ui.q qVar, float f2, float f3, androidx.compose.ui.layout.p pVar, BusinessLine businessLine, int i2, int i3) {
        this.f38531f = str;
        this.f38532g = qVar;
        this.b = f2;
        this.f38528c = f3;
        this.f38533h = pVar;
        this.f38534i = businessLine;
        this.f38529d = i2;
        this.f38530e = i3;
    }
}
