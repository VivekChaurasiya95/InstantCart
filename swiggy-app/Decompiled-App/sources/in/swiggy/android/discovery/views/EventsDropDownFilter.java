package in.swiggy.android.discovery.views;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.transition.Slide;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.PopupWindow;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.e;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.h;
import androidx.databinding.z;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.exoplayer2.ui.b0;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.AbstractC0233r;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.commonsui.ui.view.f;
import in.swiggy.android.commonsui.ui.view.quickfilter.b;
import in.swiggy.android.composer.common.m;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mxn.databinding.g2;
import in.swiggy.android.mxn.databinding.k;
import in.swiggy.android.mxn.l;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.listing.grid.model.CornerRadius;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.d;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.c;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0015\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\r2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001d¨\u0006\u001f"}, d2 = {"Lin/swiggy/android/discovery/views/EventsDropDownFilter;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/dinersone/dataModels/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/dinersone/dataModels/a;", "model", "", "setDataModel", "(Lin/swiggy/android/dinersone/dataModels/a;)V", "setDataModel2", "", EntityTileTextContainer.TITLE, "setTitle", "(Ljava/lang/String;)V", "count1", "setFilterDropDownCountText", "", "getPopupHeight", "()I", "getExtraHeightToBeAdded", "Landroid/transition/Slide;", "getSlideDownAnimation", "()Landroid/transition/Slide;", "getSlideUpExitAnimation", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EventsDropDownFilter extends ConstraintLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43328f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f43329a;
    public PopupWindow b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.dinersone.dataModels.a f43330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f43331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f43332e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EventsDropDownFilter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f43329a = "";
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i2 = k.z;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        k kVar = (k) z.s(layoutInflaterFrom, l.events_dropdown_filter, this, true, null);
        kVar.getClass();
        this.f43332e = kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int getExtraHeightToBeAdded() {
        String strN;
        ArrayList arrayList;
        d dVar;
        Facet facetA;
        ArrayList arrayList2;
        in.swiggy.android.dinersone.dataModels.a aVar = this.f43330c;
        int size = (aVar == null || (arrayList2 = aVar.f41534c) == null) ? 0 : arrayList2.size();
        Context context = getContext();
        context.getClass();
        DlsTextView dlsTextView = new DlsTextView(context, null, 2, 0 == true ? 1 : 0);
        e eVar = new e(-2, -2);
        dlsTextView.setGravity(17);
        dlsTextView.setLayoutParams(eVar);
        dlsTextView.setTextStyleV2(TextStyleV2.HEADER_H3_BIGGER);
        dlsTextView.setMaxWidth(dlsTextView.getResources().getDimensionPixelSize(g.dimen_158dp));
        dlsTextView.setEllipsize(TextUtils.TruncateAt.END);
        dlsTextView.setMaxLines(2);
        dlsTextView.setAllCaps(true);
        if (size < 7) {
            return 0;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 7; i3++) {
            in.swiggy.android.dinersone.dataModels.a aVar2 = this.f43330c;
            if (aVar2 == null || (arrayList = aVar2.f41534c) == null || (dVar = (d) CollectionsKt.W(i3, arrayList)) == null || (facetA = dVar.a()) == null || (strN = facetA.getTitle()) == null) {
                strN = "";
            }
            dlsTextView.setText(strN);
            dlsTextView.measure(View.MeasureSpec.makeMeasureSpec(dlsTextView.getMaxWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
            dlsTextView.layout(0, 0, dlsTextView.getMeasuredWidth(), dlsTextView.getMeasuredHeight());
            if (dlsTextView.getLineCount() > 1) {
                i2 += 22;
            }
        }
        return i2;
    }

    private final int getPopupHeight() {
        ArrayList arrayList;
        in.swiggy.android.dinersone.dataModels.a aVar = this.f43330c;
        float fJ = in.swiggy.android.menupage.fragment.g.j(((aVar == null || (arrayList = aVar.f41534c) == null) ? 0 : arrayList.size()) * 100.0f, getContext());
        float fK = in.swiggy.android.menupage.fragment.g.k(getContext(), getExtraHeightToBeAdded() + 354);
        if (fJ > fK) {
            return (int) fK;
        }
        return -2;
    }

    private final Slide getSlideDownAnimation() {
        Slide slide = new Slide(48);
        slide.setDuration(400L);
        slide.setInterpolator(new OvershootInterpolator(1.2f));
        return slide;
    }

    private final Slide getSlideUpExitAnimation() {
        Slide slide = new Slide(48);
        slide.setDuration(300L);
        slide.setInterpolator(new AccelerateInterpolator());
        return slide;
    }

    public static void l(EventsDropDownFilter eventsDropDownFilter) {
        ArrayList arrayList;
        in.swiggy.android.dinersone.dataModels.a aVar = eventsDropDownFilter.f43330c;
        k kVar = eventsDropDownFilter.f43332e;
        if (aVar != null) {
            aVar.f41540i.f(true);
        }
        int[] iArr = new int[2];
        kVar.y.getLocationOnScreen(iArr);
        float height = (Resources.getSystem().getDisplayMetrics().heightPixels - (kVar.y.getHeight() + iArr[1])) - in.swiggy.android.menupage.fragment.g.j(100.0f, eventsDropDownFilter.getContext());
        int size = 0;
        boolean z = ((float) eventsDropDownFilter.getPopupHeight()) > height;
        in.swiggy.android.dinersone.dataModels.a aVar2 = eventsDropDownFilter.f43330c;
        if (aVar2 != null && (arrayList = aVar2.f41534c) != null) {
            size = arrayList.size();
        }
        float fJ = in.swiggy.android.menupage.fragment.g.j(size * 100.0f, eventsDropDownFilter.getContext());
        if (z) {
            in.swiggy.android.dinersone.dataModels.a aVar3 = eventsDropDownFilter.f43330c;
            if ((aVar3 != null ? aVar3.f41541j : null) != null) {
                if (aVar3 != null) {
                    aVar3.f41541j.invoke(Integer.valueOf(c.b(fJ)));
                    return;
                }
                return;
            }
        }
        eventsDropDownFilter.q();
    }

    public static float o(EventsDropDownFilter eventsDropDownFilter, float f2) {
        return 1.0f - ((float) ((Math.exp(4.0f * f2) - 1.0d) / (Math.exp(4.0d) - 1.0d)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAnimationForTitle$lambda$0(EventsDropDownFilter eventsDropDownFilter) {
        eventsDropDownFilter.f43332e.x.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).setInterpolator(new OvershootInterpolator(1.4f)).start();
    }

    public final void n(boolean z) {
        if (z) {
            in.swiggy.android.dinersone.dataModels.a aVar = this.f43330c;
            if (aVar != null) {
                aVar.f41540i.f(false);
            }
            PopupWindow popupWindow = this.b;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        n(true);
        in.swiggy.android.dinersone.dataModels.a aVar = this.f43330c;
        if (aVar != null) {
            aVar.f41535d.invoke(Boolean.TRUE);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        n(true);
        in.swiggy.android.dinersone.dataModels.a aVar = this.f43330c;
        if (aVar != null) {
            aVar.f41535d.invoke(Boolean.FALSE);
        }
    }

    public final void p(Boolean bool, String str) {
        SpannableString spannableString = new SpannableString(androidx.camera.camera2.internal.l.o(str, " %"));
        int iR = StringsKt.R(spannableString, "%", 0, false, 6);
        Drawable drawable = Intrinsics.e(bool, Boolean.TRUE) ? getContext().getDrawable(AbstractC0233r.chevron_up_white_16dp) : getContext().getDrawable(AbstractC0233r.chevron_down_white_16dp);
        if (drawable != null) {
            drawable.setBounds(0, -5, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight() - 4);
        }
        if (drawable != null) {
            spannableString.setSpan(new f(drawable, 1), iR, iR + 1, 17);
            this.f43332e.x.setText(spannableString);
        }
    }

    public final void q() {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList<d> arrayList5;
        k kVar = this.f43332e;
        kVar.x.animate().scaleX(0.9f).scaleY(0.95f).setDuration(100L).setInterpolator(new AccelerateInterpolator()).withEndAction(new in.swiggy.android.commonsui.swipeslider.e(this, 8)).start();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i2 = g2.y;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        in.swiggy.android.dinersone.dineoutHalfCard.e eVar = null;
        g2 g2Var = (g2) z.s(layoutInflaterFrom, l.rv_events_filter_drop_down, this, false, null);
        g2Var.getClass();
        RecyclerView recyclerView = g2Var.x;
        in.swiggy.android.dinersone.dataModels.a aVar = this.f43330c;
        if (aVar != null && (arrayList5 = aVar.f41534c) != null) {
            for (d dVar : arrayList5) {
                dVar.c(Intrinsics.e(dVar.a().getTitle(), this.f43329a));
            }
        }
        in.swiggy.android.dinersone.dataModels.a aVar2 = this.f43330c;
        if (((aVar2 == null || (arrayList4 = aVar2.f41534c) == null) ? 0 : arrayList4.size()) < 7) {
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), (int) in.swiggy.android.menupage.fragment.g.k(recyclerView.getContext(), 16));
        }
        in.swiggy.android.dinersone.dataModels.a aVar3 = this.f43330c;
        if (aVar3 != null && (arrayList3 = aVar3.f41534c) != null) {
            eVar = new in.swiggy.android.dinersone.dineoutHalfCard.e(arrayList3, new in.swiggy.android.dinersone.ui.scenes.a(this, 13));
        }
        in.swiggy.android.dinersone.dataModels.a aVar4 = this.f43330c;
        if (aVar4 != null && (arrayList2 = aVar4.f41534c) != null) {
            aVar4.f41536e.invoke(arrayList2);
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        recyclerView.setAdapter(eVar);
        int iJ = (int) in.swiggy.android.menupage.fragment.g.j(190.0f, getContext());
        View view = g2Var.f10142e;
        view.getClass();
        in.swiggy.android.dinersone.dataModels.a aVar5 = this.f43330c;
        int iK = in.swiggy.android.menupage.fragment.g.j(((float) ((aVar5 == null || (arrayList = aVar5.f41534c) == null) ? 0 : arrayList.size())) * 100.0f, getContext()) > ((float) iJ) ? (int) in.swiggy.android.menupage.fragment.g.k(getContext(), getExtraHeightToBeAdded() + 354) : -2;
        PopupWindow popupWindow = this.b;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        int i3 = 1;
        PopupWindow popupWindow2 = new PopupWindow(view, iJ, iK, true);
        this.b = popupWindow2;
        popupWindow2.setElevation(in.swiggy.android.menupage.fragment.g.j(10.0f, getContext()));
        PopupWindow popupWindow3 = this.b;
        if (popupWindow3 != null) {
            popupWindow3.setOnDismissListener(new b(this, i3));
        }
        Boolean bool = Boolean.TRUE;
        p(bool, this.f43329a);
        PopupWindow popupWindow4 = this.b;
        if (popupWindow4 != null) {
            DlsTextView dlsTextView = kVar.w;
            dlsTextView.getClass();
            view.measure(0, 0);
            popupWindow4.setEnterTransition(getSlideDownAnimation());
            popupWindow4.setExitTransition(getSlideUpExitAnimation());
            int iK2 = (int) in.swiggy.android.menupage.fragment.g.k(getContext(), 10);
            int i4 = -((int) in.swiggy.android.menupage.fragment.g.k(getContext(), 8));
            if (this.f43331d) {
                in.swiggy.android.nux.fragments.b.e0(popupWindow4, dlsTextView, i4, iK2);
            } else {
                in.swiggy.android.nux.fragments.b.e0(popupWindow4, dlsTextView, i4, iK2);
            }
            in.swiggy.android.dinersone.dataModels.a aVar6 = this.f43330c;
            if (aVar6 != null) {
                aVar6.f41538g.invoke(bool);
            }
        }
    }

    public final void r() {
        GridLayout gridLayout;
        GridLayout gridLayout2;
        GridLayout gridLayout3;
        boolean z = this.f43331d;
        k kVar = this.f43332e;
        if (z) {
            ConstraintLayout constraintLayout = kVar.y;
            constraintLayout.getClass();
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams == null) {
                com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            } else {
                layoutParams.height = (int) in.swiggy.android.menupage.fragment.g.j(140.0f, kVar.f10142e.getContext());
                constraintLayout.setLayoutParams(layoutParams);
                kVar.x.setMaxWidth((int) in.swiggy.android.menupage.fragment.g.j(220.0f, getContext()));
            }
        } else {
            kVar.x.setMaxWidth(getContext().getResources().getDisplayMetrics().widthPixels - ((int) in.swiggy.android.menupage.fragment.g.j(30.0f, getContext())));
        }
        if (this.f43331d) {
            kVar.y.setPadding(0, (int) in.swiggy.android.menupage.fragment.g.j(50.0f, getContext()), (int) in.swiggy.android.menupage.fragment.g.j(4.0f, getContext()), 0);
        } else {
            kVar.y.setPadding(0, (int) in.swiggy.android.menupage.fragment.g.j(30.0f, getContext()), (int) in.swiggy.android.menupage.fragment.g.j(4.0f, getContext()), 0);
        }
        boolean z2 = this.f43331d;
        CornerRadius cornerRadius = null;
        backgroundColor = null;
        String backgroundColor = null;
        cornerRadius = null;
        float bottomRight = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (z2) {
            Float fValueOf = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            float fO = o(this, 1.0f);
            in.swiggy.android.dinersone.dataModels.a aVar = this.f43330c;
            if (aVar != null && (gridLayout3 = aVar.b) != null) {
                backgroundColor = gridLayout3.getBackgroundColor();
            }
            int iQ = com.facebook.appevents.internal.e.Q(backgroundColor, Color.parseColor("#201D25"));
            int[] iArrD0 = CollectionsKt.D0(a0.j(Integer.valueOf(iQ), Integer.valueOf(iQ), Integer.valueOf(com.facebook.appevents.internal.e.Q(backgroundColor, Color.parseColor("#201D25BF"))), Integer.valueOf(androidx.core.graphics.b.e(iQ, (int) (fO * 255.0f)))));
            ConstraintLayout constraintLayout2 = kVar.y;
            constraintLayout2.getClass();
            in.swiggy.android.listingkit.e.j(constraintLayout2, new in.swiggy.dls.common_component_kit.model.CornerRadius(fValueOf, fValueOf, fValueOf, fValueOf), iArrD0);
            return;
        }
        float fO2 = o(this, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        in.swiggy.android.dinersone.dataModels.a aVar2 = this.f43330c;
        int iQ2 = com.facebook.appevents.internal.e.Q((aVar2 == null || (gridLayout2 = aVar2.b) == null) ? null : gridLayout2.getBackgroundColor(), Color.parseColor("#201D25"));
        int[] iArrD1 = CollectionsKt.D0(a0.j(Integer.valueOf(iQ2), Integer.valueOf(iQ2), Integer.valueOf(iQ2), Integer.valueOf(androidx.core.graphics.b.e(iQ2, (int) (fO2 * 255.0f)))));
        in.swiggy.android.dinersone.dataModels.a aVar3 = this.f43330c;
        if (aVar3 != null && (gridLayout = aVar3.b) != null) {
            cornerRadius = gridLayout.getCornerRadius();
        }
        ConstraintLayout constraintLayout3 = kVar.y;
        constraintLayout3.getClass();
        Float fValueOf2 = Float.valueOf(cornerRadius != null ? cornerRadius.getTopLeft() : 0.0f);
        Float fValueOf3 = Float.valueOf(cornerRadius != null ? cornerRadius.getTopRight() : 0.0f);
        Float fValueOf4 = Float.valueOf(cornerRadius != null ? cornerRadius.getBottomLeft() : 0.0f);
        if (cornerRadius != null) {
            bottomRight = cornerRadius.getBottomRight();
        }
        in.swiggy.android.listingkit.e.j(constraintLayout3, new in.swiggy.dls.common_component_kit.model.CornerRadius(fValueOf2, fValueOf3, fValueOf4, Float.valueOf(bottomRight)), iArrD1);
    }

    public final void s() {
        ObservableBoolean observableBoolean;
        k kVar = this.f43332e;
        kVar.x.setText(this.f43329a);
        in.swiggy.android.dinersone.dataModels.a aVar = this.f43330c;
        setFilterDropDownCountText(String.valueOf(aVar != null ? aVar.f41533a : 0));
        PopupWindow popupWindow = this.b;
        p(popupWindow != null ? Boolean.valueOf(popupWindow.isShowing()) : null, this.f43329a);
        in.swiggy.android.dinersone.dataModels.a aVar2 = this.f43330c;
        if (aVar2 != null && (observableBoolean = aVar2.f41539h) != null) {
            observableBoolean.z(new m(5, aVar2, this));
        }
        kVar.x.setOnClickListener(new b0(this, 18));
        r();
    }

    public void setDataModel(@NotNull in.swiggy.android.dinersone.dataModels.a model) {
        model.getClass();
        this.f43330c = model;
        s();
    }

    public final void setDataModel2(in.swiggy.android.dinersone.dataModels.a model) {
        this.f43330c = model;
        if (model != null) {
            s();
        }
    }

    public final void setFilterDropDownCountText(String count1) {
        Integer intOrNull;
        int iIntValue = (count1 == null || (intOrNull = StringsKt.toIntOrNull(count1)) == null) ? 0 : intOrNull.intValue();
        DlsTextView dlsTextView = this.f43332e.w;
        dlsTextView.setText(dlsTextView.getContext().getResources().getQuantityString(in.swiggy.android.mxn.m.events_count, iIntValue, Integer.valueOf(iIntValue)));
    }

    public final void setTitle(@NotNull String title) {
        title.getClass();
        this.f43332e.x.setText(title);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.android.dinersone.dataModels.a m280getDataModel() {
        return this.f43330c;
    }
}
