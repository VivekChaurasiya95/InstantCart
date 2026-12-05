package in.swiggy.android.mxn.feature.floatingwidget;

import android.view.ViewStub;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.track.v4.viewmodels.p;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.internal.b f58834a;
    public final p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d0 f58835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f58836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f58837e;

    public d(androidx.compose.runtime.internal.b bVar, p pVar, d0 d0Var, long j2, ObservableBoolean observableBoolean) {
        bVar.getClass();
        pVar.getClass();
        d0Var.getClass();
        this.f58834a = bVar;
        this.b = pVar;
        this.f58835c = d0Var;
        this.f58836d = j2;
        this.f58837e = observableBoolean;
    }

    public final void a(in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar) {
        bVar.getClass();
        n.w(this.f58835c, null, null, new FloatyWidgetUiService$setFloatyWidgetViewModel$1$1(this, this.b, bVar, null), 3);
        ViewStub viewStub = (ViewStub) this.f58834a.f6552a;
        if (viewStub != null) {
            viewStub.setVisibility(0);
        }
    }
}
