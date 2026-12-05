package in.swiggy.dls.componentkit.nba;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.CycleInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.ui.platform.ComposeView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.z;
import com.airbnb.lottie.d0;
import com.airbnb.lottie.n;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.d;
import in.swiggy.android.dls.cardcontainer.f;
import in.swiggy.android.dls.cardcontainer.g;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.cardcontainer.o;
import in.swiggy.android.dls.compose.superbutton.y;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.nux.databinding.a0;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.dls.common_component_kit.view.dotIndicator.model.c;
import in.swiggy.dls.componentkit.databinding.d1;
import in.swiggy.dls.componentkit.databinding.e1;
import in.swiggy.dls.componentkit.databinding.g1;
import in.swiggy.dls.componentkit.e;
import in.swiggy.dls.componentkit.i;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lin/swiggy/dls/componentkit/nba/NBAItem;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/dls/componentkit/nba/datamodels/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lin/swiggy/dls/common_component_kit/view/dotIndicator/model/c;", "boxSpacing", "", "setCardMargin", "(Lin/swiggy/dls/common_component_kit/view/dotIndicator/model/c;)V", "getDataModel", "()Lin/swiggy/dls/componentkit/nba/datamodels/a;", "model", "setDataModel", "(Lin/swiggy/dls/componentkit/nba/datamodels/a;)V", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NBAItem extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f81185d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d1 f81186a;
    public in.swiggy.dls.componentkit.nba.datamodels.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f81187c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NBAItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, NBAItem$binding$1.b);
        aVarO.getClass();
        this.f81186a = (d1) aVarO;
    }

    private final void setCardMargin(c boxSpacing) {
        int dimensionPixelSize = getResources().getDimensionPixelSize(h.spacing_medium);
        CardContainer cardContainer = this.f81186a.b;
        ViewGroup.LayoutParams layoutParams = cardContainer.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i2 = boxSpacing != null ? boxSpacing.f79863a : dimensionPixelSize;
        int i3 = boxSpacing != null ? boxSpacing.b : dimensionPixelSize;
        int i4 = boxSpacing != null ? boxSpacing.f79864c : dimensionPixelSize;
        if (boxSpacing != null) {
            dimensionPixelSize = boxSpacing.f79865d;
        }
        layoutParams2.setMargins(i2, i3, i4, dimensionPixelSize);
        cardContainer.setLayoutParams(layoutParams2);
    }

    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v8 */
    public void setDataModel(@NotNull final in.swiggy.dls.componentkit.nba.datamodels.a model) {
        int color;
        final ?? r11;
        model.getClass();
        this.b = model;
        setCardMargin(model.f81202m);
        d1 d1Var = this.f81186a;
        d1Var.b.setDataModel(new in.swiggy.android.dls.cardcontainer.a(o.b, new d(e.dls_ck_dimen_20dp), new g(e.dls_ck_dimen_4dp), null, b.DEFAULT_ASPECT_RATIO, false, 56));
        CardContainer cardContainer = d1Var.f80419e;
        cardContainer.setDataModel(new in.swiggy.android.dls.cardcontainer.a(l.b, f.n, in.swiggy.android.dls.cardcontainer.h.f44054a, null, b.DEFAULT_ASPECT_RATIO, false, 56));
        LinearLayout linearLayout = d1Var.f80421g;
        LinearLayout linearLayout2 = d1Var.f80423i;
        DlsTextView dlsTextView = d1Var.f80426l;
        DlsTextView dlsTextView2 = d1Var.f80427m;
        String str = model.f81191a;
        final y yVar = model.f81198i;
        in.swiggy.android.dls.imageloading.e eVar = model.f81195f;
        String str2 = model.b;
        try {
            color = Color.parseColor(str);
        } catch (Exception unused) {
            color = -1;
        }
        linearLayout.setBackgroundColor(color);
        dlsTextView2.setText(str2);
        dlsTextView2.setTextColor(model.f81192c);
        int i2 = 8;
        final int i3 = 0;
        dlsTextView.setVisibility(str2.length() > 0 ? 0 : 8);
        dlsTextView.setText(model.f81193d);
        dlsTextView.setTextColor(model.f81194e);
        in.swiggy.dls.componentkit.lottie.a aVar = model.f81196g;
        String str3 = eVar != null ? eVar.f45173a : null;
        boolean z = str3 == null || StringsKt.T(str3);
        boolean z2 = aVar != null;
        DLSLottieAnimationView dLSLottieAnimationView = d1Var.f80420f;
        AppCompatImageView appCompatImageView = d1Var.f80418d;
        cardContainer.setVisibility((!z || z2) ? 0 : 8);
        if (!z && !z2) {
            if (eVar != null) {
                appCompatImageView.setVisibility(0);
                int dimensionPixelSize = d1Var.f80416a.getResources().getDimensionPixelSize(e.dls_ck_nba_logo_container_size);
                eVar.f45174c.a(eVar.b.b(dimensionPixelSize, dimensionPixelSize, eVar.f45173a), appCompatImageView, new a0(this, 12));
            }
            dLSLottieAnimationView.setVisibility(8);
        } else if (z && z2) {
            if (aVar != null) {
                d0 d0VarK = n.k(getContext(), aVar.f80911a);
                d0VarK.b(new com.swiggy.android.dw.renderer.view.ui.view.e(i2, dLSLottieAnimationView, aVar));
                d0VarK.a(new com.swiggy.android.dw.renderer.view.ui.view.d(this, 5));
            }
            appCompatImageView.setVisibility(8);
        } else {
            cardContainer.setVisibility(8);
        }
        ArrayList<in.swiggy.dls.componentkit.nba.datamodels.b> arrayList = model.f81197h;
        boolean zIsEmpty = arrayList.isEmpty();
        LinearLayout linearLayout3 = d1Var.f80417c;
        if (zIsEmpty) {
            linearLayout3.setVisibility(8);
        } else {
            linearLayout3.removeAllViews();
            dlsTextView.setVisibility(8);
            linearLayout3.setVisibility(0);
            for (in.swiggy.dls.componentkit.nba.datamodels.b bVar : arrayList) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
                int i4 = e1.z;
                DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
                e1 e1Var = (e1) z.s(layoutInflaterFrom, i.dls_ck_nba_dish_item, null, false, null);
                e1Var.w.setText(bVar.b);
                e1Var.y.setDietImage(bVar.f81203a);
                linearLayout3.addView(e1Var.f10142e);
            }
        }
        final y yVar2 = model.f81199j;
        d1Var.f80422h.setVisibility(((yVar != null) || (yVar2 != null)) ? 0 : 8);
        ComposeView composeView = d1Var.f80424j;
        if (yVar != null) {
            r11 = 1;
            composeView.setContent(new androidx.compose.runtime.internal.f(new Function2() { // from class: in.swiggy.dls.componentkit.nba.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = i3;
                    y yVar3 = yVar;
                    NBAItem nBAItem = this;
                    in.swiggy.dls.componentkit.nba.datamodels.a aVar2 = model;
                    m mVar = (m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    switch (i5) {
                        case 0:
                            int i6 = NBAItem.f81185d;
                            i0 i0Var = (i0) mVar;
                            if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                com.facebook.appevents.internal.e.e(aVar2.n, androidx.compose.runtime.internal.g.d(1890716661, new in.swiggy.android.track.v4.utils.a(yVar3, 7), i0Var), i0Var, 48);
                                nBAItem.f81186a.f80424j.setVisibility(0);
                            } else {
                                i0Var.c0();
                            }
                            break;
                        default:
                            int i7 = NBAItem.f81185d;
                            i0 i0Var2 = (i0) mVar;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                com.facebook.appevents.internal.e.e(aVar2.n, androidx.compose.runtime.internal.g.d(1267435059, new in.swiggy.android.track.v4.utils.a(yVar3, 6), i0Var2), i0Var2, 48);
                                nBAItem.f81186a.f80425k.setVisibility(0);
                            } else {
                                i0Var2.c0();
                            }
                            break;
                    }
                    return Unit.f87273a;
                }
            }, true, 1907759498));
        } else {
            r11 = 1;
            composeView.setVisibility(8);
        }
        ComposeView composeView2 = d1Var.f80425k;
        if (yVar2 != null) {
            composeView2.setContent(new androidx.compose.runtime.internal.f(new Function2() { // from class: in.swiggy.dls.componentkit.nba.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    int i5 = r11;
                    y yVar3 = yVar2;
                    NBAItem nBAItem = this;
                    in.swiggy.dls.componentkit.nba.datamodels.a aVar2 = model;
                    m mVar = (m) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    switch (i5) {
                        case 0:
                            int i6 = NBAItem.f81185d;
                            i0 i0Var = (i0) mVar;
                            if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                com.facebook.appevents.internal.e.e(aVar2.n, androidx.compose.runtime.internal.g.d(1890716661, new in.swiggy.android.track.v4.utils.a(yVar3, 7), i0Var), i0Var, 48);
                                nBAItem.f81186a.f80424j.setVisibility(0);
                            } else {
                                i0Var.c0();
                            }
                            break;
                        default:
                            int i7 = NBAItem.f81185d;
                            i0 i0Var2 = (i0) mVar;
                            if (i0Var2.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                                com.facebook.appevents.internal.e.e(aVar2.n, androidx.compose.runtime.internal.g.d(1267435059, new in.swiggy.android.track.v4.utils.a(yVar3, 6), i0Var2), i0Var2, 48);
                                nBAItem.f81186a.f80425k.setVisibility(0);
                            } else {
                                i0Var2.c0();
                            }
                            break;
                    }
                    return Unit.f87273a;
                }
            }, r11, 1284477896));
        } else {
            composeView2.setVisibility(8);
        }
        String str4 = model.f81200k;
        Integer num = model.f81201l;
        if (str4 == null || str4.length() <= 0) {
            linearLayout2.setVisibility(8);
        } else {
            linearLayout2.setVisibility(0);
            linearLayout2.removeAllViews();
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(h.spacing_x_small);
            int i5 = 0;
            int i6 = 0;
            while (i5 < str4.length()) {
                char cCharAt = str4.charAt(i5);
                int i7 = i6 + 1;
                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(getContext());
                int i8 = g1.y;
                DataBinderMapperImpl dataBinderMapperImpl2 = androidx.databinding.h.f10124a;
                g1 g1Var = (g1) z.s(layoutInflaterFrom2, i.dls_ck_nba_otp_item_view, null, false, null);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
                if (i6 > 0) {
                    layoutParams.leftMargin = dimensionPixelSize2;
                }
                g1Var.f10142e.setLayoutParams(layoutParams);
                g1Var.x.setText(String.valueOf(cCharAt));
                if (num != null) {
                    int iIntValue = num.intValue();
                    Drawable drawableMutate = g1Var.w.getBackground().mutate();
                    GradientDrawable gradientDrawable = drawableMutate instanceof GradientDrawable ? (GradientDrawable) drawableMutate : null;
                    if (gradientDrawable != null) {
                        Context context = getContext();
                        context.getClass();
                        gradientDrawable.setColor(in.swiggy.android.feature.logout.a.g0(context, iIntValue));
                    }
                }
                linearLayout2.addView(g1Var.f10142e);
                i5++;
                i6 = i7;
            }
        }
        if (!model.o || this.f81187c) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(d1Var.b, (Property<CardContainer, Float>) View.TRANSLATION_X, b.DEFAULT_ASPECT_RATIO, 20.0f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat.setInterpolator(new CycleInterpolator(4.0f));
        objectAnimatorOfFloat.start();
        this.f81187c = true;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.dls.componentkit.nba.datamodels.a m384getDataModel() {
        return this.b;
    }
}
