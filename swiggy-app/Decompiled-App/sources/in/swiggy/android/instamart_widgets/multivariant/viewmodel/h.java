package in.swiggy.android.instamart_widgets.multivariant.viewmodel;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.im.componentkit.items.n;
import in.swiggy.dls.im.componentkit.items.o;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f54718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f54719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f54720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f54721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f54722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f54723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableBoolean f54724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f54725k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f54726l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f54727m;
    public final ObservableField n;
    public final ObservableField o;
    public final ObservableField p;
    public final ObservableField q;
    public final ObservableField r;
    public final ObservableBoolean s;
    public final ObservableField t;
    public final ObservableInt u;
    public final ObservableField v;
    public final ObservableBoolean w;
    public final ObservableBoolean x;
    public final ObservableField y;
    public final ObservableField z;

    public h(ObservableField observableField, ObservableBoolean observableBoolean, ObservableField observableField2, ObservableInt observableInt, ObservableField observableField3, ObservableField observableField4, ObservableBoolean observableBoolean2, ObservableField observableField5, ObservableField observableField6, ObservableField observableField7, ObservableField observableField8, ObservableField observableField9, ObservableField observableField10, ObservableField observableField11, ObservableField observableField12, ObservableBoolean observableBoolean3, ObservableField observableField13, ObservableInt observableInt2, ObservableField observableField14, ObservableBoolean observableBoolean4, ObservableBoolean observableBoolean5, ObservableField observableField15) {
        observableField.getClass();
        observableBoolean.getClass();
        observableField2.getClass();
        observableInt.getClass();
        observableField3.getClass();
        observableField4.getClass();
        observableBoolean2.getClass();
        observableField5.getClass();
        observableField6.getClass();
        observableField7.getClass();
        observableField8.getClass();
        observableField9.getClass();
        observableField10.getClass();
        observableField11.getClass();
        observableField12.getClass();
        observableBoolean3.getClass();
        observableField13.getClass();
        observableInt2.getClass();
        observableField14.getClass();
        observableBoolean4.getClass();
        observableBoolean5.getClass();
        observableField15.getClass();
        this.f54718d = observableField;
        this.f54719e = observableBoolean;
        this.f54720f = observableField2;
        this.f54721g = observableInt;
        this.f54722h = observableField3;
        this.f54723i = observableField4;
        this.f54724j = observableBoolean2;
        this.f54725k = observableField5;
        this.f54726l = observableField6;
        this.f54727m = observableField7;
        this.n = observableField8;
        this.o = observableField9;
        this.p = observableField10;
        this.q = observableField11;
        this.r = observableField12;
        this.s = observableBoolean3;
        this.t = observableField13;
        this.u = observableInt2;
        this.v = observableField14;
        this.w = observableBoolean4;
        this.x = observableBoolean5;
        this.y = observableField15;
        this.z = new ObservableField();
    }

    public final void R3(ArrayList arrayList) {
        n nVar;
        if (arrayList != null) {
            if (arrayList.size() == 1) {
                o oVar = (o) arrayList.get(0);
                nVar = new n(oVar.f83924a, oVar.b, null, TextStyleV2.BODY3_NEUTRAL_BOLD, null, null, null, null, null, 1780);
            } else if (arrayList.size() == 2) {
                o oVar2 = (o) arrayList.get(0);
                o oVar3 = (o) arrayList.get(1);
                String str = oVar2.f83924a;
                TextColor textColor = oVar2.b;
                TextStyleV2 textStyleV2 = TextStyleV2.BODY3_NEUTRAL_BOLD;
                nVar = new n(str, textColor, null, textStyleV2, oVar3.f83924a, oVar3.b, textStyleV2, null, null, 1604);
            } else {
                String str2 = (String) this.f54720f.e();
                if (str2 == null) {
                    str2 = "";
                }
                nVar = new n(str2, TextColor.COLOR_PRIMARY_INSTAMART, null, TextStyleV2.BODY3_NEUTRAL_BOLD, null, null, null, null, null, 1780);
            }
            this.z.f(nVar);
        }
    }
}
