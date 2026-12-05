package in.swiggy.android.dash.timeline.list.viewModel;

import android.util.DisplayMetrics;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.tejas.feature.timeline.model.DeInfo;
import in.swiggy.android.tejas.feature.timeline.model.TimelineState;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b implements in.swiggy.android.dash.c {
    public final ObservableInt A;
    public final double B;
    public final double C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f40978a;
    public in.swiggy.android.commons.utils.contextservice.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.commonsFeature.utils.a f40979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commonsui.view.fonts.d f40980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f40981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableField f40982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f40983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableInt f40984h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableFloat f40985i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableInt f40986j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f40987k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Function0 f40988l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f40989m;
    public final ObservableInt n;
    public final ObservableField o;
    public final ObservableField p;
    public final ObservableInt q;
    public final ObservableField r;
    public final ObservableBoolean s;
    public final ObservableField t;
    public final ObservableInt u;
    public final ObservableInt v;
    public final ObservableBoolean w;
    public TimelineState x;
    public final Function1 y;
    public final ObservableField z;

    public b(TimelineState timelineState, Function1 function1) {
        timelineState.getClass();
        this.f40981e = new ObservableField();
        this.f40982f = new ObservableField();
        this.f40983g = new ObservableInt(in.swiggy.android.dash.g.icon_text_background_white100_outline_blackgrape30);
        this.f40984h = new ObservableInt(in.swiggy.android.commonsui.ui.f.blackGrape30);
        this.f40985i = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.f40986j = new ObservableInt(0);
        this.f40987k = new ObservableField(8);
        this.f40988l = new in.swiggy.android.composer.feature.referral.ui.pop.a(29);
        this.f40989m = new ObservableField();
        this.n = new ObservableInt(in.swiggy.android.commonsui.ui.o.Bold18spBlackGrape100);
        this.o = new ObservableField(null);
        this.p = new ObservableField(Font.Bold);
        this.q = new ObservableInt(in.swiggy.android.payment.g.Regular14spBlackGrape60);
        this.r = new ObservableField(null);
        this.s = new ObservableBoolean();
        this.t = new ObservableField(Font.Regular);
        this.u = new ObservableInt(8);
        this.v = new ObservableInt(8);
        this.w = new ObservableBoolean(false);
        this.x = timelineState;
        this.y = function1;
        this.z = new ObservableField();
        this.A = new ObservableInt();
        this.B = 0.72d;
        this.C = 0.17d;
    }

    public final in.swiggy.android.commons.utils.contextservice.c a() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.b;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.commonsui.view.fonts.d b() {
        in.swiggy.android.commonsui.view.fonts.d dVar = this.f40980d;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("fontService");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k c() {
        in.swiggy.android.mvvm.services.k kVar = this.f40978a;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00db  */
    public void d(in.swiggy.android.composer.feature.referral.ui.pop.a aVar) {
        String screenType;
        String description;
        TimelineState timelineState;
        String image;
        in.swiggy.android.commonsFeature.utils.a aVar2;
        String strA;
        ObservableField observableField;
        DeInfo deInfo;
        DeInfo deInfo2;
        DeInfo deInfo3;
        TimelineState timelineState2 = this.x;
        if (timelineState2 == null || (screenType = timelineState2.getScreenType()) == null) {
            screenType = "";
        }
        boolean zEquals = screenType.equals("TRACKING");
        ObservableBoolean observableBoolean = this.w;
        if (zEquals) {
            observableBoolean.f(false);
        } else {
            observableBoolean.f(true);
        }
        TimelineState timelineState3 = this.x;
        Boolean boolValueOf = null;
        this.f40981e.f(timelineState3 != null ? timelineState3.getIconUrl() : null);
        TimelineState timelineState4 = this.x;
        this.f40982f.f(timelineState4 != null ? timelineState4.getIconText() : null);
        TimelineState timelineState5 = this.x;
        boolean zE = Intrinsics.e(timelineState5 != null ? timelineState5.getStatus() : null, "ACTIVE");
        ObservableInt observableInt = this.u;
        ObservableInt observableInt2 = this.v;
        ObservableField observableField2 = this.p;
        ObservableInt observableInt3 = this.n;
        ObservableFloat observableFloat = this.f40985i;
        ObservableField observableField3 = this.f40987k;
        ObservableInt observableInt4 = this.f40984h;
        ObservableInt observableInt5 = this.f40983g;
        if (zE) {
            observableInt5.f(in.swiggy.android.dash.g.icon_text_background_candy_blue_outline_none);
            observableInt4.f(in.swiggy.android.commonsui.ui.f.white100);
            observableInt3.f(in.swiggy.android.commonsui.ui.o.Bold18spBlackGrape100);
            observableField2.f(Font.Bold);
            TimelineState timelineState6 = this.x;
            if (((timelineState6 == null || (deInfo3 = timelineState6.getDeInfo()) == null) ? null : deInfo3.getMobile()) != null) {
                timelineState = this.x;
                if (timelineState != null || (deInfo = timelineState.getDeInfo()) == null) {
                    image = null;
                } else {
                    image = deInfo.getImage();
                }
                if (image != null && !StringsKt.T(image)) {
                    aVar2 = this.f40979c;
                    if (aVar2 != null) {
                        Intrinsics.l("deImageUtil");
                        throw null;
                    }
                    strA = aVar2.a(image);
                    if (!StringsKt.T(strA)) {
                        observableField = this.f40989m;
                        if (!Intrinsics.e(observableField.b, strA)) {
                            observableField.f(strA);
                        }
                    }
                }
                this.f40988l = new in.swiggy.android.compose.cartcrouton.f(this, 21);
                observableField3.f(0);
            } else {
                TimelineState timelineState7 = this.x;
                if (((timelineState7 == null || (deInfo2 = timelineState7.getDeInfo()) == null) ? null : deInfo2.getAltMobile()) != null) {
                    timelineState = this.x;
                    if (timelineState != null) {
                        image = null;
                    } else {
                        image = null;
                    }
                    if (image != null) {
                        aVar2 = this.f40979c;
                        if (aVar2 != null) {
                            Intrinsics.l("deImageUtil");
                            throw null;
                        }
                        strA = aVar2.a(image);
                        if (!StringsKt.T(strA)) {
                            observableField = this.f40989m;
                            if (!Intrinsics.e(observableField.b, strA)) {
                                observableField.f(strA);
                            }
                        }
                    }
                    this.f40988l = new in.swiggy.android.compose.cartcrouton.f(this, 21);
                    observableField3.f(0);
                } else {
                    observableField3.f(8);
                }
            }
            observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            observableInt2.f(0);
            e();
            observableInt.f(0);
        } else {
            observableField3.f(8);
            observableInt3.f(in.swiggy.android.payment.g.Medium16spBlackGrape100);
            observableField2.f(Font.Medium);
            TimelineState timelineState8 = this.x;
            String status = timelineState8 != null ? timelineState8.getStatus() : null;
            if (Intrinsics.e(status, "COMPLETED")) {
                observableFloat.f(1.0f);
                observableInt5.f(in.swiggy.android.dash.g.icon_text_background_guavagreen100_outline_none);
                observableInt4.f(in.swiggy.android.commonsui.ui.f.white100);
            } else if (Intrinsics.e(status, "FUTURE")) {
                observableFloat.f(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                observableInt5.f(in.swiggy.android.dash.g.icon_text_background_white100_outline_blackgrape30);
                observableInt4.f(in.swiggy.android.commonsui.ui.f.blackGrape30);
            }
            observableInt2.f(8);
            float fC = ((in.swiggy.android.commons.utils.contextservice.b) a()).b.c() / ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) a()).u().f12685c).density;
            double d2 = this.C;
            ObservableInt observableInt6 = this.A;
            if (fC <= 700.0f) {
                observableInt6.f((int) ((d2 + 0.01d) * ((double) ((in.swiggy.android.commons.utils.contextservice.b) a()).b.c())));
            } else if (fC <= 700.0f || fC > 770.0f) {
                observableInt6.f((int) ((d2 + 0.03d) * ((double) ((in.swiggy.android.commons.utils.contextservice.b) a()).b.c())));
            } else {
                observableInt6.f((int) ((d2 + 0.02d) * ((double) ((in.swiggy.android.commons.utils.contextservice.b) a()).b.c())));
            }
            observableInt.f(8);
        }
        TimelineState timelineState9 = this.x;
        this.o.f(timelineState9 != null ? timelineState9.getTitle() : null);
        TimelineState timelineState10 = this.x;
        this.r.f(timelineState10 != null ? timelineState10.getDescription() : null);
        TimelineState timelineState11 = this.x;
        if (timelineState11 != null && (description = timelineState11.getDescription()) != null) {
            boolValueOf = Boolean.valueOf(description.length() > 0);
        }
        this.s.f(Intrinsics.e(boolValueOf, Boolean.TRUE));
        this.z.f(aVar);
    }

    public final void e() {
        float f2 = ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) a()).u().f12685c).density;
        float fC = ((in.swiggy.android.commons.utils.contextservice.b) a()).b.c() / f2;
        System.out.println((Object) ("xxx heightDp " + fC + " and density " + f2));
        double d2 = this.B;
        ObservableInt observableInt = this.A;
        if (fC <= 700.0f) {
            observableInt.f((int) ((d2 + 0.01d) * ((double) ((in.swiggy.android.commons.utils.contextservice.b) a()).b.c())));
        } else if (fC <= 700.0f || fC > 770.0f) {
            observableInt.f((int) ((d2 + 0.03d) * ((double) ((in.swiggy.android.commons.utils.contextservice.b) a()).b.c())));
        } else {
            observableInt.f((int) ((d2 + 0.02d) * ((double) ((in.swiggy.android.commons.utils.contextservice.b) a()).b.c())));
        }
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof b)) {
            return Intrinsics.e(((b) obj).x, this.x);
        }
        return false;
    }
}
