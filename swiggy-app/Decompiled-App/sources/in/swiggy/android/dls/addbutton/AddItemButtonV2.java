package in.swiggy.android.dls.addbutton;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.d0;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.a11y.UntouchableView;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.dls.theme.ThemeType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0017\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001aH\u0000¢\u0006\u0004\b \u0010\u001dJ\u0015\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u001a¢\u0006\u0004\b#\u0010\u001dJ\u0017\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020\u0016H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u0016H\u0002¢\u0006\u0004\b(\u0010&J\u0019\u0010)\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b)\u0010\u0014J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u000e2\u0006\u00100\u001a\u00020\u0016H\u0002¢\u0006\u0004\b1\u0010&J\u0017\u00104\u001a\u00020\u000e2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00108\u001a\u00020\u000e2\b\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b8\u00109J\u001d\u0010<\u001a\u00020\u000e2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000e0:H\u0002¢\u0006\u0004\b<\u0010=J\u001d\u0010>\u001a\u00020\u000e2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u000e0:H\u0002¢\u0006\u0004\b>\u0010=J\u001f\u0010?\u001a\u00020\u000e2\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010:H\u0002¢\u0006\u0004\b?\u0010=R\u001a\u0010E\u001a\u00020@8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR*\u0010K\u001a\u0002022\u0006\u0010$\u001a\u0002028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u00105R$\u0010P\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00168\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u001b\u0010V\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u001b\u0010Y\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010S\u001a\u0004\bX\u0010UR\u001b\u0010\\\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010S\u001a\u0004\b[\u0010UR\u001b\u0010_\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010S\u001a\u0004\b^\u0010UR\u0014\u0010c\u001a\u00020`8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\be\u0010fR\u0014\u0010j\u001a\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0014\u0010n\u001a\u00020k8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bl\u0010mR\u0014\u0010r\u001a\u00020o8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bp\u0010qR$\u0010x\u001a\u0012 u*\b\u0018\u00010sR\u00020t0sR\u00020t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bv\u0010wR\u0014\u0010|\u001a\u00020y8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bz\u0010{R\u0014\u0010~\u001a\u00020`8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b}\u0010bR\u0017\u0010\u0082\u0001\u001a\u00020\u007f8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u0017\u0010\u0084\u0001\u001a\u00020\u007f8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0083\u0001\u0010\u0081\u0001R\u0016\u0010\u0086\u0001\u001a\u00020k8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010mR\u0018\u0010\u008a\u0001\u001a\u00030\u0087\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0018\u0010\u008e\u0001\u001a\u00030\u008b\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0016\u0010\u0090\u0001\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010O¨\u0006\u0091\u0001"}, d2 = {"Lin/swiggy/android/dls/addbutton/AddItemButtonV2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/dls/addbutton/g;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/dls/addbutton/g;", "model", "", "setDataModel", "(Lin/swiggy/android/dls/addbutton/g;)V", "Lin/swiggy/android/dls/addbutton/AddItemButtonV2Variant;", "buttonV2Variant", "setButtonTextAndDrawable", "(Lin/swiggy/android/dls/addbutton/AddItemButtonV2Variant;)V", "setButtonBackground", "", "backgroundRes", "setButtonContainerBackground", "(Ljava/lang/Integer;)V", "", "translationX", "setSwitcherTranslationX$lib_release", "(F)V", "setSwitcherTranslationX", "translationY", "setSwitcherTranslationY$lib_release", "setSwitcherTranslationY", "alpha", "setQuantityOpacity", "value", "setClaimerAttribute", "(I)V", "newQuantity", "setupLottieData", "setButtonTextColor", "Lin/swiggy/android/dls/addbutton/v;", "getSmallestVariantSize", "()Lin/swiggy/android/dls/addbutton/v;", "Lin/swiggy/android/dls/addbutton/s;", "getSemiLargeVariantSize", "()Lin/swiggy/android/dls/addbutton/s;", "mode", "setSwitcherImportantForA11y", "Lin/swiggy/android/dls/addbutton/w;", "addButtonSize", "setButtonDimension", "(Lin/swiggy/android/dls/addbutton/w;)V", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "setHelperText", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "onClick", "setOnIncrementClick", "(Lkotlin/jvm/functions/Function0;)V", "setOnDecrementClick", "setOnCartClick", "Lin/swiggy/android/dls/databinding/b;", "a", "Lin/swiggy/android/dls/databinding/b;", "getBinding", "()Lin/swiggy/android/dls/databinding/b;", CLConstants.CRED_TYPE_BINDING, "A", "Lin/swiggy/android/dls/addbutton/w;", "getButtonSize", "()Lin/swiggy/android/dls/addbutton/w;", "setButtonSize", "buttonSize", "B", "I", "getQuantity", "()I", "quantity", "Lin/swiggy/android/dls/addbutton/c;", "C", "Lkotlin/Lazy;", "getSmallStyleConfig", "()Lin/swiggy/android/dls/addbutton/c;", "smallStyleConfig", "D", "getLargeStyleConfig", "largeStyleConfig", "E", "getSemiLargeHorizontalStyleConfig", "semiLargeHorizontalStyleConfig", "F", "getFullWidthStyleConfig", "fullWidthStyleConfig", "Landroid/widget/ImageView;", "getIncrementButton$lib_release", "()Landroid/widget/ImageView;", "incrementButton", "Lin/swiggy/android/dls/addbutton/QuantityTextSwitcher;", "getButtonTextSwitcher", "()Lin/swiggy/android/dls/addbutton/QuantityTextSwitcher;", "buttonTextSwitcher", "getButtonContainer$lib_release", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "buttonContainer", "Lin/swiggy/android/dls/textview/DlsTextView;", "getOptionsTextView$lib_release", "()Lin/swiggy/android/dls/textview/DlsTextView;", "optionsTextView", "Lin/swiggy/android/dls/icon/DlsIcon;", "getOptionsIcon$lib_release", "()Lin/swiggy/android/dls/icon/DlsIcon;", "optionsIcon", "Landroid/content/res/Resources$Theme;", "Landroid/content/res/Resources;", "kotlin.jvm.PlatformType", "getModelTheme$lib_release", "()Landroid/content/res/Resources$Theme;", "modelTheme", "", "getDropShadowEnabled$lib_release", "()Z", "dropShadowEnabled", "getDecrementButton", "decrementButton", "Landroid/view/View;", "getDecrementButtonTouchTarget", "()Landroid/view/View;", "decrementButtonTouchTarget", "getIncrementButtonTouchTarget", "incrementButtonTouchTarget", "getHelperTextView", "helperTextView", "Lin/swiggy/android/dls/a11y/UntouchableView;", "getCartButton", "()Lin/swiggy/android/dls/a11y/UntouchableView;", "cartButton", "Landroid/view/ViewStub;", "getLottieStub", "()Landroid/view/ViewStub;", "lottieStub", "getButtonTextColor", "buttonTextColor", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"PrivateResource", "CustomViewStyleable"})
public class AddItemButtonV2 extends ConstraintLayout implements View.OnClickListener {
    public static final /* synthetic */ int G = 0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public w buttonSize;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public int quantity;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Lazy smallStyleConfig;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Lazy largeStyleConfig;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Lazy semiLargeHorizontalStyleConfig;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public final Lazy fullWidthStyleConfig;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public final in.swiggy.android.dls.databinding.b binding;
    public QuantityTextSwitcher b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.clusterwidget.databinding.g f43914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public g f43915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Function0 f43916e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Function0 f43917f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Function0 f43918g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.clusterwidget.databinding.g f43919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f43920i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f43921j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public AnimatorSet f43922k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f43923l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Haptic f43924m;
    public final boolean n;
    public float o;
    public ThemeType p;
    public TextStyle q;
    public TextStyleV2 r;
    public TextColor s;
    public String t;
    public Integer u;
    public TextColor v;
    public Integer w;
    public int x;
    public float y;
    public float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AddItemButtonV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
        androidx.viewbinding.a aVarO = androidx.work.impl.utils.a.o(this, AddItemButtonV2$binding$1.b);
        aVarO.getClass();
        this.binding = (in.swiggy.android.dls.databinding.b) aVarO;
        Haptic haptic = Haptic.Neutral;
        this.f43924m = haptic;
        final int i2 = 1;
        this.n = true;
        this.o = 1.0f;
        this.x = 1;
        this.f43924m = kotlin.jvm.internal.m.v(context, attributeSet, haptic);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, in.swiggy.android.dls.r.AddItemButtonV2, 0, 0);
        this.n = typedArrayObtainStyledAttributes.getBoolean(in.swiggy.android.dls.r.AddItemButtonV2_buttonContainerMargin, true);
        typedArrayObtainStyledAttributes.recycle();
        this.buttonSize = u.f43985c;
        setContentDescription(getResources().getString(in.swiggy.android.dls.p.add_button_description));
        final int i3 = 2;
        getButtonContainer$lib_release().setOutlineProvider(new in.swiggy.android.dinersone.dineoutHalfCard.f(i3, getResources().getDimension(in.swiggy.android.dls.h.spacing_x_small), false));
        androidx.work.impl.utils.a.k(getCartButton());
        org.slf4j.helpers.g.e0(getCartButton(), getResources().getString(in.swiggy.android.dls.p.cart_button_cta), getIncrementButtonTouchTarget());
        getCartButton().setOnClickListener(this);
        final Object[] objArr = 0 == true ? 1 : 0;
        this.smallStyleConfig = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dls.addbutton.h
            public final /* synthetic */ AddItemButtonV2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = objArr;
                AddItemButtonV2 addItemButtonV2 = this.b;
                switch (i4) {
                    case 0:
                        int i5 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_small), in.swiggy.android.dls.i.ic_add_icon_small, in.swiggy.android.dls.i.ic_sub_icon_small, TextStyleV2.BODY2_NEUTRAL_BOLD, TextStyle.BUTTON4, Integer.valueOf(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small)));
                    case 1:
                        int i6 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.dls.i.ic_add_icon_large, in.swiggy.android.dls.i.ic_sub_icon_large, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextStyle.BUTTON1, null);
                    case 2:
                        int i7 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.dls.i.ic_add_icon_small, in.swiggy.android.dls.i.ic_sub_icon_small, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextStyle.BUTTON4, null);
                    default:
                        int i8 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.dls.i.ic_add_icon_small, in.swiggy.android.dls.i.ic_sub_icon_small, TextStyleV2.BODY2_NEUTRAL_BOLD, TextStyle.BUTTON4, null);
                }
            }
        });
        this.largeStyleConfig = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dls.addbutton.h
            public final /* synthetic */ AddItemButtonV2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i2;
                AddItemButtonV2 addItemButtonV2 = this.b;
                switch (i4) {
                    case 0:
                        int i5 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_small), in.swiggy.android.dls.i.ic_add_icon_small, in.swiggy.android.dls.i.ic_sub_icon_small, TextStyleV2.BODY2_NEUTRAL_BOLD, TextStyle.BUTTON4, Integer.valueOf(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small)));
                    case 1:
                        int i6 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.dls.i.ic_add_icon_large, in.swiggy.android.dls.i.ic_sub_icon_large, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextStyle.BUTTON1, null);
                    case 2:
                        int i7 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.dls.i.ic_add_icon_small, in.swiggy.android.dls.i.ic_sub_icon_small, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextStyle.BUTTON4, null);
                    default:
                        int i8 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.dls.i.ic_add_icon_small, in.swiggy.android.dls.i.ic_sub_icon_small, TextStyleV2.BODY2_NEUTRAL_BOLD, TextStyle.BUTTON4, null);
                }
            }
        });
        this.semiLargeHorizontalStyleConfig = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dls.addbutton.h
            public final /* synthetic */ AddItemButtonV2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                AddItemButtonV2 addItemButtonV2 = this.b;
                switch (i4) {
                    case 0:
                        int i5 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_small), in.swiggy.android.dls.i.ic_add_icon_small, in.swiggy.android.dls.i.ic_sub_icon_small, TextStyleV2.BODY2_NEUTRAL_BOLD, TextStyle.BUTTON4, Integer.valueOf(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small)));
                    case 1:
                        int i6 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.dls.i.ic_add_icon_large, in.swiggy.android.dls.i.ic_sub_icon_large, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextStyle.BUTTON1, null);
                    case 2:
                        int i7 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.dls.i.ic_add_icon_small, in.swiggy.android.dls.i.ic_sub_icon_small, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextStyle.BUTTON4, null);
                    default:
                        int i8 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.dls.i.ic_add_icon_small, in.swiggy.android.dls.i.ic_sub_icon_small, TextStyleV2.BODY2_NEUTRAL_BOLD, TextStyle.BUTTON4, null);
                }
            }
        });
        final int i4 = 3;
        this.fullWidthStyleConfig = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.dls.addbutton.h
            public final /* synthetic */ AddItemButtonV2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                AddItemButtonV2 addItemButtonV2 = this.b;
                switch (i5) {
                    case 0:
                        int i6 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_small), in.swiggy.android.dls.i.ic_add_icon_small, in.swiggy.android.dls.i.ic_sub_icon_small, TextStyleV2.BODY2_NEUTRAL_BOLD, TextStyle.BUTTON4, Integer.valueOf(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_small)));
                    case 1:
                        int i7 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.dls.i.ic_add_icon_large, in.swiggy.android.dls.i.ic_sub_icon_large, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextStyle.BUTTON1, null);
                    case 2:
                        int i8 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.dls.i.ic_add_icon_small, in.swiggy.android.dls.i.ic_sub_icon_small, TextStyleV2.SUBHEADING1_NEUTRAL_BOLD, TextStyle.BUTTON4, null);
                    default:
                        int i9 = AddItemButtonV2.G;
                        return new c(addItemButtonV2.getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium), in.swiggy.android.dls.i.ic_add_icon_small, in.swiggy.android.dls.i.ic_sub_icon_small, TextStyleV2.BODY2_NEUTRAL_BOLD, TextStyle.BUTTON4, null);
                }
            }
        });
    }

    private final int getButtonTextColor() {
        Resources.Theme modelTheme$lib_release = getModelTheme$lib_release();
        modelTheme$lib_release.getClass();
        return getContext().getColor(kotlin.jvm.internal.m.O(modelTheme$lib_release, TextColor.TEXT_COLOR_ADD_BUTTON.getColorAttr()));
    }

    private final UntouchableView getCartButton() {
        return this.binding.f44974c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getDecrementButton() {
        return this.binding.f44975d;
    }

    private final View getDecrementButtonTouchTarget() {
        return this.binding.f44976e;
    }

    private final c getFullWidthStyleConfig() {
        return (c) this.fullWidthStyleConfig.getF87262a();
    }

    private final DlsTextView getHelperTextView() {
        return this.binding.f44977f;
    }

    private final View getIncrementButtonTouchTarget() {
        return this.binding.f44979h;
    }

    private final c getLargeStyleConfig() {
        return (c) this.largeStyleConfig.getF87262a();
    }

    private final ViewStub getLottieStub() {
        return this.binding.f44980i;
    }

    private final c getSemiLargeHorizontalStyleConfig() {
        return (c) this.semiLargeHorizontalStyleConfig.getF87262a();
    }

    private final s getSemiLargeVariantSize() {
        w wVar;
        g gVar = this.f43915d;
        if ((gVar != null ? gVar.f43953a : null) instanceof s) {
            w wVar2 = gVar != null ? gVar.f43953a : null;
            s sVar = wVar2 instanceof s ? (s) wVar2 : null;
            wVar = sVar != null ? sVar.f43983c : t.f43984c;
        } else {
            wVar = q.f43981c;
        }
        return new s(wVar);
    }

    private final c getSmallStyleConfig() {
        return (c) this.smallStyleConfig.getF87262a();
    }

    private final v getSmallestVariantSize() {
        w wVar;
        g gVar = this.f43915d;
        if ((gVar != null ? gVar.f43953a : null) instanceof v) {
            w wVar2 = gVar != null ? gVar.f43953a : null;
            v vVar = wVar2 instanceof v ? (v) wVar2 : null;
            wVar = vVar != null ? vVar.f43986c : r.f43982c;
        } else {
            wVar = r.f43982c;
        }
        return new v(wVar);
    }

    public static final void m(AddItemButtonV2 addItemButtonV2) {
        int i2 = addItemButtonV2.quantity;
        AddItemButtonV2 decrementButtonTouchTarget = addItemButtonV2;
        if (i2 != 0) {
            decrementButtonTouchTarget = addItemButtonV2.getDecrementButtonTouchTarget();
        }
        decrementButtonTouchTarget.performAccessibilityAction(64, null);
        decrementButtonTouchTarget.sendAccessibilityEvent(4);
    }

    private final void setButtonDimension(w addButtonSize) {
        setButtonSize(addButtonSize);
    }

    private final void setButtonTextColor(AddItemButtonV2Variant buttonV2Variant) {
        g gVar = this.f43915d;
        if ((gVar != null ? gVar.f43961j : null) == AddItemButtonV2Variant.DROP_SHADOW) {
            TextColor textColor = TextColor.TEXT_COLOR_BUTTON_TERTIARY;
            this.s = textColor;
            QuantityTextSwitcher quantityTextSwitcher = this.b;
            if (quantityTextSwitcher != null) {
                quantityTextSwitcher.setTextColor(textColor);
                return;
            }
            return;
        }
        if (buttonV2Variant == AddItemButtonV2Variant.PRIMARY_BACKGROUND || buttonV2Variant == AddItemButtonV2Variant.PRIMARY_BACKGROUND_NO_STROKE) {
            TextColor textColor2 = TextColor.TEXT_COLOR_BUTTON_PRIMARY;
            this.s = textColor2;
            QuantityTextSwitcher quantityTextSwitcher2 = this.b;
            if (quantityTextSwitcher2 != null) {
                quantityTextSwitcher2.setTextColor(textColor2);
                return;
            }
            return;
        }
        TextColor textColor3 = TextColor.TEXT_COLOR_ADD_BUTTON;
        this.s = textColor3;
        QuantityTextSwitcher quantityTextSwitcher3 = this.b;
        if (quantityTextSwitcher3 != null) {
            quantityTextSwitcher3.setTextColor(textColor3);
        }
    }

    private final void setClaimerAttribute(int value) {
        n nVar;
        g gVar = this.f43915d;
        n nVar2 = gVar != null ? gVar.p : null;
        if (nVar2 != null) {
            setButtonBackground(gVar != null ? gVar.f43961j : null);
            if (value == 0) {
                if (!nVar2.f43979a) {
                    setButtonContainerBackground(Integer.valueOf(in.swiggy.android.dls.i.add_button_claimable_selector_stroke_gradient));
                }
                setOnClickListener(this);
                setEnabled(true);
                setImportantForAccessibility(1);
            } else {
                g gVar2 = this.f43915d;
                if (gVar2 != null && (nVar = gVar2.p) != null && value >= nVar.b && nVar.f43979a) {
                    getIncrementButtonTouchTarget().setOnClickListener(null);
                    View incrementButtonTouchTarget = getIncrementButtonTouchTarget();
                    incrementButtonTouchTarget.getClass();
                    incrementButtonTouchTarget.setOnTouchListener(null);
                }
            }
            n(this.buttonSize);
        }
    }

    private final void setHelperText(String text) {
        TextColor textColor;
        getHelperTextView().setText(text);
        getHelperTextView().setVisibility(!(text == null || StringsKt.T(text)) ? 0 : 8);
        DlsTextView helperTextView = getHelperTextView();
        g gVar = this.f43915d;
        if (gVar == null || (textColor = gVar.q) == null) {
            textColor = TextColor.TEXT_COLOR_LOW_EMPHASIS;
        }
        helperTextView.setTextColor(textColor);
        w wVar = this.buttonSize;
        if (Intrinsics.e(wVar, u.f43985c)) {
            getHelperTextView().setTextStyleV2(TextStyleV2.BODY3_NEUTRAL_MEDIUM);
        } else if (Intrinsics.e(wVar, r.f43982c) || Intrinsics.e(wVar, p.f43980c) || Intrinsics.e(wVar, q.f43981c)) {
            getHelperTextView().setTextStyleV2(TextStyleV2.BODY2_NEUTRAL_MEDIUM);
        }
        int dimensionPixelSize = this.n ? getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_xx_small) : 0;
        int i2 = getHelperTextView().getVisibility() != 0 ? dimensionPixelSize : 0;
        ConstraintLayout buttonContainer$lib_release = getButtonContainer$lib_release();
        ViewGroup.LayoutParams layoutParams = buttonContainer$lib_release.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        eVar.setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, i2);
        buttonContainer$lib_release.setLayoutParams(eVar);
    }

    private final void setOnCartClick(Function0<Unit> onClick) {
        this.f43918g = onClick;
    }

    private final void setOnDecrementClick(Function0<Unit> onClick) {
        this.f43917f = onClick;
    }

    private final void setOnIncrementClick(Function0<Unit> onClick) {
        this.f43916e = onClick;
    }

    private final void setSwitcherImportantForA11y(int mode) {
        this.x = mode;
        QuantityTextSwitcher quantityTextSwitcher = this.b;
        if (quantityTextSwitcher != null) {
            quantityTextSwitcher.setImportantForAccessibility(mode);
        }
    }

    private final void setupLottieData(int newQuantity) {
        a aVar;
        g gVar = this.f43915d;
        if (gVar == null || (aVar = gVar.f43960i) == null) {
            return;
        }
        d0 d0VarH = com.airbnb.lottie.n.h(getContext(), aVar.f43939a.f43940a);
        d0VarH.b(new i(this, newQuantity, 0));
        d0VarH.a(new i(this, newQuantity, 1));
    }

    public final void A() {
        n nVar;
        g gVar = this.f43915d;
        if (gVar == null || (nVar = gVar.p) == null) {
            return;
        }
        if (!nVar.f43979a) {
            ImageView incrementButton$lib_release = getIncrementButton$lib_release();
            Context context = getContext();
            context.getClass();
            incrementButton$lib_release.setImageTintList(ColorStateList.valueOf(kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.textColorDisabled)));
            return;
        }
        if (this.quantity >= nVar.b) {
            ImageView incrementButton$lib_release2 = getIncrementButton$lib_release();
            Context context2 = getContext();
            context2.getClass();
            incrementButton$lib_release2.setImageTintList(ColorStateList.valueOf(kotlin.jvm.internal.m.S(context2, in.swiggy.android.dls.f.colorBackgroundDisabled)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0101  */
    public void B(int i2) {
        x(i2, this.buttonSize);
        int i3 = (i2 < 0 || i2 >= 10000) ? this.quantity : i2;
        g gVar = this.f43915d;
        boolean z = (gVar != null ? gVar.f43953a : null) instanceof v;
        boolean z2 = (gVar != null ? gVar.f43953a : null) instanceof s;
        int i4 = 2;
        int i5 = 1;
        int i6 = 0;
        if (gVar != null && gVar.f43960i != null && this.f43921j && i2 == 1 && this.f43919h != null) {
            if (z || z2) {
                s();
            }
            r();
            setOnClickListener(null);
            setEnabled(false);
            setImportantForAccessibility(2);
            q();
            setupLottieData(i2);
            return;
        }
        int i7 = 3;
        int i8 = 8;
        if (i3 == 0) {
            setOnClickListener(this);
            setEnabled(true);
            setImportantForAccessibility(1);
            r();
            if (z || z2) {
                g gVar2 = this.f43915d;
                if ((gVar2 != null ? gVar2.f43953a : null) instanceof v) {
                    setButtonSize(getSmallestVariantSize());
                } else {
                    if ((gVar2 != null ? gVar2.f43953a : null) instanceof s) {
                        setButtonSize(getSemiLargeVariantSize());
                    }
                }
                getIncrementButton$lib_release().setVisibility(0);
                QuantityTextSwitcher quantityTextSwitcher = this.b;
                if (quantityTextSwitcher != null) {
                    quantityTextSwitcher.setVisibility(8);
                }
            }
            g gVar3 = this.f43915d;
            if ((gVar3 != null ? gVar3.f43958g : null) != null) {
                Integer num = gVar3 != null ? gVar3.f43958g : null;
                num.getClass();
                int iIntValue = num.intValue();
                getOptionsTextView$lib_release().setVisibility(0);
                getOptionsTextView$lib_release().setOnClickListener(this);
                getOptionsIcon$lib_release().setVisibility(0);
                getOptionsTextView$lib_release().setText(getResources().getQuantityString(in.swiggy.android.dls.n.options_text, iIntValue, num));
                getOptionsTextView$lib_release().setImportantForAccessibility(1);
                setHelperText("");
                QuantityTextSwitcher quantityTextSwitcher2 = this.b;
                if (quantityTextSwitcher2 != null) {
                    quantityTextSwitcher2.setVisibility(8);
                }
                g gVar4 = this.f43915d;
                if ((gVar4 != null ? gVar4.f43961j : null) == AddItemButtonV2Variant.PRIMARY_BACKGROUND) {
                    getOptionsTextView$lib_release().setTextColor(TextColor.TEXT_COLOR_BUTTON_PRIMARY);
                    getOptionsIcon$lib_release().setIconTint(IconColor.TEXT_COLOR_BUTTON_PRIMARY);
                } else {
                    if ((gVar4 != null ? gVar4.f43961j : null) == AddItemButtonV2Variant.PRIMARY_BACKGROUND_NO_STROKE) {
                        getOptionsTextView$lib_release().setTextColor(TextColor.TEXT_COLOR_BUTTON_PRIMARY);
                        getOptionsIcon$lib_release().setIconTint(IconColor.TEXT_COLOR_BUTTON_PRIMARY);
                    }
                }
            } else if (this.f43914c != null) {
                q();
            } else {
                setHelperText(gVar3 != null ? gVar3.f43956e : null);
                w wVar = this.buttonSize;
                if ((wVar instanceof v) || (wVar instanceof s)) {
                    QuantityTextSwitcher quantityTextSwitcher3 = this.b;
                    if (quantityTextSwitcher3 != null) {
                        quantityTextSwitcher3.setVisibility(8);
                    }
                } else {
                    getButtonTextSwitcher().setVisibility(0);
                }
            }
        } else {
            setOnClickListener(null);
            setEnabled(false);
            setImportantForAccessibility(2);
            getDecrementButton().setVisibility(i3 > 0 ? 0 : 8);
            getDecrementButtonTouchTarget().setOnClickListener(this);
            View decrementButtonTouchTarget = getDecrementButtonTouchTarget();
            decrementButtonTouchTarget.getClass();
            decrementButtonTouchTarget.setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(this, i7));
            getDecrementButton().setAlpha(1.0f);
            getIncrementButtonTouchTarget().setOnClickListener(this);
            View incrementButtonTouchTarget = getIncrementButtonTouchTarget();
            incrementButtonTouchTarget.getClass();
            incrementButtonTouchTarget.setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(this, i7));
            getIncrementButton$lib_release().setAlpha(1.0f);
            getDecrementButtonTouchTarget().setVisibility(getDecrementButton().getVisibility() == 0 ? 0 : 8);
            getIncrementButton$lib_release().setVisibility((1 > i3 || i3 >= 9999) ? 8 : 0);
            getIncrementButtonTouchTarget().setVisibility(getIncrementButton$lib_release().getVisibility() == 0 ? 0 : 8);
            setSwitcherImportantForA11y(1);
            UntouchableView cartButton = getCartButton();
            if (this.f43918g != null && i3 > 0) {
                i8 = 0;
            }
            cartButton.setVisibility(i8);
            if (z || z2) {
                s();
            }
            g gVar5 = this.f43915d;
            if ((gVar5 != null ? gVar5.f43958g : null) != null || (this.f43914c != null && getOptionsTextView$lib_release().getVisibility() == 0)) {
                q();
            }
        }
        int i9 = this.quantity;
        this.quantity = i3;
        g gVar6 = this.f43915d;
        if ((gVar6 != null ? gVar6.o : null) != null) {
            if (i9 == 0 && i3 == 0) {
                t();
            } else if (i9 == 0 && i3 > 0) {
                n(null);
            } else if (i9 > 0 && i3 == 0) {
                t();
            }
        }
        setClaimerAttribute(i3);
        C(i9, i3);
        if (i2 > 0) {
            QuantityTextSwitcher buttonTextSwitcher = getButtonTextSwitcher();
            boolean z3 = this.f43920i;
            int i10 = QuantityTextSwitcher.f43925j;
            buttonTextSwitcher.c(i2, z3, false);
        } else {
            QuantityTextSwitcher quantityTextSwitcher4 = this.b;
            if (quantityTextSwitcher4 != null) {
                boolean z4 = this.f43920i;
                int i11 = QuantityTextSwitcher.f43925j;
                quantityTextSwitcher4.c(i2, z4, false);
            }
        }
        if (this.f43920i) {
            g gVar7 = this.f43915d;
            if ((gVar7 != null ? gVar7.f43953a : null) instanceof v) {
                return;
            }
            if ((gVar7 != null ? gVar7.f43953a : null) instanceof s) {
                return;
            }
            if ((gVar7 != null ? gVar7.f43953a : null) instanceof t) {
                return;
            }
            this.f43920i = false;
            if (i3 > 0 && i9 == 0) {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), in.swiggy.android.dls.d.slide_in_from_left);
                animationLoadAnimation.getClass();
                animationLoadAnimation.setAnimationListener(new k(this, i6));
                Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(getContext(), in.swiggy.android.dls.d.slide_in_from_right);
                animationLoadAnimation2.getClass();
                animationLoadAnimation2.setAnimationListener(new k(this, i5));
                getDecrementButton().startAnimation(animationLoadAnimation);
                getIncrementButton$lib_release().startAnimation(animationLoadAnimation2);
                return;
            }
            if (i3 != 0 || i9 <= 0) {
                return;
            }
            Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(getContext(), in.swiggy.android.dls.d.slide_out_to_left);
            animationLoadAnimation3.getClass();
            animationLoadAnimation3.setAnimationListener(new k(this, i4));
            Animation animationLoadAnimation4 = AnimationUtils.loadAnimation(getContext(), in.swiggy.android.dls.d.slide_out_to_right);
            animationLoadAnimation4.getClass();
            animationLoadAnimation4.setAnimationListener(new k(this, i7));
            getDecrementButton().startAnimation(animationLoadAnimation3);
            getIncrementButton$lib_release().startAnimation(animationLoadAnimation4);
        }
    }

    public void C(int i2, int i3) {
        if (i2 == 0 && i3 == 1) {
            g gVar = this.f43915d;
            if (!((gVar != null ? gVar.f43953a : null) instanceof v)) {
                if (!((gVar != null ? gVar.f43953a : null) instanceof s)) {
                    return;
                }
            }
            ScaleAnimation scaleAnimation = new ScaleAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(250L);
            getButtonTextSwitcher().startAnimation(scaleAnimation);
            ScaleAnimation scaleAnimation2 = new ScaleAnimation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 1.0f, 1, 1.0f, 1, 0.5f);
            scaleAnimation2.setDuration(250L);
            this.f43920i = false;
            getDecrementButton().startAnimation(scaleAnimation2);
        }
    }

    @NotNull
    public final in.swiggy.android.dls.databinding.b getBinding() {
        return this.binding;
    }

    @NotNull
    public final ConstraintLayout getButtonContainer$lib_release() {
        return this.binding.b;
    }

    @NotNull
    public final w getButtonSize() {
        return this.buttonSize;
    }

    @NotNull
    public QuantityTextSwitcher getButtonTextSwitcher() {
        QuantityTextSwitcher quantityTextSwitcher = this.b;
        if (quantityTextSwitcher == null) {
            View viewInflate = this.binding.f44982k.inflate();
            viewInflate.getClass();
            quantityTextSwitcher = (QuantityTextSwitcher) viewInflate;
            this.b = quantityTextSwitcher;
            androidx.work.impl.utils.a.k(quantityTextSwitcher);
            quantityTextSwitcher.setImportantForAccessibility(this.x);
            ThemeType themeType = this.p;
            if (themeType != null) {
                quantityTextSwitcher.f43932h.C(themeType);
                quantityTextSwitcher.f43933i.C(themeType);
            }
            TextStyleV2 textStyleV2 = this.r;
            if (textStyleV2 != null) {
                quantityTextSwitcher.setTextStyle(textStyleV2);
            } else {
                TextStyle textStyle = this.q;
                if (textStyle != null) {
                    quantityTextSwitcher.setTextStyle(textStyle);
                }
            }
            TextColor textColor = this.s;
            if (textColor != null) {
                quantityTextSwitcher.setTextColor(textColor);
            }
            String str = this.t;
            if (str != null) {
                quantityTextSwitcher.setSwitcherText(str);
            }
            quantityTextSwitcher.b(this.u, this.v, this.w);
            quantityTextSwitcher.setAlpha(this.o);
            quantityTextSwitcher.setTranslationX(this.y);
            quantityTextSwitcher.setTranslationY(this.z);
            quantityTextSwitcher.c(this.quantity, false, false);
        }
        return quantityTextSwitcher;
    }

    public final boolean getDropShadowEnabled$lib_release() {
        TypedValue typedValue = new TypedValue();
        getModelTheme$lib_release().resolveAttribute(in.swiggy.android.dls.f.buttonDropShadow, typedValue, true);
        if (typedValue.data != 1) {
            g gVar = this.f43915d;
            if ((gVar != null ? gVar.f43961j : null) != AddItemButtonV2Variant.DROP_SHADOW) {
                return false;
            }
        }
        return true;
    }

    @NotNull
    public final ImageView getIncrementButton$lib_release() {
        return this.binding.f44978g;
    }

    public final Resources.Theme getModelTheme$lib_release() {
        ThemeType themeType;
        g gVar = this.f43915d;
        if (gVar != null && (themeType = gVar.f43962k) != null) {
            Context context = getContext();
            context.getClass();
            Resources.Theme themeK0 = kotlin.jvm.internal.u.k0(themeType, context);
            if (themeK0 != null) {
                return themeK0;
            }
        }
        return getContext().getTheme();
    }

    @NotNull
    public final DlsIcon getOptionsIcon$lib_release() {
        return (DlsIcon) u().f31141c;
    }

    @NotNull
    public final DlsTextView getOptionsTextView$lib_release() {
        return (DlsTextView) u().f31142d;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public void n(w wVar) {
        c smallStyleConfig;
        if (wVar == null) {
            wVar = this.buttonSize;
        }
        if (Intrinsics.e(wVar, u.f43985c) || Intrinsics.e(wVar, r.f43982c) || (wVar instanceof v)) {
            smallStyleConfig = getSmallStyleConfig();
        } else if ((wVar instanceof s) || Intrinsics.e(wVar, q.f43981c)) {
            smallStyleConfig = getLargeStyleConfig();
        } else if (Intrinsics.e(wVar, t.f43984c)) {
            smallStyleConfig = getSemiLargeHorizontalStyleConfig();
        } else {
            if (!Intrinsics.e(wVar, p.f43980c)) {
                androidx.work.impl.model.p.j();
                return;
            }
            smallStyleConfig = getFullWidthStyleConfig();
        }
        p(smallStyleConfig);
    }

    public final void o() {
        w wVar = this.buttonSize;
        if (Intrinsics.e(wVar, u.f43985c) || Intrinsics.e(wVar, r.f43982c) || (wVar instanceof v)) {
            in.swiggy.android.orderdetails.utils.b.V(this, getDropShadowEnabled$lib_release());
            return;
        }
        if ((wVar instanceof s) || Intrinsics.e(wVar, q.f43981c)) {
            in.swiggy.android.orderdetails.utils.b.T(this, getDropShadowEnabled$lib_release());
            return;
        }
        if (Intrinsics.e(wVar, t.f43984c)) {
            in.swiggy.android.orderdetails.utils.b.U(this, getDropShadowEnabled$lib_release());
        } else if (Intrinsics.e(wVar, p.f43980c)) {
            in.swiggy.android.orderdetails.utils.b.S(this, getDropShadowEnabled$lib_release());
        } else {
            androidx.work.impl.model.p.j();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        view.getClass();
        int id = view.getId();
        int id2 = getId();
        Haptic haptic = this.f43924m;
        if (id == id2 || id == in.swiggy.android.dls.k.increment_button_touch_target || id == in.swiggy.android.dls.k.options_text || id == in.swiggy.android.dls.k.options_icon) {
            this.f43920i = true;
            this.f43921j = true;
            if (!getDropShadowEnabled$lib_release()) {
                in.swiggy.android.widget.grid.meals.view.di.a.C(this, haptic);
            }
            Function0 function0 = this.f43916e;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        if (id != in.swiggy.android.dls.k.decrement_button_touch_target) {
            if (id == in.swiggy.android.dls.k.cart_button) {
                in.swiggy.android.widget.grid.meals.view.di.a.C(this, haptic);
                Function0 function1 = this.f43918g;
                if (function1 != null) {
                    function1.invoke();
                    return;
                }
                return;
            }
            return;
        }
        if (!getDropShadowEnabled$lib_release()) {
            in.swiggy.android.widget.grid.meals.view.di.a.C(this, haptic);
        }
        this.f43920i = true;
        this.f43921j = false;
        Function0 function2 = this.f43917f;
        if (function2 != null) {
            function2.invoke();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        v();
        w();
        super.onDetachedFromWindow();
    }

    public final void p(c cVar) {
        cVar.getClass();
        ImageView incrementButton$lib_release = getIncrementButton$lib_release();
        int i2 = cVar.f43941a;
        incrementButton$lib_release.setPadding(i2, i2, i2, i2);
        ImageView decrementButton = getDecrementButton();
        int i3 = cVar.f43941a;
        decrementButton.setPadding(i3, i3, i3, i3);
        o();
        int i4 = cVar.b;
        int i5 = cVar.f43942c;
        g gVar = this.f43915d;
        AddItemButtonV2Variant addItemButtonV2Variant = gVar != null ? gVar.f43961j : null;
        int i6 = addItemButtonV2Variant == null ? -1 : j.f43968a[addItemButtonV2Variant.ordinal()];
        if (i6 == 1 || i6 == 2) {
            getIncrementButton$lib_release().setImageResource(in.swiggy.android.dls.i.ic_add_icon_white);
            getIncrementButton$lib_release().setImageTintList(null);
            getDecrementButton().setImageResource(in.swiggy.android.dls.i.ic_sub_icon_white);
            getDecrementButton().setImageTintList(null);
        } else if (i6 == 4) {
            getIncrementButton$lib_release().setImageResource(in.swiggy.android.dls.i.ic_add_icon_green);
            ImageView incrementButton$lib_release2 = getIncrementButton$lib_release();
            Context context = getContext();
            context.getClass();
            incrementButton$lib_release2.setImageTintList(ColorStateList.valueOf(kotlin.jvm.internal.m.S(context, in.swiggy.android.dls.f.specialPositive)));
            getDecrementButton().setImageResource(in.swiggy.android.dls.i.ic_sub_icon_green);
            ImageView decrementButton2 = getDecrementButton();
            Context context2 = getContext();
            context2.getClass();
            decrementButton2.setImageTintList(ColorStateList.valueOf(kotlin.jvm.internal.m.S(context2, in.swiggy.android.dls.f.specialPositive)));
            A();
        } else if (i6 == 5) {
            getIncrementButton$lib_release().setImageResource(in.swiggy.android.dls.i.ic_add_icon_green_medium);
            ImageView incrementButton$lib_release3 = getIncrementButton$lib_release();
            Context context3 = getContext();
            context3.getClass();
            incrementButton$lib_release3.setImageTintList(ColorStateList.valueOf(kotlin.jvm.internal.m.S(context3, in.swiggy.android.dls.f.specialPositive)));
            getDecrementButton().setImageResource(in.swiggy.android.dls.i.ic_sub_icon_green_medium);
            ImageView decrementButton3 = getDecrementButton();
            Context context4 = getContext();
            context4.getClass();
            decrementButton3.setImageTintList(ColorStateList.valueOf(kotlin.jvm.internal.m.S(context4, in.swiggy.android.dls.f.specialPositive)));
            A();
        } else if (i6 != 8) {
            Drawable drawableQ = com.bumptech.glide.e.q(getContext(), i4);
            if (drawableQ != null) {
                drawableQ.setTint(getButtonTextColor());
            }
            getIncrementButton$lib_release().setImageDrawable(drawableQ);
            Drawable drawableQ2 = com.bumptech.glide.e.q(getContext(), i5);
            if (drawableQ2 != null) {
                drawableQ2.setTint(getButtonTextColor());
            }
            getDecrementButton().setImageDrawable(drawableQ2);
        } else {
            getIncrementButton$lib_release().setImageResource(in.swiggy.android.dls.i.ic_add_icon_white_10dp);
            getIncrementButton$lib_release().setImageTintList(null);
            getDecrementButton().setImageResource(in.swiggy.android.dls.i.ic_sub_icon_white_10dp);
            getDecrementButton().setImageTintList(null);
        }
        g gVar2 = this.f43915d;
        AddItemButtonV2Variant addItemButtonV2Variant2 = gVar2 != null ? gVar2.f43961j : null;
        int i7 = addItemButtonV2Variant2 != null ? j.f43968a[addItemButtonV2Variant2.ordinal()] : -1;
        if (i7 != 1 && i7 != 2 && i7 != 4 && i7 != 5) {
            TextStyle textStyle = cVar.f43944e;
            this.q = textStyle;
            this.r = null;
            QuantityTextSwitcher quantityTextSwitcher = this.b;
            if (quantityTextSwitcher != null) {
                quantityTextSwitcher.setTextStyle(textStyle);
                return;
            }
            return;
        }
        Integer num = cVar.f43945f;
        if (num != null) {
            int iIntValue = num.intValue();
            getIncrementButton$lib_release().setPadding(iIntValue, iIntValue, iIntValue, iIntValue);
            getDecrementButton().setPadding(iIntValue, iIntValue, iIntValue, iIntValue);
        }
        TextStyleV2 textStyleV2 = cVar.f43943d;
        this.r = textStyleV2;
        this.q = null;
        QuantityTextSwitcher quantityTextSwitcher2 = this.b;
        if (quantityTextSwitcher2 != null) {
            quantityTextSwitcher2.setTextStyle(textStyleV2);
        }
    }

    public final void q() {
        getOptionsTextView$lib_release().setVisibility(8);
        getOptionsTextView$lib_release().setOnClickListener(null);
        getOptionsIcon$lib_release().setVisibility(8);
        getOptionsTextView$lib_release().setImportantForAccessibility(2);
        g gVar = this.f43915d;
        setHelperText(gVar != null ? gVar.f43956e : null);
        w wVar = this.buttonSize;
        if (!(wVar instanceof v) && !(wVar instanceof s)) {
            getButtonTextSwitcher().setVisibility(0);
            return;
        }
        QuantityTextSwitcher quantityTextSwitcher = this.b;
        if (quantityTextSwitcher != null) {
            quantityTextSwitcher.setVisibility(8);
        }
    }

    public final void r() {
        getIncrementButton$lib_release().setVisibility(8);
        getIncrementButtonTouchTarget().setOnClickListener(null);
        in.swiggy.android.orderdetails.utils.b.P(this, getIncrementButtonTouchTarget());
        getIncrementButtonTouchTarget().setVisibility(8);
        getDecrementButton().setVisibility(8);
        getDecrementButtonTouchTarget().setOnClickListener(null);
        in.swiggy.android.orderdetails.utils.b.P(this, getDecrementButtonTouchTarget());
        getDecrementButtonTouchTarget().setVisibility(8);
        getIncrementButton$lib_release().clearAnimation();
        getDecrementButton().clearAnimation();
        setSwitcherImportantForA11y(2);
        getCartButton().setVisibility(8);
    }

    public final void s() {
        g gVar = this.f43915d;
        if ((gVar != null ? gVar.f43953a : null) instanceof v) {
            setButtonSize(getSmallestVariantSize().f43986c);
        } else {
            if ((gVar != null ? gVar.f43953a : null) instanceof s) {
                setButtonSize(getSemiLargeVariantSize().f43983c);
            }
        }
        getButtonTextSwitcher().setVisibility(0);
    }

    public void setButtonBackground(AddItemButtonV2Variant buttonV2Variant) {
        Integer numValueOf;
        if (getDropShadowEnabled$lib_release()) {
            return;
        }
        switch (buttonV2Variant == null ? -1 : j.f43968a[buttonV2Variant.ordinal()]) {
            case -1:
            case 7:
                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.add_button_background_selector);
                break;
            case 0:
            default:
                androidx.work.impl.model.p.j();
                return;
            case 1:
                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.add_button_background_selector_green);
                break;
            case 2:
                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.add_button_background_selector_green_no_stroke);
                break;
            case 3:
                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.add_button_background_selector_green_stroke);
                break;
            case 4:
                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.add_button_background_selector_green_stroke_gradient);
                break;
            case 5:
                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.add_button_background_selector_green_stroke_gradient);
                break;
            case 6:
                numValueOf = null;
                break;
            case 8:
                numValueOf = Integer.valueOf(in.swiggy.android.dls.i.add_button_drop_shadow_background_default_shadow_selector);
                break;
        }
        setButtonContainerBackground(numValueOf);
    }

    public void setButtonContainerBackground(Integer backgroundRes) {
        if (backgroundRes != null) {
            getButtonContainer$lib_release().setBackgroundResource(backgroundRes.intValue());
        } else {
            getButtonContainer$lib_release().setBackground(null);
            y();
        }
    }

    public final void setButtonSize(@NotNull w wVar) {
        wVar.getClass();
        this.buttonSize = wVar;
        ConstraintLayout buttonContainer$lib_release = getButtonContainer$lib_release();
        ViewGroup.LayoutParams layoutParams = buttonContainer$lib_release.getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            return;
        }
        androidx.constraintlayout.widget.e eVar = (androidx.constraintlayout.widget.e) layoutParams;
        ((ViewGroup.MarginLayoutParams) eVar).width = getResources().getDimensionPixelSize(wVar.f43987a);
        ((ViewGroup.MarginLayoutParams) eVar).height = getResources().getDimensionPixelSize(wVar.b);
        buttonContainer$lib_release.setLayoutParams(eVar);
        n(wVar);
    }

    public void setButtonTextAndDrawable(AddItemButtonV2Variant buttonV2Variant) {
        g gVar = this.f43915d;
        if (gVar == null) {
            return;
        }
        String str = gVar.f43963l;
        if (str != null) {
            this.t = str;
            QuantityTextSwitcher quantityTextSwitcher = this.b;
            if (quantityTextSwitcher != null) {
                quantityTextSwitcher.setSwitcherText(str);
            }
        }
        Integer num = gVar.f43964m;
        if (num == null) {
            this.u = null;
            this.v = null;
            this.w = null;
            QuantityTextSwitcher quantityTextSwitcher2 = this.b;
            if (quantityTextSwitcher2 != null) {
                quantityTextSwitcher2.b(null, null, null);
                return;
            }
            return;
        }
        int iIntValue = num.intValue();
        TextColor textColor = (buttonV2Variant == AddItemButtonV2Variant.PRIMARY_BACKGROUND || buttonV2Variant == AddItemButtonV2Variant.PRIMARY_BACKGROUND_NO_STROKE) ? TextColor.TEXT_COLOR_BUTTON_PRIMARY : TextColor.TEXT_COLOR_ADD_BUTTON;
        Integer numValueOf = Integer.valueOf(iIntValue);
        Integer num2 = gVar.n;
        this.u = numValueOf;
        this.v = textColor;
        this.w = num2;
        QuantityTextSwitcher quantityTextSwitcher3 = this.b;
        if (quantityTextSwitcher3 != null) {
            quantityTextSwitcher3.b(numValueOf, textColor, num2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008f A[PHI: r1
  0x008f: PHI (r1v2 int) = (r1v1 int), (r1v6 int) binds: [B:25:0x007b, B:27:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // 
    public void setDataModel(@NotNull g model) {
        int iIntValue;
        in.swiggy.android.clusterwidget.databinding.g gVar;
        model.getClass();
        this.f43915d = model;
        v();
        w();
        ThemeType themeType = model.f43962k;
        a aVar = model.f43960i;
        AddItemButtonV2Variant addItemButtonV2Variant = model.f43961j;
        this.p = themeType;
        QuantityTextSwitcher quantityTextSwitcher = this.b;
        if (quantityTextSwitcher != null) {
            themeType.getClass();
            quantityTextSwitcher.f43932h.C(themeType);
            quantityTextSwitcher.f43933i.C(themeType);
        }
        in.swiggy.android.clusterwidget.databinding.g gVar2 = this.f43914c;
        if (gVar2 != null) {
            ((DlsTextView) gVar2.f31142d).C(themeType);
            ((DlsIcon) gVar2.f31141c).d(themeType);
        }
        if (getDropShadowEnabled$lib_release()) {
            setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(this, 3));
        } else {
            setOnTouchListener(null);
        }
        int i2 = 1;
        IntRange intRange = new IntRange(0, 9999, 1);
        Integer num = aVar != null ? 1 : null;
        if (num != null && (iIntValue = num.intValue()) >= 0 && iIntValue <= intRange.b && aVar != null && this.f43919h == null) {
            View viewInflate = getLottieStub().inflate();
            int i3 = in.swiggy.android.dls.k.lottie_background;
            View viewU = com.facebook.appevents.c.u(viewInflate, i3);
            if (viewU != null) {
                i3 = in.swiggy.android.dls.k.lottie_holder;
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) com.facebook.appevents.c.u(viewInflate, i3);
                if (dLSLottieAnimationView != null) {
                    gVar = new in.swiggy.android.clusterwidget.databinding.g((ConstraintLayout) viewInflate, viewU, dLSLottieAnimationView, i2);
                } else {
                    com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
                    gVar = null;
                }
            } else {
                com.google.gson.internal.c.s("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i3)));
                gVar = null;
            }
            this.f43919h = gVar;
        }
        setButtonDimension(model.f43953a);
        setOnIncrementClick(model.b);
        setOnDecrementClick(model.f43954c);
        setOnCartClick(model.f43955d);
        setHelperText(model.f43956e);
        B(model.f43957f);
        ItemEmphasis itemEmphasis = model.f43959h;
        itemEmphasis.getClass();
        int i4 = j.b[itemEmphasis.ordinal()];
        if (i4 == 1) {
            getButtonContainer$lib_release().setBackground(null);
            y();
        } else if (i4 != 2) {
            androidx.work.impl.model.p.j();
            return;
        } else {
            if (!getDropShadowEnabled$lib_release()) {
                setButtonContainerBackground(Integer.valueOf(in.swiggy.android.dls.i.add_button_background_selector));
            }
            y();
        }
        setButtonBackground(addItemButtonV2Variant);
        setButtonTextAndDrawable(addItemButtonV2Variant);
        setButtonTextColor(addItemButtonV2Variant);
    }

    public final void setQuantityOpacity(float alpha) {
        this.o = alpha;
        QuantityTextSwitcher quantityTextSwitcher = this.b;
        if (quantityTextSwitcher != null) {
            quantityTextSwitcher.setAlpha(alpha);
        }
        in.swiggy.android.clusterwidget.databinding.g gVar = this.f43914c;
        if (gVar != null) {
            ((DlsTextView) gVar.f31142d).setAlpha(alpha);
            ((DlsIcon) gVar.f31141c).setAlpha(alpha);
        }
        getHelperTextView().setAlpha(alpha);
    }

    public final void setSwitcherTranslationX$lib_release(float translationX) {
        this.y = translationX;
        QuantityTextSwitcher quantityTextSwitcher = this.b;
        if (quantityTextSwitcher != null) {
            quantityTextSwitcher.setTranslationX(translationX);
        }
    }

    public final void setSwitcherTranslationY$lib_release(float translationY) {
        this.z = translationY;
        QuantityTextSwitcher quantityTextSwitcher = this.b;
        if (quantityTextSwitcher != null) {
            quantityTextSwitcher.setTranslationY(translationY);
        }
    }

    public final void t() {
        Integer num;
        g gVar = this.f43915d;
        if ((gVar != null ? gVar.o : null) == null) {
            n(null);
            return;
        }
        if (gVar == null || (num = gVar.o) == null) {
            return;
        }
        Drawable drawableQ = com.bumptech.glide.e.q(getContext(), num.intValue());
        g gVar2 = this.f43915d;
        AddItemButtonV2Variant addItemButtonV2Variant = gVar2 != null ? gVar2.f43961j : null;
        int i2 = addItemButtonV2Variant == null ? -1 : j.f43968a[addItemButtonV2Variant.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 4 || i2 == 5) {
            getIncrementButton$lib_release().setImageDrawable(drawableQ);
            return;
        }
        if (drawableQ != null) {
            drawableQ.setTint(getButtonTextColor());
        }
        getIncrementButton$lib_release().setImageDrawable(drawableQ);
    }

    public final in.swiggy.android.clusterwidget.databinding.g u() {
        ThemeType themeType;
        in.swiggy.android.clusterwidget.databinding.g gVar = this.f43914c;
        if (gVar != null) {
            return gVar;
        }
        in.swiggy.android.dls.databinding.b bVar = this.binding;
        bVar.f44981j.inflate();
        ConstraintLayout constraintLayout = bVar.b;
        int i2 = in.swiggy.android.dls.k.options_icon;
        DlsIcon dlsIcon = (DlsIcon) com.facebook.appevents.c.u(constraintLayout, i2);
        if (dlsIcon != null) {
            i2 = in.swiggy.android.dls.k.options_text;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(constraintLayout, i2);
            if (dlsTextView != null) {
                in.swiggy.android.clusterwidget.databinding.g gVar2 = new in.swiggy.android.clusterwidget.databinding.g(constraintLayout, dlsIcon, dlsTextView, 2);
                this.f43914c = gVar2;
                g gVar3 = this.f43915d;
                if (gVar3 == null || (themeType = gVar3.f43962k) == null) {
                    themeType = ThemeType.DEFAULT;
                }
                dlsTextView.C(themeType);
                dlsIcon.d(themeType);
                dlsTextView.setAlpha(this.o);
                dlsIcon.setAlpha(this.o);
                o();
                return gVar2;
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(constraintLayout.getResources().getResourceName(i2)));
        return null;
    }

    public final void v() {
        this.f43923l = true;
        AnimatorSet animatorSet = this.f43922k;
        if (animatorSet != null) {
            animatorSet.cancel();
            animatorSet.removeAllListeners();
            ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
            if (childAnimations != null) {
                Iterator<T> it = childAnimations.iterator();
                while (it.hasNext()) {
                    ((Animator) it.next()).removeAllListeners();
                }
            }
        }
        in.swiggy.android.clusterwidget.databinding.g gVar = this.f43919h;
        if (gVar != null) {
            ((DLSLottieAnimationView) gVar.f31142d).f();
        }
    }

    public final void w() {
        getIncrementButton$lib_release().clearAnimation();
        getDecrementButton().clearAnimation();
        QuantityTextSwitcher quantityTextSwitcher = this.b;
        if (quantityTextSwitcher != null) {
            quantityTextSwitcher.clearAnimation();
            quantityTextSwitcher.f43932h.clearAnimation();
            quantityTextSwitcher.f43933i.clearAnimation();
            quantityTextSwitcher.setInAnimation(null);
            quantityTextSwitcher.setOutAnimation(null);
        }
    }

    public void x(int i2, w wVar) {
        wVar.getClass();
        if (!getDropShadowEnabled$lib_release()) {
            setPadding(0, 0, 0, 0);
            return;
        }
        setPadding(0, 0, getResources().getDimensionPixelSize(in.swiggy.android.dls.h.shadow_offset), 0);
        if (i2 == 0) {
            Resources.Theme modelTheme$lib_release = getModelTheme$lib_release();
            g gVar = this.f43915d;
            getButtonContainer$lib_release().setBackground(modelTheme$lib_release.getDrawable((gVar != null ? gVar.f43961j : null) == AddItemButtonV2Variant.DROP_SHADOW ? in.swiggy.android.dls.i.add_button_drop_shadow_background_default_shadow_selector : in.swiggy.android.dls.i.add_button_background_default_shadow_selector));
        } else {
            Resources.Theme modelTheme$lib_release2 = getModelTheme$lib_release();
            g gVar2 = this.f43915d;
            getButtonContainer$lib_release().setBackground(modelTheme$lib_release2.getDrawable((gVar2 != null ? gVar2.f43961j : null) == AddItemButtonV2Variant.DROP_SHADOW ? in.swiggy.android.dls.i.add_button_drop_shadow_background_quantity_shadow_selector : in.swiggy.android.dls.i.add_button_background_quantity_shadow_selector));
        }
    }

    public final void y() {
        this.binding.b.setElevation(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public final void z(boolean z) {
        n nVar;
        g gVar = this.f43915d;
        if (gVar != null && (nVar = gVar.p) != null) {
            nVar.f43979a = z;
        }
        setClaimerAttribute(this.quantity);
    }

    @Override // 
    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public g mo284getDataModel() {
        return this.f43915d;
    }
}
