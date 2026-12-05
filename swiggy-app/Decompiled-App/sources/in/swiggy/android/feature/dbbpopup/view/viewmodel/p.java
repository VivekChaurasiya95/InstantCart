package in.swiggy.android.feature.dbbpopup.view.viewmodel;

import android.content.Context;
import android.graphics.Color;
import android.text.Html;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.CTAInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.splash.MetaInfo;
import java.util.List;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48491a;
    public final in.swiggy.android.feature.dbbpopup.datamodel.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.jvm.functions.c f48492c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f48493d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableInt f48494e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableInt f48495f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableField f48496g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f48497h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableInt f48498i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f48499j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.h f48500k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.g f48501l;

    public p(Context context, int i2, in.swiggy.android.feature.dbbpopup.datamodel.i iVar, kotlin.jvm.functions.c cVar, Function0 function0) {
        String text;
        context.getClass();
        iVar.getClass();
        function0.getClass();
        this.f48491a = i2;
        this.b = iVar;
        this.f48492c = cVar;
        ObservableField observableField = new ObservableField();
        this.f48493d = observableField;
        ObservableInt observableInt = new ObservableInt(0);
        this.f48494e = observableInt;
        ObservableInt observableInt2 = new ObservableInt(8);
        this.f48495f = observableInt2;
        ObservableField observableField2 = new ObservableField();
        this.f48496g = observableField2;
        ObservableInt observableInt3 = new ObservableInt(8);
        this.f48497h = observableInt3;
        ObservableInt observableInt4 = new ObservableInt(-1);
        this.f48498i = observableInt4;
        in.swiggy.android.dls.imageloading.e eVar = iVar.f48332a;
        this.f48499j = eVar.f45173a;
        this.f48500k = eVar.b;
        this.f48501l = eVar.f45174c;
        new in.swiggy.android.feature.dbbpopup.view.adapter.e(context, new in.swiggy.android.feature.collection.compose.a(7), new in.swiggy.android.feature.collection.compose.a(8));
        List list = iVar.f48335e;
        if (!list.isEmpty()) {
            a(observableField, observableInt2, observableInt, ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) list.get(0)).a(), ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) list.get(0)).b());
        }
        if (list.size() > 1) {
            a(observableField2, observableInt3, observableInt4, ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) list.get(1)).a(), ((in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.g) list.get(1)).b());
            return;
        }
        CTAInfo cTAInfo = iVar.f48334d;
        try {
            if (cTAInfo == null) {
                observableInt3.f(8);
                return;
            }
            MetaInfo metaInfo = cTAInfo.getMetaInfo();
            String ctaTextColor = metaInfo != null ? metaInfo.getCtaTextColor() : null;
            String link = cTAInfo.getLink();
            if (link != null && !StringsKt.T(link) && (text = cTAInfo.getText()) != null && !StringsKt.T(text)) {
                observableField2.f(cTAInfo.getText());
                observableInt4.f(Color.parseColor(ctaTextColor));
                observableInt3.f(0);
                return;
            }
            observableInt3.f(8);
        } catch (Exception unused) {
            observableInt3.f(8);
        }
    }

    public static void a(ObservableField observableField, ObservableInt observableInt, ObservableInt observableInt2, String str, in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.h hVar) {
        String string;
        try {
            string = Html.fromHtml(str, 0).toString();
        } catch (Exception unused) {
            string = null;
        }
        observableField.f(string);
        observableInt.f(0);
        try {
            kotlin.k kVar = Result.b;
            observableInt2.f(Color.parseColor(hVar.a()));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
