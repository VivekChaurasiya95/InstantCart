package in.swiggy.android.feature.digitalmenu.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.juspay.airborne.ota.Constants;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.dls.haptics.Haptic;
import kotlin.Metadata;
import kotlin.jvm.internal.m;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0019\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\n\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lin/swiggy/android/feature/digitalmenu/ui/DOFavoriteDigitalMenuPager;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Lin/swiggy/android/menu/model/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "getDataModel", "()Lin/swiggy/android/menu/model/a;", "model", "", "setDataModel", "(Lin/swiggy/android/menu/model/a;)V", "Lin/swiggy/android/dls/haptics/Haptic;", "b", "Lin/swiggy/android/dls/haptics/Haptic;", "getHapticType", "()Lin/swiggy/android/dls/haptics/Haptic;", "setHapticType", "(Lin/swiggy/android/dls/haptics/Haptic;)V", "hapticType", Constants.APP_DIR}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DOFavoriteDigitalMenuPager extends ConstraintLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.menu.model.a f48519a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Haptic hapticType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DOFavoriteDigitalMenuPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        Haptic haptic = Haptic.Weak;
        this.hapticType = haptic;
        this.hapticType = m.v(context, attributeSet, haptic);
    }

    @NotNull
    public final Haptic getHapticType() {
        return this.hapticType;
    }

    public void setDataModel(@NotNull in.swiggy.android.menu.model.a model) {
        model.getClass();
        this.f48519a = model;
        new c();
    }

    public final void setHapticType(@NotNull Haptic haptic) {
        haptic.getClass();
        this.hapticType = haptic;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.android.menu.model.a m299getDataModel() {
        return this.f48519a;
    }
}
