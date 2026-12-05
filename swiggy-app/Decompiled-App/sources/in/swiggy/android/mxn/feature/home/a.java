package in.swiggy.android.mxn.feature.home;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.google.android.exoplayer2.r;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.apputils.interfaces.c;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.listingkit.interfaces.g;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.feature.home.video.f;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.perfkit.mediapolicy.e;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CollectionDiscoveryCard;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.widget.commons.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends d implements g {
    public f A;
    public c B;
    public d0 C;
    public r D;
    public final String E;
    public final String F;
    public ArrayList G;
    public final LabelFont H;
    public final int I;
    public final int J;
    public final ObservableBoolean K;
    public final ObservableBoolean L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final HashMap S;
    public int T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CollectionDiscoveryCard f58936a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f58937c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f58938d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.jvm.functions.c f58939e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f58940f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final k f58941g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f58942h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f58943i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Map f58944j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f58945k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f58946l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f58947m;
    public final String n;
    public final in.swiggy.android.repositories.interfaces.b o;
    public final in.swiggy.android.analytics.newrelic.b p;
    public final String q;
    public final Function0 r;
    public final Function0 s;
    public final Map t;
    public final Function0 u;
    public final Function1 v;
    public final Function0 w;
    public final Function0 x;
    public final BusinessLine y;
    public final e z;

    public a(CollectionDiscoveryCard collectionDiscoveryCard, int i2, int i3, SharedPreferences sharedPreferences, in.swiggy.android.mxn.grid.basevm.c cVar, int i4, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.mxn.grid.viewmodels.g gVar, Map map, in.swiggy.android.analytics.interfaces.a aVar, boolean z, String str, String str2, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.analytics.newrelic.b bVar2, String str3, Function0 function0, Function0 function1, Map map2, in.swiggy.android.mxn.grid.viewmodels.g gVar2, Function1 function2, CornerRadius cornerRadius, Function0 function3, Function0 function4, BusinessLine businessLine, in.swiggy.android.mxn.feature.home.video.b bVar3) {
        collectionDiscoveryCard.getClass();
        sharedPreferences.getClass();
        cVar.getClass();
        kVar.getClass();
        cVar2.getClass();
        gVar.getClass();
        map.getClass();
        aVar.getClass();
        str.getClass();
        str2.getClass();
        bVar.getClass();
        bVar2.getClass();
        str3.getClass();
        gVar2.getClass();
        businessLine.getClass();
        this.f58936a = collectionDiscoveryCard;
        this.b = i2;
        this.f58937c = i3;
        this.f58938d = sharedPreferences;
        this.f58939e = cVar;
        this.f58940f = i4;
        this.f58941g = kVar;
        this.f58942h = cVar2;
        this.f58943i = gVar;
        this.f58944j = map;
        this.f58945k = aVar;
        this.f58946l = z;
        this.f58947m = str;
        this.n = str2;
        this.o = bVar;
        this.p = bVar2;
        this.q = str3;
        this.r = function0;
        this.s = function1;
        this.t = map2;
        this.u = gVar2;
        this.v = function2;
        this.w = function3;
        this.x = function4;
        this.y = businessLine;
        this.z = bVar3;
        this.E = collectionDiscoveryCard.getThumbnail().getTitle();
        this.F = collectionDiscoveryCard.getThumbnail().getSubtitle();
        this.G = new ArrayList();
        this.H = StringsKt.K(str, "ux4-home-page", true) ? LabelFont.DlsBody2Medium : LabelFont.DlsBody3Medium;
        this.I = StringsKt.K(str, "ux4-home-page", true) ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        this.J = StringsKt.K(str, "ux4-home-page", true) ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_20dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_12dp);
        this.K = new ObservableBoolean(collectionDiscoveryCard.getRestaurantList().get(0).c());
        this.L = new ObservableBoolean(true);
        float value = collectionDiscoveryCard.getThumbnail().getImageStyle().getHeight().getValue();
        Context context = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a;
        this.M = com.google.android.play.core.appupdate.b.Q(value, context);
        this.N = com.google.android.play.core.appupdate.b.Q(collectionDiscoveryCard.getThumbnail().getImageStyle().getWidth().getValue(), context);
        float f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        this.O = com.google.android.play.core.appupdate.b.Q(cornerRadius != null ? cornerRadius.getTopLeft() : 0.0f, context);
        this.P = com.google.android.play.core.appupdate.b.Q(cornerRadius != null ? cornerRadius.getTopRight() : 0.0f, context);
        this.Q = com.google.android.play.core.appupdate.b.Q(cornerRadius != null ? cornerRadius.getBottomLeft() : 0.0f, context);
        this.R = com.google.android.play.core.appupdate.b.Q(cornerRadius != null ? cornerRadius.getBottomRight() : f2, context);
        this.S = p0.e(new Pair("collectionId", collectionDiscoveryCard.getCollectionId()));
    }

    public final String F0() {
        in.swiggy.android.tejas.commons.a aVarA;
        VideoCard videoCardA;
        in.swiggy.android.tejas.commons.a aVarA2;
        VideoCard videoCardA2;
        CollectionDiscoveryCard collectionDiscoveryCard = this.f58936a;
        in.swiggy.android.tejas.commons.b bVarA = collectionDiscoveryCard.getRestaurantList().get(this.T).a();
        Integer numValueOf = null;
        String strValueOf = String.valueOf((bVarA == null || (aVarA2 = bVarA.a()) == null || (videoCardA2 = aVarA2.a()) == null) ? null : videoCardA2.getId());
        in.swiggy.android.tejas.commons.b bVarA2 = collectionDiscoveryCard.getRestaurantList().get(this.T).a();
        if (bVarA2 != null && (aVarA = bVarA2.a()) != null && (videoCardA = aVarA.a()) != null) {
            numValueOf = Integer.valueOf(videoCardA.getPlaybackTime());
        }
        String strValueOf2 = String.valueOf(numValueOf);
        String strValueOf3 = String.valueOf(collectionDiscoveryCard.getRestaurantList().get(this.T).b());
        int i2 = this.T + 1;
        String collectionId = collectionDiscoveryCard.getCollectionId();
        io.reactivex.subjects.b bVar = in.swiggy.android.mxn.utils.g.f60107a;
        return in.swiggy.android.mxn.utils.g.b(strValueOf, strValueOf3, "", collectionId, strValueOf2, String.valueOf(i2));
    }

    public final Function0 I0() {
        return this.w;
    }

    public final void K0() {
        ObservableField observableField;
        f fVar = this.A;
        if (fVar != null) {
            fVar.y1 = String.valueOf(fVar != null ? fVar.c(((VideoCard) this.G.get(0)).getVideoId()) : null);
        }
        f fVar2 = this.A;
        if (fVar2 != null && (observableField = fVar2.C1) != null) {
            observableField.f(String.valueOf(fVar2 != null ? fVar2.b(((VideoCard) this.G.get(0)).getVideoId(), "") : null));
        }
        f fVar3 = this.A;
        if (fVar3 != null) {
            fVar3.T1 = ((VideoCard) this.G.get(0)).getCta();
        }
        this.T = 0;
        this.K.f(this.f58936a.getRestaurantList().get(this.T).c());
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        Function1 function1 = this.v;
        if (i2 < 30) {
            function1.invoke(Boolean.FALSE);
        } else {
            function1.invoke(Boolean.TRUE);
        }
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.tejas.commons.a aVarA;
        this.G = new ArrayList();
        boolean zT = v.t(this.f58938d, "append_collection_list", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        Iterator<T> it = this.f58936a.getRestaurantList().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            in.swiggy.android.tejas.commons.b bVarA = ((in.swiggy.android.tejas.commons.f) it.next()).a();
            VideoCard videoCardA = (bVarA == null || (aVarA = bVarA.a()) == null) ? null : aVarA.a();
            if (videoCardA != null) {
                if (zT) {
                    CTA cta = videoCardA.getCta();
                    String strO = l.o(cta != null ? cta.getLink() : null, this.q);
                    CTA cta2 = videoCardA.getCta();
                    String text = cta2 != null ? cta2.getText() : null;
                    CTA cta3 = videoCardA.getCta();
                    videoCardA.setCta(new CTA(strO, text, String.valueOf(cta3 != null ? cta3.getType() : null), null, null, null, null, null, null, null, null, null, 4088, null));
                }
                this.G.add(videoCardA);
            }
        }
        if (this.G.isEmpty()) {
            this.G.add(new VideoCard("", "", "v1689156739/curation_stories/placeHolder2", null, false, false, false, null, 1, false, null, null, null, false, null, null, null, null, null, null, 1048312, null));
            this.K.f(false);
            this.L.f(false);
        }
        d0 d0Var = this.C;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        ThemeType themeTypeE = d0Var.e(this.y, null, this.f58947m);
        Object obj = this.G.get(0);
        obj.getClass();
        VideoCard videoCard = (VideoCard) obj;
        r rVar = this.D;
        if (rVar == null) {
            Intrinsics.l("simpleExoPlayer");
            throw null;
        }
        CollectionCardViewModel$init$2 collectionCardViewModel$init$2 = new CollectionCardViewModel$init$2(0, this, a.class, "playNextVideo", "playNextVideo()V", 0);
        c cVar = this.B;
        if (cVar == null) {
            Intrinsics.l("audioFocusService");
            throw null;
        }
        f fVar = new f(videoCard, this.b, this.f58937c, this.f58938d, rVar, this.f58941g, this.f58942h, collectionCardViewModel$init$2, this.f58945k, this.f58946l, cVar, this.f58939e, new CollectionCardViewModel$init$3(0, this, a.class, "sendClickEvent", "sendClickEvent()V", 0), new CollectionCardViewModel$init$4(0, this, a.class, "sendItemImpressionEvent", "sendItemImpressionEvent()V", 0), new CollectionCardViewModel$init$5(1, this, a.class, "sendVideoDurationImpression", "sendVideoDurationImpression(J)V", 0), new CollectionCardViewModel$init$6(0, this, a.class, "sendScrollEvents", "sendScrollEvents()V", 0), null, this.o, this.p, this.y, themeTypeE, null, this.z, 46530560);
        this.A = fVar;
        fVar.d();
    }
}
