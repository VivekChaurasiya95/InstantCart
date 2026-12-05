package com.afollestad.materialdialogs.internal.button;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.g;
import com.afollestad.materialdialogs.h;
import com.afollestad.materialdialogs.utils.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.collections.EmptyList;
import kotlin.collections.x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class DialogActionButtonLayout extends com.afollestad.materialdialogs.internal.main.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f13908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f13910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f13911h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f13912i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f13913j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public DialogActionButton[] f13914k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AppCompatCheckBox f13915l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogActionButtonLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.f13908e = b.a(g.md_action_button_frame_padding, this) - b.a(g.md_action_button_inset_horizontal, this);
        this.f13909f = b.a(g.md_action_button_frame_padding_neutral, this);
        this.f13910g = b.a(g.md_action_button_frame_spec_height, this);
        this.f13911h = b.a(g.md_checkbox_prompt_margin_vertical, this);
        this.f13912i = b.a(g.md_checkbox_prompt_margin_horizontal, this);
    }

    @NotNull
    public final DialogActionButton[] getActionButtons() {
        DialogActionButton[] dialogActionButtonArr = this.f13914k;
        if (dialogActionButtonArr != null) {
            return dialogActionButtonArr;
        }
        Intrinsics.l("actionButtons");
        throw null;
    }

    @NotNull
    public final AppCompatCheckBox getCheckBoxPrompt() {
        AppCompatCheckBox appCompatCheckBox = this.f13915l;
        if (appCompatCheckBox != null) {
            return appCompatCheckBox;
        }
        Intrinsics.l("checkBoxPrompt");
        throw null;
    }

    public final boolean getStackButtons$core() {
        return this.f13913j;
    }

    @NotNull
    public final DialogActionButton[] getVisibleButtons() {
        DialogActionButton[] dialogActionButtonArr = this.f13914k;
        if (dialogActionButtonArr == null) {
            Intrinsics.l("actionButtons");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        for (DialogActionButton dialogActionButton : dialogActionButtonArr) {
            if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(dialogActionButton)) {
                arrayList.add(dialogActionButton);
            }
        }
        Object[] array = arrayList.toArray(new DialogActionButton[0]);
        if (array != null) {
            return (DialogActionButton[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        super.onDraw(canvas);
        if (getDrawDivider()) {
            canvas.drawLine(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, getMeasuredWidth(), getDividerHeight(), a());
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        WhichButton whichButton;
        super.onFinishInflate();
        View viewFindViewById = findViewById(h.md_button_positive);
        viewFindViewById.getClass();
        View viewFindViewById2 = findViewById(h.md_button_negative);
        viewFindViewById2.getClass();
        View viewFindViewById3 = findViewById(h.md_button_neutral);
        viewFindViewById3.getClass();
        this.f13914k = new DialogActionButton[]{(DialogActionButton) viewFindViewById, (DialogActionButton) viewFindViewById2, (DialogActionButton) viewFindViewById3};
        View viewFindViewById4 = findViewById(h.md_checkbox_prompt);
        viewFindViewById4.getClass();
        this.f13915l = (AppCompatCheckBox) viewFindViewById4;
        DialogActionButton[] dialogActionButtonArr = this.f13914k;
        if (dialogActionButtonArr == null) {
            Intrinsics.l("actionButtons");
            throw null;
        }
        int length = dialogActionButtonArr.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            DialogActionButton dialogActionButton = dialogActionButtonArr[i3];
            WhichButton.Companion.getClass();
            if (i3 == 0) {
                whichButton = WhichButton.POSITIVE;
            } else if (i3 == 1) {
                whichButton = WhichButton.NEGATIVE;
            } else {
                if (i3 != 2) {
                    throw new IndexOutOfBoundsException(i3 + " is not an action button index.");
                }
                whichButton = WhichButton.NEUTRAL;
            }
            dialogActionButton.setOnClickListener(new a(i2, this, whichButton));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        List listT;
        int measuredWidth;
        int measuredHeight;
        if (in.swiggy.android.widget.clustercard.di.a.J(this)) {
            AppCompatCheckBox appCompatCheckBox = this.f13915l;
            if (appCompatCheckBox == null) {
                Intrinsics.l("checkBoxPrompt");
                throw null;
            }
            if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(appCompatCheckBox)) {
                boolean zB = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.B(this);
                int i6 = this.f13911h;
                int measuredWidth2 = this.f13912i;
                if (zB) {
                    measuredWidth = getMeasuredWidth() - measuredWidth2;
                    AppCompatCheckBox appCompatCheckBox2 = this.f13915l;
                    if (appCompatCheckBox2 == null) {
                        Intrinsics.l("checkBoxPrompt");
                        throw null;
                    }
                    measuredWidth2 = measuredWidth - appCompatCheckBox2.getMeasuredWidth();
                    AppCompatCheckBox appCompatCheckBox3 = this.f13915l;
                    if (appCompatCheckBox3 == null) {
                        Intrinsics.l("checkBoxPrompt");
                        throw null;
                    }
                    measuredHeight = appCompatCheckBox3.getMeasuredHeight();
                } else {
                    AppCompatCheckBox appCompatCheckBox4 = this.f13915l;
                    if (appCompatCheckBox4 == null) {
                        Intrinsics.l("checkBoxPrompt");
                        throw null;
                    }
                    measuredWidth = appCompatCheckBox4.getMeasuredWidth() + measuredWidth2;
                    AppCompatCheckBox appCompatCheckBox5 = this.f13915l;
                    if (appCompatCheckBox5 == null) {
                        Intrinsics.l("checkBoxPrompt");
                        throw null;
                    }
                    measuredHeight = appCompatCheckBox5.getMeasuredHeight();
                }
                int i7 = measuredHeight + i6;
                AppCompatCheckBox appCompatCheckBox6 = this.f13915l;
                if (appCompatCheckBox6 == null) {
                    Intrinsics.l("checkBoxPrompt");
                    throw null;
                }
                appCompatCheckBox6.layout(measuredWidth2, i6, measuredWidth, i7);
            }
            boolean z2 = this.f13913j;
            int i8 = this.f13910g;
            int i9 = this.f13908e;
            if (z2) {
                int measuredWidth3 = getMeasuredWidth() - i9;
                int measuredHeight2 = getMeasuredHeight();
                DialogActionButton[] visibleButtons = getVisibleButtons();
                visibleButtons.getClass();
                if (visibleButtons.length == 0) {
                    listT = EmptyList.f87280a;
                } else {
                    listT = x.T(visibleButtons);
                    Collections.reverse(listT);
                }
                Iterator it = listT.iterator();
                while (it.hasNext()) {
                    int i10 = measuredHeight2 - i8;
                    ((DialogActionButton) it.next()).layout(i9, i10, measuredWidth3, measuredHeight2);
                    measuredHeight2 = i10;
                }
                return;
            }
            int measuredHeight3 = getMeasuredHeight() - i8;
            int measuredHeight4 = getMeasuredHeight();
            boolean zB2 = in.swiggy.android.widget.list.unserviceable.restaurant.di.b.B(this);
            DialogActionButton[] dialogActionButtonArr = this.f13914k;
            int i11 = this.f13909f;
            if (zB2) {
                if (dialogActionButtonArr == null) {
                    Intrinsics.l("actionButtons");
                    throw null;
                }
                if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(dialogActionButtonArr[2])) {
                    DialogActionButton[] dialogActionButtonArr2 = this.f13914k;
                    if (dialogActionButtonArr2 == null) {
                        Intrinsics.l("actionButtons");
                        throw null;
                    }
                    DialogActionButton dialogActionButton = dialogActionButtonArr2[2];
                    int measuredWidth4 = getMeasuredWidth() - i11;
                    dialogActionButton.layout(measuredWidth4 - dialogActionButton.getMeasuredWidth(), measuredHeight3, measuredWidth4, measuredHeight4);
                }
                DialogActionButton[] dialogActionButtonArr3 = this.f13914k;
                if (dialogActionButtonArr3 == null) {
                    Intrinsics.l("actionButtons");
                    throw null;
                }
                if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(dialogActionButtonArr3[0])) {
                    DialogActionButton[] dialogActionButtonArr4 = this.f13914k;
                    if (dialogActionButtonArr4 == null) {
                        Intrinsics.l("actionButtons");
                        throw null;
                    }
                    DialogActionButton dialogActionButton2 = dialogActionButtonArr4[0];
                    int measuredWidth5 = dialogActionButton2.getMeasuredWidth() + i9;
                    dialogActionButton2.layout(i9, measuredHeight3, measuredWidth5, measuredHeight4);
                    i9 = measuredWidth5;
                }
                DialogActionButton[] dialogActionButtonArr5 = this.f13914k;
                if (dialogActionButtonArr5 == null) {
                    Intrinsics.l("actionButtons");
                    throw null;
                }
                if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(dialogActionButtonArr5[1])) {
                    DialogActionButton[] dialogActionButtonArr6 = this.f13914k;
                    if (dialogActionButtonArr6 == null) {
                        Intrinsics.l("actionButtons");
                        throw null;
                    }
                    DialogActionButton dialogActionButton3 = dialogActionButtonArr6[1];
                    dialogActionButton3.layout(i9, measuredHeight3, dialogActionButton3.getMeasuredWidth() + i9, measuredHeight4);
                    return;
                }
                return;
            }
            if (dialogActionButtonArr == null) {
                Intrinsics.l("actionButtons");
                throw null;
            }
            if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(dialogActionButtonArr[2])) {
                DialogActionButton[] dialogActionButtonArr7 = this.f13914k;
                if (dialogActionButtonArr7 == null) {
                    Intrinsics.l("actionButtons");
                    throw null;
                }
                DialogActionButton dialogActionButton4 = dialogActionButtonArr7[2];
                dialogActionButton4.layout(i11, measuredHeight3, dialogActionButton4.getMeasuredWidth() + i11, measuredHeight4);
            }
            int measuredWidth6 = getMeasuredWidth() - i9;
            DialogActionButton[] dialogActionButtonArr8 = this.f13914k;
            if (dialogActionButtonArr8 == null) {
                Intrinsics.l("actionButtons");
                throw null;
            }
            if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(dialogActionButtonArr8[0])) {
                DialogActionButton[] dialogActionButtonArr9 = this.f13914k;
                if (dialogActionButtonArr9 == null) {
                    Intrinsics.l("actionButtons");
                    throw null;
                }
                DialogActionButton dialogActionButton5 = dialogActionButtonArr9[0];
                int measuredWidth7 = measuredWidth6 - dialogActionButton5.getMeasuredWidth();
                dialogActionButton5.layout(measuredWidth7, measuredHeight3, measuredWidth6, measuredHeight4);
                measuredWidth6 = measuredWidth7;
            }
            DialogActionButton[] dialogActionButtonArr10 = this.f13914k;
            if (dialogActionButtonArr10 == null) {
                Intrinsics.l("actionButtons");
                throw null;
            }
            if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(dialogActionButtonArr10[1])) {
                DialogActionButton[] dialogActionButtonArr11 = this.f13914k;
                if (dialogActionButtonArr11 == null) {
                    Intrinsics.l("actionButtons");
                    throw null;
                }
                DialogActionButton dialogActionButton6 = dialogActionButtonArr11[1];
                dialogActionButton6.layout(measuredWidth6 - dialogActionButton6.getMeasuredWidth(), measuredHeight3, measuredWidth6, measuredHeight4);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int i4;
        if (!in.swiggy.android.widget.clustercard.di.a.J(this)) {
            setMeasuredDimension(0, 0);
            return;
        }
        int size = View.MeasureSpec.getSize(i2);
        AppCompatCheckBox appCompatCheckBox = this.f13915l;
        if (appCompatCheckBox == null) {
            Intrinsics.l("checkBoxPrompt");
            throw null;
        }
        if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(appCompatCheckBox)) {
            int i5 = size - (this.f13912i * 2);
            AppCompatCheckBox appCompatCheckBox2 = this.f13915l;
            if (appCompatCheckBox2 == null) {
                Intrinsics.l("checkBoxPrompt");
                throw null;
            }
            appCompatCheckBox2.measure(View.MeasureSpec.makeMeasureSpec(i5, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        }
        Context context = getDialog().getContext();
        context.getClass();
        AppCompatActivity appCompatActivity = getDialog().f13902k;
        DialogActionButton[] visibleButtons = getVisibleButtons();
        int length = visibleButtons.length;
        int i6 = 0;
        while (true) {
            i4 = this.f13910g;
            if (i6 >= length) {
                break;
            }
            DialogActionButton dialogActionButton = visibleButtons[i6];
            dialogActionButton.a(context, appCompatActivity, this.f13913j);
            if (this.f13913j) {
                dialogActionButton.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
            } else {
                dialogActionButton.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
            }
            i6++;
        }
        if (getVisibleButtons().length != 0 && !this.f13913j) {
            int measuredWidth = 0;
            for (DialogActionButton dialogActionButton2 : getVisibleButtons()) {
                measuredWidth += dialogActionButton2.getMeasuredWidth();
            }
            if (measuredWidth >= size && !this.f13913j) {
                this.f13913j = true;
                for (DialogActionButton dialogActionButton3 : getVisibleButtons()) {
                    dialogActionButton3.a(context, appCompatActivity, true);
                    dialogActionButton3.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(i4, 1073741824));
                }
            }
        }
        int length2 = getVisibleButtons().length == 0 ? 0 : this.f13913j ? getVisibleButtons().length * i4 : i4;
        AppCompatCheckBox appCompatCheckBox3 = this.f13915l;
        if (appCompatCheckBox3 == null) {
            Intrinsics.l("checkBoxPrompt");
            throw null;
        }
        if (in.swiggy.android.widget.list.unserviceable.restaurant.di.b.C(appCompatCheckBox3)) {
            AppCompatCheckBox appCompatCheckBox4 = this.f13915l;
            if (appCompatCheckBox4 == null) {
                Intrinsics.l("checkBoxPrompt");
                throw null;
            }
            length2 = androidx.compose.ui.unit.a.a(this.f13911h, 2, appCompatCheckBox4.getMeasuredHeight(), length2);
        }
        setMeasuredDimension(size, length2);
    }

    public final void setActionButtons(@NotNull DialogActionButton[] dialogActionButtonArr) {
        dialogActionButtonArr.getClass();
        this.f13914k = dialogActionButtonArr;
    }

    public final void setCheckBoxPrompt(@NotNull AppCompatCheckBox appCompatCheckBox) {
        appCompatCheckBox.getClass();
        this.f13915l = appCompatCheckBox;
    }

    public final void setStackButtons$core(boolean z) {
        this.f13913j = z;
    }

    public /* synthetic */ DialogActionButtonLayout(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
