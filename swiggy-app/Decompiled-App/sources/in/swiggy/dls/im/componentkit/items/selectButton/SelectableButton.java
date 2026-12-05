package in.swiggy.dls.im.componentkit.items.selectButton;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.work.impl.model.p;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.widget.multisizemxn.item.e;
import in.swiggy.dls.im.componentkit.databinding.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B'\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/dls/im/componentkit/items/selectButton/SelectableButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/dls/im/componentkit/items/selectButton/c;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "model", "", "setupClickListeners", "(Lin/swiggy/dls/im/componentkit/items/selectButton/c;)V", "getDataModel", "()Lin/swiggy/dls/im/componentkit/items/selectButton/c;", "setDataModel", "Landroid/view/View;", "getSpotlightAnchorView", "()Landroid/view/View;", "im_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SelectableButton extends ConstraintLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f83992d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f83993a;
    public c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f83994c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectableButton(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f83993a = (k) androidx.work.impl.utils.a.o(this, SelectableButton$binding$1.b);
    }

    private final void setupClickListeners(c model) {
        final in.swiggy.android.widget_item_textbanner.c cVar = new in.swiggy.android.widget_item_textbanner.c(model, 17);
        k kVar = this.f83993a;
        final int i2 = 0;
        kVar.b.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.im.componentkit.items.selectButton.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                in.swiggy.android.widget_item_textbanner.c cVar2 = cVar;
                switch (i3) {
                    case 0:
                        int i4 = SelectableButton.f83992d;
                        cVar2.invoke();
                        break;
                    default:
                        int i5 = SelectableButton.f83992d;
                        cVar2.invoke();
                        break;
                }
            }
        });
        final int i3 = 1;
        kVar.f83670d.setOnClickListener(new View.OnClickListener() { // from class: in.swiggy.dls.im.componentkit.items.selectButton.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                in.swiggy.android.widget_item_textbanner.c cVar2 = cVar;
                switch (i4) {
                    case 0:
                        int i5 = SelectableButton.f83992d;
                        cVar2.invoke();
                        break;
                    default:
                        int i6 = SelectableButton.f83992d;
                        cVar2.invoke();
                        break;
                }
            }
        });
    }

    @NotNull
    public final View getSpotlightAnchorView() {
        return this.f83993a.b;
    }

    public void setDataModel(@NotNull c model) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        model.getClass();
        this.b = model;
        SelectableButtonSize selectableButtonSize = model.f84001f;
        Resources resources = getContext().getResources();
        int i2 = b.f83996a[selectableButtonSize.ordinal()];
        if (i2 == 1) {
            dimensionPixelSize = resources.getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_32dp);
            dimensionPixelSize2 = resources.getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_50dp);
        } else if (i2 != 2) {
            p.j();
            return;
        } else {
            dimensionPixelSize = resources.getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_28dp);
            dimensionPixelSize2 = resources.getDimensionPixelSize(in.swiggy.dls.im.componentkit.b.im_ck_dimen_48dp);
        }
        k kVar = this.f83993a;
        DlsTextView dlsTextView = kVar.b;
        DlsTextView dlsTextView2 = kVar.b;
        ViewGroup.LayoutParams layoutParams = dlsTextView.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = dimensionPixelSize;
        dlsTextView.setLayoutParams(layoutParams);
        dlsTextView2.setMinimumWidth(dimensionPixelSize2);
        FrameLayout frameLayout = kVar.f83669c;
        DlsIcon dlsIcon = kVar.f83670d;
        frameLayout.setVisibility(0);
        TextStyleV2 textStyleV2 = model.f84000e;
        String str = model.b;
        dlsTextView2.setTextStyleV2(textStyleV2);
        int i3 = b.b[model.f83997a.ordinal()];
        int i4 = 23;
        if (i3 == 1) {
            dlsIcon.setVisibility(8);
            dlsTextView2.setText(str);
            dlsTextView2.setBackground(getContext().getDrawable(in.swiggy.dls.im.componentkit.c.im_ck_selectable_button_enabled_bg));
            dlsTextView2.setTextColor(TextColor.COLOR_PRIMARY_INSTAMART);
            if (this.f83994c == 0) {
                kVar.b.post(new e(this, i4));
            }
        } else if (i3 == 2) {
            dlsIcon.setVisibility(8);
            dlsTextView2.setText(str);
            dlsTextView2.setBackground(getContext().getDrawable(in.swiggy.dls.im.componentkit.c.im_ck_selectable_button_disabled_bg));
            dlsTextView2.setTextColor(TextColor.TEXT_COLOR_DISABLED);
            if (this.f83994c == 0) {
                kVar.b.post(new e(this, i4));
            }
        } else {
            if (i3 != 3) {
                p.j();
                return;
            }
            if (this.f83994c == 0) {
                dlsTextView2.setText(str);
                dlsTextView2.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                this.f83994c = dlsTextView2.getMeasuredWidth();
            }
            dlsIcon.setVisibility(0);
            dlsTextView2.setText("");
            dlsTextView2.setBackground(getContext().getDrawable(model.f84002g));
            if (this.f83994c > 0) {
                ViewGroup.LayoutParams layoutParams2 = dlsTextView2.getLayoutParams();
                layoutParams2.width = this.f83994c;
                dlsTextView2.setLayoutParams(layoutParams2);
            }
        }
        setupClickListeners(model);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c m483getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectableButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SelectableButton(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ SelectableButton(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
