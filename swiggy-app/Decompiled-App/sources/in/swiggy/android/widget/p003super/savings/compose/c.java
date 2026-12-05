package in.swiggy.android.widget.p003super.savings.compose;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import com.facebook.appevents.codeless.i;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e0;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class c implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f78775a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f78776c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f78777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f78778e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f78779f;

    public /* synthetic */ c(String str, Integer num, q qVar, TextColor textColor, int i2, int i3) {
        this.f78775a = 3;
        this.f78779f = str;
        this.b = num;
        this.f78776c = qVar;
        this.f78777d = textColor;
        this.f78778e = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f78775a;
        int i3 = this.f78778e;
        Object obj3 = this.f78777d;
        Object obj4 = this.f78776c;
        Object obj5 = this.b;
        Object obj6 = this.f78779f;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.rdp.footer.compose.c) obj6).a((c2) obj5, (k0) obj4, (y) obj3, (m) obj, j.t(1 | i3));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.rdp.footer.compose.c) obj6).a((c2) obj5, (k0) obj4, (y) obj3, (m) obj, j.t(1 | i3));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((in.swiggy.android.widget.rdp.footer.compose.c) obj6).a((c2) obj5, (k0) obj4, (y) obj3, (m) obj, j.t(1 | i3));
                break;
            default:
                ((Integer) obj2).getClass();
                i.e((String) obj6, (Integer) obj5, (q) obj4, (TextColor) obj3, (m) obj, j.t(1), this.f78778e);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ c(e0 e0Var, c2 c2Var, k0 k0Var, y yVar, int i2, int i3) {
        this.f78775a = i3;
        this.f78779f = e0Var;
        this.b = c2Var;
        this.f78776c = k0Var;
        this.f78777d = yVar;
        this.f78778e = i2;
    }
}
