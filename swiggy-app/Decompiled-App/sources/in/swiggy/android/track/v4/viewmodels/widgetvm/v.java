package in.swiggy.android.track.v4.viewmodels.widgetvm;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.swiggy.gandalf.widgets.v2.NBAWidget;
import com.swiggy.gandalf.widgets.v2.VegClassifier;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.dls.componentkit.view.dietindicator.VegClassifiers;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class v extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.q {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.track.v4.data.nba.model.a f67801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f67803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f67804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f67806i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f67807j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f67808k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f67809l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f67810m;
    public String n;
    public in.swiggy.android.analytics.interfaces.a o;
    public final MutableLiveData p;

    public v(in.swiggy.android.track.v4.data.nba.model.a aVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.track.v4.navigation.a aVar2, int i2, String str, String str2, in.swiggy.android.differentialapps.b bVar) {
        aVar.getClass();
        cVar.getClass();
        iVar.getClass();
        jVar.getClass();
        aVar2.getClass();
        str2.getClass();
        bVar.getClass();
        this.f67801d = aVar;
        this.f67802e = cVar;
        this.f67803f = iVar;
        this.f67804g = jVar;
        this.f67805h = aVar2;
        this.f67806i = i2;
        this.f67807j = str;
        this.f67808k = str2;
        this.f67809l = bVar;
        this.p = new MutableLiveData(R3());
    }

    public final in.swiggy.dls.componentkit.nba.datamodels.a R3() {
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.c cVar;
        in.swiggy.android.track.v4.data.nba.model.a aVar = this.f67801d;
        String str = aVar.b;
        String str2 = aVar.f66511c;
        String strF = in.swiggy.android.commons.utils.p.f(aVar.f66512d);
        if (strF == null) {
            strF = "text_color_high_emphasis";
        }
        int iF = in.swiggy.android.dlsutils.e.f(strF, "button_background_primary");
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        TextColor textColorG = in.swiggy.android.dlsutils.e.g(iF, textColor);
        in.swiggy.android.track.v4.data.nba.model.a aVar2 = this.f67801d;
        String str3 = aVar2.f66513e;
        String strF2 = in.swiggy.android.commons.utils.p.f(aVar2.f66514f);
        if (strF2 == null) {
            strF2 = "text_color_med_emphasis";
        }
        TextColor textColorG2 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(strF2, "button_background_primary"), textColor);
        in.swiggy.android.dls.imageloading.e eVar = this.f67801d.f66521m.length() == 0 ? null : new in.swiggy.android.dls.imageloading.e(this.f67801d.f66521m, in.swiggy.android.commonsui.utils.dls.j.b(this.f67804g, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.c(this.f67803f, 0, false, null, false, 30));
        RemoteLottieItem remoteLottieItem = this.f67801d.f66520l;
        in.swiggy.dls.componentkit.lottie.a aVar3 = remoteLottieItem != null ? new in.swiggy.dls.componentkit.lottie.a(remoteLottieItem.getLottieUrl(), androidx.camera.core.impl.utils.executor.i.z(remoteLottieItem.getRemoteLottieProperties().getRepeatMode()), remoteLottieItem.getRemoteLottieProperties().getRepeatCount()) : null;
        List<NBAWidget.DishItem> list = this.f67801d.f66515g;
        ArrayList arrayListS = androidx.activity.a.s(list);
        for (NBAWidget.DishItem dishItem : list) {
            VegClassifier veg_classifier = dishItem.getVeg_classifier();
            veg_classifier.getClass();
            arrayListS.add(new in.swiggy.dls.componentkit.nba.datamodels.b((veg_classifier.equals(VegClassifier.VEG_CLASSIFIER_NONVEG.INSTANCE) ? VegClassifiers.NON_VEG : veg_classifier.equals(VegClassifier.VEG_CLASSIFIER_EGG.INSTANCE) ? VegClassifiers.EGG : VegClassifiers.ELSE).name(), dishItem.getItem_name()));
        }
        in.swiggy.android.dls.compose.superbutton.y yVarS3 = S3(this.f67801d.f66518j);
        in.swiggy.android.dls.compose.superbutton.y yVarS4 = S3(this.f67801d.f66519k);
        String str4 = this.f67801d.f66516h;
        if (str4.length() == 0) {
            str4 = null;
        }
        String strF3 = in.swiggy.android.commons.utils.p.f(this.f67801d.f66517i);
        Integer numValueOf = strF3 != null ? Integer.valueOf(in.swiggy.android.dlsutils.e.f(strF3, "button_background_primary")) : null;
        Padding padding = this.f67801d.n;
        if (padding != null) {
            float top = padding.getTop();
            in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f67802e;
            Context context = bVar.f31949a;
            Context context2 = bVar.f31949a;
            cVar = new in.swiggy.dls.common_component_kit.view.dotIndicator.model.c(com.google.android.play.core.appupdate.b.Q(padding.getLeft(), context2), com.google.android.play.core.appupdate.b.Q(top, context), com.google.android.play.core.appupdate.b.Q(padding.getRight(), context2), com.google.android.play.core.appupdate.b.Q(padding.getBottom(), context2));
        } else {
            cVar = null;
        }
        this.f67809l.getClass();
        ThemeType themeType = ThemeType.DEFAULT;
        themeType.getClass();
        return new in.swiggy.dls.componentkit.nba.datamodels.a(str, str2, textColorG, str3, textColorG2, eVar, aVar3, arrayListS, yVarS3, yVarS4, str4, numValueOf, cVar, themeType == ThemeType.TOING ? ThemeColorMode.TOING : ThemeColorMode.Light, this.f67801d.p);
    }

    public final in.swiggy.android.dls.compose.superbutton.y S3(in.swiggy.android.tejas.feature.superbutton.model.a aVar) {
        if (aVar == null) {
            return null;
        }
        in.swiggy.android.dls.compose.superbutton.o oVar = new in.swiggy.android.dls.compose.superbutton.o(null);
        in.swiggy.android.foodcartcommons.services.c cVarB = in.swiggy.android.mxn.utils.a.b(aVar.f());
        in.swiggy.android.dls.compose.superbutton.f fVarA = in.swiggy.android.mxn.utils.a.a(aVar.e());
        in.swiggy.android.dls.compose.superbutton.x xVarC = in.swiggy.android.mxn.utils.a.c(aVar.d());
        ButtonElevationConfig buttonElevationConfig = ButtonElevationConfig.OFF;
        String text = aVar.b().getText();
        if (text == null) {
            text = "";
        }
        return new in.swiggy.android.dls.compose.superbutton.y(oVar, cVarB, in.swiggy.android.dls.compose.superbutton.c.f44481c, fVarA, xVarC, in.swiggy.android.dls.compose.superbutton.r.b, buttonElevationConfig, text, (String) null, (in.swiggy.android.dls.compose.superbutton.i) null, new in.swiggy.android.referral.y(16, this, aVar.b(), aVar.a()), 1792);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String screenName;
        String impressionObjectName;
        String value;
        String context;
        in.swiggy.android.track.v4.data.nba.model.a aVar = this.f67801d;
        aVar.getClass();
        if (!aVar.equals(this.f67801d)) {
            this.f67801d = aVar;
            this.p.setValue(R3());
        }
        if (this.f67810m) {
            return;
        }
        in.swiggy.android.analytics.interfaces.a aVar2 = this.o;
        if (aVar2 == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        if (aVar2 == null) {
            Intrinsics.l("swiggyEventHandler");
            throw null;
        }
        AnalyticsData analyticsData = this.f67801d.o;
        if ((analyticsData == null || (screenName = analyticsData.getScreenName()) == null) && (screenName = this.n) == null) {
            Intrinsics.l("screenName");
            throw null;
        }
        AnalyticsData analyticsData2 = this.f67801d.o;
        if (analyticsData2 == null || (impressionObjectName = analyticsData2.getImpressionObjectName()) == null) {
            impressionObjectName = "impression-nba-widget";
        }
        AnalyticsData analyticsData3 = this.f67801d.o;
        if (analyticsData3 == null || (value = analyticsData3.getValue()) == null) {
            value = this.f67808k;
        }
        AnalyticsData analyticsData4 = this.f67801d.o;
        if (analyticsData4 == null || (context = analyticsData4.getContext()) == null) {
            context = "-";
        }
        String str = context;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar3 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        in.swiggy.android.track.v4.data.nba.model.a aVar4 = this.f67801d;
        String str2 = aVar4.f66510a;
        AnalyticsData analyticsData5 = aVar4.o;
        Map<String, String> extraData = analyticsData5 != null ? analyticsData5.getExtraData() : null;
        aVar3.getClass();
        aVar2.a(aVar2.s(screenName, impressionObjectName, value, this.f67806i, str, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(this.f67807j, str2, extraData)));
        this.f67810m = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.q
    public final void v2(Object obj) {
        if (obj instanceof in.swiggy.android.track.v4.data.nba.model.a) {
            in.swiggy.android.track.v4.data.nba.model.a aVar = (in.swiggy.android.track.v4.data.nba.model.a) obj;
            if (aVar.equals(this.f67801d)) {
                return;
            }
            this.f67801d = aVar;
            this.p.setValue(R3());
        }
    }
}
