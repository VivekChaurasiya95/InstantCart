package in.swiggy.android.dls.addbutton;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.a11y.UntouchableView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0019\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001d\u001a\u00020\u000e2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u000e2\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001cR*\u0010'\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R$\u0010,\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00118\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00104\u001a\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00106\u001a\u00020-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b5\u0010/R\u0014\u00108\u001a\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00103R\u0014\u0010<\u001a\u0002098BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;R\u0014\u0010?\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u0014\u0010C\u001a\u00020@8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bA\u0010BR\u0014\u0010G\u001a\u00020D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010K\u001a\u00020H8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J¨\u0006L"}, d2 = {"Lin/swiggy/android/dls/addbutton/AddItemButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/dls/addbutton/f;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/dls/addbutton/f;", "model", "", "setDataModel", "(Lin/swiggy/android/dls/addbutton/f;)V", "", "newQuantity", "setupLottieData", "(I)V", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "setHelperText", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "onClick", "setOnIncrementClick", "(Lkotlin/jvm/functions/Function0;)V", "setOnDecrementClick", "setOnCartClick", "Lin/swiggy/android/dls/addbutton/ItemButtonSize;", "value", "h", "Lin/swiggy/android/dls/addbutton/ItemButtonSize;", "getButtonSize", "()Lin/swiggy/android/dls/addbutton/ItemButtonSize;", "setButtonSize", "(Lin/swiggy/android/dls/addbutton/ItemButtonSize;)V", "buttonSize", "i", "I", "getQuantity", "()I", "quantity", "Landroid/widget/ImageView;", "getDecrementButton", "()Landroid/widget/ImageView;", "decrementButton", "Landroid/view/View;", "getDecrementButtonTouchTarget", "()Landroid/view/View;", "decrementButtonTouchTarget", "getIncrementButton", "incrementButton", "getIncrementButtonTouchTarget", "incrementButtonTouchTarget", "Lin/swiggy/android/dls/addbutton/QuantityTextSwitcher;", "getButtonTextSwitcher", "()Lin/swiggy/android/dls/addbutton/QuantityTextSwitcher;", "buttonTextSwitcher", "getButtonContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "buttonContainer", "Lin/swiggy/android/dls/textview/DlsTextView;", "getHelperTextView", "()Lin/swiggy/android/dls/textview/DlsTextView;", "helperTextView", "Lin/swiggy/android/dls/a11y/UntouchableView;", "getCartButton", "()Lin/swiggy/android/dls/a11y/UntouchableView;", "cartButton", "Landroid/view/ViewStub;", "getLottieStub", "()Landroid/view/ViewStub;", "lottieStub", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"CustomViewStyleable"})
public final class AddItemButton extends ConstraintLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.databinding.a f43905a;
    public f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0 f43906c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function0 f43907d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function0 f43908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f43909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Haptic f43910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public ItemButtonSize buttonSize;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public int quantity;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddItemButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, AddItemButton$binding$1.b);
        aVarO.getClass();
        this.f43905a = (in.swiggy.android.dls.databinding.a) aVarO;
        Haptic haptic = Haptic.Neutral;
        this.f43910g = haptic;
        this.f43910g = kotlin.jvm.internal.m.v(context, attributeSet, haptic);
        this.buttonSize = ItemButtonSize.NORMAL;
        int[] iArr = in.swiggy.android.dls.r.ItemButton;
        iArr.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
        ItemButtonSize.Companion.getClass();
        setButtonSize(ItemButtonSize.VALUES[typedArrayObtainStyledAttributes.getInt(in.swiggy.android.dls.r.ItemButton_itemButtonSize, 0)]);
        typedArrayObtainStyledAttributes.recycle();
        setContentDescription(getResources().getString(in.swiggy.android.dls.p.add_button_description));
        int i2 = 2;
        getButtonContainer().setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(i2, getResources().getDimension(in.swiggy.android.dls.h.spacing_x_small), false));
        androidx.work.impl.utils.a.k(getButtonTextSwitcher());
        androidx.work.impl.utils.a.k(getCartButton());
        org.slf4j.helpers.g.e0(getCartButton(), getResources().getString(in.swiggy.android.dls.p.cart_button_cta), getIncrementButtonTouchTarget());
        getCartButton().setOnClickListener(this);
    }

    private final ConstraintLayout getButtonContainer() {
        return this.f43905a.b;
    }

    private final QuantityTextSwitcher getButtonTextSwitcher() {
        return this.f43905a.f44965c;
    }

    private final UntouchableView getCartButton() {
        return this.f43905a.f44966d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getDecrementButton() {
        return this.f43905a.f44967e;
    }

    private final View getDecrementButtonTouchTarget() {
        return this.f43905a.f44968f;
    }

    private final DlsTextView getHelperTextView() {
        return this.f43905a.f44969g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getIncrementButton() {
        return this.f43905a.f44970h;
    }

    private final View getIncrementButtonTouchTarget() {
        return this.f43905a.f44971i;
    }

    private final ViewStub getLottieStub() {
        return this.f43905a.f44972j;
    }

    public static final void n(AddItemButton addItemButton) {
        int i2 = addItemButton.quantity;
        AddItemButton decrementButtonTouchTarget = addItemButton;
        if (i2 != 0) {
            decrementButtonTouchTarget = addItemButton.getDecrementButtonTouchTarget();
        }
        decrementButtonTouchTarget.performAccessibilityAction(64, null);
        decrementButtonTouchTarget.sendAccessibilityEvent(4);
    }

    private final void setHelperText(String text) {
        getHelperTextView().setText(text);
        getHelperTextView().setVisibility(!(text == null || StringsKt.T(text)) ? 0 : 8);
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small);
        int i2 = getHelperTextView().getVisibility() != 0 ? dimensionPixelSize : 0;
        ConstraintLayout buttonContainer = getButtonContainer();
        ViewGroup.LayoutParams layoutParams = buttonContainer.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        eVar.setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, i2);
        buttonContainer.setLayoutParams(eVar);
    }

    private final void setOnCartClick(Function0<Unit> onClick) {
        this.f43908e = onClick;
    }

    private final void setOnDecrementClick(Function0<Unit> onClick) {
        this.f43907d = onClick;
    }

    private final void setOnIncrementClick(Function0<Unit> onClick) {
        this.f43906c = onClick;
    }

    private final void setupLottieData(int newQuantity) {
    }

    @NotNull
    public final ItemButtonSize getButtonSize() {
        return this.buttonSize;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final void o(int i2) {
        int i3 = 0;
        if (i2 < 0 || i2 >= 10000) {
            i2 = 0;
        }
        int i4 = 8;
        int i5 = 2;
        int i6 = 1;
        if (i2 == 0) {
            setOnClickListener(this);
            setEnabled(true);
            setImportantForAccessibility(1);
            getIncrementButton().setVisibility(8);
            getIncrementButtonTouchTarget().setOnClickListener(null);
            getIncrementButtonTouchTarget().setVisibility(8);
            getDecrementButton().setVisibility(8);
            getDecrementButtonTouchTarget().setOnClickListener(null);
            getDecrementButtonTouchTarget().setVisibility(8);
            getButtonTextSwitcher().setImportantForAccessibility(2);
            getCartButton().setVisibility(8);
        } else {
            setOnClickListener(null);
            setEnabled(false);
            setImportantForAccessibility(2);
            getDecrementButton().setVisibility(i2 > 0 ? 0 : 8);
            getDecrementButtonTouchTarget().setOnClickListener(this);
            getDecrementButtonTouchTarget().setVisibility(getDecrementButton().getVisibility() == 0 ? 0 : 8);
            getIncrementButton().setVisibility((1 > i2 || i2 >= 9999) ? 8 : 0);
            getIncrementButtonTouchTarget().setOnClickListener(this);
            getIncrementButtonTouchTarget().setVisibility(getIncrementButton().getVisibility() == 0 ? 0 : 8);
            getButtonTextSwitcher().setImportantForAccessibility(1);
            UntouchableView cartButton = getCartButton();
            if (this.f43908e != null && i2 > 0) {
                i4 = 0;
            }
            cartButton.setVisibility(i4);
        }
        int i7 = this.quantity;
        this.quantity = i2;
        QuantityTextSwitcher buttonTextSwitcher = getButtonTextSwitcher();
        int i8 = this.quantity;
        boolean z = this.f43909f;
        int i9 = QuantityTextSwitcher.f43925j;
        buttonTextSwitcher.c(i8, z, false);
        if (this.f43909f) {
            this.f43909f = false;
            if (i2 > 0 && i7 == 0) {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), in.swiggy.android.dls.d.slide_in_from_left);
                animationLoadAnimation.getClass();
                animationLoadAnimation.setAnimationListener(new e(this, i3));
                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), in.swiggy.android.dls.d.slide_in_from_right);
                animationLoadAnimation2.getClass();
                animationLoadAnimation2.setAnimationListener(new e(this, i6));
                getDecrementButton().startAnimation(animationLoadAnimation);
                getIncrementButton().startAnimation(animationLoadAnimation2);
                return;
            }
            if (i2 != 0 || i7 <= 0) {
                return;
            }
            Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(getContext(), in.swiggy.android.dls.d.slide_out_to_left);
            animationLoadAnimation3.getClass();
            animationLoadAnimation3.setAnimationListener(new e(this, i5));
            Animation animationLoadAnimation4 = AnimationUtils.loadAnimation(getContext(), in.swiggy.android.dls.d.slide_out_to_right);
            animationLoadAnimation4.getClass();
            animationLoadAnimation4.setAnimationListener(new e(this, 3));
            getDecrementButton().startAnimation(animationLoadAnimation3);
            getIncrementButton().startAnimation(animationLoadAnimation4);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id = getId();
        Haptic haptic = this.f43910g;
        if (numValueOf == null || numValueOf.intValue() != id) {
            int i2 = in.swiggy.android.dls.k.increment_button_touch_target;
            if (numValueOf == null || numValueOf.intValue() != i2) {
                int i3 = in.swiggy.android.dls.k.decrement_button_touch_target;
                if (numValueOf != null && numValueOf.intValue() == i3) {
                    this.f43909f = true;
                    in.swiggy.android.widget.grid.meals.view.di.a.C(this, haptic);
                    Function0 function0 = this.f43907d;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                int i4 = in.swiggy.android.dls.k.cart_button;
                if (numValueOf != null && numValueOf.intValue() == i4) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(this, haptic);
                    Function0 function1 = this.f43908e;
                    if (function1 != null) {
                        function1.invoke();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        this.f43909f = true;
        in.swiggy.android.widget.grid.meals.view.di.a.C(this, haptic);
        Function0 function2 = this.f43906c;
        if (function2 != null) {
            function2.invoke();
        }
    }

    public final void setButtonSize(@NotNull ItemButtonSize itemButtonSize) {
        itemButtonSize.getClass();
        this.buttonSize = itemButtonSize;
        ConstraintLayout buttonContainer = getButtonContainer();
        ViewGroup.LayoutParams layoutParams = buttonContainer.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        ((ViewGroup.MarginLayoutParams) eVar).width = getResources().getDimensionPixelSize(itemButtonSize.getWidth());
        ((ViewGroup.MarginLayoutParams) eVar).height = getResources().getDimensionPixelSize(itemButtonSize.getHeight());
        buttonContainer.setLayoutParams(eVar);
        int i2 = d.f43946a[itemButtonSize.ordinal()];
        if (i2 == 1) {
            ImageView incrementButton = getIncrementButton();
            int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium);
            incrementButton.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            ImageView decrementButton = getDecrementButton();
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium);
            decrementButton.setPadding(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
            getIncrementButton().setImageResource(in.swiggy.android.dls.i.ic_add_icon_large);
            ImageView incrementButton2 = getIncrementButton();
            Context context = getContext();
            context.getClass();
            incrementButton2.setImageTintList(ColorStateList.valueOf(kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.specialPositive)));
            getDecrementButton().setImageResource(in.swiggy.android.dls.i.ic_sub_icon_large);
            ImageView decrementButton2 = getDecrementButton();
            Context context2 = getContext();
            context2.getClass();
            decrementButton2.setImageTintList(ColorStateList.valueOf(kotlin.jvm.internal.m.S(context2, in.swiggy.android.dls.f.specialPositive)));
            getButtonTextSwitcher().setTextStyle(TextStyle.BUTTON1);
            return;
        }
        if (i2 != 2 && i2 != 3) {
            androidx.work.impl.model.p.j();
            return;
        }
        ImageView incrementButton3 = getIncrementButton();
        int dimensionPixelSize3 = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small);
        incrementButton3.setPadding(dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3, dimensionPixelSize3);
        ImageView decrementButton3 = getDecrementButton();
        int dimensionPixelSize4 = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small);
        decrementButton3.setPadding(dimensionPixelSize4, dimensionPixelSize4, dimensionPixelSize4, dimensionPixelSize4);
        getIncrementButton().setImageResource(in.swiggy.android.dls.i.ic_add_icon_small);
        ImageView incrementButton4 = getIncrementButton();
        Context context3 = getContext();
        context3.getClass();
        incrementButton4.setImageTintList(ColorStateList.valueOf(kotlin.jvm.internal.m.S(context3, in.swiggy.android.dls.f.specialPositive)));
        getDecrementButton().setImageResource(in.swiggy.android.dls.i.ic_sub_icon_small);
        ImageView decrementButton4 = getDecrementButton();
        Context context4 = getContext();
        context4.getClass();
        decrementButton4.setImageTintList(ColorStateList.valueOf(kotlin.jvm.internal.m.S(context4, in.swiggy.android.dls.f.specialPositive)));
        getButtonTextSwitcher().setTextStyle(TextStyle.BUTTON4);
    }

    public void setDataModel(@NotNull f model) {
        model.getClass();
        this.b = model;
        new IntRange(0, 9999, 1);
        setOnIncrementClick(model.f43948a);
        setOnDecrementClick(model.b);
        setOnCartClick(model.f43949c);
        setHelperText(model.f43950d);
        o(model.f43951e);
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public f m283getDataModel() {
        return this.b;
    }
}
