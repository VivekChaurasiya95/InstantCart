package in.swiggy.android.track.v4.viewmodels.widgetvm;

import com.swiggy.gandalf.widgets.v2.StylizedText;
import com.swiggy.gandalf.widgets.v2.SuperButtonState;
import com.swiggy.gandalf.widgets.v2.SuperButtonType;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.track.v4.data.pharma.model.c f67647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f67649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f67650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AppType f67651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f67652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dls.span.e f67653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.dls.span.e f67654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f67655l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f67656m;
    public final int n;
    public final int o;
    public final in.swiggy.android.dls.compose.superbutton.y p;
    public final int q;

    public b(in.swiggy.android.track.v4.data.pharma.model.c cVar, in.swiggy.android.track.v4.navigation.a aVar, String str, String str2, AppType appType, in.swiggy.android.analytics.interfaces.a aVar2, in.swiggy.android.commons.utils.contextservice.c cVar2) {
        String text;
        String text2;
        cVar.getClass();
        aVar.getClass();
        str.getClass();
        str2.getClass();
        appType.getClass();
        aVar2.getClass();
        cVar2.getClass();
        this.f67647d = cVar;
        this.f67648e = aVar;
        this.f67649f = str;
        this.f67650g = str2;
        this.f67651h = appType;
        this.f67652i = aVar2;
        in.swiggy.android.track.utils.b bVar = in.swiggy.android.track.utils.b.f66413a;
        StylizedText stylizedText = cVar.f66574a;
        this.f67653j = in.swiggy.android.track.utils.b.c(stylizedText);
        StylizedText stylizedText2 = cVar.b;
        this.f67654k = in.swiggy.android.track.utils.b.c(stylizedText2);
        in.swiggy.android.dls.compose.superbutton.y yVar = null;
        this.f67655l = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).A(((in.swiggy.android.commons.utils.contextservice.b) cVar2).r(), stylizedText != null ? stylizedText.getEnd_image_id() : null);
        this.f67656m = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).A(((in.swiggy.android.commons.utils.contextservice.b) cVar2).r(), stylizedText2 != null ? stylizedText2.getStart_image_id() : null);
        String body = stylizedText != null ? stylizedText.getBody() : null;
        int i2 = 8;
        this.n = (body == null || body.length() == 0) ? 8 : 0;
        String body2 = stylizedText2 != null ? stylizedText2.getBody() : null;
        if (body2 != null && body2.length() != 0) {
            i2 = 0;
        }
        this.o = i2;
        in.swiggy.android.tejas.feature.superbutton.model.a aVar3 = cVar.f66575c;
        if (aVar3 != null) {
            CTA ctaB = aVar3.b();
            String str3 = (ctaB == null || (text2 = ctaB.getText()) == null) ? "" : text2;
            CTA ctaB2 = aVar3.b();
            String str4 = (ctaB2 == null || (text = ctaB2.getText()) == null) ? "" : text;
            SuperButtonState superButtonStateE = aVar3.e();
            in.swiggy.android.dls.compose.superbutton.f fVarA = superButtonStateE != null ? in.swiggy.android.mxn.utils.a.a(superButtonStateE) : in.swiggy.android.dls.compose.superbutton.e.f44492a;
            SuperButtonType superButtonTypeF = aVar3.f();
            yVar = new in.swiggy.android.dls.compose.superbutton.y(new in.swiggy.android.dls.compose.superbutton.o(null), superButtonTypeF != null ? in.swiggy.android.mxn.utils.a.b(superButtonTypeF) : in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.c.f44481c, fVarA, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, str3, str4, (in.swiggy.android.dls.compose.superbutton.i) null, new r(this, 1), 1536);
        }
        this.p = yVar;
        this.q = cVar.f66576d ? 0 : 4;
    }
}
