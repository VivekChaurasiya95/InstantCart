package in.swiggy.android.mxn.feature.home.video;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import com.google.android.exoplayer2.r;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import com.swiggy.gandalf.widgets.v2.GradientType;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.menupage.viewmodel.q;
import in.swiggy.android.mvvm.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.j;
import in.swiggy.android.mxn.utils.g;
import in.swiggy.android.perfkit.mediapolicy.MediaIntent;
import in.swiggy.android.tejas.commons.feature.home.model.BottomOverlay;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.WidgetMargin;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.AssetEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.IconPosition;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MediaInfoOverlayEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MuteIconEntity;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.MuteIconType;
import in.swiggy.android.tejas.commons.feature.scenes.grid.model.TitleRenderType;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import kotlin.text.x;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.dls.componentkit.scenes.b {
    public static boolean W1 = true;
    public static boolean X1;
    public in.swiggy.android.widget.commons.helpers.a A;
    public final ThemeType A0;
    public final ObservableField A1;
    public final ObservableBoolean B;
    public final ObservableBoolean C;
    public final c C0;
    public final ObservableField C1;
    public final ObservableBoolean D;
    public final ObservableInt E;
    public final c F;
    public boolean G;
    public final ObservableBoolean H;
    public final ObservableBoolean I;
    public final boolean J;
    public final ObservableBoolean K;
    public final ObservableBoolean L;
    public final ObservableField M;
    public final ObservableInt N;
    public final ObservableInt O;
    public final ObservableInt P;
    public final ObservableInt Q;
    public final ObservableField R;
    public final ObservableField S;
    public final ObservableInt T;
    public CTA T1;
    public final ObservableInt U;
    public final ColorDrawable U1;
    public final ObservableInt V;
    public final boolean V1;
    public final String W;
    public final String X;
    public final String Y;
    public final String Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final VideoCard f59074a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59075c;
    public final boolean c0;
    public final ObservableBoolean c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f59076d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f59077e;
    public final ObservableBoolean e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59078f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f59079g;
    public final int g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f59080h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.apputils.interfaces.c f59081i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final kotlin.jvm.functions.c f59082j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f59083k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function0 f59084l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Function1 f59085m;
    public final Function0 n;
    public final Function0 o;
    public final Function1 p;
    public final boolean p0;
    public final ObservableBoolean p1;
    public final in.swiggy.android.repositories.interfaces.b q;
    public final in.swiggy.android.analytics.newrelic.b r;
    public final BusinessLine s;
    public final int t;
    public final ThemeType u;
    public final Function0 v;
    public final in.swiggy.android.perfkit.mediapolicy.e w;
    public final boolean x;
    public final int x1;
    public e y;
    public String y1;
    public d z;

    /* JADX WARN: Type inference failed for: r3v10, types: [in.swiggy.android.mxn.feature.home.video.c] */
    /* JADX WARN: Type inference failed for: r4v15, types: [in.swiggy.android.mxn.feature.home.video.c] */
    public f(VideoCard videoCard, int i2, int i3, SharedPreferences sharedPreferences, r rVar, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, Function0 function0, in.swiggy.android.analytics.interfaces.a aVar, boolean z, in.swiggy.android.apputils.interfaces.c cVar2, kotlin.jvm.functions.c cVar3, Function0 function1, Function0 function2, Function1 function3, Function0 function4, Function1 function5, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.analytics.newrelic.b bVar2, BusinessLine businessLine, ThemeType themeType, Function0 function6, in.swiggy.android.perfkit.mediapolicy.e eVar, int i4) {
        String upperCase;
        boolean z2;
        AssetEntity assetEntity;
        float f2;
        AssetEntity assetEntity2;
        AssetEntity assetEntity3;
        CTA cta;
        CTA cta2;
        String text;
        String subtitle;
        Function1 qVar = (i4 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? new q(23) : function3;
        Function0 pVar = (i4 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? new p(14) : function4;
        p pVar2 = new p(15);
        Function1 qVar2 = (i4 & 262144) != 0 ? new q(24) : function5;
        int i5 = (i4 & 8388608) != 0 ? 3 : 4;
        Function0 pVar3 = (i4 & 33554432) != 0 ? new p(16) : function6;
        in.swiggy.android.perfkit.mediapolicy.e eVar2 = (i4 & 67108864) != 0 ? null : eVar;
        videoCard.getClass();
        sharedPreferences.getClass();
        kVar.getClass();
        cVar.getClass();
        function0.getClass();
        aVar.getClass();
        cVar2.getClass();
        bVar.getClass();
        bVar2.getClass();
        businessLine.getClass();
        themeType.getClass();
        this.f59074a = videoCard;
        this.b = i2;
        this.f59075c = i3;
        this.f59076d = sharedPreferences;
        this.f59077e = rVar;
        this.f59078f = cVar;
        this.f59079g = function0;
        this.f59080h = z;
        this.f59081i = cVar2;
        this.f59082j = cVar3;
        this.f59083k = function1;
        this.f59084l = function2;
        this.f59085m = qVar;
        this.n = pVar;
        this.o = pVar2;
        this.p = qVar2;
        this.q = bVar;
        this.r = bVar2;
        this.s = businessLine;
        this.t = i5;
        this.u = themeType;
        this.v = pVar3;
        this.w = eVar2;
        final int i6 = 0;
        this.B = new ObservableBoolean(false);
        this.C = new ObservableBoolean(true);
        this.D = new ObservableBoolean(false);
        this.E = new ObservableInt(in.swiggy.dls.im.componentkit.c.ic_reel_play_button);
        this.F = new View.OnClickListener(this) { // from class: in.swiggy.android.mxn.feature.home.video.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                in.swiggy.android.perfkit.mediapolicy.c cVarA;
                int i7 = i6;
                f fVar = this.b;
                switch (i7) {
                    case 0:
                        if (fVar.D.b) {
                            r rVar2 = fVar.f59077e;
                            if (rVar2 != null && rVar2.a0()) {
                                fVar.m(false);
                                break;
                            } else {
                                in.swiggy.android.perfkit.mediapolicy.e eVar3 = fVar.w;
                                if ((eVar3 == null || (cVarA = eVar3.a(MediaIntent.USER_INITIATED)) == null) ? true : cVarA.f61921a) {
                                    in.swiggy.android.discovery.b.x(fVar.p1, true);
                                    fVar.a();
                                    in.swiggy.android.discovery.b.x(fVar.c1, true);
                                    fVar.m(true);
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        fVar.v.invoke();
                        kotlin.jvm.functions.c cVar4 = fVar.f59082j;
                        if (cVar4 != null) {
                            cVar4.invoke("deeplink", fVar.Z, null);
                        }
                        break;
                }
            }
        };
        this.H = new ObservableBoolean(true);
        this.I = new ObservableBoolean(false);
        in.swiggy.android.commons.utils.contextservice.b bVar3 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        Context context = bVar3.f31949a;
        this.J = !bVar3.H() && videoCard.getShowVideoMuteButton();
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.K = observableBoolean;
        ObservableBoolean observableBoolean2 = new ObservableBoolean(false);
        this.L = observableBoolean2;
        ObservableField observableField = new ObservableField(new WidgetMargin(10, 10, -1, -1));
        this.M = observableField;
        ObservableInt observableInt = new ObservableInt(in.swiggy.android.widget.commons.f.mute_round_bckg);
        this.N = observableInt;
        this.O = new ObservableInt(0);
        this.P = new ObservableInt(com.google.android.play.core.appupdate.b.Q(115.0f, context));
        this.Q = new ObservableInt(com.google.android.play.core.appupdate.b.Q(165.0f, context));
        this.R = new ObservableField();
        this.S = new ObservableField();
        ObservableInt observableInt2 = new ObservableInt(com.google.android.play.core.appupdate.b.Q(5.0f, context));
        this.T = observableInt2;
        ObservableInt observableInt3 = new ObservableInt(com.google.android.play.core.appupdate.b.Q(28.0f, context));
        this.U = observableInt3;
        ObservableInt observableInt4 = new ObservableInt(com.google.android.play.core.appupdate.b.Q(28.0f, context));
        this.V = observableInt4;
        BottomOverlay bottomOverlay = videoCard.getBottomOverlay();
        String title = (bottomOverlay == null || (title = bottomOverlay.getTitle()) == null) ? "" : title;
        this.W = title;
        BottomOverlay bottomOverlay2 = videoCard.getBottomOverlay();
        String str = (bottomOverlay2 == null || (subtitle = bottomOverlay2.getSubtitle()) == null) ? "" : subtitle;
        this.X = str;
        BottomOverlay bottomOverlay3 = videoCard.getBottomOverlay();
        if (bottomOverlay3 == null || (cta2 = bottomOverlay3.getCta()) == null || (text = cta2.getText()) == null) {
            upperCase = "";
        } else {
            upperCase = text.toUpperCase(Locale.ROOT);
            upperCase.getClass();
        }
        this.Y = upperCase;
        BottomOverlay bottomOverlay4 = videoCard.getBottomOverlay();
        String link = (bottomOverlay4 == null || (cta = bottomOverlay4.getCta()) == null || (link = cta.getLink()) == null) ? "" : link;
        this.Z = link;
        this.c0 = upperCase.length() > 0 && link.length() > 0 && title.length() > 0;
        this.p0 = str.length() > 0;
        BottomOverlay bottomOverlay5 = videoCard.getBottomOverlay();
        this.A0 = (bottomOverlay5 != null ? bottomOverlay5.getThemeType() : null) == in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK ? ThemeType.DARK : ThemeType.LIGHT;
        final int i7 = 1;
        this.C0 = new View.OnClickListener(this) { // from class: in.swiggy.android.mxn.feature.home.video.c
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                in.swiggy.android.perfkit.mediapolicy.c cVarA;
                int i8 = i7;
                f fVar = this.b;
                switch (i8) {
                    case 0:
                        if (fVar.D.b) {
                            r rVar2 = fVar.f59077e;
                            if (rVar2 != null && rVar2.a0()) {
                                fVar.m(false);
                                break;
                            } else {
                                in.swiggy.android.perfkit.mediapolicy.e eVar3 = fVar.w;
                                if ((eVar3 == null || (cVarA = eVar3.a(MediaIntent.USER_INITIATED)) == null) ? true : cVarA.f61921a) {
                                    in.swiggy.android.discovery.b.x(fVar.p1, true);
                                    fVar.a();
                                    in.swiggy.android.discovery.b.x(fVar.c1, true);
                                    fVar.m(true);
                                    break;
                                }
                            }
                        }
                        break;
                    default:
                        fVar.v.invoke();
                        kotlin.jvm.functions.c cVar4 = fVar.f59082j;
                        if (cVar4 != null) {
                            cVar4.invoke("deeplink", fVar.Z, null);
                        }
                        break;
                }
            }
        };
        this.c1 = new ObservableBoolean(false);
        this.e1 = new ObservableBoolean(false);
        this.g1 = in.swiggy.android.mxn.k.video_player_view_container;
        this.p1 = new ObservableBoolean(false);
        this.x1 = videoCard.getPlaybackTime();
        this.y1 = c(videoCard.getVideoId());
        this.A1 = new ObservableField();
        this.C1 = new ObservableField(b(videoCard.getVideoId(), videoCard.getThumbnail()));
        this.T1 = videoCard.getCta();
        this.U1 = new ColorDrawable(0);
        if (!this.x && StringsKt.T(videoCard.getThumbnail())) {
            this.x = true;
            in.swiggy.android.analytics.newrelic.d.c(bVar2, "mxn_grid_video", videoCard.getVideoId(), null, null, null, videoCard.getId());
        }
        MuteIconEntity muteIconEntity = videoCard.getMuteIconEntity();
        boolean z3 = (muteIconEntity != null ? muteIconEntity.getMuteIconType() : null) == MuteIconType.ICON_V2;
        if (z3) {
            observableInt.f(0);
            MuteIconEntity muteIconEntity2 = videoCard.getMuteIconEntity();
            int width = (muteIconEntity2 == null || (assetEntity3 = muteIconEntity2.getAssetEntity()) == null) ? -1 : assetEntity3.getWidth();
            MuteIconEntity muteIconEntity3 = videoCard.getMuteIconEntity();
            int height = (muteIconEntity3 == null || (assetEntity2 = muteIconEntity3.getAssetEntity()) == null) ? -1 : assetEntity2.getHeight();
            if (width != -1) {
                observableInt3.f((int) in.swiggy.android.utils.k.d(width, cVar));
                f2 = 28.0f;
            } else {
                f2 = 28.0f;
                observableInt3.f(com.google.android.play.core.appupdate.b.Q(28.0f, context));
            }
            if (height != -1) {
                observableInt4.f((int) in.swiggy.android.utils.k.d(height, cVar));
            } else {
                observableInt4.f(com.google.android.play.core.appupdate.b.Q(f2, context));
            }
            observableInt2.f(0);
        }
        observableBoolean.f(z3);
        MuteIconEntity muteIconEntity4 = videoCard.getMuteIconEntity();
        observableBoolean2.f((muteIconEntity4 != null ? muteIconEntity4.getIconPosition() : null) == IconPosition.POSITION_BOTTOM_RIGHT);
        MuteIconEntity muteIconEntity5 = videoCard.getMuteIconEntity();
        observableField.f(muteIconEntity5 != null ? muteIconEntity5.getMargin() : null);
        MediaInfoOverlayEntity mediaInfoOverlay = videoCard.getMediaInfoOverlay();
        if ((mediaInfoOverlay != null ? mediaInfoOverlay.getTitleRenderType() : null) != TitleRenderType.TITLE_RENDER_TYPE_BOTTOM) {
            Map<Integer, GradientStyle> mapOfGradientStyle = videoCard.getMapOfGradientStyle();
            k(mapOfGradientStyle != null ? mapOfGradientStyle.get(Integer.valueOf(GradientType.GRADIENT_TYPE_TOP.INSTANCE.f26736a)) : null, true);
            Map<Integer, GradientStyle> mapOfGradientStyle2 = videoCard.getMapOfGradientStyle();
            z2 = false;
            k(mapOfGradientStyle2 != null ? mapOfGradientStyle2.get(Integer.valueOf(GradientType.GRADIENT_TYPE_BOTTOM.INSTANCE.f26736a)) : null, false);
        } else {
            z2 = false;
        }
        MuteIconEntity muteIconEntity6 = videoCard.getMuteIconEntity();
        String iconOverlayAssetId = (muteIconEntity6 == null || (assetEntity = muteIconEntity6.getAssetEntity()) == null) ? null : assetEntity.getIconOverlayAssetId();
        this.V1 = !((iconOverlayAssetId == null || iconOverlayAssetId.length() == 0) ? true : z2);
    }

    @Override // in.swiggy.dls.componentkit.scenes.b
    public final Integer F() {
        return null;
    }

    public final void a() {
        j();
        int i2 = 0;
        e eVar = new e(this, i2);
        this.y = eVar;
        r rVar = this.f59077e;
        if (rVar != null) {
            rVar.W(eVar);
        }
        SharedPreferences sharedPreferences = this.f59076d;
        sharedPreferences.getClass();
        if (Boolean.parseBoolean(sharedPreferences.getString("migration_to_imagekit_flag", "true"))) {
            d dVar = new d(this, i2);
            this.z = dVar;
            if (rVar != null) {
                rVar.k0(dVar);
            }
        }
    }

    public final String b(String str, String str2) {
        str.getClass();
        str2.getClass();
        HashMap mapE = p0.e(new Pair("bannerId", this.f59074a.getId()));
        boolean zT = StringsKt.T(str2);
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f59078f;
        if (zT) {
            this.I.f(true);
            return in.swiggy.android.commons.utils.contextservice.c.m(cVar, this.f59075c, this.b, x.p(str, ".mp4", false) ? str.concat("/ik-thumbnail.jpg") : str.concat(".mp4/ik-thumbnail.jpg"), mapE);
        }
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        String strC = bVar.C(this.b, this.f59075c, bVar.r(), str2, mapE, false, false);
        if (this.s == BusinessLine.DigitalMenu) {
            return (strC == null || strC.length() == 0) ? "" : x.t(x.t(strC, ",f_avif", "", true), "c_fill,", "", true);
        }
        return strC;
    }

    public final String c(String str) {
        str.getClass();
        int i2 = this.x1;
        return i2 > 0 ? androidx.activity.a.i(i2, "du_", RemoteSettings.FORWARD_SLASH_STRING, str) : str;
    }

    public final void d() {
        VideoCard videoCard = this.f59074a;
        r rVar = this.f59077e;
        if (rVar != null) {
            boolean mute = true;
            this.B.f(true);
            this.A = new in.swiggy.android.widget.commons.helpers.a(rVar);
            this.G = false;
            if (this.J) {
                mute = X1 ? W1 : videoCard.getMute();
            }
            g(mute);
        }
        if (videoCard.getMediaInfoOverlay() != null) {
            this.A1.f(in.swiggy.android.listingkit.e.A(videoCard.getMediaInfoOverlay()));
        }
    }

    public final void e() {
        boolean z = !W1;
        W1 = z;
        X1 = true;
        this.p.invoke(Boolean.valueOf(z));
        g(W1);
    }

    public final void f() {
        CTA cta = this.T1;
        String link = cta != null ? cta.getLink() : null;
        if (link == null || StringsKt.T(link)) {
            return;
        }
        CTA cta2 = this.T1;
        String type = cta2 != null ? cta2.getType() : null;
        if (type == null || StringsKt.T(type)) {
            return;
        }
        io.reactivex.subjects.b bVar = g.f60107a;
        CTA cta3 = this.T1;
        String strValueOf = String.valueOf(cta3 != null ? cta3.getLink() : null);
        if (StringsKt.K(strValueOf, "swiggy://webviewV2?cart_plugin=true&webview_url=", false)) {
            try {
                String strDecode = URLDecoder.decode(strValueOf, "UTF-8");
                strDecode.getClass();
                String strEncode = URLEncoder.encode(StringsKt.j0(strDecode, "swiggy://webviewV2?cart_plugin=true&webview_url=", strDecode));
                strEncode.getClass();
                strValueOf = "swiggy://webviewV2?cart_plugin=true&webview_url=".concat(strEncode);
            } catch (Throwable th) {
                w.l(g.b, th);
                strValueOf = "";
            }
        }
        if (StringsKt.T(strValueOf)) {
            return;
        }
        kotlin.jvm.functions.c cVar = this.f59082j;
        if (cVar != null) {
            CTA cta4 = this.T1;
            cVar.invoke(String.valueOf(cta4 != null ? cta4.getType() : null), strValueOf, null);
        }
        this.f59083k.invoke();
    }

    public final void g(boolean z) {
        this.H.f(z);
        in.swiggy.android.widget.commons.helpers.a aVar = this.A;
        if (aVar != null) {
            r rVar = aVar.f69579a;
            if (z) {
                rVar.T(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            } else {
                rVar.T(1.0f);
            }
        }
        ObservableInt observableInt = this.O;
        ObservableBoolean observableBoolean = this.K;
        if (z) {
            if (observableBoolean.b) {
                observableInt.f(j.volume_mute);
            } else {
                observableInt.f(h.svg_muted_filled);
            }
        } else if (observableBoolean.b) {
            observableInt.f(j.volume_unmute);
        } else {
            observableInt.f(h.video_sound_icon);
        }
        in.swiggy.android.apputils.interfaces.c cVar = this.f59081i;
        if (z) {
            if (cVar != null) {
                ((in.swiggy.android.utils.audio.b) cVar).b();
            }
        } else if (cVar != null) {
            ((in.swiggy.android.utils.audio.b) cVar).a(new in.swiggy.android.menupage.service.a(this, 10));
        }
    }

    public final void h() {
        if (this.p1.b) {
            m(false);
            l();
        }
    }

    public final void i() {
        in.swiggy.android.perfkit.mediapolicy.c cVarA;
        ObservableBoolean observableBoolean = this.p1;
        if (observableBoolean.b) {
            return;
        }
        MediaIntent mediaIntent = MediaIntent.AUTOMATIC;
        in.swiggy.android.perfkit.mediapolicy.e eVar = this.w;
        if (eVar == null || (cVarA = eVar.a(mediaIntent)) == null) {
            cVarA = in.swiggy.android.perfkit.mediapolicy.c.f61918d;
        }
        boolean z = cVarA.f61921a;
        this.D.f(!z);
        ObservableBoolean observableBoolean2 = this.c1;
        if (z) {
            in.swiggy.android.discovery.b.x(observableBoolean, true);
            a();
            in.swiggy.android.discovery.b.x(observableBoolean2, true);
            m(true);
            this.f59084l.invoke();
            this.n.invoke();
            return;
        }
        in.swiggy.android.widget.commons.helpers.a aVar = this.A;
        if (aVar != null) {
            aVar.a(false);
        }
        in.swiggy.android.discovery.b.x(observableBoolean2, false);
        in.swiggy.android.discovery.b.x(this.C, true);
        in.swiggy.android.discovery.b.x(this.e1, false);
        this.E.f(in.swiggy.dls.im.componentkit.c.ic_reel_play_button);
    }

    public final void j() {
        d dVar;
        e eVar = this.y;
        r rVar = this.f59077e;
        if (eVar != null && rVar != null) {
            rVar.l(eVar);
        }
        SharedPreferences sharedPreferences = this.f59076d;
        sharedPreferences.getClass();
        if (!Boolean.parseBoolean(sharedPreferences.getString("migration_to_imagekit_flag", "true")) || (dVar = this.z) == null || rVar == null) {
            return;
        }
        rVar.Q(dVar);
    }

    public final void k(GradientStyle gradientStyle, boolean z) {
        GradientDrawable.Orientation orientation;
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f59078f;
        if (z) {
            this.P.f(gradientStyle != null ? (int) in.swiggy.android.utils.k.e(gradientStyle.getHeight(), cVar) : 0);
        } else {
            this.Q.f(gradientStyle != null ? (int) in.swiggy.android.utils.k.e(gradientStyle.getHeight(), cVar) : 0);
        }
        List colors = gradientStyle != null ? gradientStyle.getColors() : null;
        Integer numValueOf = gradientStyle != null ? Integer.valueOf(gradientStyle.getAngle()) : null;
        ArrayList arrayList = new ArrayList();
        if (colors != null) {
            Iterator it = colors.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(in.swiggy.android.foodcartcommons.services.c.N((String) it.next(), 0)));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() == 1) {
            arrayList.add(arrayList.get(0));
        }
        int iIntValue = (((numValueOf != null ? numValueOf.intValue() : 270) % 360) + 360) % 360;
        if (iIntValue == 0) {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        } else if (iIntValue == 45) {
            orientation = GradientDrawable.Orientation.BL_TR;
        } else if (iIntValue == 90) {
            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
        } else if (iIntValue == 135) {
            orientation = GradientDrawable.Orientation.BR_TL;
        } else if (iIntValue == 180) {
            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
        } else if (iIntValue == 225) {
            orientation = GradientDrawable.Orientation.TR_BL;
        } else if (iIntValue != 270) {
            orientation = iIntValue != 315 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TL_BR;
        } else {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, CollectionsKt.D0(arrayList));
        gradientDrawable.setShape(0);
        LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{gradientDrawable});
        if (z) {
            this.R.f(layerDrawable);
        } else {
            this.S.f(layerDrawable);
        }
    }

    public final void l() {
        in.swiggy.android.discovery.b.x(this.p1, false);
        j();
        in.swiggy.android.discovery.b.x(this.C, true);
        in.swiggy.android.discovery.b.x(this.e1, false);
    }

    public final void m(boolean z) {
        boolean mute;
        VideoCard videoCard = this.f59074a;
        if (z && this.J) {
            mute = X1 ? W1 : videoCard.getMute();
        } else {
            mute = true;
        }
        g(mute);
        if (!z) {
            in.swiggy.android.widget.commons.helpers.a aVar = this.A;
            if (aVar != null) {
                aVar.a(false);
                return;
            }
            return;
        }
        this.G = false;
        if (((in.swiggy.android.commons.utils.contextservice.b) this.f59078f).H()) {
            return;
        }
        if (this.A == null) {
            d();
        }
        in.swiggy.android.widget.commons.helpers.a aVar2 = this.A;
        if (aVar2 != null) {
            aVar2.a(true);
        }
        videoCard.setLoaded(true);
    }

    @Override // in.swiggy.dls.componentkit.scenes.b
    public final ThemeType n0() {
        return this.u;
    }

    @Override // in.swiggy.dls.componentkit.scenes.b
    public final ObservableField o0() {
        return this.A1;
    }
}
