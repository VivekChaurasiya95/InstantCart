package in.swiggy.dls.common_component_kit.radialfilterwidget.arc;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.z;
import in.swiggy.android.splashrevamped.helper.e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class ToggleCrossView extends AppCompatImageView {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f79735l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public IconState f79736a;
    public Function1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lazy f79737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f79738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f79739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f79740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f79741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f79742h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f79743i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f79744j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f79745k;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lin/swiggy/dls/common_component_kit/radialfilterwidget/arc/ToggleCrossView$IconState;", "", "<init>", "(Ljava/lang/String;I)V", "TOGGLE", "CLOSE", "CHECKMARK", "common_component_kit"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public enum IconState {
        TOGGLE,
        CLOSE,
        CHECKMARK;

        private static final /* synthetic */ kotlin.enums.a $ENTRIES = b.a(values());

        @NotNull
        public static kotlin.enums.a getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleCrossView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f79736a = IconState.TOGGLE;
        this.f79737c = LazyKt.lazy(new z(context, 17));
        this.f79738d = LazyKt.lazy(new z(context, 18));
        this.f79739e = LazyKt.lazy(new z(context, 19));
        this.f79740f = LazyKt.lazy(new z(context, 20));
        this.f79741g = LazyKt.lazy(new z(context, 21));
        this.f79742h = LazyKt.lazy(new z(context, 22));
        int i3 = 23;
        this.f79743i = LazyKt.lazy(new z(context, i3));
        this.f79744j = LazyKt.lazy(new z(context, 24));
        this.f79745k = LazyKt.lazy(new z(context, 25));
        setImageDrawable(getToggleDrawable());
        setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        setOnClickListener(new in.swiggy.android.track.v4.fragment.a(this, i3));
        setClickable(true);
        setFocusable(true);
    }

    public static void c(ToggleCrossView toggleCrossView, IconState iconState) {
        toggleCrossView.setStaticDrawable(iconState);
    }

    private final Drawable getCheckmarkDrawable() {
        return (Drawable) this.f79739e.getF87262a();
    }

    private final Drawable getCheckmarkToCloseDrawable() {
        return (Drawable) this.f79744j.getF87262a();
    }

    private final Drawable getCheckmarkToToggleDrawable() {
        return (Drawable) this.f79743i.getF87262a();
    }

    private final Drawable getCloseDrawable() {
        return (Drawable) this.f79738d.getF87262a();
    }

    private final Drawable getCloseToCheckmarkDrawable() {
        return (Drawable) this.f79745k.getF87262a();
    }

    private final Drawable getCloseToToggleDrawable() {
        return (Drawable) this.f79741g.getF87262a();
    }

    private final Drawable getToggleDrawable() {
        return (Drawable) this.f79737c.getF87262a();
    }

    private final Drawable getToggleToCheckmarkDrawable() {
        return (Drawable) this.f79742h.getF87262a();
    }

    private final Drawable getToggleToCloseDrawable() {
        return (Drawable) this.f79740f.getF87262a();
    }

    private final void setStaticDrawable(IconState iconState) {
        Drawable toggleDrawable;
        int i2 = a.f79746a[iconState.ordinal()];
        if (i2 == 1) {
            toggleDrawable = getToggleDrawable();
        } else if (i2 == 2) {
            toggleDrawable = getCloseDrawable();
        } else {
            if (i2 != 3) {
                p.j();
                return;
            }
            toggleDrawable = getCheckmarkDrawable();
        }
        setImageDrawable(toggleDrawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.view.View, androidx.appcompat.widget.AppCompatImageView, in.swiggy.dls.common_component_kit.radialfilterwidget.arc.ToggleCrossView, java.lang.Object] */
    public final void d(IconState iconState) {
        ?? closeToCheckmarkDrawable;
        iconState.getClass();
        IconState iconState2 = this.f79736a;
        if (iconState2 == iconState) {
            return;
        }
        this.f79736a = iconState;
        IconState iconState3 = IconState.TOGGLE;
        if (iconState2 == iconState3 && iconState == IconState.CLOSE) {
            closeToCheckmarkDrawable = getToggleToCloseDrawable();
        } else {
            IconState iconState4 = IconState.CLOSE;
            if (iconState2 == iconState4 && iconState == iconState3) {
                closeToCheckmarkDrawable = getCloseToToggleDrawable();
            } else if (iconState2 == iconState3 && iconState == IconState.CHECKMARK) {
                closeToCheckmarkDrawable = getToggleToCheckmarkDrawable();
            } else {
                IconState iconState5 = IconState.CHECKMARK;
                if (iconState2 == iconState5 && iconState == iconState3) {
                    closeToCheckmarkDrawable = getCheckmarkToToggleDrawable();
                } else if (iconState2 == iconState5 && iconState == iconState4) {
                    closeToCheckmarkDrawable = getCheckmarkToCloseDrawable();
                } else {
                    closeToCheckmarkDrawable = (iconState2 == iconState4 && iconState == iconState5) ? getCloseToCheckmarkDrawable() : 0;
                }
            }
        }
        if (closeToCheckmarkDrawable != 0) {
            setImageDrawable(closeToCheckmarkDrawable);
            if (closeToCheckmarkDrawable instanceof Animatable) {
                ((Animatable) closeToCheckmarkDrawable).start();
                postDelayed(new e(15, (Object) this, iconState), 300L);
            }
        } else {
            setStaticDrawable(iconState);
        }
        Function1 function1 = this.b;
        if (function1 != null) {
            function1.invoke(iconState);
        }
    }

    @NotNull
    public final IconState getCurrentState() {
        return this.f79736a;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = null;
        Object drawable = getDrawable();
        if (drawable instanceof Animatable) {
            ((Animatable) drawable).stop();
        }
    }

    public final void setOnStateChangeListener(@NotNull Function1<? super IconState, Unit> function1) {
        function1.getClass();
        this.b = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToggleCrossView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ToggleCrossView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ ToggleCrossView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
