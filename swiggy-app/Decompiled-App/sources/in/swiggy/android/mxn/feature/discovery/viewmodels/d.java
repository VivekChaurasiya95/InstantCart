package in.swiggy.android.mxn.feature.discovery.viewmodels;

import android.app.Application;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableField;
import androidx.lifecycle.MutableLiveData;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.ui.h;
import in.swiggy.android.commonsui.ui.view.f;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.listingkit.interfaces.q;
import in.swiggy.android.tejas.commons.feature.fyibanner.model.TextStyle;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.FrequencyCappingInfo;
import in.swiggy.android.tejas.commons.feature.listing.fyibanner.model.FreeDeliveryInfoData;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.feature.listing.removefilter.model.HighlightedTextType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.k;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.b, q {
    public static final /* synthetic */ k[] R = {new MutablePropertyReference1Impl(d.class, "widgetColor", "getWidgetColor()Lin/swiggy/android/dls/textview/TextColor;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(kotlin.jvm.internal.q.f87457a, d.class, "freeTagColor", "getFreeTagColor()Lin/swiggy/android/dls/textview/TextColor;", 0), new MutablePropertyReference1Impl(d.class, "freeTagBgColor", "getFreeTagBgColor()I", 0), new MutablePropertyReference1Impl(d.class, "freeTagCount", "getFreeTagCount()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(d.class, "freeTagText", "getFreeTagText()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(d.class, "disableRhs", "getDisableRhs()Z", 0), new MutablePropertyReference1Impl(d.class, "freeTagTextColor", "getFreeTagTextColor()Lin/swiggy/android/dls/textview/TextColor;", 0)};
    public final ObservableField A;
    public final ObservableField B;
    public final MutableLiveData C;
    public final b D;
    public in.swiggy.android.analytics.interfaces.a E;
    public in.swiggy.android.commons.utils.contextservice.c F;
    public Application G;
    public in.swiggy.android.mvvm.services.k H;
    public in.swiggy.android.cappingsdk.b I;
    public in.swiggy.android.listingkit.interfaces.k J;
    public final Lazy K;
    public final Lazy L;
    public final Lazy M;
    public final Lazy N;
    public final Lazy O;
    public final int P;
    public final b Q;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.mxn.grid.viewmodels.delegates.a f58728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.fyibanner.model.b f58729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AnalyticsData f58730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function1 f58731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f58732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f58733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f58734j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final kotlin.properties.b f58735k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kotlin.properties.b f58736l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final kotlin.properties.b f58737m;
    public final kotlin.properties.b n;
    public final kotlin.properties.b o;
    public final kotlin.properties.b p;
    public final boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public final kotlin.properties.b x;
    public final Lazy y;
    public final ObservableField z;

    /* JADX WARN: Type inference failed for: r3v22, types: [in.swiggy.android.mxn.feature.discovery.viewmodels.b] */
    /* JADX WARN: Type inference failed for: r3v35, types: [in.swiggy.android.mxn.feature.discovery.viewmodels.b] */
    public d(in.swiggy.android.tejas.feature.fyibanner.model.b bVar, AnalyticsData analyticsData, Function1 function1) {
        bVar.getClass();
        this.f58728d = new in.swiggy.android.mxn.grid.viewmodels.delegates.a();
        this.f58729e = bVar;
        this.f58730f = analyticsData;
        this.f58731g = function1;
        this.f58732h = g.dimen_10dp;
        this.f58733i = p0.e(new Pair("bannerId", bVar.a().g()));
        final int i2 = 0;
        this.f58734j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.discovery.viewmodels.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                d dVar = this.b;
                switch (i3) {
                    case 0:
                        String strI = dVar.f58729e.a().i();
                        if (StringsKt.T(strI)) {
                            return strI;
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVarS3 = dVar.S3();
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVarS3).y(dVar.T3().n(dVar.f58732h), -1, strI, false, ((in.swiggy.android.commons.utils.contextservice.b) cVarS3).r(), dVar.f58733i);
                    case 1:
                        in.swiggy.android.tejas.feature.fyibanner.model.b bVar2 = dVar.f58729e;
                        String text = bVar2.a().n().getText();
                        TextStyle textStyle = bVar2.a().n().getTextStyle();
                        return d.R3(dVar, text, d.U3(textStyle != null ? textStyle.getTextColor() : null), null, 12);
                    case 2:
                        return Integer.valueOf(dVar.T3().n(g.dimen_16dp));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVarS4 = dVar.S3();
                        Lazy lazy = dVar.K;
                        int iIntValue = ((Number) lazy.getF87262a()).intValue();
                        int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
                        FreeDeliveryInfoData freeDeliveryInfoDataJ = dVar.f58729e.a().j();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVarS4, iIntValue, iIntValue2, freeDeliveryInfoDataJ != null ? freeDeliveryInfoDataJ.getImageId() : null, null, dVar.f58733i, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 4:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().h(), dVar.f58733i);
                    case 5:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().k(), dVar.f58733i);
                    default:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().l(), dVar.f58733i);
                }
            }
        });
        kotlin.properties.a.f87470a.getClass();
        this.f58735k = new kotlin.properties.b();
        this.f58736l = new kotlin.properties.b();
        this.f58737m = new kotlin.properties.b();
        this.n = new kotlin.properties.b();
        this.o = new kotlin.properties.b();
        this.p = new kotlin.properties.b();
        this.q = com.google.android.play.core.appupdate.b.v0(bVar.a().n().getText());
        final int i3 = 1;
        this.v = true;
        this.x = new kotlin.properties.b();
        this.y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.discovery.viewmodels.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        String strI = dVar.f58729e.a().i();
                        if (StringsKt.T(strI)) {
                            return strI;
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVarS3 = dVar.S3();
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVarS3).y(dVar.T3().n(dVar.f58732h), -1, strI, false, ((in.swiggy.android.commons.utils.contextservice.b) cVarS3).r(), dVar.f58733i);
                    case 1:
                        in.swiggy.android.tejas.feature.fyibanner.model.b bVar2 = dVar.f58729e;
                        String text = bVar2.a().n().getText();
                        TextStyle textStyle = bVar2.a().n().getTextStyle();
                        return d.R3(dVar, text, d.U3(textStyle != null ? textStyle.getTextColor() : null), null, 12);
                    case 2:
                        return Integer.valueOf(dVar.T3().n(g.dimen_16dp));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVarS4 = dVar.S3();
                        Lazy lazy = dVar.K;
                        int iIntValue = ((Number) lazy.getF87262a()).intValue();
                        int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
                        FreeDeliveryInfoData freeDeliveryInfoDataJ = dVar.f58729e.a().j();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVarS4, iIntValue, iIntValue2, freeDeliveryInfoDataJ != null ? freeDeliveryInfoDataJ.getImageId() : null, null, dVar.f58733i, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 4:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().h(), dVar.f58733i);
                    case 5:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().k(), dVar.f58733i);
                    default:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().l(), dVar.f58733i);
                }
            }
        });
        this.z = new ObservableField();
        this.A = new ObservableField();
        this.B = new ObservableField();
        this.C = new MutableLiveData(0);
        this.D = new Function1(this) { // from class: in.swiggy.android.mxn.feature.discovery.viewmodels.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i2;
                d dVar = this.b;
                Drawable drawable = (Drawable) obj;
                switch (i4) {
                    case 0:
                        drawable.getClass();
                        ObservableField observableField = dVar.A;
                        in.swiggy.android.tejas.feature.fyibanner.model.b bVar2 = dVar.f58729e;
                        String text = bVar2.a().m().getText();
                        TextStyle textStyle = bVar2.a().m().getTextStyle();
                        observableField.f(d.R3(dVar, text, d.U3(textStyle != null ? textStyle.getTextColor() : null), drawable, 4));
                        break;
                    default:
                        drawable.getClass();
                        in.swiggy.android.tejas.feature.fyibanner.model.b bVar3 = dVar.f58729e;
                        String text2 = bVar3.a().n().getText();
                        TextStyle textStyle2 = bVar3.a().n().getTextStyle();
                        in.swiggy.android.dls.span.e eVarR3 = d.R3(dVar, text2, d.U3(textStyle2 != null ? textStyle2.getTextColor() : null), null, 12);
                        eVarR3.i(" ");
                        eVarR3.i(" ");
                        drawable.setBounds(0, 0, dVar.T3().n(g.dimen_27dp), dVar.T3().n(g.dimen_10dp));
                        com.payu.otpparser.d.O(eVarR3, new f(drawable, 1), null, 6);
                        dVar.B.f(eVarR3);
                        break;
                }
                return Unit.f87273a;
            }
        };
        final int i4 = 2;
        this.K = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.discovery.viewmodels.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                d dVar = this.b;
                switch (i5) {
                    case 0:
                        String strI = dVar.f58729e.a().i();
                        if (StringsKt.T(strI)) {
                            return strI;
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVarS3 = dVar.S3();
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVarS3).y(dVar.T3().n(dVar.f58732h), -1, strI, false, ((in.swiggy.android.commons.utils.contextservice.b) cVarS3).r(), dVar.f58733i);
                    case 1:
                        in.swiggy.android.tejas.feature.fyibanner.model.b bVar2 = dVar.f58729e;
                        String text = bVar2.a().n().getText();
                        TextStyle textStyle = bVar2.a().n().getTextStyle();
                        return d.R3(dVar, text, d.U3(textStyle != null ? textStyle.getTextColor() : null), null, 12);
                    case 2:
                        return Integer.valueOf(dVar.T3().n(g.dimen_16dp));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVarS4 = dVar.S3();
                        Lazy lazy = dVar.K;
                        int iIntValue = ((Number) lazy.getF87262a()).intValue();
                        int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
                        FreeDeliveryInfoData freeDeliveryInfoDataJ = dVar.f58729e.a().j();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVarS4, iIntValue, iIntValue2, freeDeliveryInfoDataJ != null ? freeDeliveryInfoDataJ.getImageId() : null, null, dVar.f58733i, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 4:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().h(), dVar.f58733i);
                    case 5:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().k(), dVar.f58733i);
                    default:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().l(), dVar.f58733i);
                }
            }
        });
        final int i5 = 3;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.discovery.viewmodels.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                d dVar = this.b;
                switch (i6) {
                    case 0:
                        String strI = dVar.f58729e.a().i();
                        if (StringsKt.T(strI)) {
                            return strI;
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVarS3 = dVar.S3();
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVarS3).y(dVar.T3().n(dVar.f58732h), -1, strI, false, ((in.swiggy.android.commons.utils.contextservice.b) cVarS3).r(), dVar.f58733i);
                    case 1:
                        in.swiggy.android.tejas.feature.fyibanner.model.b bVar2 = dVar.f58729e;
                        String text = bVar2.a().n().getText();
                        TextStyle textStyle = bVar2.a().n().getTextStyle();
                        return d.R3(dVar, text, d.U3(textStyle != null ? textStyle.getTextColor() : null), null, 12);
                    case 2:
                        return Integer.valueOf(dVar.T3().n(g.dimen_16dp));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVarS4 = dVar.S3();
                        Lazy lazy = dVar.K;
                        int iIntValue = ((Number) lazy.getF87262a()).intValue();
                        int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
                        FreeDeliveryInfoData freeDeliveryInfoDataJ = dVar.f58729e.a().j();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVarS4, iIntValue, iIntValue2, freeDeliveryInfoDataJ != null ? freeDeliveryInfoDataJ.getImageId() : null, null, dVar.f58733i, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 4:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().h(), dVar.f58733i);
                    case 5:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().k(), dVar.f58733i);
                    default:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().l(), dVar.f58733i);
                }
            }
        });
        final int i6 = 4;
        this.M = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.discovery.viewmodels.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                d dVar = this.b;
                switch (i7) {
                    case 0:
                        String strI = dVar.f58729e.a().i();
                        if (StringsKt.T(strI)) {
                            return strI;
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVarS3 = dVar.S3();
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVarS3).y(dVar.T3().n(dVar.f58732h), -1, strI, false, ((in.swiggy.android.commons.utils.contextservice.b) cVarS3).r(), dVar.f58733i);
                    case 1:
                        in.swiggy.android.tejas.feature.fyibanner.model.b bVar2 = dVar.f58729e;
                        String text = bVar2.a().n().getText();
                        TextStyle textStyle = bVar2.a().n().getTextStyle();
                        return d.R3(dVar, text, d.U3(textStyle != null ? textStyle.getTextColor() : null), null, 12);
                    case 2:
                        return Integer.valueOf(dVar.T3().n(g.dimen_16dp));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVarS4 = dVar.S3();
                        Lazy lazy = dVar.K;
                        int iIntValue = ((Number) lazy.getF87262a()).intValue();
                        int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
                        FreeDeliveryInfoData freeDeliveryInfoDataJ = dVar.f58729e.a().j();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVarS4, iIntValue, iIntValue2, freeDeliveryInfoDataJ != null ? freeDeliveryInfoDataJ.getImageId() : null, null, dVar.f58733i, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 4:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().h(), dVar.f58733i);
                    case 5:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().k(), dVar.f58733i);
                    default:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().l(), dVar.f58733i);
                }
            }
        });
        final int i7 = 5;
        this.N = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.discovery.viewmodels.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                d dVar = this.b;
                switch (i8) {
                    case 0:
                        String strI = dVar.f58729e.a().i();
                        if (StringsKt.T(strI)) {
                            return strI;
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVarS3 = dVar.S3();
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVarS3).y(dVar.T3().n(dVar.f58732h), -1, strI, false, ((in.swiggy.android.commons.utils.contextservice.b) cVarS3).r(), dVar.f58733i);
                    case 1:
                        in.swiggy.android.tejas.feature.fyibanner.model.b bVar2 = dVar.f58729e;
                        String text = bVar2.a().n().getText();
                        TextStyle textStyle = bVar2.a().n().getTextStyle();
                        return d.R3(dVar, text, d.U3(textStyle != null ? textStyle.getTextColor() : null), null, 12);
                    case 2:
                        return Integer.valueOf(dVar.T3().n(g.dimen_16dp));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVarS4 = dVar.S3();
                        Lazy lazy = dVar.K;
                        int iIntValue = ((Number) lazy.getF87262a()).intValue();
                        int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
                        FreeDeliveryInfoData freeDeliveryInfoDataJ = dVar.f58729e.a().j();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVarS4, iIntValue, iIntValue2, freeDeliveryInfoDataJ != null ? freeDeliveryInfoDataJ.getImageId() : null, null, dVar.f58733i, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 4:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().h(), dVar.f58733i);
                    case 5:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().k(), dVar.f58733i);
                    default:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().l(), dVar.f58733i);
                }
            }
        });
        final int i8 = 6;
        this.O = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.feature.discovery.viewmodels.a
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                d dVar = this.b;
                switch (i9) {
                    case 0:
                        String strI = dVar.f58729e.a().i();
                        if (StringsKt.T(strI)) {
                            return strI;
                        }
                        in.swiggy.android.commons.utils.contextservice.c cVarS3 = dVar.S3();
                        return ((in.swiggy.android.commons.utils.contextservice.b) cVarS3).y(dVar.T3().n(dVar.f58732h), -1, strI, false, ((in.swiggy.android.commons.utils.contextservice.b) cVarS3).r(), dVar.f58733i);
                    case 1:
                        in.swiggy.android.tejas.feature.fyibanner.model.b bVar2 = dVar.f58729e;
                        String text = bVar2.a().n().getText();
                        TextStyle textStyle = bVar2.a().n().getTextStyle();
                        return d.R3(dVar, text, d.U3(textStyle != null ? textStyle.getTextColor() : null), null, 12);
                    case 2:
                        return Integer.valueOf(dVar.T3().n(g.dimen_16dp));
                    case 3:
                        in.swiggy.android.commons.utils.contextservice.c cVarS4 = dVar.S3();
                        Lazy lazy = dVar.K;
                        int iIntValue = ((Number) lazy.getF87262a()).intValue();
                        int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
                        FreeDeliveryInfoData freeDeliveryInfoDataJ = dVar.f58729e.a().j();
                        return in.swiggy.android.commons.utils.contextservice.c.f(cVarS4, iIntValue, iIntValue2, freeDeliveryInfoDataJ != null ? freeDeliveryInfoDataJ.getImageId() : null, null, dVar.f58733i, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
                    case 4:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().h(), dVar.f58733i);
                    case 5:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().k(), dVar.f58733i);
                    default:
                        return in.swiggy.android.commons.utils.contextservice.c.a(dVar.S3(), dVar.f58729e.a().l(), dVar.f58733i);
                }
            }
        });
        int i9 = h.blue_placeholder;
        Integer num = com.bumptech.glide.d.f14991h;
        this.P = num != null ? num.intValue() : i9;
        this.Q = new Function1(this) { // from class: in.swiggy.android.mxn.feature.discovery.viewmodels.b
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i10 = i3;
                d dVar = this.b;
                Drawable drawable = (Drawable) obj;
                switch (i10) {
                    case 0:
                        drawable.getClass();
                        ObservableField observableField = dVar.A;
                        in.swiggy.android.tejas.feature.fyibanner.model.b bVar2 = dVar.f58729e;
                        String text = bVar2.a().m().getText();
                        TextStyle textStyle = bVar2.a().m().getTextStyle();
                        observableField.f(d.R3(dVar, text, d.U3(textStyle != null ? textStyle.getTextColor() : null), drawable, 4));
                        break;
                    default:
                        drawable.getClass();
                        in.swiggy.android.tejas.feature.fyibanner.model.b bVar3 = dVar.f58729e;
                        String text2 = bVar3.a().n().getText();
                        TextStyle textStyle2 = bVar3.a().n().getTextStyle();
                        in.swiggy.android.dls.span.e eVarR3 = d.R3(dVar, text2, d.U3(textStyle2 != null ? textStyle2.getTextColor() : null), null, 12);
                        eVarR3.i(" ");
                        eVarR3.i(" ");
                        drawable.setBounds(0, 0, dVar.T3().n(g.dimen_27dp), dVar.T3().n(g.dimen_10dp));
                        com.payu.otpparser.d.O(eVarR3, new f(drawable, 1), null, 6);
                        dVar.B.f(eVarR3);
                        break;
                }
                return Unit.f87273a;
            }
        };
    }

    public static in.swiggy.android.dls.span.e R3(d dVar, String str, TextColor textColor, Drawable drawable, int i2) {
        boolean z = (i2 & 4) == 0;
        if ((i2 & 8) != 0) {
            drawable = null;
        }
        dVar.getClass();
        str.getClass();
        textColor.getClass();
        ArrayList arrayListC = in.swiggy.android.tejas.utils.g.c(in.swiggy.android.tejas.utils.g.INSTANCE, str, "<b>", "</b>");
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListC.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar = (in.swiggy.android.tejas.feature.listing.removefilter.model.h) next;
            if (hVar instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                in.swiggy.android.tejas.utils.g gVar = in.swiggy.android.tejas.utils.g.INSTANCE;
                String strA = ((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar).a();
                HighlightedTextType highlightedTextType = HighlightedTextType.Strikethrough;
                gVar.getClass();
                arrayList.addAll(in.swiggy.android.tejas.utils.g.b(strA, "<del>", "</del>", highlightedTextType));
            } else {
                arrayList.add(hVar);
            }
        }
        ArrayList<in.swiggy.android.tejas.feature.listing.removefilter.model.h> arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        it2.getClass();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            next2.getClass();
            in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar2 = (in.swiggy.android.tejas.feature.listing.removefilter.model.h) next2;
            if (hVar2 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                in.swiggy.android.tejas.utils.g gVar2 = in.swiggy.android.tejas.utils.g.INSTANCE;
                String strA2 = ((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar2).a();
                HighlightedTextType highlightedTextType2 = HighlightedTextType.Image;
                gVar2.getClass();
                arrayList2.addAll(in.swiggy.android.tejas.utils.g.b(strA2, "<img>", "</img>", highlightedTextType2));
            } else {
                arrayList2.add(hVar2);
            }
        }
        in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e();
        for (in.swiggy.android.tejas.feature.listing.removefilter.model.h hVar3 : arrayList2) {
            if (hVar3 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.e) {
                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.e) hVar3).a());
                eVar.g(in.swiggy.android.dls.textview.TextStyle.BODY2_REGULAR);
                if (z) {
                    eVar.b(textColor);
                } else {
                    eVar.b(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                }
            } else if (hVar3 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.a) {
                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.a) hVar3).a());
                eVar.g(in.swiggy.android.dls.textview.TextStyle.BODY2_BOLD);
                eVar.b(textColor);
            } else if (hVar3 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.g) {
                eVar.i(((in.swiggy.android.tejas.feature.listing.removefilter.model.g) hVar3).a());
                eVar.g(in.swiggy.android.dls.textview.TextStyle.BODY2_REGULAR);
                eVar.f();
                eVar.b(TextColor.TEXT_COLOR_LOW_EMPHASIS);
            } else if ((hVar3 instanceof in.swiggy.android.tejas.feature.listing.removefilter.model.c) && drawable != null) {
                float minimumWidth = drawable.getMinimumWidth() / drawable.getMinimumHeight();
                int iN = dVar.T3().n(dVar.f58732h);
                drawable.setBounds(0, 0, (int) (minimumWidth * iN), iN);
                eVar.d(new e(drawable), null, 33);
            }
        }
        return eVar;
    }

    public static TextColor U3(String str) {
        return (str == null || str.length() == 0) ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(str, "button_background_primary"), TextColor.TEXT_COLOR_HIGH_EMPHASIS);
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        cVar.getClass();
        AnalyticsData analyticsData = this.f58730f;
        cVar.f30022h = analyticsData != null ? analyticsData.getValue() : null;
        return cVar;
    }

    public final in.swiggy.android.commons.utils.contextservice.c S3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.F;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k T3() {
        in.swiggy.android.mvvm.services.k kVar = this.H;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final void V3() {
        CTA ctaE = this.f58729e.a().e();
        if (ctaE != null) {
            Function1 function1 = this.f58731g;
            if (function1 != null) {
                function1.invoke(ctaE);
            } else {
                in.swiggy.android.listingkit.interfaces.k kVar = this.J;
                if (kVar == null) {
                    Intrinsics.l("clickActionDelegate");
                    throw null;
                }
                in.swiggy.android.listingkit.interfaces.k.v(kVar, ctaE.getType(), ctaE.getLink(), null, 4);
            }
            super.onClick();
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String text;
        in.swiggy.android.tejas.feature.fyibanner.model.b bVar = this.f58729e;
        String text2 = bVar.a().n().getText();
        TextStyle textStyle = bVar.a().n().getTextStyle();
        this.z.f(R3(this, text2, U3(textStyle != null ? textStyle.getTextColor() : null), null, 12));
        String text3 = bVar.a().n().getText();
        TextStyle textStyle2 = bVar.a().n().getTextStyle();
        in.swiggy.android.dls.span.e eVarR3 = R3(this, text3, U3(textStyle2 != null ? textStyle2.getTextColor() : null), null, 12);
        ObservableField observableField = this.B;
        observableField.f(eVarR3);
        String text4 = bVar.a().m().getText();
        TextStyle textStyle3 = bVar.a().m().getTextStyle();
        in.swiggy.android.dls.span.e eVarR4 = R3(this, text4, U3(textStyle3 != null ? textStyle3.getTextColor() : null), null, 12);
        ObservableField observableField2 = this.A;
        observableField2.f(eVarR4);
        this.s = com.google.android.play.core.appupdate.b.v0(bVar.a().m().getText());
        int iF = in.swiggy.android.dlsutils.e.f(bVar.a().c(), "button_background_primary");
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        TextColor textColorG = in.swiggy.android.dlsutils.e.g(iF, textColor);
        textColorG.getClass();
        k[] kVarArr = R;
        this.f58735k.a(this, kVarArr[0], textColorG);
        boolean zD = bVar.a().d();
        k kVar = kVarArr[5];
        Boolean boolValueOf = Boolean.valueOf(zD);
        kotlin.properties.b bVar2 = this.p;
        bVar2.a(this, kVar, boolValueOf);
        int i2 = c.f58727a[bVar.a().b().ordinal()];
        if (i2 == 1) {
            this.t = false;
            this.r = com.google.android.play.core.appupdate.b.v0(bVar.a().n().getText());
        } else if (i2 == 2) {
            this.t = true;
            this.r = false;
        } else if (i2 == 3) {
            this.t = false;
            this.r = false;
        } else if (i2 == 4) {
            this.t = false;
            this.r = false;
            String str = (String) this.M.getF87262a();
            Application application = this.G;
            if (application == null) {
                Intrinsics.l("applicationContext");
                throw null;
            }
            com.facebook.appevents.ml.g.z(str, application, this.Q);
        } else if (i2 != 5) {
            this.t = false;
            this.r = false;
        } else {
            this.C.setValue(-1);
            this.t = false;
            this.r = false;
            this.v = false;
            String text5 = bVar.a().n().getText();
            TextStyle textStyle4 = bVar.a().n().getTextStyle();
            observableField.f(R3(this, text5, U3(textStyle4 != null ? textStyle4.getTextColor() : null), null, 8));
            String text6 = bVar.a().m().getText();
            TextStyle textStyle5 = bVar.a().m().getTextStyle();
            observableField2.f(R3(this, text6, U3(textStyle5 != null ? textStyle5.getTextColor() : null), null, 8));
            this.w = com.google.android.play.core.appupdate.b.v0(bVar.a().k());
            bVar2.a(this, kVarArr[5], Boolean.valueOf(!com.google.android.play.core.appupdate.b.v0(bVar.a().l())));
        }
        this.u = com.google.android.play.core.appupdate.b.v0(bVar.a().l());
        if (bVar.a().j() != null) {
            FreeDeliveryInfoData freeDeliveryInfoDataJ = bVar.a().j();
            TextColor textColorG2 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(freeDeliveryInfoDataJ != null ? freeDeliveryInfoDataJ.getColor() : null, "button_background_primary"), textColor);
            textColorG2.getClass();
            this.f58736l.a(this, kVarArr[1], textColorG2);
            FreeDeliveryInfoData freeDeliveryInfoDataJ2 = bVar.a().j();
            this.f58737m.a(this, kVarArr[2], Integer.valueOf(in.swiggy.android.instamart_widgets.di.b.V(freeDeliveryInfoDataJ2 != null ? freeDeliveryInfoDataJ2.getBgcolor() : null, Color.parseColor("#6541E4"))));
            FreeDeliveryInfoData freeDeliveryInfoDataJ3 = bVar.a().j();
            this.n.a(this, kVarArr[3], String.valueOf(freeDeliveryInfoDataJ3 != null ? Integer.valueOf(freeDeliveryInfoDataJ3.getCount()) : null));
            FreeDeliveryInfoData freeDeliveryInfoDataJ4 = bVar.a().j();
            if (freeDeliveryInfoDataJ4 == null || (text = freeDeliveryInfoDataJ4.getText()) == null) {
                text = "FREE!";
            }
            this.o.a(this, kVarArr[4], text);
            FreeDeliveryInfoData freeDeliveryInfoDataJ5 = bVar.a().j();
            TextColor textColorG3 = in.swiggy.android.dlsutils.e.g(in.swiggy.android.dlsutils.e.f(freeDeliveryInfoDataJ5 != null ? freeDeliveryInfoDataJ5.getColor() : null, "button_background_primary"), textColor);
            textColorG3.getClass();
            this.x.a(this, kVarArr[6], textColorG3);
        }
        in.swiggy.android.cappingsdk.b bVar3 = this.I;
        if (bVar3 == null) {
            Intrinsics.l("frequencyCappingHelper");
            throw null;
        }
        bVar3.c(CappingMode.VIEW, x());
        super.n();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.E;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f58730f;
    }

    @Override // in.swiggy.android.listingkit.interfaces.b
    public final boolean v() {
        this.f58728d.getClass();
        return false;
    }

    @Override // in.swiggy.android.listingkit.interfaces.q
    public final void v2(Object obj) {
    }

    @Override // in.swiggy.android.listingkit.interfaces.b
    public final in.swiggy.android.cappingsdk.a x() {
        String entityId;
        String entityType;
        in.swiggy.android.tejas.feature.fyibanner.model.b bVar = this.f58729e;
        FrequencyCappingInfo frequencyCappingInfoF = bVar.a().f();
        String str = "";
        if (frequencyCappingInfoF == null || (entityId = frequencyCappingInfoF.getEntityId()) == null) {
            entityId = "";
        }
        FrequencyCappingInfo frequencyCappingInfoF2 = bVar.a().f();
        if (frequencyCappingInfoF2 != null && (entityType = frequencyCappingInfoF2.getEntityType()) != null) {
            str = entityType;
        }
        FrequencyCappingInfo frequencyCappingInfoF3 = bVar.a().f();
        return new in.swiggy.android.cappingsdk.a(entityId, str, frequencyCappingInfoF3 != null ? frequencyCappingInfoF3.getFrequencyCapping() : null, false);
    }
}
