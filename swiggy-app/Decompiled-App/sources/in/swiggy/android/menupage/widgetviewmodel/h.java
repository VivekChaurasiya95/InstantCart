package in.swiggy.android.menupage.widgetviewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57019a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f57020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function2 f57021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f57022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f57023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f57024g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f57025h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f57026i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g f57027j;

    public h(String str, int i2, int i3, in.swiggy.android.menupage.viewmodel.a aVar, Function2 function2, String str2, boolean z, int i4) {
        z = (i4 & 128) != 0 ? false : z;
        ObservableField observableField = new ObservableField(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
        aVar.getClass();
        function2.getClass();
        this.f57019a = str;
        this.b = i3;
        this.f57020c = aVar;
        this.f57021d = function2;
        this.f57022e = str2;
        this.f57023f = z;
        this.f57024g = observableField;
        this.f57025h = new ObservableBoolean();
        this.f57026i = String.valueOf(i2);
        this.f57027j = new g(this, 0);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
