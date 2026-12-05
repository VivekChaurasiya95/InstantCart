package in.swiggy.android.feature.listing.reminderbanner;

import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.ObservableLong;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f49522a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ObservableInt f49523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f49524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f49525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f49526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f49527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BusinessLine f49528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f49529i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableLong f49530j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableBoolean f49531k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f49532l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableBoolean f49533m;
    public final ObservableField n;
    public String o;

    public d(Function0 function0, long j2, final Function0 function1, ObservableInt observableInt, ObservableInt observableInt2, ObservableField observableField, ObservableField observableField2, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, BusinessLine businessLine, String str) {
        observableInt2.getClass();
        kVar.getClass();
        cVar.getClass();
        businessLine.getClass();
        this.f49522a = function0;
        this.b = j2;
        this.f49523c = observableInt;
        this.f49524d = observableField;
        this.f49525e = observableField2;
        this.f49526f = kVar;
        this.f49527g = cVar;
        this.f49528h = businessLine;
        this.f49529i = str;
        this.f49530j = new ObservableLong(0L);
        this.f49531k = new ObservableBoolean(false);
        this.f49532l = new ObservableInt(j2 > 0 ? 0 : 4);
        CharSequence charSequence = (CharSequence) observableField2.b;
        this.f49533m = new ObservableBoolean(!(charSequence == null || charSequence.length() == 0));
        this.n = new ObservableField(new in.swiggy.android.commonsui.view.b() { // from class: in.swiggy.android.feature.listing.reminderbanner.c
            @Override // in.swiggy.android.commonsui.view.b
            public final void a() {
                if (this.f49521a.b >= 0) {
                    ((ExpirationAlertViewModel$timerSectionViewModel$2) function1).invoke();
                }
            }
        });
        this.o = "";
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        String str = this.f49529i;
        this.f49531k.f(in.swiggy.android.tejas.feature.listing.timernudge.transformer.b.EXPIRY_CASH_ENGAGEMENT_TYPE.equals(str) || in.swiggy.android.tejas.feature.listing.timernudge.transformer.b.EXPIRY_CASH_ENGAGEMENT_DO_TYPE.equals(str));
        ObservableField observableField = this.f49525e;
        String str2 = (String) observableField.b;
        if (str2 != null && !StringsKt.T(str2)) {
            int i2 = g.dimen_12dp;
            k kVar = this.f49526f;
            this.o = in.swiggy.android.commons.utils.contextservice.c.l(this.f49527g, kVar.n(i2), kVar.n(g.dimen_12dp), (String) observableField.e(), this.f49528h, 48);
        }
        long j2 = this.b;
        ObservableLong observableLong = this.f49530j;
        ObservableInt observableInt = this.f49532l;
        if (j2 < 0) {
            observableInt.f(8);
            observableLong.e(0L);
        } else {
            long jLongValue = (((Number) ((ExpirationAlertViewModel$timerSectionViewModel$1) this.f49522a).invoke()).longValue() + j2) - System.currentTimeMillis();
            observableInt.f(0);
            observableLong.e(jLongValue);
        }
    }
}
