package in.swiggy.android.mxn.feature.home.fliptext;

import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import com.facebook.appevents.internal.e;
import com.swiggy.gandalf.widgets.v2.Label;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.utils.a0;
import in.swiggy.android.commonsui.utils.p;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.h;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieProperties;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieRepeatMode;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import java.util.HashMap;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.widget.commons.commons.grid.viewmodels.base.b {
    public final HashMap A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final boolean I;
    public final int J;
    public final SpannableStringBuilder K;
    public final String L;
    public final String M;
    public final boolean N;
    public final String O;
    public final String P;
    public final int Q;
    public final Lazy R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;
    public final Lazy V;
    public final Lazy W;
    public final Lazy X;
    public final String Y;
    public final String Z;
    public final int c0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.home.grid.model.fliptext.a f58962k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f58963l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f58964m;
    public final in.swiggy.android.mxn.grid.basevm.c n;
    public final String o;
    public final String p;
    public final String p0;
    public final k q;
    public final in.swiggy.android.commons.utils.contextservice.c r;
    public final String s;
    public final int t;
    public final in.swiggy.android.analytics.newrelic.b u;
    public final Lazy v;
    public final String w;
    public final String x;
    public final int y;
    public final int z;

    /* JADX WARN: Code duplicated, block: B:83:0x02db  */
    /* JADX WARN: Illegal instructions before constructor call */
    public c(in.swiggy.android.tejas.feature.home.grid.model.fliptext.a aVar, int i2, int i3, in.swiggy.android.mxn.grid.basevm.c cVar, String str, int i4, String str2, in.swiggy.android.analytics.interfaces.a aVar2, k kVar, in.swiggy.android.commons.utils.contextservice.c cVar2, in.swiggy.android.commonsui.view.fonts.d dVar, String str3, w wVar, p pVar, int i5, in.swiggy.android.analytics.newrelic.b bVar) {
        int iN;
        String strZ;
        RemoteLottieItem remoteLottieItemG;
        String strZ2;
        String fallbackImage;
        String fallbackImage2;
        RemoteLottieProperties remoteLottieProperties;
        RemoteLottieProperties remoteLottieProperties2;
        aVar.getClass();
        str.getClass();
        str2.getClass();
        aVar2.getClass();
        kVar.getClass();
        cVar2.getClass();
        dVar.getClass();
        wVar.getClass();
        pVar.getClass();
        bVar.getClass();
        String strE = aVar.a().e();
        String strI = aVar.a().i();
        String str4 = strI == null ? "" : strI;
        String strE2 = aVar.a().e();
        String strI2 = aVar.a().i();
        super(aVar2, "impression-image-card", strE, str4, "click-image-card-item", strE2, strI2 == null ? "" : strI2, i4);
        this.f58962k = aVar;
        this.f58963l = i2;
        this.f58964m = i3;
        this.n = cVar;
        this.o = str;
        this.p = str2;
        this.q = kVar;
        this.r = cVar2;
        this.s = str3;
        this.t = i5;
        this.u = bVar;
        final int i6 = 0;
        this.v = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                c cVar3 = this.b;
                switch (i7) {
                    case 0:
                        return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                    case 2:
                        return cVar3.q.f(com.bumptech.glide.d.Q());
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                    case 4:
                        String str5 = (String) cVar3.R.getF87262a();
                        return Boolean.valueOf(!(str5 == null || StringsKt.T(str5)));
                    case 5:
                        String str6 = (String) cVar3.T.getF87262a();
                        return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                    case 6:
                        String str7 = cVar3.w;
                        return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                    default:
                        String str8 = cVar3.x;
                        return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                }
            }
        });
        RemoteLottieItem remoteLottieItemG2 = aVar.a().g();
        this.w = remoteLottieItemG2 != null ? remoteLottieItemG2.getLottieUrl() : null;
        RemoteLottieItem remoteLottieItemD = aVar.a().d();
        this.x = remoteLottieItemD != null ? remoteLottieItemD.getLottieUrl() : null;
        RemoteLottieItem remoteLottieItemG3 = aVar.a().g();
        RemoteLottieRepeatMode repeatMode = (remoteLottieItemG3 == null || (remoteLottieProperties2 = remoteLottieItemG3.getRemoteLottieProperties()) == null) ? null : remoteLottieProperties2.getRepeatMode();
        final int i7 = 2;
        final int i8 = 1;
        this.y = (repeatMode == null ? -1 : b.f58961a[repeatMode.ordinal()]) == 1 ? 2 : 1;
        RemoteLottieItem remoteLottieItemG4 = aVar.a().g();
        this.z = (remoteLottieItemG4 == null || (remoteLottieProperties = remoteLottieItemG4.getRemoteLottieProperties()) == null) ? 0 : remoteLottieProperties.getRepeatCount();
        this.A = p0.e(new Pair("widgetId", aVar.getWidgetId()), new Pair("id", aVar.a().e()));
        this.B = kVar.n(g.dimen_50dp);
        this.C = kVar.n(g.dimen_33dp);
        this.D = kVar.n(g.dimen_68dp);
        this.E = kVar.n(g.dimen_32dp);
        int iN2 = kVar.n(g.dimen_48dp);
        this.F = iN2;
        int iN3 = kVar.n(g.dimen_27dp);
        this.G = iN3;
        kVar.n(g.dimen_2dp);
        this.H = kVar.n(g.dimen_0dp);
        if (Intrinsics.e(aVar.a().h(), Label.Alignment.ALIGNMENT_CENTER.INSTANCE)) {
            this.I = true;
            this.D = kVar.n(g.dimen_13dp);
            this.E = kVar.n(g.dimen_13dp);
            this.H = kVar.n(g.dimen_16dp);
            iN = kVar.n(g.dimen_32dp);
        } else {
            this.I = false;
            this.D = kVar.n(g.dimen_68dp);
            this.E = kVar.n(g.dimen_32dp);
            this.H = kVar.n(g.dimen_0dp);
            iN = kVar.n(g.dimen_10dp);
        }
        this.J = iN;
        Pattern pattern = a0.f32549a;
        String strI3 = aVar.a().i();
        SpannableStringBuilder spannableStringBuilderB = a0.b(strI3 == null ? "" : strI3, dVar, Font.DLSGilroyBold);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableStringBuilderB);
        final int i9 = 6;
        if (StringsKt.K(spannableStringBuilderB, "››", false)) {
            kVar.n(g.dimen_neg_1dp);
            int iR = StringsKt.R(spannableStringBuilderB, "››", 0, false, 6);
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan(kVar.n(g.dimen_4dp) + 15), iR, iR + 2, 18);
        }
        this.K = spannableStringBuilder;
        RemoteLottieItem remoteLottieItemD2 = aVar.a().d();
        this.L = p.b(pVar, remoteLottieItemD2 != null ? remoteLottieItemD2.getThumbnail() : null, this.E, this.D, false, 120);
        RemoteLottieItem remoteLottieItemG5 = aVar.a().g();
        this.M = p.b(pVar, remoteLottieItemG5 != null ? remoteLottieItemG5.getThumbnail() : null, iN3, iN2, false, 120);
        this.N = wVar.a();
        RemoteLottieItem remoteLottieItemD3 = aVar.a().d();
        String str5 = "bannerId";
        if (remoteLottieItemD3 != null && (fallbackImage2 = remoteLottieItemD3.getFallbackImage()) != null) {
            if ((fallbackImage2.length() > 0 ? 1 : 0) != 0) {
                Pair pair = new Pair("widgetId", aVar.getWidgetId());
                RemoteLottieItem remoteLottieItemD4 = aVar.a().d();
                strZ = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).z(this.E, this.D, fallbackImage2, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar2).r() : null, p0.e(pair, new Pair("bannerId", remoteLottieItemD4 != null ? remoteLottieItemD4.getId() : null)), false, false);
            } else {
                strZ = "";
            }
            if (strZ == null) {
            }
            this.O = strZ;
            remoteLottieItemG = aVar.a().g();
            if (remoteLottieItemG == null && (fallbackImage = remoteLottieItemG.getFallbackImage()) != null) {
                Pair pair2 = new Pair("widgetId", aVar.getWidgetId());
                RemoteLottieItem remoteLottieItemG6 = aVar.a().g();
                strZ2 = ((in.swiggy.android.commons.utils.contextservice.b) cVar2).z(iN3, iN2, fallbackImage, false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar2).r() : null, p0.e(pair2, new Pair(str5, remoteLottieItemG6 != null ? remoteLottieItemG6.getId() : null)), false, false);
                strZ2 = strZ2 == null ? "" : strZ2;
            }
            this.P = strZ2;
            this.Q = e.Q(aVar.a().j(), h.color_676A6D);
            this.R = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
                public final /* synthetic */ c b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i10 = i8;
                    c cVar3 = this.b;
                    switch (i10) {
                        case 0:
                            return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                        case 1:
                            in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                        case 2:
                            return cVar3.q.f(com.bumptech.glide.d.Q());
                        case 3:
                            in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                        case 4:
                            String str6 = (String) cVar3.R.getF87262a();
                            return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                        case 5:
                            String str7 = (String) cVar3.T.getF87262a();
                            return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                        case 6:
                            String str8 = cVar3.w;
                            return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                        default:
                            String str9 = cVar3.x;
                            return Boolean.valueOf(!(str9 == null || StringsKt.T(str9)));
                    }
                }
            });
            this.S = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
                public final /* synthetic */ c b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i10 = i7;
                    c cVar3 = this.b;
                    switch (i10) {
                        case 0:
                            return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                        case 1:
                            in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                        case 2:
                            return cVar3.q.f(com.bumptech.glide.d.Q());
                        case 3:
                            in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                        case 4:
                            String str6 = (String) cVar3.R.getF87262a();
                            return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                        case 5:
                            String str7 = (String) cVar3.T.getF87262a();
                            return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                        case 6:
                            String str8 = cVar3.w;
                            return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                        default:
                            String str9 = cVar3.x;
                            return Boolean.valueOf(!(str9 == null || StringsKt.T(str9)));
                    }
                }
            });
            final int i10 = 3;
            this.T = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
                public final /* synthetic */ c b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i11 = i10;
                    c cVar3 = this.b;
                    switch (i11) {
                        case 0:
                            return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                        case 1:
                            in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                        case 2:
                            return cVar3.q.f(com.bumptech.glide.d.Q());
                        case 3:
                            in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                        case 4:
                            String str6 = (String) cVar3.R.getF87262a();
                            return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                        case 5:
                            String str7 = (String) cVar3.T.getF87262a();
                            return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                        case 6:
                            String str8 = cVar3.w;
                            return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                        default:
                            String str9 = cVar3.x;
                            return Boolean.valueOf(!(str9 == null || StringsKt.T(str9)));
                    }
                }
            });
            final int i11 = 4;
            this.U = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
                public final /* synthetic */ c b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i12 = i11;
                    c cVar3 = this.b;
                    switch (i12) {
                        case 0:
                            return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                        case 1:
                            in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                        case 2:
                            return cVar3.q.f(com.bumptech.glide.d.Q());
                        case 3:
                            in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                        case 4:
                            String str6 = (String) cVar3.R.getF87262a();
                            return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                        case 5:
                            String str7 = (String) cVar3.T.getF87262a();
                            return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                        case 6:
                            String str8 = cVar3.w;
                            return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                        default:
                            String str9 = cVar3.x;
                            return Boolean.valueOf(!(str9 == null || StringsKt.T(str9)));
                    }
                }
            });
            final int i12 = 5;
            this.V = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
                public final /* synthetic */ c b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i13 = i12;
                    c cVar3 = this.b;
                    switch (i13) {
                        case 0:
                            return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                        case 1:
                            in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                        case 2:
                            return cVar3.q.f(com.bumptech.glide.d.Q());
                        case 3:
                            in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                        case 4:
                            String str6 = (String) cVar3.R.getF87262a();
                            return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                        case 5:
                            String str7 = (String) cVar3.T.getF87262a();
                            return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                        case 6:
                            String str8 = cVar3.w;
                            return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                        default:
                            String str9 = cVar3.x;
                            return Boolean.valueOf(!(str9 == null || StringsKt.T(str9)));
                    }
                }
            });
            this.W = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
                public final /* synthetic */ c b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i13 = i9;
                    c cVar3 = this.b;
                    switch (i13) {
                        case 0:
                            return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                        case 1:
                            in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                        case 2:
                            return cVar3.q.f(com.bumptech.glide.d.Q());
                        case 3:
                            in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                        case 4:
                            String str6 = (String) cVar3.R.getF87262a();
                            return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                        case 5:
                            String str7 = (String) cVar3.T.getF87262a();
                            return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                        case 6:
                            String str8 = cVar3.w;
                            return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                        default:
                            String str9 = cVar3.x;
                            return Boolean.valueOf(!(str9 == null || StringsKt.T(str9)));
                    }
                }
            });
            final int i13 = 7;
            this.X = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
                public final /* synthetic */ c b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i14 = i13;
                    c cVar3 = this.b;
                    switch (i14) {
                        case 0:
                            return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                        case 1:
                            in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                        case 2:
                            return cVar3.q.f(com.bumptech.glide.d.Q());
                        case 3:
                            in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                            return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                        case 4:
                            String str6 = (String) cVar3.R.getF87262a();
                            return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                        case 5:
                            String str7 = (String) cVar3.T.getF87262a();
                            return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                        case 6:
                            String str8 = cVar3.w;
                            return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                        default:
                            String str9 = cVar3.x;
                            return Boolean.valueOf(!(str9 == null || StringsKt.T(str9)));
                    }
                }
            });
            this.Y = "";
            this.Z = "";
            this.c0 = i4;
            this.p0 = "collection";
        }
        str5 = "bannerId";
        strZ = "";
        this.O = strZ;
        remoteLottieItemG = aVar.a().g();
        if (remoteLottieItemG == null) {
        }
        this.P = strZ2;
        this.Q = e.Q(aVar.a().j(), h.color_676A6D);
        this.R = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i14 = i8;
                c cVar3 = this.b;
                switch (i14) {
                    case 0:
                        return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                    case 2:
                        return cVar3.q.f(com.bumptech.glide.d.Q());
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                    case 4:
                        String str6 = (String) cVar3.R.getF87262a();
                        return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                    case 5:
                        String str7 = (String) cVar3.T.getF87262a();
                        return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                    case 6:
                        String str8 = cVar3.w;
                        return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                    default:
                        String str9 = cVar3.x;
                        return Boolean.valueOf(!(str9 == null || StringsKt.T(str9)));
                }
            }
        });
        this.S = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i14 = i7;
                c cVar3 = this.b;
                switch (i14) {
                    case 0:
                        return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                    case 2:
                        return cVar3.q.f(com.bumptech.glide.d.Q());
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                    case 4:
                        String str6 = (String) cVar3.R.getF87262a();
                        return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                    case 5:
                        String str7 = (String) cVar3.T.getF87262a();
                        return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                    case 6:
                        String str8 = cVar3.w;
                        return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                    default:
                        String str9 = cVar3.x;
                        return Boolean.valueOf(!(str9 == null || StringsKt.T(str9)));
                }
            }
        });
        final int i14 = 3;
        this.T = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i15 = i14;
                c cVar3 = this.b;
                switch (i15) {
                    case 0:
                        return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                    case 2:
                        return cVar3.q.f(com.bumptech.glide.d.Q());
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                    case 4:
                        String str6 = (String) cVar3.R.getF87262a();
                        return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                    case 5:
                        String str7 = (String) cVar3.T.getF87262a();
                        return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                    case 6:
                        String str8 = cVar3.w;
                        return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                    default:
                        String str9 = cVar3.x;
                        return Boolean.valueOf(!(str9 == null || StringsKt.T(str9)));
                }
            }
        });
        final int i15 = 4;
        this.U = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i16 = i15;
                c cVar3 = this.b;
                switch (i16) {
                    case 0:
                        return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                    case 2:
                        return cVar3.q.f(com.bumptech.glide.d.Q());
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                    case 4:
                        String str6 = (String) cVar3.R.getF87262a();
                        return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                    case 5:
                        String str7 = (String) cVar3.T.getF87262a();
                        return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                    case 6:
                        String str8 = cVar3.w;
                        return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                    default:
                        String str9 = cVar3.x;
                        return Boolean.valueOf(!(str9 == null || StringsKt.T(str9)));
                }
            }
        });
        final int i16 = 5;
        this.V = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i17 = i16;
                c cVar3 = this.b;
                switch (i17) {
                    case 0:
                        return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                    case 2:
                        return cVar3.q.f(com.bumptech.glide.d.Q());
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                    case 4:
                        String str6 = (String) cVar3.R.getF87262a();
                        return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                    case 5:
                        String str7 = (String) cVar3.T.getF87262a();
                        return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                    case 6:
                        String str8 = cVar3.w;
                        return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                    default:
                        String str9 = cVar3.x;
                        return Boolean.valueOf(!(str9 == null || StringsKt.T(str9)));
                }
            }
        });
        this.W = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i17 = i9;
                c cVar3 = this.b;
                switch (i17) {
                    case 0:
                        return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                    case 2:
                        return cVar3.q.f(com.bumptech.glide.d.Q());
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                    case 4:
                        String str6 = (String) cVar3.R.getF87262a();
                        return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                    case 5:
                        String str7 = (String) cVar3.T.getF87262a();
                        return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                    case 6:
                        String str8 = cVar3.w;
                        return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                    default:
                        String str9 = cVar3.x;
                        return Boolean.valueOf(!(str9 == null || StringsKt.T(str9)));
                }
            }
        });
        final int i17 = 7;
        this.X = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.home.fliptext.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i18 = i17;
                c cVar3 = this.b;
                switch (i18) {
                    case 0:
                        return cVar3.q.f(cVar3.getPlaceHolderImageRes());
                    case 1:
                        in.swiggy.android.commons.utils.contextservice.c cVar4 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar4).z(cVar3.C, cVar3.B, cVar3.f58962k.a().f(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar4).r() : null, cVar3.A, false, false);
                    case 2:
                        return cVar3.q.f(com.bumptech.glide.d.Q());
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVar5 = cVar3.r;
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVar5).z(cVar3.E, cVar3.D, cVar3.f58962k.a().c(), false, true, (384 & 32) != 0 ? ((in.swiggy.android.commons.utils.contextservice.b) cVar5).r() : null, cVar3.A, false, false);
                    case 4:
                        String str6 = (String) cVar3.R.getF87262a();
                        return Boolean.valueOf(!(str6 == null || StringsKt.T(str6)));
                    case 5:
                        String str7 = (String) cVar3.T.getF87262a();
                        return Boolean.valueOf(!(str7 == null || StringsKt.T(str7)));
                    case 6:
                        String str8 = cVar3.w;
                        return Boolean.valueOf(!(str8 == null || StringsKt.T(str8)));
                    default:
                        String str9 = cVar3.x;
                        return Boolean.valueOf(!(str9 == null || StringsKt.T(str9)));
                }
            }
        });
        this.Y = "";
        this.Z = "";
        this.c0 = i4;
        this.p0 = "collection";
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer E0() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String F2() {
        return this.Y;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String I3() {
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String T2() {
        return this.p0;
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final Integer W0() {
        return Integer.valueOf(this.c0);
    }

    @Override // in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        super.init();
        in.swiggy.android.tejas.feature.home.grid.model.fliptext.a aVar = this.f58962k;
        RemoteLottieItem remoteLottieItemG = aVar.a().g();
        String lottieUrl = remoteLottieItemG != null ? remoteLottieItemG.getLottieUrl() : null;
        if (lottieUrl != null && !StringsKt.T(lottieUrl)) {
            RemoteLottieItem remoteLottieItemG2 = aVar.a().g();
            String fallbackImage = remoteLottieItemG2 != null ? remoteLottieItemG2.getFallbackImage() : null;
            if (fallbackImage == null || StringsKt.T(fallbackImage)) {
                RemoteLottieItem remoteLottieItemG3 = aVar.a().g();
                String lottieUrl2 = remoteLottieItemG3 != null ? remoteLottieItemG3.getLottieUrl() : null;
                RemoteLottieItem remoteLottieItemG4 = aVar.a().g();
                in.swiggy.android.analytics.newrelic.d.b(this.u, "flip_text_logo_lottie", lottieUrl2, this.o, this.p, null, remoteLottieItemG4 != null ? remoteLottieItemG4.getId() : null);
            }
        }
        RemoteLottieItem remoteLottieItemD = aVar.a().d();
        String lottieUrl3 = remoteLottieItemD != null ? remoteLottieItemD.getLottieUrl() : null;
        if (lottieUrl3 == null || StringsKt.T(lottieUrl3)) {
            return;
        }
        RemoteLottieItem remoteLottieItemD2 = aVar.a().d();
        String fallbackImage2 = remoteLottieItemD2 != null ? remoteLottieItemD2.getFallbackImage() : null;
        if (fallbackImage2 == null || StringsKt.T(fallbackImage2)) {
            RemoteLottieItem remoteLottieItemD3 = aVar.a().d();
            String lottieUrl4 = remoteLottieItemD3 != null ? remoteLottieItemD3.getLottieUrl() : null;
            RemoteLottieItem remoteLottieItemD4 = aVar.a().d();
            in.swiggy.android.analytics.newrelic.d.b(this.u, "flip_text_cta_lottie", lottieUrl4, this.o, this.p, null, remoteLottieItemD4 != null ? remoteLottieItemD4.getId() : null);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.r
    public final String j() {
        return this.p;
    }

    public final void onClick() {
        String type;
        String strN;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        String strValueOf = String.valueOf(this.t);
        aVar.getClass();
        String str = this.s;
        String str2 = this.o;
        super.Z0(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.d(str, str2, null, strValueOf));
        in.swiggy.android.tejas.feature.home.grid.model.fliptext.a aVar2 = this.f58962k;
        CTA ctaB = aVar2.a().b();
        if (ctaB == null || (type = ctaB.getType()) == null) {
            return;
        }
        CTA ctaB2 = aVar2.a().b();
        if (ctaB2 == null || (strN = ctaB2.getLink()) == null) {
            strN = "";
        }
        if (StringsKt.K(strN, "SWIGGY_ONE", false)) {
            strN = com.airbnb.lottie.compose.a.n(strN.concat(StringsKt.K(strN, "?", false) ? "&" : "?"), "source_widget_type=", str2, "&source_banner_id=", aVar2.a().e());
        }
        this.n.invoke(type, strN, null);
    }

    @Override // in.swiggy.android.listingkit.interfaces.c
    public final String t0() {
        return this.Z;
    }
}
