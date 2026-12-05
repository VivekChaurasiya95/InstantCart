package in.swiggy.android.dls.compose.textview;

import com.facebook.internal.x;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class d implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44553a;
    public final /* synthetic */ androidx.compose.ui.q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.h f44554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextColor f44555d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f44556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.style.j f44557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f44558g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f44559h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Function1 f44560i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Map f44561j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f44562k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ int f44563l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f44564m;
    public final /* synthetic */ Enum n;

    public /* synthetic */ d(androidx.compose.ui.q qVar, androidx.compose.ui.text.h hVar, Enum r3, TextColor textColor, int i2, androidx.compose.ui.text.style.j jVar, int i3, boolean z, Function1 function1, Map map, boolean z2, int i4, int i5, int i6) {
        this.f44553a = i6;
        this.b = qVar;
        this.f44554c = hVar;
        this.n = r3;
        this.f44555d = textColor;
        this.f44556e = i2;
        this.f44557f = jVar;
        this.f44558g = i3;
        this.f44559h = z;
        this.f44560i = function1;
        this.f44561j = map;
        this.f44562k = z2;
        this.f44563l = i4;
        this.f44564m = i5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f44553a;
        int i3 = this.f44563l;
        Enum r3 = this.n;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                x.c(this.b, this.f44554c, (TextStyle) r3, this.f44555d, this.f44556e, this.f44557f, this.f44558g, this.f44559h, this.f44560i, this.f44561j, this.f44562k, (androidx.compose.runtime.m) obj, iT, this.f44564m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                x.d(this.b, this.f44554c, (TextStyleV2) r3, this.f44555d, this.f44556e, this.f44557f, this.f44558g, this.f44559h, this.f44560i, this.f44561j, this.f44562k, (androidx.compose.runtime.m) obj, iT2, this.f44564m);
                break;
        }
        return Unit.f87273a;
    }
}
