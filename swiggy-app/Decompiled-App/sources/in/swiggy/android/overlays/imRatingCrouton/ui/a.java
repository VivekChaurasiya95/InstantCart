package in.swiggy.android.overlays.imRatingCrouton.ui;

import androidx.compose.foundation.w;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridScrollDotIndicator;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function2 f61384a;
    public final in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f61385c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final MutableLiveData f61386d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final MutableLiveData f61387e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f61388f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f61389g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f61390h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f61391i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f61392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.a f61393k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Function2 f61394l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Function1 f61395m;
    public Function0 n;
    public final ObservableField o;
    public final w p;
    public final LinkedHashMap q;

    public a(Function2 function2, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.analytics.interfaces.a aVar) {
        cVar.getClass();
        aVar.getClass();
        this.f61384a = function2;
        this.b = cVar;
        this.f61385c = aVar;
        MutableLiveData mutableLiveData = new MutableLiveData(EmptyList.f87280a);
        this.f61386d = mutableLiveData;
        this.f61387e = mutableLiveData;
        this.f61388f = new ObservableField();
        this.f61389g = "";
        this.f61390h = "";
        this.f61391i = -1;
        this.f61392j = new ObservableInt(0);
        ObservableField observableField = new ObservableField();
        this.o = observableField;
        observableField.f(a(0));
        this.p = new w(this, 26);
        this.q = new LinkedHashMap();
    }

    public final e a(int i2) {
        e eVar = new e(new GridScrollDotIndicator("#45484D", "#9CA1AA", 6.0f, 4.0f, 4.0f, 4, 2.0f, false, null, null, 768, null), this.b, i2);
        eVar.f61413a.f(i2 > 1);
        return eVar;
    }

    public final void b(String str, Function1 function1) {
        String str2;
        LinkedHashMap linkedHashMap = this.q;
        boolean zContainsKey = linkedHashMap.containsKey(str);
        MutableLiveData mutableLiveData = this.f61386d;
        if (zContainsKey) {
            str2 = str;
        } else {
            in.swiggy.android.commonsui.utils.dls.a aVar = this.f61393k;
            if (aVar == null) {
                Intrinsics.l("feedbackIconImageUrlBuilder");
                throw null;
            }
            Function1 function2 = this.f61395m;
            Function2 function3 = this.f61394l;
            str2 = str;
            b bVar = new b(str2, this.f61389g, this.f61385c, this.f61390h, function3, function2, aVar, new in.swiggy.android.nux.loginsignup.ui.otp.a(this, 3));
            bVar.c();
            linkedHashMap.put(str2, bVar);
            mutableLiveData.setValue(CollectionsKt.E0(linkedHashMap.values()));
        }
        Object obj = linkedHashMap.get(str2);
        obj.getClass();
        function1.invoke((b) obj);
        mutableLiveData.setValue(CollectionsKt.E0(linkedHashMap.values()));
    }
}
