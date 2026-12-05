package in.swiggy.android.mxn.feature.home;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.android.exoplayer2.r;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.feature.home.video.f;
import in.swiggy.android.perfkit.mediapolicy.e;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.widget.commons.d;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends d implements g {
    public r A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public VideoCard F;
    public final ObservableBoolean G;
    public final ObservableField H;
    public String I;
    public String J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f58948a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f58949c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f58950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f58951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f58952f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f58953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f58954h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f58955i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f58956j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f58957k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f58958l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f58959m;
    public final String n;
    public final in.swiggy.android.repositories.interfaces.b o;
    public final in.swiggy.android.analytics.newrelic.b p;
    public final Function0 q;
    public final Function1 r;
    public final String s;
    public final Function0 t;
    public final Function0 u;
    public final BusinessLine v;
    public final e w;
    public f x;
    public in.swiggy.android.apputils.interfaces.c y;
    public d0 z;

    public b(Object obj, int i2, int i3, SharedPreferences sharedPreferences, in.swiggy.android.mxn.grid.basevm.c cVar, int i4, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.mxn.grid.viewmodels.r rVar, Map map, in.swiggy.android.analytics.interfaces.a aVar, boolean z, String str, String str2, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.analytics.newrelic.b bVar2, in.swiggy.android.mxn.grid.viewmodels.r rVar2, Function1 function1, CornerRadius cornerRadius, String str3, Function0 function0, Function0 function2, BusinessLine businessLine, in.swiggy.android.mxn.feature.home.video.b bVar3) {
        obj.getClass();
        sharedPreferences.getClass();
        cVar.getClass();
        kVar.getClass();
        cVar2.getClass();
        rVar.getClass();
        map.getClass();
        aVar.getClass();
        str.getClass();
        str2.getClass();
        bVar.getClass();
        bVar2.getClass();
        rVar2.getClass();
        businessLine.getClass();
        this.f58948a = obj;
        this.b = i2;
        this.f58949c = i3;
        this.f58950d = sharedPreferences;
        this.f58951e = cVar;
        this.f58952f = i4;
        this.f58953g = kVar;
        this.f58954h = cVar2;
        this.f58955i = rVar;
        this.f58956j = map;
        this.f58957k = aVar;
        this.f58958l = z;
        this.f58959m = str;
        this.n = str2;
        this.o = bVar;
        this.p = bVar2;
        this.q = rVar2;
        this.r = function1;
        this.s = str3;
        this.t = function0;
        this.u = function2;
        this.v = businessLine;
        this.w = bVar3;
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        float topLeft = cornerRadius != null ? cornerRadius.getTopLeft() : 0.0f;
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a;
        this.B = com.google.android.play.core.appupdate.b.Q(topLeft, context);
        this.C = com.google.android.play.core.appupdate.b.Q(cornerRadius != null ? cornerRadius.getTopRight() : 0.0f, context);
        this.D = com.google.android.play.core.appupdate.b.Q(cornerRadius != null ? cornerRadius.getBottomLeft() : 0.0f, context);
        this.E = com.google.android.play.core.appupdate.b.Q(cornerRadius != null ? cornerRadius.getBottomRight() : f2, context);
        this.G = new ObservableBoolean(false);
        this.H = new ObservableField("");
        this.I = "";
        this.J = "";
    }

    public final String F0() {
        VideoCard videoCard;
        VideoCard videoCard2;
        f fVar = this.x;
        Integer numValueOf = null;
        String strValueOf = String.valueOf((fVar == null || (videoCard2 = fVar.f59074a) == null) ? null : videoCard2.getId());
        f fVar2 = this.x;
        if (fVar2 != null && (videoCard = fVar2.f59074a) != null) {
            numValueOf = Integer.valueOf(videoCard.getPlaybackTime());
        }
        String strValueOf2 = String.valueOf(numValueOf);
        String str = this.s;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        io.reactivex.subjects.b bVar = in.swiggy.android.mxn.utils.g.f60107a;
        return in.swiggy.android.mxn.utils.g.b(strValueOf, this.I, this.J, str2, strValueOf2, "1");
    }

    public final Function0 I0() {
        return this.t;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        this.r.invoke(Boolean.TRUE);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        this.r.invoke(Boolean.FALSE);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        Function1 function1 = this.r;
        if (i2 < 30) {
            function1.invoke(Boolean.FALSE);
        } else {
            function1.invoke(Boolean.TRUE);
        }
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        VideoCard videoCard;
        in.swiggy.android.tejas.commons.a aVarA;
        in.swiggy.android.tejas.commons.a aVarA2;
        VideoCard videoCard2;
        in.swiggy.android.tejas.commons.a aVarA3;
        in.swiggy.android.tejas.commons.a aVarA4;
        Object obj = this.f58948a;
        boolean z = obj instanceof in.swiggy.android.tejas.commons.f;
        ObservableBoolean observableBoolean = this.G;
        if (z) {
            in.swiggy.android.tejas.commons.f fVar = (in.swiggy.android.tejas.commons.f) obj;
            in.swiggy.android.tejas.commons.b bVarA = fVar.a();
            if (((bVarA == null || (aVarA4 = bVarA.a()) == null) ? null : aVarA4.a()) != null) {
                observableBoolean.f(fVar.c());
                this.I = String.valueOf(fVar.b());
                in.swiggy.android.tejas.commons.b bVarA2 = fVar.a();
                videoCard2 = (bVarA2 == null || (aVarA3 = bVarA2.a()) == null) ? null : aVarA3.a();
            } else {
                observableBoolean.f(false);
                videoCard2 = new VideoCard("", "", "v1689156739/curation_stories/placeHolder2", null, false, false, false, null, 1, false, null, null, null, false, null, null, null, null, null, null, 1048312, null);
            }
            this.F = videoCard2;
        } else if (obj instanceof in.swiggy.android.tejas.d) {
            in.swiggy.android.tejas.d dVar = (in.swiggy.android.tejas.d) obj;
            in.swiggy.android.tejas.commons.b bVarA3 = dVar.a();
            if (((bVarA3 == null || (aVarA2 = bVarA3.a()) == null) ? null : aVarA2.a()) != null) {
                this.H.f(String.valueOf(dVar.c()));
                this.J = String.valueOf(dVar.b());
                in.swiggy.android.tejas.commons.b bVarA4 = dVar.a();
                videoCard = (bVarA4 == null || (aVarA = bVarA4.a()) == null) ? null : aVarA.a();
            } else {
                observableBoolean.f(false);
                videoCard = new VideoCard("", "", "v1689156739/curation_stories/placeHolder2", null, false, false, false, null, 1, false, null, null, null, false, null, null, null, null, null, null, 1048312, null);
            }
            this.F = videoCard;
        }
        VideoCard videoCard3 = this.F;
        if (videoCard3 != null) {
            d0 d0Var = this.z;
            if (d0Var == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            ThemeType themeTypeE = d0Var.e(this.v, null, this.f58959m);
            r rVar = this.A;
            if (rVar == null) {
                Intrinsics.l("simpleExoPlayer");
                throw null;
            }
            in.swiggy.android.apputils.interfaces.c cVar = this.y;
            if (cVar == null) {
                Intrinsics.l("audioFocusService");
                throw null;
            }
            f fVar2 = new f(videoCard3, this.b, this.f58949c, this.f58950d, rVar, this.f58953g, this.f58954h, this.f58955i, this.f58957k, this.f58958l, cVar, this.f58951e, new StoryCardViewModel$init$1$1(0, this, b.class, "sendClickEvent", "sendClickEvent()V", 0), new StoryCardViewModel$init$1$2(0, this, b.class, "sendItemImpressionEvent", "sendItemImpressionEvent()V", 0), null, null, null, this.o, this.p, this.v, themeTypeE, null, this.w, 46628864);
            this.x = fVar2;
            fVar2.d();
        }
    }
}
