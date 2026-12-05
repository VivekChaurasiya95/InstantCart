package in.swiggy.android.widget.grid.open.item.v4.compose;

import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class m implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f72747a = 0;
    public final /* synthetic */ androidx.compose.ui.text.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextStyleV2 f72748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextColor f72749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f72750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.q f72751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f72752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.text.style.j f72753h;

    public /* synthetic */ m(androidx.compose.ui.q qVar, androidx.compose.ui.text.h hVar, TextStyleV2 textStyleV2, TextColor textColor, androidx.compose.ui.text.style.j jVar, int i2, Map map) {
        this.f72751f = qVar;
        this.b = hVar;
        this.f72748c = textStyleV2;
        this.f72749d = textColor;
        this.f72753h = jVar;
        this.f72752g = i2;
        this.f72750e = map;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f72747a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    com.facebook.internal.x.d(this.f72751f, this.b, this.f72748c, this.f72749d, 1, this.f72753h, this.f72752g, false, null, this.f72750e, false, i0Var, 0, 1408);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                y.a(this.b, this.f72748c, this.f72749d, this.f72750e, this.f72751f, this.f72752g, this.f72753h, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(1794481));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ m(androidx.compose.ui.text.h hVar, TextStyleV2 textStyleV2, TextColor textColor, Map map, androidx.compose.ui.q qVar, int i2, androidx.compose.ui.text.style.j jVar, int i3) {
        this.b = hVar;
        this.f72748c = textStyleV2;
        this.f72749d = textColor;
        this.f72750e = map;
        this.f72751f = qVar;
        this.f72752g = i2;
        this.f72753h = jVar;
    }
}
