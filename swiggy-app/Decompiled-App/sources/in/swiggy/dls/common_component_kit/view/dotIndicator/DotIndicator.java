package in.swiggy.dls.common_component_kit.view.dotIndicator;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.a1;
import com.appsflyer.internal.k;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.dls.common_component_kit.view.dotIndicator.model.DotState;
import in.swiggy.dls.common_component_kit.view.dotIndicator.model.d;
import in.swiggy.dls.common_component_kit.view.dotIndicator.model.e;
import in.swiggy.dls.common_component_kit.view.dotIndicator.model.f;
import in.swiggy.dls.common_component_kit.view.dotIndicator.model.i;
import java.util.ArrayList;
import kotlin.collections.a0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class DotIndicator extends HorizontalScrollView {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final in.swiggy.android.commons.utils.interpolator.a f79850j = new in.swiggy.android.commons.utils.interpolator.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f79851a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f79852c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f79853d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f79854e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public f f79855f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f79856g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f79857h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ValueAnimator f79858i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DotIndicator(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f79856g = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(b.DEFAULT_ASPECT_RATIO, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new in.swiggy.android.widget.instamart.item.component.carousel.b(this, 6));
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.setInterpolator(f79850j);
        this.f79858i = valueAnimatorOfFloat;
        setImportantForAccessibility(4);
        if (isInEditMode()) {
            int i3 = 3093046;
            int i4 = 56;
            setDataModel(new f(10, 5, 6.0f, Boolean.TRUE, null, 10.0f, -1, 0, new e(i3, 18.0f, 1.0f, i4), new e(i3, 7.0f, 0.5f, i4), new e(i3, 4.0f, 0.15f, i4), false, 2192));
        }
    }

    public static void b(DotIndicator dotIndicator, ValueAnimator valueAnimator) {
        dotIndicator.setProgress(((Float) k.f(valueAnimator)).floatValue());
    }

    private final LinearLayout getContainerView() {
        LinearLayout linearLayout = new LinearLayout(getContext());
        f fVar = this.f79855f;
        if (fVar == null) {
            Intrinsics.l("dataModel");
            throw null;
        }
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, (int) fVar.f79878i.f79867a));
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        return linearLayout;
    }

    private final void setProgress(float f2) {
        this.f79857h = f2;
        if (this.f79851a == this.b) {
            return;
        }
        h(f2);
        f fVar = this.f79855f;
        if (fVar == null) {
            Intrinsics.l("dataModel");
            throw null;
        }
        if (fVar.n) {
            int i2 = this.b;
            int i3 = this.f79851a;
            int iD = d(i2);
            int iD2 = d(i3);
            if (iD2 == iD) {
                return;
            }
            float f3 = iD;
            setScrollX((int) a1.a(iD2, f3, this.f79857h, f3));
        }
    }

    public final void c() {
        in.swiggy.dls.common_component_kit.view.dotIndicator.model.b dVar;
        removeAllViews();
        ArrayList arrayList = this.f79856g;
        arrayList.clear();
        int i2 = 0;
        this.f79851a = 0;
        this.b = 0;
        ValueAnimator valueAnimator = this.f79858i;
        if (valueAnimator.isRunning()) {
            valueAnimator.end();
            setProgress(b.DEFAULT_ASPECT_RATIO);
        }
        LinearLayout containerView = getContainerView();
        f fVar = this.f79855f;
        if (fVar == null) {
            Intrinsics.l("dataModel");
            throw null;
        }
        int i3 = fVar.f79871a;
        int i4 = 1;
        if (1 <= i3) {
            int i5 = 1;
            while (true) {
                f fVar2 = this.f79855f;
                if (fVar2 == null) {
                    Intrinsics.l("dataModel");
                    throw null;
                }
                if (Intrinsics.e(fVar2.f79873d, Boolean.TRUE)) {
                    f fVar3 = this.f79855f;
                    if (fVar3 == null) {
                        Intrinsics.l("dataModel");
                        throw null;
                    }
                    String str = i5 + RemoteSettings.FORWARD_SLASH_STRING + fVar3.f79871a;
                    f fVar4 = this.f79855f;
                    if (fVar4 == null) {
                        Intrinsics.l("dataModel");
                        throw null;
                    }
                    dVar = new i(str, fVar4);
                } else {
                    boolean z = this.f79853d;
                    f fVar5 = this.f79855f;
                    if (z) {
                        if (fVar5 == null) {
                            Intrinsics.l("dataModel");
                            throw null;
                        }
                        dVar = new d(fVar5, i4);
                    } else {
                        if (fVar5 == null) {
                            Intrinsics.l("dataModel");
                            throw null;
                        }
                        dVar = new d(fVar5, i2);
                    }
                }
                Context context = getContext();
                context.getClass();
                dVar.f79862c = dVar.a(context);
                arrayList.add(dVar);
                containerView.addView(dVar.f());
                if (i5 == i3) {
                    break;
                } else {
                    i5++;
                }
            }
        }
        h(1.0f);
        f fVar6 = this.f79855f;
        if (fVar6 == null) {
            Intrinsics.l("dataModel");
            throw null;
        }
        if (fVar6.n) {
            this.f79852c = e(fVar6.b);
        }
        addView(containerView);
    }

    public final int d(int i2) {
        f fVar = this.f79855f;
        if (fVar == null) {
            Intrinsics.l("dataModel");
            throw null;
        }
        int i3 = fVar.o;
        if (i2 <= i3) {
            return 0;
        }
        if (fVar == null) {
            Intrinsics.l("dataModel");
            throw null;
        }
        if (i2 > i3) {
            if (fVar == null) {
                Intrinsics.l("dataModel");
                throw null;
            }
            int i4 = fVar.f79871a;
            if (fVar == null) {
                Intrinsics.l("dataModel");
                throw null;
            }
            if (i2 < i4 - i3) {
                if (fVar != null) {
                    return e(i2 - i3);
                }
                Intrinsics.l("dataModel");
                throw null;
            }
        }
        if (fVar == null) {
            Intrinsics.l("dataModel");
            throw null;
        }
        int i5 = fVar.f79871a;
        if (fVar != null) {
            return e(i5 - fVar.b);
        }
        Intrinsics.l("dataModel");
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final int e(int i2) {
        ArrayList arrayList = this.f79856g;
        int size = arrayList.size() - 1;
        if (i2 > size) {
            i2 = size;
        }
        int i3 = 0;
        for (in.swiggy.dls.common_component_kit.view.dotIndicator.model.b bVar : arrayList.subList(0, i2)) {
            i3 += bVar.c(bVar.b).f17579c;
        }
        return i3;
    }

    public final void f(int i2, boolean z) {
        if (g()) {
            ValueAnimator valueAnimator = this.f79858i;
            if (valueAnimator.isRunning()) {
                valueAnimator.end();
                setProgress(1.0f);
            }
            this.b = this.f79851a;
            this.f79851a = i2;
            valueAnimator.setDuration(z ? 0L : 300L);
            valueAnimator.start();
        }
    }

    public final boolean g() {
        return this.f79855f != null;
    }

    public final f getOriginalDataModel() {
        return this.f79854e;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007d  */
    public final void h(float f2) {
        f fVar = this.f79855f;
        if (fVar == null) {
            Intrinsics.l("dataModel");
            throw null;
        }
        boolean z = fVar.n;
        ArrayList arrayList = this.f79856g;
        int i2 = 0;
        if (!z) {
            for (Object obj : arrayList) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                in.swiggy.dls.common_component_kit.view.dotIndicator.model.b bVar = (in.swiggy.dls.common_component_kit.view.dotIndicator.model.b) obj;
                if (i2 == this.f79851a) {
                    bVar.g(DotState.ACTIVE, f2);
                } else {
                    bVar.g(DotState.INACTIVE_MEDIUM, f2);
                }
                i2 = i3;
            }
            return;
        }
        int i4 = fVar.b - 3;
        int iMax = Math.max(0, (i4 - (i4 / 2)) - ((fVar.f79871a - 1) - this.f79851a));
        for (Object obj2 : arrayList) {
            int i5 = i2 + 1;
            if (i2 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.dls.common_component_kit.view.dotIndicator.model.b bVar2 = (in.swiggy.dls.common_component_kit.view.dotIndicator.model.b) obj2;
            int i6 = this.f79851a;
            if (i2 == i6) {
                bVar2.g(DotState.ACTIVE, f2);
            } else if (i2 < i6) {
                f fVar2 = this.f79855f;
                if (fVar2 == null) {
                    Intrinsics.l("dataModel");
                    throw null;
                }
                if (i2 > (i6 - fVar2.o) - iMax) {
                    i4--;
                    bVar2.g(DotState.INACTIVE_MEDIUM, f2);
                } else {
                    bVar2.g(DotState.INACTIVE_SMALL, f2);
                }
            } else if (i4 != 0) {
                i4--;
                bVar2.g(DotState.INACTIVE_MEDIUM, f2);
            } else if (i2 <= i6) {
                bVar2.g(DotState.INACTIVE_SMALL, f2);
            } else {
                f fVar3 = this.f79855f;
                if (fVar3 == null) {
                    Intrinsics.l("dataModel");
                    throw null;
                }
                if (i2 < i6 + fVar3.o) {
                    bVar2.g(DotState.INACTIVE_MEDIUM, f2);
                } else {
                    bVar2.g(DotState.INACTIVE_SMALL, f2);
                }
            }
            i2 = i5;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (g()) {
            f fVar = this.f79855f;
            if (fVar == null) {
                Intrinsics.l("dataModel");
                throw null;
            }
            int measuredWidth = fVar.n ? this.f79852c : getMeasuredWidth();
            f fVar2 = this.f79855f;
            if (fVar2 != null) {
                setMeasuredDimension(measuredWidth, (int) fVar2.f79878i.f79867a);
            } else {
                Intrinsics.l("dataModel");
                throw null;
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof DotIndicatorViewState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        DotIndicatorViewState dotIndicatorViewState = (DotIndicatorViewState) parcelable;
        super.onRestoreInstanceState(dotIndicatorViewState.getSuperState());
        if (g()) {
            this.f79851a = dotIndicatorViewState.f79859a;
            this.b = 0;
            h(1.0f);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        parcelableOnSaveInstanceState.getClass();
        DotIndicatorViewState dotIndicatorViewState = new DotIndicatorViewState(parcelableOnSaveInstanceState);
        dotIndicatorViewState.f79859a = this.f79851a;
        dotIndicatorViewState.b = this.b;
        f fVar = this.f79854e;
        if (fVar != null && !fVar.f79881l) {
            getScrollX();
        }
        return dotIndicatorViewState;
    }

    public final void setActiveDotFillProgress(float f2) {
        if (g()) {
            ArrayList arrayList = this.f79856g;
            int size = arrayList.size();
            int i2 = this.f79851a;
            if (i2 < 0 || i2 >= size) {
                return;
            }
            in.swiggy.dls.common_component_kit.view.dotIndicator.model.b bVar = (in.swiggy.dls.common_component_kit.view.dotIndicator.model.b) arrayList.get(i2);
            if (bVar.f() instanceof in.swiggy.dls.common_component_kit.view.dotIndicator.view.b) {
                ((in.swiggy.dls.common_component_kit.view.dotIndicator.view.b) bVar.f()).setFillProgress(f2);
            }
        }
    }

    public final void setDataModel(f fVar) {
        if (fVar == null || fVar.f79882m) {
            return;
        }
        this.f79854e = fVar;
        Context context = getContext();
        context.getClass();
        int i2 = fVar.f79871a;
        int i3 = fVar.b;
        float f2 = fVar.f79872c;
        Resources resources = context.getResources();
        float fApplyDimension = TypedValue.applyDimension(1, f2, resources != null ? resources.getDisplayMetrics() : null);
        Boolean bool = fVar.f79873d;
        Boolean bool2 = fVar.f79874e;
        float f3 = fVar.f79875f;
        Resources resources2 = context.getResources();
        float fApplyDimension2 = TypedValue.applyDimension(1, f3, resources2 != null ? resources2.getDisplayMetrics() : null);
        int i4 = fVar.f79876g;
        e eVarA = fVar.f79878i.a(context);
        e eVarA2 = fVar.f79879j.a(context);
        e eVar = fVar.f79880k;
        this.f79855f = new f(i2, i3, fApplyDimension, bool, bool2, fApplyDimension2, i4, fVar.f79877h, eVarA, eVarA2, eVar != null ? eVar.a(context) : null, false, Barcode.FORMAT_PDF417);
        c();
        if (fVar.f79881l) {
            postDelayed(new in.swiggy.android.widget.multisizemxn.item.e(this, 4), 100L);
        }
    }

    public final void setDotWidget(boolean z) {
        if (this.f79853d == z) {
            return;
        }
        this.f79853d = z;
        if (g()) {
            c();
        }
    }

    public final void setOriginalDataModel(f fVar) {
        this.f79854e = fVar;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DotIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DotIndicator(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ DotIndicator(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
