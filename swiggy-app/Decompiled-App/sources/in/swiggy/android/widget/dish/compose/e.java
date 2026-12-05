package in.swiggy.android.widget.dish.compose;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70752a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f70753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStyleV2 f70754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextColor f70755e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f70756f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f70757g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f70758h;

    public /* synthetic */ e(String str, String str2, TextStyleV2 textStyleV2, androidx.compose.ui.q qVar, TextColor textColor, int i2, int i3) {
        this.f70752a = 0;
        this.b = str;
        this.f70753c = str2;
        this.f70754d = textStyleV2;
        this.f70756f = qVar;
        this.f70755e = textColor;
        this.f70757g = i2;
        this.f70758h = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f70752a;
        int i3 = this.f70757g;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                t.g(androidx.compose.runtime.j.t(i3 | 1), this.f70758h, (androidx.compose.runtime.m) obj, this.f70756f, this.f70755e, this.f70754d, this.b, this.f70753c);
                break;
            case 1:
                ((Integer) obj2).getClass();
                t.o(androidx.compose.runtime.j.t(i3 | 1), this.f70758h, (androidx.compose.runtime.m) obj, this.f70756f, this.f70755e, this.f70754d, this.b, this.f70753c);
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.dish.first.compose.t.e(androidx.compose.runtime.j.t(i3 | 1), this.f70758h, (androidx.compose.runtime.m) obj, this.f70756f, this.f70755e, this.f70754d, this.b, this.f70753c);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ e(String str, String str2, TextStyleV2 textStyleV2, TextColor textColor, androidx.compose.ui.q qVar, int i2, int i3, int i4) {
        this.f70752a = i4;
        this.b = str;
        this.f70753c = str2;
        this.f70754d = textStyleV2;
        this.f70755e = textColor;
        this.f70756f = qVar;
        this.f70757g = i2;
        this.f70758h = i3;
    }
}
