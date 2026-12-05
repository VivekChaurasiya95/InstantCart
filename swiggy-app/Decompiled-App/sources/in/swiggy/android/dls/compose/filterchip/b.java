package in.swiggy.android.dls.compose.filterchip;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import com.google.android.play.core.splitinstall.o;
import in.swiggy.android.dls.filterchip.inline.UIType;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.stacked.widget.compose.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44208a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f44209c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f44210d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f44211e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f44212f;

    public /* synthetic */ b(in.swiggy.android.dls.compose.filterchip.model.d dVar, UIType uIType, float f2, float f3, int i2) {
        this.f44208a = 0;
        this.f44211e = dVar;
        this.f44212f = uIType;
        this.b = f2;
        this.f44209c = f3;
        this.f44210d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f44208a;
        int i3 = this.f44210d;
        Object obj3 = this.f44212f;
        Object obj4 = this.f44211e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                o.a((in.swiggy.android.dls.compose.filterchip.model.d) obj4, (UIType) obj3, this.b, this.f44209c, (m) obj, j.t(i3 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.instamart.tooltip.compose.b.a((String) obj4, this.b, this.f44209c, (q) obj3, (m) obj, j.t(i3 | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                int iT = j.t(i3 | 1);
                float f2 = this.b;
                float f3 = this.f44209c;
                v.l((h0) obj4, f2, f3, (in.swiggy.android.widget.compose.factory.a) obj3, (m) obj, iT);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(Object obj, float f2, float f3, Object obj2, int i2, int i3) {
        this.f44208a = i3;
        this.f44211e = obj;
        this.b = f2;
        this.f44209c = f3;
        this.f44212f = obj2;
        this.f44210d = i2;
    }
}
