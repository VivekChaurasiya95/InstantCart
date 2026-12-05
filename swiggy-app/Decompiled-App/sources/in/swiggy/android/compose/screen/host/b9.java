package in.swiggy.android.compose.screen.host;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b9 implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34677a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStyleV2 f34679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f34680e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextColor f34681f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f34682g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f34683h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f34684i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f34685j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f34686k;

    public /* synthetic */ b9(String str, TextStyleV2 textStyleV2, TextColor textColor, androidx.compose.ui.q qVar, int i2, int i3, androidx.compose.ui.graphics.a0 a0Var, androidx.compose.ui.text.style.k kVar, int i4, int i5) {
        this.f34677a = 2;
        this.b = str;
        this.f34679d = textStyleV2;
        this.f34681f = textColor;
        this.f34682g = qVar;
        this.f34683h = i2;
        this.f34684i = i3;
        this.f34678c = a0Var;
        this.f34680e = kVar;
        this.f34685j = i4;
        this.f34686k = i5;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f34677a) {
            case 0:
                ((Integer) obj2).getClass();
                e9.h(this.b, (List) this.f34678c, this.f34679d, (TextStyleV2) this.f34680e, this.f34681f, this.f34682g, this.f34683h, this.f34684i, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f34685j | 1), this.f34686k);
                break;
            case 1:
                ((Integer) obj2).getClass();
                e9.h(this.b, (List) this.f34678c, this.f34679d, (TextStyleV2) this.f34680e, this.f34681f, this.f34682g, this.f34683h, this.f34684i, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f34685j | 1), this.f34686k);
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.open.item.v4.compose.y.b(this.b, this.f34679d, this.f34681f, this.f34682g, this.f34683h, this.f34684i, (androidx.compose.ui.graphics.a0) this.f34678c, (androidx.compose.ui.text.style.k) this.f34680e, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f34685j | 1), this.f34686k);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b9(String str, List list, TextStyleV2 textStyleV2, TextStyleV2 textStyleV3, TextColor textColor, androidx.compose.ui.q qVar, int i2, int i3, int i4, int i5, int i6) {
        this.f34677a = i6;
        this.b = str;
        this.f34678c = list;
        this.f34679d = textStyleV2;
        this.f34680e = textStyleV3;
        this.f34681f = textColor;
        this.f34682g = qVar;
        this.f34683h = i2;
        this.f34684i = i3;
        this.f34685j = i4;
        this.f34686k = i5;
    }
}
