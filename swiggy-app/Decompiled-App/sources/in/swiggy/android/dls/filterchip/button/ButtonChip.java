package in.swiggy.android.dls.filterchip.button;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.google.android.material.chip.Chip;
import com.google.firebase.messaging.Constants;
import defpackage.e;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.f;
import in.swiggy.android.dls.h;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/dls/filterchip/button/ButtonChip;", "Lcom/google/android/material/chip/Chip;", "", "Lin/swiggy/android/dls/filterchip/button/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", Constants.ScionAnalytics.PARAM_LABEL, "", "setLabel", "(Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "icon", "setIcon", "(Landroid/graphics/drawable/Drawable;)V", "getDataModel", "()Lin/swiggy/android/dls/filterchip/button/a;", "model", "setDataModel", "(Lin/swiggy/android/dls/filterchip/button/a;)V", "lib_release"}, k = 1, mv = {1, 6, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@SuppressLint({"ClickableViewAccessibility"})
public final class ButtonChip extends Chip {
    public static final /* synthetic */ int z = 0;
    public final Haptic y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ButtonChip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, f.buttonChipStyle);
        context.getClass();
        Haptic haptic = Haptic.Weak;
        this.y = haptic;
        setPadding(getPaddingLeft(), getResources().getDimensionPixelSize(h.filter_chip_label_top_padding), getPaddingRight(), getPaddingBottom());
        this.y = m.v(context, attributeSet, haptic);
        setOnTouchListener(new in.swiggy.android.commonsui.view.otp.a(this, 6));
    }

    private final void setIcon(Drawable icon) {
        setCloseIconVisible(icon != null);
        setCloseIcon(icon);
        setTextEndPadding(icon == null ? getResources().getDimension(h.filter_chip_text_end_padding_without_close_icon) : getResources().getDimension(h.filter_chip_text_end_padding_with_close_icon));
    }

    private final void setLabel(String label) {
        setText(label);
    }

    /* JADX INFO: renamed from: getDataModel, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m288getDataModel() {
        getDataModel();
        return null;
    }

    public /* synthetic */ void setDataModel(Object obj) {
        if (obj == null) {
            setDataModel((a) null);
        } else {
            e.c();
        }
    }

    public a getDataModel() {
        return null;
    }

    public void setDataModel(@NotNull a model) {
        throw null;
    }
}
