package in.swiggy.dls.componentkit.menuitem;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.a11y.UntouchableView;
import in.swiggy.android.dls.addbutton.QuantityTextSwitcher;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.dls.theme.ThemeType;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004:\u0001IB\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u000e2\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0018R*\u0010#\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010'\u001a\u00020\u001b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001e\u001a\u0004\b%\u0010 \"\u0004\b&\u0010\"R$\u0010-\u001a\u00020(2\u0006\u0010\u001c\u001a\u00020(8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0014\u00101\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0014\u00105\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00107\u001a\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00100R\u0014\u00109\u001a\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00104R\u0014\u0010=\u001a\u00020:8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0014\u0010@\u001a\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bF\u0010G¨\u0006J"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/CustomAddItemButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/dls/addbutton/f;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/dls/addbutton/f;", "model", "", "setDataModel", "(Lin/swiggy/android/dls/addbutton/f;)V", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "setHelperText", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "onClick", "setOnIncrementClick", "(Lkotlin/jvm/functions/Function0;)V", "setOnDecrementClick", "setOnCartClick", "Lin/swiggy/dls/componentkit/menuitem/CustomAddItemButton$CustomItemButtonSize;", "value", "j", "Lin/swiggy/dls/componentkit/menuitem/CustomAddItemButton$CustomItemButtonSize;", "getButtonSize", "()Lin/swiggy/dls/componentkit/menuitem/CustomAddItemButton$CustomItemButtonSize;", "setButtonSize", "(Lin/swiggy/dls/componentkit/menuitem/CustomAddItemButton$CustomItemButtonSize;)V", "buttonSize", "k", "getLargeVariantButtonSize", "setLargeVariantButtonSize", "largeVariantButtonSize", "", "l", "I", "getQuantity", "()I", "quantity", "Landroid/widget/ImageView;", "getDecrementButton", "()Landroid/widget/ImageView;", "decrementButton", "Landroid/view/View;", "getDecrementButtonTouchTarget", "()Landroid/view/View;", "decrementButtonTouchTarget", "getIncrementButton", "incrementButton", "getIncrementButtonTouchTarget", "incrementButtonTouchTarget", "Lin/swiggy/android/dls/addbutton/QuantityTextSwitcher;", "getButtonTextSwitcher", "()Lin/swiggy/android/dls/addbutton/QuantityTextSwitcher;", "buttonTextSwitcher", "getButtonContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "buttonContainer", "Lin/swiggy/android/dls/textview/DlsTextView;", "getHelperTextView", "()Lin/swiggy/android/dls/textview/DlsTextView;", "helperTextView", "Lin/swiggy/android/dls/a11y/UntouchableView;", "getCartButton", "()Lin/swiggy/android/dls/a11y/UntouchableView;", "cartButton", "CustomItemButtonSize", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"PrivateResource", "CustomViewStyleable"})
public final class CustomAddItemButton extends ConstraintLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.databinding.i f80913a;
    public in.swiggy.android.dls.addbutton.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Function0 f80914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Function0 f80915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function0 f80916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f80917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f80918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ThemeType f80919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Haptic f80920i;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    public CustomItemButtonSize buttonSize;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    public CustomItemButtonSize largeVariantButtonSize;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    public int quantity;

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'XSMALL' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u001d\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\n\u0010\tj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/dls/componentkit/menuitem/CustomAddItemButton$CustomItemButtonSize;", "", "", ComposeSessionReplayConstants.CSS.WIDTH, ComposeSessionReplayConstants.CSS.HEIGHT, "<init>", "(Ljava/lang/String;III)V", "I", "getWidth", "()I", "getHeight", "Companion", "in/swiggy/dls/componentkit/menuitem/c", "SMALL", "MediumSMALL", "XSMALL", "dls-component-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class CustomItemButtonSize {
        private static final /* synthetic */ kotlin.enums.a $ENTRIES;
        private static final /* synthetic */ CustomItemButtonSize[] $VALUES;

        @NotNull
        public static final c Companion;

        @NotNull
        private static final CustomItemButtonSize[] VALUES;
        public static final CustomItemButtonSize XSMALL;
        private final int height;
        private final int width;
        public static final CustomItemButtonSize SMALL = new CustomItemButtonSize("SMALL", 0, in.swiggy.android.dls.h.add_button_small_width, in.swiggy.android.dls.h.add_button_small_height);
        public static final CustomItemButtonSize MediumSMALL = new CustomItemButtonSize("MediumSMALL", 1, in.swiggy.dls.componentkit.e.dls_ck_dimen_add_button_medium_width, in.swiggy.android.dls.h.add_button_small_height);

        private static final /* synthetic */ CustomItemButtonSize[] $values() {
            return new CustomItemButtonSize[]{SMALL, MediumSMALL, XSMALL};
        }

        static {
            int i2 = in.swiggy.android.dls.h.add_button_small_height;
            XSMALL = new CustomItemButtonSize("XSMALL", 2, i2, i2);
            CustomItemButtonSize[] customItemButtonSizeArr$values = $values();
            $VALUES = customItemButtonSizeArr$values;
            $ENTRIES = kotlin.enums.b.a(customItemButtonSizeArr$values);
            Companion = new c();
            VALUES = values();
        }

        private CustomItemButtonSize(String str, int i2, int i3, int i4) {
            super(str, i2);
            this.width = i3;
            this.height = i4;
        }

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public static final CustomItemButtonSize[] getVALUES() {
            Companion.getClass();
            return VALUES;
        }

        public static CustomItemButtonSize valueOf(String str) {
            return (CustomItemButtonSize) Enum.valueOf(CustomItemButtonSize.class, str);
        }

        public static CustomItemButtonSize[] values() {
            return (CustomItemButtonSize[]) $VALUES.clone();
        }

        public final int getHeight() {
            return this.height;
        }

        public final int getWidth() {
            return this.width;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomAddItemButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, CustomAddItemButton$binding$1.b);
        aVarO.getClass();
        this.f80913a = (in.swiggy.dls.componentkit.databinding.i) aVarO;
        Haptic haptic = Haptic.Neutral;
        this.f80920i = haptic;
        CustomItemButtonSize customItemButtonSize = CustomItemButtonSize.XSMALL;
        this.buttonSize = customItemButtonSize;
        this.largeVariantButtonSize = CustomItemButtonSize.SMALL;
        setButtonSize(customItemButtonSize);
        setContentDescription(getResources().getString(in.swiggy.android.dls.p.add_button_description));
        getButtonContainer().setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(2, getResources().getDimension(in.swiggy.android.dls.h.spacing_x_small), false));
        androidx.work.impl.utils.a.k(getButtonTextSwitcher());
        androidx.work.impl.utils.a.k(getCartButton());
        in.swiggy.android.discovery.b.O(getCartButton(), getResources().getString(in.swiggy.android.dls.p.cart_button_cta), null, getIncrementButtonTouchTarget(), null, null, 110);
        getCartButton().setOnClickListener(this);
        this.f80920i = kotlin.jvm.internal.m.v(context, attributeSet, haptic);
    }

    private final ConstraintLayout getButtonContainer() {
        return this.f80913a.b;
    }

    private final QuantityTextSwitcher getButtonTextSwitcher() {
        return this.f80913a.f80514c;
    }

    private final UntouchableView getCartButton() {
        return this.f80913a.f80515d;
    }

    private final ImageView getDecrementButton() {
        return this.f80913a.f80516e;
    }

    private final View getDecrementButtonTouchTarget() {
        return this.f80913a.f80517f;
    }

    private final DlsTextView getHelperTextView() {
        return this.f80913a.f80518g;
    }

    private final ImageView getIncrementButton() {
        return this.f80913a.f80519h;
    }

    private final View getIncrementButtonTouchTarget() {
        return this.f80913a.f80520i;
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
        this.f80916e = onClick;
    }

    private final void setOnDecrementClick(Function0<Unit> onClick) {
        this.f80915d = onClick;
    }

    private final void setOnIncrementClick(Function0<Unit> onClick) {
        this.f80914c = onClick;
    }

    @NotNull
    public final CustomItemButtonSize getButtonSize() {
        return this.buttonSize;
    }

    @NotNull
    public final CustomItemButtonSize getLargeVariantButtonSize() {
        return this.largeVariantButtonSize;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public final void l(i0 i0Var) {
        i0Var.getClass();
        int i2 = i0Var.f81074a;
        boolean z = i0Var.b;
        if (i2 < 0 || i2 >= 10000) {
            i2 = 0;
        }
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
            getCartButton().setVisibility((this.f80916e == null || i2 <= 0) ? 8 : 0);
        }
        if (i2 == 0) {
            setButtonSize(CustomItemButtonSize.XSMALL);
            getButtonTextSwitcher().setVisibility(8);
            getDecrementButton().setVisibility(8);
        } else {
            setButtonSize(this.largeVariantButtonSize);
            if (this.largeVariantButtonSize == CustomItemButtonSize.MediumSMALL) {
                getButtonTextSwitcher().setTranslationY(-getResources().getDimensionPixelSize(in.swiggy.dls.componentkit.e.dls_ck_dimen_1dp));
            } else {
                getButtonTextSwitcher().setTranslationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            }
            getButtonTextSwitcher().setVisibility(0);
            getDecrementButton().setVisibility(0);
        }
        getIncrementButton().setVisibility(0);
        int i3 = this.quantity;
        this.quantity = i2;
        if (i3 == 0 && i2 == 1 && z) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(250L);
            getButtonTextSwitcher().startAnimation(scaleAnimation);
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1, 1.0f, 1, 0.5f);
            scaleAnimation2.setDuration(250L);
            this.f80917f = false;
            getDecrementButton().startAnimation(scaleAnimation2);
        }
        QuantityTextSwitcher buttonTextSwitcher = getButtonTextSwitcher();
        int i4 = this.quantity;
        boolean z2 = this.f80917f;
        int i5 = QuantityTextSwitcher.f43925j;
        buttonTextSwitcher.c(i4, z2, false);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        int id = getId();
        Haptic haptic = this.f80920i;
        if (numValueOf == null || numValueOf.intValue() != id) {
            int i2 = in.swiggy.dls.componentkit.g.increment_button_touch_target;
            if (numValueOf == null || numValueOf.intValue() != i2) {
                int i3 = in.swiggy.dls.componentkit.g.decrement_button_touch_target;
                if (numValueOf != null && numValueOf.intValue() == i3) {
                    this.f80917f = true;
                    in.swiggy.android.widget.grid.meals.view.di.a.C(this, haptic);
                    Function0 function0 = this.f80915d;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                int i4 = in.swiggy.dls.componentkit.g.cart_button;
                if (numValueOf != null && numValueOf.intValue() == i4) {
                    in.swiggy.android.widget.grid.meals.view.di.a.C(this, haptic);
                    Function0 function1 = this.f80916e;
                    if (function1 != null) {
                        function1.invoke();
                        return;
                    }
                    return;
                }
                return;
            }
        }
        this.f80917f = true;
        in.swiggy.android.widget.grid.meals.view.di.a.C(this, haptic);
        Function0 function2 = this.f80914c;
        if (function2 != null) {
            function2.invoke();
        }
    }

    public final void setButtonSize(@NotNull CustomItemButtonSize customItemButtonSize) {
        customItemButtonSize.getClass();
        this.buttonSize = customItemButtonSize;
        ConstraintLayout buttonContainer = getButtonContainer();
        ViewGroup.LayoutParams layoutParams = buttonContainer.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        ((ViewGroup.MarginLayoutParams) eVar).width = getResources().getDimensionPixelSize(customItemButtonSize.getWidth());
        ((ViewGroup.MarginLayoutParams) eVar).height = getResources().getDimensionPixelSize(customItemButtonSize.getHeight());
        buttonContainer.setLayoutParams(eVar);
        ImageView incrementButton = getIncrementButton();
        int dimensionPixelSize = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_small);
        incrementButton.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        ImageView decrementButton = getDecrementButton();
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_small);
        decrementButton.setPadding(dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2, dimensionPixelSize2);
        getIncrementButton().clearColorFilter();
        getIncrementButton().setImageTintList(null);
        getDecrementButton().clearColorFilter();
        getDecrementButton().setImageTintList(null);
        getIncrementButton().setImageResource(in.swiggy.android.dls.i.ic_add_icon_small);
        getDecrementButton().setImageResource(in.swiggy.android.dls.i.ic_sub_icon_small);
        ColorStateList colorStateList = this.f80918g;
        if (colorStateList != null) {
            getIncrementButton().setImageTintList(colorStateList);
            getDecrementButton().setImageTintList(colorStateList);
        }
        ThemeType themeType = this.f80919h;
        if (themeType != null) {
            QuantityTextSwitcher buttonTextSwitcher = getButtonTextSwitcher();
            buttonTextSwitcher.getClass();
            buttonTextSwitcher.f43932h.C(themeType);
            buttonTextSwitcher.f43933i.C(themeType);
        }
        getButtonTextSwitcher().setTextStyle(TextStyle.BUTTON4);
    }

    public void setDataModel(@NotNull in.swiggy.android.dls.addbutton.f model) {
        Pair pair;
        model.getClass();
        this.b = model;
        setOnIncrementClick(model.f43948a);
        setOnDecrementClick(model.b);
        setOnCartClick(model.f43949c);
        setHelperText(model.f43950d);
        l(new i0(model.f43951e, false));
        ThemeColorMode themeColorMode = model.f43952f;
        if (themeColorMode != null) {
            int i2 = d.f81029a[themeColorMode.ordinal()];
            if (i2 == 1) {
                pair = new Pair(Integer.valueOf(in.swiggy.android.dls.q.Theme_Swiggy_Dineout_DigitalMenu_BrandBlue), ThemeType.DO_DIGITAL_MENU_BRAND_BLUE);
            } else if (i2 == 2) {
                pair = new Pair(Integer.valueOf(in.swiggy.android.dls.q.Theme_Swiggy_Dineout_DigitalMenu_BrandBlack), ThemeType.DO_DIGITAL_MENU_BRAND_BLACK);
            } else if (i2 == 3) {
                pair = new Pair(Integer.valueOf(in.swiggy.android.dls.q.Theme_Swiggy_Dineout_DigitalMenu_BrandGreen), ThemeType.DO_DIGITAL_MENU_BRAND_GREEN);
            } else {
                if (i2 != 4) {
                    this.f80918g = null;
                    this.f80919h = null;
                    return;
                }
                pair = new Pair(Integer.valueOf(in.swiggy.android.dls.q.Theme_Swiggy_Dineout_DigitalMenu_BrandOrange), ThemeType.DO_DIGITAL_MENU_BRAND_ORANGE);
            }
            int iIntValue = ((Number) pair.f87263a).intValue();
            ThemeType themeType = (ThemeType) pair.b;
            TypedValue typedValue = new TypedValue();
            new ContextThemeWrapper(getContext(), iIntValue).getTheme().resolveAttribute(in.swiggy.android.dls.f.colorBackgroundButtonPrimary, typedValue, true);
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(typedValue.data);
            this.f80918g = colorStateListValueOf;
            this.f80919h = themeType;
            if (colorStateListValueOf != null) {
                getIncrementButton().setImageTintList(colorStateListValueOf);
                getDecrementButton().setImageTintList(colorStateListValueOf);
            }
            ThemeType themeType2 = this.f80919h;
            if (themeType2 != null) {
                QuantityTextSwitcher buttonTextSwitcher = getButtonTextSwitcher();
                buttonTextSwitcher.getClass();
                buttonTextSwitcher.f43932h.C(themeType2);
                buttonTextSwitcher.f43933i.C(themeType2);
            }
        }
    }

    public final void setLargeVariantButtonSize(@NotNull CustomItemButtonSize customItemButtonSize) {
        customItemButtonSize.getClass();
        this.largeVariantButtonSize = customItemButtonSize;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.android.dls.addbutton.f m367getDataModel() {
        return this.b;
    }
}
