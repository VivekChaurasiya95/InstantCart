package com.swiggy.android.dw.renderer.view.ui.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.TypedValue;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.h3;
import androidx.navigation.p0;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.swiggy.android.dw.schema.model.v2.a1;
import com.swiggy.android.dw.schema.model.v2.k1;
import com.swiggy.android.dw.schema.properties.Typography;
import com.swiggy.android.dw.schema.properties.a2;
import com.swiggy.android.dw.schema.properties.e0;
import com.swiggy.android.dw.schema.properties.f6;
import com.swiggy.android.dw.schema.properties.i6;
import com.swiggy.android.dw.schema.properties.j2;
import com.swiggy.android.dw.schema.properties.v4;
import com.swiggy.android.dw.schema.properties.w1;
import com.swiggy.android.dw.schema.properties.z1;
import defpackage.w;
import in.swiggy.android.dls.textview.LegacySizeMultiplier;
import in.swiggy.android.dls.textview.LegacyTextStyleV2;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import kotlin.text.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends AppCompatTextView implements com.swiggy.android.dw.renderer.view.ui.behaviour.d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.h f25756h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c f25757i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f25758j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25759k;

    public j(com.swiggy.android.dw.renderer.view.h hVar) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = new com.swiggy.android.dw.renderer.view.ui.behaviour.c(hVar);
        super(hVar.f25691a);
        this.f25756h = hVar;
        this.f25757i = cVar;
        this.f25758j = true;
    }

    private final void setAdditionalOptions(a1 a1Var) {
        String str;
        String str2;
        Typography typography = a1Var.n;
        List list = a1Var.o;
        boolean z = false;
        if (x.x(typography.toString(), "V2_", false)) {
            setV2Properties(a1Var);
        } else {
            setV1Properties(a1Var);
        }
        setCommonTextProperties(a1Var);
        if (!list.isEmpty()) {
            com.swiggy.android.dw.renderer.view.h viewContext = getViewContext();
            h3 h3Var = new h3(this, viewContext);
            AtomicInteger atomicInteger = (AtomicInteger) h3Var.f714g;
            ArrayList arrayList = (ArrayList) h3Var.f712e;
            ArrayList arrayList2 = (ArrayList) h3Var.f711d;
            String strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var.f25993d);
            if (strM != null) {
                list.getClass();
                Iterator it = list.iterator();
                while (true) {
                    str = "</";
                    str2 = ">";
                    if (!it.hasNext()) {
                        break;
                    }
                    i6 i6Var = (i6) it.next();
                    boolean z2 = i6Var.f26186c;
                    String str3 = i6Var.f26185a;
                    if (!z2) {
                        String strD = w.D("<", str3, ">");
                        strM = x.t(strM, strD, w.m(strD, " ", w.D("</", str3, ">")), false);
                    }
                }
                ArrayList<com.swiggy.android.dw.renderer.view.utils.e> arrayList3 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    i6 i6Var2 = (i6) it2.next();
                    String strD2 = w.D("<", i6Var2.f26185a, str2);
                    it2 = it2;
                    str2 = str2;
                    int iR = StringsKt.R(strM, strD2, z ? 1 : 0, z, 6);
                    if (iR != -1) {
                        int length = strD2.length() + iR;
                        String strT = x.t(strD2, "<", str, z);
                        String str4 = str;
                        int iR2 = StringsKt.R(strM, strT, z ? 1 : 0, z, 6);
                        int length2 = strT.length() + iR2;
                        strM = StringsKt.Y(StringsKt.Y(strM, iR, length).toString(), iR2 - strD2.length(), length2 - strD2.length()).toString();
                        for (com.swiggy.android.dw.renderer.view.utils.e eVar : arrayList3) {
                            String str5 = strT;
                            int i2 = eVar.f25825a;
                            if (i2 >= iR) {
                                if (iR > i2 || i2 >= length2) {
                                    eVar.f25825a = i2 - (str5.length() + strD2.length());
                                } else {
                                    eVar.f25825a = i2 - strD2.length();
                                }
                            }
                            int i3 = eVar.b;
                            if (i3 > iR) {
                                if (iR > i3 || i3 >= length2) {
                                    eVar.b = i3 - (str5.length() + strD2.length());
                                } else {
                                    eVar.b = i3 - strD2.length();
                                }
                            }
                            strT = str5;
                        }
                        arrayList3.add(new com.swiggy.android.dw.renderer.view.utils.e(iR, (length2 - strD2.length()) - strT.length(), i6Var2.b));
                        z = false;
                        str = str4;
                    }
                }
                strM.getClass();
                h3Var.f710c = strM;
                arrayList2.clear();
                arrayList.clear();
                ((ArrayList) h3Var.f713f).clear();
                atomicInteger.set(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM);
                List listN0 = CollectionsKt.n0(CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(18), arrayList3));
                ArrayList<com.swiggy.android.dw.renderer.view.utils.e> arrayList4 = new ArrayList();
                for (Object obj : listN0) {
                    if (((com.swiggy.android.dw.renderer.view.utils.e) obj).f25826c instanceof z1) {
                        arrayList4.add(obj);
                    }
                }
                ArrayList<com.swiggy.android.dw.renderer.view.utils.e> arrayList5 = new ArrayList();
                for (Object obj2 : listN0) {
                    if (((com.swiggy.android.dw.renderer.view.utils.e) obj2).f25826c instanceof w1) {
                        arrayList5.add(obj2);
                    }
                }
                arrayList2.addAll(arrayList4);
                arrayList.addAll(arrayList5);
                for (com.swiggy.android.dw.renderer.view.utils.e eVar2 : arrayList4) {
                    a2 a2Var = eVar2.f25826c;
                    if (a2Var instanceof z1) {
                        h3Var.b(spannableStringBuilder, eVar2.f25825a, eVar2.b, ((z1) a2Var).b);
                    }
                }
                for (com.swiggy.android.dw.renderer.view.utils.e eVar3 : arrayList5) {
                    a2 a2Var2 = eVar3.f25826c;
                    if (a2Var2 instanceof w1) {
                        spannableStringBuilder.setSpan(in.swiggy.android.widget.griddishfirst.view.di.a.j(((w1) a2Var2).b), eVar3.f25825a, eVar3.b, 33);
                    }
                }
                ((j) h3Var.f709a).setText(spannableStringBuilder);
                if (!arrayList5.isEmpty()) {
                    atomicInteger.set(arrayList5.size());
                    for (com.swiggy.android.dw.renderer.view.utils.e eVar4 : arrayList5) {
                        a2 a2Var3 = eVar4.f25826c;
                        if (a2Var3 instanceof w1) {
                            j2 j2Var = ((w1) a2Var3).b;
                            String strA = viewContext.a(j2Var.f26193a, -1, (int) j2Var.b);
                            p0 p0Var = new p0(3, h3Var, eVar4);
                            strA.getClass();
                            io.ktor.client.plugins.api.c cVar = viewContext.f25693d;
                            cVar.getClass();
                            Context context = ((in.swiggy.android.commonsui.utils.dls.i) cVar.f85983c).b;
                            in.swiggy.android.commonsui.glide.e eVar5 = (in.swiggy.android.commonsui.glide.e) com.bumptech.glide.c.d(context.getApplicationContext());
                            eVar5.getClass();
                            in.swiggy.android.commonsui.glide.d dVarF0 = eVar5.B(strA).p0(new com.bumptech.glide.load.engine.d((BucketKey$BucketKeyValue) cVar.f85984d)).f0(new in.swiggy.android.commonsui.glide.g(context, true));
                            dVarF0.Q(new in.swiggy.android.commonsui.utils.dls.d(0, p0Var), null, dVarF0, com.bumptech.glide.util.f.f15609a);
                        }
                    }
                }
            }
        }
        setGravity(in.swiggy.android.widget.grid.meals.view.di.a.m(a1Var.f25998i));
        Map map = a1Var.p;
        v4.Companion.getClass();
        f6 f6Var = (f6) map.get(new v4(0));
        com.swiggy.android.dw.renderer.view.h viewContext2 = getViewContext();
        k1 k1Var = a1Var.f25992c;
        float f2 = k1Var.f26051a;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        setTranslationX(viewContext2.c() * (f2 + (f6Var != null ? f6Var.f26162a : 0.0f)));
        com.swiggy.android.dw.renderer.view.h viewContext3 = getViewContext();
        float f4 = k1Var.b;
        if (f6Var != null) {
            f3 = f6Var.b;
        }
        setTranslationY(viewContext3.c() * (f4 + f3));
    }

    private final void setCommonTextProperties(a1 a1Var) {
        setTextColor(in.swiggy.android.widget.grid.rxcards.view.di.b.V(in.swiggy.android.widget.rxcards.viewmodels.rdg.h.p(a1Var.f25994e)));
        float f2 = a1Var.f25995f;
        if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            setTextSize(1, f2);
        }
        Integer num = a1Var.f25996g;
        setMaxLines(num != null ? num.intValue() : Integer.MAX_VALUE);
        Integer num2 = a1Var.f25997h;
        int iIntValue = num2 != null ? num2.intValue() : 0;
        int maxLines = getMaxLines();
        if (iIntValue > maxLines) {
            iIntValue = maxLines;
        }
        setMinLines(iIntValue);
        setUnderlined(a1Var.f26000k);
        setAllCaps(a1Var.f26002m);
        setEllipsize(a1Var.f26001l ? TextUtils.TruncateAt.END : null);
        setPaintFlags(a1Var.f25999j ? getPaintFlags() | 16 : getPaintFlags() & (-17));
    }

    private final void setTextStyleV1(TextStyle textStyle) {
        Resources.Theme theme = getContext().getTheme();
        theme.getClass();
        setTextAppearance(kotlin.jvm.internal.m.O(theme, textStyle.getStyleAttr()));
    }

    private final void setUnderlined(boolean z) {
        setPaintFlags(z ? getPaintFlags() | 8 : getPaintFlags() & (-9));
    }

    private final void setV1Properties(a1 a1Var) {
        k1 k1Var = a1Var.f25992c;
        Typography typography = a1Var.n;
        List list = k1Var.r;
        e0.Companion.getClass();
        this.f25758j = !list.contains(new e0(1000));
        String strM = in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var.f25993d);
        CharSequence charSequence = strM;
        if (this.f25758j) {
            com.swiggy.android.dw.renderer.view.utils.g gVarZ = in.swiggy.android.widget.list.expandable.cta.di.a.z(typography);
            Float f2 = gVarZ.f25829c;
            if (f2 != null) {
                setLetterSpacing(f2.floatValue());
            }
            setIncludeFontPadding(false);
            setLineSpacing(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f);
            if (strM != null) {
                com.swiggy.android.dw.renderer.view.utils.d dVar = new com.swiggy.android.dw.renderer.view.utils.d(getViewContext(), gVarZ);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(strM);
                spannableStringBuilder.setSpan(dVar, 0, strM.length(), 33);
                charSequence = spannableStringBuilder;
            } else {
                charSequence = null;
            }
        }
        setText(charSequence);
        setTextStyleV1(in.swiggy.android.swiggylynx.utils.f.U(typography));
    }

    private final void setV2Properties(a1 a1Var) {
        int baseSize;
        float textSize;
        k1 k1Var = a1Var.f25992c;
        float f2 = a1Var.f25995f;
        Typography typography = a1Var.n;
        List list = k1Var.r;
        e0.Companion.getClass();
        this.f25759k = list.contains(new e0(1002));
        setText(in.swiggy.android.widget.rxcards.viewmodels.rdg.h.m(a1Var.f25993d));
        if (!this.f25759k) {
            TextStyleV2 textStyleV2V = in.swiggy.android.swiggylynx.utils.f.V(typography);
            textStyleV2V.getClass();
            LegacyTextStyleV2 legacyTextStyleV2A0 = in.swiggy.android.commons.utils.c.a0(textStyleV2V);
            double multiplier = legacyTextStyleV2A0.getMultiplier().getMultiplier();
            Resources.Theme theme = getContext().getTheme();
            theme.getClass();
            setTextAppearance(kotlin.jvm.internal.m.O(theme, legacyTextStyleV2A0.getFontStyleAttr()));
            if (getResources().getConfiguration().smallestScreenWidthDp > getResources().getInteger(in.swiggy.android.dls.l.device_medium_width)) {
                baseSize = LegacySizeMultiplier.LARGE_MOBILE_MULTIPLIER.getBaseSize();
            } else {
                baseSize = getResources().getConfiguration().smallestScreenWidthDp > getResources().getInteger(in.swiggy.android.dls.l.device_small_width) ? LegacySizeMultiplier.MEDIUM_MOBILE_MULTIPLIER.getBaseSize() : LegacySizeMultiplier.SMALL_MOBILE_MULTIPLIER.getBaseSize();
            }
            double d2 = ((double) baseSize) * multiplier;
            float fApplyDimension = TypedValue.applyDimension(1, (float) (((double) legacyTextStyleV2A0.getLineHeightMultiplier()) * d2), getContext().getResources().getDisplayMetrics());
            setTextSize(1, (float) d2);
            if (Build.VERSION.SDK_INT >= 28) {
                setLineHeight(kotlin.math.c.b(fApplyDimension));
            }
            setLetterSpacing(((float) multiplier) / (legacyTextStyleV2A0.getCharacterSpacing() * baseSize));
            return;
        }
        setIncludeFontPadding(false);
        TextStyleV2 textStyleV2V2 = in.swiggy.android.swiggylynx.utils.f.V(typography);
        androidx.work.impl.utils.a.m(this, textStyleV2V2);
        float textSize2 = getTextSize();
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            setTextSize(1, f2);
        }
        if (getTextSize() / getContext().getResources().getDisplayMetrics().density < 16.0f) {
            getPaint().setSubpixelText(false);
            getPaint().setAntiAlias(true);
            getPaint().setLinearText(true);
        }
        Context context = getContext();
        context.getClass();
        Resources resources = getResources();
        resources.getClass();
        int iD = androidx.work.impl.utils.a.d(textStyleV2V2, context, resources);
        if (f2 != in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && textSize2 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            textSize = (getTextSize() * iD) / textSize2;
        } else {
            textSize = iD;
        }
        float f4 = textSize - (getPaint().getFontMetricsInt().descent - getPaint().getFontMetricsInt().ascent);
        if (f4 >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
            f3 = f4;
        }
        setLineSpacing(f3, 1.0f);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.f25757i;
        cVar.i(canvas, this);
        super.dispatchDraw(canvas);
        cVar.g(canvas, this);
    }

    @NotNull
    public final com.swiggy.android.dw.renderer.view.ui.behaviour.c getBehaviour() {
        return this.f25757i;
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public a1 getDataModel() {
        return (a1) this.f25757i.b;
    }

    @NotNull
    public com.swiggy.android.dw.renderer.view.h getViewContext() {
        return this.f25756h;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f25757i.f();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f25757i.l();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        canvas.getClass();
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.f25757i;
        cVar.j(canvas, this);
        super.onDraw(canvas);
        cVar.h(canvas, this);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i2, int i3) {
        com.swiggy.android.dw.renderer.view.ui.behaviour.c cVar = this.f25757i;
        super.onMeasure(cVar.b(i2, i3), cVar.a(i2, i3));
    }

    public final void q(j jVar, a1 a1Var, com.swiggy.android.dw.schema.model.v2.w wVar) {
        a1Var.getClass();
        this.f25757i.m(jVar, a1Var, wVar);
        setAdditionalOptions(a1Var);
    }

    @Override // com.swiggy.android.dw.renderer.view.ui.behaviour.d
    public void setDebugMode(boolean z) {
        this.f25757i.p = z;
    }
}
