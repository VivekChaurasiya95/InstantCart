package in.swiggy.android.mxn.grid.viewmodels;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.tejas.commons.gradient.GradientStyle;
import in.swiggy.android.tejas.commons.home.model.multicreative.VideoCard;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridGyroConfig;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetBorder;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.componentkit.scenes.datamodel.TitleRenderPosition;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends in.swiggy.android.widget.commons.d implements in.swiggy.android.listingkit.interfaces.u, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.listingkit.interfaces.d {
    public in.swiggy.android.mxn.feature.home.video.f A;
    public LambdaSubscriber B;
    public in.swiggy.android.apputils.d0 C;
    public io.reactivex.processors.b D;
    public in.swiggy.android.apputils.interfaces.c E;
    public com.google.android.exoplayer2.r F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;
    public final Lazy J;
    public final String K;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final VideoCard f59719a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f59721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final kotlin.jvm.functions.c f59722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f59723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f59724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f59725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f59726i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final AnalyticsData f59727j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59728k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f59729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f59730m;
    public final String n;
    public final BusinessLine o;
    public final in.swiggy.android.repositories.interfaces.b p;
    public final in.swiggy.android.analytics.newrelic.b q;
    public final String r;
    public final CornerRadius s;
    public final WidgetBorder t;
    public final in.swiggy.dls.componentkit.scenes.datamodel.k u;
    public final kotlin.jvm.functions.c v;
    public final Function1 w;
    public final in.swiggy.android.mxn.grid.helpers.h x;
    public final GridGyroConfig y;
    public final in.swiggy.android.perfkit.mediapolicy.e z;

    public w(VideoCard videoCard, int i2, int i3, SharedPreferences sharedPreferences, kotlin.jvm.functions.c cVar, int i4, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.mxn.grid.nativemxn.i iVar, AnalyticsData analyticsData, in.swiggy.android.analytics.interfaces.a aVar, String str, String str2, BusinessLine businessLine, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.analytics.newrelic.b bVar2, String str3, CornerRadius cornerRadius, WidgetBorder widgetBorder, in.swiggy.dls.componentkit.scenes.datamodel.k kVar2, kotlin.jvm.functions.c cVar3, Function1 function1, in.swiggy.android.listingkit.handlers.c cVar4, in.swiggy.android.mxn.grid.helpers.h hVar, GridGyroConfig gridGyroConfig, in.swiggy.android.mxn.feature.home.video.b bVar3) {
        sharedPreferences.getClass();
        cVar.getClass();
        kVar.getClass();
        cVar2.getClass();
        iVar.getClass();
        aVar.getClass();
        str.getClass();
        str2.getClass();
        businessLine.getClass();
        bVar.getClass();
        bVar2.getClass();
        this.f59719a = videoCard;
        this.b = i2;
        this.f59720c = i3;
        this.f59721d = sharedPreferences;
        this.f59722e = cVar;
        this.f59723f = i4;
        this.f59724g = kVar;
        this.f59725h = cVar2;
        this.f59726i = iVar;
        this.f59727j = analyticsData;
        this.f59728k = aVar;
        final int i5 = 1;
        this.f59729l = true;
        this.f59730m = str;
        this.n = str2;
        this.o = businessLine;
        this.p = bVar;
        this.q = bVar2;
        this.r = str3;
        this.s = cornerRadius;
        this.t = widgetBorder;
        this.u = kVar2;
        this.v = cVar3;
        this.w = function1;
        this.x = hVar;
        this.y = gridGyroConfig;
        this.z = bVar3;
        final int i6 = 0;
        this.G = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.u
            public final /* synthetic */ w b;

            {
                this.b = this;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                int i7 = i6;
                w wVar = this.b;
                switch (i7) {
                    case 0:
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        CornerRadius cornerRadius2 = wVar.s;
                        if (cornerRadius2 != null) {
                            mVar.d(wVar.F0(Float.valueOf(cornerRadius2.getBottomLeft())));
                            mVar.f(wVar.F0(Float.valueOf(cornerRadius2.getBottomRight())));
                            mVar.h(wVar.F0(Float.valueOf(cornerRadius2.getTopLeft())));
                            mVar.j(wVar.F0(Float.valueOf(cornerRadius2.getTopRight())), 0);
                        }
                        return mVar.a();
                    case 1:
                        WidgetBorder widgetBorder2 = wVar.t;
                        iQ = com.facebook.appevents.internal.e.Q(widgetBorder2 != null ? widgetBorder2.getColor() : null, 0);
                        break;
                    case 2:
                        WidgetBorder widgetBorder3 = wVar.t;
                        iQ = (int) wVar.F0(widgetBorder3 != null ? Float.valueOf(widgetBorder3.getHeight()) : null);
                        break;
                    default:
                        return new in.swiggy.dls.componentkit.scenes.datamodel.h((com.google.android.material.shape.o) wVar.G.getF87262a(), wVar.u);
                }
                return Integer.valueOf(iQ);
            }
        });
        this.H = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.u
            public final /* synthetic */ w b;

            {
                this.b = this;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                int i7 = i5;
                w wVar = this.b;
                switch (i7) {
                    case 0:
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        CornerRadius cornerRadius2 = wVar.s;
                        if (cornerRadius2 != null) {
                            mVar.d(wVar.F0(Float.valueOf(cornerRadius2.getBottomLeft())));
                            mVar.f(wVar.F0(Float.valueOf(cornerRadius2.getBottomRight())));
                            mVar.h(wVar.F0(Float.valueOf(cornerRadius2.getTopLeft())));
                            mVar.j(wVar.F0(Float.valueOf(cornerRadius2.getTopRight())), 0);
                        }
                        return mVar.a();
                    case 1:
                        WidgetBorder widgetBorder2 = wVar.t;
                        iQ = com.facebook.appevents.internal.e.Q(widgetBorder2 != null ? widgetBorder2.getColor() : null, 0);
                        break;
                    case 2:
                        WidgetBorder widgetBorder3 = wVar.t;
                        iQ = (int) wVar.F0(widgetBorder3 != null ? Float.valueOf(widgetBorder3.getHeight()) : null);
                        break;
                    default:
                        return new in.swiggy.dls.componentkit.scenes.datamodel.h((com.google.android.material.shape.o) wVar.G.getF87262a(), wVar.u);
                }
                return Integer.valueOf(iQ);
            }
        });
        final int i7 = 2;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.u
            public final /* synthetic */ w b;

            {
                this.b = this;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                int i8 = i7;
                w wVar = this.b;
                switch (i8) {
                    case 0:
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        CornerRadius cornerRadius2 = wVar.s;
                        if (cornerRadius2 != null) {
                            mVar.d(wVar.F0(Float.valueOf(cornerRadius2.getBottomLeft())));
                            mVar.f(wVar.F0(Float.valueOf(cornerRadius2.getBottomRight())));
                            mVar.h(wVar.F0(Float.valueOf(cornerRadius2.getTopLeft())));
                            mVar.j(wVar.F0(Float.valueOf(cornerRadius2.getTopRight())), 0);
                        }
                        return mVar.a();
                    case 1:
                        WidgetBorder widgetBorder2 = wVar.t;
                        iQ = com.facebook.appevents.internal.e.Q(widgetBorder2 != null ? widgetBorder2.getColor() : null, 0);
                        break;
                    case 2:
                        WidgetBorder widgetBorder3 = wVar.t;
                        iQ = (int) wVar.F0(widgetBorder3 != null ? Float.valueOf(widgetBorder3.getHeight()) : null);
                        break;
                    default:
                        return new in.swiggy.dls.componentkit.scenes.datamodel.h((com.google.android.material.shape.o) wVar.G.getF87262a(), wVar.u);
                }
                return Integer.valueOf(iQ);
            }
        });
        final int i8 = 3;
        this.J = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.viewmodels.u
            public final /* synthetic */ w b;

            {
                this.b = this;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int iQ;
                int i9 = i8;
                w wVar = this.b;
                switch (i9) {
                    case 0:
                        com.google.android.material.shape.m mVar = new com.google.android.material.shape.m();
                        CornerRadius cornerRadius2 = wVar.s;
                        if (cornerRadius2 != null) {
                            mVar.d(wVar.F0(Float.valueOf(cornerRadius2.getBottomLeft())));
                            mVar.f(wVar.F0(Float.valueOf(cornerRadius2.getBottomRight())));
                            mVar.h(wVar.F0(Float.valueOf(cornerRadius2.getTopLeft())));
                            mVar.j(wVar.F0(Float.valueOf(cornerRadius2.getTopRight())), 0);
                        }
                        return mVar.a();
                    case 1:
                        WidgetBorder widgetBorder2 = wVar.t;
                        iQ = com.facebook.appevents.internal.e.Q(widgetBorder2 != null ? widgetBorder2.getColor() : null, 0);
                        break;
                    case 2:
                        WidgetBorder widgetBorder3 = wVar.t;
                        iQ = (int) wVar.F0(widgetBorder3 != null ? Float.valueOf(widgetBorder3.getHeight()) : null);
                        break;
                    default:
                        return new in.swiggy.dls.componentkit.scenes.datamodel.h((com.google.android.material.shape.o) wVar.G.getF87262a(), wVar.u);
                }
                return Integer.valueOf(iQ);
            }
        });
        this.K = videoCard.getId();
    }

    @Override // in.swiggy.android.listingkit.interfaces.u
    public final void C1(boolean z) {
        VideoCard videoCard;
        ObservableField observableField;
        ObservableField observableField2;
        Map<Integer, GradientStyle> mapOfGradientStyle = null;
        ((GridMediaSectionViewModel$initData$1$gridWidgetVideoViewModel$1) this.v).invoke(Integer.valueOf(this.f59723f), Boolean.valueOf(z), null);
        if (z) {
            in.swiggy.android.mxn.feature.home.video.f fVar = this.A;
            in.swiggy.dls.componentkit.scenes.datamodel.f fVar2 = (fVar == null || (observableField2 = fVar.A1) == null) ? null : (in.swiggy.dls.componentkit.scenes.datamodel.f) observableField2.b;
            boolean z2 = (fVar2 != null ? fVar2.f81968f : null) == TitleRenderPosition.BOTTOM;
            String str = (fVar == null || (observableField = fVar.C1) == null) ? null : (String) observableField.b;
            in.swiggy.android.mxn.grid.helpers.h hVar = this.x;
            if (hVar != null) {
                DoTextInfoV2 doTextInfoV2 = z2 ? fVar2.f81964a : null;
                DoTextInfoV2 doTextInfoV3 = z2 ? fVar2.b : null;
                in.swiggy.android.mxn.feature.home.video.f fVar3 = this.A;
                if (fVar3 != null && (videoCard = fVar3.f59074a) != null) {
                    mapOfGradientStyle = videoCard.getMapOfGradientStyle();
                }
                hVar.M(new in.swiggy.android.mxn.grid.helpers.b(str, doTextInfoV2, doTextInfoV3, mapOfGradientStyle));
            }
        }
    }

    public final float F0(Float f2) {
        return com.google.android.play.core.appupdate.b.Q(f2 != null ? f2.floatValue() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, ((in.swiggy.android.commons.utils.contextservice.b) this.f59725h).f31949a);
    }

    public final in.swiggy.android.analytics.gtm.c I0(AnalyticsData analyticsData, boolean z) {
        if (analyticsData != null) {
            String clickObjectName = z ? analyticsData.getClickObjectName() : analyticsData.getImpressionObjectName();
            String screenName = analyticsData.getScreenName();
            if (StringsKt.T(screenName)) {
                screenName = null;
            }
            if (screenName == null) {
                screenName = this.f59730m;
            }
            String str = screenName;
            String str2 = (clickObjectName == null || StringsKt.T(clickObjectName)) ? null : clickObjectName;
            if (str2 != null) {
                return this.f59728k.s(str, str2, analyticsData.getValue(), this.f59723f + 1, analyticsData.getContext(), analyticsData.getExtraData());
            }
        }
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        int i3 = this.f59723f;
        kotlin.jvm.functions.c cVar = this.v;
        if (i2 < 50) {
            cVar.invoke(Integer.valueOf(i3), null, Boolean.FALSE);
        } else {
            cVar.invoke(Integer.valueOf(i3), null, Boolean.TRUE);
        }
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.apputils.d0 d0Var = this.C;
        if (d0Var == null) {
            Intrinsics.l("themeManager");
            throw null;
        }
        ThemeType themeTypeE = d0Var.e(this.o, null, this.f59730m);
        com.google.android.exoplayer2.r rVar = this.F;
        if (rVar == null) {
            Intrinsics.l("simpleExoPlayer");
            throw null;
        }
        in.swiggy.android.apputils.interfaces.c cVar = this.E;
        if (cVar == null) {
            Intrinsics.l("audioFocusService");
            throw null;
        }
        in.swiggy.android.mxn.feature.home.video.f fVar = new in.swiggy.android.mxn.feature.home.video.f(this.f59719a, this.b, this.f59720c, this.f59721d, rVar, this.f59724g, this.f59725h, this.f59726i, this.f59728k, this.f59729l, cVar, this.f59722e, new GridWidgetVideoViewModel$init$1(0, this, w.class, "sendVideoViewModelClickEvent", "sendVideoViewModelClickEvent()V", 0), new GridWidgetVideoViewModel$init$2(0, this, w.class, "sendVideoViewModelImpressionEvent", "sendVideoViewModelImpressionEvent()V", 0), null, null, new GridWidgetVideoViewModel$init$3(1, this, w.class, "sendVideoViewModelMuteIconClickEvent", "sendVideoViewModelMuteIconClickEvent(Z)V", 0), this.p, this.q, this.o, themeTypeE, new GridWidgetVideoViewModel$init$4(0, this, w.class, "sendExploreClickEvent", "sendExploreClickEvent()V", 0), this.z, 8617984);
        this.A = fVar;
        fVar.d();
        io.reactivex.processors.b bVar = this.D;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        this.B = (LambdaSubscriber) bVar.k(new f(6, new v(this, 0)));
        if (this.f59723f == 0) {
            C1(true);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        in.swiggy.android.analytics.gtm.c cVarI0 = I0(this.f59727j, false);
        if (cVarI0 != null) {
            this.f59728k.a(cVarI0);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.d
    public final void onClick() {
        in.swiggy.android.analytics.gtm.c cVarI0 = I0(this.f59727j, true);
        if (cVarI0 != null) {
            this.f59728k.d(cVarI0);
        }
        in.swiggy.android.mxn.feature.home.video.f fVar = this.A;
        if (fVar != null) {
            fVar.f();
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        super.onRelease();
        in.swiggy.android.mxn.feature.home.video.f fVar = this.A;
        if (fVar != null) {
            fVar.j();
            in.swiggy.android.apputils.interfaces.c cVar = fVar.f59081i;
            if (cVar != null) {
                ((in.swiggy.android.utils.audio.b) cVar).b();
            }
            fVar.A = null;
        }
        this.A = null;
        LambdaSubscriber lambdaSubscriber = this.B;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
    }
}
