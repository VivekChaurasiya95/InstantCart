package in.swiggy.android.dls.button;

import android.animation.AnimatorInflater;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.messaging.Constants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.i;
import in.swiggy.android.dls.k;
import in.swiggy.android.dls.m;
import in.swiggy.android.dls.p;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u001b\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\b\u0001\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00148@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0016R\u0014\u0010!\u001a\u00020\u001e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lin/swiggy/android/dls/button/FullWidthButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/dls/button/c;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "colorAttr", "", "setBackgroundShape", "(I)V", "getDataModel", "()Lin/swiggy/android/dls/button/c;", "model", "setDataModel", "(Lin/swiggy/android/dls/button/c;)V", "Lin/swiggy/android/dls/textview/DlsTextView;", "getSubLabel", "()Lin/swiggy/android/dls/textview/DlsTextView;", "subLabel", "Landroidx/appcompat/widget/AppCompatImageView;", "getIcon", "()Landroidx/appcompat/widget/AppCompatImageView;", "icon", "getLabel$lib_release", Constants.ScionAnalytics.PARAM_LABEL, "", "getDropShadowEnabled$lib_release", "()Z", "dropShadowEnabled", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"CustomViewStyleable", "ClickableViewAccessibility"})
public final class FullWidthButton extends ConstraintLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f44019e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.databinding.h f44020a;
    public final TextColor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f44021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Haptic f44022d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullWidthButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = TextColor.TEXT_COLOR_BUTTON_DISABLED;
        Haptic haptic = Haptic.Neutral;
        this.f44022d = haptic;
        View.inflate(context, m.layout_full_width_button, this);
        int i2 = k.full_width_button_icon;
        AppCompatImageView appCompatImageView = (AppCompatImageView) com.facebook.appevents.c.u(this, i2);
        if (appCompatImageView != null) {
            i2 = k.full_width_button_label;
            DlsTextView dlsTextView = (DlsTextView) com.facebook.appevents.c.u(this, i2);
            if (dlsTextView != null) {
                i2 = k.full_width_button_sub_label;
                DlsTextView dlsTextView2 = (DlsTextView) com.facebook.appevents.c.u(this, i2);
                if (dlsTextView2 != null) {
                    this.f44020a = new in.swiggy.android.dls.databinding.h((ViewGroup) this, (Object) appCompatImageView, (View) dlsTextView, (View) dlsTextView2, 0);
                    setElevation(getResources().getDimension(in.swiggy.android.dls.h.spacing_xxx_small));
                    this.f44022d = kotlin.jvm.internal.m.v(context, attributeSet, haptic);
                    return;
                }
            }
        }
        com.google.gson.internal.c.s("Missing required view with ID: ".concat(getResources().getResourceName(i2)));
        throw null;
    }

    private final AppCompatImageView getIcon() {
        return (AppCompatImageView) this.f44020a.f44996e;
    }

    private final DlsTextView getSubLabel() {
        return (DlsTextView) this.f44020a.f44994c;
    }

    private final void setBackgroundShape(int colorAttr) {
        if (!getDropShadowEnabled$lib_release()) {
            Context context = getContext();
            context.getClass();
            float fT = kotlin.jvm.internal.m.T(context, in.swiggy.android.dls.f.cornerRadiusS);
            setBackground(new ShapeDrawable(new RoundRectShape(new float[]{fT, fT, fT, fT, fT, fT, fT, fT}, null, null)));
            Context context2 = getContext();
            context2.getClass();
            setBackgroundTintList(androidx.work.impl.utils.a.a(context2, in.swiggy.android.dls.f.colorBackgroundButtonDisabled, colorAttr));
            return;
        }
        setBackground(null);
        setBackgroundTintList(null);
        if (!getDropShadowEnabled$lib_release()) {
            setPadding(0, 0, 0, 0);
            return;
        }
        if (!getDropShadowEnabled$lib_release() || isEnabled()) {
            setPadding(0, 0, getResources().getDimensionPixelSize(in.swiggy.android.dls.h.shadow_offset), 0);
            setBackground(getContext().getTheme().getDrawable(i.add_button_background_default_shadow_selector));
        } else {
            setPadding(0, 0, 0, 0);
            setBackground(getContext().getTheme().getDrawable(i.full_button_disabled_background));
        }
    }

    public final boolean getDropShadowEnabled$lib_release() {
        TypedValue typedValue = new TypedValue();
        getContext().getTheme().resolveAttribute(in.swiggy.android.dls.f.buttonDropShadow, typedValue, true);
        return typedValue.data == 1;
    }

    @NotNull
    public final DlsTextView getLabel$lib_release() {
        return (DlsTextView) this.f44020a.b;
    }

    public void setDataModel(@NotNull c model) {
        model.getClass();
        this.f44021c = model;
        setStateListAnimator(!getDropShadowEnabled$lib_release() ? AnimatorInflater.loadStateListAnimator(getContext(), in.swiggy.android.dls.e.scale_down_on_press) : null);
        boolean z = model.f44028e;
        String str = model.f44026c;
        String str2 = model.b;
        ButtonType buttonType = model.f44025a;
        setEnabled(z);
        setBackgroundShape(buttonType.getBgColorAttr());
        TextColor textColor = buttonType.getTextColor();
        getLabel$lib_release().setText(str2);
        DlsTextView label$lib_release = getLabel$lib_release();
        TextColor textColor2 = this.b;
        label$lib_release.z(textColor, textColor2);
        String str3 = model.f44029f;
        TextColor textColor3 = buttonType.getTextColor();
        final int i2 = 0;
        getSubLabel().setVisibility(!TextUtils.isEmpty(str) ? 0 : 8);
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(str3)) {
                getSubLabel().setText(str);
            } else {
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = str == null ? "" : str;
                in.swiggy.android.dls.span.e eVar = new in.swiggy.android.dls.span.e("");
                eVar.i(str3);
                eVar.g(TextStyle.BODY3_REGULAR);
                textColor3.getClass();
                eVar.f45196c.add(new in.swiggy.android.dls.span.c(eVar, textColor3, 0));
                eVar.f();
                eVar.i(" ");
                eVar.i(str4);
                eVar.b(textColor3);
                Context context = getContext();
                context.getClass();
                getSubLabel().setText(eVar.a(context));
            }
            getSubLabel().z(textColor3, textColor2);
        }
        getSubLabel().getVisibility();
        int i3 = in.swiggy.android.dls.h.full_width_button_height_with_sublabel;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            com.google.gson.internal.c.s("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        layoutParams.height = getResources().getDimensionPixelSize(i3);
        setLayoutParams(layoutParams);
        Integer num = model.f44027d;
        TextColor textColor4 = buttonType.getTextColor();
        boolean z2 = model.f44030g;
        getIcon().setVisibility(num != null ? 0 : 8);
        AppCompatImageView icon = getIcon();
        Context context2 = getContext();
        context2.getClass();
        icon.setImageTintList(androidx.work.impl.utils.a.a(context2, textColor2.getColorAttr(), textColor4.getColorAttr()));
        getIcon().setImageResource(num != null ? num.intValue() : 0);
        if (num == null) {
            int dimensionPixelSize = z2 ? getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium) : getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_x_large);
            setPadding(dimensionPixelSize, getPaddingTop(), dimensionPixelSize, getPaddingBottom());
            getLabel$lib_release().setTextAlignment(4);
            getSubLabel().setTextAlignment(4);
            getSubLabel().setGravity(17);
        } else {
            int dimensionPixelSize2 = getResources().getDimensionPixelSize(in.swiggy.android.dls.h.spacing_medium);
            setPadding(dimensionPixelSize2, getPaddingTop(), dimensionPixelSize2, getPaddingBottom());
            getLabel$lib_release().setTextAlignment(5);
            getSubLabel().setTextAlignment(5);
            getSubLabel().setGravity(8388611);
        }
        String string = getResources().getString(p.full_width_button_accessibility_class_name);
        string.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        if (str != null && !StringsKt.T(str)) {
            String[] strArr = {",", str};
            for (int i4 = 0; i4 < 2; i4++) {
                sb.append(strArr[i4]);
            }
        }
        String[] strArr2 = {",", string};
        for (int i5 = 0; i5 < 2; i5++) {
            sb.append(strArr2[i5]);
        }
        setContentDescription(sb);
        if (!getDropShadowEnabled$lib_release()) {
            setOnTouchListener(new View.OnTouchListener(this) { // from class: in.swiggy.android.dls.button.b
                public final /* synthetic */ FullWidthButton b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    int i6 = i2;
                    FullWidthButton fullWidthButton = this.b;
                    switch (i6) {
                        case 0:
                            int i7 = FullWidthButton.f44019e;
                            if (motionEvent.getAction() == 0 && fullWidthButton.hasOnClickListeners() && fullWidthButton.isClickable()) {
                                in.swiggy.android.widget.grid.meals.view.di.a.C(fullWidthButton, fullWidthButton.f44022d);
                            }
                            break;
                        default:
                            if (fullWidthButton.getDropShadowEnabled$lib_release()) {
                                if (motionEvent.getAction() == 0) {
                                    fullWidthButton.setPressed(true);
                                    in.swiggy.android.utils.toolargetool.d.G(fullWidthButton, false);
                                    fullWidthButton.performHapticFeedback(1);
                                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                    fullWidthButton.setPressed(false);
                                    in.swiggy.android.utils.toolargetool.d.G(fullWidthButton, true);
                                    if (motionEvent.getX() >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && motionEvent.getX() <= fullWidthButton.getWidth() && motionEvent.getY() >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && motionEvent.getY() <= fullWidthButton.getHeight()) {
                                        if (Build.VERSION.SDK_INT < 27) {
                                            fullWidthButton.performHapticFeedback(1);
                                        } else {
                                            fullWidthButton.performHapticFeedback(8);
                                        }
                                    }
                                } else if (motionEvent.getAction() == 2 && (motionEvent.getX() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || motionEvent.getX() > fullWidthButton.getWidth() || motionEvent.getY() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || motionEvent.getY() > fullWidthButton.getHeight())) {
                                    fullWidthButton.setPressed(false);
                                    in.swiggy.android.utils.toolargetool.d.G(fullWidthButton, true);
                                }
                            }
                            break;
                    }
                    return false;
                }
            });
        } else {
            final int i6 = 1;
            setOnTouchListener(new View.OnTouchListener(this) { // from class: in.swiggy.android.dls.button.b
                public final /* synthetic */ FullWidthButton b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    int i7 = i6;
                    FullWidthButton fullWidthButton = this.b;
                    switch (i7) {
                        case 0:
                            int i8 = FullWidthButton.f44019e;
                            if (motionEvent.getAction() == 0 && fullWidthButton.hasOnClickListeners() && fullWidthButton.isClickable()) {
                                in.swiggy.android.widget.grid.meals.view.di.a.C(fullWidthButton, fullWidthButton.f44022d);
                            }
                            break;
                        default:
                            if (fullWidthButton.getDropShadowEnabled$lib_release()) {
                                if (motionEvent.getAction() == 0) {
                                    fullWidthButton.setPressed(true);
                                    in.swiggy.android.utils.toolargetool.d.G(fullWidthButton, false);
                                    fullWidthButton.performHapticFeedback(1);
                                } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                                    fullWidthButton.setPressed(false);
                                    in.swiggy.android.utils.toolargetool.d.G(fullWidthButton, true);
                                    if (motionEvent.getX() >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && motionEvent.getX() <= fullWidthButton.getWidth() && motionEvent.getY() >= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO && motionEvent.getY() <= fullWidthButton.getHeight()) {
                                        if (Build.VERSION.SDK_INT < 27) {
                                            fullWidthButton.performHapticFeedback(1);
                                        } else {
                                            fullWidthButton.performHapticFeedback(8);
                                        }
                                    }
                                } else if (motionEvent.getAction() == 2 && (motionEvent.getX() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || motionEvent.getX() > fullWidthButton.getWidth() || motionEvent.getY() < in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO || motionEvent.getY() > fullWidthButton.getHeight())) {
                                    fullWidthButton.setPressed(false);
                                    in.swiggy.android.utils.toolargetool.d.G(fullWidthButton, true);
                                }
                            }
                            break;
                    }
                    return false;
                }
            });
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public c m285getDataModel() {
        return this.f44021c;
    }

    public /* synthetic */ FullWidthButton(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
