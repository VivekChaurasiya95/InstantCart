package in.swiggy.address.formV2.ui.common;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28222a;
    public final /* synthetic */ q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.f f28223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f28224d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f28225e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f28226f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f28227g;

    public /* synthetic */ g(q qVar, androidx.compose.ui.f fVar, int i2, String str, int i3, int i4, int i5) {
        this.f28222a = i5;
        this.b = qVar;
        this.f28223c = fVar;
        this.f28224d = i2;
        this.f28225e = str;
        this.f28226f = i3;
        this.f28227g = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28222a;
        int i3 = this.f28226f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                e.f(this.b, this.f28223c, this.f28224d, this.f28225e, (m) obj, j.t(i3 | 1), this.f28227g);
                break;
            case 1:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.b(this.b, this.f28223c, this.f28224d, this.f28225e, (m) obj, j.t(i3 | 1), this.f28227g);
                break;
            case 2:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.list.expandable.cta.di.a.d(this.b, this.f28223c, this.f28224d, this.f28225e, (m) obj, j.t(i3 | 1), this.f28227g);
                break;
            default:
                ((Integer) obj2).getClass();
                com.facebook.appevents.ml.g.d(this.b, this.f28223c, this.f28224d, this.f28225e, (m) obj, j.t(i3 | 1), this.f28227g);
                break;
        }
        return Unit.f87273a;
    }
}
