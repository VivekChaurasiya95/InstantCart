package in.swiggy.dls.componentkit.orderitemscallout;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.SpannableStringBuilder;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.CardThemeColor;
import in.swiggy.android.dls.cardcontainer.h;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.Icon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.dls.componentkit.databinding.p1;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0011\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lin/swiggy/dls/componentkit/orderitemscallout/DlsCkOrderItemRowView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/componentkit/orderitemscallout/c;", "getDataModel", "()Lin/swiggy/dls/componentkit/orderitemscallout/c;", "model", "", "setDataModel", "(Lin/swiggy/dls/componentkit/orderitemscallout/c;)V", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DlsCkOrderItemRowView extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p1 f81421a;
    public c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DlsCkOrderItemRowView(Context context) {
        super(context, null);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, DlsCkOrderItemRowView$binding$1.b);
        aVarO.getClass();
        p1 p1Var = (p1) aVarO;
        this.f81421a = p1Var;
        p1Var.b.setDataModel(new in.swiggy.android.dls.cardcontainer.a(l.b, new in.swiggy.android.dls.cardcontainer.d(in.swiggy.dls.componentkit.e.dls_ck_order_items_badge_corner), h.f44054a, CardThemeColor.COLOR_BACKGROUND_SECONDARY, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 48));
    }

    public void setDataModel(@NotNull c model) {
        SpannableStringBuilder spannableStringBuilderA;
        model.getClass();
        this.b = model;
        String str = model.f81427a;
        boolean z = StringsKt.u0(str).toString().length() > 0;
        p1 p1Var = this.f81421a;
        CardContainer cardContainer = p1Var.b;
        View view = p1Var.f80625f;
        DlsTextView dlsTextView = p1Var.f80624e;
        DlsTextView dlsTextView2 = p1Var.f80627h;
        DlsTextView dlsTextView3 = p1Var.f80622c;
        cardContainer.setVisibility(z ? 0 : 8);
        dlsTextView3.setVisibility(z ? 0 : 8);
        dlsTextView3.setText(str);
        DlsTextView dlsTextView4 = p1Var.f80623d;
        in.swiggy.android.dls.span.e eVar = model.b;
        Context context = getContext();
        context.getClass();
        dlsTextView4.setText(eVar.a(context));
        in.swiggy.android.dls.span.e eVar2 = model.f81428c;
        dlsTextView2.setVisibility(eVar2 != null ? 0 : 8);
        SpannableStringBuilder spannableStringBuilderA2 = null;
        if (eVar2 != null) {
            Context context2 = getContext();
            context2.getClass();
            spannableStringBuilderA = eVar2.a(context2);
        } else {
            spannableStringBuilderA = null;
        }
        dlsTextView2.setText(spannableStringBuilderA);
        Icon icon = model.f81429d;
        IconColor iconColor = model.f81430e;
        DlsIcon dlsIcon = p1Var.f80626g;
        if (icon != null) {
            dlsIcon.setIcon(icon);
            if (iconColor != null) {
                dlsIcon.setIconTint(iconColor);
            }
            dlsIcon.setVisibility(0);
        } else {
            dlsIcon.setVisibility(8);
        }
        in.swiggy.android.dls.span.e eVar3 = model.f81431f;
        dlsTextView.setVisibility(eVar3 != null ? 0 : 8);
        if (eVar3 != null) {
            Context context3 = getContext();
            context3.getClass();
            spannableStringBuilderA2 = eVar3.a(context3);
        }
        dlsTextView.setText(spannableStringBuilderA2);
        boolean z2 = model.f81432g;
        view.setVisibility(z2 ? 0 : 8);
        if (z2) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{in.swiggy.android.dls.f.dividerColor});
            typedArrayObtainStyledAttributes.getClass();
            view.setBackgroundColor(typedArrayObtainStyledAttributes.getColor(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c m389getDataModel() {
        return this.b;
    }
}
