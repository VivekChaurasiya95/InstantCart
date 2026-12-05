package in.swiggy.dls.do_component_kit.digitalmenuActionWidget.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.h;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.dls.common_component_kit.model.DoTextInfoV2;
import in.swiggy.dls.do_component_kit.databinding.p;
import in.swiggy.dls.do_component_kit.digitalmenuActionWidget.datamodel.a;
import in.swiggy.dls.do_component_kit.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B'\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/dls/do_component_kit/digitalmenuActionWidget/ui/DigitalMenuSwitchNextCategoryWidget;", "Landroid/widget/LinearLayout;", "", "Lin/swiggy/dls/do_component_kit/digitalmenuActionWidget/datamodel/a;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "getDataModel", "()Lin/swiggy/dls/do_component_kit/digitalmenuActionWidget/datamodel/a;", "model", "", "setDataModel", "(Lin/swiggy/dls/do_component_kit/digitalmenuActionWidget/datamodel/a;)V", "do_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DigitalMenuSwitchNextCategoryWidget extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f82687a;
    public final p b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigitalMenuSwitchNextCategoryWidget(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.b = (p) h.d(LayoutInflater.from(context), g.dls_ck_digital_menu_switch_next_category, this, true, null);
        setOnClickListener(this);
        setOrientation(1);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        a aVar = this.f82687a;
        if (aVar != null) {
            aVar.b.invoke();
        }
    }

    public void setDataModel(@NotNull a model) {
        model.getClass();
        this.f82687a = model;
        DoTextInfoV2 doTextInfoV2 = model.f82686a;
        p pVar = this.b;
        pVar.x.setText(doTextInfoV2.f79601a);
        DlsTextView dlsTextView = pVar.x;
        TextColor textColor = doTextInfoV2.b;
        dlsTextView.setTextColor(textColor);
        TextStyleV2 textStyleV2 = doTextInfoV2.f79602c;
        if (textStyleV2 != null) {
            dlsTextView.setTextStyleV2(textStyleV2);
        }
        dlsTextView.setVisibility(doTextInfoV2.f79603d ? 0 : 8);
        Resources.Theme theme = getContext().getTheme();
        theme.getClass();
        int iO = m.O(theme, textColor.getColorAttr());
        if (iO != 0) {
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(getContext().getColor(iO));
            colorStateListValueOf.getClass();
            pVar.w.setImageTintList(colorStateListValueOf);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public a m434getDataModel() {
        return this.f82687a;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DigitalMenuSwitchNextCategoryWidget(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DigitalMenuSwitchNextCategoryWidget(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ DigitalMenuSwitchNextCategoryWidget(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
