package in.swiggy.dls.do_component_kit.offerwidget.v1;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.camera.camera2.internal.m;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonsui.bindingadapters.g0;
import in.swiggy.android.commonsui.bindingadapters.h0;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.h;
import in.swiggy.android.dls.cardcontainer.k;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.cardcontainer.p;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.rig.compose.q0;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
import in.swiggy.dls.do_component_kit.databinding.v0;
import in.swiggy.dls.do_component_kit.offerwidget.model.f;
import in.swiggy.dls.do_component_kit.offerwidget.model.i;
import in.swiggy.dls.do_component_kit.offerwidget.model.j;
import in.swiggy.dls.do_component_kit.utils.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u000eJ\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lin/swiggy/dls/do_component_kit/offerwidget/v1/OfferPanelV1;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/dls/do_component_kit/offerwidget/model/e;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/do_component_kit/offerwidget/model/g;", "segment", "", "setSegment", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/g;)V", "setupTabs", "setupPager", "setupAddonOffers", "Lin/swiggy/dls/do_component_kit/offerwidget/model/j;", "addonOffer", "setAddonAutoScroller", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/j;)V", "setAddonTextIndicatorVisibility", "setupTabbedOffersPager", "getDataModel", "()Lin/swiggy/dls/do_component_kit/offerwidget/model/e;", "model", "setDataModel", "(Lin/swiggy/dls/do_component_kit/offerwidget/model/e;)V", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferPanelV1 extends LinearLayout {
    public static final /* synthetic */ int n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.dls.do_component_kit.offerwidget.model.e f83049a;
    public final LinearLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ViewPager2 f83050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CardContainer f83051d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ViewPager2 f83052e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConstraintLayout f83053f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DlsTextView f83054g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DlsTextView f83055h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h0 f83056i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public g0 f83057j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public g f83058k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DlsTextView f83059l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final OfferTabLayoutV1 f83060m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OfferPanelV1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, OfferPanelV1$binding$1.b);
        aVarO.getClass();
        v0 v0Var = (v0) aVarO;
        this.b = v0Var.f82678f;
        ViewPager2 viewPager2 = v0Var.f82680h;
        this.f83050c = viewPager2;
        this.f83051d = v0Var.f82679g;
        this.f83052e = v0Var.f82675c;
        this.f83053f = v0Var.b;
        this.f83054g = v0Var.f82677e;
        this.f83055h = v0Var.f82676d;
        this.f83059l = v0Var.f82681i;
        this.f83060m = v0Var.f82682j;
        setOrientation(1);
        viewPager2.setUserInputEnabled(false);
    }

    private final void setAddonAutoScroller(j addonOffer) {
        g gVar = this.f83058k;
        if (gVar != null) {
            gVar.a();
        }
        in.swiggy.dls.do_component_kit.view.recyclerview.a aVar = addonOffer.f83013g;
        if (aVar != null) {
            this.f83058k = new g(this.f83052e, aVar, false);
        }
    }

    private final void setAddonTextIndicatorVisibility(j addonOffer) {
        int size = addonOffer.f83011e.size();
        DlsTextView dlsTextView = this.f83055h;
        if (size == 1) {
            dlsTextView.setVisibility(8);
        } else {
            dlsTextView.setVisibility(0);
        }
    }

    private final void setSegment(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        this.f83059l.setText(segment.b);
        setupPager(segment);
        setupTabs(segment);
        segment.f82992j.invoke(segment.f82984a);
    }

    private final void setupAddonOffers(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        h0 h0Var = this.f83056i;
        ViewPager2 viewPager2 = this.f83052e;
        if (h0Var != null) {
            viewPager2.k(h0Var);
        }
        g0 g0Var = this.f83057j;
        if (g0Var != null) {
            viewPager2.k(g0Var);
        }
        j jVar = segment.f82990h;
        ConstraintLayout constraintLayout = this.f83053f;
        if (jVar != null) {
            ArrayList arrayList = jVar.f83011e;
            if (!arrayList.isEmpty()) {
                this.f83054g.setText(jVar.f83009c);
                setAddonTextIndicatorVisibility(jVar);
                viewPager2.setAdapter(new in.swiggy.android.dinersone.dineoutHalfCard.e(arrayList, new a(jVar, segment, 0), new in.swiggy.android.widget.grid.open.item.v4.compose.a(26)));
                h0 h0Var2 = new h0(this.f83055h, viewPager2);
                this.f83056i = h0Var2;
                this.f83057j = new g0(2, new a(jVar, segment, 1));
                viewPager2.f(h0Var2);
                g0 g0Var2 = this.f83057j;
                if (g0Var2 != null) {
                    viewPager2.f(g0Var2);
                }
                setAddonAutoScroller(jVar);
                constraintLayout.setVisibility(0);
                return;
            }
        }
        constraintLayout.setVisibility(8);
    }

    private final void setupPager(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        setupTabbedOffersPager(segment);
        setupAddonOffers(segment);
    }

    private final void setupTabbedOffersPager(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        p kVar;
        List list = segment.f82986d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((j) obj).f83011e.isEmpty()) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        DlsTextView dlsTextView = this.f83054g;
        CardContainer cardContainer = this.f83051d;
        if (zIsEmpty) {
            cardContainer.setVisibility(8);
            dlsTextView.setVisibility(8);
            return;
        }
        in.swiggy.android.dinersone.dineoutHalfCard.e eVar = new in.swiggy.android.dinersone.dineoutHalfCard.e(arrayList, new b(0), new in.swiggy.android.widget.grid.open.item.v4.compose.a(27));
        ViewPager2 viewPager2 = this.f83050c;
        viewPager2.setAdapter(eVar);
        Iterator it = segment.f82986d.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            j jVar = (j) it.next();
            in.swiggy.dls.do_component_kit.offerwidget.model.e eVar2 = this.f83049a;
            if (eVar2 != null && ((Boolean) eVar2.f82979h.invoke(jVar.b)).booleanValue()) {
                break;
            } else {
                i2++;
            }
        }
        viewPager2.post(new m(this, i2, 13));
        cardContainer.setVisibility(0);
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar3 = this.f83049a;
        if (eVar3 != null) {
            in.swiggy.dls.common_component_kit.model.b bVar = eVar3.f82976e;
            kVar = new k(bVar.f79611a, bVar.b);
        } else {
            kVar = l.b;
        }
        cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(kVar, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_corner_radius), h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56));
        dlsTextView.setVisibility(0);
    }

    private final void setupTabs(in.swiggy.dls.do_component_kit.offerwidget.model.g segment) {
        List list = segment.f82986d;
        CornerRadius cornerRadius = segment.f82989g;
        List<j> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        for (j jVar : list2) {
            arrayList.add(new in.swiggy.dls.do_component_kit.offerwidget.model.h(jVar.b, jVar.f83009c, (in.swiggy.dls.do_component_kit.offerwidget.model.k) null, (in.swiggy.android.dls.imageloading.e) null, (in.swiggy.android.dls.imageloading.e) null, (in.swiggy.android.dls.imageloading.e) null, 124));
        }
        Float f2 = cornerRadius.f79598a;
        Float fValueOf = f2 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f2.floatValue(), getContext())) : null;
        Float f3 = cornerRadius.b;
        Float fValueOf2 = f3 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f3.floatValue(), getContext())) : null;
        Float f4 = cornerRadius.f79599c;
        Float fValueOf3 = f4 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f4.floatValue(), getContext())) : null;
        Float f5 = cornerRadius.f79600d;
        CornerRadius cornerRadius2 = new CornerRadius(fValueOf, fValueOf2, fValueOf3, f5 != null ? Float.valueOf(androidx.compose.ui.contentcapture.b.c(f5.floatValue(), getContext())) : null);
        TextColor textColor = TextColor.COLOR_BACKGROUND_SECONDARY;
        q0 q0Var = new q0(12, this, segment);
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar = this.f83049a;
        this.f83060m.setDataModel(new i(arrayList, null, cornerRadius2, textColor, q0Var, eVar != null ? eVar.f82979h : null, false, null, 192));
    }

    public final void a(View view, in.swiggy.dls.common_component_kit.model.l lVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins((int) androidx.compose.ui.contentcapture.b.m(lVar.f79671a, getResources()), (int) androidx.compose.ui.contentcapture.b.m(lVar.b, getResources()), (int) androidx.compose.ui.contentcapture.b.m(lVar.f79672c, getResources()), (int) androidx.compose.ui.contentcapture.b.m(lVar.f79673d, getResources()));
        view.setLayoutParams(marginLayoutParams);
    }

    public void setDataModel(@NotNull in.swiggy.dls.do_component_kit.offerwidget.model.e model) {
        String str;
        int color;
        String str2;
        GradientDrawable.Orientation orientation;
        TextColor textColor;
        TextStyle textStyle;
        f fVar;
        f fVar2;
        f fVar3;
        in.swiggy.dls.common_component_kit.model.l lVar;
        in.swiggy.dls.common_component_kit.model.l lVar2;
        List list;
        List list2;
        model.getClass();
        this.f83049a = model;
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_stroke_width);
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar = this.f83049a;
        int color2 = 0;
        if (eVar == null || (list2 = eVar.b.f83278a) == null || (str = (String) CollectionsKt.W(0, list2)) == null) {
            str = "#E6EFEF";
        }
        try {
            color = Color.parseColor(str);
        } catch (Exception unused) {
            color = 0;
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar2 = this.f83049a;
        if (eVar2 == null || (list = eVar2.b.f83278a) == null || (str2 = (String) CollectionsKt.W(1, list)) == null) {
            str2 = "#F0FCF7";
        }
        try {
            color2 = Color.parseColor(str2);
        } catch (Exception unused2) {
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar3 = this.f83049a;
        int i2 = (((eVar3 != null ? eVar3.b.b : 270) % 360) + 360) % 360;
        if (i2 == 0) {
            orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        } else if (i2 == 45) {
            orientation = GradientDrawable.Orientation.BL_TR;
        } else if (i2 == 90) {
            orientation = GradientDrawable.Orientation.BOTTOM_TOP;
        } else if (i2 == 135) {
            orientation = GradientDrawable.Orientation.BR_TL;
        } else if (i2 == 180) {
            orientation = GradientDrawable.Orientation.RIGHT_LEFT;
        } else if (i2 == 225) {
            orientation = GradientDrawable.Orientation.TR_BL;
        } else if (i2 != 270) {
            orientation = i2 != 315 ? GradientDrawable.Orientation.LEFT_RIGHT : GradientDrawable.Orientation.TL_BR;
        } else {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        }
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, new int[]{color, color2});
        int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(in.swiggy.dls.do_component_kit.d.dls_ck_offer_panel_corner_radius);
        Context context = getContext();
        context.getClass();
        int color3 = kotlin.jvm.internal.m.s0(context) == ThemeColorMode.Light ? Color.parseColor("#0D02060C") : Color.parseColor("#0DFFFFFF");
        gradientDrawable.setCornerRadius(dimensionPixelSize2);
        gradientDrawable.setStroke(dimensionPixelSize, color3);
        this.b.setBackground(gradientDrawable);
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar4 = this.f83049a;
        if (eVar4 != null && (lVar2 = eVar4.f82974c) != null) {
            a(this, lVar2);
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar5 = this.f83049a;
        DlsTextView dlsTextView = this.f83059l;
        if (eVar5 != null && (fVar3 = eVar5.f82975d) != null && (lVar = fVar3.f82982a) != null) {
            a(dlsTextView, lVar);
        }
        in.swiggy.dls.do_component_kit.offerwidget.model.e eVar6 = this.f83049a;
        if (eVar6 == null || (fVar2 = eVar6.f82975d) == null || (textColor = fVar2.f82983c) == null) {
            textColor = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        }
        if (eVar6 == null || (fVar = eVar6.f82975d) == null || (textStyle = fVar.b) == null) {
            textStyle = TextStyle.BODY1_MEDIUM;
        }
        dlsTextView.setTextColor(textColor);
        dlsTextView.setTextStyle(textStyle);
        in.swiggy.dls.do_component_kit.offerwidget.model.g gVar = (in.swiggy.dls.do_component_kit.offerwidget.model.g) CollectionsKt.firstOrNull(model.f82973a);
        if (gVar != null) {
            setSegment(gVar);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.do_component_kit.offerwidget.model.e m445getDataModel() {
        return this.f83049a;
    }
}
