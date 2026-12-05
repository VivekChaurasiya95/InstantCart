package in.swiggy.android.orderdetails.viewmodel;

import android.content.Context;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dish.dishviewmodels.s;
import in.swiggy.android.tejas.oldapi.models.order.r;
import in.swiggy.android.tejas.oldapi.models.order.t;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f61242a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableField f61243c = new ObservableField();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f61244d = new ObservableField();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f61245e = new ObservableField();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f61246f = new ObservableInt(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f61247g = new ObservableInt(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f61248h = new ObservableField();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f61249i = new ObservableField();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f61250j = new ObservableField();

    public l(t tVar, in.swiggy.android.commons.utils.contextservice.c cVar) {
        this.f61242a = tVar;
        this.b = cVar;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        t tVar = this.f61242a;
        this.f61245e.f(tVar.getDisplayText());
        this.f61243c.f(tVar.getIntermediateText());
        this.f61244d.f(s.r(tVar.getValue()));
        r meta = tVar.getMeta();
        if (meta != null) {
            float paddingTop = meta.getPaddingTop();
            Context context = ((in.swiggy.android.commons.utils.contextservice.b) this.b).f31949a;
            this.f61246f.f(com.google.android.play.core.appupdate.b.Q(paddingTop, context));
            this.f61247g.f(com.google.android.play.core.appupdate.b.Q(meta.getPaddingBottom(), context));
            in.swiggy.android.tejas.oldapi.models.order.s value = meta.getValue();
            if (value != null) {
                this.f61248h.f(new in.swiggy.android.orderdetails.utils.a(value));
            }
            in.swiggy.android.tejas.oldapi.models.order.s displayText = meta.getDisplayText();
            if (displayText != null) {
                this.f61249i.f(new in.swiggy.android.orderdetails.utils.a(displayText));
            }
            in.swiggy.android.tejas.oldapi.models.order.s intermediateText = meta.getIntermediateText();
            if (intermediateText != null) {
                this.f61250j.f(new in.swiggy.android.orderdetails.utils.a(intermediateText));
            }
        }
    }
}
