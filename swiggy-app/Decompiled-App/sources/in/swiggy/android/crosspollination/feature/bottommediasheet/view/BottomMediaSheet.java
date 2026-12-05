package in.swiggy.android.crosspollination.feature.bottommediasheet.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.h;
import androidx.databinding.z;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.crosspollination.d;
import in.swiggy.android.crosspollination.e;
import in.swiggy.android.crosspollination.feature.bottommediasheet.viewmodel.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/crosspollination/feature/bottommediasheet/view/BottomMediaSheet;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/android/crosspollination/feature/bottommediasheet/datamodel/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Lin/swiggy/android/crosspollination/feature/bottommediasheet/viewmodel/b;", "getViewModel", "()Lin/swiggy/android/crosspollination/feature/bottommediasheet/viewmodel/b;", "getDataModel", "()Lin/swiggy/android/crosspollination/feature/bottommediasheet/datamodel/a;", "model", "", "setDataModel", "(Lin/swiggy/android/crosspollination/feature/bottommediasheet/datamodel/a;)V", "cross-pollination-kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BottomMediaSheet extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.crosspollination.databinding.a f39148a;
    public in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f39149c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomMediaSheet(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i4 = in.swiggy.android.crosspollination.databinding.a.C;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        in.swiggy.android.crosspollination.databinding.a aVar = (in.swiggy.android.crosspollination.databinding.a) z.s(layoutInflaterFrom, e.bottom_media_sheet, this, true, null);
        aVar.getClass();
        this.f39148a = aVar;
    }

    private final b getViewModel() {
        BottomMediaSheet bottomMediaSheet;
        in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a aVar = this.b;
        if (aVar != null) {
            Context context = getContext();
            context.getClass();
            bottomMediaSheet = this;
            bottomMediaSheet.f39149c = new b(context, aVar, new BottomMediaSheet$getViewModel$1$1(0, bottomMediaSheet, BottomMediaSheet.class, "animateClose", "animateClose()V", 0));
        } else {
            bottomMediaSheet = this;
        }
        return bottomMediaSheet.f39149c;
    }

    public final void a() {
        Animation animationLoadAnimation;
        if (getVisibility() == 8 || getVisibility() == 4 || (animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), d.slide_down)) == null) {
            return;
        }
        animationLoadAnimation.setDuration(500L);
        animationLoadAnimation.setInterpolator(new AccelerateInterpolator());
        animationLoadAnimation.setAnimationListener(new a(this, 0));
        startAnimation(animationLoadAnimation);
    }

    public void setDataModel(@NotNull in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a model) {
        model.getClass();
        in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a aVar = this.b;
        if (Intrinsics.e(aVar != null ? aVar.f39128a : null, model.f39128a)) {
            setVisibility(8);
            return;
        }
        this.b = model;
        this.f39148a.Z(getViewModel());
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), d.slide_up);
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setDuration(500L);
            animationLoadAnimation.setInterpolator(new DecelerateInterpolator());
            animationLoadAnimation.setAnimationListener(new a(this, 1));
            startAnimation(animationLoadAnimation);
        }
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a m277getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomMediaSheet(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomMediaSheet(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomMediaSheet(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ BottomMediaSheet(Context context, AttributeSet attributeSet, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
