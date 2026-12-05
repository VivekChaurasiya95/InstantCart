package in.swiggy.android.dosplitbill.presentation.ui.components;

import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.ui.q;
import androidx.transition.h;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dosplitbill.data.model.Contact;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47317a = 0;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f47318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f47319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f47320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f47321f;

    public /* synthetic */ b(Contact contact, int i2, q qVar, int i3, int i4) {
        this.f47320e = contact;
        this.b = i2;
        this.f47321f = qVar;
        this.f47318c = i3;
        this.f47319d = i4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f47317a;
        Object obj3 = this.f47321f;
        Object obj4 = this.f47320e;
        switch (i2) {
            case 0:
                ((Integer) obj2).getClass();
                c.a((Contact) obj4, this.b, (q) obj3, (m) obj, j.t(this.f47318c | 1), this.f47319d);
                break;
            default:
                ((Integer) obj2).getClass();
                int iT = j.t(this.f47319d | 1);
                int i3 = this.b;
                int i4 = this.f47318c;
                h.k((in.swiggy.android.widget.staggered.grid.compose.kit.j) obj4, i3, i4, (BusinessLine) obj3, (m) obj, iT);
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(in.swiggy.android.widget.staggered.grid.compose.kit.j jVar, int i2, int i3, BusinessLine businessLine, int i4) {
        this.f47320e = jVar;
        this.b = i2;
        this.f47318c = i3;
        this.f47321f = businessLine;
        this.f47319d = i4;
    }
}
