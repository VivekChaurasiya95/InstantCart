package in.swiggy.address.ui.editaddressV2;

import androidx.compose.ui.q;
import com.facebook.appevents.iap.t;
import com.google.android.play.core.splitinstall.o;
import in.swiggy.android.widget.dish.compose.kit.f0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class m implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28914a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f28915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f28916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f28917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f28918f;

    public /* synthetic */ m(int i2, int i3, q qVar, String str, boolean z) {
        this.f28914a = 3;
        this.f28917e = str;
        this.f28915c = i2;
        this.b = z;
        this.f28918f = qVar;
        this.f28916d = i3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f28914a;
        int i3 = this.f28915c;
        Object obj3 = this.f28918f;
        Object obj4 = this.f28917e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                int iT = androidx.compose.runtime.j.t(i3 | 1);
                boolean z = this.b;
                b.c((in.swiggy.android.composer.feature.addressHalfCard.data.a) obj4, z, (Function0) obj3, (androidx.compose.runtime.m) obj, iT, this.f28916d);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iT2 = androidx.compose.runtime.j.t(i3 | 1);
                boolean z2 = this.b;
                o.f((in.swiggy.android.dls.compose.filterchip.model.d) obj4, z2, (q) obj3, (androidx.compose.runtime.m) obj, iT2, this.f28916d);
                break;
            case 2:
                ((Integer) obj2).getClass();
                t.l((f0) obj4, (Float) obj3, this.b, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), this.f28916d);
                break;
            case 3:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.instamart.tooltip.compose.b.c((String) obj4, this.f28915c, this.b, (q) obj3, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(this.f28916d | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.griddishfirst.view.di.a.a((in.swiggy.dls.componentkit.checkbox.a) obj4, (q) obj3, this.b, (androidx.compose.runtime.m) obj, androidx.compose.runtime.j.t(i3 | 1), this.f28916d);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ m(Object obj, Object obj2, boolean z, int i2, int i3, int i4) {
        this.f28914a = i4;
        this.f28917e = obj;
        this.f28918f = obj2;
        this.b = z;
        this.f28915c = i2;
        this.f28916d = i3;
    }

    public /* synthetic */ m(Object obj, boolean z, Object obj2, int i2, int i3, int i4) {
        this.f28914a = i4;
        this.f28917e = obj;
        this.b = z;
        this.f28918f = obj2;
        this.f28915c = i2;
        this.f28916d = i3;
    }
}
