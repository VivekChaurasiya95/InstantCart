package in.swiggy.android.compose.instamart.error;

import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.stacked.widget.compose.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33162a = 0;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f33163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f33164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f33165e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f33166f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f33167g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f33168h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f33169i;

    public /* synthetic */ g(j jVar, in.swiggy.android.dls.imageloading.a aVar, q qVar, int i2, int i3, Function1 function1, boolean z, int i4, int i5) {
        this.f33167g = jVar;
        this.f33168h = aVar;
        this.f33163c = qVar;
        this.f33164d = i2;
        this.f33165e = i3;
        this.f33169i = function1;
        this.b = z;
        this.f33166f = i5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f33162a) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(385);
                i.b((j) this.f33167g, (in.swiggy.android.dls.imageloading.a) this.f33168h, this.f33163c, this.f33164d, this.f33165e, (Function1) this.f33169i, this.b, (m) obj, iT, this.f33166f);
                break;
            default:
                ((Integer) obj2).getClass();
                v.c((String) this.f33167g, (TextStyleV2) this.f33168h, (TextColor) this.f33169i, this.b, this.f33163c, this.f33164d, (m) obj, androidx.compose.runtime.j.t(this.f33165e | 1), this.f33166f);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ g(String str, TextStyleV2 textStyleV2, TextColor textColor, boolean z, q qVar, int i2, int i3, int i4) {
        this.f33167g = str;
        this.f33168h = textStyleV2;
        this.f33169i = textColor;
        this.b = z;
        this.f33163c = qVar;
        this.f33164d = i2;
        this.f33165e = i3;
        this.f33166f = i4;
    }
}
