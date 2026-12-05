package in.swiggy.dls.componentkit.textbanner;

import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.cardcontainer.n;
import in.swiggy.android.dls.cardcontainer.o;
import in.swiggy.android.dls.cardcontainer.p;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.menupage.fragment.g;
import in.swiggy.dls.componentkit.databinding.p2;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.menuitem.d0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.m;
import kotlin.k;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/componentkit/textbanner/TextBanner;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/textbanner/d;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "accessibilityLabel", "", "setAccessibilityLabel", "(Ljava/lang/String;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/textbanner/d;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/textbanner/d;)V", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class TextBanner extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Haptic f82171a;
    public final p2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f82172c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextBanner(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        Haptic haptic = Haptic.Weak;
        this.f82171a = haptic;
        this.f82171a = m.v(context, attributeSet, haptic);
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, TextBanner$binding$1.b);
        aVarO.getClass();
        this.b = (p2) aVarO;
        l();
    }

    private final void setAccessibilityLabel(String accessibilityLabel) {
        setContentDescription(accessibilityLabel);
    }

    public final void l() {
        int iG0;
        p2 p2Var = this.b;
        d dVar = this.f82172c;
        if (dVar == null) {
            return;
        }
        try {
            p pVar = dVar.f82181e;
            a aVar = dVar.f82180d;
            k kVar = Result.b;
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{Color.parseColor(aVar.f82173a), Color.parseColor(aVar.b)});
            gradientDrawable.setCornerRadius(getResources().getDimension(e.dls_ck_dimen_12dp));
            if (pVar instanceof in.swiggy.android.dls.cardcontainer.m) {
                Context context = getContext();
                context.getClass();
                iG0 = in.swiggy.android.feature.logout.a.g0(context, f.colorBorderPrimary);
            } else if (pVar instanceof n) {
                Context context2 = getContext();
                context2.getClass();
                iG0 = in.swiggy.android.feature.logout.a.g0(context2, f.colorBorderSecondary);
            } else if (pVar instanceof o) {
                Context context3 = getContext();
                context3.getClass();
                iG0 = in.swiggy.android.feature.logout.a.g0(context3, f.colorBorderTertiary);
            } else if (pVar instanceof l) {
                Context context4 = getContext();
                context4.getClass();
                iG0 = in.swiggy.android.feature.logout.a.g0(context4, f.colorBackgroundPrimary);
            } else {
                if (!(pVar instanceof in.swiggy.android.dls.cardcontainer.k)) {
                    throw new NoWhenBranchMatchedException();
                }
                Context context5 = getContext();
                context5.getClass();
                iG0 = in.swiggy.android.feature.logout.a.g0(context5, ((in.swiggy.android.dls.cardcontainer.k) pVar).b.getColorAttr());
            }
            gradientDrawable.setStroke(getResources().getDimensionPixelSize(e.dls_ck_dimen_1dp), Integer.valueOf(iG0).intValue());
            p2Var.f80634h.setBackground(gradientDrawable);
        } catch (Throwable th) {
            k kVar2 = Result.b;
            new Result.Failure(th);
        }
        d dVar2 = this.f82172c;
        if (dVar2 != null) {
            DlsTextView dlsTextView = p2Var.f80636j;
            dlsTextView.setText(dVar2.f82178a);
            dlsTextView.setTextColor(dVar2.b);
            TextStyleV2 textStyleV2 = dVar2.f82187k;
            if (textStyleV2 != null) {
                dlsTextView.setTextStyleV2(textStyleV2);
            } else {
                dlsTextView.setTextStyle(TextStyle.BODY2_MEDIUM);
            }
        }
        d dVar3 = this.f82172c;
        int i2 = 8;
        if (dVar3 != null) {
            b bVar = dVar3.f82183g;
            ImageView imageView = p2Var.f80635i;
            imageView.setVisibility(bVar != null ? 0 : 8);
            if (bVar != null) {
                int i3 = bVar.f82174a;
                Resources resources = getResources();
                resources.getClass();
                int iB = kotlin.math.c.b(g.I(i3, resources));
                int i4 = bVar.b;
                Resources resources2 = getResources();
                resources2.getClass();
                int iB2 = kotlin.math.c.b(g.I(i4, resources2));
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams == null) {
                    com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    return;
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.width = iB;
                marginLayoutParams.height = iB2;
                imageView.setLayoutParams(marginLayoutParams);
                in.swiggy.android.dls.imageloading.e eVar = bVar.f82175c;
                eVar.f45174c.a(eVar.b.b(iB2, iB, eVar.f45173a), imageView, new in.swiggy.android.imshoppinglist.databinding.f(this, 24));
            }
        }
        d dVar4 = this.f82172c;
        if (dVar4 != null) {
            c cVar = dVar4.f82179c;
            if (cVar != null) {
                Group group = p2Var.f80633g;
                DlsTextView dlsTextView2 = p2Var.f80631e;
                group.setVisibility(0);
                dlsTextView2.setText(cVar.f82176a);
                dlsTextView2.setTextColor(cVar.f82177c);
                TextStyleV2 textStyleV3 = dVar4.f82188l;
                if (textStyleV3 != null) {
                    dlsTextView2.setTextStyleV2(textStyleV3);
                } else {
                    dlsTextView2.setTextStyle(TextStyle.DISCOUNT_BODY1);
                }
                p2Var.f80632f.setDataModel(new in.swiggy.android.dls.cardcontainer.a(l.b, in.swiggy.android.dls.cardcontainer.f.n, new in.swiggy.android.dls.cardcontainer.g(e.dls_ck_dimen_1dp), cVar.b, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
            } else {
                p2Var.f80633g.setVisibility(8);
            }
        }
        setAccessibilityLabel(dVar.f82184h);
        d dVar5 = this.f82172c;
        if (dVar5 == null) {
            return;
        }
        boolean z = dVar5.f82182f;
        DlsIcon dlsIcon = p2Var.b;
        if (z && !Intrinsics.e(dVar5.f82186j, Boolean.TRUE)) {
            i2 = 0;
        }
        dlsIcon.setVisibility(i2);
        setStateListAnimator(z ? AnimatorInflater.loadStateListAnimator(getContext(), in.swiggy.android.dls.e.scale_down_on_press) : null);
        setOnClickListener(new d0(7, this, dVar5));
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        d dVar = this.f82172c;
        if (dVar == null || !dVar.f82182f) {
            return;
        }
        d dVar2 = this.f82172c;
        AccessibilityNodeInfo.AccessibilityAction accessibilityAction = new AccessibilityNodeInfo.AccessibilityAction(16, dVar2 != null ? dVar2.f82185i : null);
        if (accessibilityNodeInfo != null) {
            accessibilityNodeInfo.addAction(accessibilityAction);
        }
    }

    public void setDataModel(@NotNull d model) {
        model.getClass();
        this.f82172c = model;
        l();
    }

    /* JADX INFO: renamed from: getDataModel, reason: merged with bridge method [inline-methods] */
    public d m416getDataModel() {
        return null;
    }
}
