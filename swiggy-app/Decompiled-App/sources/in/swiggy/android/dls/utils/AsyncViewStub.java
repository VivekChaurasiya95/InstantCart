package in.swiggy.android.dls.utils;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.asynclayoutinflater.view.e;
import androidx.asynclayoutinflater.view.f;
import com.phonepe.intent.sdk.api.c;
import in.swiggy.android.commons.utils.z;
import in.swiggy.android.dls.r;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
public final class AsyncViewStub extends View {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f45328e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f45329a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f45330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakReference f45331d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncViewStub(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f45329a = LazyKt.lazy(new z(context, 3));
        this.b = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, r.AsyncViewStub, i2, 0);
        typedArrayObtainStyledAttributes.getClass();
        this.f45330c = typedArrayObtainStyledAttributes.getResourceId(r.AsyncViewStub_layout, 0);
        this.b = typedArrayObtainStyledAttributes.getResourceId(r.AsyncViewStub_inflatedId, -1);
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    private final f getInflater() {
        return (f) this.f45329a.getF87262a();
    }

    public final void a(e eVar) {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ViewGroup)) {
            defpackage.e.f("AsyncViewStub must have a non-null ViewGroup viewParent");
        } else if (this.f45330c != 0) {
            getInflater().a(this.f45330c, (ViewGroup) parent, new c(7, this, eVar));
        } else {
            com.google.gson.internal.c.t("AsyncViewStub must have a valid layoutResource");
        }
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.getClass();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.getClass();
        super.draw(canvas);
    }

    public final int getInflatedId() {
        return this.b;
    }

    public final int getLayoutRes() {
        return this.f45330c;
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        setMeasuredDimension(0, 0);
    }

    public final void setInflatedId(int i2) {
        this.b = i2;
    }

    public final void setLayoutRes(int i2) {
        this.f45330c = i2;
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        WeakReference weakReference = this.f45331d;
        if (weakReference != null) {
            View view = weakReference != null ? (View) weakReference.get() : null;
            if (view != null) {
                view.setVisibility(i2);
                return;
            } else {
                defpackage.e.f("setVisibility called on un-referenced view");
                return;
            }
        }
        super.setVisibility(i2);
        if (i2 == 0 || i2 == 4) {
            a(null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsyncViewStub(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    public /* synthetic */ AsyncViewStub(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AsyncViewStub(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
