package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.Html;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.nux.fragments.b;
import in.swiggy.android.widget.restaurant.card.compose.r1;
import in.swiggy.dls.common_component_kit.model.f;
import in.swiggy.dls.do_component_kit.d;
import in.swiggy.dls.do_component_kit.databinding.h;
import in.swiggy.dls.do_component_kit.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.x;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\f\u001a\u0004\u0018\u00010\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u000f¨\u0006\u0018"}, d2 = {"Lin/swiggy/dls/do_component_kit/combinedinventory/buydeal/ui/BuyDealTncWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/common_component_kit/model/f;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/dls/common_component_kit/model/f;", "model", "", "setDataModel", "(Lin/swiggy/dls/common_component_kit/model/f;)V", "", "visibility", "setVisibility", "(I)V", "value", "a", "Lin/swiggy/dls/common_component_kit/model/f;", "setModel", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BuyDealTncWidget extends ConstraintLayout {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f82600c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public f model;
    public final h b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuyDealTncWidget(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = (h) androidx.databinding.h.d(LayoutInflater.from(context), g.dls_ck_buy_deal_tnc_widget, this, true, null);
    }

    private final void setModel(f fVar) {
        CharSequence charSequenceFromHtml;
        this.model = fVar;
        if (fVar != null) {
            String str = fVar.f79635a;
            String str2 = fVar.b;
            boolean z = fVar.f79640g;
            Boolean bool = fVar.f79646m;
            if (str == null || str.length() == 0) {
                return;
            }
            Integer num = fVar.f79639f;
            h hVar = this.b;
            if (num != null) {
                hVar.y.setBackgroundColor(num.intValue());
            }
            int i2 = z ? d.dls_ck_dimen_24dp : d.dls_ck_dimen_0dp;
            Boolean bool2 = Boolean.TRUE;
            int i3 = Intrinsics.e(bool, bool2) ? d.dls_ck_dimen_8dp : d.dls_ck_dimen_16dp;
            if (Intrinsics.e(bool, bool2)) {
                i2 = d.dls_ck_dimen_12dp;
            }
            ConstraintLayout constraintLayout = hVar.y;
            DlsTextView dlsTextView = hVar.z;
            AppCompatImageView appCompatImageView = hVar.w;
            DlsTextView dlsTextView2 = hVar.A;
            constraintLayout.setPadding(getResources().getDimensionPixelSize(i3), getResources().getDimensionPixelSize(i2), getResources().getDimensionPixelSize(i3), getResources().getDimensionPixelSize(d.dls_ck_dimen_12dp));
            final int i4 = 0;
            hVar.x.setVisibility(z ? 8 : 0);
            dlsTextView2.setText(str);
            TextStyleV2 textStyleV2 = fVar.f79642i;
            if (textStyleV2 != null) {
                dlsTextView2.setTextStyleV2(textStyleV2);
            }
            TextColor textColor = fVar.f79643j;
            if (textColor != null) {
                dlsTextView2.setTextColor(textColor);
            }
            TextStyleV2 textStyleV3 = fVar.f79644k;
            if (textStyleV3 != null) {
                dlsTextView.setTextStyleV2(textStyleV3);
            }
            TextColor textColor2 = fVar.f79645l;
            if (textColor2 != null) {
                dlsTextView.setTextColor(textColor2);
            }
            if (Intrinsics.e(bool, bool2)) {
                charSequenceFromHtml = str2;
            } else if (str2 == null) {
                charSequenceFromHtml = null;
            } else {
                try {
                    charSequenceFromHtml = Html.fromHtml(x.t(str2, "<li>", "<li>&nbsp;", false), 0);
                } catch (Exception unused) {
                    charSequenceFromHtml = null;
                }
            }
            dlsTextView.setText(charSequenceFromHtml);
            if (Intrinsics.e(bool, bool2)) {
                Context context = getContext();
                context.getClass();
                appCompatImageView.setImageTintList(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context, in.swiggy.android.dls.f.colorHighlight)));
            } else {
                Context context2 = getContext();
                context2.getClass();
                appCompatImageView.setImageTintList(ColorStateList.valueOf(in.swiggy.android.feature.logout.a.g0(context2, in.swiggy.android.dls.f.textColorHighestEmphasis)));
            }
            final int i5 = 1;
            if (str2 == null || str2.length() == 0) {
                fVar.f79637d = false;
                b.P(dlsTextView, true);
                appCompatImageView.getClass();
                b.P(appCompatImageView, false);
                dlsTextView2.setOnClickListener(null);
                appCompatImageView.setOnClickListener(null);
                return;
            }
            appCompatImageView.getClass();
            b.n0(appCompatImageView, false);
            l(fVar);
            final r1 r1Var = new r1(6, fVar, this, fVar);
            dlsTextView2.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = i4;
                    r1 r1Var2 = r1Var;
                    switch (i6) {
                        case 0:
                            int i7 = BuyDealTncWidget.f82600c;
                            r1Var2.invoke();
                            break;
                        default:
                            int i8 = BuyDealTncWidget.f82600c;
                            r1Var2.invoke();
                            break;
                    }
                }
            });
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i6 = i5;
                    r1 r1Var2 = r1Var;
                    switch (i6) {
                        case 0:
                            int i7 = BuyDealTncWidget.f82600c;
                            r1Var2.invoke();
                            break;
                        default:
                            int i8 = BuyDealTncWidget.f82600c;
                            r1Var2.invoke();
                            break;
                    }
                }
            });
        }
    }

    public final void l(f fVar) {
        boolean z = fVar.f79637d;
        h hVar = this.b;
        if (z) {
            DlsTextView dlsTextView = hVar.z;
            dlsTextView.getClass();
            b.n0(dlsTextView, true);
            hVar.w.setImageResource(i.dls_ic_chevron_up_12dp);
            return;
        }
        DlsTextView dlsTextView2 = hVar.z;
        dlsTextView2.getClass();
        b.P(dlsTextView2, true);
        hVar.w.setImageResource(i.dls_ic_chevron_down_12dp);
    }

    public void setDataModel(@NotNull f model) {
        model.getClass();
        setModel(model);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        if (visibility == 8) {
            getLayoutParams().height = 0;
        } else {
            getLayoutParams().height = -2;
        }
        requestLayout();
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public f m425getDataModel() {
        return this.model;
    }
}
