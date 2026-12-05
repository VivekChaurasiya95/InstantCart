package in.swiggy.android.feature.dbbpopup.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ObservableInt;
import androidx.databinding.z;
import androidx.recyclerview.widget.v0;
import androidx.viewpager2.widget.ViewPager2;
import in.juspay.hyper.constants.LogCategory;
import in.swiggy.android.commonapp.databinding.w5;
import in.swiggy.android.commonapp.i;
import in.swiggy.android.feature.dbbpopup.view.adapter.j;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B1\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/feature/dbbpopup/view/BottomBarPopup;", "Landroid/widget/FrameLayout;", "", "Lin/swiggy/android/feature/dbbpopup/datamodel/b;", "Landroid/content/Context;", LogCategory.CONTEXT, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "getDataModel", "()Lin/swiggy/android/feature/dbbpopup/datamodel/b;", "model", "", "setDataModel", "(Lin/swiggy/android/feature/dbbpopup/datamodel/b;)V", "getTailPointerPosition", "()I", "getBottomBarExtraSpacing", "getBottomBarIconCount", "commonapp"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BottomBarPopup extends FrameLayout {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f48373i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f48374a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f48375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final w5 f48376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.feature.dbbpopup.datamodel.b f48377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.feature.dbbpopup.view.utils.timer.a f48378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.feature.dbbpopup.view.utils.timer.a f48379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.viewpager2.adapter.e f48380h;

    /* JADX INFO: renamed from: in.swiggy.android.feature.dbbpopup.view.BottomBarPopup$setDataModel$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ObservableInt observableInt;
            BottomBarPopup bottomBarPopup = (BottomBarPopup) this.receiver;
            in.swiggy.android.feature.dbbpopup.view.viewmodel.d dVar = bottomBarPopup.f48376d.G;
            if (dVar != null && (observableInt = dVar.f48441g) != null) {
                int i2 = observableInt.b + 1;
                in.swiggy.android.feature.dbbpopup.datamodel.b bVar = bottomBarPopup.f48377e;
                if (i2 < (bVar != null ? bVar.f48295f.size() : 0)) {
                    bottomBarPopup.b(i2);
                } else {
                    in.swiggy.android.feature.dbbpopup.view.utils.timer.a aVar = bottomBarPopup.f48378f;
                    if (aVar != null) {
                        aVar.a();
                    }
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.feature.dbbpopup.view.BottomBarPopup$setDataModel$4, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0<Unit> {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() throws JSONException {
            BottomBarPopup bottomBarPopup = (BottomBarPopup) this.receiver;
            int i2 = BottomBarPopup.f48373i;
            in.swiggy.android.feature.dbbpopup.view.utils.timer.a aVar = bottomBarPopup.f48378f;
            if (aVar != null) {
                aVar.a();
            }
            in.swiggy.android.feature.dbbpopup.view.utils.timer.a aVar2 = bottomBarPopup.f48379g;
            if (aVar2 != null) {
                aVar2.a();
            }
            if (!bottomBarPopup.f48374a) {
                bottomBarPopup.a();
                in.swiggy.android.feature.dbbpopup.datamodel.b bVar = bottomBarPopup.f48377e;
                if (bVar != null) {
                    bVar.o.invoke();
                }
            }
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomBarPopup(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        context.getClass();
        this.f48375c = getResources().getDisplayMetrics().widthPixels;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i4 = w5.J;
        DataBinderMapperImpl dataBinderMapperImpl = androidx.databinding.h.f10124a;
        w5 w5Var = (w5) z.s(layoutInflaterFrom, i.popup_bottom_bar, this, true, null);
        w5Var.getClass();
        this.f48376d = w5Var;
        this.f48380h = new androidx.viewpager2.adapter.e(this, 2);
    }

    private final int getBottomBarExtraSpacing() {
        return this.f48375c - (getBottomBarIconCount() * this.b);
    }

    private final int getBottomBarIconCount() {
        in.swiggy.android.feature.dbbpopup.datamodel.b bVar = this.f48377e;
        if (bVar != null) {
            return bVar.f48299j.b;
        }
        return 0;
    }

    private final int getTailPointerPosition() {
        in.swiggy.android.feature.dbbpopup.datamodel.b bVar = this.f48377e;
        if (bVar != null) {
            return bVar.f48299j.f48327c;
        }
        return -1;
    }

    public final void a() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), in.swiggy.android.commonapp.d.slide_down);
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setDuration(500L);
            animationLoadAnimation.setInterpolator(new AccelerateInterpolator());
            animationLoadAnimation.setAnimationListener(new b(this, 0));
            startAnimation(animationLoadAnimation);
        }
    }

    public final void b(int i2) {
        ObservableInt observableInt;
        w5 w5Var = this.f48376d;
        if (w5Var.E.getScrollState() == 0) {
            in.swiggy.android.feature.dbbpopup.view.viewmodel.d dVar = w5Var.G;
            if (dVar != null && (observableInt = dVar.f48441g) != null) {
                observableInt.f(i2);
            }
            v0 adapter = w5Var.E.getAdapter();
            if (adapter != null) {
                adapter.i(i2);
            }
        }
    }

    public void setDataModel(@NotNull in.swiggy.android.feature.dbbpopup.datamodel.b model) {
        in.swiggy.android.feature.dbbpopup.view.viewmodel.d dVar;
        BottomBarPopup bottomBarPopup;
        in.swiggy.android.feature.dbbpopup.datamodel.d dVar2;
        int i2;
        BottomBarPopup bottomBarPopup2 = this;
        model.getClass();
        bottomBarPopup2.f48377e = model;
        bottomBarPopup2.b = bottomBarPopup2.f48375c / model.f48294e;
        w5 w5Var = bottomBarPopup2.f48376d;
        PopupFrame popupFrame = w5Var.D;
        float f2 = model.f48302m.f48342a;
        int tailPointerPosition = bottomBarPopup2.getTailPointerPosition();
        int i3 = bottomBarPopup2.b;
        popupFrame.setTailPosition(((bottomBarPopup2.getBottomBarExtraSpacing() / 2) + ((i3 / 2) + (tailPointerPosition * i3))) - (f2 / 2.0f));
        w5Var.D.setDataModel(model);
        in.swiggy.android.feature.dbbpopup.datamodel.b bVar = bottomBarPopup2.f48377e;
        if (bVar != null) {
            Resources resources = bottomBarPopup2.getContext().getResources();
            resources.getClass();
            BottomBarPopup$updateUi$1$1 bottomBarPopup$updateUi$1$1 = new BottomBarPopup$updateUi$1$1(0, bottomBarPopup2, BottomBarPopup.class, "animateClose", "animateClose()V", 0);
            bottomBarPopup2 = this;
            dVar = new in.swiggy.android.feature.dbbpopup.view.viewmodel.d(resources, bVar, bottomBarPopup$updateUi$1$1, new BottomBarPopup$updateUi$1$2(0, bottomBarPopup2, BottomBarPopup.class, "clearTimers", "clearTimers()V", 0));
        } else {
            dVar = null;
        }
        w5Var.a0(dVar);
        AppCompatImageView appCompatImageView = w5Var.z;
        int i4 = 0;
        if (bottomBarPopup2.f48377e != null) {
            float dimension = bottomBarPopup2.getContext().getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_12dp);
            int tailPointerPosition2 = bottomBarPopup2.getTailPointerPosition();
            int i5 = bottomBarPopup2.b;
            w5Var.Z(Float.valueOf(((bottomBarPopup2.getBottomBarExtraSpacing() / 2) + ((i5 / 2) + (tailPointerPosition2 * i5))) - dimension));
            w5Var.A.setVisibility(0);
        }
        ViewPager2 viewPager2 = w5Var.E;
        viewPager2.setPageTransformer(new in.swiggy.android.commonapp.navigator.e(13));
        in.swiggy.android.feature.dbbpopup.datamodel.b bVar2 = bottomBarPopup2.f48377e;
        if (bVar2 != null) {
            Context context = bottomBarPopup2.getContext();
            context.getClass();
            bottomBarPopup = this;
            viewPager2.setAdapter(new j(context, bVar2.f48295f, new BottomBarPopup$setupViewPager$1$1(2, bottomBarPopup2, BottomBarPopup.class, "onCtaClick", "onCtaClick(Ljava/lang/String;Lin/swiggy/android/tejas/feature/home/model/pageconfig/dbbpopup/ActionScrollToWidgetType;)V", 0), bVar2.q, new BottomBarPopup$setupViewPager$1$2(0, this, BottomBarPopup.class, "onUserInteractionMade", "onUserInteractionMade()V", 0)));
        } else {
            bottomBarPopup = bottomBarPopup2;
        }
        viewPager2.f(bottomBarPopup.f48380h);
        in.swiggy.android.feature.dbbpopup.datamodel.b bVar3 = bottomBarPopup.f48377e;
        if (bVar3 != null) {
            bVar3.q.f48288a.invoke();
        }
        in.swiggy.android.feature.dbbpopup.datamodel.b bVar4 = bottomBarPopup.f48377e;
        if (bVar4 != null && (dVar2 = bVar4.r) != null) {
            int i6 = dVar2.f48308e;
            int i7 = dVar2.f48307d;
            if (dVar2.f48305a.length() != 0 && i7 > 0 && i6 > 0) {
                in.swiggy.android.view.slapill.a aVar = dVar2.f48309f;
                if (aVar != null) {
                    int i8 = aVar.b;
                    int i9 = aVar.f68301d;
                    int i10 = aVar.f68299a;
                    int i11 = aVar.f68300c;
                    appCompatImageView.getClass();
                    appCompatImageView.setPadding(i11, i10, i9, i8);
                    i4 = i11 + i9;
                    i2 = i10 + i8;
                } else {
                    i2 = 0;
                }
                ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = i7 + i4;
                    layoutParams.height = i6 + i2;
                }
            }
        }
        in.swiggy.android.feature.dbbpopup.view.viewmodel.d dVar3 = w5Var.G;
        if (dVar3 != null) {
            bottomBarPopup.setOnTouchListener(dVar3.x);
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(bottomBarPopup.getContext(), in.swiggy.android.commonapp.d.slide_up);
        if (animationLoadAnimation != null) {
            animationLoadAnimation.setDuration(500L);
            animationLoadAnimation.setInterpolator(new DecelerateInterpolator());
            animationLoadAnimation.setAnimationListener(new b(bottomBarPopup, 1));
            bottomBarPopup.startAnimation(animationLoadAnimation);
        }
        AutoscrollConfig autoscrollConfig = model.f48293d;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        in.swiggy.android.feature.dbbpopup.view.utils.timer.a aVar2 = new in.swiggy.android.feature.dbbpopup.view.utils.timer.a(autoscrollConfig != null ? timeUnit.toMillis(autoscrollConfig.getDurationInSec()) : 1000L, new AnonymousClass2(0, this, BottomBarPopup.class, "onTimedOut", "onTimedOut()V", 0));
        aVar2.b();
        this.f48378f = aVar2;
        in.swiggy.android.feature.dbbpopup.view.utils.timer.a aVar3 = new in.swiggy.android.feature.dbbpopup.view.utils.timer.a(timeUnit.toMillis(model.f48292c), new AnonymousClass4(0, this, BottomBarPopup.class, "onAutoClose", "onAutoClose()V", 0));
        aVar3.b();
        this.f48379g = aVar3;
    }

    /* JADX INFO: renamed from: getDataModel, reason: from getter and merged with bridge method [inline-methods] */
    public in.swiggy.android.feature.dbbpopup.datamodel.b m297getDataModel() {
        return this.f48377e;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomBarPopup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomBarPopup(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 0, 8, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomBarPopup(Context context) {
        this(context, null, 0, 0, 14, null);
        context.getClass();
    }

    public /* synthetic */ BottomBarPopup(Context context, AttributeSet attributeSet, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? 0 : i3);
    }
}
