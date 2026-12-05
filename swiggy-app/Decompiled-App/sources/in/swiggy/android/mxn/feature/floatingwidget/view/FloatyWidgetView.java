package in.swiggy.android.mxn.feature.floatingwidget.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.h;
import androidx.databinding.z;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.menupage.provider.c;
import in.swiggy.android.mvvm.viewmodels.j;
import in.swiggy.android.mxn.databinding.m;
import in.swiggy.android.mxn.feature.floatingwidget.viewmodel.e;
import in.swiggy.android.mxn.g;
import in.swiggy.android.mxn.l;
import in.swiggy.android.widget.multisizemxn.item.d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/mxn/feature/floatingwidget/view/FloatyWidgetView;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/android/mxn/feature/floatingwidget/datamodel/a;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "getDataModel", "()Lin/swiggy/android/mxn/feature/floatingwidget/datamodel/a;", "model", "", "setDataModel", "(Lin/swiggy/android/mxn/feature/floatingwidget/datamodel/a;)V", "mxn"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class FloatyWidgetView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f58850a;
    public in.swiggy.android.mxn.feature.floatingwidget.datamodel.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f58851c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f58852d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatyWidgetView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i4 = m.B;
        DataBinderMapperImpl dataBinderMapperImpl = h.f10124a;
        m mVar = (m) z.s(layoutInflaterFrom, l.floaty_view, this, true, null);
        mVar.getClass();
        this.f58852d = mVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setDataModel$lambda$0(FloatyWidgetView floatyWidgetView) {
        if (floatyWidgetView.f58850a || floatyWidgetView.getVisibility() == 0) {
            return;
        }
        int i2 = 1;
        floatyWidgetView.f58850a = true;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(floatyWidgetView.getContext(), g.slide_up);
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setDuration(500L);
            animationLoadAnimation.setInterpolator(new DecelerateInterpolator());
            animationLoadAnimation.setAnimationListener(new b(floatyWidgetView, i2));
            floatyWidgetView.startAnimation(animationLoadAnimation);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ObservableBoolean observableBoolean;
        super.onDetachedFromWindow();
        e eVar = this.f58851c;
        if (eVar != null) {
            j jVar = eVar.w;
            if (jVar != null && (observableBoolean = eVar.b.f58849m) != null) {
                observableBoolean.y3(jVar);
            }
            eVar.w = null;
        }
    }

    public void setDataModel(@NotNull in.swiggy.android.mxn.feature.floatingwidget.datamodel.a model) {
        d dVar;
        model.getClass();
        this.b = model;
        Context context = getContext();
        context.getClass();
        e eVar = new e(context, model);
        this.f58851c = eVar;
        j jVar = new j(eVar, 6);
        eVar.w = jVar;
        ObservableBoolean observableBoolean = model.f58849m;
        if (observableBoolean != null) {
            observableBoolean.z(jVar);
        }
        this.f58852d.Z(this.f58851c);
        model.f58848l.c();
        e eVar2 = this.f58851c;
        if (eVar2 != null) {
            eVar2.s = new c(this, 4);
        }
        if (model.f58845i == null || eVar2 == null || (dVar = (d) eVar2.v.getF87262a()) == null) {
            return;
        }
        dVar.c();
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.android.mxn.feature.floatingwidget.datamodel.a m310getDataModel() {
        return this.b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatyWidgetView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatyWidgetView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FloatyWidgetView(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ FloatyWidgetView(Context context, AttributeSet attributeSet, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
