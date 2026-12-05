package in.swiggy.android.feature.dbbpopup.view.viewmodel;

import android.content.Context;
import android.graphics.Color;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.MetaInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48479a;
    public final in.swiggy.android.feature.dbbpopup.datamodel.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.c f48480c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f48481d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f48482e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f48483f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f48484g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableField f48485h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f48486i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f48487j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableInt f48488k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableInt f48489l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableInt f48490m;
    public final ObservableInt n;
    public final ObservableInt o;
    public final ObservableInt p;
    public final ObservableInt q;
    public final ObservableInt r;
    public final ObservableInt s;
    public final ObservableInt t;
    public final in.swiggy.android.feature.dbbpopup.view.adapter.e u;
    public final in.swiggy.android.dls.bottomhalfcards.c v;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v32 */
    /* JADX WARN: Type inference failed for: r0v33 */
    /* JADX WARN: Type inference failed for: r0v34 */
    public o(Context context, int i2, in.swiggy.android.feature.dbbpopup.datamodel.i iVar, kotlin.jvm.functions.c cVar, Function0 function0) {
        String link;
        String text;
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.h hVarB;
        context.getClass();
        iVar.getClass();
        function0.getClass();
        this.f48479a = i2;
        this.b = iVar;
        this.f48480c = cVar;
        ObservableField observableField = new ObservableField();
        this.f48481d = observableField;
        ObservableField observableField2 = new ObservableField();
        this.f48482e = observableField2;
        ObservableField observableField3 = new ObservableField();
        this.f48483f = observableField3;
        ObservableField observableField4 = new ObservableField();
        this.f48484g = observableField4;
        ObservableField observableField5 = new ObservableField();
        this.f48485h = observableField5;
        this.f48486i = new ObservableField();
        ObservableInt observableInt = new ObservableInt(0);
        this.f48487j = observableInt;
        ObservableInt observableInt2 = new ObservableInt(0);
        this.f48488k = observableInt2;
        ObservableInt observableInt3 = new ObservableInt(0);
        this.f48489l = observableInt3;
        ObservableInt observableInt4 = new ObservableInt(0);
        this.f48490m = observableInt4;
        ObservableInt observableInt5 = new ObservableInt(0);
        this.n = observableInt5;
        ObservableInt observableInt6 = new ObservableInt(0);
        this.o = observableInt6;
        ObservableInt observableInt7 = new ObservableInt(8);
        this.p = observableInt7;
        ObservableInt observableInt8 = new ObservableInt(8);
        this.q = observableInt8;
        ObservableInt observableInt9 = new ObservableInt(8);
        this.r = observableInt9;
        ObservableInt observableInt10 = new ObservableInt(8);
        this.s = observableInt10;
        ObservableInt observableInt11 = new ObservableInt(8);
        this.t = observableInt11;
        this.u = new in.swiggy.android.feature.dbbpopup.view.adapter.e(context, new PopupItemViewModel$longPressHandler$1(0, this, o.class, "onLongPress", "onLongPress()V", 0), new PopupItemViewModel$longPressHandler$2(0, this, o.class, "onLongPressRelease", "onLongPressRelease()V", 0));
        this.v = new in.swiggy.android.dls.bottomhalfcards.c(3, function0, this);
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g gVar = iVar.f48333c;
        int i3 = 0;
        d(observableField, observableInt, observableInt7, gVar != null ? gVar.a() : null, (gVar == null || (hVarB = gVar.b()) == null) ? null : hVarB.a());
        List list = iVar.f48335e;
        if (list.size() > 0) {
            d(observableField2, observableInt2, observableInt8, ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) list.get(0)).a(), ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) list.get(0)).b().a());
        }
        if (list.size() > 1) {
            d(observableField3, observableInt3, observableInt9, ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) list.get(1)).a(), ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) list.get(1)).b().a());
        }
        if (list.size() > 2) {
            d(observableField4, observableInt4, observableInt10, ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) list.get(2)).a(), ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) list.get(2)).b().a());
        }
        ObservableInt observableInt12 = iVar.f48334d;
        try {
            if (observableInt12 != 0) {
                try {
                    MetaInfo metaInfo = observableInt12.getMetaInfo();
                    String ctaTextColor = metaInfo != null ? metaInfo.getCtaTextColor() : null;
                    MetaInfo metaInfo2 = observableInt12.getMetaInfo();
                    String ctaBgColor = metaInfo2 != null ? metaInfo2.getCtaBgColor() : null;
                    if (ctaBgColor == null || (link = observableInt12.getLink()) == null || StringsKt.T(link) || (text = observableInt12.getText()) == null || StringsKt.T(text)) {
                        ObservableInt observableInt13 = observableInt11;
                        i3 = 8;
                        observableInt13.f(8);
                        observableInt12 = observableInt13;
                    } else {
                        observableField5.f(observableInt12.getText());
                        observableInt6.f(Color.parseColor(ctaTextColor));
                        observableInt5.f(Color.parseColor(ctaBgColor));
                        observableInt12 = observableInt11;
                        try {
                            observableInt12.f(0);
                            i3 = 8;
                            observableInt7.f(8);
                            observableInt12 = observableInt12;
                        } catch (Exception unused) {
                            i3 = 8;
                            observableInt12.f(i3);
                        }
                    }
                } catch (Exception unused2) {
                    observableInt12 = observableInt11;
                }
            } else {
                ObservableInt observableInt14 = observableInt11;
                i3 = 8;
                observableInt14.f(8);
                observableInt12 = observableInt14;
            }
        } catch (Exception unused3) {
        }
        StringBuilder sb = new StringBuilder();
        in.swiggy.android.feature.dbbpopup.datamodel.i iVar2 = this.b;
        in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g gVar2 = iVar2.f48333c;
        if (gVar2 != null) {
            sb.append(gVar2.a());
            sb.append(" ");
        }
        Iterator it = iVar2.f48335e.iterator();
        while (it.hasNext()) {
            sb.append(((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) it.next()).a());
            sb.append(" ");
        }
        this.f48486i.f(sb.toString());
    }

    public static void d(ObservableField observableField, ObservableInt observableInt, ObservableInt observableInt2, String str, String str2) {
        try {
            int color = Color.parseColor(str2);
            if (str != null && !StringsKt.T(str) && str2 != null && !StringsKt.T(str2)) {
                observableField.f(str);
                observableInt.f(color);
                observableInt2.f(0);
                return;
            }
            observableInt2.f(8);
        } catch (Exception unused) {
            observableInt2.f(8);
        }
    }

    public final void a() {
        String link;
        in.swiggy.android.feature.dbbpopup.datamodel.i iVar = this.b;
        CTAInfo cTAInfo = iVar.f48334d;
        if (cTAInfo == null || (link = cTAInfo.getLink()) == null) {
            return;
        }
        this.f48480c.invoke(link, Integer.valueOf(this.f48479a), iVar.f48337g);
    }

    public abstract void b();

    public abstract void c();
}
