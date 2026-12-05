package in.swiggy.android.dodigitalmenu.viewmodel;

import android.graphics.Color;
import androidx.lifecycle.MutableLiveData;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.tejas.commons.events.grid.model.BackgroundDetailsV2;
import in.swiggy.android.tejas.commons.events.grid.model.BorderStyleV2;
import in.swiggy.android.tejas.commons.events.grid.model.ContainerStyleV2;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class h0 extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.dodigitalmenu.manager.observer.a {

    @NotNull
    public static final g0 Companion = new g0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.scenefloatingwidget.model.b f46407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f46408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f46410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final MutableLiveData f46411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.dodigitalmenu.model.response.d f46412i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f46413j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final f0 f46414k;

    public h0(in.swiggy.android.tejas.feature.scenefloatingwidget.model.b bVar, in.swiggy.android.commons.utils.contextservice.c cVar, String str, in.swiggy.android.analytics.interfaces.a aVar, yf yfVar) {
        BorderStyleV2 borderStyle;
        String color;
        BackgroundDetailsV2 background;
        String backgroundColor;
        BorderStyleV2 borderStyle2;
        String color2;
        BackgroundDetailsV2 background2;
        String backgroundColor2;
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.e eVarF;
        String strA;
        String strB;
        bVar.getClass();
        cVar.getClass();
        str.getClass();
        aVar.getClass();
        this.f46407d = bVar;
        this.f46408e = str;
        this.f46409f = aVar;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f46410g = mutableLiveData;
        this.f46411h = mutableLiveData;
        in.swiggy.android.dodigitalmenu.manager.j.a(this);
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.c cVarC = bVar.a().c();
        String strA2 = (cVarC == null || (strB = cVarC.b()) == null) ? "https://dineout-media-assets.swiggy.com/digitalMenu/bottombar/Cross.png" : ((in.swiggy.android.commons.utils.contextservice.b) cVar).A(BusinessLine.Dineout, strB);
        List listF = bVar.a().f();
        List list = listF == null ? EmptyList.f87280a : listF;
        in.swiggy.android.tejas.feature.scenefloatingwidget.model.d dVar = (in.swiggy.android.tejas.feature.scenefloatingwidget.model.d) CollectionsKt.firstOrNull(list);
        String str2 = (dVar == null || (eVarF = dVar.f()) == null || (strA = eVarF.a()) == null) ? "Menu" : strA;
        androidx.compose.ui.graphics.a0 a0VarS3 = null;
        String strC = dVar != null ? dVar.c() : null;
        ContainerStyleV2 containerStyleV2H = bVar.a().h();
        androidx.compose.ui.graphics.a0 a0VarS4 = (containerStyleV2H == null || (background2 = containerStyleV2H.getBackground()) == null || (backgroundColor2 = background2.getBackgroundColor()) == null) ? null : S3(backgroundColor2);
        ContainerStyleV2 containerStyleV2H2 = bVar.a().h();
        androidx.compose.ui.graphics.a0 a0VarS5 = (containerStyleV2H2 == null || (borderStyle2 = containerStyleV2H2.getBorderStyle()) == null || (color2 = borderStyle2.getColor()) == null) ? null : S3(color2);
        ContainerStyleV2 containerStyleV2G = bVar.a().g();
        androidx.compose.ui.graphics.a0 a0VarS6 = (containerStyleV2G == null || (background = containerStyleV2G.getBackground()) == null || (backgroundColor = background.getBackgroundColor()) == null) ? null : S3(backgroundColor);
        ContainerStyleV2 containerStyleV2G2 = bVar.a().g();
        if (containerStyleV2G2 != null && (borderStyle = containerStyleV2G2.getBorderStyle()) != null && (color = borderStyle.getColor()) != null) {
            a0VarS3 = S3(color);
        }
        mutableLiveData.setValue(new in.swiggy.android.dodigitalmenu.ui.state.a(false, list, str2, strC, strA2, new in.swiggy.android.dodigitalmenu.ui.state.b(a0VarS4, a0VarS6, a0VarS5, a0VarS3, S3(bVar.a().j().getStroke_default_color()))));
        this.f46414k = new f0(this, 0);
    }

    public static androidx.compose.ui.graphics.a0 S3(String str) {
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        try {
            return new androidx.compose.ui.graphics.a0(androidx.compose.ui.graphics.i0.b(Color.parseColor(str)));
        } catch (Exception unused) {
            return null;
        }
    }

    public final String R3(String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                jSONObject = StringsKt.T(str) ? new JSONObject() : new JSONObject(str);
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("FabButtonViewModel", e2);
                return str == null ? "{}" : str;
            }
        }
        in.swiggy.android.dodigitalmenu.model.response.d dVar = this.f46412i;
        if (dVar != null) {
            jSONObject.put("table_no", dVar.f46022c);
            jSONObject.put("pin", dVar.b);
            jSONObject.put("parentOrderId", dVar.f46026g);
        }
        String str2 = this.f46413j;
        if (str2 != null) {
            jSONObject.put("table_id", str2);
        }
        String string = JSONObjectInstrumentation.toString(jSONObject);
        string.getClass();
        return string;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        in.swiggy.android.dodigitalmenu.manager.j.b.remove(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.dodigitalmenu.manager.observer.a
    public final void x2(in.swiggy.android.widget.grid.rxcards.view.di.b bVar) {
        MutableLiveData mutableLiveData = this.f46410g;
        in.swiggy.android.dodigitalmenu.ui.state.a aVar = (in.swiggy.android.dodigitalmenu.ui.state.a) mutableLiveData.getValue();
        if (aVar == null) {
            return;
        }
        if (bVar instanceof in.swiggy.android.dodigitalmenu.manager.c) {
            mutableLiveData.setValue(in.swiggy.android.dodigitalmenu.ui.state.a.a(aVar, ((in.swiggy.android.dodigitalmenu.manager.c) bVar).b, null, null, 62));
        } else if (bVar instanceof in.swiggy.android.dodigitalmenu.manager.b) {
            in.swiggy.android.dodigitalmenu.manager.b bVar2 = (in.swiggy.android.dodigitalmenu.manager.b) bVar;
            mutableLiveData.setValue(in.swiggy.android.dodigitalmenu.ui.state.a.a(aVar, false, bVar2.f45936c, bVar2.b, 51));
            in.swiggy.android.dodigitalmenu.manager.j.b(new in.swiggy.android.dodigitalmenu.manager.c(false));
        }
    }
}
