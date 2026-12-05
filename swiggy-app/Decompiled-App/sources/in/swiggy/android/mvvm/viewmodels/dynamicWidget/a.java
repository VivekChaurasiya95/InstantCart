package in.swiggy.android.mvvm.viewmodels.dynamicWidget;

import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.cappingsdk.b;
import in.swiggy.android.cappingsdk.f;
import in.swiggy.android.commonapp.navigator.e;
import in.swiggy.android.commons.utils.contextservice.c;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.fragments.p004dynamicwidget.j;
import in.swiggy.android.instamart_widgets.pdp.infocard.d;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import in.swiggy.android.tejas.commons.feature.listing.cta.model.CtaMetaInfo;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.reminderWidgetV2.models.PaddingInfo;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpPeriodicFrequencyCap;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import kotlin.jvm.internal.t;
import kotlin.reflect.k;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.v0;
import kotlinx.serialization.internal.z1;
import kotlinx.serialization.json.r;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {
    public static final /* synthetic */ k[] J = {new MutablePropertyReference1Impl(a.class, "frequencyCapping", "getFrequencyCapping()Lin/swiggy/android/tejas/commons/feature/home/model/FrequencyCapping;", 0), com.google.android.gms.internal.mlkit_genai_prompt.a.j(q.f87457a, a.class, "dynamicDataV2", "getDynamicDataV2()Ljava/util/List;", 0), new MutablePropertyReference1Impl(a.class, "entityId", "getEntityId()Ljava/lang/String;", 0), new MutablePropertyReference1Impl(a.class, "entityType", "getEntityType()Ljava/lang/String;", 0)};
    public final ObservableField A;
    public final ObservableField B;
    public final ObservableInt C;
    public final ObservableFloat D;
    public final ObservableFloat E;
    public final ObservableFloat F;
    public final ObservableBoolean G;
    public final ObservableField H;
    public final Lazy I;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableField f58095d = new ObservableField();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableField f58096e = new ObservableField();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ObservableBoolean f58097f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ObservableInt f58098g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f58099h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableField f58100i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ObservableField f58101j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ObservableField f58102k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ObservableField f58103l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ObservableField f58104m;
    public final ObservableField n;
    public DynamicWidgetFragment o;
    public in.swiggy.android.mvvm.services.k p;
    public in.swiggy.android.fragments.p004dynamicwidget.k q;
    public b r;
    public c s;
    public Drawable t;
    public final e u;
    public final e v;
    public final e w;
    public final e x;
    public final ObservableField y;
    public final ObservableField z;

    public a() {
        Boolean bool = Boolean.FALSE;
        this.f58097f = new ObservableBoolean(false);
        this.f58098g = new ObservableInt(-1);
        this.f58099h = 1;
        this.f58100i = new ObservableField();
        this.f58101j = new ObservableField(0);
        this.f58102k = new ObservableField(0);
        this.f58103l = new ObservableField("");
        this.f58104m = new ObservableField("");
        this.n = new ObservableField(bool);
        int i2 = 28;
        this.u = new e(i2);
        this.v = new e(i2);
        this.w = new e(i2);
        this.x = new e(i2);
        this.y = new ObservableField("");
        this.z = new ObservableField("");
        this.A = new ObservableField(-16777216);
        this.B = new ObservableField(in.swiggy.android.dlsutils.e.c("color_primary_one_blck", "text_color_high_emphasis"));
        this.C = new ObservableInt(0);
        this.D = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.E = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.F = new ObservableFloat(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        this.G = new ObservableBoolean(false);
        this.H = new ObservableField("");
        this.I = LazyKt.lazy(new d(this, 26));
    }

    public final ObservableField R3() {
        return this.H;
    }

    public final ObservableField S3() {
        return this.n;
    }

    public final c T3() {
        c cVar = this.s;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.widget.multisizemxn.item.d U3() {
        return (in.swiggy.android.widget.multisizemxn.item.d) this.I.getF87262a();
    }

    public final j V3() {
        DynamicWidgetFragment dynamicWidgetFragment = this.o;
        if (dynamicWidgetFragment != null) {
            return dynamicWidgetFragment;
        }
        Intrinsics.l("dynamicWidgetCallback");
        throw null;
    }

    public final ObservableBoolean W3() {
        return this.G;
    }

    public final ObservableField X3() {
        return this.f58096e;
    }

    public final ObservableField Y3() {
        return this.f58104m;
    }

    public final ObservableField Z3() {
        return this.f58103l;
    }

    public final ObservableInt a4() {
        return this.f58098g;
    }

    public final ObservableField b4() {
        return this.f58095d;
    }

    public final void c4(String str, Long l2, PopUpPeriodicFrequencyCap popUpPeriodicFrequencyCap) {
        str.getClass();
        in.swiggy.android.fragments.p004dynamicwidget.k kVar = this.q;
        if (kVar == null) {
            Intrinsics.l("dynamicWidgetDataManger");
            throw null;
        }
        if (popUpPeriodicFrequencyCap != null) {
            f fVar = kVar.f51424d;
            long jLongValue = l2 != null ? l2.longValue() : System.currentTimeMillis();
            LinkedHashMap linkedHashMap = fVar.b;
            fVar.b();
            in.swiggy.android.cappingsdk.e eVar = (in.swiggy.android.cappingsdk.e) linkedHashMap.get(str);
            if (eVar == null) {
                eVar = new in.swiggy.android.cappingsdk.e();
                eVar.f30924a = 0L;
                eVar.b = 0;
            }
            eVar.f30924a = jLongValue;
            eVar.b++;
            linkedHashMap.put(str, eVar);
            SharedPreferences sharedPreferences = fVar.f30925a;
            r rVar = fVar.f30926c;
            com.facebook.appevents.j.V(t.f87459a);
            com.facebook.appevents.internal.e.P(sharedPreferences, "pop_up_widget_frequency_details", rVar.d(com.facebook.appevents.j.d(z1.f88597a, in.swiggy.android.cappingsdk.e.Companion.serializer()), linkedHashMap));
            return;
        }
        if (com.google.android.play.core.appupdate.b.v0(str)) {
            SharedPreferences sharedPreferences2 = kVar.f51422a;
            com.facebook.appevents.internal.e.P(sharedPreferences2, str, Integer.valueOf(Integer.valueOf(sharedPreferences2.getInt(str, 0)).intValue() + 1));
            in.swiggy.android.feature.crosspollination.a aVar = kVar.f51423c;
            long jLongValue2 = l2 != null ? l2.longValue() : System.currentTimeMillis();
            LinkedHashMap linkedHashMap2 = aVar.b;
            if (StringsKt.K(str, "cross-pollination", true)) {
                aVar.a();
                linkedHashMap2.put(str, Long.valueOf(jLongValue2));
                aVar.f48278c.add(str);
                SharedPreferences sharedPreferences3 = aVar.f48277a;
                r rVar2 = aVar.f48279d;
                com.facebook.appevents.j.V(t.f87459a);
                z1 z1Var = z1.f88597a;
                o.f87455a.getClass();
                com.facebook.appevents.internal.e.P(sharedPreferences3, "home_page_takeover_last_shown_details", rVar2.d(com.facebook.appevents.j.d(z1Var, v0.f88578a), linkedHashMap2));
            }
        }
    }

    public final void d4(CTA cta) {
        String text;
        CtaMetaInfo meta;
        int color;
        if (cta == null || (text = cta.getText()) == null) {
            text = "";
        }
        this.z.f(text);
        if (cta == null || (meta = cta.getMeta()) == null) {
            return;
        }
        Float aspectRatio = meta.getAspectRatio();
        if (aspectRatio != null) {
            float fFloatValue = aspectRatio.floatValue();
            PaddingInfo paddingInfo = meta.getPaddingInfo();
            Float start = paddingInfo != null ? paddingInfo.getStart() : null;
            PaddingInfo paddingInfo2 = meta.getPaddingInfo();
            Float end = paddingInfo2 != null ? paddingInfo2.getEnd() : null;
            String ctaImage = meta.getCtaImage();
            String str = ctaImage != null ? ctaImage : "";
            float fD = ((in.swiggy.android.commons.utils.contextservice.b) T3()).b.d();
            float fFloatValue2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            float fFloatValue3 = fD - (start != null ? start.floatValue() : 0.0f);
            if (end != null) {
                fFloatValue2 = end.floatValue();
            }
            float f2 = fFloatValue3 - fFloatValue2;
            int i2 = (int) (fFloatValue * f2);
            this.C.f(i2);
            this.y.f(c.g(T3(), i2, (int) f2, str, false));
        }
        PaddingInfo paddingInfo3 = meta.getPaddingInfo();
        if (paddingInfo3 != null) {
            Float start2 = paddingInfo3.getStart();
            if (start2 != null) {
                this.D.f(com.google.android.play.core.appupdate.b.Q(start2.floatValue(), ((in.swiggy.android.commons.utils.contextservice.b) T3()).f31949a));
            }
            Float end2 = paddingInfo3.getEnd();
            if (end2 != null) {
                this.E.f(com.google.android.play.core.appupdate.b.Q(end2.floatValue(), ((in.swiggy.android.commons.utils.contextservice.b) T3()).f31949a));
            }
            Float bottom = paddingInfo3.getBottom();
            if (bottom != null) {
                this.F.f(com.google.android.play.core.appupdate.b.Q(bottom.floatValue(), ((in.swiggy.android.commons.utils.contextservice.b) T3()).f31949a));
            }
        }
        String ctaTextColor = meta.getCtaTextColor();
        if (ctaTextColor != null) {
            Pattern patternCompile = Pattern.compile("^#(?:[0-9a-fA-F]{2}){0,1}(?:[0-9a-fA-F]{3}){1,2}$");
            boolean z = patternCompile.matcher(ctaTextColor).matches() || patternCompile.matcher(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX.concat(ctaTextColor)).matches();
            ObservableBoolean observableBoolean = this.f58097f;
            if (!z) {
                observableBoolean.f(false);
                this.B.f(in.swiggy.android.dlsutils.e.c(ctaTextColor, "text_color_high_emphasis"));
            } else {
                observableBoolean.f(true);
                try {
                    color = Color.parseColor(ctaTextColor);
                } catch (Exception unused) {
                    color = -16777216;
                }
                this.A.f(Integer.valueOf(color));
            }
        }
    }

    public final ObservableField e4() {
        return this.f58100i;
    }

    public final void f4() {
        CharSequence charSequence = (CharSequence) this.y.b;
        if ((charSequence == null || charSequence.length() == 0) && !this.G.b) {
            ((DynamicWidgetFragment) V3()).Q1();
            h4(CappingMode.CLICK);
        }
    }

    public final void g4(DynamicWidgetFragment dynamicWidgetFragment) {
        this.o = dynamicWidgetFragment;
    }

    public final void h4(CappingMode cappingMode) {
        cappingMode.getClass();
        k[] kVarArr = J;
        k kVar = kVarArr[2];
        e eVar = this.w;
        if (((String) eVar.getValue(this, kVar)) != null) {
            b bVar = this.r;
            if (bVar == null) {
                Intrinsics.l("frequencyCappingHelper");
                throw null;
            }
            String str = (String) eVar.getValue(this, kVarArr[2]);
            if (str == null) {
                str = "";
            }
            String str2 = (String) this.x.getValue(this, kVarArr[3]);
            bVar.c(cappingMode, new in.swiggy.android.cappingsdk.a(str, str2 != null ? str2 : "", (FrequencyCapping) this.u.getValue(this, kVarArr[0]), true));
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        Drawable drawableF;
        if (Intrinsics.e(this.n.b, Boolean.TRUE)) {
            drawableF = new ColorDrawable(0);
        } else {
            in.swiggy.android.mvvm.services.k kVar = this.p;
            if (kVar == null) {
                Intrinsics.l("resourceService");
                throw null;
            }
            drawableF = kVar.f(com.bumptech.glide.d.Q());
        }
        drawableF.getClass();
        this.t = drawableF;
        h4(CappingMode.VIEW);
    }
}
