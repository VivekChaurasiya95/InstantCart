package in.swiggy.android.widget.im.cross.sell.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import androidx.compose.ui.text.style.k;
import com.facebook.internal.x;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f73509a = 1;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextColor f73510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStyleV2 f73511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f73512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f73513f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f73514g;

    public /* synthetic */ h(String str, TextColor textColor, TextStyleV2 textStyleV2, q qVar, int i2, int i3) {
        this.b = str;
        this.f73510c = textColor;
        this.f73511d = textStyleV2;
        this.f73512e = qVar;
        this.f73513f = i2;
        this.f73514g = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f73509a) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(1 & iIntValue, (iIntValue & 3) != 2)) {
                    x.g(this.b, this.f73511d, this.f73510c, this.f73512e, this.f73513f, null, this.f73514g, false, null, false, null, null, k.b, i0Var, 0, 0, 1952);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.dls.im.componentkit.items.compose.c.f(this.b, this.f73510c, this.f73511d, this.f73512e, (m) obj, androidx.compose.runtime.j.t(this.f73513f | 1), this.f73514g);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ h(String str, TextStyleV2 textStyleV2, TextColor textColor, q qVar, int i2, int i3) {
        this.b = str;
        this.f73511d = textStyleV2;
        this.f73510c = textColor;
        this.f73512e = qVar;
        this.f73513f = i2;
        this.f73514g = i3;
    }
}
