package in.swiggy.android.searchlanding.recents;

import androidx.databinding.ObservableField;
import in.swiggy.android.customisationsheets.sheets.ui.f;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.searchlanding.p;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.nux.login.b f63734a;
    public final k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f63735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f63736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f63737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f63738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RecentsHeaderViewModel$HeaderType f63739g;

    public c(String str, in.swiggy.android.nux.login.b bVar, k kVar, in.swiggy.android.analytics.interfaces.a aVar) {
        str.getClass();
        kVar.getClass();
        this.f63734a = bVar;
        this.b = kVar;
        this.f63735c = aVar;
        this.f63736d = "";
        this.f63737e = new ObservableField("");
        this.f63738f = new f(this, 5);
        this.f63739g = RecentsHeaderViewModel$HeaderType.EMPTY;
        this.f63736d = str;
    }

    public final void a(RecentsHeaderViewModel$HeaderType recentsHeaderViewModel$HeaderType) {
        recentsHeaderViewModel$HeaderType.getClass();
        int i2 = b.f63733a[recentsHeaderViewModel$HeaderType.ordinal()];
        k kVar = this.b;
        ObservableField observableField = this.f63737e;
        if (i2 == 1) {
            observableField.f(kVar.getString(p.see_all_text));
            this.f63739g = RecentsHeaderViewModel$HeaderType.SHOW_MORE;
        } else if (i2 == 2) {
            observableField.f(kVar.getString(p.see_less_text));
            this.f63739g = RecentsHeaderViewModel$HeaderType.SHOW_LESS;
        } else if (i2 != 3) {
            androidx.work.impl.model.p.j();
        } else {
            observableField.f("");
            this.f63739g = RecentsHeaderViewModel$HeaderType.EMPTY;
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
